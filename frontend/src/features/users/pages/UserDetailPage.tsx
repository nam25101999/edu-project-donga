import { useState } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { useQuery } from '@tanstack/react-query';
import { cn } from '@/lib/utils';
import { 
  User as UserIcon, 
  Mail, 
  Phone, 
  Shield, 
  MapPin, 
  Building2, 
  GraduationCap, 
  BookOpen,
  Briefcase,
  ArrowLeft,
  Loader2,
  LayoutList
} from 'lucide-react';
import { userService } from '@/services/userService';
import { Card } from '@/components/ui/Card';
import { Button } from '@/components/ui/Button';
import { StudentProfileTab } from '../components/StudentProfileTab';
import { StaffProfileTab } from '../components/StaffProfileTab';

export default function UserDetailPage() {
  const { id } = useParams<{ id: string }>();
  const navigate = useNavigate();
  const [activeTab, setActiveTab] = useState<'general' | 'student' | 'staff'>('general');

  const { data: user, isLoading, error } = useQuery({
    queryKey: ['user', id],
    queryFn: () => userService.getById(id!),
    enabled: !!id,
  });

  if (isLoading) {
    return (
      <div className="flex h-[50vh] w-full items-center justify-center">
        <Loader2 className="h-8 w-8 animate-spin text-blue-500" />
      </div>
    );
  }

  if (error || !user) {
    return (
      <div className="flex flex-col h-[50vh] w-full items-center justify-center space-y-4">
        <p className="text-foreground/60">Không tìm thấy thông tin người dùng.</p>
        <Button variant="outline" onClick={() => navigate('/users')}>
          <ArrowLeft className="w-4 h-4 mr-2" />
          Quay lại danh sách
        </Button>
      </div>
    );
  }

  const profile = user.profileDetails;
  const isStudent = profile?.type === 'STUDENT';
  const isStaff = profile?.type === 'STAFF';
  const hasProfileTab = isStudent || isStaff;

  return (
    <div className="space-y-6 animate-in fade-in slide-in-from-bottom-4 duration-500">
      {/* Header Actions */}
      <div className="flex flex-col sm:flex-row sm:items-center justify-between gap-4">
        <div className="flex items-center gap-4">
          <Button 
            variant="outline" 
            onClick={() => navigate('/users')}
            className="border-foreground/10 hover:bg-foreground/5"
          >
            <ArrowLeft className="w-4 h-4 mr-2" />
            Quay lại
          </Button>
          <h2 className="text-xl font-bold text-foreground">Chi tiết người dùng</h2>
        </div>

        {hasProfileTab && (
          <div className="flex items-center p-1 bg-foreground/5 border border-foreground/10 rounded-2xl w-fit backdrop-blur-xl">
            <button
              onClick={() => setActiveTab('general')}
              className={cn(
                "flex items-center px-6 py-2.5 rounded-xl text-sm font-bold transition-all duration-300",
                activeTab === 'general' 
                  ? "bg-blue-600 text-white shadow-[0_0_15px_rgba(59,130,246,0.2)]" 
                  : "text-foreground/40 hover:text-foreground/60 hover:bg-foreground/5"
              )}
            >
              <UserIcon className="w-4 h-4 mr-2" />
              Tài khoản
            </button>
            {isStudent && (
              <button
                onClick={() => setActiveTab('student')}
                className={cn(
                  "flex items-center px-6 py-2.5 rounded-xl text-sm font-bold transition-all duration-300",
                  activeTab === 'student' 
                    ? "bg-blue-600 text-white shadow-[0_0_15px_rgba(59,130,246,0.2)]" 
                    : "text-foreground/40 hover:text-foreground/60 hover:bg-foreground/5"
                )}
              >
                <LayoutList className="w-4 h-4 mr-2" />
                Hồ sơ Sinh viên
              </button>
            )}
            {isStaff && (
              <button
                onClick={() => setActiveTab('staff')}
                className={cn(
                  "flex items-center px-6 py-2.5 rounded-xl text-sm font-bold transition-all duration-300",
                  activeTab === 'staff' 
                    ? "bg-emerald-600 text-foreground shadow-[0_0_15px_rgba(16,185,129,0.2)]" 
                    : "text-foreground/40 hover:text-foreground/60 hover:bg-foreground/5"
                )}
              >
                <Briefcase className="w-4 h-4 mr-2" />
                Hồ sơ Giảng viên
              </button>
            )}
          </div>
        )}
      </div>

      <Card className="p-8 backdrop-blur-sm border-foreground/10 shadow-2xl max-w-4xl mx-auto">
        {activeTab === 'general' ? (
          <div className="space-y-8 py-2">
            {/* Header Profile */}
            <div className="flex items-start gap-6">
              <div className="relative group">
                <div className="w-24 h-24 rounded-3xl bg-gradient-to-br from-blue-600 to-indigo-600 flex items-center justify-center text-3xl font-bold text-foreground shadow-2xl overflow-hidden">
                  {user.fullName.charAt(0)}
                  <div className="absolute inset-0 bg-foreground/10 opacity-0 group-hover:opacity-100 transition-opacity" />
                </div>
                <div className={cn(
                  "absolute -bottom-2 -right-2 w-8 h-8 rounded-xl border-4 border-[#1a1c2e] flex items-center justify-center shadow-lg",
                  user.active ? "bg-green-500" : "bg-red-500"
                )}>
                  {user.active ? <Shield className="w-4 h-4 text-foreground" /> : <XCircle className="w-4 h-4 text-foreground" />}
                </div>
              </div>
              
              <div className="flex-1 space-y-2">
                <div className="flex items-center gap-3">
                  <h3 className="text-2xl font-bold text-foreground">{user.fullName}</h3>
                  <span className="px-2 py-0.5 rounded-lg bg-blue-500/10 text-blue-400 text-[10px] font-bold uppercase tracking-wider border border-blue-500/20">
                    {profile?.type || 'USER'}
                  </span>
                </div>
                <p className="text-foreground/40 flex items-center gap-2">
                  <UserIcon className="w-4 h-4" />
                  @{user.username}
                </p>
                <div className="flex flex-wrap gap-2 pt-1">
                  {user.roles.map(role => (
                    <span key={role.id} className="px-3 py-1 rounded-lg bg-foreground/5 border border-foreground/10 text-foreground/60 text-xs font-semibold">
                      {role.name}
                    </span>
                  ))}
                </div>
              </div>
            </div>

            <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
              {/* Contact Info */}
              <div className="space-y-4">
                <h4 className="text-xs font-bold text-blue-400 uppercase tracking-widest flex items-center gap-2">
                  <Phone className="w-3.5 h-3.5" />
                  Thông tin liên hệ
                </h4>
                <div className="space-y-3 p-4 bg-foreground/[0.02] border border-foreground/5 rounded-2xl">
                  <div className="flex items-center gap-3 group">
                    <Mail className="w-4 h-4 text-foreground/20 group-hover:text-foreground/60 transition-colors" />
                    <span className="text-sm text-foreground/70">{user.email}</span>
                  </div>
                  <div className="flex items-center gap-3 group">
                    <Phone className="w-4 h-4 text-foreground/20 group-hover:text-foreground/60 transition-colors" />
                    <span className="text-sm text-foreground/70">{user.phone || 'Chưa cập nhật'}</span>
                  </div>
                  {/* @ts-ignore */}
                  {profile?.location && (
                    <div className="flex items-center gap-3 group">
                      <MapPin className="w-4 h-4 text-foreground/20 group-hover:text-foreground/60 transition-colors" />
                      {/* @ts-ignore */}
                      <span className="text-sm text-foreground/70">{profile.location}</span>
                    </div>
                  )}
                </div>
              </div>

              {/* Type Specific Info */}
              <div className="space-y-4">
                <h4 className="text-xs font-bold text-emerald-400 uppercase tracking-widest flex items-center gap-2">
                  <Briefcase className="w-3.5 h-3.5" />
                  Chi tiết đơn vị
                </h4>
                <div className="space-y-3 p-4 bg-foreground/[0.02] border border-foreground/5 rounded-2xl">
                  <div className="flex items-start gap-3">
                    <Building2 className="w-4 h-4 text-foreground/20 mt-0.5" />
                    <div>
                      <p className="text-[10px] text-foreground/30 uppercase font-bold tracking-wider">Khoa / Phòng ban</p>
                      <p className="text-sm text-foreground/80">{profile?.departmentName || 'Không có dữ liệu'}</p>
                    </div>
                  </div>

                  {isStudent && (
                    <>
                      <div className="flex items-start gap-3">
                        <BookOpen className="w-4 h-4 text-foreground/20 mt-0.5" />
                        <div>
                          <p className="text-[10px] text-foreground/30 uppercase font-bold tracking-wider">Ngành học</p>
                          <p className="text-sm text-foreground/80">{profile?.majorName || 'N/A'}</p>
                        </div>
                      </div>
                      <div className="flex items-start gap-3">
                        <GraduationCap className="w-4 h-4 text-foreground/20 mt-0.5" />
                        <div>
                          <p className="text-[10px] text-foreground/30 uppercase font-bold tracking-wider">Lớp / Khóa</p>
                          <p className="text-sm text-foreground/80">{profile?.className} - {profile?.cohort || 'N/A'}</p>
                        </div>
                      </div>
                    </>
                  )}

                  {isStaff && profile?.positions && (
                    <div className="flex items-start gap-3">
                      <Briefcase className="w-4 h-4 text-foreground/20 mt-0.5" />
                      <div>
                        <p className="text-[10px] text-foreground/30 uppercase font-bold tracking-wider">Chức vụ - Vị trí</p>
                        <div className="flex flex-wrap gap-1 mt-1">
                          {(profile.positions as string[]).map((pos, idx) => (
                            <span key={idx} className="text-xs text-foreground/70 bg-foreground/5 px-2 py-0.5 rounded border border-foreground/5">
                              {pos}
                            </span>
                          ))}
                        </div>
                      </div>
                    </div>
                  )}
                </div>
              </div>
            </div>

            {/* System Info */}
            <div className="pt-6 border-t border-foreground/5 grid grid-cols-2 gap-8 text-[10px] font-mono text-foreground/20">
              <div className="flex flex-col gap-1">
                <span>MÃ ĐỊNH DANH HỆ THỐNG:</span>
                <span className="text-foreground/40">{user.id}</span>
              </div>
              <div className="flex flex-col gap-1 text-right">
                <span>NGÀY TẠO TÀI KHOẢN:</span>
                {/* @ts-ignore */}
                <span className="text-foreground/40">{user.createdAt ? new Date(user.createdAt).toLocaleString() : 'N/A'}</span>
              </div>
            </div>
          </div>
        ) : activeTab === 'student' && isStudent ? (
          <StudentProfileTab studentCode={profile!.code} />
        ) : activeTab === 'staff' && isStaff ? (
          <StaffProfileTab employeeCode={profile!.code} />
        ) : null}
      </Card>
    </div>
  );
}

const XCircle = ({ className }: { className?: string }) => (
  <svg className={className} fill="none" viewBox="0 0 24 24" stroke="currentColor">
    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M10 14l2-2m0 0l2-2m-2 2l-2-2m2 2l2 2m7-2a9 9 0 11-18 0 9 9 0 0118 0z" />
  </svg>
);
