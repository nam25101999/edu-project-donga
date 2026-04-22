import { useState } from 'react';
import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query';
import { staffService } from '@/services/staffService';
import { Card } from '@/components/ui/Card';
import { Button } from '@/components/ui/Button';
import { Input } from '@/components/ui/Input';
import { 
  Briefcase, 
  Plus, 
  Search, 
  Edit2, 
  Trash2, 
  Loader2, 
  ShieldCheck, 
  ShieldAlert,
  Building2,
  X,
  Save
} from 'lucide-react';
import toast from 'react-hot-toast';
import { motion, AnimatePresence } from 'framer-motion';
import { cn } from '@/lib/utils';

export default function PositionManagementPage() {
  const [searchTerm, setSearchTerm] = useState('');
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [editingPosition, setEditingPosition] = useState<any>(null);
  
  const queryClient = useQueryClient();

  const { data: positions = [], isLoading } = useQuery({
    queryKey: ['positions-list-full'],
    queryFn: () => staffService.getPositions(),
  });

  const { data: departments = [] } = useQuery({
    queryKey: ['departments-list'],
    queryFn: () => staffService.getDepartments(),
  });

  const deleteMutation = useMutation({
    mutationFn: (id: string) => staffService.deletePosition(id),
    onSuccess: () => {
      toast.success('Đã xóa chức vụ');
      queryClient.invalidateQueries({ queryKey: ['positions-list-full'] });
    },
    onError: (error: any) => {
      toast.error(error.response?.data?.message || 'Không thể xóa chức vụ này');
    }
  });

  const upsertMutation = useMutation({
    mutationFn: (data: any) => 
      editingPosition 
        ? staffService.updatePosition(editingPosition.id, data) 
        : staffService.createPosition(data),
    onSuccess: () => {
      toast.success(editingPosition ? 'Đã cập nhật chức vụ' : 'Đã thêm chức vụ mới');
      setIsModalOpen(false);
      setEditingPosition(null);
      queryClient.invalidateQueries({ queryKey: ['positions-list-full'] });
    },
    onError: (error: any) => {
      toast.error(error.response?.data?.message || 'Có lỗi xảy ra');
    }
  });

  const filteredPositions = positions.filter((p: any) => 
    p.name.toLowerCase().includes(searchTerm.toLowerCase()) ||
    p.code.toLowerCase().includes(searchTerm.toLowerCase())
  );

  const handleOpenModal = (pos: any = null) => {
    setEditingPosition(pos);
    setIsModalOpen(true);
  };

  const handleDelete = (id: string) => {
    if (window.confirm('Bạn có chắc chắn muốn xóa chức vụ này?')) {
      deleteMutation.mutate(id);
    }
  };

  return (
    <div className="space-y-8 pb-12">
      {/* Header */}
      <div className="flex flex-col md:flex-row md:items-center justify-between gap-4">
        <div className="flex items-center space-x-4">
          <div className="p-3 rounded-2xl bg-amber-500/10 border border-amber-500/20 shadow-[0_0_15px_rgba(245,158,11,0.1)]">
            <Briefcase className="w-8 h-8 text-amber-400" />
          </div>
          <div>
            <h1 className="text-3xl font-bold text-foreground tracking-tight">Quản lý Chức vụ</h1>
            <p className="text-foreground/40">Quản lý danh mục chức vụ và phân quyền quản lý trong hệ thống</p>
          </div>
        </div>
        <Button 
          onClick={() => handleOpenModal()} 
          className="bg-amber-600 hover:bg-amber-500 text-white shadow-lg shadow-amber-900/20"
        >
          <Plus className="w-4 h-4 mr-2" />
          Thêm chức vụ mới
        </Button>
      </div>

      {/* Stats */}
      <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
        <Card className="p-6 bg-foreground/[0.02] border-foreground/5 flex items-center gap-4">
          <div className="w-12 h-12 rounded-xl bg-blue-500/10 flex items-center justify-center">
            <Briefcase className="w-6 h-6 text-blue-400" />
          </div>
          <div>
            <p className="text-2xl font-bold text-foreground">{positions.length}</p>
            <p className="text-xs text-foreground/40 uppercase tracking-widest font-bold">Tổng chức vụ</p>
          </div>
        </Card>
        <Card className="p-6 bg-foreground/[0.02] border-foreground/5 flex items-center gap-4">
          <div className="w-12 h-12 rounded-xl bg-amber-500/10 flex items-center justify-center">
            <ShieldCheck className="w-6 h-6 text-amber-400" />
          </div>
          <div>
            <p className="text-2xl font-bold text-foreground">
              {positions.filter((p: any) => p.isUnique).length}
            </p>
            <p className="text-xs text-foreground/40 uppercase tracking-widest font-bold">Chức vụ đặc thù (Unique)</p>
          </div>
        </Card>
        <Card className="p-6 bg-foreground/[0.02] border-foreground/5 flex items-center gap-4">
          <div className="w-12 h-12 rounded-xl bg-purple-500/10 flex items-center justify-center">
            <Building2 className="w-6 h-6 text-purple-400" />
          </div>
          <div>
            <p className="text-2xl font-bold text-foreground">
              {new Set(positions.map((p: any) => p.department?.id).filter(Boolean)).size}
            </p>
            <p className="text-xs text-foreground/40 uppercase tracking-widest font-bold">Đơn vị có chức vụ</p>
          </div>
        </Card>
      </div>

      {/* Main Content */}
      <Card className="p-6 bg-foreground/[0.02] border-foreground/5">
        <div className="flex flex-col md:flex-row md:items-center justify-between gap-4 mb-8">
          <div className="relative w-full md:w-96">
            <Search className="absolute left-3 top-1/2 -translate-y-1/2 w-4 h-4 text-foreground/40" />
            <input
              type="text"
              placeholder="Tìm kiếm theo tên hoặc mã chức vụ..."
              className="w-full bg-foreground/5 border border-foreground/10 rounded-xl pl-10 pr-4 py-2 text-sm text-foreground focus:outline-none focus:ring-2 focus:ring-amber-500/50"
              value={searchTerm}
              onChange={(e) => setSearchTerm(e.target.value)}
            />
          </div>
        </div>

        {isLoading ? (
          <div className="flex flex-col items-center justify-center py-20 gap-4">
            <Loader2 className="w-10 h-10 text-amber-500 animate-spin" />
            <p className="text-foreground/40 animate-pulse">Đang tải dữ liệu chức vụ...</p>
          </div>
        ) : filteredPositions.length > 0 ? (
          <div className="overflow-x-auto">
            <table className="w-full text-left border-separate border-spacing-y-3">
              <thead>
                <tr className="text-[10px] font-bold text-foreground/40 uppercase tracking-[0.2em]">
                  <th className="px-4 pb-2">Chức vụ</th>
                  <th className="px-4 pb-2">Phòng ban / Khoa</th>
                  <th className="px-4 pb-2">Đặc thù</th>
                  <th className="px-4 pb-2">Trạng thái</th>
                  <th className="px-4 pb-2 text-right">Thao tác</th>
                </tr>
              </thead>
              <tbody>
                {filteredPositions.map((pos: any) => (
                  <tr key={pos.id} className="group">
                    <td className="px-4 py-4 bg-foreground/[0.03] first:rounded-l-2xl border-y border-foreground/5 group-hover:bg-foreground/[0.05] transition-colors">
                      <div className="flex items-center gap-3">
                        <div className="w-10 h-10 rounded-xl bg-amber-500/10 flex items-center justify-center border border-amber-500/20">
                          <Briefcase className="w-5 h-5 text-amber-400" />
                        </div>
                        <div>
                          <p className="font-bold text-foreground">{pos.name}</p>
                          <p className="text-xs text-foreground/30 font-mono">{pos.code}</p>
                        </div>
                      </div>
                    </td>
                    <td className="px-4 py-4 bg-foreground/[0.03] border-y border-foreground/5 group-hover:bg-foreground/[0.05] transition-colors">
                      <div className="flex items-center gap-2">
                        <Building2 className="w-3.5 h-3.5 text-foreground/20" />
                        <span className="text-sm text-foreground/60">
                          {pos.department?.name || 'Tất cả đơn vị'}
                        </span>
                      </div>
                    </td>
                    <td className="px-4 py-4 bg-foreground/[0.03] border-y border-foreground/5 group-hover:bg-foreground/[0.05] transition-colors">
                      {pos.isUnique ? (
                        <div className="flex items-center gap-2 text-amber-400">
                          <ShieldCheck className="w-4 h-4" />
                          <span className="text-xs font-medium">Duy nhất</span>
                        </div>
                      ) : (
                        <span className="text-xs text-foreground/20 italic">Không áp dụng</span>
                      )}
                    </td>
                    <td className="px-4 py-4 bg-foreground/[0.03] border-y border-foreground/5 group-hover:bg-foreground/[0.05] transition-colors">
                      <span className={cn(
                        "text-[10px] font-bold px-2 py-1 rounded-lg border",
                        pos.isActive !== false ? "text-emerald-400 bg-emerald-400/10 border-emerald-400/20" : "text-red-400 bg-red-400/10 border-red-400/20"
                      )}>
                        {pos.isActive !== false ? 'HOẠT ĐỘNG' : 'TẠM KHÓA'}
                      </span>
                    </td>
                    <td className="px-4 py-4 bg-foreground/[0.03] last:rounded-r-2xl border-y border-foreground/5 group-hover:bg-foreground/[0.05] transition-colors text-right">
                      <div className="flex items-center justify-end gap-2">
                        <button 
                          onClick={() => handleOpenModal(pos)}
                          className="p-2 rounded-lg text-foreground/40 hover:text-foreground hover:bg-foreground/10 transition-colors"
                        >
                          <Edit2 className="w-4 h-4" />
                        </button>
                        <button 
                          onClick={() => handleDelete(pos.id)}
                          className="p-2 rounded-lg text-red-400/40 hover:text-red-400 hover:bg-red-400/10 transition-colors"
                        >
                          <Trash2 className="w-4 h-4" />
                        </button>
                      </div>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        ) : (
          <div className="text-center py-20 bg-foreground/[0.01] border border-dashed border-foreground/10 rounded-2xl">
            <Briefcase className="w-12 h-12 text-foreground/5 mx-auto mb-4" />
            <p className="text-foreground/40">Không tìm thấy chức vụ nào khớp với từ khóa</p>
          </div>
        )}
      </Card>

      {/* Modal Upsert */}
      <AnimatePresence>
        {isModalOpen && (
          <div className="fixed inset-0 z-[100] flex items-center justify-center p-4">
            <motion.div
              initial={{ opacity: 0 }}
              animate={{ opacity: 1 }}
              exit={{ opacity: 0 }}
              onClick={() => setIsModalOpen(false)}
              className="absolute inset-0 bg-[#0a0a0b]/80 backdrop-blur-sm"
            />
            <motion.div
              initial={{ opacity: 0, scale: 0.95, y: 20 }}
              animate={{ opacity: 1, scale: 1, y: 0 }}
              exit={{ opacity: 0, scale: 0.95, y: 20 }}
              className="relative w-full max-w-lg bg-[#111112] border border-foreground/10 rounded-3xl shadow-2xl overflow-hidden"
            >
              <div className="p-6 border-b border-foreground/5 flex items-center justify-between">
                <div>
                  <h2 className="text-xl font-bold text-foreground">
                    {editingPosition ? 'Cập nhật Chức vụ' : 'Thêm Chức vụ Mới'}
                  </h2>
                  <p className="text-xs text-foreground/40 mt-1">
                    {editingPosition ? 'Chỉnh sửa thông tin chức vụ hiện có' : 'Tạo một chức vụ mới trong hệ thống'}
                  </p>
                </div>
                <button 
                  onClick={() => setIsModalOpen(false)}
                  className="p-2 rounded-xl hover:bg-foreground/5 text-foreground/40 hover:text-foreground transition-colors"
                >
                  <X className="w-5 h-5" />
                </button>
              </div>

              <form onSubmit={(e) => {
                e.preventDefault();
                const formData = new FormData(e.currentTarget);
                const data = {
                  code: formData.get('code'),
                  name: formData.get('name'),
                  description: formData.get('description'),
                  departmentId: formData.get('departmentId') || null,
                  isUnique: formData.get('isUnique') === 'on',
                };
                upsertMutation.mutate(data);
              }} className="p-6 space-y-5 overflow-y-auto max-h-[calc(100vh-200px)] custom-scrollbar">
                <div className="space-y-2">
                  <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">Mã chức vụ</label>
                  <Input 
                    name="code" 
                    defaultValue={editingPosition?.code} 
                    placeholder="VD: TRUONG_KHOA_CNTT" 
                    required 
                    className="bg-foreground/5 border-foreground/10"
                  />
                </div>

                <div className="space-y-2">
                  <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">Tên chức vụ</label>
                  <Input 
                    name="name" 
                    defaultValue={editingPosition?.name} 
                    placeholder="VD: Trưởng khoa CNTT" 
                    required 
                    className="bg-foreground/5 border-foreground/10"
                  />
                </div>

                <div className="space-y-2">
                  <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">Thuộc đơn vị (Tùy chọn)</label>
                  <select
                    name="departmentId"
                    defaultValue={editingPosition?.department?.id || ''}
                    className="w-full h-10 bg-foreground/5 border border-foreground/10 rounded-lg px-3 text-sm text-foreground focus:outline-none focus:ring-2 focus:ring-amber-500/50"
                  >
                    <option value="" className="bg-[#1A1A1B]">-- Tất cả đơn vị --</option>
                    {departments.map((dept: any) => (
                      <option key={dept.id} value={dept.id} className="bg-[#1A1A1B]">
                        {dept.name} ({dept.code})
                      </option>
                    ))}
                  </select>
                  <p className="text-[10px] text-foreground/20 mt-1 italic pl-1">
                    * Nếu chọn đơn vị, chức vụ này sẽ chỉ xuất hiện cho nhân sự của đơn vị đó.
                  </p>
                </div>

                <div className="space-y-2">
                  <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">Mô tả</label>
                  <textarea
                    name="description"
                    defaultValue={editingPosition?.description}
                    className="w-full bg-foreground/5 border border-foreground/10 rounded-lg p-3 text-sm text-foreground focus:outline-none focus:ring-2 focus:ring-amber-500/50 min-h-[80px]"
                    placeholder="Nhập mô tả nhiệm vụ, quyền hạn của chức vụ..."
                  />
                </div>

                <div className="flex items-center justify-between p-4 bg-amber-500/5 border border-amber-500/20 rounded-2xl">
                  <div className="flex items-center gap-3">
                    <div className="p-2 rounded-lg bg-amber-500/10">
                      <ShieldAlert className="w-5 h-5 text-amber-400" />
                    </div>
                    <div>
                      <p className="text-sm font-bold text-foreground">Chức vụ đặc thù (Duy nhất)</p>
                      <p className="text-[10px] text-foreground/40">Chỉ 01 người được phép đảm nhiệm tại một thời điểm</p>
                    </div>
                  </div>
                  <label className="relative inline-flex items-center cursor-pointer">
                    <input 
                      type="checkbox" 
                      name="isUnique"
                      defaultChecked={editingPosition?.isUnique}
                      className="sr-only peer" 
                    />
                    <div className="w-11 h-6 bg-foreground/10 rounded-full peer peer-checked:after:translate-x-full after:content-[''] after:absolute after:top-[2px] after:left-[2px] after:bg-foreground after:rounded-full after:h-5 after:w-5 after:transition-all peer-checked:bg-amber-600 shadow-inner"></div>
                  </label>
                </div>

                <div className="flex gap-3 pt-4">
                  <Button 
                    type="button" 
                    variant="ghost" 
                    onClick={() => setIsModalOpen(false)}
                    className="flex-1 border-foreground/10 text-foreground/40 hover:text-foreground"
                  >
                    Hủy
                  </Button>
                  <Button 
                    type="submit" 
                    disabled={upsertMutation.isPending}
                    className="flex-1 bg-amber-600 hover:bg-amber-500 text-white"
                  >
                    {upsertMutation.isPending ? <Loader2 className="w-4 h-4 animate-spin" /> : <Save className="w-4 h-4 mr-2" />}
                    {editingPosition ? 'Cập nhật' : 'Tạo mới'}
                  </Button>
                </div>
              </form>
            </motion.div>
          </div>
        )}
      </AnimatePresence>
    </div>
  );
}
