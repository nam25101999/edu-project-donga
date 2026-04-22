import apiClient from './api';

export interface Student {
  id: string;
  code: string;
  fullName: string;
  gender: string;
  dateOfBirth: string;
  identificationNumber?: string;
  dateOfIssue?: string;
  cardPlace?: string;
  address?: string;
  currentAddress?: string;
  status: string;
  departmentName?: string;
  majorName?: string;
  studentClassName?: string;
  cohort?: string;
}

export const studentService = {
  getAll: async (classId?: string): Promise<Student[]> => {
    const response = await apiClient.get('/students', {
      params: { classId }
    });
    return response.data.data;
  },

  getById: async (id: string): Promise<Student> => {
    const response = await apiClient.get(`/students/${id}`);
    return response.data.data;
  },

  getByCode: async (code: string): Promise<Student> => {
    const response = await apiClient.get(`/students/code/${code}`);
    return response.data.data;
  },

  create: async (data: any): Promise<Student> => {
    const response = await apiClient.post('/students', data);
    return response.data.data;
  },

  update: async (id: string, data: any): Promise<Student> => {
    const response = await apiClient.put(`/students/${id}`, data);
    return response.data.data;
  },

  delete: async (id: string): Promise<void> => {
    await apiClient.delete(`/students/${id}`);
  },

  exportToExcel: async (classId: string): Promise<Blob> => {
    const response = await apiClient.get(`/students/export/class/${classId}`, {
      responseType: 'blob'
    });
    return response.data;
  },

  importFromExcel: async (classId: string, file: File): Promise<any> => {
    const formData = new FormData();
    formData.append('file', file);
    const response = await apiClient.post(`/students/import/class/${classId}`, formData, {
      headers: {
        'Content-Type': 'multipart/form-data'
      }
    });
    return response.data.data;
  }
};
