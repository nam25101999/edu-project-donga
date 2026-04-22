import { motion, AnimatePresence } from 'framer-motion';
import { GraduationCap, Edit, Trash2, ChevronRight, BookOpen } from 'lucide-react';
import { Button } from '@/components/ui/Button';
import type { Major } from '@/services/majorService';

interface MajorTabProps {
  majors: Major[];
  searchTerm: string;
  isAdminOrStaff: boolean;
  onEdit: (major: Major) => void;
  onDelete: (id: string) => void;
  onSelectMajor: (major: Major) => void;
  onViewProgram: (major: Major) => void;
}

export const MajorTab = ({
  majors,
  searchTerm,
  isAdminOrStaff,
  onEdit,
  onDelete,
  onSelectMajor,
  onViewProgram
}: MajorTabProps) => {
  const filteredMajors = majors.filter(m =>
    (m.name?.toLowerCase().includes(searchTerm.toLowerCase())) ||
    (m.code?.toLowerCase().includes(searchTerm.toLowerCase()))
  );

  return (
    <AnimatePresence mode="popLayout">
      {filteredMajors.map((major, idx) => (
        <motion.div 
          key={major.id} 
          initial={{ opacity: 0, x: 20 }} 
          animate={{ opacity: 1, x: 0 }} 
          transition={{ delay: idx * 0.05 }}
        >
          <div
            className="group glass-morphism p-5 flex items-center justify-between hover:bg-foreground/5 transition-all border border-foreground/5 hover:border-foreground/20 rounded-2xl cursor-pointer"
            onClick={() => onSelectMajor(major)}
          >
            <div className="flex items-center space-x-4">
              <div className="w-12 h-12 rounded-xl bg-gradient-to-br from-blue-500/20 to-purple-500/20 flex items-center justify-center group-hover:scale-110 transition-transform">
                <GraduationCap className="w-6 h-6 text-blue-300" />
              </div>
              <div>
                <span className="text-[10px] font-bold text-blue-400 bg-blue-400/10 px-2 py-0.5 rounded-full border border-blue-400/20">{major.code}</span>
                <h4 className="text-lg font-bold text-foreground group-hover:text-blue-200 transition-colors">{major.name}</h4>
                <p className="text-xs text-foreground/40 font-medium">{major.nameEn || 'N/A'}</p>
              </div>
            </div>

            <div className="flex items-center space-x-2 opacity-0 group-hover:opacity-100 transition-opacity">
              {isAdminOrStaff && (
                <>
                  <button
                    className="h-8 w-8 flex items-center justify-center rounded-lg text-blue-400/60 hover:text-blue-400 hover:bg-blue-400/10 transition-colors"
                    title="Xem chương trình đào tạo"
                    onClick={(e) => {
                      e.stopPropagation();
                      onViewProgram(major);
                    }}
                  >
                    <BookOpen className="w-4 h-4" />
                  </button>
                  <button
                    className="h-8 w-8 flex items-center justify-center rounded-lg text-foreground/40 hover:text-foreground hover:bg-foreground/10 transition-colors"
                    onClick={(e) => {
                      e.stopPropagation();
                      onEdit(major);
                    }}
                  >
                    <Edit className="w-4 h-4" />
                  </button>
                  <button
                    className="h-8 w-8 flex items-center justify-center rounded-lg text-red-400/40 hover:text-red-400 hover:bg-red-400/10 transition-colors"
                    onClick={(e) => {
                      e.stopPropagation();
                      onDelete(major.id);
                    }}
                  >
                    <Trash2 className="w-4 h-4" />
                  </button>
                </>
              )}
              <ChevronRight className="w-5 h-5 text-foreground/20" />
            </div>
          </div>
        </motion.div>
      ))}
    </AnimatePresence>
  );
};
