import apiClient from './api';

export interface Course {
  id: string;
  code: string;
  name: string;
  credits: number;
  theoryHours: number;
  practiceHours: number;
  departmentId: string;
  departmentName?: string;
  isActive: boolean;
}

export interface CourseRequest {
  code: string;
  name: string;
  nameEn?: string;
  credits: number;
  theoryHours: number;
  practiceHours: number;
  selfStudyHours?: number;
  departmentId: string;
  description?: string;
}

export const courseService = {
  getAll: async (): Promise<Course[]> => {
    const response = await apiClient.get('/courses');
    return response.data.data;
  },

  getById: async (id: string): Promise<Course> => {
    const response = await apiClient.get(`/courses/${id}`);
    return response.data.data;
  },

  create: async (data: CourseRequest): Promise<Course> => {
    const response = await apiClient.post('/courses', data);
    return response.data.data;
  },

  update: async (id: string, data: Partial<CourseRequest>): Promise<Course> => {
    const response = await apiClient.put(`/courses/${id}`, data);
    return response.data.data;
  },

  delete: async (id: string): Promise<void> => {
    await apiClient.delete(`/courses/${id}`);
  }
};
