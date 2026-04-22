import { useState, useEffect } from 'react';
import { useTranslation } from 'react-i18next';
import { Modal } from '@/components/ui/Modal';
import { Input } from '@/components/ui/Input';
import { Button } from '@/components/ui/Button';
import { roleService, type Role, type RoleRequest } from '@/services/roleService';
import { permissionService, type Permission } from '@/services/permissionService';
import { useQuery, useQueryClient } from '@tanstack/react-query';
import toast from 'react-hot-toast';
import { Shield, ChevronRight, Check } from 'lucide-react';
import { cn } from '@/lib/utils';

interface RoleModalProps {
  isOpen: boolean;
  onClose: () => void;
  editingRole: Role | null;
}

export function RoleModal({ isOpen, onClose, editingRole }: RoleModalProps) {
  const { t } = useTranslation();
  const queryClient = useQueryClient();
  const [submitting, setSubmitting] = useState(false);
  const [activeModule, setActiveModule] = useState<string | null>(null);
  
  const [formData, setFormData] = useState<RoleRequest>({
    code: '',
    name: '',
    description: '',
    permissionIds: []
  });

  const { data: permissionsByModule = {} } = useQuery<Record<string, Permission[]>>({
    queryKey: ['permissions', 'by-module'],
    queryFn: () => permissionService.getByModule(),
    enabled: isOpen
  });

  useEffect(() => {
    if (editingRole) {
      setFormData({
        code: editingRole.code,
        name: editingRole.name,
        description: editingRole.description || '',
        permissionIds: editingRole.permissions?.map(p => p.id) || []
      });
    } else {
      setFormData({
        code: '',
        name: '',
        description: '',
        permissionIds: []
      });
    }
  }, [editingRole, isOpen]);

  // Set first module as active by default
  useEffect(() => {
    const modules = Object.keys(permissionsByModule);
    if (modules.length > 0 && !activeModule) {
      setActiveModule(modules[0]);
    }
  }, [permissionsByModule]);

  const togglePermission = (id: string) => {
    setFormData(prev => {
      const ids = prev.permissionIds || [];
      const newIds = ids.includes(id) 
        ? ids.filter(i => i !== id) 
        : [...ids, id];
      return { ...prev, permissionIds: newIds };
    });
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    setSubmitting(true);
    try {
      if (editingRole) {
        await roleService.update(editingRole.id, formData);
        toast.success(t('roles.messages.update_success'));
      } else {
        await roleService.create(formData);
        toast.success(t('roles.messages.create_success'));
      }
      queryClient.invalidateQueries({ queryKey: ['roles'] });
      onClose();
    } catch (error: any) {
      toast.error(error.response?.data?.message || t('common.error'));
    } finally {
      setSubmitting(false);
    }
  };

  const modules = Object.keys(permissionsByModule);

  return (
    <Modal
      isOpen={isOpen}
      onClose={onClose}
      title={editingRole ? t('roles.modal.edit_title') : t('roles.modal.add_title')}
      className="max-w-4xl"
    >
      <form onSubmit={handleSubmit} className="space-y-6">
        <div className="grid grid-cols-1 lg:grid-cols-2 gap-8">
          {/* Basic Info */}
          <div className="space-y-4">
            <h4 className="text-xs font-bold text-foreground/20 uppercase tracking-widest mb-4 flex items-center">
              <span className="w-8 h-[1px] bg-foreground/10 mr-3"></span>
              {t('common.info')}
            </h4>
            
            <div className="space-y-2">
              <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">
                {t('roles.modal.code')}
              </label>
              <Input
                required
                value={formData.code}
                onChange={(e) => setFormData(p => ({ ...p, code: e.target.value.toUpperCase() }))}
                placeholder={t('roles.modal.code_placeholder')}
                disabled={!!editingRole && editingRole.isSystem}
                className="bg-foreground/5 border-foreground/10 font-mono italic h-11"
              />
            </div>

            <div className="space-y-2">
              <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">
                {t('roles.modal.name')}
              </label>
              <Input
                required
                value={formData.name}
                onChange={(e) => setFormData(p => ({ ...p, name: e.target.value }))}
                placeholder={t('roles.modal.name_placeholder')}
                className="bg-foreground/5 border-foreground/10 h-11"
              />
            </div>

            <div className="space-y-2">
              <label className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest pl-1">
                {t('roles.modal.description')}
              </label>
              <textarea
                value={formData.description}
                onChange={(e) => setFormData(p => ({ ...p, description: e.target.value }))}
                placeholder={t('roles.modal.description')}
                rows={4}
                className="w-full bg-foreground/5 border border-foreground/10 rounded-xl px-4 py-3 text-sm text-foreground placeholder-white/20 focus:outline-none focus:ring-2 focus:ring-blue-500/50 transition-all resize-none"
              />
            </div>
          </div>

          {/* Permissions Selection */}
          <div className="flex flex-col h-[400px] lg:h-auto">
            <h4 className="text-xs font-bold text-foreground/20 uppercase tracking-widest mb-4 flex items-center">
              <span className="w-8 h-[1px] bg-foreground/10 mr-3"></span>
              {t('users.tabs.roles')}
            </h4>
            
            <div className="flex-1 flex bg-black/20 rounded-2xl border border-foreground/5 overflow-hidden">
              {/* Module Sidebar */}
              <div className="w-32 sm:w-40 border-r border-foreground/5 bg-foreground/[0.02] overflow-y-auto">
                {modules.map(module => (
                  <button
                    key={module}
                    type="button"
                    onClick={() => setActiveModule(module)}
                    className={cn(
                      "w-full px-4 py-3 text-left text-xs font-bold transition-all border-l-2 flex items-center justify-between group",
                      activeModule === module 
                        ? "bg-blue-600/10 border-blue-500 text-blue-400" 
                        : "border-transparent text-foreground/30 hover:text-foreground/60 hover:bg-foreground/[0.02]"
                    )}
                  >
                    <span className="truncate">{module}</span>
                    <ChevronRight className={cn("w-3 h-3 opacity-0 group-hover:opacity-100 transition-opacity", activeModule === module && "opacity-100")} />
                  </button>
                ))}
              </div>

              {/* Permissions List */}
              <div className="flex-1 overflow-y-auto p-4 space-y-2 custom-scrollbar">
                {activeModule && permissionsByModule[activeModule]?.map(permission => (
                  <button
                    key={permission.id}
                    type="button"
                    onClick={() => togglePermission(permission.id)}
                    className={cn(
                      "w-full flex items-center p-3 rounded-xl border text-left transition-all duration-300 group",
                      formData.permissionIds?.includes(permission.id)
                        ? "bg-blue-600/10 border-blue-500/30 text-blue-100 shadow-[inset_0_0_20px_rgba(59,130,246,0.05)]"
                        : "bg-foreground/[0.02] border-foreground/5 text-foreground/40 hover:border-foreground/10"
                    )}
                  >
                    <div className={cn(
                      "w-5 h-5 rounded-lg border flex items-center justify-center mr-3 transition-all",
                      formData.permissionIds?.includes(permission.id)
                        ? "bg-blue-500 border-blue-500 shadow-lg shadow-blue-500/20 scale-110"
                        : "bg-black/20 border-foreground/10 group-hover:border-foreground/20"
                    )}>
                      {formData.permissionIds?.includes(permission.id) && <Check className="w-3 h-3 text-foreground" />}
                    </div>
                    <div>
                      <p className="text-xs font-bold leading-none mb-1">{permission.name}</p>
                      <p className="text-[10px] opacity-40 font-mono tracking-tighter truncate max-w-[150px]">{permission.code}</p>
                    </div>
                  </button>
                ))}
              </div>
            </div>
            
            <div className="mt-2 px-1 flex justify-between items-center">
              <p className="text-[10px] text-foreground/20 italic">
                {t('common.showing', { count: formData.permissionIds?.length || 0, total: modules.reduce((acc, m) => acc + permissionsByModule[m].length, 0) })}
              </p>
            </div>
          </div>
        </div>

        <div className="flex justify-end space-x-3 pt-6 border-t border-foreground/5">
          <Button
            type="button"
            variant="ghost"
            onClick={onClose}
            disabled={submitting}
            className="text-foreground/40 hover:text-foreground"
          >
            {t('common.cancel')}
          </Button>
          <Button
            type="submit"
            disabled={submitting}
            className="bg-blue-600 hover:bg-blue-500 text-white px-10 shadow-[0_0_30px_rgba(59,130,246,0.3)] transition-all active:scale-95 h-11"
          >
            {submitting ? t('common.loading') : editingRole ? t('common.save') : t('common.add_new')}
          </Button>
        </div>
      </form>
    </Modal>
  );
}
