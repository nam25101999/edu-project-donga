import { motion, AnimatePresence } from 'framer-motion';
import { BookOpen, Edit, Trash2, Clock, GraduationCap } from 'lucide-react';
import type { TrainingProgram } from '@/services/trainingProgramService';

interface ProgramTabProps {
  programs: TrainingProgram[];
  searchTerm: string;
  isAdminOrStaff: boolean;
  onEdit: (program: TrainingProgram) => void;
  onDelete: (id: string) => void;
}

export const ProgramTab = ({
  programs,
  searchTerm,
  isAdminOrStaff,
  onEdit,
  onDelete
}: ProgramTabProps) => {
  const filteredPrograms = programs.filter(p =>
    (p.name?.toLowerCase().includes(searchTerm.toLowerCase())) ||
    (p.code?.toLowerCase().includes(searchTerm.toLowerCase()))
  );

  return (
    <AnimatePresence mode="popLayout">
      {filteredPrograms.map((program, idx) => (
        <motion.div 
          key={program.id} 
          initial={{ opacity: 0, x: 20 }} 
          animate={{ opacity: 1, x: 0 }} 
          transition={{ delay: idx * 0.05 }}
        >
          <div className="group glass-morphism p-5 flex items-center justify-between hover:bg-foreground/5 transition-all border border-foreground/5 hover:border-foreground/20 rounded-2xl">
            <div className="flex items-center space-x-4">
              <div className="w-12 h-12 rounded-xl bg-purple-500/10 border border-purple-500/20 flex items-center justify-center group-hover:scale-110 transition-transform">
                <BookOpen className="w-6 h-6 text-purple-400" />
              </div>
              <div>
                <div className="flex items-center gap-2 mb-1">
                  <span className="text-[10px] font-bold text-purple-400 bg-purple-400/10 px-2 py-0.5 rounded-full border border-purple-400/20">{program.code}</span>
                  <span className="text-[10px] font-bold text-foreground/40 border border-foreground/10 px-2 py-0.5 rounded-full">{program.degree}</span>
                </div>
                <h4 className="text-lg font-bold text-foreground group-hover:text-purple-200 transition-colors uppercase">{program.name}</h4>
                <div className="flex items-center gap-4 mt-1">
                  <div className="flex items-center text-xs text-foreground/40">
                    <Clock className="w-3 h-3 mr-1" /> {program.durationYears} năm
                  </div>
                  <div className="flex items-center text-xs text-foreground/40">
                    <GraduationCap className="w-3 h-3 mr-1" /> {program.totalCredits} tín chỉ
                  </div>
                </div>
              </div>
            </div>

            <div className="flex items-center space-x-2 opacity-0 group-hover:opacity-100 transition-opacity">
              {isAdminOrStaff && (
                <>
                  <button
                    className="h-8 w-8 flex items-center justify-center rounded-lg text-foreground/40 hover:text-foreground hover:bg-foreground/10 transition-colors"
                    onClick={() => onEdit(program)}
                  >
                    <Edit className="w-4 h-4" />
                  </button>
                  <button
                    className="h-8 w-8 flex items-center justify-center rounded-lg text-red-400/40 hover:text-red-400 hover:bg-red-400/10 transition-colors"
                    onClick={() => onDelete(program.id)}
                  >
                    <Trash2 className="w-4 h-4" />
                  </button>
                </>
              )}
            </div>
          </div>
        </motion.div>
      ))}
    </AnimatePresence>
  );
};
