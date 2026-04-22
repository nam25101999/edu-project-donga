import { Link, useLocation, useNavigate, Outlet } from 'react-router-dom';
import { useAuthStore } from '@/store/authStore';
import {
  LayoutDashboard,
  Users,
  LogOut,
  Menu,
  X,
  Bell,
  Settings,
  ChevronRight,
  Library,
  BookOpen,
  Sun,
  Moon,
  Globe,
  ChevronDown,
  Newspaper,
  Building,
  Briefcase
} from 'lucide-react';
import { useThemeStore } from '@/store/themeStore';
import { useSettingsStore } from '@/store/settingsStore';
import { useTranslation } from 'react-i18next';
import { useState, useEffect, useRef } from 'react';
import { motion, AnimatePresence } from 'framer-motion';
import { clsx, type ClassValue } from 'clsx';
import { twMerge } from 'tailwind-merge';
import { systemLogService, type SystemLog } from '@/services/systemLogService';
import { formatDistanceToNow } from 'date-fns';
import { vi as viLocale } from 'date-fns/locale';

function cn(...inputs: ClassValue[]) {
  return twMerge(clsx(inputs));
}

const SidebarLink = ({ to, icon: Icon, label, isActive, collapsed }: { to: string; icon: any; label: string; isActive: boolean; collapsed?: boolean }) => (
  <Link
    to={to}
    title={collapsed ? label : ""}
    className={cn(
      "group flex items-center px-4 py-3 rounded-xl transition-all duration-300 mb-1",
      isActive
        ? "bg-foreground/10 text-foreground shadow-[0_0_15px_rgba(0, 0, 0, 0.05)] border border-foreground/20"
        : "text-foreground/60 hover:bg-foreground/5 hover:text-foreground",
      collapsed && "justify-center px-2"
    )}
  >
    <Icon className={cn("w-5 h-5 flex-shrink-0 transition-transform duration-300", isActive && "scale-110", !collapsed && "mr-3")} />
    {!collapsed && (
      <motion.span
        initial={{ opacity: 0, x: -10 }}
        animate={{ opacity: 1, x: 0 }}
        className="font-medium whitespace-nowrap overflow-hidden"
      >
        {label}
      </motion.span>
    )}
    {isActive && !collapsed && (
      <motion.div
        layoutId="active-pill"
        className="ml-auto w-1.5 h-1.5 rounded-full bg-blue-500 shadow-[0_0_8px_#3b82f6]"
      />
    )}
  </Link>
);

