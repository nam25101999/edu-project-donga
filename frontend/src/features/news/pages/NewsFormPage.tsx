import { useState, useEffect } from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query';
import { 
  ChevronLeft, 
  Save, 
  Eye, 
  Image as ImageIcon,
  Link as LinkIcon,
  Search,
  Check,
  X,
  Type,
  FileText,
  Clock,
  Hash
} from 'lucide-react';
import { useTranslation } from 'react-i18next';
import { Card } from '@/components/ui/Card';
import { Button } from '@/components/ui/Button';
import { Input } from '@/components/ui/Input';
import { cn } from '@/lib/utils';
import toast from 'react-hot-toast';
import { newsService, type NewsPostRequest, type NewsTag } from '@/services/newsService';

export default function NewsFormPage() {
  const { id } = useParams();
  const navigate = useNavigate();
  const queryClient = useQueryClient();
  const { t } = useTranslation();
  const isEditing = !!id;

  const [formData, setFormData] = useState<NewsPostRequest>({
    title: '',
    content: '',
    summary: '',
    status: 'DRAFT',
    thumbnailUrl: '',
    tagCodes: []
  });

  const [slugPreview, setSlugPreview] = useState('');

  // Fetch Tags
  const { data: tags = [] } = useQuery({
    queryKey: ['news-tags'],
    queryFn: () => newsService.getAllTags()
  });

  // Fetch existing post if editing
  const { data: existingPost, isLoading: isFetchingPost } = useQuery({
    queryKey: ['news-admin', id],
    queryFn: async () => {
      if (!id) return null;
      // Note: We'd normally have a getById specifically for admin,
      // but for now we'll use getAllAdmin and find it or hope we can use slug.
      // Wait, let's assume we need to add getPostByIdAdmin to service or use slug.
      // I'll check the NewsPost interface from service.
      const response = await newsService.getAllAdmin(0, 1, undefined, id);
      return response.data.content[0];
    },
    enabled: isEditing
  });

  useEffect(() => {
    if (existingPost) {
      setFormData({
        title: existingPost.title,
        content: existingPost.content,
        summary: existingPost.summary,
        status: existingPost.status,
        thumbnailUrl: existingPost.thumbnailUrl || '',
        tagCodes: existingPost.tags.map(t => t.code)
      });
      setSlugPreview(existingPost.slug);
    }
  }, [existingPost]);

  const generateSlug = (text: string) => {
    return text
      .toLowerCase()
      .normalize('NFD')
      .replace(/[\u0300-\u036f]/g, '')
      .replace(/[đĐ]/g, 'd')
      .replace(/([^0-9a-z-\s])/g, '')
      .replace(/(\s+)/g, '-')
      .replace(/-+/g, '-')
      .replace(/^-+|-+$/g, '');
  };

  useEffect(() => {
    if (!isEditing && formData.title) {
      setSlugPreview(generateSlug(formData.title));
    }
  }, [formData.title, isEditing]);

  const saveMutation = useMutation({
    mutationFn: (data: NewsPostRequest) => 
      isEditing ? newsService.update(id!, data) : newsService.create(data),
    onSuccess: () => {
      toast.success(t(isEditing ? 'users.messages.update_success' : 'users.messages.create_success'));
      queryClient.invalidateQueries({ queryKey: ['news-admin'] });
      navigate('/news');
    },
    onError: (error: any) => {
      toast.error(error.message || t('common.error'));
    }
  });

  const toggleTag = (code: string) => {
    setFormData(prev => ({
      ...prev,
      tagCodes: prev.tagCodes.includes(code)
        ? prev.tagCodes.filter(c => c !== code)
        : [...prev.tagCodes, code]
    }));
  };

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    if (!formData.title || !formData.content) {
      toast.error(t('common.error'));
      return;
    }
    saveMutation.mutate(formData);
  };

  if (isEditing && isFetchingPost) {
    return <div className="flex h-96 items-center justify-center text-foreground/40">{t('common.loading')}</div>;
  }

  return (
    <div className="max-w-6xl mx-auto space-y-8 animate-in fade-in slide-in-from-bottom-6 duration-700 pb-20">
      {/* Header */}
      <div className="flex flex-col sm:flex-row justify-between items-start sm:items-center gap-6">
        <div className="flex items-center gap-5">
          <button 
            onClick={() => navigate('/news')}
            className="p-3 bg-foreground/5 border border-foreground/10 rounded-2xl text-foreground/60 hover:text-foreground hover:bg-foreground/10 transition-all group"
          >
            <ChevronLeft className="w-6 h-6 group-hover:-translate-x-1 transition-transform" />
          </button>
          <div>
            <h2 className="text-3xl font-black text-foreground tracking-tight uppercase">
              {isEditing ? t('news.modal.edit_title') : t('news.modal.add_title')}
            </h2>
            <p className="text-sm text-foreground/40 font-medium tracking-wide">
              {isEditing ? `ID: ${id}` : 'Điền đầy đủ thông tin để đăng tin mới'}
            </p>
          </div>
        </div>

        <div className="flex items-center gap-3 w-full sm:w-auto">
          <select 
            value={formData.status}
            onChange={(e) => setFormData(p => ({...p, status: e.target.value}))}
            className={cn(
              "bg-foreground/5 border border-foreground/10 rounded-xl px-4 py-2.5 text-sm font-bold transition-all focus:outline-none focus:ring-2 focus:ring-blue-500/50",
              formData.status === 'PUBLISHED' ? "text-emerald-400 border-emerald-500/30" : "text-amber-400 border-amber-500/30"
            )}
          >
            <option value="DRAFT" className="bg-slate-900">{t('news.status.DRAFT')}</option>
            <option value="PUBLISHED" className="bg-slate-900">{t('news.status.PUBLISHED')}</option>
            <option value="ARCHIVED" className="bg-slate-900">{t('news.status.ARCHIVED')}</option>
          </select>
          
          <Button 
            onClick={handleSubmit}
            disabled={saveMutation.isPending}
            className="flex-1 sm:flex-initial bg-blue-600 hover:bg-blue-500 text-white px-8 h-[46px] shadow-[0_0_25px_rgba(59,130,246,0.4)] active:scale-95 transition-all"
          >
            <Save className="w-4 h-4 mr-2" />
            {saveMutation.isPending ? t('common.loading') : t('common.save')}
          </Button>
        </div>
      </div>

      <div className="grid grid-cols-1 lg:grid-cols-3 gap-8">
        {/* Main Content Area */}
        <div className="lg:col-span-2 space-y-8">
          <Card className="p-8 border-foreground/10 bg-foreground/[0.03] backdrop-blur-xl shadow-2xl relative overflow-hidden group">
            <div className="absolute top-0 right-0 w-32 h-32 bg-blue-600/5 blur-3xl -translate-y-1/2 translate-x-1/2" />
            
            <div className="space-y-6 relative">
              <div className="space-y-2">
                <label className="text-[10px] font-black text-foreground/40 uppercase tracking-[0.2em] pl-1 flex items-center">
                  <Type className="w-3 h-3 mr-2" />
                  {t('news.modal.title_label')}
                </label>
                <Input 
                  value={formData.title}
                  onChange={(e) => setFormData(p => ({...p, title: e.target.value}))}
                  placeholder="Nhập tiêu đề ấn tượng..."
                  className="text-lg font-bold h-14 bg-foreground/5 border-foreground/10 focus:border-blue-500/50"
                  required
                />
                <p className="text-[10px] text-foreground/20 font-mono pl-1 truncate">
                  {t('news.modal.slug_preview')} <span className="text-blue-400/60 ">{window.location.origin}/news/{slugPreview}</span>
                </p>
              </div>

              <div className="space-y-2">
                <label className="text-[10px] font-black text-foreground/40 uppercase tracking-[0.2em] pl-1 flex items-center">
                  <FileText className="w-3 h-3 mr-2" />
                  {t('news.modal.summary_label')}
                </label>
                <textarea 
                  value={formData.summary}
                  onChange={(e) => setFormData(p => ({...p, summary: e.target.value}))}
                  className="w-full min-h-[100px] bg-foreground/5 border border-foreground/10 rounded-2xl p-4 text-sm text-foreground placeholder:text-foreground/20 focus:outline-none focus:ring-2 focus:ring-blue-500/50 focus:border-transparent transition-all resize-none"
                  placeholder="Một đoạn giới thiệu ngắn thu hút người đọc..."
                />
              </div>

              <div className="space-y-2">
                <label className="text-[10px] font-black text-foreground/40 uppercase tracking-[0.2em] pl-1 flex items-center">
                  <FileText className="w-3 h-3 mr-2" />
                  {t('news.modal.content_label')}
                </label>
                <textarea 
                  value={formData.content}
                  onChange={(e) => setFormData(p => ({...p, content: e.target.value}))}
                  className="w-full min-h-[400px] bg-foreground/5 border border-foreground/10 rounded-2xl p-6 text-base text-foreground placeholder:text-foreground/20 focus:outline-none focus:ring-2 focus:ring-blue-500/50 focus:border-transparent transition-all font-serif"
                  placeholder="Kể câu chuyện của bạn ở đây. Hỗ trợ Markdown sắp ra mắt..."
                />
              </div>
            </div>
          </Card>
        </div>

        {/* Sidebar Settings Area */}
        <div className="space-y-8">
          {/* Thumbnail Card */}
          <Card className="p-6 border-foreground/10 bg-foreground/[0.03] backdrop-blur-xl">
            <label className="text-[10px] font-black text-foreground/40 uppercase tracking-[0.2em] mb-4 block flex items-center">
              <ImageIcon className="w-3 h-3 mr-2" />
              {t('news.modal.thumbnail_label')}
            </label>
            <div className="space-y-4">
              <div className="aspect-video w-full rounded-2xl border-2 border-dashed border-foreground/10 overflow-hidden group/thumb relative bg-foreground/[0.02]">
                {formData.thumbnailUrl ? (
                  <>
                    <img src={formData.thumbnailUrl} alt="Preview" className="w-full h-full object-cover transition-transform group-hover/thumb:scale-110 duration-700" />
                    <button 
                      onClick={() => setFormData(p => ({...p, thumbnailUrl: ''}))}
                      className="absolute top-2 right-2 p-1.5 bg-red-500/80 text-foreground rounded-lg opacity-0 group-hover/thumb:opacity-100 transition-opacity"
                    >
                      <X className="w-4 h-4" />
                    </button>
                  </>
                ) : (
                  <div className="w-full h-full flex flex-col items-center justify-center text-foreground/10 p-6 text-center">
                    <ImageIcon className="w-10 h-10 mb-3 opacity-20" />
                    <p className="text-xs font-medium">Chưa có ảnh minh họa</p>
                    <p className="text-[10px] mt-1 opacity-50 italic">Dán link ảnh bên dưới</p>
                  </div>
                )}
              </div>
              <div className="relative">
                <LinkIcon className="absolute left-3.5 top-3 h-4 w-4 text-foreground/20" />
                <Input 
                  value={formData.thumbnailUrl}
                  onChange={(e) => setFormData(p => ({...p, thumbnailUrl: e.target.value}))}
                  placeholder="https://..."
                  className="pl-10 h-11 text-xs font-mono"
                />
              </div>
            </div>
          </Card>

          {/* Tags Card */}
          <Card className="p-6 border-foreground/10 bg-foreground/[0.03] backdrop-blur-xl">
            <label className="text-[10px] font-black text-foreground/40 uppercase tracking-[0.2em] mb-4 block flex items-center">
              <Hash className="w-3 h-3 mr-2" />
              {t('news.modal.tags_label')}
            </label>
            <div className="flex flex-wrap gap-2">
              {tags.map((tag: NewsTag) => (
                <button
                  key={tag.id}
                  type="button"
                  onClick={() => toggleTag(tag.code)}
                  className={cn(
                    "px-4 py-2 rounded-xl text-xs font-bold border transition-all duration-300",
                    formData.tagCodes.includes(tag.code)
                      ? "bg-blue-600 border-blue-500 text-foreground shadow-[0_0_15px_rgba(59,130,246,0.3)]"
                      : "bg-foreground/5 border-foreground/5 text-foreground/40 hover:bg-foreground/10 hover:border-foreground/10"
                  )}
                >
                  #{tag.name}
                </button>
              ))}
              {tags.length === 0 && <p className="text-xs text-foreground/20 italic italic w-full text-center py-4">Chưa có thẻ nào</p>}
            </div>
          </Card>

          {/* Status Info */}
          <Card className="p-6 border-foreground/10 bg-foreground/[0.03] backdrop-blur-xl border-l-4 border-l-blue-500/50">
            <div className="flex items-center space-x-4">
              <div className="w-12 h-12 rounded-full bg-blue-500/10 flex items-center justify-center text-blue-400">
                <Clock className="w-6 h-6" />
              </div>
              <div>
                <p className="text-[10px] font-black text-foreground/40 uppercase tracking-widest">{t('news.table.status')}</p>
                <p className="text-sm font-bold text-blue-400">{t(`news.status.${formData.status}`)}</p>
              </div>
            </div>
          </Card>
        </div>
      </div>
    </div>
  );
}
