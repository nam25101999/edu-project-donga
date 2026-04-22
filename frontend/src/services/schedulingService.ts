import apiClient from './api';

export interface CourseSection {
  id: string;
  code: string;
  name: string;
  courseId: string;
  courseName?: string;
  semesterId: string;
  semesterName?: string;
  maxStudents: number;
  minStudents: number;
  classType: string;
  status: string;
  note?: string;
}

export interface CourseSectionRequest {
  code: string;
  name: string;
  courseId: string;
  semesterId: string;
  maxStudents: number;
  minStudents: number;
  classType: string;
  status: string;
  note?: string;
}

export const schedulingService = {
  getAll: async (departmentId?: string): Promise<CourseSection[]> => {
    const response = await apiClient.get('/course-sections', {
      params: { departmentId }
    });
    return response.data.data;
  },

  getById: async (id: string): Promise<CourseSection> => {
    const response = await apiClient.get(`/course-sections/${id}`);
    return response.data.data;
  },

  create: async (data: CourseSectionRequest): Promise<CourseSection> => {
    const response = await apiClient.post('/course-sections', data);
    return response.data.data;
  },

  update: async (id: string, data: Partial<CourseSectionRequest>): Promise<CourseSection> => {
    const response = await apiClient.put(`/course-sections/${id}`, data);
    return response.data.data;
  },

  delete: async (id: string): Promise<void> => {
    await apiClient.delete(`/course-sections/${id}`);
  }
};
