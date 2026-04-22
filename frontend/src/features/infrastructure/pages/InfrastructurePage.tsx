import { useState, useEffect } from 'react';
import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query';
import { 
  Building as BuildingIcon, 
  Layers, 
  DoorOpen, 
  Plus, 
  Search, 
  Edit2, 
  Trash2, 
  ChevronRight,
  MoreVertical,
  MapPin,
  Users as UsersIcon,
  CheckCircle2,
  XCircle,
  Building2,
  ChevronDown
} from 'lucide-react';
import { useTranslation } from 'react-i18next';
import { Card } from '@/components/ui/Card';
import { Button } from '@/components/ui/Button';
import { Input } from '@/components/ui/Input';
import { Modal } from '@/components/ui/Modal';
import { cn } from '@/lib/utils';
import toast from 'react-hot-toast';
import { infrastructureService, type Building, type Floor, type Room } from '@/services/infrastructureService';

type TabType = 'buildings' | 'floors' | 'rooms';

export default function InfrastructurePage() {
  const queryClient = useQueryClient();
  const { t } = useTranslation();
  const [activeTab, setActiveTab] = useState<TabType>('buildings');
  const [searchTerm, setSearchTerm] = useState('');
  
  // Data State
  const [selectedBuilding, setSelectedBuilding] = useState<string | null>(null);
  const [selectedFloor, setSelectedFloor] = useState<string | null>(null);

  // Modal State
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [editingItem, setEditingItem] = useState<{ type: TabType; data: any } | null>(null);

  // Queries
  const { data: buildings = [], isLoading: isLoadingBuildings } = useQuery({
    queryKey: ['buildings'],
    queryFn: () => infrastructureService.getAllBuildings()
  });

  const { data: floors = [], isLoading: isLoadingFloors } = useQuery({
    queryKey: ['floors', selectedBuilding],
    queryFn: () => infrastructureService.getFloorsByBuilding(selectedBuilding!),
    enabled: activeTab !== 'buildings' && !!selectedBuilding
  });

  const { data: rooms = [], isLoading: isLoadingRooms } = useQuery({
    queryKey: ['rooms', selectedFloor],
    queryFn: () => infrastructureService.getRoomsByFloor(selectedFloor!),
    enabled: activeTab === 'rooms' && !!selectedFloor
  });

  // Automatically select first building if none selected
  useEffect(() => {
    if (buildings.length > 0 && !selectedBuilding) {
      setSelectedBuilding(buildings[0].id);
    }
  }, [buildings, selectedBuilding]);

  // Mutations
  const deleteMutation = useMutation({
    mutationFn: async ({ type, id }: { type: TabType; id: string }) => {
      if (type === 'buildings') return infrastructureService.deleteBuilding(id);
      if (type === 'floors') return infrastructureService.deleteFloor(id);
      return infrastructureService.deleteRoom(id);
    },
    onSuccess: (_, variables) => {
      toast.success(t('common.success'));
      queryClient.invalidateQueries({ queryKey: [variables.type] });
    },
    onError: (error: any) => toast.error(error.message || t('common.error'))
  });

  const handleOpenModal = (type: TabType, item?: any) => {
    setEditingItem(item ? { type, data: item } : null);
    setIsModalOpen(true);
  };

  const renderBuildings = () => (
    <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6 animate-in fade-in slide-in-from-bottom-4 duration-500">
      {buildings.map((building: Building) => (
        <Card key={building.id} className="group p-6 border-foreground/5 bg-foreground/[0.02] hover:bg-foreground/[0.04] transition-all duration-300 relative overflow-hidden">
          <div className="absolute top-0 right-0 w-24 h-24 bg-blue-500/5 blur-3xl -translate-y-1/2 translate-x-1/2 group-hover:bg-blue-500/10 transition-all" />
          
          <div className="flex justify-between items-start mb-6 relative">
            <div className="p-3 rounded-2xl bg-blue-500/10 text-blue-400 group-hover:scale-110 transition-transform duration-500">
              <Building2 className="w-8 h-8" />
            </div>
            <div className="flex items-center space-x-1 lg:opacity-0 lg:group-hover:opacity-100 transition-opacity opacity-100">
              <button 
                onClick={() => handleOpenModal('buildings', building)}
                className="p-2 text-foreground/40 hover:text-foreground transition-colors hover:bg-foreground/5 rounded-lg"
              >
                <Edit2 className="w-4 h-4" />
              </button>
              <button 
                onClick={() => deleteMutation.mutate({ type: 'buildings', id: building.id })}
                className="p-2 text-foreground/40 hover:text-red-400 transition-colors hover:bg-red-400/5 rounded-lg"
              >
                <Trash2 className="w-4 h-4" />
              </button>
            </div>
          </div>

          <div className="space-y-4 relative">
            <div>
              <h3 className="text-xl font-bold text-foreground tracking-tight group-hover:text-blue-400 transition-colors uppercase">{building.name}</h3>
              <p className="text-xs font-mono text-foreground/40 mt-1">CODE: {building.code}</p>
            </div>
            
            <div className="flex items-center text-sm text-foreground/60">
              <MapPin className="w-4 h-4 mr-2 text-blue-500/60" />
              {building.location || 'Chưa cập nhật vị trí'}
            </div>

            <div className="pt-4 border-t border-foreground/5 flex items-center justify-between">
              <span className={cn(
                "flex items-center text-[10px] font-bold uppercase tracking-widest leading-none",
                building.isActive ? "text-emerald-400" : "text-foreground/20"
              )}>
                {building.isActive ? <CheckCircle2 className="w-3 h-3 mr-1.5" /> : <XCircle className="w-3 h-3 mr-1.5" />}
                {building.isActive ? t('common.active') : t('common.inactive')}
              </span>
              <button 
                onClick={() => { setSelectedBuilding(building.id); setActiveTab('floors'); }}
                className="text-[10px] font-black text-blue-400 uppercase tracking-widest flex items-center group-hover:translate-x-1 transition-transform"
              >
                Xem tầng <ChevronRight className="w-3 h-3 ml-1" />
              </button>
            </div>
          </div>
        </Card>
      ))}
      
      <button 
        onClick={() => handleOpenModal('buildings')}
        className="flex flex-col items-center justify-center p-6 border-2 border-dashed border-foreground/5 bg-foreground/[0.01] hover:bg-foreground/[0.03] hover:border-blue-500/20 rounded-3xl transition-all group min-h-[250px]"
      >
        <div className="w-16 h-16 rounded-full bg-foreground/5 flex items-center justify-center text-foreground/20 group-hover:scale-110 group-hover:text-blue-400 group-hover:bg-blue-500/10 transition-all duration-500 mb-4">
          <Plus className="w-8 h-8" />
        </div>
        <p className="text-sm font-bold text-foreground/40 group-hover:text-foreground uppercase tracking-widest">{t('infrastructure.buildings.add_new')}</p>
      </button>
    </div>
  );

  const renderFloors = () => (
    <div className="space-y-6 animate-in fade-in slide-in-from-bottom-4 duration-500">
      <div className="flex items-center gap-4 bg-foreground/5 border border-foreground/10 p-4 rounded-2xl w-fit">
        <label className="text-[10px] font-black text-foreground/40 uppercase tracking-widest pl-1">{t('infrastructure.rooms.building')}</label>
        <div className="relative">
          <select 
            value={selectedBuilding || ''}
            onChange={(e) => setSelectedBuilding(e.target.value)}
            className="bg-transparent text-sm font-bold text-foreground focus:outline-none pr-8 appearance-none cursor-pointer"
          >
            {buildings.map(b => <option key={b.id} value={b.id} className="bg-slate-900">{b.name}</option>)}
          </select>
          <ChevronDown className="w-4 h-4 text-foreground/30 absolute right-0 top-1/2 -translate-y-1/2 pointer-events-none" />
        </div>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-4">
        {isLoadingFloors ? (
           [1,2,3,4].map(i => <div key={i} className="h-40 glass-morphism animate-pulse rounded-2xl" />)
        ) : floors.length === 0 ? (
          <div className="col-span-full py-20 text-center text-foreground/20 italic">Chưa có tầng nào cho tòa nhà này</div>
        ) : (
          floors.map((floor: Floor) => (
            <Card key={floor.id} className="group p-5 border-foreground/5 bg-foreground/[0.02] hover:bg-foreground/[0.04] transition-all relative">
              <div className="flex items-center justify-between mb-4">
                <div className="w-10 h-10 rounded-xl bg-orange-500/10 text-orange-400 flex items-center justify-center">
                  <Layers className="w-6 h-6" />
                </div>
                <div className="flex items-center lg:opacity-0 lg:group-hover:opacity-100 transition-opacity opacity-100">
                  <button onClick={() => handleOpenModal('floors', floor)} className="p-1.5 text-foreground/40 hover:text-foreground hover:bg-foreground/5 rounded-lg"><Edit2 className="w-3.5 h-3.5" /></button>
                  <button onClick={() => deleteMutation.mutate({ type: 'floors', id: floor.id })} className="p-1.5 text-foreground/40 hover:text-red-400 hover:bg-red-400/5 rounded-lg"><Trash2 className="w-3.5 h-3.5" /></button>
                </div>
              </div>
              <h4 className="text-lg font-bold text-foreground uppercase">{floor.name}</h4>
              <p className="text-xs text-foreground/40 mt-1 mb-4 italic">Tầng số {floor.floorNumber}</p>
              <Button 
                variant="ghost" 
                size="sm" 
                className="w-full text-[10px] uppercase font-black text-orange-400 justify-between group-hover:bg-orange-500/10"
                onClick={() => { setSelectedFloor(floor.id); setActiveTab('rooms'); }}
              >
                Phòng học <ChevronRight className="w-3.5 h-3.5" />
              </Button>
            </Card>
          ))
        )}
        <button 
          onClick={() => handleOpenModal('floors')}
          className="flex items-center justify-center p-5 border-2 border-dashed border-foreground/5 bg-foreground/[0.01] hover:bg-foreground/[0.03] rounded-2xl group transition-all min-h-[140px]"
        >
          <div className="flex flex-col items-center">
            <Plus className="w-6 h-6 text-foreground/20 group-hover:text-orange-400 transition-colors mb-2" />
            <span className="text-[10px] font-black text-foreground/20 group-hover:text-foreground uppercase tracking-widest">{t('infrastructure.floors.add_new')}</span>
          </div>
        </button>
      </div>
    </div>
  );

  const renderRooms = () => (
    <div className="space-y-6 animate-in fade-in slide-in-from-bottom-4 duration-500">
      <div className="flex items-center gap-6 bg-foreground/5 border border-foreground/10 p-4 rounded-2xl w-fit">
        <div className="flex items-center gap-3">
          <label className="text-[10px] font-black text-foreground/40 uppercase tracking-widest">{t('infrastructure.rooms.building')}</label>
          <select 
            value={selectedBuilding || ''}
            onChange={(e) => setSelectedBuilding(e.target.value)}
            className="bg-transparent text-sm font-bold text-foreground focus:outline-none"
          >
            {buildings.map(b => <option key={b.id} value={b.id} className="bg-slate-900">{b.name}</option>)}
          </select>
        </div>
        <div className="w-px h-4 bg-foreground/10" />
        <div className="flex items-center gap-3">
          <label className="text-[10px] font-black text-foreground/40 uppercase tracking-widest">{t('infrastructure.rooms.floor')}</label>
          <select 
            value={selectedFloor || ''}
            onChange={(e) => setSelectedFloor(e.target.value)}
            className="bg-transparent text-sm font-bold text-foreground focus:outline-none"
          >
             <option value="" disabled className="bg-slate-900">Chọn tầng</option>
            {floors.map(f => <option key={f.id} value={f.id} className="bg-slate-900">{f.name}</option>)}
          </select>
        </div>
      </div>

      <Card className="p-0 overflow-hidden border-foreground/5 bg-foreground/[0.02] table-container">
        <table className="w-full text-left">
          <thead>
            <tr className="bg-foreground/[0.01] border-b border-foreground/5">
              <th className="px-6 py-4 text-[10px] font-bold text-foreground/40 uppercase tracking-widest">{t('infrastructure.rooms.number')}</th>
              <th className="px-6 py-4 text-[10px] font-bold text-foreground/40 uppercase tracking-widest">{t('infrastructure.rooms.type')}</th>
              <th className="px-6 py-4 text-[10px] font-bold text-foreground/40 uppercase tracking-widest">{t('infrastructure.rooms.capacity')}</th>
              <th className="px-6 py-4 text-[10px] font-bold text-foreground/40 uppercase tracking-widest">{t('common.status')}</th>
              <th className="px-6 py-4 text-[10px] font-bold text-foreground/40 uppercase tracking-widest text-right">{t('common.actions')}</th>
            </tr>
          </thead>
          <tbody className="divide-y divide-white/5">
            {isLoadingRooms ? (
              <tr><td colSpan={5} className="py-20 text-center"><Search className="w-8 h-8 text-foreground/10 animate-spin mx-auto" /></td></tr>
            ) : rooms.length === 0 ? (
              <tr><td colSpan={5} className="py-20 text-center text-foreground/20 italic">Chưa có phòng nào được tạo</td></tr>
            ) : (
              rooms.map((room: Room) => (
                <tr key={room.id} className="group hover:bg-foreground/[0.01]">
                  <td className="px-6 py-4">
                    <div className="flex items-center">
                      <div className="w-8 h-8 rounded-lg bg-emerald-500/10 text-emerald-400 flex items-center justify-center mr-3 font-bold text-sm">
                        {room.roomNumber.charAt(0)}
                      </div>
                      <span className="text-sm font-bold text-foreground">{room.roomNumber}</span>
                    </div>
                  </td>
                  <td className="px-6 py-4">
                    <span className="text-xs text-foreground/60 bg-foreground/5 px-2 py-1 rounded-md">{room.roomType}</span>
                  </td>
                  <td className="px-6 py-4">
                    <div className="flex items-center text-xs text-foreground/40">
                      <UsersIcon className="w-3.5 h-3.5 mr-2" />
                      {room.capacity} chỗ học
                    </div>
                  </td>
                  <td className="px-6 py-4">
                    <span className={cn("inline-flex items-center text-[10px] font-bold px-2 py-1 rounded-full border", room.isActive ? "text-emerald-400 border-emerald-400/20 bg-emerald-400/5" : "text-foreground/20 border-foreground/5")}>
                      {room.isActive ? 'Sẵn sàng' : 'Bảo trì'}
                    </span>
                  </td>
                  <td className="px-6 py-4 text-right">
                    <div className="flex justify-end lg:opacity-0 lg:group-hover:opacity-100 transition-opacity opacity-100">
                      <button onClick={() => handleOpenModal('rooms', room)} className="p-2 text-foreground/40 hover:text-foreground hover:bg-foreground/5 rounded-lg"><Edit2 className="w-4 h-4" /></button>
                      <button onClick={() => deleteMutation.mutate({ type: 'rooms', id: room.id })} className="p-2 text-foreground/40 hover:text-red-400 hover:bg-red-400/5 rounded-lg"><Trash2 className="w-4 h-4" /></button>
                    </div>
                  </td>
                </tr>
              ))
            )}
          </tbody>
        </table>
        <div className="p-4 border-t border-foreground/5">
          <Button 
            className="w-full bg-emerald-600/10 text-emerald-400 border border-emerald-600/20 hover:bg-emerald-600/20"
            onClick={() => handleOpenModal('rooms')}
          >
            <Plus className="w-4 h-4 mr-2" />
            {t('infrastructure.rooms.add_new')}
          </Button>
        </div>
      </Card>
    </div>
  );

  return (
    <div className="space-y-8 animate-in fade-in slide-in-from-bottom-4 duration-500">
       {/* Tab Switcher */}
       <div className="flex items-center p-1 bg-foreground/5 border border-foreground/10 rounded-2xl w-full sm:w-fit backdrop-blur-xl overflow-x-auto no-scrollbar">
        <button
          onClick={() => setActiveTab('buildings')}
          className={cn(
            "flex items-center px-6 py-2.5 rounded-xl text-[10px] font-black uppercase tracking-[0.15em] transition-all duration-300",
            activeTab === 'buildings' ? "bg-blue-600 text-white shadow-[0_0_15px_rgba(59,130,246,0.3)]" : "text-foreground/40 hover:text-foreground/60"
          )}
        >
          <BuildingIcon className="w-4 h-4 mr-2" />
          {t('infrastructure.tabs.buildings')}
        </button>
        <button
          onClick={() => setActiveTab('floors')}
          className={cn(
            "flex items-center px-6 py-2.5 rounded-xl text-[10px] font-black uppercase tracking-[0.15em] transition-all duration-300",
            activeTab === 'floors' ? "bg-orange-600 text-foreground shadow-[0_0_15px_rgba(249,115,22,0.3)]" : "text-foreground/40 hover:text-foreground/60"
          )}
        >
          <Layers className="w-4 h-4 mr-2" />
          {t('infrastructure.tabs.floors')}
        </button>
        <button
          onClick={() => setActiveTab('rooms')}
          className={cn(
            "flex items-center px-6 py-2.5 rounded-xl text-[10px] font-black uppercase tracking-[0.15em] transition-all duration-300",
            activeTab === 'rooms' ? "bg-emerald-600 text-foreground shadow-[0_0_15px_rgba(16,185,129,0.3)]" : "text-foreground/40 hover:text-foreground/60"
          )}
        >
          <DoorOpen className="w-4 h-4 mr-2" />
          {t('infrastructure.tabs.rooms')}
        </button>
      </div>

      <div>
        {activeTab === 'buildings' && renderBuildings()}
        {activeTab === 'floors' && renderFloors()}
        {activeTab === 'rooms' && renderRooms()}
      </div>

      {/* Forms will be handled by a common Modal for now or specific ones if complex */}
      <InfrastructureModal 
        isOpen={isModalOpen}
        onClose={() => setIsModalOpen(false)}
        item={editingItem}
        type={activeTab}
        selectedBuilding={selectedBuilding}
        selectedFloor={selectedFloor}
      />
    </div>
  );
}

