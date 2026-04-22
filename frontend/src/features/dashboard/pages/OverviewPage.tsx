import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { 
  Users, 
  UserCheck, 
  TrendingUp, 
  Activity,
  ArrowUpRight,
  ArrowDownRight
} from 'lucide-react';
import { 
  AreaChart, 
  Area, 
  XAxis, 
  YAxis, 
  CartesianGrid, 
  Tooltip, 
  ResponsiveContainer 
} from 'recharts';
import { Card } from '@/components/ui/Card';
import { useAuthStore } from '@/store/authStore';
import { useTranslation } from 'react-i18next';
import { dashboardService, type DashboardStats } from '@/services/dashboardService';
import { clsx, type ClassValue } from 'clsx';
import { twMerge } from 'tailwind-merge';

function cn(...inputs: ClassValue[]) {
  return twMerge(clsx(inputs));
}

// Removed hardcoded data

const StatCard = ({ title, value, icon: Icon, trend, trendValue }: any) => (
  <Card className="relative overflow-hidden group">
    <div className="flex justify-between items-start">
      <div>
        <p className="text-sm font-medium text-foreground/40 mb-1">{title}</p>
        <h3 className="text-2xl font-bold text-foreground mb-2">{value}</h3>
        <div className={cn(
          "flex items-center text-xs font-bold px-2 py-0.5 rounded-full inline-flex",
          trend === 'up' ? "bg-green-500/10 text-green-400" : "bg-red-500/10 text-red-400"
        )}>
          {trend === 'up' ? <ArrowUpRight className="w-3 h-3 mr-1" /> : <ArrowDownRight className="w-3 h-3 mr-1" />}
          {trendValue}
        </div>
      </div>
      <div className="p-3 rounded-xl bg-foreground/5 border border-foreground/10 group-hover:bg-foreground/10 transition-colors">
        <Icon className="w-6 h-6 text-foreground/60" />
      </div>
    </div>
    {/* Decorative background gradient */}
    <div className="absolute -right-4 -bottom-4 w-24 h-24 bg-foreground/5 blur-2xl rounded-full" />
  </Card>
);

