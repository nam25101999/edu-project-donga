import apiClient from './api';

export interface SystemLog {
  id: string;
  action: string;
  entityName: string;
  entityId: string;
  oldValue?: string;
  newValue?: string;
  clientIp: string;
  description: string;
  createdAt: string;
  createdBy: string;
}

export const systemLogService = {
  getAll: async (page = 0, size = 20): Promise<{
    content: SystemLog[];
    totalElements: number;
    totalPages: number;
  }> => {
    const response = await apiClient.get('/logs', {
      params: { page, size, sort: 'createdAt,desc' }
    });
    return response.data.data;
  }
};
