import React from 'react';
import { BrowserRouter, Routes, Route } from 'react-router-dom';
import { QueryClient, QueryClientProvider } from '@tanstack/react-query';
import { PublicRoute, ProtectedRoute } from '@/components/shared/AuthGates';

// Lazy load pages
const LoginPage = React.lazy(() => import('@/features/auth/pages/LoginPage'));
const ForgotPasswordPage = React.lazy(() => import('@/features/auth/pages/ForgotPasswordPage'));
const OverviewPage = React.lazy(() => import('@/features/dashboard/pages/OverviewPage'));
const UserListPage = React.lazy(() => import('@/features/users/pages/UserListPage'));
const UserDetailPage = React.lazy(() => import('@/features/users/pages/UserDetailPage'));
const DashboardLayout = React.lazy(() => import('@/layouts/DashboardLayout'));
const DepartmentListPage = React.lazy(() => import('@/features/departments/pages/DepartmentListPage'));
const DepartmentDetailPage = React.lazy(() => import('@/features/departments/pages/DepartmentDetailPage'));
const ProfilePage = React.lazy(() => import('@/features/users/pages/ProfilePage'));
const TrainingProgramDetailPage = React.lazy(() => import('@/features/academic/pages/TrainingProgramDetailPage'));
const CourseListPage = React.lazy(() => import('@/features/academic/pages/CourseListPage'));
const SettingsPage = React.lazy(() => import('@/features/system/pages/SettingsPage'));
const ActivityLogPage = React.lazy(() => import('@/features/system/pages/ActivityLogPage'));
const NewsListPage = React.lazy(() => import('@/features/news/pages/NewsListPage'));
const NewsFormPage = React.lazy(() => import('@/features/news/pages/NewsFormPage'));
const InfrastructurePage = React.lazy(() => import('@/features/infrastructure/pages/InfrastructurePage'));
const StaffDetailPage = React.lazy(() => import('@/features/staff/pages/StaffDetailPage'));
const PositionManagementPage = React.lazy(() => import('@/features/staff/pages/PositionManagementPage'));

const queryClient = new QueryClient({
  defaultOptions: {
    queries: {
      refetchOnWindowFocus: false,
      retry: 1,
    },
  },
});

import { Toaster } from 'react-hot-toast';

function App() {
  return (
    <QueryClientProvider client={queryClient}>
      <BrowserRouter>
        <React.Suspense fallback={<div className="flex h-screen w-full items-center justify-center">Loading...</div>}>
          <Toaster 
            position="top-right"
            toastOptions={{
              duration: 4000,
              style: {
                background: '#1e293b',
                color: '#fff',
                border: '1px solid rgba(0, 0, 0, 0.1)',
                backdropFilter: 'blur(8px)',
              },
            }}
          />
          <Routes>
            {/* Public Auth Routes */}
            <Route path="/" element={<PublicRoute />}>
              <Route path="login" element={<LoginPage />} />
              <Route path="forgot-password" element={<ForgotPasswordPage />} />
            </Route>

            {/* Protected Dashboard Routes */}
            <Route path="/" element={<ProtectedRoute />}>
              <Route element={<DashboardLayout />}>
                <Route index element={<OverviewPage />} />
                <Route path="users" element={<UserListPage />} />
                <Route path="users/:id" element={<UserDetailPage />} />
                <Route path="departments" element={<DepartmentListPage />} />
                <Route path="departments/:id" element={<DepartmentDetailPage />} />
                <Route path="courses" element={<CourseListPage />} />
                <Route path="training-programs/:id" element={<TrainingProgramDetailPage />} />
                <Route path="news" element={<NewsListPage />} />
                <Route path="news/create" element={<NewsFormPage />} />
                <Route path="news/edit/:id" element={<NewsFormPage />} />
                <Route path="infrastructure" element={<InfrastructurePage />} />
                <Route path="staff/:id" element={<StaffDetailPage />} />
                <Route path="positions" element={<PositionManagementPage />} />
                <Route path="profile" element={<ProfilePage />} />
                <Route path="settings" element={<SettingsPage />} />
                <Route path="logs" element={<ActivityLogPage />} />
              </Route>
            </Route>

            {/* Fallback */}
            <Route path="*" element={<Navigate to="/" replace />} />
          </Routes>
        </React.Suspense>
      </BrowserRouter>
    </QueryClientProvider>
  );
}

// Helper to support Navigate in App
import { Navigate } from 'react-router-dom';
export default App;
