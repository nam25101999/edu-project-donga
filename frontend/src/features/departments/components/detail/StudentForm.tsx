import React, { useState, useEffect } from 'react';
import { Button } from '@/components/ui/Button';
import { User, IdCard, Calendar, GraduationCap } from 'lucide-react';
import type { Student } from '@/services/studentService';

interface StudentFormProps {
  initialData?: Partial<Student>;
  onSubmit: (data: any) => void;
  onCancel: () => void;
  loading?: boolean;
}

export const StudentForm = ({
  initialData,
  onSubmit,
  onCancel,
  loading
}: StudentFormProps) => {
  const [formData, setFormData] = useState({
    code: '',
    fullName: '',
    gender: 'Male',
    dateOfBirth: '',
    status: 'ACTIVE',
    ...initialData
  });

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    onSubmit(formData);
  };

  return (
    <form onSubmit={handleSubmit} className="space-y-6">
      <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
        {/* MSSV */}
        <div className="space-y-2">
          <label className="text-sm font-bold text-foreground/60 flex items-center gap-2">
            <IdCard className="w-4 h-4 text-blue-400" />
            MÃ SINH VIÊN (MSSV)
          </label>
          <input
            required
            type="text"
            className="w-full bg-foreground/5 border border-foreground/10 rounded-xl px-4 py-3 text-foreground focus:outline-none focus:border-blue-500/50 transition-all font-mono"
            placeholder="Ví dụ: SV001"
            value={formData.code}
            onChange={(e) => setFormData({ ...formData, code: e.target.value })}
          />
        </div>

        {/* Full Name */}
        <div className="space-y-2">
          <label className="text-sm font-bold text-foreground/60 flex items-center gap-2">
            <User className="w-4 h-4 text-blue-400" />
            HỌ VÀ TÊN
          </label>
          <input
            required
            type="text"
            className="w-full bg-foreground/5 border border-foreground/10 rounded-xl px-4 py-3 text-foreground focus:outline-none focus:border-blue-500/50 transition-all uppercase"
            placeholder="Ví dụ: NGUYỄN VĂN A"
            value={formData.fullName}
            onChange={(e) => setFormData({ ...formData, fullName: e.target.value })}
          />
        </div>

        {/* Gender */}
        <div className="space-y-2">
          <label className="text-sm font-bold text-foreground/60 flex items-center gap-2">
            <User className="w-4 h-4 text-blue-400" />
            GIỚI TÍNH
          </label>
          <select
            className="w-full bg-foreground/5 border border-foreground/10 rounded-xl px-4 py-3 text-foreground focus:outline-none focus:border-blue-500/50 transition-all"
            value={formData.gender}
            onChange={(e) => setFormData({ ...formData, gender: e.target.value })}
          >
            <option value="Male" className="bg-slate-900">Nam</option>
            <option value="Female" className="bg-slate-900">Nữ</option>
            <option value="Other" className="bg-slate-900">Khác</option>
          </select>
        </div>

        {/* DOB */}
        <div className="space-y-2">
          <label className="text-sm font-bold text-foreground/60 flex items-center gap-2">
            <Calendar className="w-4 h-4 text-blue-400" />
            NGÀY SINH
          </label>
          <input
            required
            type="date"
            className="w-full bg-foreground/5 border border-foreground/10 rounded-xl px-4 py-3 text-foreground focus:outline-none focus:border-blue-500/50 transition-all"
            value={formData.dateOfBirth}
            onChange={(e) => setFormData({ ...formData, dateOfBirth: e.target.value })}
          />
        </div>

        {/* Status */}
        <div className="space-y-2">
          <label className="text-sm font-bold text-foreground/60 flex items-center gap-2">
            <GraduationCap className="w-4 h-4 text-blue-400" />
            TRẠNG THÁI
          </label>
          <select
            className="w-full bg-foreground/5 border border-foreground/10 rounded-xl px-4 py-3 text-foreground focus:outline-none focus:border-blue-500/50 transition-all"
            value={formData.status}
            onChange={(e) => setFormData({ ...formData, status: e.target.value })}
          >
            <option value="ACTIVE" className="bg-slate-900">Đang học</option>
            <option value="INACTIVE" className="bg-slate-900">Nghỉ học/Đình chỉ</option>
            <option value="GRADUATED" className="bg-slate-900">Đã tốt nghiệp</option>
          </select>
        </div>
      </div>

      <div className="flex justify-end space-x-3 pt-4 border-t border-foreground/5">
        <Button variant="ghost" type="button" onClick={onCancel} disabled={loading}>
          Hủy bỏ
        </Button>
        <Button variant="primary" type="submit" loading={loading} className="px-8 shadow-lg shadow-blue-500/20">
          {initialData?.id ? 'Cập nhật' : 'Thêm sinh viên'}
        </Button>
      </div>
    </form>
  );
};
