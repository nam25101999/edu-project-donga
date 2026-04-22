import apiClient from './api';

export interface EmployeePosition {
  id: string;
  positionId: string;
  positionName: string;
  positionCode: string;
  description?: string;
  note?: string;
  startDate?: string;
  endDate?: string;
}

export interface Employee {
  id: string;
  employeeCode: string;
  fullName: string;
  email: string;
  phone?: string;
  dateOfBirth?: string;
  gender?: string;
  address?: string;
  department?: { id: string; code: string; name: string };
  departmentId?: string;
  departmentName?: string;
  userId?: string;
  hireDate?: string;
  contractType?: string;
  salaryCoefficient?: number;
  academicDegree?: string;
  academicTitle?: string;
  specialization?: string;
  startDate?: string;
  endDate?: string;
  employeePositions?: EmployeePosition[];
  isActive: boolean;
  createdAt?: string;
  updatedAt?: string;
}

// Alias for backward compatibility
export type Staff = Employee;

export interface EmployeeRequest {
  employeeCode: string;
  fullName: string;
  email?: string;
  phone?: string;
  dateOfBirth?: string;
  gender?: string;
  address?: string;
  departmentId?: string;
  userId?: string;
  hireDate?: string;
  contractType?: string;
  salaryCoefficient?: number;
  academicDegree?: string;
  academicTitle?: string;
  specialization?: string;
  startDate?: string;
  endDate?: string;
  positionIds?: string[];
}

export const staffService = {
  getAll: async (departmentId?: string): Promise<Employee[]> => {
    const response = await apiClient.get('/employees', {
      params: { departmentId }
    });
    return response.data.data;
  },

  getById: async (id: string): Promise<Employee> => {
    const response = await apiClient.get(`/employees/${id}`);
    return response.data.data;
  },

  getByCode: async (code: string): Promise<Employee> => {
    const response = await apiClient.get(`/employees/code/${code}`);
    return response.data.data;
  },

  create: async (data: EmployeeRequest): Promise<Employee> => {
    const response = await apiClient.post('/employees', data);
    return response.data.data;
  },

  update: async (id: string, data: Partial<EmployeeRequest>): Promise<Employee> => {
    const response = await apiClient.put(`/employees/${id}`, data);
    return response.data.data;
  },

  delete: async (id: string): Promise<void> => {
    await apiClient.delete(`/employees/${id}`);
  },

  getPositions: async (): Promise<any[]> => {
    const response = await apiClient.get('/positions');
    return response.data.data;
  },

  createPosition: async (data: any): Promise<any> => {
    const response = await apiClient.post('/positions', data);
    return response.data.data;
  },

  updatePosition: async (id: string, data: any): Promise<any> => {
    const response = await apiClient.put(`/positions/${id}`, data);
    return response.data.data;
  },

  deletePosition: async (id: string): Promise<void> => {
    await apiClient.delete(`/positions/${id}`);
  },

  getDepartments: async (): Promise<any[]> => {
    const response = await apiClient.get('/departments');
    return response.data.data;
  }
};

