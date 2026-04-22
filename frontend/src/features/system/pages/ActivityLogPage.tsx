import { useState, useEffect } from 'react';
import { motion, AnimatePresence } from 'framer-motion';
import { 
  Activity, 
  Search, 
  Calendar, 
  User, 
  Terminal, 
  ChevronLeft, 
  ChevronRight,
  Clock,
  Database,
  ArrowRight
} from 'lucide-react';
import { Card } from '@/components/ui/Card';
import { Button } from '@/components/ui/Button';
import { systemLogService, type SystemLog } from '@/services/systemLogService';
import { formatDistanceToNow } from 'date-fns';
import { vi } from 'date-fns/locale';

export default function ActivityLogPage() {
  const [logs, setLogs] = useState<SystemLog[]>([]);
  const [loading, setLoading] = useState(true);
  const [page, setPage] = useState(0);
  const [totalElements, setTotalElements] = useState(0);
  const [totalPages, setTotalPages] = useState(0);

  useEffect(() => {
    fetchLogs();
  }, [page]);

  const fetchLogs = async () => {
    try {
      setLoading(true);
      const data = await systemLogService.getAll(page);
      setLogs(data.content);
      setTotalElements(data.totalElements);
      setTotalPages(data.totalPages);
    } catch (error) {
      console.error('Failed to fetch logs:', error);
    } finally {
      setLoading(false);
    }
  };

  const getActionColor = (action: string) => {
    switch (action.toUpperCase()) {
      case 'CREATE': return 'text-blue-400 bg-blue-400/10 border-blue-400/20';
      case 'UPDATE': return 'text-orange-400 bg-orange-400/10 border-orange-400/20';
      case 'DELETE': return 'text-red-400 bg-red-400/10 border-red-400/20';
      case 'LOGIN': return 'text-green-400 bg-green-400/10 border-green-400/20';
      default: return 'text-purple-400 bg-purple-400/10 border-purple-400/20';
    }
  };

  return (
    <div className="space-y-8">
      {/* Header Section */}
      <section className="flex flex-col md:flex-row md:items-center justify-between gap-4">
        <div>
          <h2 className="text-3xl font-bold text-foreground tracking-tight mb-2">Nhật ký hoạt động</h2>
          <p className="text-foreground/40 font-medium flex items-center">
            <Activity className="w-4 h-4 mr-2" />
            Giám sát lịch sử thay đổi của hệ thống
          </p>
        </div>
        <div className="flex items-center space-x-3">
          <div className="relative group">
            <Search className="absolute left-3 top-1/2 -translate-y-1/2 w-4 h-4 text-foreground/20 group-focus-within:text-blue-400 transition-colors" />
            <input 
              type="text" 
              placeholder="Tìm kiếm nhật ký..." 
              className="bg-foreground/5 border border-foreground/10 rounded-xl pl-10 pr-4 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-500/20 focus:border-blue-500/40 w-full md:w-64 transition-all"
            />
          </div>
          <Button variant="outline" size="sm" className="bg-foreground/5">
            <Calendar className="w-4 h-4 mr-2" />
            Bộ lọc
          </Button>
        </div>
      </section>

      {/* Logs Table Section */}
      <Card className="overflow-hidden border-foreground/5 bg-foreground/[0.02]">
        <div className="overflow-x-auto">
          <table className="w-full border-collapse">
            <thead>
              <tr className="border-b border-foreground/5 bg-foreground/[0.01]">
                <th className="px-6 py-4 text-left text-xs font-bold text-foreground/30 uppercase tracking-widest">Thời gian</th>
                <th className="px-6 py-4 text-left text-xs font-bold text-foreground/30 uppercase tracking-widest">Hành động</th>
                <th className="px-6 py-4 text-left text-xs font-bold text-foreground/30 uppercase tracking-widest">Đối tượng</th>
                <th className="px-6 py-4 text-left text-xs font-bold text-foreground/30 uppercase tracking-widest">Người thực hiện</th>
                <th className="px-6 py-4 text-left text-xs font-bold text-foreground/30 uppercase tracking-widest">Chi tiết</th>
              </tr>
            </thead>
            <tbody>
              <AnimatePresence mode="popLayout">
                {logs.map((log, idx) => (
                  <motion.tr 
                    key={log.id}
                    initial={{ opacity: 0, y: 10 }}
                    animate={{ opacity: 1, y: 0 }}
                    exit={{ opacity: 0, scale: 0.95 }}
                    transition={{ delay: idx * 0.03, duration: 0.2 }}
                    className="border-b border-foreground/5 hover:bg-foreground/[0.02] transition-colors group"
                  >
                    <td className="px-6 py-4 whitespace-nowrap">
                      <div className="flex flex-col">
                        <span className="text-sm font-medium text-foreground/90">{formatDistanceToNow(new Date(log.createdAt), { addSuffix: true, locale: vi })}</span>
                        <span className="text-[10px] text-foreground/20 font-mono tracking-tighter">
                          {new Date(log.createdAt).toLocaleString('vi-VN')}
                        </span>
                      </div>
                    </td>
                    <td className="px-6 py-4 whitespace-nowrap">
                      <span className={`text-[10px] font-bold px-2.5 py-1 rounded-full border ${getActionColor(log.action)}`}>
                        {log.action}
                      </span>
                    </td>
                    <td className="px-6 py-4 whitespace-nowrap">
                      <div className="flex items-center space-x-2">
                        <div className="p-1.5 rounded-lg bg-foreground/5 text-foreground/40 group-hover:text-blue-400 transition-colors">
                          <Database className="w-3.5 h-3.5" />
                        </div>
                        <div className="flex flex-col">
                          <span className="text-xs font-bold text-foreground/80">{log.entityName || 'Hệ thống'}</span>
                          <span className="text-[10px] text-foreground/20 font-mono">{log.entityId || 'N/A'}</span>
                        </div>
                      </div>
                    </td>
                    <td className="px-6 py-4 whitespace-nowrap">
                      <div className="flex items-center space-x-2">
                        <div className="w-8 h-8 rounded-full bg-gradient-to-br from-blue-500/20 to-purple-500/20 flex items-center justify-center border border-foreground/10 group-hover:scale-110 transition-transform">
                          <User className="w-4 h-4 text-blue-300" />
                        </div>
                        <div className="flex flex-col">
                          <span className="text-xs font-bold text-foreground/80">{log.createdBy || 'Hệ thống'}</span>
                          <span className="text-[10px] text-foreground/20 flex items-center">
                            <Terminal className="w-2.5 h-2.5 mr-1" />
                            {log.clientIp || 'Server'}
                          </span>
                        </div>
                      </div>
                    </td>
                    <td className="px-6 py-4">
                      <p className="text-xs text-foreground/50 max-w-xs truncate" title={log.description || 'Không có mô tả'}>
                        {log.description || '-'}
                      </p>
                    </td>
                  </motion.tr>
                ))}
              </AnimatePresence>
            </tbody>
          </table>
        </div>

        {/* Empty State */}
        {!loading && logs.length === 0 && (
          <div className="py-20 flex flex-col items-center justify-center text-foreground/20">
            <Activity className="w-16 h-16 mb-4 stroke-[1]" />
            <p className="text-sm font-medium">Chưa có nhật ký hoạt động nào</p>
          </div>
        )}

        {/* Loading State */}
        {loading && (
          <div className="py-20 flex flex-col items-center justify-center text-blue-400">
            <div className="w-10 h-10 border-4 border-blue-500/30 border-t-blue-500 rounded-full animate-spin mb-4" />
            <p className="text-xs font-bold tracking-widest uppercase">Đang tải dữ liệu...</p>
          </div>
        )}

        {/* Pagination Section */}
        <div className="px-6 py-4 border-t border-foreground/5 flex items-center justify-between">
          <p className="text-xs text-foreground/30 font-medium">
            Hiển thị <span className="text-foreground/60">{logs.length}</span> trên <span className="text-foreground/60">{totalElements}</span> nhật ký
          </p>
          <div className="flex items-center space-x-2">
            <Button
              variant="outline"
              size="sm"
              className="w-8 h-8 p-0 rounded-lg bg-foreground/5"
              onClick={() => setPage(prev => Math.max(0, prev - 1))}
              disabled={page === 0 || loading}
            >
              <ChevronLeft className="w-4 h-4" />
            </Button>
            <div className="flex items-center space-x-1">
              {[...Array(Math.min(5, totalPages))].map((_, i) => (
                <button
                  key={i}
                  className={`w-8 h-8 rounded-lg text-xs font-bold transition-all ${
                    page === i 
                    ? 'bg-blue-500 text-white shadow-lg shadow-blue-500/20' 
                    : 'text-foreground/40 hover:bg-foreground/10'
                  }`}
                  onClick={() => setPage(i)}
                >
                  {i + 1}
                </button>
              ))}
            </div>
            <Button
              variant="outline"
              size="sm"
              className="w-8 h-8 p-0 rounded-lg bg-foreground/5"
              onClick={() => setPage(prev => Math.min(totalPages - 1, prev + 1))}
              disabled={page >= totalPages - 1 || loading}
            >
              <ChevronRight className="w-4 h-4" />
            </Button>
          </div>
        </div>
      </Card>
    </div>
  );
}
