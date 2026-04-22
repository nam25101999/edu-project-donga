import apiClient from './api';

import { type Permission } from './permissionService';

export interface Role {
  id: string;
  code: string;
  name: string;
  description?: string;
  isSystem?: boolean;
  isActive?: boolean;
  createdAt?: string;
  updatedAt?: string;
  permissions?: Permission[];
}

export interface RoleRequest {
  code: string;
  name: string;
  description?: string;
  permissionIds?: string[];
}

export const roleService = {
  getAll: async () => {
    const response = await apiClient.get('/roles');
    return response.data.data;
  },

  getById: async (id: string) => {
    const response = await apiClient.get(`/roles/${id}`);
    return response.data.data;
  },

  create: async (data: RoleRequest) => {
    const response = await apiClient.post('/roles', data);
    return response.data.data;
  },

  update: async (id: string, data: RoleRequest) => {
    const response = await apiClient.put(`/roles/${id}`, data);
    return response.data.data;
  },

  delete: async (id: string) => {
    await apiClient.delete(`/roles/${id}`);
  }
};
