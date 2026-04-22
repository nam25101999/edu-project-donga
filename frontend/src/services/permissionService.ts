import apiClient from './api';

export interface Permission {
  id: string;
  code: string;
  name: string;
  module: string;
  description?: string;
}

export const permissionService = {
  getAll: async () => {
    const response = await apiClient.get('/permissions');
    return response.data.data;
  },

  getByModule: async () => {
    const response = await apiClient.get('/permissions/by-module');
    return response.data.data;
  }
};
