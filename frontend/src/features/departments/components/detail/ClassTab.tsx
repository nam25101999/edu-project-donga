import { motion, AnimatePresence } from 'framer-motion';
import { Library, Edit, Trash2 } from 'lucide-react';
import type { StudentClass } from '@/services/studentClassService';

interface ClassTabProps {
  studentClasses: StudentClass[];
  searchTerm: string;
  isAdminOrStaff: boolean;
  onEdit: (cls: StudentClass) => void;
  onDelete: (id: string) => void;
  onSelectClass: (cls: StudentClass) => void;
}

export const ClassTab = ({
  studentClasses,
  searchTerm,
  isAdminOrStaff,
  onEdit,
  onDelete,
  onSelectClass
}: ClassTabProps) => {
  const filteredClasses = studentClasses.filter(c =>
    (c.name?.toLowerCase().includes(searchTerm.toLowerCase())) ||
    (c.code?.toLowerCase().includes(searchTerm.toLowerCase()))
  );

  return (
    <AnimatePresence mode="popLayout">
      {filteredClasses.map((cls, idx) => (
        <motion.div 
          key={cls.id} 
          initial={{ opacity: 0, x: 20 }} 
          animate={{ opacity: 1, x: 0 }} 
          transition={{ delay: idx * 0.05 }}
        >
          <div 
            className="group glass-morphism p-5 flex items-center justify-between hover:bg-foreground/5 transition-all border border-foreground/5 hover:border-foreground/20 rounded-2xl cursor-pointer"
            onClick={() => onSelectClass(cls)}
          >
            <div className="flex items-center space-x-4">
              <div className="w-12 h-12 rounded-xl bg-amber-500/10 border border-amber-500/20 flex items-center justify-center group-hover:scale-110 transition-transform">
                <Library className="w-6 h-6 text-amber-400" />
              </div>
              <div>
                <div className="flex items-center gap-2 mb-1">
                  <span className="text-[10px] font-bold text-amber-400 bg-amber-400/10 px-2 py-0.5 rounded-full border border-amber-400/20">{cls.code}</span>
                </div>
                <h4 className="text-lg font-bold text-foreground group-hover:text-amber-200 transition-colors uppercase">{cls.name}</h4>
                <p className="text-xs text-foreground/40 font-medium">Khóa: {cls.academicYearName} | SV: {cls.studentCount || 0}</p>
              </div>
            </div>

            <div className="flex items-center space-x-2 opacity-0 group-hover:opacity-100 transition-opacity">
              {isAdminOrStaff && (
                <>
                  <button
                    className="h-8 w-8 flex items-center justify-center rounded-lg text-foreground/40 hover:text-foreground hover:bg-foreground/10 transition-colors"
                    onClick={(e) => {
                      e.stopPropagation();
                      onEdit(cls);
                    }}
                  >
                    <Edit className="w-4 h-4" />
                  </button>
                  <button
                    className="h-8 w-8 flex items-center justify-center rounded-lg text-red-400/40 hover:text-red-400 hover:bg-red-400/10 transition-colors"
                    onClick={(e) => {
                      e.stopPropagation();
                      onDelete(cls.id);
                    }}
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
