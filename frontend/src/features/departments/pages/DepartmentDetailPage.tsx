import React, { useState, useEffect, useCallback } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { motion } from 'framer-motion';
import { 
  ArrowLeft, 
  Library, 
  Users, 
  Plus, 
  BookOpen, 
  GraduationCap,
  Mail,
  Phone,
  MapPin,
  Search,
  Edit2
} from 'lucide-react';
import { Button } from '@/components/ui/Button';
import { Card } from '@/components/ui/Card';
import { cn } from '@/lib/utils';
import { toast } from 'react-hot-toast';

import { departmentService, type Department } from '@/services/departmentService';
import TrainingProgramCRUDModal from '@/features/academic/components/TrainingProgramCRUDModal';
import { majorService, type Major } from '@/services/majorService';
import { staffService, type Staff } from '@/services/staffService';
import { trainingProgramService, type TrainingProgram } from '@/services/trainingProgramService';
import { studentClassService, type StudentClass } from '@/services/studentClassService';
import { studentService, type Student } from '@/services/studentService';

import { MajorTab } from '../components/detail/MajorTab';
import { StaffTab } from '../components/detail/StaffTab';
import { ProgramTab } from '../components/detail/ProgramTab';
import { ClassTab } from '../components/detail/ClassTab';
import { DepartmentCRUDModal } from '../components/detail/DepartmentCRUDModal';
import { DrillDownModal } from '../components/detail/DrillDownModal';

type TabType = 'majors' | 'staff' | 'programs' | 'classes' | 'department';

