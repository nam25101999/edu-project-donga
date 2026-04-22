import apiClient from './api';
import { useAuthStore } from '@/store/authStore';

export const authService = {
  login: async (identifier: string, password: string) => {
    // Multi-identifier is handled by the backend Resolver we built
    const response = await apiClient.post('/auth/login', { 
      identifier, 
      password 
    });
    
    // Extract data from our ApiResponse wrapper
    const { user, token, refreshToken } = response.data.data;
    
    // Update store
    useAuthStore.getState().setAuth(user, token, refreshToken);
    
    return user;
  },
  
  logout: () => {
    useAuthStore.getState().logout();
  },
  
  forgotPassword: async (email: string) => {
    await apiClient.post('/auth/forgot-password', { email });
  },
  
  resetPassword: async (token: string, newPassword: string) => {
    await apiClient.post('/auth/reset-password', { token, newPassword });
  }
};
