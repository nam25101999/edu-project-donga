import { useState, useEffect } from 'react';
import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query';
import { studentService, type Student } from '@/services/studentService';
import { Button } from '@/components/ui/Button';
import { Input } from '@/components/ui/Input';
import { Loader2, Edit2, Save, X } from 'lucide-react';
import toast from 'react-hot-toast';

interface StudentProfileTabProps {
  studentCode: string;
}

export function StudentProfileTab({ studentCode }: StudentProfileTabProps) {
  const [isEditing, setIsEditing] = useState(false);
  const [formData, setFormData] = useState<Partial<Student>>({});
  const queryClient = useQueryClient();

  const { data: student, isLoading, error } = useQuery({
    queryKey: ['student', studentCode],
    queryFn: () => studentService.getByCode(studentCode),
    enabled: !!studentCode,
  });

  useEffect(() => {
    if (student && !isEditing) {
      setFormData(student);
    }
  }, [student, isEditing]);

  const updateMutation = useMutation({
    mutationFn: (data: Partial<Student>) => studentService.update(student!.id, data),
    onSuccess: () => {
      toast.success('Cập nhật thông tin sinh viên thành công');
      setIsEditing(false);
      queryClient.invalidateQueries({ queryKey: ['student', studentCode] });
    },
    onError: (error: any) => {
      toast.error(error.response?.data?.message || 'Có lỗi xảy ra khi cập nhật');
    }
  });

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    updateMutation.mutate(formData);
  };

  const handleCancel = () => {
    setFormData(student || {});
    setIsEditing(false);
  };

  if (isLoading) {
    return (
      <div className="flex h-32 w-full items-center justify-center">
        <Loader2 className="h-6 w-6 animate-spin text-blue-500" />
      </div>
    );
  }

  if (error || !student) {
    return (
      <div className="flex h-32 w-full items-center justify-center text-foreground/40">
        Không tải được dữ liệu sinh viên.
      </div>
    );
  }

  return (
    <div className="space-y-6">
      <div className="flex items-center justify-between">
        <h3 className="text-lg font-bold text-foreground">Hồ sơ Sinh viên</h3>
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
              className="h-8 px-3 bg-blue-600 hover:bg-blue-500 text-white"
            >
              {updateMutation.isPending ? <Loader2 className="w-3.5 h-3.5 mr-2 animate-spin" /> : <Save className="w-3.5 h-3.5 mr-2" />}
              Lưu
            </Button>
          </div>
        )}
      </div>

      <form className="grid grid-cols-1 md:grid-cols-2 gap-x-8 gap-y-6 p-6 bg-foreground/[0.02] border border-foreground/5 rounded-2xl">
        <div className="space-y-2">
          <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">Mã sinh viên (MSSV)</label>
          <Input value={student.code} disabled className="bg-foreground/5 border-foreground/10" />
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
            className="w-full h-10 bg-foreground/5 border border-foreground/10 rounded-lg px-3 text-sm text-foreground focus:outline-none focus:ring-2 focus:ring-blue-500/50 disabled:opacity-50"
          >
            <option value="" className="bg-[#1A1A1B]">Chưa cập nhật</option>
            <option value="Nam" className="bg-[#1A1A1B]">Nam</option>
            <option value="Nữ" className="bg-[#1A1A1B]">Nữ</option>
            <option value="Khác" className="bg-[#1A1A1B]">Khác</option>
          </select>
        </div>

        <div className="space-y-2">
          <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">CMND / CCCD</label>
          <Input 
            value={formData.identificationNumber || ''} 
            onChange={e => setFormData({ ...formData, identificationNumber: e.target.value })}
            disabled={!isEditing} 
            className="bg-foreground/5 border-foreground/10 text-foreground disabled:opacity-50" 
          />
        </div>

        <div className="space-y-2">
          <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">Ngày cấp</label>
          <Input 
            type="date"
            value={formData.dateOfIssue || ''} 
            onChange={e => setFormData({ ...formData, dateOfIssue: e.target.value })}
            disabled={!isEditing} 
            className="bg-foreground/5 border-foreground/10 text-foreground disabled:opacity-50" 
          />
        </div>

        <div className="space-y-2">
          <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">Nơi cấp</label>
          <Input 
            value={formData.cardPlace || ''} 
            onChange={e => setFormData({ ...formData, cardPlace: e.target.value })}
            disabled={!isEditing} 
            className="bg-foreground/5 border-foreground/10 text-foreground disabled:opacity-50" 
          />
        </div>

        <div className="space-y-2">
          <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">Khóa học</label>
          <Input 
            value={formData.cohort || ''} 
            onChange={e => setFormData({ ...formData, cohort: e.target.value })}
            disabled={!isEditing} 
            className="bg-foreground/5 border-foreground/10 text-foreground disabled:opacity-50" 
            placeholder="VD: K22"
          />
        </div>

        <div className="space-y-2 md:col-span-2">
          <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">Quê quán</label>
          <Input 
            value={formData.address || ''} 
            onChange={e => setFormData({ ...formData, address: e.target.value })}
            disabled={!isEditing} 
            className="bg-foreground/5 border-foreground/10 text-foreground disabled:opacity-50" 
          />
        </div>

        <div className="space-y-2 md:col-span-2">
          <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">Nơi ở hiện tại</label>
          <Input 
            value={formData.currentAddress || ''} 
            onChange={e => setFormData({ ...formData, currentAddress: e.target.value })}
            disabled={!isEditing} 
            className="bg-foreground/5 border-foreground/10 text-foreground disabled:opacity-50" 
          />
        </div>
      </form>
    </div>
  );
}
