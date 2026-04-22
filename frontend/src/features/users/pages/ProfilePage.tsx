import { useState, useEffect, useRef } from 'react';
import { motion } from 'framer-motion';
import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query';
import {
  User as UserIcon,
  Mail,
  Shield,
  Lock,
  Key,
  Save,
  Camera,
  CheckCircle2,
  XCircle,
  Library,
  Users,
  Phone,
  Fingerprint
} from 'lucide-react';
import { Card } from '@/components/ui/Card';
import { Button } from '@/components/ui/Button';
import { Input } from '@/components/ui/Input';
import { cn } from '@/lib/utils';
import { userService } from '@/services/userService';
import { useAuthStore } from '@/store/authStore';
import { useTranslation } from 'react-i18next';
import toast from 'react-hot-toast';

export default function ProfilePage() {
  const queryClient = useQueryClient();
  const fileInputRef = useRef<HTMLInputElement>(null);
  const { user: authUser, setAuth } = useAuthStore();
  const { t } = useTranslation();
  const [activeTab, setActiveTab] = useState<'info' | 'security'>('info');
  const [isUploading, setIsUploading] = useState(false);

  // Fetch latest profile data
  const { data: user, isLoading } = useQuery({
    queryKey: ['profile'],
    queryFn: () => userService.getMe(),
  });

  // Profile update mutation
  const updateProfileMutation = useMutation({
    mutationFn: (data: { fullName: string; email: string }) => userService.updateProfile(data),
    onSuccess: (updatedUser) => {
      queryClient.setQueryData(['profile'], updatedUser);
      // Update store as well
      const accessToken = useAuthStore.getState().accessToken;
      const refreshToken = useAuthStore.getState().refreshToken;
      if (accessToken && refreshToken) {
        setAuth(updatedUser, accessToken, refreshToken);
      }
      toast.success('Cập nhật hồ sơ thành công');
    },
    onError: (error: any) => {
      toast.error(error.response?.data?.message || 'Cập nhật thất bại');
    }
  });

  // Password change mutation
  const changePasswordMutation = useMutation({
    mutationFn: (data: any) => userService.changePassword(data),
    onSuccess: () => {
      toast.success('Đổi mật khẩu thành công');
      setPasswordData({ oldPassword: '', newPassword: '', confirmPassword: '' });
    },
    onError: (error: any) => {
      toast.error(error.response?.data?.message || 'Đổi mật khẩu thất bại');
    }
  });

  const [formData, setFormData] = useState({
    fullName: user?.fullName || '',
    email: user?.email || '',
    phone: user?.phone || '',
  });

  const [passwordData, setPasswordData] = useState({
    oldPassword: '',
    newPassword: '',
    confirmPassword: '',
  });

  // Update form data when user data is loaded
  useEffect(() => {
    if (user) {
      setFormData({
        fullName: user.fullName || '',
        email: user.email || '',
        phone: user.phone || ''
      });
    }
  }, [user]);

  const handleProfileSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    updateProfileMutation.mutate(formData);
  };

  const handlePasswordSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    if (passwordData.newPassword !== passwordData.confirmPassword) {
      toast.error('Mật khẩu xác nhận không khớp');
      return;
    }
    changePasswordMutation.mutate(passwordData);
  };

  const handleAvatarClick = () => {
    fileInputRef.current?.click();
  };

  const handleFileChange = async (e: React.ChangeEvent<HTMLInputElement>) => {
    const file = e.target.files?.[0];
    if (!file) return;

    // Validate size (2MB)
    if (file.size > 2 * 1024 * 1024) {
      toast.error('Kích thước ảnh không được vượt quá 2MB');
      return;
    }

    setIsUploading(true);
    const toastId = toast.loading('Đang tải ảnh lên...');

    try {
      const uploadResult = await userService.uploadAvatar(file);
      const avatarUrl = uploadResult.url;

      // Update profile with new avatar URL
      await userService.updateProfile({ avatarUrl });

      // Invalidate query to refresh profile
      await queryClient.invalidateQueries({ queryKey: ['profile'] });

      toast.success('Cập nhật ảnh đại diện thành công', { id: toastId });
    } catch (error: any) {
      toast.error(error.response?.data?.message || 'Tải ảnh thất bại', { id: toastId });
    } finally {
      setIsUploading(false);
    }
  };

  const getAvatarUrl = () => {
    if (user?.avatarUrl) {
      if (user.avatarUrl.startsWith('http')) return user.avatarUrl;
      return `http://localhost:8080${user.avatarUrl}`;
    }
    return `https://api.dicebear.com/7.x/initials/svg?seed=${user?.fullName}`;
  };

  if (isLoading) {
    return (
      <div className="flex items-center justify-center min-h-[400px]">
        <div className="w-8 h-8 border-4 border-blue-500 border-t-transparent rounded-full animate-spin" />
      </div>
    );
  }

  return (
    <div className="max-w-4xl mx-auto space-y-6 pb-12">
      {/* Profile Header */}
      <Card className="p-5 sm:p-8 relative overflow-hidden group">
        <div className="absolute top-0 right-0 w-64 h-64 bg-blue-500/5 rounded-full -mr-32 -mt-32 blur-3xl group-hover:bg-blue-500/10 transition-colors" />

        <div className="flex flex-col md:flex-row items-center relative gap-8">
          <div className="relative">
            <div
              className={cn(
                "w-32 h-32 rounded-3xl border-4 border-foreground/10 p-1 group-hover:border-blue-500/30 transition-all duration-500 overflow-hidden shadow-2xl relative",
                isUploading && "opacity-50"
              )}
            >
              <img
                src={getAvatarUrl()}
                alt={user?.fullName}
                className="w-full h-full rounded-2xl bg-foreground/5 object-cover"
              />
              {isUploading && (
                <div className="absolute inset-0 flex items-center justify-center bg-black/40">
                  <div className="w-8 h-8 border-2 border-foreground/20 border-t-white rounded-full animate-spin" />
                </div>
              )}
            </div>
            <input
              type="file"
              ref={fileInputRef}
              onChange={handleFileChange}
              accept="image/*"
              className="hidden"
            />
            <button
              onClick={handleAvatarClick}
              disabled={isUploading}
              className="absolute -bottom-2 -right-2 p-2 bg-blue-600 rounded-xl text-foreground shadow-lg shadow-blue-900/40 hover:scale-110 transition-transform active:scale-95 disabled:opacity-50 disabled:hover:scale-100"
            >
              <Camera className="w-4 h-4" />
            </button>
          </div>

          <div className="flex-1 text-center md:text-left">
            <h2 className="text-3xl font-bold text-foreground mb-2">{user?.fullName}</h2>
            <div className="flex flex-wrap items-center justify-center md:justify-start gap-4">
              <div className="bg-foreground/5 px-3 py-1.5 rounded-full border border-foreground/10 flex items-center">
                <UserIcon className="w-3.5 h-3.5 mr-2 text-blue-400" />
                <span className="text-xs font-mono text-foreground/60">{user?.username}</span>
              </div>
              <div className="bg-foreground/5 px-3 py-1.5 rounded-full border border-foreground/10 flex items-center">
                <Mail className="w-3.5 h-3.5 mr-2 text-blue-400" />
                <span className="text-xs font-mono text-foreground/60">{user?.email}</span>
              </div>
              <div className="bg-blue-500/10 px-3 py-1.5 rounded-full border border-blue-500/20 flex items-center">
                <Shield className="w-3.5 h-3.5 mr-2 text-blue-400" />
                <span className="text-xs font-bold text-blue-400 tracking-wider">
                  {user?.roles?.map(r => r.name).join(', ') || 'USER'}
                </span>
              </div>
            </div>
          </div>
        </div>
      </Card>

      {/* Tabs */}
      <div className="flex p-1 bg-foreground/5 rounded-2xl border border-foreground/10 w-fit">
        <button
          onClick={() => setActiveTab('info')}
          className={cn(
            "px-6 py-2.5 rounded-xl text-sm font-medium transition-all duration-300 flex items-center",
            activeTab === 'info'
              ? "bg-foreground/10 text-foreground shadow-lg border border-foreground/10"
              : "text-foreground/40 hover:text-foreground"
          )}
        >
          <UserIcon className="w-4 h-4 mr-2" />
          {t('profile.basic_info')}
        </button>
        <button
          onClick={() => setActiveTab('security')}
          className={cn(
            "px-6 py-2.5 rounded-xl text-sm font-medium transition-all duration-300 flex items-center",
            activeTab === 'security'
              ? "bg-foreground/10 text-foreground shadow-lg border border-foreground/10"
              : "text-foreground/40 hover:text-foreground"
          )}
        >
          <Lock className="w-4 h-4 mr-2" />
          {t('profile.security')}
        </button>
      </div>

      {/* Forms Area */}
      <div className="grid grid-cols-1 gap-6">
        {activeTab === 'info' ? (
          <motion.div initial={{ opacity: 0, y: 10 }} animate={{ opacity: 1, y: 0 }}>
            <Card className="p-5 sm:p-8">
              <div className="flex items-center mb-8">
                <div className="p-3 rounded-2xl bg-blue-500/10 border border-blue-500/20 mr-4">
                  <UserIcon className="w-6 h-6 text-blue-400" />
                </div>
                <div>
                  <h3 className="text-xl font-bold text-foreground">{t('profile.basic_info')}</h3>
                  <p className="text-sm text-foreground/40">{t('profile.basic_desc')}</p>
                </div>
              </div>

              <form onSubmit={handleProfileSubmit} className="space-y-6">
                <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
                  <div className="space-y-2">
                    <label className="text-xs font-bold text-foreground/40 uppercase tracking-widest pl-1">
                      {t('profile.uid')}
                    </label>
                    <div className="relative">
                      <Input
                        value={user?.id}
                        disabled
                        className="bg-foreground/5 border-foreground/10 h-12 rounded-xl text-foreground/40 cursor-not-allowed pl-10"
                      />
                      <Fingerprint className="w-4 h-4 absolute left-3.5 top-4 text-foreground/20" />
                    </div>
                  </div>
                  <div className="space-y-2">
                    <label className="text-xs font-bold text-foreground/40 uppercase tracking-widest pl-1">
                      {t('profile.username')}
                    </label>
                    <div className="relative">
                      <Input
                        value={user?.username}
                        disabled
                        className="bg-foreground/5 border-foreground/10 h-12 rounded-xl text-foreground/40 cursor-not-allowed pl-10"
                      />
                      <UserIcon className="w-4 h-4 absolute left-3.5 top-4 text-foreground/20" />
                    </div>
                  </div>
                  <div className="space-y-2">
                    <label className="text-xs font-bold text-foreground/40 uppercase tracking-widest pl-1">
                      {t('profile.full_name')}
                    </label>
                    <Input
                      value={formData.fullName}
                      onChange={e => setFormData({ ...formData, fullName: e.target.value })}
                      className="bg-foreground/5 border-foreground/10 h-12 rounded-xl focus:bg-foreground/10 transition-all font-medium text-foreground"
                      placeholder="Nhập họ tên đầy đủ"
                    />
                  </div>
                  <div className="space-y-2">
                    <label className="text-xs font-bold text-foreground/40 uppercase tracking-widest pl-1">
                      {t('profile.phone')}
                    </label>
                    <div className="relative">
                      <Input
                        value={formData.phone}
                        onChange={e => setFormData({ ...formData, phone: e.target.value })}
                        className="bg-foreground/5 border-foreground/10 h-12 rounded-xl focus:bg-foreground/10 transition-all pl-10 font-medium text-foreground"
                        placeholder="09xx xxx xxx"
                      />
                      <Phone className="w-4 h-4 absolute left-3.5 top-4 text-blue-400/60" />
                    </div>
                  </div>
                  <div className="space-y-2 md:col-span-2">
                    <label className="text-xs font-bold text-foreground/40 uppercase tracking-widest pl-1">
                      {t('profile.email')}
                    </label>
                    <div className="relative">
                      <Input
                        type="email"
                        value={formData.email}
                        onChange={e => setFormData({ ...formData, email: e.target.value })}
                        className="bg-foreground/5 border-foreground/10 h-12 rounded-xl focus:bg-foreground/10 transition-all pl-10 font-medium text-foreground"
                        placeholder="example@donga.edu.vn"
                      />
                      <Mail className="w-4 h-4 absolute left-3.5 top-4 text-blue-400/60" />
                    </div>
                  </div>
                </div>

                <div className="pt-4 border-t border-foreground/5 flex justify-end">
                  <Button
                    type="submit"
                    className="px-8 h-12 bg-blue-600 hover:bg-blue-500 text-white shadow-xl shadow-blue-500/20 rounded-xl flex items-center"
                    disabled={updateProfileMutation.isPending}
                  >
                    {updateProfileMutation.isPending ? (
                      <div className="w-5 h-5 border-2 border-foreground/20 border-t-white rounded-full animate-spin mr-2" />
                    ) : (
                      <Save className="w-5 h-5 mr-2" />
                    )}
                    Lưu thay đổi
                  </Button>
                </div>
              </form>
            </Card>

            {/* Detailed Info Card */}
            {user?.profileDetails && (
              <Card className="p-8 mt-6 overflow-hidden relative">
                <div className="absolute top-0 right-0 w-32 h-32 bg-blue-500/5 rounded-full -mr-16 -mt-16 blur-2xl" />

                <div className="flex items-center mb-8">
                  <div className="p-3 rounded-2xl bg-indigo-500/10 border border-indigo-500/20 mr-4">
                    <Library className="w-6 h-6 text-indigo-400" />
                  </div>
                  <div>
                    <h3 className="text-xl font-bold text-foreground">
                      {user.profileDetails.type === 'STUDENT' ? t('profile.academic_info') : t('profile.staff_info')}
                    </h3>
                    <p className="text-sm text-foreground/40">{t('profile.academic_desc')}</p>
                  </div>
                </div>

                <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-8">
                  {/* Common: Code */}
                  <div className="space-y-1">
                    <p className="text-xs font-bold text-foreground/30 uppercase tracking-widest pl-1">
                      {user.profileDetails.type === 'STUDENT' ? t('profile.mssv') : t('profile.employee_code')}
                    </p>
                    <div className="flex items-center p-3 rounded-xl bg-foreground/5 border border-foreground/10 group hover:border-blue-500/30 transition-colors">
                      <Shield className="w-4 h-4 mr-3 text-blue-400/60" />
                      <span className="text-sm font-mono text-foreground/80">{user.profileDetails.code}</span>
                    </div>
                  </div>

                  {/* Common: Department */}
                  {user.profileDetails.departmentName && (
                    <div className="space-y-1">
                      <p className="text-xs font-bold text-foreground/30 uppercase tracking-widest pl-1">{t('profile.department')}</p>
                      <div className="flex items-center p-3 rounded-xl bg-foreground/5 border border-foreground/10 group hover:border-blue-500/30 transition-colors">
                        <Library className="w-4 h-4 mr-3 text-blue-400/60" />
                        <span className="text-sm text-foreground/80">{user.profileDetails.departmentName}</span>
                      </div>
                    </div>
                  )}

                  {/* Student Only: Major */}
                  {user.profileDetails.type === 'STUDENT' && user.profileDetails.majorName && (
                    <div className="space-y-1">
                      <p className="text-xs font-bold text-foreground/30 uppercase tracking-widest pl-1">{t('profile.major')}</p>
                      <div className="flex items-center p-3 rounded-xl bg-foreground/5 border border-foreground/10 group hover:border-blue-500/30 transition-colors">
                        <Users className="w-4 h-4 mr-3 text-blue-400/60" />
                        <span className="text-sm text-foreground/80">{user.profileDetails.majorName}</span>
                      </div>
                    </div>
                  )}

                  {/* Student Only: Class */}
                  {user.profileDetails.type === 'STUDENT' && user.profileDetails.className && (
                    <div className="space-y-1">
                      <p className="text-xs font-bold text-foreground/30 uppercase tracking-widest pl-1">{t('profile.class')}</p>
                      <div className="flex items-center p-3 rounded-xl bg-foreground/5 border border-foreground/10 group hover:border-blue-500/30 transition-colors">
                        <Users className="w-4 h-4 mr-3 text-blue-400/60" />
                        <span className="text-sm text-foreground/80">{user.profileDetails.className}</span>
                      </div>
                    </div>
                  )}

                  {/* Student Only: Cohort */}
                  {user.profileDetails.type === 'STUDENT' && user.profileDetails.cohort && (
                    <div className="space-y-1">
                      <p className="text-xs font-bold text-foreground/30 uppercase tracking-widest pl-1">{t('profile.cohort')}</p>
                      <div className="flex items-center p-3 rounded-xl bg-foreground/5 border border-foreground/10 group hover:border-blue-500/30 transition-colors">
                        <XCircle className="w-4 h-4 mr-3 text-blue-400/60" />
                        <span className="text-sm text-foreground/80">{user.profileDetails.cohort}</span>
                      </div>
                    </div>
                  )}

                  {/* Staff Only: Positions */}
                  {user.profileDetails.type === 'STAFF' && user.profileDetails.positions && (
                    <div className="space-y-1 lg:col-span-2">
                      <p className="text-xs font-bold text-foreground/30 uppercase tracking-widest pl-1">{t('profile.position')}</p>
                      <div className="flex flex-wrap gap-2 p-3 rounded-xl bg-foreground/5 border border-foreground/10 group hover:border-blue-500/30 transition-colors">
                        {user.profileDetails.positions.map((p, idx) => (
                          <span key={idx} className="px-2 py-1 bg-blue-500/10 border border-blue-500/20 rounded-lg text-xs font-bold text-blue-400">
                            {p}
                          </span>
                        ))}
                      </div>
                    </div>
                  )}
                </div>
              </Card>
            )}
          </motion.div>
        ) : (
          <motion.div initial={{ opacity: 0, y: 10 }} animate={{ opacity: 1, y: 0 }}>
            <Card className="p-8">
              <div className="flex items-center mb-8">
                <div className="p-3 rounded-2xl bg-orange-500/10 border border-orange-500/20 mr-4">
                  <Key className="w-6 h-6 text-orange-400" />
                </div>
                <div>
                  <h3 className="text-xl font-bold text-foreground">{t('profile.change_password')}</h3>
                  <p className="text-sm text-foreground/40">{t('profile.password_desc')}</p>
                </div>
              </div>

              <form onSubmit={handlePasswordSubmit} className="space-y-6 max-w-xl">
                <div className="space-y-2">
                  <label className="text-xs font-bold text-foreground/40 uppercase tracking-widest pl-1">
                    {t('profile.old_password')}
                  </label>
                  <Input
                    type="password"
                    value={passwordData.oldPassword}
                    onChange={e => setPasswordData({ ...passwordData, oldPassword: e.target.value })}
                    className="bg-foreground/5 border-foreground/10 h-12 rounded-xl focus:bg-foreground/10 transition-all text-foreground"
                    placeholder="••••••••"
                  />
                </div>

                <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
                  <div className="space-y-2">
                    <label className="text-xs font-bold text-foreground/40 uppercase tracking-widest pl-1">
                      {t('profile.new_password')}
                    </label>
                    <Input
                      type="password"
                      value={passwordData.newPassword}
                      onChange={e => setPasswordData({ ...passwordData, newPassword: e.target.value })}
                      className="bg-foreground/5 border-foreground/10 h-12 rounded-xl focus:bg-foreground/10 transition-all text-foreground"
                      placeholder="••••••••"
                    />
                  </div>
                  <div className="space-y-2">
                    <label className="text-xs font-bold text-foreground/40 uppercase tracking-widest pl-1">
                      {t('profile.confirm_password')}
                    </label>
                    <Input 
                      type="password"
                      value={passwordData.confirmPassword}
                      onChange={e => setPasswordData({ ...passwordData, confirmPassword: e.target.value })}
                      className="bg-foreground/5 border-foreground/10 h-12 rounded-xl focus:bg-foreground/10 transition-all text-foreground"
                      placeholder="••••••••"
                    />
                  </div>
                </div>

                <div className="pt-4 border-t border-foreground/5 flex justify-end">
                  <Button
                    type="submit"
                    className="px-8 h-12 bg-orange-600 hover:bg-orange-500 text-foreground shadow-xl shadow-orange-500/20 rounded-xl flex items-center"
                    disabled={changePasswordMutation.isPending}
                  >
                    {changePasswordMutation.isPending ? (
                      <div className="w-5 h-5 border-2 border-foreground/20 border-t-white rounded-full animate-spin mr-2" />
                    ) : (
                      <Key className="w-5 h-5 mr-2" />
                    )}
                    {t('profile.change_password')}
                  </Button>
                </div>
              </form>
            </Card>
          </motion.div>
        )}
      </div>
    </div>
  );
}
