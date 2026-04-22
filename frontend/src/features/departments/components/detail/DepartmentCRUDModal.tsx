import { Modal } from '@/components/ui/Modal';
import { Button } from '@/components/ui/Button';
import { Input } from '@/components/ui/Input';
import type { Major } from '@/services/majorService';
import type { Employee } from '@/services/staffService';

interface DepartmentCRUDModalProps {
  isOpen: boolean;
  onClose: () => void;
  activeTab: 'majors' | 'staff' | 'programs' | 'classes' | 'department';
  editingItem: any;
  positions: any[];
  majors: Major[];
  staff: Employee[];
  onSaveMajors: (e: React.FormEvent<HTMLFormElement>) => void;
  onSaveStaff: (e: React.FormEvent<HTMLFormElement>) => void;
  onSaveProgram: (e: React.FormEvent<HTMLFormElement>) => void;
  onSaveClass: (e: React.FormEvent<HTMLFormElement>) => void;
  onSaveDepartment: (e: React.FormEvent<HTMLFormElement>) => void;
}

export const DepartmentCRUDModal = ({
  isOpen,
  onClose,
  activeTab,
  editingItem,
  positions,
  majors,
  staff,
  onSaveMajors,
  onSaveStaff,
  onSaveProgram,
  onSaveClass,
  onSaveDepartment
}: DepartmentCRUDModalProps) => {
  const getTitle = () => {
    const action = editingItem ? 'Cập nhật' : 'Thêm mới';
    const entity = activeTab === 'majors' ? 'ngành học' :
                  activeTab === 'staff' ? 'giảng viên' :
                  activeTab === 'programs' ? 'chương trình' : 
                  activeTab === 'department' ? 'thông tin khoa' : 'lớp hành chính';
    return `${action} ${entity}`;
  };

  return (
    <Modal
      isOpen={isOpen}
      onClose={onClose}
      title={getTitle()}
    >
      {activeTab === 'majors' && (
        <form onSubmit={onSaveMajors} className="space-y-4">
          <div className="space-y-1">
            <label className="text-xs font-bold text-foreground/40 uppercase ml-1">Mã ngành</label>
            <Input name="code" defaultValue={editingItem?.code} placeholder="VD: KTPM" required />
          </div>
          <div className="space-y-1">
            <label className="text-xs font-bold text-foreground/40 uppercase ml-1">Tên ngành (VN)</label>
            <Input name="name" defaultValue={editingItem?.name} placeholder="VD: Kỹ thuật phần mềm" required />
          </div>
          <div className="space-y-1">
            <label className="text-xs font-bold text-foreground/40 uppercase ml-1">Tên ngành (EN)</label>
            <Input name="nameEn" defaultValue={editingItem?.nameEn} placeholder="VD: Software Engineering" required />
          </div>
          <div className="flex justify-end gap-3 pt-4 font-bold border-t border-foreground/5">
            <Button type="button" variant="ghost" onClick={onClose}>Hủy</Button>
            <Button type="submit" className="bg-blue-600 hover:bg-blue-500 text-white px-8">Lưu</Button>
          </div>
        </form>
      )}

      {activeTab === 'staff' && (
        <form onSubmit={onSaveStaff} className="space-y-4">
          <div className="grid grid-cols-2 gap-4">
            <div className="space-y-1">
              <label className="text-xs font-bold text-foreground/40 uppercase ml-1">Mã nhân viên</label>
              <Input name="employeeCode" defaultValue={editingItem?.employeeCode} placeholder="VD: NV001" required />
            </div>
            <div className="space-y-1">
              <label className="text-xs font-bold text-foreground/40 uppercase ml-1">Vị trí</label>
              <select
                name="positionId"
                className="w-full bg-foreground/5 border border-foreground/10 rounded-xl px-4 py-2.5 text-foreground focus:ring-2 focus:ring-emerald-500/50 focus:border-emerald-500 outline-none transition-all appearance-none"
                defaultValue={editingItem?.employeePositions?.[0]?.positionId}
                required
              >
                <option value="" disabled className="bg-[#1a1c2e]">Chọn vị trí</option>
                {Array.isArray(positions) && positions.map(pos => (
                  <option key={pos.id} value={pos.id} className="bg-[#1a1c2e]">{pos.name}</option>
                ))}
              </select>
            </div>
          </div>
          <div className="space-y-1">
            <label className="text-xs font-bold text-foreground/40 uppercase ml-1">Họ và tên</label>
            <Input name="fullName" defaultValue={editingItem?.fullName} placeholder="VD: Nguyễn Văn A" required />
          </div>
          <div className="grid grid-cols-2 gap-4">
            <div className="space-y-1">
              <label className="text-xs font-bold text-foreground/40 uppercase ml-1">Email</label>
              <Input name="email" type="email" defaultValue={editingItem?.email} placeholder="VD: email@donga.edu.vn" />
            </div>
            <div className="space-y-1">
              <label className="text-xs font-bold text-foreground/40 uppercase ml-1">Số điện thoại</label>
              <Input name="phone" defaultValue={editingItem?.phone} placeholder="VD: 0905123456" />
            </div>
          </div>
          <div className="flex justify-end gap-3 pt-4 font-bold border-t border-foreground/5">
            <Button type="button" variant="ghost" onClick={onClose}>Hủy</Button>
            <Button type="submit" className="bg-emerald-600 hover:bg-emerald-500 text-white px-8">Lưu</Button>
          </div>
        </form>
      )}

      {activeTab === 'programs' && (
        <form onSubmit={onSaveProgram} className="space-y-4">
          <div className="grid grid-cols-2 gap-4">
            <div className="space-y-1">
              <label className="text-xs font-bold text-foreground/40 uppercase ml-1">Mã chương trình</label>
              <Input name="code" defaultValue={editingItem?.code} placeholder="VD: CTDT-2024" required />
            </div>
            <div className="space-y-1">
              <label className="text-xs font-bold text-foreground/40 uppercase ml-1">Bậc đào tạo</label>
              <select
                name="degree"
                className="w-full bg-foreground/5 border border-foreground/10 rounded-xl px-4 py-2.5 text-foreground focus:ring-2 focus:ring-purple-500/50 focus:border-purple-500 outline-none transition-all appearance-none"
                defaultValue={editingItem?.degree || 'Bachelor'}
                required
              >
                <option value="Bachelor" className="bg-[#1a1c2e]">Cử nhân / Kỹ sư</option>
                <option value="Associate" className="bg-[#1a1c2e]">Cao đẳng</option>
                <option value="Master" className="bg-[#1a1c2e]">Thạc sĩ</option>
              </select>
            </div>
          </div>
          <div className="space-y-1">
            <label className="text-xs font-bold text-foreground/40 uppercase ml-1">Tên chương trình</label>
            <Input name="name" defaultValue={editingItem?.name} placeholder="VD: Kỹ thuật phần mềm CLC" required />
          </div>
          <div className="space-y-1">
            <label className="text-xs font-bold text-foreground/40 uppercase ml-1">Thuộc ngành</label>
            <select
              name="majorId"
              className="w-full bg-foreground/5 border border-foreground/10 rounded-xl px-4 py-2.5 text-foreground focus:ring-2 focus:ring-purple-500/50 focus:border-purple-500 outline-none transition-all appearance-none"
              defaultValue={editingItem?.major?.id}
              required
            >
              <option value="" disabled className="bg-[#1a1c2e]">Chọn ngành</option>
              {majors.map(m => (
                <option key={m.id} value={m.id} className="bg-[#1a1c2e]">{m.name}</option>
              ))}
            </select>
          </div>
          <div className="grid grid-cols-2 gap-4">
            <div className="space-y-1">
              <label className="text-xs font-bold text-foreground/40 uppercase ml-1">Tổng tín chỉ</label>
              <Input name="totalCredits" type="number" defaultValue={editingItem?.totalCredits} placeholder="VD: 145" required />
            </div>
            <div className="space-y-1">
              <label className="text-xs font-bold text-foreground/40 uppercase ml-1">Số năm</label>
              <Input name="durationYears" type="number" step="0.5" defaultValue={editingItem?.durationYears} placeholder="VD: 4" required />
            </div>
          </div>
          <div className="flex justify-end gap-3 pt-4 font-bold border-t border-foreground/5">
            <Button type="button" variant="ghost" onClick={onClose}>Hủy</Button>
            <Button type="submit" className="bg-purple-600 hover:bg-purple-500 text-foreground px-8">Lưu</Button>
          </div>
        </form>
      )}

      {activeTab === 'classes' && (
        <form onSubmit={onSaveClass} className="space-y-4">
          <div className="grid grid-cols-2 gap-4">
            <div className="space-y-1">
              <label className="text-xs font-bold text-foreground/40 uppercase ml-1">Mã lớp</label>
              <Input name="code" defaultValue={editingItem?.code} placeholder="VD: 23CNTT01" required />
            </div>
            <div className="space-y-1">
              <label className="text-xs font-bold text-foreground/40 uppercase ml-1">Khóa học</label>
              <select
                name="academicYearId"
                className="w-full bg-foreground/5 border border-foreground/10 rounded-xl px-4 py-2.5 text-foreground focus:ring-2 focus:ring-amber-500/50 focus:border-amber-500 outline-none transition-all appearance-none"
                defaultValue={editingItem?.academicYearId}
                required
              >
                <option value="" disabled className="bg-[#1a1c2e]">Chọn khóa</option>
                <option value="01e1a101-eeee-1111-bbbb-000000000001" className="bg-[#1a1c2e]">Khóa 2023</option>
                <option value="01e1a101-eeee-1111-bbbb-000000000002" className="bg-[#1a1c2e]">Khóa 2024</option>
              </select>
            </div>
          </div>
          <div className="space-y-1">
            <label className="text-xs font-bold text-foreground/40 uppercase ml-1">Tên lớp</label>
            <Input name="name" defaultValue={editingItem?.name} placeholder="VD: Công nghệ thông tin K23" required />
          </div>
          <div className="space-y-1">
            <label className="text-xs font-bold text-foreground/40 uppercase ml-1">Chuyên ngành</label>
            <select
              name="majorId"
              className="w-full bg-foreground/5 border border-foreground/10 rounded-xl px-4 py-2.5 text-foreground focus:ring-2 focus:ring-amber-500/50 focus:border-amber-500 outline-none transition-all appearance-none"
              defaultValue={editingItem?.majorId}
              required
            >
              <option value="" disabled className="bg-[#1a1c2e]">Chọn ngành</option>
              {majors.map(m => (
                <option key={m.id} value={m.id} className="bg-[#1a1c2e]">{m.name}</option>
              ))}
            </select>
          </div>
          <div className="space-y-1">
            <label className="text-xs font-bold text-foreground/40 uppercase ml-1">Giảng viên cố vấn</label>
            <select
              name="employeeId"
              className="w-full bg-foreground/5 border border-foreground/10 rounded-xl px-4 py-2.5 text-foreground focus:ring-2 focus:ring-amber-500/50 focus:border-amber-500 outline-none transition-all appearance-none"
              defaultValue={editingItem?.employeeId}
              required
            >
              <option value="" disabled className="bg-[#1a1c2e]">Chọn giảng viên</option>
              {staff.map(s => (
                <option key={s.id} value={s.id} className="bg-[#1a1c2e]">{s.fullName}</option>
              ))}
            </select>
          </div>
          <div className="flex justify-end gap-3 pt-4 font-bold border-t border-foreground/5">
            <Button type="button" variant="ghost" onClick={onClose}>Hủy</Button>
            <Button type="submit" className="bg-amber-600 hover:bg-amber-500 text-white px-8">Lưu</Button>
          </div>
        </form>
      )}

      {activeTab === 'department' && (
        <form onSubmit={onSaveDepartment} className="space-y-4">
          <div className="grid grid-cols-2 gap-4">
            <div className="space-y-1">
              <label className="text-xs font-bold text-foreground/40 uppercase ml-1">Mã khoa</label>
              <Input name="code" defaultValue={editingItem?.code} placeholder="VD: CNTT" required />
            </div>
            <div className="space-y-1">
              <label className="text-xs font-bold text-foreground/40 uppercase ml-1">Tên khoa</label>
              <Input name="name" defaultValue={editingItem?.name} placeholder="VD: Công nghệ thông tin" required />
            </div>
          </div>
          <div className="grid grid-cols-2 gap-4">
            <div className="space-y-1">
              <label className="text-xs font-bold text-foreground/40 uppercase ml-1">Số điện thoại</label>
              <Input name="phoneNumber" defaultValue={editingItem?.phoneNumber} placeholder="VD: 0236 3950 221" />
            </div>
            <div className="space-y-1">
              <label className="text-xs font-bold text-foreground/40 uppercase ml-1">Email</label>
              <Input name="email" type="email" defaultValue={editingItem?.email} placeholder="VD: cntt@donga.edu.vn" />
            </div>
          </div>
          <div className="space-y-1">
            <label className="text-xs font-bold text-foreground/40 uppercase ml-1">Vị trí / Văn phòng</label>
            <Input name="location" defaultValue={editingItem?.location} placeholder="VD: Tầng 4, Tòa nhà A" />
          </div>
          <div className="space-y-1">
            <label className="text-xs font-bold text-foreground/40 uppercase ml-1">Mô tả</label>
            <textarea 
              name="description" 
              defaultValue={editingItem?.description} 
              className="w-full bg-foreground/5 border border-foreground/10 rounded-xl px-4 py-2.5 text-foreground focus:ring-2 focus:ring-blue-500/50 focus:border-blue-500 outline-none transition-all min-h-[100px]"
              placeholder="VD: Khoa Công nghệ thông tin đào tạo..."
            />
          </div>
          <div className="flex justify-end gap-3 pt-4 font-bold border-t border-foreground/5">
            <Button type="button" variant="ghost" onClick={onClose}>Hủy</Button>
            <Button type="submit" className="bg-blue-600 hover:bg-blue-500 text-white px-8">Lưu</Button>
          </div>
        </form>
      )}
    </Modal>
  );
};
