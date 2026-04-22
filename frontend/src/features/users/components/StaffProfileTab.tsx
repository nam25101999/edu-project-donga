import { useState, useEffect } from 'react';
import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query';
import { staffService, type Employee, type EmployeeRequest } from '@/services/staffService';
import { Button } from '@/components/ui/Button';
import { Input } from '@/components/ui/Input';
import { Loader2, Edit2, Save, X, GraduationCap, Briefcase, FileText, Building2, Plus, Trash2 } from 'lucide-react';
import toast from 'react-hot-toast';

interface StaffProfileTabProps {
  employeeCode: string;
}

export function StaffProfileTab({ employeeCode }: StaffProfileTabProps) {
  const [isEditing, setIsEditing] = useState(false);
  const [formData, setFormData] = useState<Partial<EmployeeRequest>>({});
  const [selectedPositionIds, setSelectedPositionIds] = useState<string[]>([]);
  const [newPositionId, setNewPositionId] = useState('');
  const queryClient = useQueryClient();

  const { data: employee, isLoading, error } = useQuery({
    queryKey: ['employee-profile', employeeCode],
    queryFn: () => staffService.getByCode(employeeCode),
    enabled: !!employeeCode,
  });

  const { data: departments = [] } = useQuery({
    queryKey: ['departments-list'],
    queryFn: () => staffService.getDepartments(),
  });

  const { data: allPositions = [] } = useQuery({
    queryKey: ['positions-list'],
    queryFn: () => staffService.getPositions(),
  });

  useEffect(() => {
    if (employee && !isEditing) {
      setFormData({
        employeeCode: employee.employeeCode,
        fullName: employee.fullName,
        email: employee.email,
        phone: employee.phone,
        dateOfBirth: employee.dateOfBirth,
        gender: employee.gender,
        address: employee.address,
        departmentId: employee.department?.id,
        hireDate: employee.hireDate,
        contractType: employee.contractType,
        salaryCoefficient: employee.salaryCoefficient,
        academicDegree: employee.academicDegree,
        academicTitle: employee.academicTitle,
        specialization: employee.specialization,
      });
      const posIds = (employee.employeePositions || []).map((ep: any) => ep.position?.id).filter(Boolean);
      setSelectedPositionIds(posIds);
    }
  }, [employee, isEditing]);

  const updateMutation = useMutation({
    mutationFn: (data: Partial<EmployeeRequest>) => staffService.update(employee!.id, data),
    onSuccess: () => {
      toast.success('Cập nhật hồ sơ giảng viên thành công');
      setIsEditing(false);
      queryClient.invalidateQueries({ queryKey: ['employee-profile', employeeCode] });
    },
    onError: (error: any) => {
      toast.error(error.response?.data?.message || 'Có lỗi xảy ra khi cập nhật');
    }
  });

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    updateMutation.mutate({
      ...formData,
      positionIds: selectedPositionIds,
    });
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
        departmentId: employee.department?.id,
        hireDate: employee.hireDate,
        contractType: employee.contractType,
        salaryCoefficient: employee.salaryCoefficient,
        academicDegree: employee.academicDegree,
        academicTitle: employee.academicTitle,
        specialization: employee.specialization,
      });
      const posIds = (employee.employeePositions || []).map((ep: any) => ep.position?.id).filter(Boolean);
      setSelectedPositionIds(posIds);
    }
    setIsEditing(false);
  };

  const handleAddPosition = () => {
    if (newPositionId && !selectedPositionIds.includes(newPositionId)) {
      setSelectedPositionIds(prev => [...prev, newPositionId]);
      setNewPositionId('');
    }
  };

  const handleRemovePosition = (posId: string) => {
    setSelectedPositionIds(prev => prev.filter(id => id !== posId));
  };

  if (isLoading) {
    return (
      <div className="flex h-32 w-full items-center justify-center">
        <Loader2 className="h-6 w-6 animate-spin text-emerald-500" />
      </div>
    );
  }

  if (error || !employee) {
    return (
      <div className="flex h-32 w-full items-center justify-center text-foreground/40">
        Không tải được dữ liệu giảng viên.
      </div>
    );
  }

  const selectClass = "w-full h-10 bg-foreground/5 border border-foreground/10 rounded-lg px-3 text-sm text-foreground focus:outline-none focus:ring-2 focus:ring-emerald-500/50 disabled:opacity-50";

  // Get position name by id from allPositions
  const getPositionName = (id: string) => {
    const pos = allPositions.find((p: any) => p.id === id);
    return pos ? pos.name : id;
  };
  const getPositionCode = (id: string) => {
    const pos = allPositions.find((p: any) => p.id === id);
    return pos ? pos.code : '';
  };

  // Available positions = all positions minus already selected
  const availablePositions = allPositions.filter((p: any) => !selectedPositionIds.includes(p.id));

  return (
    <div className="space-y-6">
      <div className="flex items-center justify-between">
        <h3 className="text-lg font-bold text-foreground">Hồ sơ Giảng viên</h3>
        {!isEditing ? (
          <Button onClick={() => setIsEditing(true)} variant="outline" className="h-8 px-3 border-foreground/10 hover:bg-foreground/5">
            <Edit2 className="w-3.5 h-3.5 mr-2" />
            Chỉnh sửa
          </Button>
        ) : (
          <div className="flex gap-2">
            <Button onClick={handleCancel} variant="ghost" className="h-8 px-3 text-foreground/40 hover:text-foreground">
              <X className="w-3.5 h-3.5 mr-2" />
              Hủy
            </Button>
            <Button
              onClick={handleSubmit}
              disabled={updateMutation.isPending}
              className="h-8 px-3 bg-emerald-600 hover:bg-emerald-500 text-white"
            >
              {updateMutation.isPending ? <Loader2 className="w-3.5 h-3.5 mr-2 animate-spin" /> : <Save className="w-3.5 h-3.5 mr-2" />}
              Lưu
            </Button>
          </div>
        )}
      </div>

      {/* Thông tin cá nhân */}
      <div>
        <h4 className="text-xs font-bold text-emerald-400 uppercase tracking-widest mb-3 flex items-center gap-2">
          <Briefcase className="w-3.5 h-3.5" />
          Thông tin cá nhân
        </h4>
        <div className="grid grid-cols-1 md:grid-cols-2 gap-x-8 gap-y-5 p-6 bg-foreground/[0.02] border border-foreground/5 rounded-2xl">
          <div className="space-y-2">
            <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">Mã nhân viên</label>
            <Input value={employee.employeeCode} disabled className="bg-foreground/5 border-foreground/10" />
          </div>
          <div className="space-y-2">
            <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">Họ và tên</label>
            <Input
              value={formData.fullName || ''}
              onChange={e => setFormData({ ...formData, fullName: e.target.value })}
              disabled={!isEditing}
              className="bg-foreground/5 border-foreground/10 text-foreground disabled:opacity-50"
            />
          </div>
          <div className="space-y-2">
            <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">Ngày sinh</label>
            <Input
              type="date"
              value={formData.dateOfBirth || ''}
              onChange={e => setFormData({ ...formData, dateOfBirth: e.target.value })}
              disabled={!isEditing}
              className="bg-foreground/5 border-foreground/10 text-foreground disabled:opacity-50"
            />
          </div>
          <div className="space-y-2">
            <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">Giới tính</label>
            <select
              value={formData.gender || ''}
              onChange={e => setFormData({ ...formData, gender: e.target.value })}
              disabled={!isEditing}
              className={selectClass}
            >
              <option value="" className="bg-[#1A1A1B]">Chưa cập nhật</option>
              <option value="1" className="bg-[#1A1A1B]">Nam</option>
              <option value="2" className="bg-[#1A1A1B]">Nữ</option>
              <option value="0" className="bg-[#1A1A1B]">Khác</option>
            </select>
          </div>
          <div className="space-y-2">
            <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">Email</label>
            <Input
              type="email"
              value={formData.email || ''}
              onChange={e => setFormData({ ...formData, email: e.target.value })}
              disabled={!isEditing}
              className="bg-foreground/5 border-foreground/10 text-foreground disabled:opacity-50"
            />
          </div>
          <div className="space-y-2">
            <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">Số điện thoại</label>
            <Input
              value={formData.phone || ''}
              onChange={e => setFormData({ ...formData, phone: e.target.value })}
              disabled={!isEditing}
              className="bg-foreground/5 border-foreground/10 text-foreground disabled:opacity-50"
            />
          </div>
          <div className="space-y-2 md:col-span-2">
            <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">Địa chỉ</label>
            <Input
              value={formData.address || ''}
              onChange={e => setFormData({ ...formData, address: e.target.value })}
              disabled={!isEditing}
              className="bg-foreground/5 border-foreground/10 text-foreground disabled:opacity-50"
            />
          </div>
        </div>
      </div>

      {/* Chuyên môn & Hợp đồng */}
      <div>
        <h4 className="text-xs font-bold text-purple-400 uppercase tracking-widest mb-3 flex items-center gap-2">
          <GraduationCap className="w-3.5 h-3.5" />
          Chuyên môn & Hợp đồng
        </h4>
        <div className="grid grid-cols-1 md:grid-cols-2 gap-x-8 gap-y-5 p-6 bg-foreground/[0.02] border border-foreground/5 rounded-2xl">
          <div className="space-y-2">
            <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">Học vị</label>
            <select
              value={formData.academicDegree || ''}
              onChange={e => setFormData({ ...formData, academicDegree: e.target.value })}
              disabled={!isEditing}
              className={selectClass}
            >
              <option value="" className="bg-[#1A1A1B]">-- Chọn --</option>
              <option value="Cử nhân" className="bg-[#1A1A1B]">Cử nhân</option>
              <option value="Thạc sĩ" className="bg-[#1A1A1B]">Thạc sĩ (ThS)</option>
              <option value="Tiến sĩ" className="bg-[#1A1A1B]">Tiến sĩ (TS)</option>
              <option value="Tiến sĩ Khoa học" className="bg-[#1A1A1B]">Tiến sĩ Khoa học (TSKH)</option>
            </select>
          </div>
          <div className="space-y-2">
            <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">Học hàm</label>
            <select
              value={formData.academicTitle || ''}
              onChange={e => setFormData({ ...formData, academicTitle: e.target.value })}
              disabled={!isEditing}
              className={selectClass}
            >
              <option value="" className="bg-[#1A1A1B]">-- Chọn --</option>
              <option value="Phó Giáo sư" className="bg-[#1A1A1B]">Phó Giáo sư (PGS)</option>
              <option value="Giáo sư" className="bg-[#1A1A1B]">Giáo sư (GS)</option>
            </select>
          </div>
          <div className="space-y-2">
            <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">Chuyên ngành</label>
            <Input
              value={formData.specialization || ''}
              onChange={e => setFormData({ ...formData, specialization: e.target.value })}
              disabled={!isEditing}
              className="bg-foreground/5 border-foreground/10 text-foreground disabled:opacity-50"
              placeholder="VD: Công nghệ phần mềm"
            />
          </div>
          <div className="space-y-2">
            <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">Ngày tuyển dụng</label>
            <Input
              type="date"
              value={formData.hireDate || ''}
              onChange={e => setFormData({ ...formData, hireDate: e.target.value })}
              disabled={!isEditing}
              className="bg-foreground/5 border-foreground/10 text-foreground disabled:opacity-50"
            />
          </div>
          <div className="space-y-2">
            <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">Loại hợp đồng</label>
            <select
              value={formData.contractType || ''}
              onChange={e => setFormData({ ...formData, contractType: e.target.value })}
              disabled={!isEditing}
              className={selectClass}
            >
              <option value="" className="bg-[#1A1A1B]">-- Chọn --</option>
              <option value="Biên chế" className="bg-[#1A1A1B]">Biên chế</option>
              <option value="Hợp đồng" className="bg-[#1A1A1B]">Hợp đồng</option>
              <option value="Thỉnh giảng" className="bg-[#1A1A1B]">Thỉnh giảng</option>
              <option value="Thử việc" className="bg-[#1A1A1B]">Thử việc</option>
            </select>
          </div>
          <div className="space-y-2">
            <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">Hệ số lương</label>
            <Input
              type="number"
              step="0.01"
              value={formData.salaryCoefficient ?? ''}
              onChange={e => setFormData({ ...formData, salaryCoefficient: Number(e.target.value) })}
              disabled={!isEditing}
              className="bg-foreground/5 border-foreground/10 text-foreground disabled:opacity-50"
              placeholder="VD: 3.50"
            />
          </div>
        </div>
      </div>

      {/* Khoa / Phòng ban trực thuộc */}
      <div>
        <h4 className="text-xs font-bold text-blue-400 uppercase tracking-widest mb-3 flex items-center gap-2">
          <Building2 className="w-3.5 h-3.5" />
          Khoa / Phòng ban trực thuộc
        </h4>
        <div className="p-6 bg-foreground/[0.02] border border-foreground/5 rounded-2xl">
          {isEditing ? (
            <div className="space-y-2">
              <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">Chọn Khoa / Phòng ban</label>
              <select
                value={formData.departmentId || ''}
                onChange={e => setFormData({ ...formData, departmentId: e.target.value })}
                className={selectClass}
              >
                <option value="" className="bg-[#1A1A1B]">-- Chưa thuộc khoa nào --</option>
                {departments.map((dept: any) => (
                  <option key={dept.id} value={dept.id} className="bg-[#1A1A1B]">
                    {dept.name} ({dept.code})
                  </option>
                ))}
              </select>
            </div>
          ) : (
            <div className="flex items-center gap-3">
              <div className="p-2.5 rounded-xl bg-blue-500/10 border border-blue-500/20">
                <Building2 className="w-4 h-4 text-blue-400" />
              </div>
              <div>
                <p className="text-sm font-bold text-foreground">
                  {employee.department?.name || 'Chưa thuộc khoa nào'}
                </p>
                {employee.department?.code && (
                  <p className="text-[10px] text-foreground/30">{employee.department.code}</p>
                )}
              </div>
            </div>
          )}
        </div>
      </div>

      {/* Chức vụ */}
      <div>
        <h4 className="text-xs font-bold text-amber-400 uppercase tracking-widest mb-3 flex items-center gap-2">
          <FileText className="w-3.5 h-3.5" />
          Chức vụ
        </h4>
        <div className="p-6 bg-foreground/[0.02] border border-foreground/5 rounded-2xl space-y-4">
          {/* Add new position (edit mode only) */}
          {isEditing && availablePositions.length > 0 && (
            <div className="flex items-end gap-3 p-4 bg-foreground/[0.03] border border-dashed border-foreground/10 rounded-xl">
              <div className="flex-1 space-y-2">
                <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">Thêm chức vụ mới</label>
                <select
                  value={newPositionId}
                  onChange={e => setNewPositionId(e.target.value)}
                  className={selectClass}
                >
                  <option value="" className="bg-[#1A1A1B]">-- Chọn chức vụ --</option>
                  {availablePositions.map((pos: any) => (
                    <option key={pos.id} value={pos.id} className="bg-[#1A1A1B]">
                      {pos.name} ({pos.code})
                    </option>
                  ))}
                </select>
              </div>
              <Button
                type="button"
                onClick={handleAddPosition}
                disabled={!newPositionId}
                className="h-10 bg-amber-600 hover:bg-amber-500 text-white disabled:opacity-30"
              >
                <Plus className="w-4 h-4 mr-1" />
                Thêm
              </Button>
            </div>
          )}

          {/* Current positions list */}
          {selectedPositionIds.length > 0 ? (
            <div className="space-y-3">
              {selectedPositionIds.map((posId, idx) => (
                <div key={posId} className="flex items-center justify-between p-3 bg-foreground/[0.03] border border-foreground/5 rounded-xl group hover:border-foreground/15 transition-colors">
                  <div className="flex items-center gap-3">
                    <div className="p-2 rounded-lg bg-amber-500/10 border border-amber-500/20">
                      <Briefcase className="w-3.5 h-3.5 text-amber-400" />
                    </div>
                    <div>
                      <p className="text-sm font-bold text-foreground">{getPositionName(posId)}</p>
                      <p className="text-[10px] text-foreground/30">{getPositionCode(posId)}</p>
                    </div>
                  </div>
                  <div className="flex items-center gap-2">
                    {allPositions.find((p: any) => p.id === posId)?.isUnique && (
                      <span className="text-[10px] font-bold text-amber-400 bg-amber-400/10 px-2 py-1 rounded-lg border border-amber-400/20">
                        Chức vụ đặc thù
                      </span>
                    )}
                    {!isEditing ? (
                      <span className="text-[10px] font-bold text-emerald-400 bg-emerald-400/10 px-2 py-1 rounded-lg border border-emerald-400/20">
                        Đương nhiệm
                      </span>
                    ) : (
                      <button
                        type="button"
                        onClick={() => handleRemovePosition(posId)}
                        className="h-8 w-8 flex items-center justify-center rounded-lg text-red-400/40 hover:text-red-400 hover:bg-red-400/10 transition-colors"
                        title="Gỡ chức vụ"
                      >
                        <Trash2 className="w-4 h-4" />
                      </button>
                    )}
                  </div>
                </div>
              ))}
            </div>
          ) : (
            <p className="text-foreground/30 text-sm text-center py-4">Chưa có thông tin chức vụ</p>
          )}
        </div>
      </div>
    </div>
  );
}
