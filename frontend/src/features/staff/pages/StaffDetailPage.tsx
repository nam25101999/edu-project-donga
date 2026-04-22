import { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query';
import { cn } from '@/lib/utils';
import {
  ArrowLeft,
  Loader2,
  User as UserIcon,
  Mail,
  Phone,
  MapPin,
  Calendar,
  GraduationCap,
  Briefcase,
  Building2,
  FileText,
  Edit3,
  Save,
  X,
  BadgeCheck,
  Clock,
  DollarSign,
  BookOpen,
  Award,
  Hash
} from 'lucide-react';
import { staffService, type Employee, type EmployeeRequest } from '@/services/staffService';
import { Card } from '@/components/ui/Card';
import { Button } from '@/components/ui/Button';
import { Input } from '@/components/ui/Input';
import { toast } from 'react-hot-toast';

type TabType = 'personal' | 'professional' | 'positions';

export default function StaffDetailPage() {
  const { id } = useParams<{ id: string }>();
  const navigate = useNavigate();
  const queryClient = useQueryClient();
  const [activeTab, setActiveTab] = useState<TabType>('personal');
  const [isEditing, setIsEditing] = useState(false);
  const [formData, setFormData] = useState<Partial<EmployeeRequest>>({});

  const { data: employee, isLoading, error } = useQuery({
    queryKey: ['employee', id],
    queryFn: () => staffService.getById(id!),
    enabled: !!id,
  });

  useEffect(() => {
    if (employee) {
      setFormData({
        employeeCode: employee.employeeCode,
        fullName: employee.fullName,
        email: employee.email,
        phone: employee.phone,
        dateOfBirth: employee.dateOfBirth,
        gender: employee.gender,
        address: employee.address,
        hireDate: employee.hireDate,
        contractType: employee.contractType,
        salaryCoefficient: employee.salaryCoefficient,
        academicDegree: employee.academicDegree,
        academicTitle: employee.academicTitle,
        specialization: employee.specialization,
      });
    }
  }, [employee]);

  const updateMutation = useMutation({
    mutationFn: (data: Partial<EmployeeRequest>) => staffService.update(id!, data),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['employee', id] });
      setIsEditing(false);
      toast.success('Cập nhật hồ sơ thành công!');
    },
    onError: () => {
      toast.error('Lỗi khi cập nhật hồ sơ');
    }
  });

  const handleSave = () => {
    updateMutation.mutate(formData);
  };

  const handleCancel = () => {
    if (employee) {
      setFormData({
        employeeCode: employee.employeeCode,
        fullName: employee.fullName,
        email: employee.email,
        phone: employee.phone,
        dateOfBirth: employee.dateOfBirth,
        gender: employee.gender,
        address: employee.address,
        hireDate: employee.hireDate,
        contractType: employee.contractType,
        salaryCoefficient: employee.salaryCoefficient,
        academicDegree: employee.academicDegree,
        academicTitle: employee.academicTitle,
        specialization: employee.specialization,
      });
    }
    setIsEditing(false);
  };

  const handleChange = (field: keyof EmployeeRequest, value: any) => {
    setFormData(prev => ({ ...prev, [field]: value }));
  };

  if (isLoading) {
    return (
      <div className="flex h-[50vh] w-full items-center justify-center">
        <Loader2 className="h-8 w-8 animate-spin text-emerald-500" />
      </div>
    );
  }

  if (error || !employee) {
    return (
      <div className="flex flex-col h-[50vh] w-full items-center justify-center space-y-4">
        <p className="text-foreground/60">Không tìm thấy hồ sơ nhân viên.</p>
        <Button variant="outline" onClick={() => navigate(-1)}>
          <ArrowLeft className="w-4 h-4 mr-2" />
          Quay lại
        </Button>
      </div>
    );
  }

  const getInitials = (name?: string) => {
    if (!name) return '?';
    const parts = name.trim().split(' ');
    if (parts.length >= 2) return parts[0][0] + parts[parts.length - 1][0];
    return name[0];
  };

  const tabs = [
    { id: 'personal' as TabType, label: 'Thông tin cá nhân', icon: UserIcon },
    { id: 'professional' as TabType, label: 'Chuyên môn & Hợp đồng', icon: Briefcase },
    { id: 'positions' as TabType, label: 'Chức vụ & Đơn vị', icon: Building2 },
  ];

  const InfoRow = ({ icon: Icon, label, value, field, type = 'text', options }: {
    icon: any; label: string; value: any; field?: keyof EmployeeRequest; type?: string;
    options?: { value: string; label: string }[];
  }) => (
    <div className="flex items-start gap-4 group py-3 border-b border-foreground/5 last:border-b-0">
      <div className="p-2.5 rounded-xl bg-foreground/5 group-hover:bg-foreground/10 transition-colors mt-0.5">
        <Icon className="w-4 h-4 text-foreground/40 group-hover:text-emerald-400 transition-colors" />
      </div>
      <div className="flex-1 min-w-0">
        <p className="text-[11px] font-bold text-foreground/30 uppercase tracking-wider mb-1">{label}</p>
        {isEditing && field ? (
          options ? (
            <select
              value={formData[field] as string || ''}
              onChange={(e) => handleChange(field, e.target.value)}
              className="w-full bg-foreground/5 border border-foreground/10 rounded-xl px-4 py-2.5 text-foreground focus:ring-2 focus:ring-emerald-500/50 focus:border-emerald-500 outline-none transition-all appearance-none text-sm"
            >
              <option value="" className="bg-[#1a1c2e]">-- Chọn --</option>
              {options.map(opt => (
                <option key={opt.value} value={opt.value} className="bg-[#1a1c2e]">{opt.label}</option>
              ))}
            </select>
          ) : (
            <Input
              type={type}
              value={formData[field] as string || ''}
              onChange={(e) => handleChange(field, type === 'number' ? Number(e.target.value) : e.target.value)}
              className="text-sm"
            />
          )
        ) : (
          <p className="text-foreground/80 text-sm font-medium">{value || <span className="text-foreground/20 italic">Chưa cập nhật</span>}</p>
        )}
      </div>
    </div>
  );

  return (
    <div className="space-y-6 animate-in fade-in slide-in-from-bottom-4 duration-500">
      {/* Header */}
      <div className="flex flex-col sm:flex-row sm:items-center justify-between gap-4">
        <div className="flex items-center gap-4">
          <Button variant="outline" onClick={() => navigate(-1)} className="border-foreground/10 hover:bg-foreground/5">
            <ArrowLeft className="w-4 h-4 mr-2" />
            Quay lại
          </Button>
          <h2 className="text-xl font-bold text-foreground">Hồ sơ Nhân viên / Giảng viên</h2>
        </div>

        <div className="flex items-center gap-2">
          {isEditing ? (
            <>
              <Button variant="outline" onClick={handleCancel} className="border-foreground/10 hover:bg-foreground/5">
                <X className="w-4 h-4 mr-2" />
                Hủy
              </Button>
              <Button
                onClick={handleSave}
                disabled={updateMutation.isPending}
                className="bg-emerald-600 hover:bg-emerald-500 text-white"
              >
                {updateMutation.isPending ? <Loader2 className="w-4 h-4 mr-2 animate-spin" /> : <Save className="w-4 h-4 mr-2" />}
                Lưu thay đổi
              </Button>
            </>
          ) : (
            <Button onClick={() => setIsEditing(true)} className="bg-foreground/10 hover:bg-foreground/20 text-foreground border border-foreground/10">
              <Edit3 className="w-4 h-4 mr-2" />
              Chỉnh sửa
            </Button>
          )}
        </div>
      </div>

      {/* Profile Header Card */}
      <Card className="p-8 backdrop-blur-sm border-foreground/10 shadow-2xl">
        <div className="flex items-start gap-6">
          <div className="relative group">
            <div className="w-24 h-24 rounded-3xl bg-gradient-to-br from-emerald-600 to-teal-600 flex items-center justify-center text-3xl font-bold text-foreground shadow-2xl overflow-hidden">
              {getInitials(employee.fullName)}
              <div className="absolute inset-0 bg-foreground/10 opacity-0 group-hover:opacity-100 transition-opacity" />
            </div>
            <div className={cn(
              "absolute -bottom-2 -right-2 w-8 h-8 rounded-xl border-4 border-[#1a1c2e] flex items-center justify-center shadow-lg",
              employee.isActive ? "bg-green-500" : "bg-red-500"
            )}>
              <BadgeCheck className="w-4 h-4 text-foreground" />
            </div>
          </div>

          <div className="flex-1 space-y-2">
            <div className="flex items-center gap-3 flex-wrap">
              <h3 className="text-2xl font-bold text-foreground">{employee.fullName}</h3>
              <span className="px-2 py-0.5 rounded-lg bg-emerald-500/10 text-emerald-400 text-[10px] font-bold uppercase tracking-wider border border-emerald-500/20">
                {employee.employeeCode}
              </span>
              {employee.academicDegree && (
                <span className="px-2 py-0.5 rounded-lg bg-purple-500/10 text-purple-400 text-[10px] font-bold uppercase tracking-wider border border-purple-500/20">
                  {employee.academicDegree}
                </span>
              )}
              {employee.academicTitle && (
                <span className="px-2 py-0.5 rounded-lg bg-amber-500/10 text-amber-400 text-[10px] font-bold uppercase tracking-wider border border-amber-500/20">
                  {employee.academicTitle}
                </span>
              )}
            </div>
            <div className="flex flex-wrap gap-4 text-sm text-foreground/40">
              {employee.email && (
                <span className="flex items-center gap-1.5">
                  <Mail className="w-3.5 h-3.5" /> {employee.email}
                </span>
              )}
              {employee.phone && (
                <span className="flex items-center gap-1.5">
                  <Phone className="w-3.5 h-3.5" /> {employee.phone}
                </span>
              )}
              {employee.specialization && (
                <span className="flex items-center gap-1.5">
                  <BookOpen className="w-3.5 h-3.5" /> {employee.specialization}
                </span>
              )}
            </div>
          </div>
        </div>
      </Card>

      {/* Tabs */}
      <div className="flex items-center p-1 bg-foreground/5 border border-foreground/10 rounded-2xl w-fit backdrop-blur-xl">
        {tabs.map((tab) => (
          <button
            key={tab.id}
            onClick={() => setActiveTab(tab.id)}
            className={cn(
              "flex items-center px-5 py-2.5 rounded-xl text-sm font-bold transition-all duration-300",
              activeTab === tab.id
                ? "bg-emerald-600 text-foreground shadow-[0_0_15px_rgba(16,185,129,0.2)]"
                : "text-foreground/40 hover:text-foreground/60 hover:bg-foreground/5"
            )}
          >
            <tab.icon className="w-4 h-4 mr-2" />
            {tab.label}
          </button>
        ))}
      </div>

      {/* Tab Content */}
      <Card className="p-8 backdrop-blur-sm border-foreground/10 shadow-2xl max-w-4xl">
        {activeTab === 'personal' && (
          <div className="space-y-1">
            <h4 className="text-xs font-bold text-emerald-400 uppercase tracking-widest flex items-center gap-2 mb-4">
              <UserIcon className="w-3.5 h-3.5" />
              Thông tin cá nhân
            </h4>
            <InfoRow icon={Hash} label="Mã nhân viên" value={employee.employeeCode} />
            <InfoRow icon={UserIcon} label="Họ và tên" value={employee.fullName} field="fullName" />
            <InfoRow icon={Calendar} label="Ngày sinh" value={employee.dateOfBirth} field="dateOfBirth" type="date" />
            <InfoRow
              icon={UserIcon}
              label="Giới tính"
              value={employee.gender === '1' ? 'Nam' : employee.gender === '2' ? 'Nữ' : employee.gender === '0' ? 'Khác' : employee.gender}
              field="gender"
              options={[
                { value: '1', label: 'Nam' },
                { value: '2', label: 'Nữ' },
                { value: '0', label: 'Khác' },
              ]}
            />
            <InfoRow icon={Mail} label="Email" value={employee.email} field="email" type="email" />
            <InfoRow icon={Phone} label="Số điện thoại" value={employee.phone} field="phone" />
            <InfoRow icon={MapPin} label="Địa chỉ" value={employee.address} field="address" />
          </div>
        )}

        {activeTab === 'professional' && (
          <div className="space-y-1">
            <h4 className="text-xs font-bold text-purple-400 uppercase tracking-widest flex items-center gap-2 mb-4">
              <GraduationCap className="w-3.5 h-3.5" />
              Chuyên môn & Hợp đồng
            </h4>
            <InfoRow
              icon={GraduationCap}
              label="Học vị"
              value={employee.academicDegree}
              field="academicDegree"
              options={[
                { value: 'Cử nhân', label: 'Cử nhân' },
                { value: 'Thạc sĩ', label: 'Thạc sĩ (ThS)' },
                { value: 'Tiến sĩ', label: 'Tiến sĩ (TS)' },
                { value: 'Tiến sĩ Khoa học', label: 'Tiến sĩ Khoa học (TSKH)' },
              ]}
            />
            <InfoRow
              icon={Award}
              label="Học hàm"
              value={employee.academicTitle}
              field="academicTitle"
              options={[
                { value: 'Phó Giáo sư', label: 'Phó Giáo sư (PGS)' },
                { value: 'Giáo sư', label: 'Giáo sư (GS)' },
              ]}
            />
            <InfoRow icon={BookOpen} label="Chuyên ngành" value={employee.specialization} field="specialization" />
            <InfoRow icon={Calendar} label="Ngày tuyển dụng" value={employee.hireDate} field="hireDate" type="date" />
            <InfoRow
              icon={FileText}
              label="Loại hợp đồng"
              value={employee.contractType}
              field="contractType"
              options={[
                { value: 'Biên chế', label: 'Biên chế' },
                { value: 'Hợp đồng', label: 'Hợp đồng' },
                { value: 'Thỉnh giảng', label: 'Thỉnh giảng' },
                { value: 'Thử việc', label: 'Thử việc' },
              ]}
            />
            <InfoRow icon={DollarSign} label="Hệ số lương" value={employee.salaryCoefficient} field="salaryCoefficient" type="number" />
            <InfoRow icon={Clock} label="Ngày bắt đầu làm việc" value={employee.startDate?.split('T')[0]} />
            <InfoRow icon={Clock} label="Ngày kết thúc" value={employee.endDate?.split('T')[0] || 'Đang làm việc'} />
          </div>
        )}

        {activeTab === 'positions' && (
          <div className="space-y-6">
            <h4 className="text-xs font-bold text-amber-400 uppercase tracking-widest flex items-center gap-2">
              <Building2 className="w-3.5 h-3.5" />
              Chức vụ & Đơn vị công tác
            </h4>

            {/* Department Info */}
            {employee.departmentId && (
              <div className="p-4 bg-foreground/[0.03] border border-foreground/5 rounded-2xl">
                <p className="text-[11px] font-bold text-foreground/30 uppercase tracking-wider mb-2">Khoa / Phòng ban trực thuộc</p>
                <p className="text-foreground/80 text-sm font-medium">{employee.departmentName || employee.departmentId}</p>
              </div>
            )}

            {/* Position History */}
            <div>
              <p className="text-[11px] font-bold text-foreground/30 uppercase tracking-wider mb-3">Lịch sử chức vụ</p>
              {employee.employeePositions && employee.employeePositions.length > 0 ? (
                <div className="space-y-3">
                  {Array.from(employee.employeePositions).map((ep: any, idx: number) => (
                    <div key={ep.id || idx} className="p-4 bg-foreground/[0.03] border border-foreground/5 rounded-2xl hover:border-foreground/20 transition-colors group">
                      <div className="flex items-center justify-between">
                        <div className="flex items-center gap-3">
                          <div className="p-2 rounded-xl bg-amber-500/10 border border-amber-500/20">
                            <Briefcase className="w-4 h-4 text-amber-400" />
                          </div>
                          <div>
                            <p className="text-foreground font-bold text-sm">
                              {ep.position?.name || ep.positionName || 'N/A'}
                            </p>
                            {ep.position?.code && (
                              <p className="text-foreground/30 text-xs font-medium">{ep.position.code}</p>
                            )}
                          </div>
                        </div>
                        <div className="text-right">
                          {ep.endDate ? (
                            <span className="text-[10px] font-bold text-foreground/30 bg-foreground/5 px-2 py-1 rounded-lg">
                              {ep.startDate?.split('T')[0]} → {ep.endDate?.split('T')[0]}
                            </span>
                          ) : (
                            <span className="text-[10px] font-bold text-emerald-400 bg-emerald-400/10 px-2 py-1 rounded-lg border border-emerald-400/20">
                              Đương nhiệm
                            </span>
                          )}
                        </div>
                      </div>
                      {(ep.description || ep.note) && (
                        <p className="text-foreground/40 text-xs mt-2 pl-12">{ep.description || ep.note}</p>
                      )}
                    </div>
                  ))}
                </div>
              ) : (
                <div className="p-6 text-center text-foreground/20 border border-dashed border-foreground/10 rounded-2xl">
                  <Briefcase className="w-8 h-8 mx-auto mb-2 opacity-50" />
                  <p className="text-sm">Chưa có thông tin chức vụ</p>
                </div>
              )}
            </div>
          </div>
        )}
      </Card>
    </div>
  );
}
