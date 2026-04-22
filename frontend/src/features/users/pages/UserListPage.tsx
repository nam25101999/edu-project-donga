import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useQuery, useQueryClient } from '@tanstack/react-query';
import { 
  Search, 
  Plus, 
  Filter, 
  MoreVertical, 
  Edit2, 
  Trash2, 
  CheckCircle2, 
  XCircle,
  X,
  Check,
  Eye
} from 'lucide-react';
import { useTranslation } from 'react-i18next';
import { Card } from '@/components/ui/Card';
import { Button } from '@/components/ui/Button';
import { Input } from '@/components/ui/Input';
import { cn } from '@/lib/utils';
import toast from 'react-hot-toast';
import { userService, type User } from '@/services/userService';
import { roleService, type Role } from '@/services/roleService';
import { Modal } from '@/components/ui/Modal';
import { RoleManagementSection } from '../components/RoleManagementSection';
import { Users as UsersIcon, ShieldCheck } from 'lucide-react';

export default function UserListPage() {
  const navigate = useNavigate();
  const queryClient = useQueryClient();
  const { t } = useTranslation();
  const [currentPage, setCurrentPage] = useState(1);
  const pageSize = 10;
  const [searchTerm, setSearchTerm] = useState('');
  const [selectedRole, setSelectedRole] = useState<string>('');
  const [selectedStatus, setSelectedStatus] = useState<string>('');
  
  const [activeTab, setActiveTab] = useState<'users' | 'roles'>('users');
  
  // Modal state
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [isFilterOpen, setIsFilterOpen] = useState(false);
  const [editingUser, setEditingUser] = useState<User | null>(null);
  const [submitting, setSubmitting] = useState(false);
  
  // User Form state
  const [formData, setFormData] = useState({
    username: '',
    password: '',
    fullName: '',
    email: '',
    roleIds: [] as string[],
    active: true
  });

  const { data: usersResponse, isLoading } = useQuery({
    queryKey: ['users', searchTerm, selectedRole, selectedStatus, currentPage],
    queryFn: () => userService.getAll({ 
      search: searchTerm,
      role: selectedRole || undefined,
      active: selectedStatus === 'active' ? true : selectedStatus === 'inactive' ? false : undefined,
      page: currentPage - 1,
      size: pageSize
    }),
  });

  const { data: roles = [] } = useQuery<Role[]>({
    queryKey: ['roles'],
    queryFn: () => roleService.getAll(),
  });

  const users = usersResponse?.data || [];
  const meta = usersResponse?.meta || { page: 0, size: pageSize, total: 0 };
  const totalPages = Math.ceil(meta.total / pageSize);

  // Reset page when filters change
  const handleFilterChange = (setter: (val: any) => void, value: any) => {
    setter(value);
    setCurrentPage(1);
  };

  const handleOpenModal = (user?: User) => {
    if (user) {
      setEditingUser(user);
      setFormData({
        username: user.username,
        password: '', // Don't populate password on edit
        fullName: user.fullName,
        email: user.email,
        roleIds: user.roles.map(r => r.id),
        active: user.active
      });
    } else {
      setEditingUser(null);
      setFormData({
        username: '',
        password: '',
        fullName: '',
        email: '',
        roleIds: [],
        active: true
      });
    }
    setIsModalOpen(true);
  };

  const handleOpenProfile = (user: User) => {
    navigate(`/users/${user.id}`);
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    setSubmitting(true);
    try {
      if (editingUser) {
        await userService.update(editingUser.id, formData);
        toast.success(t('users.messages.update_success'));
      } else {
        if (!formData.password) {
          toast.error(t('users.messages.password_required'));
          setSubmitting(false);
          return;
        }
        await userService.create(formData);
        toast.success(t('users.messages.create_success'));
      }
      setIsModalOpen(false);
      queryClient.invalidateQueries({ queryKey: ['users'] });
    } catch (error: any) {
      console.error("User save error:", error);
      toast.error(error.response?.data?.message || t('users.messages.save_error'));
    } finally {
      setSubmitting(false);
    }
  };

  const handleDelete = async (id: string, name: string) => {
    if (window.confirm(t('users.messages.delete_confirm', { name }))) {
      try {
        await userService.delete(id);
        toast.success(t('users.messages.delete_success'));
        queryClient.invalidateQueries({ queryKey: ['users'] });
      } catch (error: any) {
        toast.error(t('common.error'));
      }
    }
  };

  const toggleRole = (roleId: string) => {
    setFormData(prev => ({
      ...prev,
      roleIds: prev.roleIds.includes(roleId)
        ? prev.roleIds.filter(id => id !== roleId)
        : [...prev.roleIds, roleId]
    }));
  };

  return (
    <div className="space-y-6">
      {/* Tab Switcher */}
      <div className="flex items-center p-1 bg-foreground/5 border border-foreground/10 rounded-2xl w-fit mb-8 backdrop-blur-xl">
        <button
          onClick={() => setActiveTab('users')}
          className={cn(
            "flex items-center px-6 py-2.5 rounded-xl text-sm font-bold transition-all duration-300",
            activeTab === 'users' 
              ? "bg-blue-600 text-white shadow-[0_0_15px_rgba(59,130,246,0.2)]" 
              : "text-foreground/40 hover:text-foreground/60 hover:bg-foreground/5"
          )}
        >
          <UsersIcon className="w-4 h-4 mr-2" />
          {t('users.tabs.accounts')}
        </button>
        <button
          onClick={() => setActiveTab('roles')}
          className={cn(
            "flex items-center px-6 py-2.5 rounded-xl text-sm font-bold transition-all duration-300",
            activeTab === 'roles' 
              ? "bg-blue-600 text-white shadow-[0_0_15px_rgba(59,130,246,0.2)]" 
              : "text-foreground/40 hover:text-foreground/60 hover:bg-foreground/5"
          )}
        >
          <ShieldCheck className="w-4 h-4 mr-2" />
          {t('users.tabs.roles')}
        </button>
      </div>

      {activeTab === 'roles' ? (
        <RoleManagementSection />
      ) : (
        <div className="space-y-6 animate-in fade-in slide-in-from-bottom-4 duration-500">
          {/* Header Actions for Users */}
          <div className="flex flex-col sm:flex-row justify-between items-start sm:items-center gap-4">
        <div className="relative w-full sm:w-96">
          <Search className="absolute left-4 top-3.5 h-5 w-5 text-foreground/30" />
          <Input 
            placeholder={t('users.search_placeholder')} 
            className="pl-12"
            value={searchTerm}
            onChange={(e) => handleFilterChange(setSearchTerm, e.target.value)}
          />
        </div>
        
          <div className="flex items-center space-x-2 w-full sm:w-auto relative">
            <div className="relative flex-1 sm:flex-initial">
              <Button 
                variant="outline" 
                className={cn("w-full", (selectedRole || selectedStatus) && "border-blue-500/50 text-blue-400 bg-blue-500/5")}
                onClick={() => setIsFilterOpen(!isFilterOpen)}
              >
                <Filter className="w-4 h-4 mr-2" />
                {t('common.filter')} {(selectedRole || selectedStatus) && "•"}
              </Button>
            
            {isFilterOpen && (
              <div className="absolute top-full right-0 mt-2 w-64 bg-[#0A0A0B] border border-foreground/10 rounded-xl shadow-2xl p-4 z-50">
                <div className="flex justify-between items-center mb-4">
                  <h4 className="text-sm font-bold text-foreground">{t('users.filter_title')}</h4>
                  <button onClick={() => setIsFilterOpen(false)} className="text-foreground/40 hover:text-foreground">
                    <X className="w-4 h-4" />
                  </button>
                </div>
                
                <div className="space-y-4">
                  <div className="space-y-2">
                    <label className="text-xs font-medium text-foreground/40 uppercase">{t('common.role')}</label>
                    <select 
                      value={selectedRole}
                      onChange={(e) => handleFilterChange(setSelectedRole, e.target.value)}
                      className="w-full bg-foreground/5 border border-foreground/10 rounded-lg px-3 py-2 text-sm text-foreground focus:outline-none focus:ring-2 focus:ring-blue-500/50 appearance-none cursor-pointer"
                    >
                      <option value="" className="bg-[#1A1A1B]">{t('users.all_roles')}</option>
                      {roles.map(role => (
                        <option key={role.id} value={role.code} className="bg-[#1A1A1B]">{role.name}</option>
                      ))}
                    </select>
                  </div>
                  
                  <div className="space-y-2">
                    <label className="text-xs font-medium text-foreground/40 uppercase">{t('common.status')}</label>
                    <select 
                      value={selectedStatus}
                      onChange={(e) => handleFilterChange(setSelectedStatus, e.target.value)}
                      className="w-full bg-foreground/5 border border-foreground/10 rounded-lg px-3 py-2 text-sm text-foreground focus:outline-none focus:ring-2 focus:ring-blue-500/50 appearance-none cursor-pointer"
                    >
                      <option value="" className="bg-[#1A1A1B]">{t('users.all_statuses')}</option>
                      <option value="active" className="bg-[#1A1A1B]">{t('users.active')}</option>
                      <option value="inactive" className="bg-[#1A1A1B]">{t('users.inactive')}</option>
                    </select>
                  </div>
                  
                  <Button 
                    variant="ghost" 
                    className="w-full text-xs text-red-400 hover:text-red-300 hover:bg-red-400/10"
                    onClick={() => {
                      setSelectedRole('');
                      setSelectedStatus('');
                      setIsFilterOpen(false);
                      setCurrentPage(1);
                    }}
                  >
                    {t('common.clear_filters')}
                  </Button>
                </div>
              </div>
            )}
          </div>

          <Button 
            className="flex-1 sm:flex-initial bg-blue-600 hover:bg-blue-500 text-white shadow-[0_0_20px_rgba(59,130,246,0.3)]"
            onClick={() => handleOpenModal()}
          >
            <Plus className="w-4 h-4 mr-2" />
            {t('common.add_new')}
          </Button>
        </div>
      </div>

      {/* Table Section */}
      <Card className="p-0 overflow-hidden backdrop-blur-sm border-foreground/10 shadow-2xl">
        <div className="table-container">
          <table className="w-full text-left">
            <thead>
              <tr className="border-b border-foreground/5 bg-foreground/[0.02]">
                <th className="px-6 py-4 text-xs font-bold text-foreground/40 uppercase tracking-widest font-mono">{t('users.table.user')}</th>
                <th className="px-6 py-4 text-xs font-bold text-foreground/40 uppercase tracking-widest font-mono">{t('users.table.identifier')}</th>
                <th className="px-6 py-4 text-xs font-bold text-foreground/40 uppercase tracking-widest font-mono">{t('users.table.roles')}</th>
                <th className="px-6 py-4 text-xs font-bold text-foreground/40 uppercase tracking-widest font-mono">{t('users.table.status')}</th>
                <th className="px-6 py-4 text-xs font-bold text-foreground/40 uppercase tracking-widest font-mono text-right">{t('users.table.actions')}</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-white/5">
              {isLoading ? (
                [1, 2, 3, 4, 5].map((i) => (
                  <tr key={i} className="animate-pulse">
                    <td colSpan={5} className="px-6 py-8">
                      <div className="h-4 bg-foreground/5 rounded-full w-full" />
                    </td>
                  </tr>
                ))
              ) : users.length === 0 ? (
                <tr>
                  <td colSpan={5} className="px-6 py-20 text-center text-foreground/40 italic">
                    {t('common.loading')}
                  </td>
                </tr>
              ) : (
                users.map((user: User) => (
                  <tr 
                    key={user.id} 
                    className="hover:bg-foreground/[0.03] transition-colors group relative cursor-pointer"
                    onClick={() => handleOpenProfile(user)}
                  >
                    <td className="px-6 py-4">
                      <div className="flex items-center">
                        <div className="w-10 h-10 rounded-full bg-gradient-to-br from-blue-500/20 to-indigo-500/20 border border-foreground/10 flex items-center justify-center mr-3 font-bold text-blue-400">
                          {user.fullName.charAt(0)}
                        </div>
                        <div>
                          <p className="text-sm font-semibold text-foreground group-hover:text-blue-200 transition-colors">{user.fullName}</p>
                          <p className="text-xs text-foreground/40">{user.email}</p>
                        </div>
                      </div>
                    </td>
                    <td className="px-6 py-4">
                      <p className="text-sm text-foreground/60 font-mono">{user.studentCode || user.employeeCode || user.username}</p>
                    </td>
                    <td className="px-6 py-4">
                      <div className="flex flex-wrap gap-1">
                        {user.roles.map((role) => (
                          <span key={role.id} className="px-2 py-0.5 rounded-full bg-blue-500/10 text-blue-400 text-[10px] font-bold uppercase tracking-wider border border-blue-500/20">
                            {role.code}
                          </span>
                        ))}
                      </div>
                    </td>
                    <td className="px-6 py-4">
                      {user.active ? (
                        <span className="flex items-center text-green-400 text-xs font-medium">
                          <CheckCircle2 className="w-3 h-3 mr-1.5" />
                          {t('users.active')}
                        </span>
                      ) : (
                        <span className="flex items-center text-foreground/30 text-xs font-medium">
                          <XCircle className="w-3 h-3 mr-1.5" />
                          {t('users.inactive')}
                        </span>
                      )}
                    </td>
                    <td className="px-6 py-4 text-right">
                      <div className="flex justify-end space-x-1 lg:opacity-0 lg:group-hover:opacity-100 transition-opacity opacity-100">
                        <button 
                          onClick={(e) => { e.stopPropagation(); handleOpenProfile(user); }}
                          className="p-2 text-foreground/40 hover:text-blue-400 transition-colors hover:bg-foreground/5 rounded-lg"
                        >
                          <Eye className="w-4 h-4" />
                        </button>
                        <button 
                          onClick={(e) => { e.stopPropagation(); handleOpenModal(user); }}
                          className="p-2 text-foreground/40 hover:text-foreground transition-colors hover:bg-foreground/5 rounded-lg"
                        >
                          <Edit2 className="w-4 h-4" />
                        </button>
                        <button 
                          onClick={(e) => { e.stopPropagation(); handleDelete(user.id, user.fullName); }}
                          className="p-2 text-foreground/40 hover:text-red-400 transition-colors hover:bg-red-400/5 rounded-lg"
                        >
                          <Trash2 className="w-4 h-4" />
                        </button>
                      </div>
                    </td>
                  </tr>
                ))
              )}
            </tbody>
          </table>
        </div>
        
        <div className="bg-foreground/[0.02] px-6 py-4 border-t border-foreground/5 flex items-center justify-between">
          <p className="text-xs text-foreground/30 italic font-mono">
            {isLoading 
              ? t('common.loading') 
              : t('common.showing', { count: users.length, total: meta.total })}
          </p>
          <div className="flex space-x-2">
            <Button 
              variant="outline" 
              className="h-8 px-3 text-xs" 
              disabled={currentPage <= 1 || isLoading}
              onClick={() => setCurrentPage(prev => Math.max(1, prev - 1))}
            >
              {t('common.previous')}
            </Button>
            <div className="flex items-center space-x-1">
              {[...Array(totalPages)].map((_, i) => (
                <button
                  key={i}
                  onClick={() => setCurrentPage(i + 1)}
                  className={cn(
                    "w-8 h-8 rounded-lg text-xs font-medium transition-all",
                    currentPage === i + 1 
                      ? "bg-blue-600 text-white" 
                      : "text-foreground/40 hover:bg-foreground/5 hover:text-foreground"
                  )}
                >
                  {i + 1}
                </button>
              )).slice(Math.max(0, currentPage - 3), Math.min(totalPages, currentPage + 2))}
            </div>
            <Button 
              variant="outline" 
              className="h-8 px-3 text-xs" 
              disabled={currentPage >= totalPages || isLoading}
              onClick={() => setCurrentPage(prev => prev + 1)}
            >
              {t('common.next')}
            </Button>
          </div>
        </div>
      </Card>

      {/* Add/Edit Modal */}
      <Modal 
        isOpen={isModalOpen} 
        onClose={() => setIsModalOpen(false)}
        title={editingUser ? t('users.modal.edit_title') : t('users.modal.add_title')}
      >
        <form onSubmit={handleSubmit} className="space-y-6">
          <div className="grid grid-cols-1 md:grid-cols-2 gap-5">
            <div className="space-y-2">
              <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">{t('users.modal.username')}</label>
              <Input 
                required
                value={formData.username}
                onChange={(e) => setFormData(p => ({...p, username: e.target.value}))}
                placeholder="VD: nguyenvanan"
                disabled={!!editingUser}
                className="bg-foreground/5 border-foreground/10"
              />
            </div>
            <div className="space-y-2">
              <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">{t('users.modal.password')}</label>
              <Input 
                type="password"
                required={!editingUser}
                value={formData.password}
                onChange={(e) => setFormData(p => ({...p, password: e.target.value}))}
                placeholder={editingUser ? t('users.modal.password_edit_placeholder') : t('users.modal.password_placeholder')}
                className="bg-foreground/5 border-foreground/10"
              />
            </div>
            <div className="space-y-2">
              <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">{t('users.modal.full_name')}</label>
              <Input 
                required
                value={formData.fullName}
                onChange={(e) => setFormData(p => ({...p, fullName: e.target.value}))}
                placeholder="VD: Nguyễn Văn An"
                className="bg-foreground/5 border-foreground/10"
              />
            </div>
            <div className="space-y-2">
              <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">{t('users.modal.email')}</label>
              <Input 
                type="email"
                required
                value={formData.email}
                onChange={(e) => setFormData(p => ({...p, email: e.target.value}))}
                placeholder="VD: an.nv@donga.edu.vn"
                className="bg-foreground/5 border-foreground/10"
              />
            </div>
          </div>

          <div className="space-y-2">
            <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">{t('users.modal.roles_title')}</label>
            <div className="grid grid-cols-2 sm:grid-cols-3 gap-2 p-4 bg-black/20 border border-foreground/5 rounded-2xl">
              {roles.map(role => (
                <button
                  key={role.id}
                  type="button"
                  onClick={() => toggleRole(role.id)}
                  className={cn(
                    "flex items-center justify-between px-4 py-2.5 rounded-xl text-xs font-semibold border transition-all duration-300",
                    formData.roleIds.includes(role.id)
                      ? "bg-blue-600/20 border-blue-500/50 text-blue-400 shadow-[0_0_15px_rgba(59,130,246,0.15)]"
                      : "bg-foreground/5 border-foreground/5 text-foreground/40 hover:bg-foreground/10 hover:border-foreground/10"
                  )}
                >
                  {role.name}
                  <div className={cn(
                    "w-4 h-4 rounded-full border flex items-center justify-center transition-all",
                    formData.roleIds.includes(role.id) ? "bg-blue-500 border-blue-500" : "border-foreground/10"
                  )}>
                    {formData.roleIds.includes(role.id) && <Check className="w-2.5 h-2.5 text-foreground" />}
                  </div>
                </button>
              ))}
            </div>
          </div>

          <div className="flex items-center justify-between p-4 bg-foreground/5 border border-foreground/5 rounded-2xl">
            <div className="space-y-0.5">
              <p className="text-sm font-bold text-foreground tracking-tight">{t('users.modal.account_status')}</p>
              <p className="text-xs text-foreground/30">{t('users.modal.status_desc')}</p>
            </div>
            <button
              type="button"
              onClick={() => setFormData(p => ({...p, active: !p.active}))}
              className={cn(
                "relative inline-flex h-7 w-12 items-center rounded-full transition-all duration-300 shadow-inner",
                formData.active ? "bg-green-500/20 border border-green-500/50" : "bg-red-500/20 border border-red-500/50"
              )}
            >
              <span
                className={cn(
                  "inline-block h-4.5 w-4.5 transform rounded-full shadow-lg transition-all duration-300",
                  formData.active ? "translate-x-6.5 bg-green-400" : "translate-x-1 bg-red-400"
                )}
              />
            </button>
          </div>

          <div className="flex justify-end space-x-3 pt-4">
            <Button 
              type="button" 
              variant="ghost" 
              onClick={() => setIsModalOpen(false)}
              disabled={submitting}
              className="text-foreground/40 hover:text-foreground"
            >
              {t('common.cancel')}
            </Button>
            <Button 
              type="submit" 
              disabled={submitting}
              className="bg-blue-600 hover:bg-blue-500 text-white px-10 shadow-[0_0_25px_rgba(59,130,246,0.3)] transition-all active:scale-95"
            >
              {submitting ? t('users.modal.save_loading') : editingUser ? t('users.modal.update') : t('users.modal.save')}
            </Button>
          </div>
        </form>
      </Modal>


    </div>
      )}
    </div>
  );
}