export default function DashboardLayout() {
  const [isSidebarOpen, setIsSidebarOpen] = useState(true);
  const { user, logout } = useAuthStore();
  const { theme, toggleTheme } = useThemeStore();
  const { language, setLanguage } = useSettingsStore();
  const { t } = useTranslation();
  const location = useLocation();
  const navigate = useNavigate();
  const [isLangOpen, setIsLangOpen] = useState(false);
  const langRef = useRef<HTMLDivElement>(null);

  // Auto-close sidebar on navigation for mobile
  useEffect(() => {
    const handleNavigation = () => {
      if (window.innerWidth < 1024) { // lg breakpoint
        setIsSidebarOpen(false);
      }
    };
    handleNavigation();
  }, [location.pathname]);

  // Notifications state
  const [isNotificationsOpen, setIsNotificationsOpen] = useState(false);
  const [recentLogs, setRecentLogs] = useState<SystemLog[]>([]);
  const notifRef = useRef<HTMLDivElement>(null);

  useEffect(() => {
    const loadRecentLogs = async () => {
      try {
        const data = await systemLogService.getAll(0, 5);
        setRecentLogs(data.content);
      } catch (error) {
        console.error("Failed to fetch logs", error);
      }
    };
    loadRecentLogs();

    // Poll every 30 seconds
    const intervalId = setInterval(loadRecentLogs, 30000);
    return () => clearInterval(intervalId);
  }, []);

  const FlagIcon = ({ country }: { country: string }) => {
    switch (country) {
      case 'vi':
        return (
          <svg viewBox="0 0 512 512" className="w-5 h-5 rounded-full object-cover shadow-sm">
            <rect width="512" height="512" fill="#da251d" />
            <polygon points="256,110 286,215 397,215 307,285 337,390 256,325 175,390 205,285 115,215 226,215" fill="#ffff00" />
          </svg>
        );
      case 'en':
        return (
          <svg viewBox="0 0 512 512" className="w-5 h-5 rounded-full object-cover shadow-sm">
            <rect width="512" height="512" fill="#012169" />
            <path d="M0,0 L512,512 M0,512 L512,0" stroke="#fff" strokeWidth="40" />
            <path d="M0,0 L512,512 M0,512 L512,0" stroke="#c8102e" strokeWidth="25" />
            <path d="M256,0 L256,512 M0,256 L512,256" stroke="#fff" strokeWidth="60" />
            <path d="M256,0 L256,512 M0,256 L512,256" stroke="#c8102e" strokeWidth="40" />
          </svg>
        );
      case 'ja':
        return (
          <svg viewBox="0 0 512 512" className="w-5 h-5 rounded-full object-cover shadow-sm border border-foreground/10">
            <rect width="512" height="512" fill="#fff" />
            <circle cx="256" cy="256" r="150" fill="#bc002d" />
          </svg>
        );
      case 'ko':
        return (
          <svg viewBox="0 0 512 512" className="w-5 h-5 rounded-full object-cover shadow-sm border border-foreground/10">
            <rect width="512" height="512" fill="#fff" />
            <path d="M366.5,256a110.5,110.5 0 0,1 -221,0a110.5,110.5 0 0,1 221,0" fill="#cd2e3a" />
            <path d="M256,256a55.25,55.25 0 0,1 0,-110.5a110.5,110.5 0 0,1 0,221a55.25,55.25 0 0,1 0,-110.5" fill="#cd2e3a" />
            <path d="M256,256a55.25,55.25 0 0,1 0,110.5a110.5,110.5 0 0,0 0,-221a55.25,55.25 0 0,1 0,110.5" fill="#0047a0" />
            <g transform="translate(256,256) rotate(-56.31)">
              <line x1="-165.75" y1="-82.875" x2="-165.75" y2="82.875" stroke="#000" strokeWidth="33.15" strokeDasharray="55.25,11.05,55.25" />
              <line x1="165.75" y1="-82.875" x2="165.75" y2="82.875" stroke="#000" strokeWidth="33.15" strokeDasharray="22.1,11.05,22.1,11.05,22.1" />
            </g>
            <g transform="translate(256,256) rotate(56.31)">
              <line x1="-165.75" y1="-82.875" x2="-165.75" y2="82.875" stroke="#000" strokeWidth="33.15" />
              <line x1="165.75" y1="-82.875" x2="165.75" y2="82.875" stroke="#000" strokeWidth="33.15" strokeDasharray="33.15,11.05,33.15" />
            </g>
          </svg>
        );
      default:
        return null;
    }
  };

  const languages = [
    { code: 'vi', name: 'Tiếng Việt' },
    { code: 'en', name: 'English' },
    { code: 'ja', name: '日本語' },
    { code: 'ko', name: '한국어' }
  ];

  const currentLang = languages.find(l => l.code === language) || languages[0];

  // Close dropdowns when clicking outside
  useEffect(() => {
    const handleClickOutside = (event: MouseEvent) => {
      if (langRef.current && !langRef.current.contains(event.target as Node)) {
        setIsLangOpen(false);
      }
      if (notifRef.current && !notifRef.current.contains(event.target as Node)) {
        setIsNotificationsOpen(false);
      }
    };
    document.addEventListener('mousedown', handleClickOutside);
    return () => document.removeEventListener('mousedown', handleClickOutside);
  }, []);

  // Sync theme with document root
  useEffect(() => {
    if (theme === 'light') {
      document.documentElement.classList.add('light-mode');
    } else {
      document.documentElement.classList.remove('light-mode');
    }
  }, [theme]);

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  const getAvatarUrl = () => {
    if (user?.avatarUrl) {
      if (user.avatarUrl.startsWith('http')) return user.avatarUrl;
      return `http://localhost:8080${user.avatarUrl}`;
    }
    return `https://api.dicebear.com/7.x/initials/svg?seed=${user?.fullName || 'A'}`;
  };

  return (
    <div className="flex min-h-screen">
      {/* Sidebar Overlay Backdrop for Mobile */}
      <AnimatePresence>
        {isSidebarOpen && (
          <motion.div
            initial={{ opacity: 0 }}
            animate={{ opacity: 1 }}
            exit={{ opacity: 0 }}
            onClick={() => setIsSidebarOpen(false)}
            className="fixed inset-0 bg-black/60 backdrop-blur-sm z-[45] lg:hidden"
          />
        )}
      </AnimatePresence>

      {/* Sidebar */}
      <aside className={cn(
        "fixed inset-y-0 left-0 z-50 w-72 h-[calc(100vh-2rem)] m-4 transition-all duration-500 transform lg:relative lg:translate-x-0 glass-morphism overflow-visible",
        !isSidebarOpen && "-translate-x-full lg:translate-x-0 lg:w-20"
      )}>
        {/* Desktop Toggle Button */}
        <button
          onClick={() => setIsSidebarOpen(!isSidebarOpen)}
          className="hidden lg:flex absolute -right-3 top-10 w-6 h-6 rounded-full bg-blue-600 items-center justify-center text-foreground border border-foreground/20 shadow-[0_0_15px_rgba(59,130,246,0.3)] hover:scale-110 active:scale-95 transition-all z-50 group/toggle"
        >
          <motion.div
            animate={{ rotate: isSidebarOpen ? 180 : 0 }}
            transition={{ duration: 0.3 }}
          >
            <ChevronRight className="w-3 h-3 transition-colors text-foreground" />
          </motion.div>
        </button>

        <div className="flex flex-col h-full p-4">
          {/* Logo Section */}
          <div className="flex items-center px-2 mb-10 h-10">
            <div className="w-8 h-8 rounded-lg bg-foreground flex items-center justify-center mr-3 shadow-[0_0_20px_rgba(0, 0, 0, 0.3)]">
              <span className="text-black font-bold text-xl">E</span>
            </div>
            {isSidebarOpen && (
              <motion.span
                initial={{ opacity: 0 }}
                animate={{ opacity: 1 }}
                className="text-xl font-bold tracking-tight bg-gradient-to-r from-foreground to-foreground/60 bg-clip-text text-transparent"
              >
                EduSys
              </motion.span>
            )}
          </div>

          {/* Navigation */}
          <nav className="flex-1 overflow-y-auto overflow-x-hidden custom-scrollbar pr-2">
            <SidebarLink to="/" icon={LayoutDashboard} label={t('nav.overview')} isActive={location.pathname === '/'} collapsed={!isSidebarOpen} />
            <SidebarLink to="/users" icon={Users} label={t('nav.users')} isActive={location.pathname === '/users'} collapsed={!isSidebarOpen} />
            <SidebarLink to="/departments" icon={Library} label={t('nav.departments')} isActive={location.pathname === '/departments'} collapsed={!isSidebarOpen} />
            <SidebarLink to="/courses" icon={BookOpen} label={t('nav.courses')} isActive={location.pathname === '/courses'} collapsed={!isSidebarOpen} />
            <SidebarLink to="/news" icon={Newspaper} label={t('nav.news')} isActive={location.pathname.startsWith('/news')} collapsed={!isSidebarOpen} />
            <SidebarLink to="/infrastructure" icon={Building} label={t('nav.infrastructure')} isActive={location.pathname.startsWith('/infrastructure')} collapsed={!isSidebarOpen} />
            <SidebarLink to="/positions" icon={Briefcase} label={t('nav.positions')} isActive={location.pathname === '/positions'} collapsed={!isSidebarOpen} />
            <SidebarLink to="/settings" icon={Settings} label={t('nav.settings')} isActive={location.pathname === '/settings'} collapsed={!isSidebarOpen} />
          </nav>

          {/* Bottom logout */}
          <button
            onClick={handleLogout}
            className={cn(
              "flex items-center px-4 py-3 rounded-xl transition-all duration-300 text-red-400 hover:bg-red-500/10 hover:text-red-300 mt-auto",
              !isSidebarOpen && "justify-center"
            )}
          >
            <LogOut className={cn("w-5 h-5", isSidebarOpen && "mr-3")} />
            {isSidebarOpen && <span className="font-medium">{t('common.logout')}</span>}
          </button>
        </div>
      </aside>

      {/* Main Content */}
      <main className="flex-1 h-screen overflow-auto p-4 lg:p-6 lg:pl-2">
        {/* Top Header */}
        <header className="glass-morphism h-20 px-6 flex items-center justify-between mb-6 sticky top-0 z-40">
          <div className="flex items-center">
            <button
              onClick={() => setIsSidebarOpen(!isSidebarOpen)}
              className="lg:hidden p-2 text-foreground/60 hover:text-foreground transition-colors"
            >
              {isSidebarOpen ? <X className="w-6 h-6" /> : <Menu className="w-6 h-6" />}
            </button>
            <h1 className="text-xl font-semibold text-foreground/90 ml-4 lg:ml-0">
              {location.pathname === '/' ? t('nav.dashboard') :
                location.pathname === '/users' ? t('nav.user_management') :
                  location.pathname === '/departments' ? t('nav.department_management') :
                    location.pathname === '/courses' ? t('nav.course_management') :
                      location.pathname.startsWith('/news') ? t('nav.news') :
                        location.pathname.startsWith('/infrastructure') ? t('nav.infrastructure') :
                          location.pathname === '/positions' ? t('nav.positions') :
                            location.pathname === '/profile' ? t('nav.profile') : t('nav.settings')}
            </h1>
          </div>

          <div className="flex items-center space-x-6">
            <button
              onClick={toggleTheme}
              className="p-2 text-foreground/60 hover:text-foreground transition-all hover:scale-110 relative group"
              title={theme === 'light' ? 'Chuyển sang chế độ tối' : 'Chuyển sang chế độ sáng'}
            >
              {theme === 'light' ? (
                <Moon className="w-5 h-5 text-indigo-400" />
              ) : (
                <Sun className="w-5 h-5 text-yellow-400" />
              )}
            </button>

            {/* Language Selector */}
            <div className="relative" ref={langRef}>
              <button
                onClick={() => setIsLangOpen(!isLangOpen)}
                className="flex items-center space-x-3 px-4 py-2.5 rounded-xl bg-foreground/5 hover:bg-foreground/10 border border-foreground/5 transition-all group min-w-[8rem]"
              >
                <div className="flex-shrink-0">
                  <FlagIcon country={currentLang.code} />
                </div>
                <span className="text-sm font-semibold text-foreground/80 group-hover:text-foreground hidden lg:block">
                  {currentLang.name}
                </span>
                <ChevronDown className={cn(
                  "w-4 h-4 text-foreground/40 transition-transform duration-300 ml-auto",
                  isLangOpen && "rotate-180"
                )} />
              </button>

              <AnimatePresence>
                {isLangOpen && (
                  <motion.div
                    initial={{ opacity: 0, y: 15, scale: 0.95 }}
                    animate={{ opacity: 1, y: 0, scale: 1 }}
                    exit={{ opacity: 0, y: 15, scale: 0.95 }}
                    className="absolute right-0 mt-3 w-52 rounded-2xl glass-morphism border border-foreground/10 p-2 shadow-2xl z-[60]"
                  >
                    {languages.map((lang) => (
                      <button
                        key={lang.code}
                        onClick={() => {
                          setLanguage(lang.code as any);
                          setIsLangOpen(false);
                        }}
                        className={cn(
                          "w-full flex items-center justify-between px-4 py-3 rounded-xl transition-all mb-1 last:mb-0",
                          language === lang.code
                            ? "bg-blue-500/10 text-blue-400 border border-blue-500/20"
                            : "text-foreground/60 hover:bg-foreground/5 hover:text-foreground"
                        )}
                      >
                        <div className="flex items-center space-x-3">
                          <FlagIcon country={lang.code} />
                          <span className="text-sm font-medium">{lang.name}</span>
                        </div>
                        {language === lang.code && (
                          <motion.div
                            layoutId="lang-active"
                            className="w-1.5 h-1.5 rounded-full bg-blue-500 shadow-[0_0_10px_#3b82f6]"
                          />
                        )}
                      </button>
                    ))}
                  </motion.div>
                )}
              </AnimatePresence>
            </div>

            {/* Notifications Dropdown */}
            <div className="relative" ref={notifRef}>
              <button
                onClick={() => setIsNotificationsOpen(!isNotificationsOpen)}
                className="relative p-2 text-foreground/60 hover:text-foreground transition-all hover:scale-110 group"
              >
                <Bell className="w-5 h-5" />
                {recentLogs.length > 0 && (
                  <span className="absolute top-1.5 right-1.5 w-2.5 h-2.5 bg-rose-500 rounded-full shadow-[0_0_8px_#f43f5e] border border-[#0f111a]" />
                )}
              </button>

              <AnimatePresence>
                {isNotificationsOpen && (
                  <motion.div
                    initial={{ opacity: 0, y: 15, scale: 0.95 }}
                    animate={{ opacity: 1, y: 0, scale: 1 }}
                    exit={{ opacity: 0, y: 15, scale: 0.95 }}
                    className="absolute right-0 mt-3 w-80 rounded-2xl glass-morphism border border-foreground/10 p-0 shadow-2xl z-[60] overflow-hidden"
                  >
                    <div className="p-4 border-b border-foreground/10 flex justify-between items-center bg-foreground/[0.02]">
                      <h3 className="font-bold text-foreground">Nhật ký hoạt động</h3>
                      <span className="text-xs bg-foreground/10 px-2 py-1 rounded-full text-foreground/60">{recentLogs.length} mới</span>
                    </div>
                    <div className="max-h-[350px] overflow-y-auto">
                      {recentLogs.length > 0 ? (
                        recentLogs.map((log) => (
                          <div
                            key={log.id}
                            className="p-4 border-b border-foreground/5 hover:bg-foreground/[0.02] transition-colors cursor-default"
                          >
                            <div className="flex justify-between items-start mb-2">
                              <span className={cn(
                                "text-[10px] font-bold px-2 py-0.5 rounded-full border uppercase tracking-wider",
                                log.action === 'CREATE' ? "text-blue-400 bg-blue-400/10 border-blue-400/20" :
                                  log.action === 'UPDATE' ? "text-amber-400 bg-amber-400/10 border-amber-400/20" :
                                    log.action === 'DELETE' ? "text-rose-400 bg-rose-400/10 border-rose-400/20" :
                                      "text-emerald-400 bg-emerald-400/10 border-emerald-400/20"
                              )}>
                                {log.action}
                              </span>
                              <span className="text-xs text-foreground/40 font-medium">
                                {formatDistanceToNow(new Date(log.createdAt), { addSuffix: true, locale: viLocale })}
                              </span>
                            </div>
                            <p className="text-sm font-medium text-foreground mb-2 line-clamp-2 leading-relaxed">
                              {log.description || `${log.action} ${log.entityName}`}
                            </p>
                            <div className="flex items-center gap-2">
                              <div className="w-5 h-5 rounded-full bg-foreground/10 flex items-center justify-center text-[10px] font-bold text-foreground/60">
                                {log.createdBy ? log.createdBy.charAt(0).toUpperCase() : '?'}
                              </div>
                              <p className="text-xs text-foreground/40">Bởi <span className="text-foreground/60 font-medium">{log.createdBy || 'Hệ thống'}</span></p>
                            </div>
                          </div>
                        ))
                      ) : (
                        <div className="p-8 flex flex-col items-center justify-center text-center">
                          <Bell className="w-8 h-8 text-foreground/10 mb-3" />
                          <p className="text-foreground/40 text-sm">Không có hoạt động nào gần đây</p>
                        </div>
                      )}
                    </div>
                    <Link
                      to="/logs"
                      onClick={() => setIsNotificationsOpen(false)}
                      className="block p-3 text-center text-sm font-medium text-blue-400 hover:text-blue-300 hover:bg-foreground/5 transition-colors"
                    >
                      Xem tất cả nhật ký &rarr;
                    </Link>
                  </motion.div>
                )}
              </AnimatePresence>
            </div>

            <div
              onClick={() => navigate('/profile')}
              className="flex items-center pl-6 border-l border-foreground/10 group cursor-pointer transition-all hover:bg-foreground/5 py-2 px-4 rounded-xl"
            >
              <div className="text-right mr-3 hidden lg:block">
                <p className="text-sm font-medium text-foreground group-hover:text-blue-400 transition-colors">
                  {user?.fullName || 'Người quản trị'}
                </p>
                <p className="text-xs text-foreground/40 uppercase tracking-widest font-bold">
                  {user?.roles?.map(r => r.code).join('/') || 'Admin'}
                </p>
              </div>
              <div className="w-10 h-10 rounded-full border-2 border-foreground/20 p-0.5 group-hover:border-blue-500/50 transition-all duration-300 overflow-hidden">
                <img
                  src={getAvatarUrl()}
                  alt="Avatar"
                  className="w-full h-full rounded-full bg-foreground/10 object-cover"
                />
              </div>
            </div>
          </div>
        </header>

        {/* Dynamic Page Content */}
        <div className="animate-in fade-in slide-in-from-bottom-4 duration-700">
          <Outlet />
        </div>
      </main>
    </div>
  );
}
