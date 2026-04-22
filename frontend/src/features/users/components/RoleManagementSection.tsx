import { useState } from 'react';
import { useQuery, useQueryClient } from '@tanstack/react-query';
import { cn } from '@/lib/utils';
import { useTranslation } from 'react-i18next';
import { 
  Shield, 
  Plus, 
  Search, 
  Edit2, 
  Trash2, 
  Settings2,
  Calendar,
  AlertCircle
} from 'lucide-react';
import { Card } from '@/components/ui/Card';
import { Button } from '@/components/ui/Button';
import { Input } from '@/components/ui/Input';
import { roleService, type Role } from '@/services/roleService';
import { RoleModal } from './RoleModal';
import toast from 'react-hot-toast';

export function RoleManagementSection() {
  const { t } = useTranslation();
  const queryClient = useQueryClient();
  const [searchTerm, setSearchTerm] = useState('');
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [editingRole, setEditingRole] = useState<Role | null>(null);

  const { data: roles = [], isLoading } = useQuery<Role[]>({
    queryKey: ['roles'],
    queryFn: () => roleService.getAll(),
  });

  const filteredRoles = roles.filter(role => 
    role.name.toLowerCase().includes(searchTerm.toLowerCase()) ||
    role.code.toLowerCase().includes(searchTerm.toLowerCase())
  );

  const handleEdit = (role: Role) => {
    setEditingRole(role);
    setIsModalOpen(true);
  };

  const handleDelete = async (role: Role) => {
    if (role.isSystem) {
      toast.error(t('roles.messages.delete_system_error'));
      return;
    }

    if (window.confirm(t('roles.messages.delete_confirm', { name: role.name }))) {
      try {
        await roleService.delete(role.id);
        toast.success(t('roles.messages.delete_success'));
        queryClient.invalidateQueries({ queryKey: ['roles'] });
      } catch (error: any) {
        toast.error(t('common.error'));
      }
    }
  };

  return (
    <div className="space-y-6">
      {/* Header Actions */}
      <div className="flex flex-col sm:flex-row justify-between items-start sm:items-center gap-4">
        <div className="relative w-full sm:w-80">
          <Search className="absolute left-4 top-3 h-4 w-4 text-foreground/30" />
          <Input 
            placeholder={t('roles.search_placeholder')} 
            className="pl-10 h-10 text-sm"
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
          />
        </div>
        
        <Button 
          className="w-full sm:w-auto bg-blue-600 hover:bg-blue-500 text-white shadow-[0_0_20px_rgba(59,130,246,0.3)]"
          onClick={() => {
            setEditingRole(null);
            setIsModalOpen(true);
          }}
        >
          <Plus className="w-4 h-4 mr-2" />
          {t('roles.add_new')}
        </Button>
      </div>

      <div className="grid grid-cols-1 gap-4">
        {isLoading ? (
          [1, 2, 3].map(i => (
            <div key={i} className="h-24 bg-foreground/5 rounded-2xl animate-pulse border border-foreground/5" />
          ))
        ) : filteredRoles.length === 0 ? (
          <div className="py-20 text-center glass-morphism border-dashed border-foreground/10 rounded-3xl">
            <Shield className="w-12 h-12 text-foreground/10 mx-auto mb-4" />
            <p className="text-foreground/40 italic">{t('common.no_activity')}</p>
          </div>
        ) : (
          filteredRoles.map((role) => (
            <Card key={role.id} className="group hover:border-blue-500/30 transition-all duration-300 relative overflow-hidden">
              {/* Background Glow */}
              <div className="absolute top-0 right-0 w-32 h-32 bg-blue-500/5 blur-3xl -mr-16 -mt-16 group-hover:bg-blue-500/10 transition-colors" />
              
              <div className="flex items-center justify-between p-1">
                <div className="flex items-center space-x-5">
                  {/* Icon Box */}
                  <div className="w-12 h-12 rounded-2xl bg-foreground/5 border border-foreground/10 flex items-center justify-center group-hover:bg-blue-500/10 group-hover:border-blue-500/20 transition-all shadow-inner">
                    <Shield className="w-6 h-6 text-blue-400 group-hover:scale-110 transition-transform" />
                  </div>

                  {/* Info */}
                  <div>
                    <div className="flex items-center space-x-2 mb-1">
                      <h3 className="text-base font-bold text-foreground group-hover:text-blue-200 transition-colors">
                        {role.name}
                      </h3>
                      <span className="px-2 py-0.5 rounded-lg bg-foreground/5 border border-foreground/10 text-[10px] font-mono text-foreground/40 uppercase tracking-tighter">
                        {role.code}
                      </span>
                      {role.isSystem && (
                        <span className="px-2 py-0.5 rounded-lg bg-amber-500/10 border border-amber-500/20 text-[9px] font-bold text-amber-400 uppercase tracking-widest flex items-center">
                          <Settings2 className="w-2.5 h-2.5 mr-1" />
                          {t('roles.table.is_system')}
                        </span>
                      )}
                    </div>
                    <p className="text-sm text-foreground/40 line-clamp-1 max-w-md">
                      {role.description || t('common.no_activity')}
                    </p>
                  </div>
                </div>

                <div className="flex items-center space-x-6 mr-4">
                  {/* Stats or Meta */}
                  <div className="hidden lg:flex items-center space-x-4 text-foreground/30 text-xs font-medium border-r border-foreground/10 pr-6 mr-2">
                    <div className="flex items-center">
                      <Shield className="w-3.5 h-3.5 mr-1.5 opacity-50" />
                      <span>{role.permissions?.length || 0} {t('common.permissions').toLowerCase()}</span>
                    </div>
                    <div className="flex items-center">
                      <Calendar className="w-3.5 h-3.5 mr-1.5 opacity-50" />
                      <span>{role.createdAt ? new Intl.DateTimeFormat('vi-VN').format(new Date(role.createdAt)) : 'N/A'}</span>
                    </div>
                  </div>

                  {/* Actions */}
                  <div className="flex items-center space-x-2">
                    <Button 
                      variant="ghost" 
                      size="icon" 
                      className={cn(
                        "h-9 w-9 rounded-xl transition-all border border-transparent",
                        role.isSystem 
                          ? "text-foreground/20 cursor-not-allowed opacity-50" 
                          : "hover:bg-blue-500/10 hover:text-blue-400 hover:border-blue-500/20"
                      )}
                      onClick={() => !role.isSystem && handleEdit(role)}
                      title={role.isSystem ? "Vai trò hệ thống không thể chỉnh sửa" : t('common.edit')}
                    >
                      <Edit2 className="w-4 h-4" />
                    </Button>
                    {!role.isSystem && (
                      <Button 
                        variant="ghost" 
                        size="icon" 
                        className="h-9 w-9 rounded-xl hover:bg-red-500/10 hover:text-red-400 border border-transparent hover:border-red-500/20"
                        onClick={() => handleDelete(role)}
                      >
                        <Trash2 className="w-4 h-4" />
                      </Button>
                    )}
                  </div>
                </div>
              </div>
            </Card>
          ))
        )}
      </div>

      <RoleModal 
        isOpen={isModalOpen}
        onClose={() => setIsModalOpen(false)}
        editingRole={editingRole}
      />
    </div>
  );
}
