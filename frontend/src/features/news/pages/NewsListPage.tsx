import { useState } from 'react';
import { useQuery, useQueryClient } from '@tanstack/react-query';
import { useNavigate } from 'react-router-dom';
import { 
  Search, 
  Plus, 
  Filter, 
  Edit2, 
  Trash2, 
  Eye,
  Calendar,
  User as UserIcon,
  Tag as TagIcon,
  MessageSquare,
  MoreVertical,
  ChevronLeft,
  ChevronRight,
  ExternalLink
} from 'lucide-react';
import { useTranslation } from 'react-i18next';
import { Card } from '@/components/ui/Card';
import { Button } from '@/components/ui/Button';
import { Input } from '@/components/ui/Input';
import { cn } from '@/lib/utils';
import toast from 'react-hot-toast';
import { newsService, type NewsPost } from '@/services/newsService';
import { format } from 'date-fns';
import { vi } from 'date-fns/locale';

export default function NewsListPage() {
  const queryClient = useQueryClient();
  const navigate = useNavigate();
  const { t, i18n } = useTranslation();
  const [currentPage, setCurrentPage] = useState(1);
  const pageSize = 10;
  const [searchTerm, setSearchTerm] = useState('');
  const [selectedStatus, setSelectedStatus] = useState<string>('');
  const [isFilterOpen, setIsFilterOpen] = useState(false);

  const { data: newsResponse, isLoading } = useQuery({
    queryKey: ['news-admin', searchTerm, selectedStatus, currentPage],
    queryFn: () => newsService.getAllAdmin(currentPage - 1, pageSize, selectedStatus || undefined, searchTerm),
  });

  const news = newsResponse?.data?.content || [];
  const meta = newsResponse?.data || { number: 0, size: pageSize, totalElements: 0, totalPages: 0 };
  const totalPages = meta.totalPages || 0;

  const handleDelete = async (id: string, title: string) => {
    if (window.confirm(t('users.messages.delete_confirm', { name: title }))) {
      try {
        await newsService.delete(id);
        toast.success(t('common.success'));
        queryClient.invalidateQueries({ queryKey: ['news-admin'] });
      } catch (error: any) {
        toast.error(t('common.error'));
      }
    }
  };

  const getStatusColor = (status: string) => {
    switch (status) {
      case 'PUBLISHED': return 'text-emerald-400 bg-emerald-400/10 border-emerald-400/20';
      case 'DRAFT': return 'text-amber-400 bg-amber-400/10 border-amber-400/20';
      case 'ARCHIVED': return 'text-foreground/40 bg-foreground/5 border-foreground/10';
      default: return 'text-foreground/40 bg-foreground/5 border-foreground/10';
    }
  };

  return (
    <div className="space-y-6 animate-in fade-in slide-in-from-bottom-4 duration-500">
      <div className="flex flex-col sm:flex-row justify-between items-start sm:items-center gap-4">
        <h2 className="text-2xl font-bold text-foreground tracking-tight">{t('news.title')}</h2>
        
        <div className="flex items-center space-x-3 w-full sm:w-auto">
          <div className="relative flex-1 sm:w-80">
            <Search className="absolute left-4 top-3 h-4 w-4 text-foreground/30" />
            <Input 
              placeholder={t('news.search_placeholder')} 
              className="pl-11"
              value={searchTerm}
              onChange={(e) => {
                setSearchTerm(e.target.value);
                setCurrentPage(1);
              }}
            />
          </div>

          <div className="relative group">
            <Button 
              variant="outline" 
              className={cn("px-3", selectedStatus && "border-blue-500/50 text-blue-400")}
              onClick={() => setIsFilterOpen(!isFilterOpen)}
            >
              <Filter className="w-4 h-4" />
            </Button>
            
            {isFilterOpen && (
              <div className="absolute top-full right-0 mt-2 w-48 glass-morphism border border-foreground/10 rounded-xl shadow-2xl p-2 z-50">
                <p className="text-[10px] font-bold text-foreground/40 uppercase tracking-widest px-3 py-2">{t('common.status')}</p>
                {['', 'PUBLISHED', 'DRAFT', 'ARCHIVED'].map((status) => (
                  <button
                    key={status}
                    onClick={() => {
                      setSelectedStatus(status);
                      setIsFilterOpen(false);
                      setCurrentPage(1);
                    }}
                    className={cn(
                      "w-full text-left px-3 py-2 rounded-lg text-sm transition-colors",
                      selectedStatus === status ? "bg-blue-500/10 text-blue-400" : "text-foreground/60 hover:bg-foreground/5 hover:text-foreground"
                    )}
                  >
                    {status ? t(`news.status.${status}`) : t('news.all_statuses')}
                  </button>
                ))}
              </div>
            )}
          </div>

          <Button 
            className="bg-blue-600 hover:bg-blue-500 text-white shadow-[0_0_20px_rgba(59,130,246,0.3)]"
            onClick={() => navigate('/news/create')}
          >
            <Plus className="w-4 h-4 mr-2" />
            {t('news.add_new')}
          </Button>
        </div>
      </div>

      <Card className="p-0 overflow-hidden border-foreground/5 bg-foreground/[0.02] backdrop-blur-xl">
        <div className="overflow-x-auto">
          <table className="w-full text-left border-collapse">
            <thead>
              <tr className="border-b border-foreground/5 bg-foreground/[0.01]">
                <th className="px-6 py-4 text-[10px] font-bold text-foreground/40 uppercase tracking-widest">{t('news.table.article')}</th>
                <th className="px-6 py-4 text-[10px] font-bold text-foreground/40 uppercase tracking-widest">{t('news.table.author')}</th>
                <th className="px-6 py-4 text-[10px] font-bold text-foreground/40 uppercase tracking-widest">{t('news.table.status')}</th>
                <th className="px-6 py-4 text-[10px] font-bold text-foreground/40 uppercase tracking-widest">{t('news.table.views')}</th>
                <th className="px-6 py-4 text-[10px] font-bold text-foreground/40 uppercase tracking-widest text-right">{t('common.actions')}</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-white/5">
              {isLoading ? (
                [1,2,3,4,5].map(i => (
                  <tr key={i} className="animate-pulse">
                    <td colSpan={5} className="px-6 py-10"><div className="h-4 bg-foreground/5 rounded-full w-3/4 mx-auto" /></td>
                  </tr>
                ))
              ) : news.length === 0 ? (
                <tr>
                  <td colSpan={5} className="px-6 py-20 text-center text-foreground/30 italic">
                    {t('common.loading')}
                  </td>
                </tr>
              ) : (
                news.map((item: NewsPost) => (
                  <tr key={item.id} className="group hover:bg-foreground/[0.02] transition-all duration-300">
                    <td className="px-6 py-4 max-w-md">
                      <div className="flex items-start space-x-3">
                        <div className="w-12 h-12 rounded-lg bg-foreground/5 border border-foreground/10 flex-shrink-0 overflow-hidden">
                          {item.thumbnailUrl ? (
                            <img src={item.thumbnailUrl} alt={item.title} className="w-full h-full object-cover" />
                          ) : (
                            <div className="w-full h-full flex items-center justify-center text-foreground/20">
                              <Newspaper className="w-6 h-6" />
                            </div>
                          )}
                        </div>
                        <div className="flex-1 min-w-0">
                          <h4 className="text-sm font-semibold text-foreground truncate group-hover:text-blue-400 transition-colors uppercase tracking-tight">{item.title}</h4>
                          <div className="flex items-center mt-1.5 space-x-3">
                            <span className="flex items-center text-[10px] text-foreground/30 font-medium">
                              <Calendar className="w-3 h-3 mr-1" />
                              {item.publishedAt ? format(new Date(item.publishedAt), 'dd/MM/yyyy', { locale: vi }) : '---'}
                            </span>
                            <span className="flex items-center text-[10px] text-foreground/30 font-medium truncate">
                              <TagIcon className="w-3 h-3 mr-1" />
                              {item.tags.map(t => t.name).join(', ') || '---'}
                            </span>
                          </div>
                        </div>
                      </div>
                    </td>
                    <td className="px-6 py-4">
                      <div className="flex items-center text-sm text-foreground/60">
                        <div className="w-6 h-6 rounded-full bg-blue-500/10 text-blue-400 flex items-center justify-center text-[10px] font-bold mr-2 border border-blue-500/20">
                          {item.authorName.charAt(0)}
                        </div>
                        {item.authorName}
                      </div>
                    </td>
                    <td className="px-6 py-4">
                      <span className={cn(
                        "px-2.5 py-1 rounded-full text-[10px] font-bold uppercase tracking-wider border",
                        getStatusColor(item.status)
                      )}>
                        {t(`news.status.${item.status}`)}
                      </span>
                    </td>
                    <td className="px-6 py-4">
                      <div className="flex items-center text-sm text-foreground/40 font-mono">
                        <Eye className="w-3.5 h-3.5 mr-1.5" />
                        {item.viewCount.toLocaleString()}
                      </div>
                    </td>
                    <td className="px-6 py-4 text-right">
                      <div className="flex justify-end space-x-1 opacity-0 group-hover:opacity-100 transition-all transform translate-x-2 group-hover:translate-x-0">
                        <button 
                          onClick={() => window.open(`/news/${item.slug}`, '_blank')}
                          className="p-2 text-foreground/40 hover:text-blue-400 transition-colors hover:bg-foreground/5 rounded-lg"
                        >
                          <ExternalLink className="w-4 h-4" />
                        </button>
                        <button 
                          onClick={() => navigate(`/news/edit/${item.id}`)}
                          className="p-2 text-foreground/40 hover:text-foreground transition-colors hover:bg-foreground/5 rounded-lg"
                        >
                          <Edit2 className="w-4 h-4" />
                        </button>
                        <button 
                          onClick={() => handleDelete(item.id, item.title)}
                          className="p-2 text-foreground/40 hover:text-red-400 transition-colors hover:bg-red-400/5 rounded-lg"
                        >
                          <Trash2 className="w-4 h-4" />
                        </button>
                      </div>
                    </td>
                  </tr>
                ))
              )}
            </tbody>
          </table>
        </div>

        <div className="px-6 py-4 bg-foreground/[0.01] border-t border-foreground/5 flex items-center justify-between">
          <p className="text-[10px] font-bold text-foreground/20 uppercase tracking-widest italic leading-none">
            {t('common.showing', { count: news.length, total: meta.totalElements })}
          </p>
          
          <div className="flex items-center space-x-2">
            <button 
              disabled={currentPage === 1}
              onClick={() => setCurrentPage(prev => prev - 1)}
              className="p-2 rounded-lg text-foreground/40 hover:text-foreground hover:bg-foreground/5 disabled:opacity-30 disabled:hover:bg-transparent transition-all"
            >
              <ChevronLeft className="w-5 h-5" />
            </button>
            <div className="flex items-center space-x-1">
              {[...Array(totalPages)].map((_, i) => (
                <button
                  key={i}
                  onClick={() => setCurrentPage(i + 1)}
                  className={cn(
                    "w-8 h-8 rounded-lg text-xs font-bold transition-all",
                    currentPage === i + 1 
                      ? "bg-blue-600 text-white shadow-[0_0_10px_rgba(59,130,246,0.5)]" 
                      : "text-foreground/40 hover:bg-foreground/5 hover:text-foreground"
                  )}
                >
                  {i + 1}
                </button>
              )).slice(Math.max(0, currentPage - 3), Math.min(totalPages, currentPage + 2))}
            </div>
            <button 
              disabled={currentPage === totalPages}
              onClick={() => setCurrentPage(prev => prev + 1)}
              className="p-2 rounded-lg text-foreground/40 hover:text-foreground hover:bg-foreground/5 disabled:opacity-30 disabled:hover:bg-transparent transition-all"
            >
              <ChevronRight className="w-5 h-5" />
            </button>
          </div>
        </div>
      </Card>
    </div>
  );
}
import { Newspaper } from 'lucide-react';
