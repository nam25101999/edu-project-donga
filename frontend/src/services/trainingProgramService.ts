import apiClient from './api';

export interface TrainingProgram {
  id: string;
  code: string;
  name: string;
  nameEn?: string;
  major?: { id: string; name: string; code: string };
  totalCredits: number;
  durationYears: number;
  degree: string;
  description?: string;
}

export interface TrainingProgramRequest {
  code: string;
  name: string;
  nameEn?: string;
  majorId: string;
  totalCredits: number;
  durationYears: number;
  degree: string;
  description?: string;
}

export const trainingProgramService = {
  getAll: async (departmentId?: string): Promise<TrainingProgram[]> => {
    const response = await apiClient.get('/training-programs', {
      params: { departmentId }
    });
    return response.data.data;
  },

  getById: async (id: string): Promise<TrainingProgram> => {
    const response = await apiClient.get(`/training-programs/${id}`);
    return response.data.data;
  },

  create: async (data: TrainingProgramRequest): Promise<TrainingProgram> => {
    const response = await apiClient.post('/training-programs', data);
    return response.data.data;
  },

  update: async (id: string, data: Partial<TrainingProgramRequest>): Promise<TrainingProgram> => {
    const response = await apiClient.put(`/training-programs/${id}`, data);
    return response.data.data;
  },

  delete: async (id: string): Promise<void> => {
    await apiClient.delete(`/training-programs/${id}`);
  },

  getProgramCourses: async (id: string): Promise<TrainingProgramCourse[]> => {
    const response = await apiClient.get(`/training-programs/${id}/courses`);
    return response.data.data;
  },

  assignCourse: async (id: string, data: TrainingProgramCourseRequest): Promise<TrainingProgramCourse> => {
    const response = await apiClient.post(`/training-programs/${id}/courses`, data);
    return response.data.data;
  },

  updateCourseMapping: async (id: string, mappingId: string, data: TrainingProgramCourseRequest): Promise<TrainingProgramCourse> => {
    const response = await apiClient.put(`/training-programs/${id}/courses/${mappingId}`, data);
    return response.data.data;
  },

  removeCourse: async (id: string, mappingId: string): Promise<void> => {
    await apiClient.delete(`/training-programs/${id}/courses/${mappingId}`);
  }
};

export interface TrainingProgramCourse {
  id: string;
  courseId: string;
  courseCode: string;
  courseName: string;
  credits: number;
  semester: number;
  isRequired: boolean;
  note?: string;
}

export interface TrainingProgramCourseRequest {
  courseId: string;
  semester: number;
  isRequired: boolean;
  note?: string;
}