// Sub-component for Modal to save space in main file
function InfrastructureModal({ isOpen, onClose, item, type, selectedBuilding, selectedFloor }: any) {
  const queryClient = useQueryClient();
  const { t } = useTranslation();
  const [submitting, setSubmitting] = useState(false);
  const isEditing = !!item;

  const [form, setForm] = useState<any>({});

  useEffect(() => {
    if (item?.data) {
      setForm(item.data);
    } else {
      if (type === 'buildings') setForm({ code: '', name: '', location: '', description: '', isActive: true });
      if (type === 'floors') setForm({ buildingId: selectedBuilding, floorNumber: 1, name: '', isActive: true });
      if (type === 'rooms') setForm({ floorId: selectedFloor, roomNumber: '', roomType: 'LECTURE', capacity: 40, isActive: true });
    }
  }, [item, type, selectedBuilding, selectedFloor, isOpen]);

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    setSubmitting(true);
    try {
      if (type === 'buildings') {
        isEditing ? await infrastructureService.updateBuilding(item.data.id, form) : await infrastructureService.createBuilding(form);
      } else if (type === 'floors') {
        isEditing ? await infrastructureService.updateFloor(item.data.id, form) : await infrastructureService.createFloor(form);
      } else {
        isEditing ? await infrastructureService.updateRoom(item.data.id, form) : await infrastructureService.createRoom(form);
      }
      toast.success(t('common.success'));
      queryClient.invalidateQueries({ queryKey: [type] });
      onClose();
    } catch (e: any) {
      toast.error(e.message || t('common.error'));
    } finally {
      setSubmitting(false);
    }
  };

  return (
    <Modal 
      isOpen={isOpen} 
      onClose={onClose} 
      title={isEditing ? `Sửa ${t(`infrastructure.tabs.${type}`)}` : `Thêm ${t(`infrastructure.tabs.${type}`)} mới`}
    >
      <form onSubmit={handleSubmit} className="space-y-6">
        {type === 'buildings' && (
          <div className="space-y-4">
            <Input label={t('infrastructure.buildings.code')} value={form.code} onChange={e => setForm({...form, code: e.target.value})} required placeholder="VD: B1, A2..." />
            <Input label={t('infrastructure.buildings.name')} value={form.name} onChange={e => setForm({...form, name: e.target.value})} required placeholder="Toà nhà B1..." />
            <Input label={t('infrastructure.buildings.location')} value={form.location} onChange={e => setForm({...form, location: e.target.value})} placeholder="Khu vực trung tâm..." />
          </div>
        )}

        {type === 'floors' && (
          <div className="space-y-4">
            <Input type="number" label={t('infrastructure.floors.number')} value={form.floorNumber} onChange={e => setForm({...form, floorNumber: parseInt(e.target.value)})} required />
            <Input label={t('infrastructure.floors.name')} value={form.name} onChange={e => setForm({...form, name: e.target.value})} required placeholder="Tầng 1 - Khu A" />
          </div>
        )}

        {type === 'rooms' && (
          <div className="space-y-4">
            <Input label={t('infrastructure.rooms.number')} value={form.roomNumber} onChange={e => setForm({...form, roomNumber: e.target.value})} required placeholder="101, 202..." />
            <div className="grid grid-cols-2 gap-4">
              <Input label={t('infrastructure.rooms.capacity')} type="number" value={form.capacity} onChange={e => setForm({...form, capacity: parseInt(e.target.value)})} required />
              <div className="space-y-2">
                <label className="text-xs font-bold text-foreground/40 uppercase tracking-widest pl-1">Loại phòng</label>
                <select 
                  value={form.roomType} 
                  onChange={e => setForm({...form, roomType: e.target.value})}
                  className="w-full bg-foreground/5 border border-foreground/10 rounded-lg px-3 py-2 text-sm text-foreground focus:outline-none"
                >
                  <option value="LECTURE" className="bg-slate-900">Phòng lý thuyết</option>
                  <option value="LAB" className="bg-slate-900">Phòng thí nghiệm</option>
                  <option value="PRACTICE" className="bg-slate-900">Phòng thực hành</option>
                  <option value="MEETING" className="bg-slate-900">Phòng họp</option>
                </select>
              </div>
            </div>
          </div>
        )}

        <div className="flex items-center justify-between p-4 bg-foreground/5 rounded-2xl">
          <div className="space-y-0.5">
            <p className="text-sm font-bold text-foreground tracking-tight">Kích hoạt</p>
            <p className="text-[10px] text-foreground/40">Cho phép đưa vào sử dụng ngay</p>
          </div>
          <button
            type="button"
            onClick={() => setForm({...form, isActive: !form.isActive})}
            className={cn("relative inline-flex h-6 w-11 items-center rounded-full transition-all", form.isActive ? "bg-emerald-500/20 border border-emerald-500/50" : "bg-foreground/10 border border-foreground/10")}
          >
            <span className={cn("inline-block h-4 w-4 transform rounded-full bg-foreground transition-all", form.isActive ? "translate-x-6 bg-emerald-400" : "translate-x-1 bg-foreground/40")} />
          </button>
        </div>

        <div className="flex justify-end space-x-3 pt-4 border-t border-foreground/5">
          <Button type="button" variant="ghost" onClick={onClose} disabled={submitting}>Hủy</Button>
          <Button type="submit" disabled={submitting} className="bg-blue-600 text-white px-10 shadow-[0_0_20px_rgba(59,130,246,0.3)]">{submitting ? 'Đang lưu...' : 'Lưu lại'}</Button>
        </div>
      </form>
    </Modal>
  );
}
