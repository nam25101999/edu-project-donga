import { useState } from 'react';
import { Modal } from '@/components/ui/Modal';
import { Button } from '@/components/ui/Button';
import { 
  Users, 
  ChevronRight, 
  ArrowLeft as BackIcon,
  LayoutGrid,
  Search,
  Plus,
  Edit2,
  Trash2,
  User,
  Calendar,
  MoreVertical,
  Download,
  Upload,
  FileSpreadsheet
} from 'lucide-react';
import type { Major } from '@/services/majorService';
import type { StudentClass } from '@/services/studentClassService';
import type { Student } from '@/services/studentService';
import { StudentForm } from './StudentForm';

interface DrillDownModalProps {
  selectedMajor: Major | null;
  selectedClass: StudentClass | null;
  classesOfMajor: StudentClass[];
  studentsOfClass: Student[];
  loading: boolean;
  onClose: () => void;
  onSelectClass: (cls: StudentClass) => void;
  onBackToClasses: () => void;
  isAdminOrStaff?: boolean;
  onSaveStudent?: (data: any) => Promise<void>;
  onDeleteStudent?: (id: string) => Promise<void>;
  onExportStudents?: () => Promise<void>;
  onImportStudents?: (file: File) => Promise<void>;
}

export const DrillDownModal = ({
  selectedMajor,
  selectedClass,
  classesOfMajor,
  studentsOfClass,
  loading,
  onClose,
  onSelectClass,
  onBackToClasses,
  isAdminOrStaff = true,
  onSaveStudent,
  onDeleteStudent,
  onExportStudents,
  onImportStudents
}: DrillDownModalProps) => {
  const [searchTerm, setSearchTerm] = useState('');
  const [isStudentFormOpen, setIsStudentFormOpen] = useState(false);
  const [editingStudent, setEditingStudent] = useState<Student | null>(null);

  const isOpen = !!selectedMajor;
  const title = selectedClass
    ? `Danh sách sinh viên - Lớp ${selectedClass.name}`
    : selectedMajor
      ? `Lớp hành chính - Ngành ${selectedMajor.name}`
      : '';

  const filteredStudents = studentsOfClass.filter(s => 
    s.fullName?.toLowerCase().includes(searchTerm.toLowerCase()) ||
    s.code?.toLowerCase().includes(searchTerm.toLowerCase())
  );

  const handleOpenAddForm = () => {
    setEditingStudent(null);
    setIsStudentFormOpen(true);
  };

  const handleOpenEditForm = (student: Student) => {
    setEditingStudent(student);
    setIsStudentFormOpen(true);
  };

  const handleSave = async (data: any) => {
    if (onSaveStudent) {
      await onSaveStudent({
        ...data,
        studentClasseId: selectedClass?.id,
        majorId: selectedMajor?.id,
        id: editingStudent?.id
      });
      setIsStudentFormOpen(false);
    }
  };

  const handleFileChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const file = e.target.files?.[0];
    if (file && onImportStudents) {
      onImportStudents(file);
      // Reset input
      e.target.value = '';
    }
  };

  return (
    <Modal
      isOpen={isOpen}
      onClose={onClose}
      title={title}
      maxWidth={selectedClass ? "max-w-7xl" : "max-w-5xl"}
    >
      <div className="min-h-[500px]">
        {selectedClass ? (
          <div className="space-y-4">
            {isStudentFormOpen ? (
              <div className="p-6 bg-foreground/5 rounded-2xl border border-foreground/10 animate-in fade-in slide-in-from-bottom-4 duration-300">
                <div className="flex items-center justify-between mb-6">
                   <h3 className="text-xl font-bold text-foreground flex items-center gap-2">
                     {editingStudent ? <Edit2 className="w-5 h-5 text-blue-400" /> : <Plus className="w-5 h-5 text-blue-400" />}
                     {editingStudent ? 'Cập nhật sinh viên' : 'Thêm sinh viên mới'}
                   </h3>
                </div>
                <StudentForm 
                   initialData={editingStudent || {}} 
                   onSubmit={handleSave} 
                   onCancel={() => setIsStudentFormOpen(false)}
                />
              </div>
            ) : (
              <>
                <div className="flex flex-col md:flex-row md:items-center justify-between gap-4 sticky top-0 py-2 bg-[#0a0a0b] z-10">
                  <Button
                    variant="ghost"
                    size="sm"
                    onClick={onBackToClasses}
                    className="text-blue-400 hover:text-blue-300 hover:bg-blue-400/10 w-fit"
                  >
                    <BackIcon className="w-4 h-4 mr-2" /> Quay lại 
                  </Button>

                  <div className="flex items-center gap-3">
                    <div className="relative group">
                      <Search className="absolute left-3 top-1/2 -translate-y-1/2 w-4 h-4 text-foreground/20 group-focus-within:text-blue-400 transition-colors" />
                      <input 
                        type="text" 
                        placeholder="Tìm theo tên, MSSV..."
                        className="bg-foreground/5 border border-foreground/10 rounded-xl pl-9 pr-4 py-2 text-sm text-foreground focus:outline-none focus:border-blue-500/50 w-full md:w-64 transition-all"
                        value={searchTerm}
                        onChange={(e) => setSearchTerm(e.target.value)}
                      />
                    </div>
                    {isAdminOrStaff && (
                      <div className="flex items-center gap-2">
                        <input
                          type="file"
                          id="excel-import"
                          className="hidden"
                          accept=".xlsx, .xls"
                          onChange={handleFileChange}
                        />
                        <Button 
                          variant="ghost" 
                          size="sm" 
                          onClick={() => document.getElementById('excel-import')?.click()}
                          className="text-emerald-400 hover:text-emerald-300 hover:bg-emerald-400/10"
                        >
                          <Upload className="w-4 h-4 mr-1" /> Nhập Excel
                        </Button>
                        <Button 
                          variant="ghost" 
                          size="sm" 
                          onClick={onExportStudents}
                          className="text-amber-400 hover:text-amber-300 hover:bg-amber-400/10"
                        >
                          <Download className="w-4 h-4 mr-1" /> Xuất Excel
                        </Button>
                        <Button variant="primary" size="sm" onClick={handleOpenAddForm} className="shadow-lg shadow-blue-500/20">
                          <Plus className="w-4 h-4 mr-1" /> Thêm SV
                        </Button>
                      </div>
                    )}
                  </div>
                </div>

                {loading ? (
                  <div className="flex items-center justify-center py-20">
                    <div className="animate-spin rounded-full h-8 w-8 border-b-2 border-blue-500"></div>
                  </div>
                ) : studentsOfClass.length === 0 ? (
                  <div className="text-center py-20 bg-foreground/5 rounded-2xl border border-foreground/5">
                    <Users className="w-12 h-12 text-foreground/10 mx-auto mb-4" />
                    <p className="text-foreground/40">Chưa có sinh viên nào trong lớp này</p>
                  </div>
                ) : (
                  <div className="overflow-x-auto rounded-2xl border border-foreground/5">
                    <table className="w-full text-left border-collapse">
                      <thead>
                        <tr className="bg-foreground/5">
                          <th className="px-5 py-4 text-[10px] font-bold text-foreground/40 uppercase tracking-widest border-b border-foreground/5">MSSV</th>
                          <th className="px-5 py-4 text-[10px] font-bold text-foreground/40 uppercase tracking-widest border-b border-foreground/5">Họ và Tên</th>
                          <th className="px-5 py-4 text-[10px] font-bold text-foreground/40 uppercase tracking-widest border-b border-foreground/5">Giới tính</th>
                          <th className="px-5 py-4 text-[10px] font-bold text-foreground/40 uppercase tracking-widest border-b border-foreground/5">Ngày sinh</th>
                          <th className="px-5 py-4 text-[10px] font-bold text-foreground/40 uppercase tracking-widest border-b border-foreground/5">Trạng thái</th>
                          <th className="px-5 py-4 text-center border-b border-foreground/5"></th>
                        </tr>
                      </thead>
                      <tbody className="divide-y divide-white/5">
                        {filteredStudents.map((student) => (
                          <tr key={student.id} className="group hover:bg-foreground/[0.02] transition-colors">
                            <td className="px-5 py-4 text-sm font-mono text-blue-400/80">{student.code}</td>
                            <td className="px-5 py-4">
                              <div className="flex items-center space-x-3">
                                <div className="w-8 h-8 rounded-full bg-blue-500/10 flex items-center justify-center text-[10px] font-bold text-blue-400 border border-blue-500/20">
                                  {student.fullName?.[0]}
                                </div>
                                <span className="text-sm font-bold text-foreground uppercase">{student.fullName}</span>
                              </div>
                            </td>
                            <td className="px-5 py-4">
                               <span className={`text-xs px-2 py-0.5 rounded-full border ${
                                 student.gender === 'Female' 
                                  ? 'bg-pink-500/10 text-pink-400 border-pink-500/20' 
                                  : 'bg-blue-500/10 text-blue-400 border-blue-500/20'
                               }`}>
                                 {student.gender === 'Female' ? 'Nữ' : 'Nam'}
                               </span>
                            </td>
                            <td className="px-5 py-4 text-xs text-foreground/60">
                               <span className="flex items-center gap-2">
                                 <Calendar className="w-3 h-3" />
                                 {student.dateOfBirth}
                               </span>
                            </td>
                            <td className="px-5 py-4">
                              <span className={`text-[10px] font-bold px-2 py-1 rounded-md border ${
                                student.status === 'ACTIVE'
                                  ? 'bg-emerald-500/10 text-emerald-400 border-emerald-500/20'
                                  : 'bg-red-500/10 text-red-400 border-red-500/20'
                              }`}>
                                {student.status === 'ACTIVE' ? 'ĐANG HỌC' : 'NGHỈ HỌC'}
                              </span>
                            </td>
                            <td className="px-5 py-4 text-right">
                               <div className="flex items-center justify-end space-x-1 opacity-0 group-hover:opacity-100 transition-opacity">
                                  <button 
                                    onClick={() => handleOpenEditForm(student)}
                                    className="p-2 hover:bg-foreground/10 rounded-lg text-foreground/40 hover:text-blue-400 transition-all"
                                  >
                                    <Edit2 className="w-4 h-4" />
                                  </button>
                                  <button 
                                    onClick={() => onDeleteStudent?.(student.id)}
                                    className="p-2 hover:bg-red-400/10 rounded-lg text-foreground/40 hover:text-red-400 transition-all"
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
                )}
              </>
            )}
          </div>
        ) : (
          <div className="space-y-4">
            {loading ? (
              <div className="flex items-center justify-center py-20">
                <div className="animate-spin rounded-full h-8 w-8 border-b-2 border-blue-500"></div>
              </div>
            ) : classesOfMajor.length === 0 ? (
              <div className="text-center py-20 bg-foreground/5 rounded-2xl border border-foreground/5">
                <LayoutGrid className="w-12 h-12 text-foreground/10 mx-auto mb-4" />
                <p className="text-foreground/40">Ngành này chưa có lớp hành chính nào</p>
              </div>
            ) : (
              <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
                {classesOfMajor.map((cls) => (
                  <div
                    key={cls.id}
                    className="group p-5 rounded-2xl bg-foreground/5 border border-foreground/5 hover:border-blue-500/30 hover:bg-blue-500/5 transition-all cursor-pointer flex items-center justify-between"
                    onClick={() => onSelectClass(cls)}
                  >
                    <div className="flex items-center space-x-4">
                      <div className="w-12 h-12 rounded-xl bg-blue-500/10 flex items-center justify-center group-hover:scale-110 transition-transform">
                        <Users className="w-6 h-6 text-blue-400" />
                      </div>
                      <div>
                        <p className="text-[10px] font-bold text-blue-400 uppercase tracking-widest">{cls.code}</p>
                        <h4 className="text-base font-bold text-foreground group-hover:text-blue-200">{cls.name}</h4>
                        <p className="text-xs text-foreground/40 mt-0.5 italic">Cố vấn: {cls.advisorName || 'Chưa phân công'}</p>
                      </div>
                    </div>
                    <ChevronRight className="w-5 h-5 text-foreground/10 group-hover:text-blue-500 group-hover:translate-x-1 transition-all" />
                  </div>
                ))}
              </div>
            )}
          </div>
        )}
      </div>
    </Modal>
  );
};
