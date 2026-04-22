import { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { motion, AnimatePresence } from 'framer-motion';
import { 
  Plus, 
  Search, 
  Edit2, 
  Trash2, 
  MoreVertical, 
  Mail, 
  Phone, 
  MapPin,
  X,
  Library,
  ChevronRight,
  ExternalLink
} from 'lucide-react';
import { Card } from '@/components/ui/Card';
import { Button } from '@/components/ui/Button';
import { Input } from '@/components/ui/Input';
import { departmentService, type Department, type DepartmentRequest } from '@/services/departmentService';
import { useAuthStore } from '@/store/authStore';
import { clsx, type ClassValue } from 'clsx';
import { twMerge } from 'tailwind-merge';
import { useTranslation } from 'react-i18next';

function cn(...inputs: ClassValue[]) {
  return twMerge(clsx(inputs));
}

export default function DepartmentListPage() {
  const navigate = useNavigate();
  const { t } = useTranslation();
  const { user } = useAuthStore();
  const isAdmin = user?.roles?.some(role => 
    (typeof role === 'string' ? role : role.code).toUpperCase() === 'ADMIN'
  );
  
  const [departments, setDepartments] = useState<Department[]>([]);
  const [loading, setLoading] = useState(true);
  const [searchTerm, setSearchTerm] = useState('');
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [editingDept, setEditingDept] = useState<Department | null>(null);
  
  // Form State
  const [formData, setFormData] = useState<DepartmentRequest>({
    code: '',
    name: '',
    description: '',
    phoneNumber: '',
    email: '',
    location: ''
  });

  const fetchDepartments = async () => {
    setLoading(true);
    try {
      const data = await departmentService.getAll();
      setDepartments(data);
    } catch (error) {
      console.error("Failed to fetch departments:", error);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchDepartments();
  }, []);

  const handleOpenModal = (dept?: Department) => {
    if (dept) {
      setEditingDept(dept);
      setFormData({
        code: dept.code,
        name: dept.name,
        description: dept.description || '',
        phoneNumber: dept.phoneNumber || '',
        email: dept.email || '',
        location: dept.location || ''
      });
    } else {
      setEditingDept(null);
      setFormData({
        code: '',
        name: '',
        description: '',
        phoneNumber: '',
        email: '',
        location: ''
      });
    }
    setIsModalOpen(true);
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      if (editingDept) {
        await departmentService.update(editingDept.id, formData);
      } else {
        await departmentService.create(formData);
      }
      setIsModalOpen(false);
      fetchDepartments();
    } catch (error) {
      console.error("Failed to save department:", error);
    }
  };

  const handleDelete = async (id: string) => {
    if (window.confirm("Bạn có chắc chắn muốn xóa khoa này không?")) {
      try {
        await departmentService.delete(id);
        fetchDepartments();
      } catch (error) {
        console.error("Failed to delete department:", error);
      }
    }
  };

  const filteredDepartments = departments.filter(dept => 
    dept.name.toLowerCase().includes(searchTerm.toLowerCase()) ||
    dept.code.toLowerCase().includes(searchTerm.toLowerCase())
  );

  return (
    <div className="space-y-8">
      {/* Header */}
      <div className="flex flex-col md:flex-row md:items-center justify-between gap-4">
        <div>
          <h2 className="text-3xl font-bold text-foreground tracking-tight mb-1">{t('departments.title')}</h2>
          <p className="text-foreground/40">{t('nav.department_management')}</p>
        </div>
        
        {isAdmin && (
          <Button 
            onClick={() => handleOpenModal()}
            className="bg-blue-600 hover:bg-blue-500 text-white shadow-[0_0_20px_rgba(59,130,246,0.3)]"
          >
            <Plus className="w-4 h-4 mr-2" />
            {t('departments.add_new')}
          </Button>
        )}
      </div>

      {/* Filters & Search */}
      <Card className="flex flex-col md:flex-row gap-4">
        <div className="relative flex-1">
          <Search className="absolute left-3 top-1/2 -translate-y-1/2 w-4 h-4 text-foreground/40" />
          <Input 
            placeholder={t('departments.search_placeholder')} 
            className="pl-10"
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
          />
        </div>
      </Card>

      {/* List View */}
      <Card className="p-0 overflow-hidden border-foreground/10 backdrop-blur-md shadow-2xl relative">
        <div className="table-container">
          <table className="w-full text-left">
            <thead>
              <tr className="border-b border-foreground/5 bg-foreground/[0.02]">
                <th className="px-6 py-4 text-[10px] font-bold text-foreground/40 uppercase tracking-widest">{t('departments.code')}</th>
                <th className="px-6 py-4 text-[10px] font-bold text-foreground/40 uppercase tracking-widest">{t('departments.name')}</th>
                <th className="px-6 py-4 text-[10px] font-bold text-foreground/40 uppercase tracking-widest hidden lg:table-cell">{t('common.description')}</th>
                <th className="px-6 py-4 text-[10px] font-bold text-foreground/40 uppercase tracking-widest hidden md:table-cell">{t('common.contact')}</th>
                {isAdmin && <th className="px-6 py-4 text-[10px] font-bold text-foreground/40 uppercase tracking-widest text-right">{t('common.actions')}</th>}
              </tr>
            </thead>
            <tbody className="divide-y divide-white/5">
              <AnimatePresence mode="popLayout">
                {filteredDepartments.map((dept, index) => (
                  <motion.tr
                    key={dept.id}
                    initial={{ opacity: 0, x: -10 }}
                    animate={{ opacity: 1, x: 0 }}
                    exit={{ opacity: 0, scale: 0.98 }}
                    transition={{ delay: index * 0.03 }}
                    onClick={() => navigate(`/departments/${dept.id}`)}
                    className="group hover:bg-foreground/[0.03] transition-colors cursor-pointer relative"
                  >
                    <td className="px-6 py-4">
                      <span className="text-xs font-bold text-blue-400 uppercase tracking-widest px-2 py-1 rounded-md bg-blue-500/5 border border-blue-500/10">
                        {dept.code}
                      </span>
                    </td>
                    <td className="px-6 py-4">
                      <div className="flex items-center">
                        <div className="p-2 rounded-lg bg-foreground/5 border border-foreground/10 group-hover:bg-blue-500/10 group-hover:border-blue-500/20 transition-all mr-3">
                          <Library className="w-4 h-4 text-blue-400" />
                        </div>
                        <span className="text-sm font-bold text-foreground group-hover:text-blue-200 transition-colors">{dept.name}</span>
                      </div>
                    </td>
                    <td className="px-6 py-4 hidden lg:table-cell">
                      <p className="text-sm text-foreground/40 line-clamp-1 max-w-[300px]">
                        {dept.description || t('common.no_description')}
                      </p>
                    </td>
                    <td className="px-6 py-4 hidden md:table-cell text-xs text-foreground/40">
                      <div className="flex flex-col space-y-1">
                        <div className="flex items-center">
                          <Mail className="w-3 h-3 mr-2 opacity-50" />
                          {dept.email || 'N/A'}
                        </div>
                        <div className="flex items-center">
                          <Phone className="w-3 h-3 mr-2 opacity-50" />
                          {dept.phoneNumber || 'N/A'}
                        </div>
                      </div>
                    </td>
                    {isAdmin && (
                      <td className="px-6 py-4 text-right">
                        <div className="flex justify-end space-x-1 lg:opacity-0 lg:group-hover:opacity-100 transition-opacity opacity-100" onClick={(e) => e.stopPropagation()}>
                          <button 
                            onClick={() => handleOpenModal(dept)}
                            className="p-2 text-foreground/40 hover:text-foreground hover:bg-foreground/5 rounded-lg transition-colors border border-transparent hover:border-foreground/10"
                          >
                            <Edit2 className="w-4 h-4" />
                          </button>
                          <button 
                            onClick={() => handleDelete(dept.id)}
                            className="p-2 text-red-400/60 hover:text-red-400 hover:bg-red-400/5 rounded-lg transition-colors border border-transparent hover:border-red-400/10"
                          >
                            <Trash2 className="w-4 h-4" />
                          </button>
                        </div>
                      </td>
                    )}
                  </motion.tr>
                ))}
              </AnimatePresence>
            </tbody>
          </table>
        </div>
      </Card>

      {loading && filteredDepartments.length === 0 && (
        <div className="flex flex-col items-center justify-center py-20 text-foreground/20">
          <motion.div 
            animate={{ rotate: 360 }} 
            transition={{ repeat: Infinity, duration: 2, ease: "linear" }}
            className="w-10 h-10 border-2 border-blue-500 border-t-transparent rounded-full mb-4"
          />
          <p>Đang tải dữ liệu...</p>
        </div>
      )}

      {!loading && filteredDepartments.length === 0 && (
        <div className="text-center py-20 text-foreground/20 border-2 border-dashed border-foreground/10 rounded-3xl">
          <Search className="w-12 h-12 mx-auto mb-4 opacity-20" />
          <p className="text-lg">Không tìm thấy khoa nào phù hợp</p>
        </div>
      )}

      {/* Create/Edit Modal */}
      <AnimatePresence>
        {isModalOpen && (
          <div className="fixed inset-0 z-[100] flex items-center justify-center p-4">
            <motion.div
              initial={{ opacity: 0 }}
              animate={{ opacity: 1 }}
              exit={{ opacity: 0 }}
              onClick={() => setIsModalOpen(false)}
              className="absolute inset-0 bg-black/60 backdrop-blur-sm"
            />
            <motion.div
              initial={{ scale: 0.9, opacity: 0, y: 20 }}
              animate={{ scale: 1, opacity: 1, y: 0 }}
              exit={{ scale: 0.9, opacity: 0, y: 20 }}
              className="relative w-full max-w-2xl"
            >
              <Card className="p-8 shadow-2xl border-foreground/20">
                <div className="flex justify-between items-center mb-6">
                  <h3 className="text-2xl font-bold text-foreground">
                    {editingDept ? "Chỉnh sửa Khoa" : "Thêm khoa mới"}
                  </h3>
                  <button 
                    onClick={() => setIsModalOpen(false)}
                    className="p-2 text-foreground/40 hover:text-foreground rounded-lg transition-colors"
                  >
                    <X className="w-6 h-6" />
                  </button>
                </div>

                <form onSubmit={handleSubmit} className="space-y-6">
                  <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
                    <div className="space-y-2">
                      <label className="text-sm font-medium text-foreground/60 pl-1">Mã khoa</label>
                      <Input 
                        required 
                        placeholder="VD: CNTT" 
                        value={formData.code}
                        onChange={(e) => setFormData({...formData, code: e.target.value})}
                      />
                    </div>
                    <div className="space-y-2">
                      <label className="text-sm font-medium text-foreground/60 pl-1">Tên khoa</label>
                      <Input 
                        required 
                        placeholder="VD: Công nghệ thông tin" 
                        value={formData.name}
                        onChange={(e) => setFormData({...formData, name: e.target.value})}
                      />
                    </div>
                    <div className="space-y-2">
                      <label className="text-sm font-medium text-foreground/60 pl-1">Số điện thoại</label>
                      <Input 
                        placeholder="VD: 024.123456" 
                        value={formData.phoneNumber}
                        onChange={(e) => setFormData({...formData, phoneNumber: e.target.value})}
                      />
                    </div>
                    <div className="space-y-2">
                      <label className="text-sm font-medium text-foreground/60 pl-1">Email</label>
                      <Input 
                        type="email" 
                        placeholder="VD: cntt@donga.edu.vn" 
                        value={formData.email}
                        onChange={(e) => setFormData({...formData, email: e.target.value})}
                      />
                    </div>
                  </div>

                  <div className="space-y-2">
                    <label className="text-sm font-medium text-foreground/60 pl-1">Địa điểm / Văn phòng</label>
                    <Input 
                      placeholder="VD: Phòng 401, Tòa nhà A" 
                      value={formData.location}
                      onChange={(e) => setFormData({...formData, location: e.target.value})}
                    />
                  </div>

                  <div className="space-y-2">
                    <label className="text-sm font-medium text-foreground/60 pl-1">Mô tả khoa</label>
                    <textarea 
                      className="w-full h-32 bg-foreground/5 border border-foreground/10 rounded-xl p-4 text-foreground focus:outline-none focus:ring-2 focus:ring-blue-500/50 transition-all"
                      placeholder="Mô tả về nhiệm vụ, chức năng của khoa..."
                      value={formData.description}
                      onChange={(e) => setFormData({...formData, description: e.target.value})}
                    />
                  </div>

                  <div className="flex justify-end gap-4 pt-4">
                    <Button 
                      type="button" 
                      variant="ghost" 
                      onClick={() => setIsModalOpen(false)}
                      className="text-foreground/60"
                    >
                      Hủy bỏ
                    </Button>
                    <Button 
                      type="submit"
                      className="bg-blue-600 hover:bg-blue-500 text-white px-8"
                    >
                      {editingDept ? "Lưu thay đổi" : "Tạo khoa mới"}
                    </Button>
                  </div>
                </form>
              </Card>
            </motion.div>
          </div>
        )}
      </AnimatePresence>
    </div>
  );
}
