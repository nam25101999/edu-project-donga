import { motion, AnimatePresence } from 'framer-motion';
import { Users, Edit, Trash2, Eye, GraduationCap, Briefcase } from 'lucide-react';
import { useNavigate } from 'react-router-dom';
import type { Employee } from '@/services/staffService';

interface StaffTabProps {
  staff: Employee[];
  searchTerm: string;
  isAdminOrStaff: boolean;
  onEdit: (employee: Employee) => void;
  onDelete: (id: string) => void;
}

export const StaffTab = ({
  staff,
  searchTerm,
  isAdminOrStaff,
  onEdit,
  onDelete
}: StaffTabProps) => {
  const navigate = useNavigate();

  const filteredStaff = staff.filter(s =>
    (s.fullName?.toLowerCase().includes(searchTerm.toLowerCase())) ||
    (s.employeeCode?.toLowerCase().includes(searchTerm.toLowerCase()))
  );

  const getInitials = (name?: string) => {
    if (!name) return '?';
    const parts = name.trim().split(' ');
    if (parts.length >= 2) {
      return parts[0][0] + parts[parts.length - 1][0];
    }
    return name[0];
  };

  return (
    <AnimatePresence mode="popLayout">
      {filteredStaff.map((person, idx) => (
        <motion.div 
          key={person.id} 
          initial={{ opacity: 0, x: 20 }} 
          animate={{ opacity: 1, x: 0 }} 
          transition={{ delay: idx * 0.05 }}
        >
          <div className="group glass-morphism p-5 flex items-center justify-between hover:bg-foreground/5 transition-all border border-foreground/5 hover:border-foreground/20 rounded-2xl">
            <div className="flex items-center space-x-4">
              <div className="w-12 h-12 rounded-full bg-emerald-500/10 border border-emerald-500/20 flex items-center justify-center group-hover:scale-110 transition-transform overflow-hidden text-emerald-400 font-bold text-sm uppercase">
                {getInitials(person.fullName)}
              </div>
              <div>
                <div className="flex items-center gap-2 mb-1">
                  <span className="text-[10px] font-bold text-emerald-400 bg-emerald-400/10 px-2 py-0.5 rounded-full border border-emerald-400/20">{person.employeeCode}</span>
                  {!person.isActive && <span className="text-[10px] bg-red-500/10 text-red-400 px-2 py-0.5 rounded-full border border-red-500/20">Inactive</span>}
                  {person.academicDegree && (
                    <span className="text-[10px] font-medium text-purple-400 bg-purple-400/10 px-2 py-0.5 rounded-full border border-purple-400/20 flex items-center gap-1">
                      <GraduationCap className="w-3 h-3" />
                      {person.academicDegree}
                    </span>
                  )}
                  {person.academicTitle && (
                    <span className="text-[10px] font-medium text-amber-400 bg-amber-400/10 px-2 py-0.5 rounded-full border border-amber-400/20">
                      {person.academicTitle}
                    </span>
                  )}
                </div>
                <h4 className="text-lg font-bold text-foreground group-hover:text-emerald-200 transition-colors uppercase">{person.fullName}</h4>
                <div className="flex items-center gap-3 mt-0.5">
                  <p className="text-xs text-foreground/40 font-medium">{person.email || 'Chưa có email'}</p>
                  {person.specialization && (
                    <p className="text-xs text-foreground/30 font-medium flex items-center gap-1">
                      <Briefcase className="w-3 h-3" />
                      {person.specialization}
                    </p>
                  )}
                </div>
              </div>
            </div>

            <div className="flex items-center space-x-2 opacity-0 group-hover:opacity-100 transition-opacity">
              <button
                className="h-8 w-8 flex items-center justify-center rounded-lg text-blue-400/40 hover:text-blue-400 hover:bg-blue-400/10 transition-colors"
                onClick={() => navigate(`/staff/${person.id}`)}
                title="Xem hồ sơ chi tiết"
              >
                <Eye className="w-4 h-4" />
              </button>
              {isAdminOrStaff && (
                <>
                  <button
                    className="h-8 w-8 flex items-center justify-center rounded-lg text-foreground/40 hover:text-foreground hover:bg-foreground/10 transition-colors"
                    onClick={() => onEdit(person)}
                  >
                    <Edit className="w-4 h-4" />
                  </button>
                  <button
                    className="h-8 w-8 flex items-center justify-center rounded-lg text-red-400/40 hover:text-red-400 hover:bg-red-400/10 transition-colors"
                    onClick={() => onDelete(person.id)}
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
