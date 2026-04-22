import apiClient from './api';

export interface Role {
  id: string;
  code: string;
  name: string;
}

export interface User {
  id: string;
  username: string;
  fullName: string;
  email: string;
  phone?: string;
  avatarUrl?: string;
  lastLoginAt?: string;
  studentCode?: string;
  employeeCode?: string;
  roles: Role[];
  active: boolean;
  profileDetails?: {
    type: 'STUDENT' | 'STAFF';
    code: string;
    fullName: string;
    departmentName?: string;
    majorName?: string;
    className?: string;
    cohort?: string;
    positions?: string[];
  };
}

export interface UserParams {
  search?: string;
  role?: string;
  active?: boolean;
  page?: number;
  size?: number;
}

export interface PasswordChangeData {
  oldPassword: String;
  newPassword: String;
  confirmPassword: String;
}

export const userService = {
  getAll: async (params?: UserParams) => {
    const response = await apiClient.get('/users', { params });
    return response.data;
  },
  
  getById: async (id: string) => {
    const response = await apiClient.get(`/users/${id}`);
    return response.data.data;
  },
  
  create: async (data: any) => {
    const response = await apiClient.post('/users', data);
    return response.data.data;
  },
  
  update: (id: string, data: Partial<User>) => 
    apiClient.put(`/users/${id}`, data).then(res => res.data.data),
    
  delete: (id: string) => 
    apiClient.delete(`/users/${id}`).then(res => res.data.data),

  getMe: () =>
    apiClient.get('/users/me').then(res => res.data.data),

  updateProfile: (data: { fullName?: string; email?: string; phone?: string; avatarUrl?: string }) =>
    apiClient.put('/users/me', data).then(res => res.data.data),

  uploadAvatar: (file: File) => {
    const formData = new FormData();
    formData.append('file', file);
    return apiClient.post('/files/upload/avatar', formData, {
      headers: { 'Content-Type': 'multipart/form-data' }
    }).then(res => res.data.data);
  },

  changePassword: (data: PasswordChangeData) =>
    apiClient.post('/users/change-password', data).then(res => res.data.data),
};
