import apiClient from './api';

export interface Major {
  id: string;
  code: string;
  name: string;
  nameEn?: string;
  description?: string;
  departmentId: string;
  isActive: boolean;
  createdAt: string;
  updatedAt: string;
}

export interface MajorRequest {
  code: string;
  name: string;
  nameEn?: string;
  description?: string;
  departmentId: string;
}

export const majorService = {
  getAll: async (departmentId?: string): Promise<Major[]> => {
    const response = await apiClient.get('/majors', {
      params: { departmentId }
    });
    return response.data.data;
  },

  getById: async (id: string): Promise<Major> => {
    const response = await apiClient.get(`/majors/${id}`);
    return response.data.data;
  },

  create: async (data: MajorRequest): Promise<Major> => {
    const response = await apiClient.post('/majors', data);
    return response.data.data;
  },

  update: async (id: string, data: Partial<MajorRequest>): Promise<Major> => {
    const response = await apiClient.put(`/majors/${id}`, data);
    return response.data.data;
  },

  delete: async (id: string): Promise<void> => {
    await apiClient.delete(`/majors/${id}`);
  },

  getProgramByMajor: async (majorId: string): Promise<any> => {
    const response = await apiClient.get(`/training-programs/major/${majorId}`);
    return response.data.data;
  }
};