export default function OverviewPage() {
  const { user } = useAuthStore();
  const { t } = useTranslation();
  const navigate = useNavigate();
  const [stats, setStats] = useState<DashboardStats | null>(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchStats = async () => {
      try {
        const data = await dashboardService.getStats();
        setStats(data);
      } catch (error) {
        console.error("Failed to fetch dashboard stats:", error);
      } finally {
        setLoading(false);
      }
    };

    fetchStats();
  }, []);

  const formatCurrency = (amount: number) => {
    return new Intl.NumberFormat('vi-VN', { style: 'currency', currency: 'VND' }).format(amount);
  };

  return (
    <div className="space-y-8">
      {/* Welcome Section */}
      <section>
        <h2 className="text-3xl font-bold text-foreground tracking-tight mb-2">
          {t('dashboard.welcome', { name: user?.fullName || 'User' })} 👋
        </h2>
        <p className="text-foreground/40">{t('dashboard.subtitle')}</p>
      </section>

      {/* Stats Grid */}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
        <StatCard 
          title={t('dashboard.total_students')} 
          value={loading ? "..." : (stats?.totalStudents || 0).toLocaleString()} 
          icon={Users} 
          trend="up" 
          trendValue="+12%" 
        />
        <StatCard 
          title={t('dashboard.total_staff')} 
          value={loading ? "..." : (stats?.totalEmployees || 0).toLocaleString()} 
          icon={UserCheck} 
          trend="up" 
          trendValue="+3%" 
        />
        <StatCard 
          title={t('dashboard.total_revenue')} 
          value={loading ? "..." : formatCurrency(stats?.totalTuitionAmount || 0)} 
          icon={Activity} 
          trend="up" 
          trendValue="+15%" 
        />
        <StatCard 
          title={t('dashboard.active_courses')} 
          value={loading ? "..." : (stats?.totalCourses || 0).toLocaleString()} 
          icon={TrendingUp} 
          trend="up" 
          trendValue="+5%" 
        />
      </div>

      {/* Main Charts Section */}
      <div className="grid grid-cols-1 lg:grid-cols-3 gap-6">
        <Card className="lg:col-span-2">
          <div className="flex items-center justify-between mb-8">
            <h3 className="text-lg font-bold text-foreground">{t('dashboard.trends')}</h3>
            <div className="flex items-center space-x-2">
              <span className="flex items-center text-xs text-foreground/40"><span className="w-2 h-2 bg-blue-500 rounded-full mr-1" /> {t('dashboard.student')}</span>
              <span className="flex items-center text-xs text-foreground/40"><span className="w-2 h-2 bg-purple-500 rounded-full mr-1" /> {t('dashboard.staff')}</span>
            </div>
          </div>
          <div className="h-[350px] w-full">
            <ResponsiveContainer width="100%" height="100%">
              <AreaChart data={stats?.trends || []} margin={{ top: 10, right: 10, left: 0, bottom: 0 }}>
                <defs>
                  <linearGradient id="colorStudents" x1="0" y1="0" x2="0" y2="1">
                    <stop offset="5%" stopColor="#3b82f6" stopOpacity={0.3}/>
                    <stop offset="95%" stopColor="#3b82f6" stopOpacity={0}/>
                  </linearGradient>
                  <linearGradient id="colorStaff" x1="0" y1="0" x2="0" y2="1">
                    <stop offset="5%" stopColor="#a855f7" stopOpacity={0.3}/>
                    <stop offset="95%" stopColor="#a855f7" stopOpacity={0}/>
                  </linearGradient>
                </defs>
                <CartesianGrid strokeDasharray="3 3" vertical={false} stroke="rgba(0,0,0,0.05)" />
                <XAxis 
                  dataKey="name" 
                  axisLine={false} 
                  tickLine={false} 
                  tick={{ fill: 'var(--color-foreground)', fontSize: 12, opacity: 0.4 }}
                  dy={10}
                />
                <YAxis hide />
                <Tooltip 
                  contentStyle={{ 
                    backgroundColor: 'var(--color-glass-bg)', 
                    border: '1px solid var(--color-glass-border)',
                    borderRadius: '12px',
                    color: 'var(--color-foreground)' 
                  }}
                  itemStyle={{ color: 'var(--color-foreground)' }}
                />
                <Area type="monotone" dataKey="students" stroke="#3b82f6" strokeWidth={3} fillOpacity={1} fill="url(#colorStudents)" />
                <Area type="monotone" dataKey="staff" stroke="#a855f7" strokeWidth={3} fillOpacity={1} fill="url(#colorStaff)" />
              </AreaChart>
            </ResponsiveContainer>
          </div>
        </Card>

        {/* Small Feed / Activity Card */}
        <Card>
          <h3 className="text-lg font-bold text-foreground mb-6">{t('dashboard.recent_activity')}</h3>
          <div className="space-y-6">
            {(stats?.recentActivities || []).map((activity) => (
              <div key={activity.id} className="flex items-center group cursor-pointer">
                <div className="w-10 h-10 rounded-full bg-foreground/5 border border-foreground/10 flex items-center justify-center mr-4 group-hover:border-blue-500/50 transition-colors">
                  <Activity className="w-5 h-5 text-foreground/40 group-hover:text-blue-400 transition-colors" />
                </div>
                <div>
                  <p className="text-sm font-medium text-foreground/90">{activity.title}</p>
                  <p className="text-xs text-foreground/30 truncate max-w-[150px]">{activity.description}</p>
                </div>
                <div className="ml-auto">
                  <span className={cn(
                    "w-2 h-2 rounded-full",
                    activity.status === 'SUCCESS' ? "bg-green-500 shadow-[0_0_8px_#22c55e]" : "bg-blue-500 shadow-[0_0_8px_#3b82f6]"
                  )} />
                </div>
              </div>
            ))}
            {(!stats?.recentActivities || stats.recentActivities.length === 0) && (
              <p className="text-xs text-foreground/20 text-center py-4 italic">{t('dashboard.no_activity')}</p>
            )}
          </div>
          <button 
            onClick={() => navigate('/logs')}
            className="w-full mt-8 py-3 rounded-xl border border-foreground/10 text-foreground/40 text-xs font-bold hover:bg-foreground/5 hover:text-foreground transition-all uppercase tracking-widest"
          >
            {t('dashboard.view_all_logs')}
          </button>
        </Card>
      </div>
    </div>
  );
}
