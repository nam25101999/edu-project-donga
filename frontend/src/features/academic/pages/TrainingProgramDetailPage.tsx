import { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { motion } from 'framer-motion';
import { ArrowLeft, BookOpen, Clock, ChevronDown, ChevronUp, CheckCircle, Info, Plus, Trash2, Edit2 } from 'lucide-react';
import { Card } from '@/components/ui/Card';
import { Button } from '@/components/ui/Button';
import { Modal } from '@/components/ui/Modal';
import { Input } from '@/components/ui/Input';
import { trainingProgramService, type TrainingProgram, type TrainingProgramCourse, type TrainingProgramCourseRequest } from '@/services/trainingProgramService';
import { courseService, type Course } from '@/services/courseService';
import toast from 'react-hot-toast';

export default function TrainingProgramDetailPage() {
  const { id } = useParams<{ id: string }>();
  const navigate = useNavigate();
  const [program, setProgram] = useState<TrainingProgram | null>(null);
  const [courses, setCourses] = useState<TrainingProgramCourse[]>([]);
  const [loading, setLoading] = useState(true);
  const [expandedSemesters, setExpandedSemesters] = useState<Record<number, boolean>>({});
  
  // Modal & Edit state
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [allCourses, setAllCourses] = useState<Course[]>([]);
  const [editingMapping, setEditingMapping] = useState<TrainingProgramCourse | null>(null);
  const [isEditInfoModalOpen, setIsEditInfoModalOpen] = useState(false);
  const [formData, setFormData] = useState<TrainingProgramCourseRequest>({
    courseId: '',
    semester: 1,
    isRequired: true,
    note: ''
  });
  
  // Info Edit State
  const [infoFormData, setInfoFormData] = useState<Partial<import('@/services/trainingProgramService').TrainingProgramRequest>>({});
  const [isSubmitting, setIsSubmitting] = useState(false);

  useEffect(() => {
    const fetchData = async () => {
      if (!id) return;
      setLoading(true);
      try {
        const [progData, coursesData, masterCourses] = await Promise.all([
          trainingProgramService.getById(id),
          trainingProgramService.getProgramCourses(id),
          courseService.getAll()
        ]);
        setProgram(progData);
        setCourses(coursesData || []);
        setAllCourses(masterCourses || []);
        setInfoFormData({
          code: progData.code,
          name: progData.name,
          degree: progData.degree,
          durationYears: progData.durationYears,
          totalCredits: progData.totalCredits,
          majorId: progData.major?.id,
          description: progData.description
        });
        
        // Auto expand first two semesters
        const initialExpanded: Record<number, boolean> = {};
        const semestersMap = new Set((coursesData || []).map(c => c.semester));
        const sortedSems = Array.from(semestersMap).sort((a,b) => a-b);
        sortedSems.forEach((sem, idx) => {
          if(idx < 2) initialExpanded[sem] = true;
        });
        setExpandedSemesters(initialExpanded);

      } catch (error) {
        toast.error("Không thể tải chi tiết chương trình");
      } finally {
        setLoading(false);
      }
    };
    fetchData();
  }, [id]);

  const handleOpenAddModal = (semester?: number) => {
    setEditingMapping(null);
    setFormData({
      courseId: allCourses[0]?.id || '',
      semester: semester || 1,
      isRequired: true,
      note: ''
    });
    setIsModalOpen(true);
  };

  const handleOpenEditModal = (mapping: TrainingProgramCourse) => {
    setEditingMapping(mapping);
    setFormData({
      courseId: mapping.courseId,
      semester: mapping.semester,
      isRequired: mapping.isRequired,
      note: mapping.note || ''
    });
    setIsModalOpen(true);
  };

  const handleDeleteMapping = async (mappingId: string) => {
    if (!id || !window.confirm("Bạn có chắc chắn muốn xóa môn học này khỏi chương trình?")) return;
    try {
      await trainingProgramService.removeCourse(id, mappingId);
      setCourses(prev => prev.filter(c => c.id !== mappingId));
      toast.success("Đã xóa môn học thành công");
    } catch (error) {
      toast.error("Không thể xóa môn học");
    }
  };

  const handleSaveCourse = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!id) return;
    
    setIsSubmitting(true);
    try {
      if (editingMapping) {
        const updated = await trainingProgramService.updateCourseMapping(id, editingMapping.id, formData);
        setCourses(prev => prev.map(c => c.id === editingMapping.id ? updated : c));
        toast.success("Đã cập nhật môn học");
      } else {
        const created = await trainingProgramService.assignCourse(id, formData);
        setCourses(prev => [...prev, created]);
        toast.success("Đã thêm môn học vào chương trình");
      }
      setIsModalOpen(false);
    } catch (error) {
      toast.error("Lỗi khi lưu thông tin: " + (editingMapping ? "Cập nhật thất bại" : "Thêm mới thất bại"));
    } finally {
      setIsSubmitting(false);
    }
  };

  const handleSaveInfo = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!id) return;
    setIsSubmitting(true);
    try {
      const updated = await trainingProgramService.update(id, infoFormData);
      setProgram(updated);
      toast.success("Đã cập nhật thông tin chương trình đào tạo");
      setIsEditInfoModalOpen(false);
    } catch (error) {
      toast.error("Lỗi khi cập nhật thông tin");
    } finally {
      setIsSubmitting(false);
    }
  };

  if (loading) {
    return (
      <div className="flex flex-col items-center justify-center min-h-[60vh] text-foreground/20">
        <motion.div animate={{ rotate: 360 }} transition={{ repeat: Infinity, duration: 2, ease: "linear" }} className="w-12 h-12 border-4 border-purple-500 border-t-transparent rounded-full mb-4" />
        <p className="font-medium">Đang tải cấu trúc chương trình...</p>
      </div>
    );
  }

  if (!program) return null;

  // Group courses by semester
  const coursesBySemester = courses.reduce((acc, course) => {
    if (!acc[course.semester]) acc[course.semester] = [];
    acc[course.semester].push(course);
    return acc;
  }, {} as Record<number, TrainingProgramCourse[]>);

  const toggleSemester = (sem: number) => {
    setExpandedSemesters(prev => ({...prev, [sem]: !prev[sem]}));
  };

  return (
    <div className="space-y-8 pb-12 max-w-5xl mx-auto">
      <Button variant="ghost" onClick={() => navigate(-1)} className="text-foreground/60 hover:text-foreground group">
        <ArrowLeft className="w-5 h-5 mr-2 group-hover:-translate-x-1 transition-transform" /> Quay lại
      </Button>

      {/* Program Header Info */}
      <Card className="relative overflow-hidden group p-8">
        <div className="absolute top-0 right-0 w-64 h-64 bg-purple-500/10 rounded-bl-full -mr-16 -mt-16 blur-3xl group-hover:bg-purple-500/20 transition-colors" />
        <div className="relative">
          <div className="flex items-center gap-4 mb-4">
            <div className="w-16 h-16 rounded-2xl bg-gradient-to-br from-purple-500/20 to-blue-500/20 border border-purple-500/30 flex items-center justify-center shadow-lg shadow-purple-500/10">
              <BookOpen className="w-8 h-8 text-purple-400" />
            </div>
            <div>
              <div className="flex items-center gap-3 mb-1">
                <span className="text-xs font-bold text-purple-400 bg-purple-500/10 px-3 py-1 rounded-full border border-purple-500/20">{program.code}</span>
                <span className="text-xs font-bold text-foreground/50 bg-foreground/5 px-3 py-1 rounded-full uppercase tracking-widest">{program.degree}</span>
              </div>
              <h2 className="text-3xl font-bold text-foreground leading-tight flex items-center pr-24">{program.name}</h2>
            </div>
            
            <Button
              variant="ghost"
              onClick={() => setIsEditInfoModalOpen(true)}
              className="absolute top-4 right-4 bg-foreground/5 hover:bg-foreground/10 text-foreground border border-foreground/10"
            >
              <Edit2 className="w-4 h-4 mr-2" /> Cập nhật
            </Button>
          </div>
          
          <div className="grid grid-cols-2 md:grid-cols-4 gap-4 mt-8 pt-6 border-t border-foreground/10">
            <div className="space-y-1">
              <span className="text-xs text-foreground/40 uppercase tracking-wider font-bold">Ngành Đào Tạo</span>
              <p className="text-foreground font-medium truncate" title={program.major?.name}>{program.major?.name || 'Chưa cập nhật'}</p>
            </div>
            <div className="space-y-1">
              <span className="text-xs text-foreground/40 uppercase tracking-wider font-bold">Thời Gian</span>
              <p className="text-foreground font-medium flex items-center gap-2"><Clock className="w-4 h-4 text-amber-400" /> {program.durationYears} Năm</p>
            </div>
            <div className="space-y-1">
              <span className="text-xs text-foreground/40 uppercase tracking-wider font-bold">Tổng Tín Chỉ</span>
              <p className="text-foreground font-medium flex items-center gap-2"><CheckCircle className="w-4 h-4 text-emerald-400" /> {program.totalCredits} TC</p>
            </div>
            <div className="space-y-1">
              <span className="text-xs text-foreground/40 uppercase tracking-wider font-bold">Tổng Môn Học</span>
              <p className="text-foreground font-medium flex items-center gap-2"><BookOpen className="w-4 h-4 text-blue-400" /> {courses.length} Môn</p>
            </div>
          </div>
        </div>
      </Card>

      {/* Courses by Semester */}
      <div className="space-y-4 pt-4">
        <div className="flex flex-col md:flex-row md:items-center justify-between gap-4 mb-6">
          <h3 className="text-xl font-bold text-foreground flex items-center">
            <div className="w-1.5 h-6 bg-purple-500 rounded-full mr-3 shadow-[0_0_10px_theme('colors.purple.500')]"></div>
            Khung Chương Trình Chuẩn
          </h3>
          <Button 
            onClick={() => handleOpenAddModal()} 
            className="bg-purple-600 hover:bg-purple-500 text-foreground shadow-lg shadow-purple-500/20"
          >
            <Plus className="w-4 h-4 mr-2" /> Thêm học phần mới
          </Button>
        </div>

        {Object.entries(coursesBySemester).sort(([a],[b]) => Number(a) - Number(b)).map(([semNum, semCourses]) => {
          const isExpanded = expandedSemesters[Number(semNum)];
          const semCredits = semCourses.reduce((acc, c) => acc + c.credits, 0);

          return (
            <motion.div key={semNum} layout className="border border-foreground/5 rounded-2xl overflow-hidden glass-morphism">
              <div 
                className="w-full flex items-center justify-between p-5 cursor-pointer hover:bg-foreground/5 transition-colors bg-foreground/[0.02]"
                onClick={() => toggleSemester(Number(semNum))}
              >
                <div className="flex items-center gap-4">
                  <div className="w-10 h-10 rounded-full bg-foreground/10 flex items-center justify-center font-bold text-lg text-foreground border border-foreground/10">
                    {semNum}
                  </div>
                  <div>
                    <h4 className="text-lg font-bold text-foreground">Học kỳ {semNum}</h4>
                    <p className="text-sm text-foreground/40">{semCourses.length} môn học • {semCredits} tín chỉ</p>
                  </div>
                </div>
                <div className="text-foreground/40 p-2 rounded-full hover:bg-foreground/10 transition-colors">
                  {isExpanded ? <ChevronUp className="w-5 h-5" /> : <ChevronDown className="w-5 h-5" />}
                </div>
              </div>

              {isExpanded && (
                <div className="p-5 pt-0 border-t border-foreground/5">
                  <div className="mt-4 overflow-x-auto rounded-xl border border-foreground/5 bg-black/20">
                    <table className="w-full text-left text-sm whitespace-nowrap">
                      <thead className="bg-foreground/5 text-foreground/60">
                        <tr>
                          <th className="px-6 py-4 font-semibold uppercase tracking-wider text-xs">Mã Môn</th>
                          <th className="px-6 py-4 font-semibold uppercase tracking-wider text-xs w-full">Tên Môn Học</th>
                          <th className="px-6 py-4 font-semibold uppercase tracking-wider text-xs text-center border-l border-foreground/5">Loại</th>
                          <th className="px-6 py-4 font-semibold uppercase tracking-wider text-xs text-center border-l border-foreground/5">Tín Chỉ</th>
                          <th className="px-6 py-4 font-semibold uppercase tracking-wider text-xs text-center border-l border-foreground/5">Thao tác</th>
                        </tr>
                      </thead>
                      <tbody className="divide-y divide-white/5 text-foreground/80">
                        {semCourses.map((course) => (
                          <tr key={course.id} className="hover:bg-foreground/[0.02] transition-colors">
                            <td className="px-6 py-4 font-mono text-purple-300">{course.courseCode}</td>
                            <td className="px-6 py-4 font-medium text-foreground">{course.courseName}</td>
                            <td className="px-6 py-4 text-center border-l border-foreground/5">
                              {course.isRequired ? (
                                <span className="inline-flex items-center gap-1.5 px-2.5 py-1 text-xs font-semibold text-rose-400 bg-rose-400/10 border border-rose-400/20 rounded-md">
                                  Bắt buộc
                                </span>
                              ) : (
                                <span className="inline-flex items-center gap-1.5 px-2.5 py-1 text-xs font-semibold text-emerald-400 bg-emerald-400/10 border border-emerald-400/20 rounded-md">
                                  Tự chọn
                                </span>
                              )}
                            </td>
                            <td className="px-6 py-4 text-center font-bold text-foreground border-l border-foreground/5">{course.credits}</td>
                            <td className="px-6 py-4 text-center border-l border-foreground/5">
                              <div className="flex items-center justify-center gap-2">
                                <Button 
                                  variant="ghost" 
                                  size="sm" 
                                  className="h-8 w-8 p-0 text-foreground/40 hover:text-foreground"
                                  onClick={(e) => { e.stopPropagation(); handleOpenEditModal(course); }}
                                >
                                  <Edit2 className="w-4 h-4" />
                                </Button>
                                <Button 
                                  variant="ghost" 
                                  size="sm" 
                                  className="h-8 w-8 p-0 text-foreground/40 hover:text-rose-400"
                                  onClick={(e) => { e.stopPropagation(); handleDeleteMapping(course.id); }}
                                >
                                  <Trash2 className="w-4 h-4" />
                                </Button>
                              </div>
                            </td>
                          </tr>
                        ))}
                      </tbody>
                    </table>
                  </div>
                </div>
              )}
            </motion.div>
          );
        })}
        {courses.length === 0 && (
          <div className="p-12 border border-foreground/5 border-dashed rounded-3xl flex flex-col items-center justify-center text-center">
            <Info className="w-12 h-12 text-foreground/20 mb-4" />
            <p className="text-foreground/60 font-medium">Chương trình này hiện chưa có khung học phần chi tiết.</p>
          </div>
        )}
      </div>

      {/* Add/Edit Modal */}
      <Modal
        isOpen={isModalOpen}
        onClose={() => setIsModalOpen(false)}
        title={editingMapping ? "Cập nhật học phần" : "Thêm học phần vào chương trình"}
        maxWidth="max-w-xl"
      >
        <form onSubmit={handleSaveCourse} className="space-y-6">
          <div className="space-y-4">
            <div className="space-y-2">
              <label className="text-sm font-medium text-foreground/60">Chọn môn học</label>
              <select
                disabled={!!editingMapping}
                value={formData.courseId}
                onChange={(e) => setFormData(prev => ({ ...prev, courseId: e.target.value }))}
                className="w-full bg-[#0f111a] border border-foreground/10 rounded-xl px-4 py-3 text-foreground focus:outline-none focus:ring-2 focus:ring-purple-500/50 transition-all appearance-none cursor-pointer"
              >
                {allCourses.map(course => (
                  <option key={course.id} value={course.id}>
                    {course.code} - {course.name} ({course.credits} TC)
                  </option>
                ))}
              </select>
            </div>

            <div className="grid grid-cols-2 gap-4">
              <div className="space-y-2">
                <label className="text-sm font-medium text-foreground/60">Học kỳ</label>
                <Input
                  type="number"
                  min={1}
                  max={12}
                  value={formData.semester}
                  onChange={(e) => setFormData(prev => ({ ...prev, semester: parseInt(e.target.value) }))}
                />
              </div>
              <div className="space-y-2">
                <label className="text-sm font-medium text-foreground/60">Loại học phần</label>
                <select
                  value={formData.isRequired ? 'true' : 'false'}
                  onChange={(e) => setFormData(prev => ({ ...prev, isRequired: e.target.value === 'true' }))}
                  className="w-full bg-[#0f111a] border border-foreground/10 rounded-xl px-4 py-3 text-foreground focus:outline-none focus:ring-2 focus:ring-purple-500/50 transition-all appearance-none cursor-pointer"
                >
                  <option value="true">Bắt buộc</option>
                  <option value="false">Tự chọn</option>
                </select>
              </div>
            </div>

            <div className="space-y-2">
              <label className="text-sm font-medium text-foreground/60">Ghi chú (nếu có)</label>
              <Input
                placeholder="VD: Môn học tiên quyết..."
                value={formData.note}
                onChange={(e) => setFormData(prev => ({ ...prev, note: e.target.value }))}
              />
            </div>
          </div>

          <div className="flex gap-3 pt-4">
            <Button
              type="button"
              variant="ghost"
              className="flex-1"
              onClick={() => setIsModalOpen(false)}
            >
              Hủy
            </Button>
            <Button
              type="submit"
              disabled={isSubmitting}
              className="flex-1 bg-purple-600 hover:bg-purple-500"
            >
              {isSubmitting ? "Đang xử lý..." : editingMapping ? "Cập nhật" : "Thêm vào khung"}
            </Button>
          </div>
        </form>
      </Modal>

      {/* Edit Program Info Modal */}
      <Modal
        isOpen={isEditInfoModalOpen}
        onClose={() => setIsEditInfoModalOpen(false)}
        title="Cập nhật thông tin chương trình"
        maxWidth="max-w-xl"
      >
        <form onSubmit={handleSaveInfo} className="space-y-4">
          <div className="space-y-2">
            <label className="text-sm font-medium text-foreground/60">Mã chương trình</label>
            <Input
              required
              value={infoFormData.code || ''}
              onChange={(e) => setInfoFormData(prev => ({ ...prev, code: e.target.value }))}
            />
          </div>
          <div className="space-y-2">
            <label className="text-sm font-medium text-foreground/60">Tên chương trình</label>
            <Input
              required
              value={infoFormData.name || ''}
              onChange={(e) => setInfoFormData(prev => ({ ...prev, name: e.target.value }))}
            />
          </div>
          <div className="grid grid-cols-3 gap-4">
            <div className="space-y-2">
              <label className="text-sm font-medium text-foreground/60">Thời gian (năm)</label>
              <Input
                type="number"
                step="0.5"
                required
                value={infoFormData.durationYears || 0}
                onChange={(e) => setInfoFormData(prev => ({ ...prev, durationYears: parseFloat(e.target.value) }))}
              />
            </div>
            <div className="space-y-2">
              <label className="text-sm font-medium text-foreground/60">Tổng tín chỉ</label>
              <Input
                type="number"
                required
                value={infoFormData.totalCredits || 0}
                onChange={(e) => setInfoFormData(prev => ({ ...prev, totalCredits: parseInt(e.target.value) }))}
              />
            </div>
            <div className="space-y-2">
              <label className="text-sm font-medium text-foreground/60">Văn bằng</label>
              <select
                value={infoFormData.degree || ''}
                onChange={(e) => setInfoFormData(prev => ({ ...prev, degree: e.target.value }))}
                className="w-full bg-[#0f111a] border border-foreground/10 rounded-xl px-4 py-3 text-foreground focus:outline-none focus:ring-2 focus:ring-purple-500/50 transition-all appearance-none cursor-pointer"
              >
                <option value="Kỹ sư">Kỹ sư</option>
                <option value="Cử nhân">Cử nhân</option>
                <option value="Thạc sĩ">Thạc sĩ</option>
                <option value="Tiến sĩ">Tiến sĩ</option>
              </select>
            </div>
          </div>
          <div className="flex gap-3 pt-4">
            <Button
              type="button"
              variant="ghost"
              className="flex-1"
              onClick={() => setIsEditInfoModalOpen(false)}
            >
              Hủy
            </Button>
            <Button
              type="submit"
              disabled={isSubmitting}
              className="flex-1 bg-gradient-to-r from-blue-600 to-indigo-600 hover:from-blue-500 hover:to-indigo-500 text-foreground"
            >
              {isSubmitting ? "Đang lưu..." : "Lưu thay đổi"}
            </Button>
          </div>
        </form>
      </Modal>
    </div>
  );
}
