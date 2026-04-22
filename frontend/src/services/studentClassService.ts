import apiClient from './api';

export interface StudentClass {
  id: string;
  code: string;
  name: string;
  academicYearId?: string;
  departmentId: string;
  majorId?: string;
  trainingProgramId?: string;
  employeeId?: string; // Advisor
  advisorName?: string;
}

export interface StudentClassRequest {
  code: string;
  name: string;
  academicYearId?: string;
  departmentId: string;
  majorId?: string;
  trainingProgramId?: string;
  employeeId?: string;
}

export const studentClassService = {
  getAll: async (departmentId?: string, majorId?: string): Promise<StudentClass[]> => {
    const response = await apiClient.get('/student-classes', {
      params: { departmentId, majorId }
    });
    return response.data.data;
  },

  getById: async (id: string): Promise<StudentClass> => {
    const response = await apiClient.get(`/student-classes/${id}`);
    return response.data.data;
  },

  create: async (data: StudentClassRequest): Promise<StudentClass> => {
    const response = await apiClient.post('/student-classes', data);
    return response.data.data;
  },

  update: async (id: string, data: Partial<StudentClassRequest>): Promise<StudentClass> => {
    const response = await apiClient.put(`/student-classes/${id}`, data);
    return response.data.data;
  },

  delete: async (id: string): Promise<void> => {
    await apiClient.delete(`/student-classes/${id}`);
  }
};