export default function DepartmentDetailPage() {
  const { id } = useParams<{ id: string }>();
  const navigate = useNavigate();
  
  const [department, setDepartment] = useState<Department | null>(null);
  const [majors, setMajors] = useState<Major[]>([]);
  const [staff, setStaff] = useState<Staff[]>([]);
  const [programs, setPrograms] = useState<TrainingProgram[]>([]);
  const [studentClasses, setStudentClasses] = useState<StudentClass[]>([]);
  const [positions, setPositions] = useState<any[]>([]);
  
  const [loading, setLoading] = useState(true);
  const [activeTab, setActiveTab] = useState<TabType>('majors');
  const [searchTerm, setSearchTerm] = useState('');
  
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [editingItem, setEditingItem] = useState<any>(null);

  // Drill-down state
  const [selectedMajor, setSelectedMajor] = useState<Major | null>(null);
  const [isProgramModalOpen, setIsProgramModalOpen] = useState(false);
  const [selectedMajorForClasses, setSelectedMajorForClasses] = useState<Major | null>(null);
  const [selectedClassForStudents, setSelectedClassForStudents] = useState<StudentClass | null>(null);
  const [studentsOfClass, setStudentsOfClass] = useState<Student[]>([]);
  const [classesOfMajor, setClassesOfMajor] = useState<StudentClass[]>([]);
  const [drillLoading, setDrillLoading] = useState(false);

  const isAdminOrStaff = true; // Placeholder for auth

  const fetchDepartmentDetails = useCallback(async () => {
    if (!id) return;
    try {
      setLoading(true);
      const [deptData, majorData, staffData, programData, classData] = await Promise.all([
        departmentService.getById(id),
        majorService.getAll(id),
        staffService.getAll(id),
        trainingProgramService.getAll(id),
        studentClassService.getAll(id)
      ]);
      
      setDepartment(deptData);
      setMajors(majorData);
      setStaff(staffData);
      setPrograms(programData);
      setStudentClasses(classData);
      
      // Load positions for staff form
      const posData = await staffService.getPositions();
      setPositions(posData);
    } catch (error) {
      console.error('Fetch department details error:', error);
      toast.error('Không thể tải thông tin khoa');
    } finally {
      setLoading(false);
    }
  }, [id]);

  useEffect(() => {
    fetchDepartmentDetails();
  }, [fetchDepartmentDetails]);

  useEffect(() => {
    const fetchClasses = async () => {
      if (selectedMajorForClasses) {
        setDrillLoading(true);
        const classes = studentClasses.filter(c => c.majorId === selectedMajorForClasses.id);
        setClassesOfMajor(classes);
        setDrillLoading(false);
      }
    };
    fetchClasses();
  }, [selectedMajorForClasses, studentClasses]);

  useEffect(() => {
    const fetchStudents = async () => {
      if (selectedClassForStudents) {
        setDrillLoading(true);
        const students = await studentService.getAll(selectedClassForStudents.id);
        setStudentsOfClass(students);
        setDrillLoading(false);
      }
    };
    fetchStudents();
  }, [selectedClassForStudents]);

  const handleOpenModal = (item: any = null) => {
    setEditingItem(item);
    setIsModalOpen(true);
  };

  const handleSaveMajors = async (e: React.FormEvent<HTMLFormElement>) => {
    e.preventDefault();
    if (!id) return;
    const formData = new FormData(e.currentTarget);
    const data = { code: formData.get('code') as string, name: formData.get('name') as string, departmentId: id };
    try {
      const promise = editingItem ? majorService.update(editingItem.id, data) : majorService.create(data);
      await toast.promise(promise, { loading: 'Đang lưu...', success: 'Thành công!', error: 'Thất bại' });
      setIsModalOpen(false);
      setMajors(await majorService.getAll(id));
    } catch (e) { }
  };

  const handleSaveStaff = async (e: React.FormEvent<HTMLFormElement>) => {
    e.preventDefault();
    if (!id) return;
    const formData = new FormData(e.currentTarget);
    const staffData = {
      employeeCode: formData.get('employeeCode') as string,
      fullName: formData.get('fullName') as string,
      email: formData.get('email') as string,
      phone: formData.get('phone') as string || undefined,
      departmentId: id,
      positionIds: [formData.get('positionId') as string].filter(Boolean),
    };
    try {
      const promise = editingItem ? staffService.update(editingItem.id, staffData) : staffService.create(staffData);
      await toast.promise(promise, { loading: 'Đang xử lý...', success: 'Thành công!', error: 'Thất bại' });
      setIsModalOpen(false);
      setStaff(await staffService.getAll(id));
    } catch (e) { }
  };

  const handleSaveProgram = async (e: React.FormEvent<HTMLFormElement>) => {
    e.preventDefault();
    if (!id) return;
    const formData = new FormData(e.currentTarget);
    const data = { code: formData.get('code') as string, name: formData.get('name') as string, majorId: formData.get('majorId') as string, degree: formData.get('degree') as string, totalCredits: Number(formData.get('totalCredits')), durationYears: Number(formData.get('durationYears')) };
    try {
      const promise = editingItem ? trainingProgramService.update(editingItem.id, data) : trainingProgramService.create(data);
      await toast.promise(promise, { loading: 'Đang xử lý...', success: 'Thành công!', error: 'Thất bại' });
      setIsModalOpen(false);
      setPrograms(await trainingProgramService.getAll(id));
    } catch (e) { }
  };

  const handleSaveClass = async (e: React.FormEvent<HTMLFormElement>) => {
    e.preventDefault();
    if (!id) return;
    const formData = new FormData(e.currentTarget);
    const data = { code: formData.get('code') as string, name: formData.get('name') as string, departmentId: id, majorId: formData.get('majorId') as string, academicYearId: formData.get('academicYearId') as string, employeeId: formData.get('employeeId') as string };
    try {
      const promise = editingItem ? studentClassService.update(editingItem.id, data) : studentClassService.create(data);
      await toast.promise(promise, { loading: 'Đang xử lý...', success: 'Thành công!', error: 'Thất bại' });
      setIsModalOpen(false);
      setStudentClasses(await studentClassService.getAll(id));
    } catch (e) { }
  };

  const handleSaveDepartment = async (e: React.FormEvent<HTMLFormElement>) => {
    e.preventDefault();
    if (!id) return;
    const formData = new FormData(e.currentTarget);
    const data = {
      code: formData.get('code') as string,
      name: formData.get('name') as string,
      phoneNumber: formData.get('phoneNumber') as string,
      email: formData.get('email') as string,
      location: formData.get('location') as string,
      description: formData.get('description') as string,
    };
    try {
      const promise = departmentService.update(id, data);
      await toast.promise(promise, { loading: 'Đang lưu...', success: 'Cập nhật thành công!', error: 'Thất bại' });
      setIsModalOpen(false);
      setDepartment(await departmentService.getById(id));
    } catch (e) { }
  };

  const handleDelete = async (tab: TabType, entityId: string) => {
    if (!window.confirm("Bạn có chắc chắn muốn xóa mục này?")) return;
    try {
      let promise;
      switch (tab) {
        case 'majors': promise = majorService.delete(entityId); break;
        case 'staff': promise = staffService.delete(entityId); break;
        case 'programs': promise = trainingProgramService.delete(entityId); break;
        case 'classes': promise = studentClassService.delete(entityId); break;
      }
      await toast.promise(promise!, { loading: 'Đang xóa...', success: 'Xóa thành công!', error: 'Lỗi khi xóa' });
      if (id) {
        if (tab === 'majors') setMajors(await majorService.getAll(id));
        if (tab === 'staff') setStaff(await staffService.getAll(id));
        if (tab === 'programs') setPrograms(await trainingProgramService.getAll(id));
        if (tab === 'classes') setStudentClasses(await studentClassService.getAll(id));
      }
    } catch (error) { }
  };

  const handleSaveStudent = async (studentData: any) => {
    try {
      const promise = studentData.id 
        ? studentService.update(studentData.id, studentData) 
        : studentService.create(studentData);
      
      await toast.promise(promise, {
        loading: 'Đang lưu dữ liệu sinh viên...',
        success: 'Lưu thông tin thành công!',
        error: 'Lỗi khi lưu thông tin'
      });

      if (selectedClassForStudents) {
        setDrillLoading(true);
        const updatedStudents = await studentService.getAll(selectedClassForStudents.id);
        setStudentsOfClass(updatedStudents);
        setDrillLoading(false);
      }
    } catch (error) {
      console.error('Save student error:', error);
    }
  };

  const handleDeleteStudent = async (studentId: string) => {
    if (!window.confirm("Bạn có chắc chắn muốn xóa sinh viên này khỏi hệ thống?")) return;
    try {
      const promise = studentService.delete(studentId);
      await toast.promise(promise, {
        loading: 'Đang xóa sinh viên...',
        success: 'Đã xóa sinh viên',
        error: 'Lỗi khi xóa sinh viên'
      });

      if (selectedClassForStudents) {
        setDrillLoading(true);
        const updatedStudents = await studentService.getAll(selectedClassForStudents.id);
        setStudentsOfClass(updatedStudents);
        setDrillLoading(false);
      }
    } catch (error) {
      console.error('Delete student error:', error);
    }
  };

  const handleViewProgram = async (major: Major) => {
    try {
      const program = await majorService.getProgramByMajor(major.id);
      if (program) {
        navigate(`/training-programs/${program.id}`);
      } else {
        // Auto-initialize program with default values
        const newProgram = await trainingProgramService.create({
          code: `CTDT-${major.code}`,
          name: `Chương trình đào tạo ${major.name}`,
          majorId: major.id,
          totalCredits: 120,
          durationYears: 4,
          degree: 'Kỹ sư',
          description: `Chương trình đào tạo tự động khởi tạo cho ngành ${major.name}`
        });
        
        toast.success(`Đã tự động khởi tạo chương trình đào tạo cho ngành ${major.name}`);
        navigate(`/training-programs/${newProgram.id}`);
      }
    } catch (error) {
      console.error('Error fetching/creating program:', error);
      toast.error('Lỗi khi xử lý chương trình đào tạo');
    }
  };

  const handleExportStudents = async () => {
    if (!selectedClassForStudents) return;
    try {
      const blob = await studentService.exportToExcel(selectedClassForStudents.id);
      const url = window.URL.createObjectURL(blob);
      const link = document.createElement('a');
      link.href = url;
      link.setAttribute('download', `students_${selectedClassForStudents.code}.xlsx`);
      document.body.appendChild(link);
      link.click();
      link.remove();
    } catch (error) {
      toast.error('Lỗi khi xuất file Excel');
    }
  };

  const handleImportStudents = async (file: File) => {
    if (!selectedClassForStudents) return;
    try {
      const result = await toast.promise(
        studentService.importFromExcel(selectedClassForStudents.id, file),
        {
          loading: 'Đang xử lý file...',
          success: (res) => `Đã nhập ${res.success}/${res.total} sinh viên thành công!`,
          error: 'Lỗi khi nhập dữ liệu'
        }
      );

      if (result.failed > 0) {
        console.error('Import errors:', result.errors);
        toast.error(`Có ${result.failed} dòng bị lỗi. Kiểm tra console để biết chi tiết.`);
      }

      // Refresh list
      setDrillLoading(true);
      const updatedStudents = await studentService.getAll(selectedClassForStudents.id);
      setStudentsOfClass(updatedStudents);
      setDrillLoading(false);
    } catch (error) {
      console.error('Import error:', error);
    }
  };

  if (loading) return (
    <div className="flex items-center justify-center min-h-screen bg-[#0a0a0b]">
       <div className="animate-spin rounded-full h-12 w-12 border-t-2 border-b-2 border-blue-500"></div>
    </div>
  );

  if (!department) return null;

  return (
    <div className="min-h-screen bg-[#0a0a0b] text-foreground p-4 md:p-8 space-y-8">
      <div className="flex items-center justify-between">
        <Button variant="ghost" onClick={() => navigate('/departments')} className="text-foreground/60 hover:text-foreground group">
          <ArrowLeft className="w-5 h-5 mr-2 group-hover:-translate-x-1 transition-transform" />
          Quay lại danh sách
        </Button>
      </div>

      <div className="grid grid-cols-1 lg:grid-cols-3 gap-8">
        <div className="lg:col-span-1 space-y-6">
          <motion.div initial={{ opacity: 0, x: -20 }} animate={{ opacity: 1, x: 0 }}>
            <Card className="relative overflow-hidden group">
              <div className="absolute top-0 right-0 w-32 h-32 bg-blue-500/10 rounded-bl-full -mr-8 -mt-8 blur-2xl group-hover:bg-blue-500/20 transition-colors" />
              <div className="relative">
                <div className="flex justify-between items-start mb-6">
                  <div className="w-16 h-16 rounded-2xl bg-blue-500/10 border border-blue-500/20 flex items-center justify-center">
                    <Library className="w-8 h-8 text-blue-400" />
                  </div>
                  <button 
                    onClick={() => { setActiveTab('department'); handleOpenModal(department); }}
                    className="p-2 text-foreground/40 hover:text-foreground hover:bg-foreground/5 rounded-lg transition-colors group/edit"
                    title="Chỉnh sửa thông tin khoa"
                  >
                    <Edit2 className="w-5 h-5 group-hover/edit:scale-110 transition-transform" />
                  </button>
                </div>
                <p className="text-sm font-bold text-blue-400 uppercase tracking-[0.2em] mb-2">{department.code}</p>
                <h2 className="text-3xl font-bold text-foreground mb-4 leading-tight">{department.name}</h2>
                <p className="text-foreground/60 leading-relaxed mb-8">{department.description || 'Chưa có mô tả chi tiết cho khoa này.'}</p>
                <div className="space-y-4">
                  <div className="flex items-center text-sm group/item">
                    <div className="p-2 rounded-lg bg-foreground/5 mr-3 group-hover/item:bg-foreground/10 transition-colors">
                      <Mail className="w-4 h-4 text-foreground/40 group-hover/item:text-blue-400" />
                    </div>
                    <span className="text-foreground/80">{department.email || 'N/A'}</span>
                  </div>
                  <div className="flex items-center text-sm group/item">
                    <div className="p-2 rounded-lg bg-foreground/5 mr-3 group-hover/item:bg-foreground/10 transition-colors">
                      <Phone className="w-4 h-4 text-foreground/40 group-hover/item:text-blue-400" />
                    </div>
                    <span className="text-foreground/80">{department.phoneNumber || 'N/A'}</span>
                  </div>
                  <div className="flex items-center text-sm group/item">
                    <div className="p-2 rounded-lg bg-foreground/5 mr-3 group-hover/item:bg-foreground/10 transition-colors">
                      <MapPin className="w-4 h-4 text-foreground/40 group-hover/item:text-blue-400" />
                    </div>
                    <span className="text-foreground/80">{department.location || 'N/A'}</span>
                  </div>
                </div>
              </div>
            </Card>
          </motion.div>

          <div className="grid grid-cols-2 gap-4">
            <Card className="p-4 flex flex-col items-center justify-center text-center">
              <BookOpen className="w-5 h-5 text-purple-400 mb-2" />
              <span className="text-2xl font-bold text-foreground">{majors.length}</span>
              <span className="text-xs text-foreground/40 uppercase tracking-widest font-bold">Ngành học</span>
            </Card>
            <Card className="p-4 flex flex-col items-center justify-center text-center">
              <Users className="w-5 h-5 text-emerald-400 mb-2" />
              <span className="text-2xl font-bold text-foreground">{staff.length}</span>
              <span className="text-xs text-foreground/40 uppercase tracking-widest font-bold">Giảng viên</span>
            </Card>
          </div>

          <nav className="space-y-2 mt-8">
            {[
              { id: 'majors', label: 'Ngành học', icon: GraduationCap, color: 'text-blue-400' },
              { id: 'staff', label: 'Giảng viên', icon: Users, color: 'text-emerald-400' },
              { id: 'programs', label: 'Chương trình', icon: BookOpen, color: 'text-purple-400' },
              { id: 'classes', label: 'Lớp học', icon: Library, color: 'text-amber-400' },
            ].map((tab) => (
              <button
                key={tab.id}
                onClick={() => { setActiveTab(tab.id as TabType); setSearchTerm(''); }}
                className={cn(
                  "w-full flex items-center px-4 py-3 rounded-xl transition-all duration-200 group",
                  activeTab === tab.id ? "bg-foreground/10 text-foreground shadow-lg border border-foreground/10" : "text-foreground/40 hover:bg-foreground/5 hover:text-foreground"
                )}
              >
                <tab.icon className={cn("w-5 h-5 mr-3 transition-colors", activeTab === tab.id ? tab.color : "text-foreground/20 group-hover:text-foreground/40")} />
                <span className="font-medium">{tab.label}</span>
                {activeTab === tab.id && <motion.div layoutId="tab-indicator" className="ml-auto w-1.5 h-1.5 rounded-full bg-blue-500 shadow-[0_0_8px_rgba(59,130,246,0.6)]" />}
              </button>
            ))}
          </nav>
        </div>

        <div className="lg:col-span-2 space-y-6">
          <motion.div key={activeTab} initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} transition={{ duration: 0.2 }}>
            <div className="flex flex-col md:flex-row md:items-center justify-between gap-4 mb-6">
              <h3 className="text-2xl font-bold text-foreground flex items-center capitalize">
                Danh sách {activeTab === 'majors' ? 'Ngành học' : activeTab === 'staff' ? 'Giảng viên' : activeTab === 'programs' ? 'Chương trình đào tạo' : 'Lớp học'}
              </h3>
              {isAdminOrStaff && (
                <Button onClick={() => handleOpenModal()} className="bg-foreground/10 hover:bg-foreground/20 text-foreground border border-foreground/10 group">
                  <Plus className="w-4 h-4 mr-2 group-hover:rotate-90 transition-transform" />
                  Thêm mới
                </Button>
              )}
            </div>

            <Card className="mb-6">
              <div className="relative">
                <Search className="absolute left-3 top-1/2 -translate-y-1/2 w-4 h-4 text-foreground/40" />
                <input
                  type="text"
                  placeholder={`Tìm kiếm...`}
                  className="w-full bg-transparent border-none focus:ring-0 text-foreground pl-10 h-10"
                  value={searchTerm}
                  onChange={(e) => setSearchTerm(e.target.value)}
                />
              </div>
            </Card>

            <div className="grid grid-cols-1 gap-4">
              {activeTab === 'majors' && (
                <MajorTab 
                  majors={majors} 
                  searchTerm={searchTerm} 
                  isAdminOrStaff={isAdminOrStaff} 
                  onEdit={(m) => handleOpenModal(m)} 
                  onDelete={(id) => handleDelete('majors', id)} 
                  onSelectMajor={(m) => setSelectedMajorForClasses(m)}
                  onViewProgram={(m) => handleViewProgram(m)}
                />
              )}
              {activeTab === 'staff' && (
                <StaffTab 
                  staff={staff} 
                  searchTerm={searchTerm} 
                  isAdminOrStaff={isAdminOrStaff} 
                  onEdit={(s) => handleOpenModal(s)} 
                  onDelete={(id) => handleDelete('staff', id)}
                />
              )}
              {activeTab === 'programs' && (
                <ProgramTab 
                  programs={programs} 
                  searchTerm={searchTerm} 
                  isAdminOrStaff={isAdminOrStaff} 
                  onEdit={(p) => handleOpenModal(p)} 
                  onDelete={(id) => handleDelete('programs', id)}
                />
              )}
              {activeTab === 'classes' && (
                <ClassTab 
                  studentClasses={studentClasses} 
                  searchTerm={searchTerm} 
                  isAdminOrStaff={isAdminOrStaff} 
                  onEdit={(c) => handleOpenModal(c)} 
                  onDelete={(id) => handleDelete('classes', id)}
                  onSelectClass={(c) => { setSelectedMajorForClasses({ id: c.majorId } as any); setSelectedClassForStudents(c); }}
                />
              )}
            </div>
          </motion.div>
        </div>
      </div>

      <DepartmentCRUDModal 
        isOpen={isModalOpen}
        onClose={() => setIsModalOpen(false)}
        activeTab={activeTab}
        editingItem={editingItem}
        positions={positions}
        majors={majors}
        staff={staff}
        onSaveMajors={handleSaveMajors}
        onSaveStaff={handleSaveStaff}
        onSaveProgram={handleSaveProgram}
        onSaveClass={handleSaveClass}
        onSaveDepartment={handleSaveDepartment}
      />

      <DrillDownModal 
        selectedMajor={selectedMajorForClasses}
        selectedClass={selectedClassForStudents}
        classesOfMajor={classesOfMajor}
        studentsOfClass={studentsOfClass}
        loading={drillLoading}
        onClose={() => { setSelectedMajorForClasses(null); setSelectedClassForStudents(null); }}
        onSelectClass={(cls) => setSelectedClassForStudents(cls)}
        onBackToClasses={() => setSelectedClassForStudents(null)}
        isAdminOrStaff={isAdminOrStaff}
        onSaveStudent={handleSaveStudent}
        onDeleteStudent={handleDeleteStudent}
        onExportStudents={handleExportStudents}
        onImportStudents={handleImportStudents}
      />
    </div>
  );
}
