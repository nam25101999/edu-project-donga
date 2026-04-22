import { useState } from 'react';
import { motion, AnimatePresence } from 'framer-motion';
import { X, BookOpen, GraduationCap, Clock, Hash, FileText } from 'lucide-react';
import { Card } from '@/components/ui/Card';
import { Button } from '@/components/ui/Button';
import { trainingProgramService, type TrainingProgramRequest } from '@/services/trainingProgramService';
import toast from 'react-hot-toast';

interface Props {
  isOpen: boolean;
  onClose: () => void;
  onSuccess: (program: any) => void;
  majorId: string;
  majorName?: string;
  majorCode?: string;
}

export default function TrainingProgramCRUDModal({ isOpen, onClose, onSuccess, majorId, majorName, majorCode }: Props) {
  const [loading, setLoading] = useState(false);
  const [formData, setFormData] = useState<Partial<TrainingProgramRequest>>({
    code: majorCode ? `CTDT-${majorCode}` : '',
    name: majorName ? `Chương trình đào tạo ${majorName}` : '',
    majorId: majorId,
    totalCredits: 120,
    durationYears: 4,
    degree: 'Kỹ sư',
  });

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      setLoading(true);
      const result = await trainingProgramService.create(formData as TrainingProgramRequest);
      toast.success('Khởi tạo chương trình đào tạo thành công!');
      onSuccess(result);
      onClose();
    } catch (error) {
      console.error('Failed to create program:', error);
      toast.error('Lỗi khi tạo chương trình đào tạo');
    } finally {
      setLoading(false);
    }
  };

  return (
    <AnimatePresence>
      {isOpen && (
        <div className="fixed inset-0 z-50 flex items-center justify-center p-4">
          <motion.div
            initial={{ opacity: 0 }}
            animate={{ opacity: 1 }}
            exit={{ opacity: 0 }}
            onClick={onClose}
            className="absolute inset-0 bg-background/80 backdrop-blur-sm"
          />
          <motion.div
            initial={{ opacity: 0, scale: 0.95, y: 20 }}
            animate={{ opacity: 1, scale: 1, y: 0 }}
            exit={{ opacity: 0, scale: 0.95, y: 20 }}
            className="w-full max-w-lg relative"
          >
            <Card className="border-foreground/10 shadow-2xl bg-slate-900/90 backdrop-blur-xl">
              <div className="flex items-center justify-between p-6 border-b border-foreground/10">
                <div className="flex items-center space-x-3">
                  <div className="p-2 bg-blue-500/20 rounded-lg">
                    <BookOpen className="w-5 h-5 text-blue-400" />
                  </div>
                  <div>
                    <h3 className="text-xl font-bold text-foreground">Tạo chương trình đào tạo</h3>
                    <p className="text-xs text-foreground/40">Gắn với ngành: {majorName}</p>
                  </div>
                </div>
                <button onClick={onClose} className="text-foreground/20 hover:text-foreground transition-colors">
                  <X className="w-6 h-6" />
                </button>
              </div>

              <form onSubmit={handleSubmit} className="p-6 space-y-4">
                <div className="grid grid-cols-2 gap-4">
                  <div className="space-y-2 col-span-2">
                    <label className="text-xs font-bold text-foreground/40 uppercase tracking-widest flex items-center">
                      <FileText className="w-3 h-3 mr-2" /> Tên chương trình
                    </label>
                    <input
                      required
                      value={formData.name}
                      onChange={e => setFormData({ ...formData, name: e.target.value })}
                      className="w-full bg-foreground/5 border border-foreground/10 rounded-xl px-4 py-3 text-foreground focus:outline-none focus:ring-2 focus:ring-blue-500/20 focus:border-blue-500/40 transition-all"
                      placeholder="Ví dụ: Chương trình đào tạo Kỹ thuật Cơ khí 2024"
                    />
                  </div>

                  <div className="space-y-2">
                    <label className="text-xs font-bold text-foreground/40 uppercase tracking-widest flex items-center">
                      <Hash className="w-3 h-3 mr-2" /> Mã chương trình
                    </label>
                    <input
                      required
                      value={formData.code}
                      onChange={e => setFormData({ ...formData, code: e.target.value })}
                      className="w-full bg-foreground/5 border border-foreground/10 rounded-xl px-4 py-3 text-foreground focus:outline-none focus:ring-2 focus:ring-blue-500/20 focus:border-blue-500/40 transition-all font-mono"
                    />
                  </div>

                  <div className="space-y-2">
                    <label className="text-xs font-bold text-foreground/40 uppercase tracking-widest flex items-center">
                      <GraduationCap className="w-3 h-3 mr-2" /> Văn bằng
                    </label>
                    <select
                      value={formData.degree}
                      onChange={e => setFormData({ ...formData, degree: e.target.value })}
                      className="w-full bg-foreground/5 border border-foreground/10 rounded-xl px-4 py-3 text-foreground focus:outline-none focus:ring-2 focus:ring-blue-500/20 focus:border-blue-500/40 transition-all"
                    >
                      <option value="Kỹ sư">Kỹ sư</option>
                      <option value="Cử nhân">Cử nhân</option>
                      <option value="Thạc sĩ">Thạc sĩ</option>
                      <option value="Tiến sĩ">Tiến sĩ</option>
                    </select>
                  </div>

                  <div className="space-y-2">
                    <label className="text-xs font-bold text-foreground/40 uppercase tracking-widest flex items-center">
                      <BookOpen className="w-3 h-3 mr-2" /> Số tín chỉ
                    </label>
                    <input
                      type="number"
                      required
                      value={formData.totalCredits}
                      onChange={e => setFormData({ ...formData, totalCredits: parseInt(e.target.value) })}
                      className="w-full bg-foreground/5 border border-foreground/10 rounded-xl px-4 py-3 text-foreground focus:outline-none focus:ring-2 focus:ring-blue-500/20 focus:border-blue-500/40 transition-all"
                    />
                  </div>

                  <div className="space-y-2">
                    <label className="text-xs font-bold text-foreground/40 uppercase tracking-widest flex items-center">
                      <Clock className="w-3 h-3 mr-2" /> Thời gian (Năm)
                    </label>
                    <input
                      type="number"
                      step="0.5"
                      required
                      value={formData.durationYears}
                      onChange={e => setFormData({ ...formData, durationYears: parseFloat(e.target.value) })}
                      className="w-full bg-foreground/5 border border-foreground/10 rounded-xl px-4 py-3 text-foreground focus:outline-none focus:ring-2 focus:ring-blue-500/20 focus:border-blue-500/40 transition-all"
                    />
                  </div>
                </div>

                <div className="pt-4 flex space-x-3">
                  <Button
                    type="button"
                    variant="outline"
                    onClick={onClose}
                    className="flex-1 border-foreground/10 hover:bg-foreground/5"
                  >
                    Hủy
                  </Button>
                  <Button
                    type="submit"
                    loading={loading}
                    className="flex-1 bg-gradient-to-r from-blue-600 to-indigo-600 hover:from-blue-500 hover:to-indigo-500 text-foreground shadow-lg shadow-blue-500/20"
                  >
                    Khởi tạo ngay
                  </Button>
                </div>
              </form>
            </Card>
          </motion.div>
        </div>
      )}
    </AnimatePresence>
  );
}
