import { useState, useEffect } from 'react';
import { motion, AnimatePresence } from 'framer-motion';
import { 
  Plus, 
  Search, 
  Edit2, 
  Trash2, 
  BookOpen, 
  X,
  GraduationCap,
  ChevronRight,
  BookMarked,
  Layers,
  Clock
} from 'lucide-react';
import { Card } from '@/components/ui/Card';
import { Button } from '@/components/ui/Button';
import { Input } from '@/components/ui/Input';
import { courseService, type Course, type CourseRequest } from '@/services/courseService';
import { departmentService, type Department } from '@/services/departmentService';
import { useAuthStore } from '@/store/authStore';
import { useTranslation } from 'react-i18next';
import { clsx, type ClassValue } from 'clsx';
import { twMerge } from 'tailwind-merge';

function cn(...inputs: ClassValue[]) {
  return twMerge(clsx(inputs));
}

export default function CourseListPage() {
  const { t } = useTranslation();
  const { user } = useAuthStore();
  const canEdit = user?.roles?.some(role => 
    ['ADMIN', 'STAFF', 'GIAOVU'].includes((typeof role === 'string' ? role : role.code).toUpperCase())
  );
  
  const [courses, setCourses] = useState<Course[]>([]);
  const [departments, setDepartments] = useState<Department[]>([]);
  const [loading, setLoading] = useState(true);
  const [searchTerm, setSearchTerm] = useState('');
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [selectedDept, setSelectedDept] = useState<string>('all');
  const [editingCourse, setEditingCourse] = useState<Course | null>(null);
  
  // Form State
  const [formData, setFormData] = useState<CourseRequest>({
    code: '',
    name: '',
    nameEn: '',
    credits: 3,
    theoryHours: 45,
    practiceHours: 0,
    selfStudyHours: 90,
    departmentId: '',
    description: ''
  });

  const fetchData = async () => {
    setLoading(true);
    try {
      const [coursesData, deptsData] = await Promise.all([
        courseService.getAll(),
        departmentService.getAll()
      ]);
      setCourses(coursesData);
      setDepartments(deptsData);
    } catch (error) {
      console.error("Failed to fetch data:", error);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchData();
  }, []);

  const handleOpenModal = (course?: Course) => {
    if (course) {
      setEditingCourse(course);
      setFormData({
        code: course.code,
        name: course.name,
        nameEn: course.nameEn || '',
        credits: course.credits,
        theoryHours: course.theoryHours,
        practiceHours: course.practiceHours,
        selfStudyHours: course.selfStudyHours || 0,
        departmentId: course.departmentId,
        description: course.description || ''
      });
    } else {
      setEditingCourse(null);
      setFormData({
        code: '',
        name: '',
        nameEn: '',
        credits: 3,
        theoryHours: 45,
        practiceHours: 0,
        selfStudyHours: 90,
        departmentId: departments[0]?.id || '',
        description: ''
      });
    }
    setIsModalOpen(true);
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      if (editingCourse) {
        await courseService.update(editingCourse.id, formData);
      } else {
        await courseService.create(formData);
      }
      setIsModalOpen(false);
      fetchData();
    } catch (error) {
      console.error("Failed to save course:", error);
    }
  };

  const handleDelete = async (id: string) => {
    if (window.confirm("Bạn có chắc chắn muốn xóa môn học này không?")) {
      try {
        await courseService.delete(id);
        fetchData();
      } catch (error) {
        console.error("Failed to delete course:", error);
      }
    }
  };

  const filteredCourses = courses.filter(course => {
    const matchesSearch = course.name.toLowerCase().includes(searchTerm.toLowerCase()) ||
                         course.code.toLowerCase().includes(searchTerm.toLowerCase());
    const matchesDept = selectedDept === 'all' || course.departmentId === selectedDept;
    return matchesSearch && matchesDept;
  });

  return (
    <div className="space-y-8">
      {/* Header */}
      <div className="flex flex-col md:flex-row md:items-center justify-between gap-4">
        <div>
          <h2 className="text-3xl font-bold text-foreground tracking-tight mb-1">{t('courses.title')}</h2>
          <p className="text-foreground/40">{t('nav.course_management')}</p>
        </div>
        
        {canEdit && (
          <Button 
            onClick={() => handleOpenModal()}
            className="bg-blue-600 hover:bg-blue-500 text-white shadow-[0_0_20px_rgba(59,130,246,0.3)]"
          >
            <Plus className="w-4 h-4 mr-2" />
            {t('courses.add_new')}
          </Button>
        )}
      </div>

      {/* Filters & Search */}
      <Card className="flex flex-col md:flex-row gap-4 mb-6">
        <div className="relative flex-1">
          <Search className="absolute left-3 top-1/2 -translate-y-1/2 w-4 h-4 text-foreground/40" />
          <Input 
            placeholder={t('courses.search_placeholder')} 
            className="pl-10"
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
          />
        </div>

        <div className="w-full md:w-64 relative">
          <select 
            className="w-full bg-foreground/5 border border-foreground/10 rounded-xl px-4 py-2.5 text-foreground focus:outline-none focus:ring-2 focus:ring-blue-500/50 transition-all appearance-none cursor-pointer"
            value={selectedDept}
            onChange={(e) => setSelectedDept(e.target.value)}
          >
            <option value="all" className="bg-slate-900 text-white">{t('users.all_departments') || 'Tất cả khoa'}</option>
            {departments.map(dept => (
              <option key={dept.id} value={dept.id} className="bg-slate-900 text-white">{dept.name}</option>
            ))}
          </select>
        </div>
      </Card>

      {/* Horizontal List View */}
      <div className="space-y-3">
        <div className="hidden md:grid grid-cols-[180px_1fr_100px_100px_180px_120px] gap-4 px-8 py-4 text-[10px] font-bold text-foreground/40 uppercase tracking-[0.2em] items-center">
          <div>{t('courses.table.code')}</div>
          <div>{t('courses.table.name')}</div>
          <div className="text-center">{t('courses.table.credits')}</div>
          <div className="text-center">{t('courses.table.hours')}</div>
          <div className="pl-6">{t('users.department') || 'Khoa'}</div>
          <div className="text-right">{t('common.actions')}</div>
        </div>

        <AnimatePresence mode="popLayout">
          {filteredCourses.map((course, index) => (
            <motion.div
              key={course.id}
              initial={{ opacity: 0, x: -20 }}
              animate={{ opacity: 1, x: 0 }}
              exit={{ opacity: 0, scale: 0.95 }}
              transition={{ delay: index * 0.02 }}
            >
            <Card className="p-0 overflow-hidden group hover:border-blue-500/30 transition-all duration-300">
                <div className="grid grid-cols-1 md:grid-cols-[180px_1fr_100px_100px_180px_120px] items-center px-8 py-4 gap-4">
                  {/* Code */}
                  <div className="flex items-center space-x-2">
                    <div className="p-2 rounded-lg bg-blue-500/10 border border-blue-500/20">
                      <BookMarked className="w-4 h-4 text-blue-400" />
                    </div>
                    <span className="text-sm font-bold text-blue-400 tracking-wider uppercase">
                      {course.code}
                    </span>
                  </div>

                  {/* Name */}
                  <div>
                    <h3 className="text-base font-semibold text-foreground group-hover:text-blue-200 transition-colors">
                      {course.name}
                    </h3>
                    <p className="text-xs text-foreground/40 font-medium">
                      {course.nameEn || course.name}
                    </p>
                  </div>

                  {/* Credits */}
                  <div className="flex justify-center">
                    <div className="flex items-center px-2.5 py-1 rounded-full bg-blue-500/10 border border-blue-500/20 text-blue-400 text-xs font-medium">
                      <Layers className="w-3.5 h-3.5 mr-1.5" />
                      {course.credits}
                    </div>
                  </div>

                  {/* Hours */}
                  <div className="flex justify-center">
                    <div className="flex items-center px-2.5 py-1 rounded-full bg-purple-500/10 border border-purple-500/20 text-purple-400 text-xs font-medium">
                      <Clock className="w-3.5 h-3.5 mr-1.5" />
                      {course.theoryHours + course.practiceHours}
                    </div>
                  </div>

                  {/* Department */}
                  <div className="text-sm text-foreground/60">
                    <div className="flex items-center">
                      < GraduationCap className="w-4 h-4 mr-2 text-foreground/20" />
                      {departments.find(d => d.id === course.departmentId)?.name || 'N/A'}
                    </div>
                  </div>

                  {/* Actions */}
                  <div className="flex justify-end space-x-2">
                    {canEdit && (
                      <>
                        <button 
                          onClick={() => handleOpenModal(course)}
                          className="p-2 text-foreground/40 hover:text-foreground hover:bg-foreground/5 rounded-lg transition-colors"
                        >
                          <Edit2 className="w-4 h-4" />
                        </button>
                        <button 
                          onClick={() => handleDelete(course.id)}
                          className="p-2 text-red-400/60 hover:text-red-400 hover:bg-red-400/5 rounded-lg transition-colors"
                        >
                          <Trash2 className="w-4 h-4" />
                        </button>
                      </>
                    )}
                    <button className="p-2 text-foreground/40 hover:text-foreground hover:bg-foreground/5 rounded-lg transition-colors md:hidden">
                      <ChevronRight className="w-5 h-5" />
                    </button>
                  </div>
                </div>
              </Card>
            </motion.div>
          ))}
        </AnimatePresence>
      </div>

      {loading && filteredCourses.length === 0 && (
        <div className="flex flex-col items-center justify-center py-20 text-foreground/20">
          <motion.div 
            animate={{ rotate: 360 }} 
            transition={{ repeat: Infinity, duration: 2, ease: "linear" }}
            className="w-10 h-10 border-2 border-blue-500 border-t-transparent rounded-full mb-4"
          />
          <p>{t('common.loading')}</p>
        </div>
      )}

      {!loading && filteredCourses.length === 0 && (
        <div className="text-center py-20 text-foreground/20 border-2 border-dashed border-foreground/10 rounded-3xl">
          <Search className="w-12 h-12 mx-auto mb-4 opacity-20" />
          <p className="text-lg">{t('courses.no_data') || 'Không tìm thấy môn học nào phù hợp'}</p>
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
              <Card className="p-8 shadow-2xl border-foreground/20 max-h-[90vh] overflow-y-auto">
                <div className="flex justify-between items-center mb-6">
                  <h3 className="text-2xl font-bold text-foreground">
                    {editingCourse ? t('courses.modal.edit_title') : t('courses.modal.add_title')}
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
                      <label className="text-sm font-medium text-foreground/60 pl-1">{t('courses.table.code')}</label>
                      <Input 
                        required 
                        placeholder="VD: IT101" 
                        value={formData.code}
                        onChange={(e) => setFormData({...formData, code: e.target.value})}
                      />
                    </div>
                    <div className="space-y-2">
                      <label className="text-sm font-medium text-foreground/60 pl-1">{t('courses.table.name')}</label>
                      <Input 
                        required 
                        placeholder="VD: Toán rời rạc" 
                        value={formData.name}
                        onChange={(e) => setFormData({...formData, name: e.target.value})}
                      />
                    </div>
                    <div className="space-y-2">
                      <label className="text-sm font-medium text-foreground/60 pl-1">Số tín chỉ</label>
                      <Input 
                        type="number"
                        required 
                        value={formData.credits}
                        onChange={(e) => setFormData({...formData, credits: parseInt(e.target.value)})}
                      />
                    </div>
                    <div className="space-y-2">
                      <label className="text-sm font-medium text-foreground/60 pl-1">Khoa phụ trách</label>
                      <select 
                        required
                        className="w-full bg-foreground/5 border border-foreground/10 rounded-xl px-4 py-2.5 text-foreground focus:outline-none focus:ring-2 focus:ring-blue-500/50 transition-all appearance-none"
                        value={formData.departmentId}
                        onChange={(e) => setFormData({...formData, departmentId: e.target.value})}
                      >
                        <option value="" className="bg-slate-900">Chọn khoa</option>
                        {departments.map(dept => (
                          <option key={dept.id} value={dept.id} className="bg-slate-900">{dept.name}</option>
                        ))}
                      </select>
                    </div>
                  </div>

                  <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
                    <div className="space-y-2">
                      <label className="text-sm font-medium text-foreground/60 pl-1">Tiết lý thuyết</label>
                      <Input 
                        type="number"
                        value={formData.theoryHours}
                        onChange={(e) => setFormData({...formData, theoryHours: parseInt(e.target.value)})}
                      />
                    </div>
                    <div className="space-y-2">
                      <label className="text-sm font-medium text-foreground/60 pl-1">Tiết thực hành</label>
                      <Input 
                        type="number"
                        value={formData.practiceHours}
                        onChange={(e) => setFormData({...formData, practiceHours: parseInt(e.target.value)})}
                      />
                    </div>
                    <div className="space-y-2">
                      <label className="text-sm font-medium text-foreground/60 pl-1">Số giờ tự học</label>
                      <Input 
                        type="number"
                        value={formData.selfStudyHours}
                        onChange={(e) => setFormData({...formData, selfStudyHours: parseInt(e.target.value)})}
                      />
                    </div>
                  </div>

                  <div className="space-y-2">
                    <label className="text-sm font-medium text-foreground/60 pl-1">Mô tả môn học</label>
                    <textarea 
                      className="w-full h-32 bg-foreground/5 border border-foreground/10 rounded-xl p-4 text-foreground focus:outline-none focus:ring-2 focus:ring-blue-500/50 transition-all"
                      placeholder="Nội dung tóm tắt của học phần..."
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
                      {t('common.cancel')}
                    </Button>
                    <Button 
                      type="submit"
                      className="bg-blue-600 hover:bg-blue-500 text-white px-8"
                    >
                      {editingCourse ? t('common.save') : t('courses.add_new')}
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
