import apiClient from './api';

export interface Department {
  id: string;
  code: string;
  name: string;
  description?: string;
  phoneNumber?: string;
  email?: string;
  location?: string;
  isActive: boolean;
  createdAt: string;
  updatedAt: string;
}

export interface DepartmentRequest {
  code: string;
  name: string;
  description?: string;
  phoneNumber?: string;
  email?: string;
  location?: string;
}

export const departmentService = {
  getAll: async (): Promise<Department[]> => {
    const response = await apiClient.get('/departments');
    return response.data.data;
  },

  getById: async (id: string): Promise<Department> => {
    const response = await apiClient.get(`/departments/${id}`);
    return response.data.data;
  },

  create: async (data: DepartmentRequest): Promise<Department> => {
    const response = await apiClient.post('/departments', data);
    return response.data.data;
  },

  update: async (id: string, data: Partial<DepartmentRequest>): Promise<Department> => {
    const response = await apiClient.put(`/departments/${id}`, data);
    return response.data.data;
  },

  delete: async (id: string): Promise<void> => {
    await apiClient.delete(`/departments/${id}`);
  }
};
