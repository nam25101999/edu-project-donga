import { Modal } from '@/components/ui/Modal';
import { cn } from '@/lib/utils';
import { 
  User as UserIcon, 
  Mail, 
  Phone, 
  Calendar, 
  Shield, 
  MapPin, 
  Building2, 
  GraduationCap, 
  BookOpen,
  Briefcase
} from 'lucide-react';
import type { User } from '@/services/userService';

interface UserProfileModalProps {
  isOpen: boolean;
  onClose: () => void;
  user: User | null;
}

export const UserProfileModal = ({ isOpen, onClose, user }: UserProfileModalProps) => {
  if (!user) return null;

  const profile = user.profileDetails;

  return (
    <Modal
      isOpen={isOpen}
      onClose={onClose}
      title="Hồ sơ chi tiết"
      className="max-w-3xl"
    >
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
              {profile?.location && (
                <div className="flex items-center gap-3 group">
                  <MapPin className="w-4 h-4 text-foreground/20 group-hover:text-foreground/60 transition-colors" />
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

              {profile?.type === 'STUDENT' && (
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

              {profile?.type === 'STAFF' && profile?.positions && (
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
            <span className="text-foreground/40">{user.createdAt ? new Date(user.createdAt).toLocaleString() : 'N/A'}</span>
          </div>
        </div>
      </div>
    </Modal>
  );
};

const XCircle = ({ className }: { className?: string }) => (
  <svg className={className} fill="none" viewBox="0 0 24 24" stroke="currentColor">
    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M10 14l2-2m0 0l2-2m-2 2l-2-2m2 2l2 2m7-2a9 9 0 11-18 0 9 9 0 0118 0z" />
  </svg>
);
