import { useThemeStore } from '@/store/themeStore';
import { useTranslation } from 'react-i18next';
import { useSettingsStore } from '@/store/settingsStore';
import { useAuthStore } from '@/store/authStore';
import { Card } from '@/components/ui/Card';
import {
  Sun,
  Moon,
  Settings,
  Layout,
  Smartphone,
  Globe,
  Bell,
  Shield,
  Palette,
  Check,
  Clock,
  LogOut,
  Monitor,
  CheckCircle2,
  AlertTriangle
} from 'lucide-react';
import { motion, AnimatePresence } from 'framer-motion';
import { useState, useMemo, useEffect } from 'react';
import { cn } from '@/lib/utils';
import { Button } from '@/components/ui/Button';

type TabType = 'interface' | 'notifications' | 'security' | 'language' | 'devices';

export default function SettingsPage() {
  const { theme, setTheme } = useThemeStore();
  const { language, setLanguage, notifications, updateNotifications } = useSettingsStore();
  const { user } = useAuthStore();
  const { t, i18n } = useTranslation();
  const [activeTab, setActiveTab] = useState<TabType>('interface');

  const deviceInfo = useMemo(() => {
    const ua = navigator.userAgent;
    let browser = "Unknown";
    if (ua.indexOf("Firefox") > -1) browser = "Firefox";
    else if (ua.indexOf("SamsungBrowser") > -1) browser = "Samsung Browser";
    else if (ua.indexOf("Opera") > -1 || ua.indexOf("OPR") > -1) browser = "Opera";
    else if (ua.indexOf("Edge") > -1 || ua.indexOf("Edg") > -1) browser = "Microsoft Edge";
    else if (ua.indexOf("Chrome") > -1) browser = "Google Chrome";
    else if (ua.indexOf("Safari") > -1) browser = "Safari";

    let os = "Unknown";
    if (ua.indexOf("Win") > -1) os = "Windows";
    else if (ua.indexOf("Mac") > -1) os = "macOS";
    else if (ua.indexOf("Linux") > -1) os = "Linux";
    else if (ua.indexOf("Android") > -1) os = "Android";
    else if (ua.indexOf("like Mac") > -1) os = "iOS";

    return { browser, os, ua };
  }, []);

  const navItems = [
    { id: 'interface', icon: Palette, label: t('settings.tabs.interface') },
    { id: 'notifications', icon: Bell, label: t('settings.tabs.notifications') },
    { id: 'security', icon: Shield, label: t('settings.tabs.security') },
    { id: 'language', icon: Globe, label: t('settings.tabs.language') },
    { id: 'devices', icon: Smartphone, label: t('settings.tabs.devices') },
  ];

  return (
    <div className="max-w-5xl mx-auto space-y-8 pb-12">
      {/* Header */}
      <div className="flex flex-col md:flex-row md:items-center justify-between gap-4">
        <div className="flex items-center space-x-4">
          <div className="p-3 rounded-2xl bg-blue-500/10 border border-blue-500/20 shadow-[0_0_15px_rgba(59,130,246,0.1)]">
            <Settings className="w-8 h-8 text-blue-400" />
          </div>
          <div>
            <h1 className="text-3xl font-bold text-foreground tracking-tight">{t('settings.title')}</h1>
            <p className="text-foreground/40">{t('settings.description')}</p>
          </div>
        </div>
      </div>

      <div className="grid grid-cols-1 lg:grid-cols-3 gap-8">
        {/* Left: Navigation Sidebar */}
        <div className="space-y-2">
          {navItems.map((item) => (
            <button
              key={item.id}
              onClick={() => setActiveTab(item.id as TabType)}
              className={cn(
                "w-full flex items-center space-x-3 px-4 py-3.5 rounded-xl transition-all duration-300 relative group overflow-hidden",
                activeTab === item.id
                  ? "bg-foreground/10 text-foreground shadow-lg border border-foreground/10"
                  : "text-foreground/40 hover:bg-foreground/5 hover:text-foreground"
              )}
            >
              <item.icon className={cn("w-5 h-5 transition-transform duration-300", activeTab === item.id && "scale-110")} />
              <span className="font-semibold">{item.label}</span>
              {activeTab === item.id && (
                <motion.div
                  layoutId="active-tab-pill"
                  className="ml-auto w-1.5 h-1.5 rounded-full bg-blue-500 shadow-[0_0_8px_#3b82f6]"
                />
              )}
            </button>
          ))}
        </div>

        {/* Right: Content Area */}
        <div className="lg:col-span-2">
          <AnimatePresence mode="wait">
            <motion.div
              key={activeTab}
              initial={{ opacity: 0, x: 20 }}
              animate={{ opacity: 1, x: 0 }}
              exit={{ opacity: 0, x: -20 }}
              transition={{ duration: 0.3, ease: 'easeOut' }}
            >
              {activeTab === 'interface' && (
                <Card className="p-8">
                  <div className="flex items-center space-x-3 mb-8">
                    <Layout className="w-6 h-6 text-blue-400" />
                    <h2 className="text-xl font-bold text-foreground">Chủ đề giao diện</h2>
                  </div>
                  <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
                    {[
                      { id: 'light', name: t('settings.interface.light'), icon: Sun, color: 'text-yellow-500', bg: 'bg-foreground', desc: t('settings.interface.light_desc') },
                      { id: 'dark', name: t('settings.interface.dark'), icon: Moon, color: 'text-indigo-400', bg: 'bg-slate-950', desc: t('settings.interface.dark_desc') }
                    ].map((t) => (
                      <button
                        key={t.id}
                        onClick={() => setTheme(t.id as 'light' | 'dark')}
                        className={cn(
                          "relative p-6 rounded-2xl border-2 transition-all duration-500 text-left overflow-hidden group",
                          theme === t.id
                            ? "bg-foreground/10 border-blue-500 shadow-[0_0_20px_rgba(59,130,246,0.15)]"
                            : "bg-foreground/5 border-foreground/5 hover:border-foreground/20"
                        )}
                      >
                        <div className={cn(
                          "p-3 rounded-xl mb-4 w-fit transition-transform group-hover:rotate-12",
                          theme === t.id ? "bg-blue-500 text-white" : "bg-foreground/10 text-foreground/40"
                        )}>
                          <t.icon className="w-6 h-6" />
                        </div>
                        <h3 className="text-lg font-bold text-foreground">{t.name}</h3>
                        <p className="text-xs text-foreground/40 uppercase tracking-tighter mb-4">{t.desc}</p>
                        <div className={cn("h-16 w-full rounded-lg border border-foreground/5", t.id === 'dark' ? 'bg-black/40' : 'bg-gray-100/50')} />
                        {theme === t.id && (
                          <div className="absolute top-4 right-4 text-blue-500">
                            <CheckCircle2 className="w-6 h-6 fill-blue-500 text-foreground" />
                          </div>
                        )}
                      </button>
                    ))}
                  </div>
                </Card>
              )}

              {activeTab === 'notifications' && (
                <Card className="p-8 space-y-8">
                  <div className="flex items-center space-x-3">
                    <Bell className="w-6 h-6 text-blue-400" />
                    <div>
                      <h2 className="text-xl font-bold text-foreground">{t('settings.notifications.title')}</h2>
                      <p className="text-sm text-foreground/40">{t('settings.notifications.desc')}</p>
                    </div>
                  </div>
                  <div className="space-y-4">
                    {[
                      { key: 'email', label: t('settings.notifications.email'), desc: t('settings.notifications.email_desc') },
                      { key: 'browser', label: t('settings.notifications.browser'), desc: t('settings.notifications.browser_desc') },
                      { key: 'academic', label: t('settings.notifications.academic'), desc: t('settings.notifications.academic_desc') },
                      { key: 'marketing', label: t('settings.notifications.marketing'), desc: t('settings.notifications.marketing_desc') },
                    ].map((item) => (
                      <div key={item.key} className="flex items-center justify-between p-4 rounded-2xl bg-foreground/5 border border-foreground/5 hover:bg-foreground/10 transition-colors">
                        <div>
                          <p className="font-semibold text-foreground">{item.label}</p>
                          <p className="text-sm text-foreground/40">{item.desc}</p>
                        </div>
                        <label className="relative inline-flex items-center cursor-pointer">
                          <input
                            type="checkbox"
                            className="sr-only peer"
                            checked={notifications[item.key as keyof typeof notifications]}
                            onChange={(e) => updateNotifications(item.key as any, e.target.checked)}
                          />
                          <div className="w-11 h-6 bg-foreground/10 rounded-full peer peer-checked:after:translate-x-full after:content-[''] after:absolute after:top-[2px] after:left-[2px] after:bg-foreground after:rounded-full after:h-5 after:w-5 after:transition-all peer-checked:bg-blue-600 shadow-inner"></div>
                        </label>
                      </div>
                    ))}
                  </div>
                </Card>
              )}

              {activeTab === 'security' && (
                <div className="space-y-6">
                  <Card className="p-8">
                    <div className="flex items-center space-x-3 mb-8">
                      <Shield className="w-6 h-6 text-emerald-400" />
                      <h2 className="text-xl font-bold text-foreground">Bảo mật tài khoản</h2>
                    </div>
                    <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
                      <div className="p-4 rounded-2xl bg-foreground/5 border border-foreground/5 space-y-3">
                        <div className="flex items-center text-foreground/40 text-sm">
                          <Clock className="w-4 h-4 mr-2" />
                          Đăng nhập lần cuối
                        </div>
                        <p className="text-lg font-bold text-foreground">
                          {user?.lastLoginAt ? new Date(user.lastLoginAt).toLocaleString('vi-VN') : 'Hiện hành'}
                        </p>
                      </div>
                      <div className="p-4 rounded-2xl bg-foreground/5 border border-foreground/5 space-y-3">
                        <div className="flex items-center text-foreground/40 text-sm">
                          <AlertTriangle className="w-4 h-4 mr-2 text-yellow-500" />
                          Xác thực 2 yếu tố
                        </div>
                        <div className="flex items-center justify-between">
                          <span className="text-foreground/60">Chưa kích hoạt</span>
                          <Button size="sm" variant="ghost" className="text-blue-400 h-8">Cài đặt</Button>
                        </div>
                      </div>
                    </div>
                  </Card>
                  <Card className="p-8">
                    <div className="flex items-center space-x-3 mb-6">
                      <LogOut className="w-6 h-6 text-red-400" />
                      <h2 className="text-xl font-bold text-foreground">Quản lý phiên đăng nhập</h2>
                    </div>
                    <div className="space-y-4">
                      <div className="flex items-center justify-between p-4 rounded-2xl bg-blue-500/5 border border-blue-500/20">
                        <div className="flex items-center space-x-4">
                          <div className="p-2.5 rounded-xl bg-blue-500 text-white shadow-lg shadow-blue-500/20">
                            <Monitor className="w-5 h-5" />
                          </div>
                          <div>
                            <p className="font-bold text-foreground">{deviceInfo.browser} trên {deviceInfo.os}</p>
                            <p className="text-xs text-blue-400 font-medium">Phiên hiện tại • Đà Nẵng, Việt Nam</p>
                          </div>
                        </div>
                        <span className="px-3 py-1 bg-emerald-500/10 text-emerald-400 text-[10px] font-bold rounded-full border border-emerald-500/20">
                          ĐANG HOẠT ĐỘNG
                        </span>
                      </div>
                    </div>
                  </Card>
                </div>
              )}

              {activeTab === 'language' && (
                <Card className="p-8">
                  <div className="flex items-center space-x-3 mb-8">
                    <Globe className="w-6 h-6 text-blue-400" />
                    <h2 className="text-xl font-bold text-foreground">{t('settings.language.title')}</h2>
                  </div>
                  <div className="space-y-4">
                    {[
                      { id: 'vi', name: 'Tiếng Việt', native: 'Vietnamese', flag: '🇻🇳' },
                      { id: 'en', name: 'English', native: 'English', flag: '🇺🇸' }
                    ].map((lang) => (
                      <button
                        key={lang.id}
                        onClick={() => setLanguage(lang.id as 'vi' | 'en')}
                        className={cn(
                          "w-full flex items-center justify-between p-6 rounded-2xl border-2 transition-all duration-300",
                          language === lang.id
                            ? "bg-foreground/10 border-blue-500 shadow-xl"
                            : "bg-foreground/5 border-foreground/5 hover:bg-foreground/10 hover:border-foreground/10"
                        )}
                      >
                        <div className="flex items-center space-x-4">
                          <span className="text-3xl">{lang.flag}</span>
                          <div className="text-left">
                            <p className="font-bold text-foreground">{lang.name}</p>
                            <p className="text-xs text-foreground/40 uppercase tracking-widest">{lang.native}</p>
                          </div>
                        </div>
                        {language === lang.id && (
                          <div className="p-1 rounded-full bg-blue-500 ring-4 ring-blue-500/20">
                            <Check className="w-4 h-4 text-foreground" />
                          </div>
                        )}
                      </button>
                    ))}
                  </div>
                </Card>
              )}

              {activeTab === 'devices' && (
                <Card className="p-8 space-y-8">
                  <div className="flex items-center space-x-3">
                    <Smartphone className="w-6 h-6 text-purple-400" />
                    <h2 className="text-xl font-bold text-foreground">Chi tiết thiết bị</h2>
                  </div>
                  <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
                    <div className="p-6 rounded-2xl bg-foreground/5 border border-foreground/5 flex flex-col items-center text-center">
                      <div className="p-4 rounded-2xl bg-blue-500/10 text-blue-400 mb-4">
                        <Monitor className="w-10 h-10" />
                      </div>
                      <h4 className="text-foreground/40 text-xs font-bold uppercase tracking-widest mb-1">Trình duyệt</h4>
                      <p className="text-xl font-bold text-foreground">{deviceInfo.browser}</p>
                    </div>
                    <div className="p-6 rounded-2xl bg-foreground/5 border border-foreground/5 flex flex-col items-center text-center">
                      <div className="p-4 rounded-2xl bg-purple-500/10 text-purple-400 mb-4">
                        <Smartphone className="w-10 h-10" />
                      </div>
                      <h4 className="text-foreground/40 text-xs font-bold uppercase tracking-widest mb-1">Hệ điều hành</h4>
                      <p className="text-xl font-bold text-foreground">{deviceInfo.os}</p>
                    </div>
                  </div>
                  <div className="p-4 rounded-xl bg-black/20 border border-foreground/5">
                    <p className="text-[10px] font-mono text-foreground/20 break-all leading-tight">
                      {deviceInfo.ua}
                    </p>
                  </div>
                </Card>
              )}
            </motion.div>
          </AnimatePresence>
        </div>
      </div>
    </div>
  );
}
