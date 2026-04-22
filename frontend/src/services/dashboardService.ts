import apiClient from './api';

export interface DashboardStats {
  totalStudents: number;
  totalEmployees: number;
  totalCourses: number;
  totalDepartments: number;
  totalTuitionAmount: number;
  attendanceRate: number;
  systemKpi: number;
  recentActivities: RecentActivity[];
  trends: ChartPoint[];
}

export interface ChartPoint {
  name: string;
  students: number;
  staff: number;
}

export interface RecentActivity {
  id: string;
  title: string;
  description: string;
  type: string;
  time: string;
  status: string;
}

export const dashboardService = {
  getStats: async (): Promise<DashboardStats> => {
    const response = await apiClient.get('/dashboard/stats');
    return response.data.data;
  }
};
