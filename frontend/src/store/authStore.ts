import { create } from 'zustand';
import { persist, createJSONStorage } from 'zustand/middleware';

export interface Role {
  id: string;
  code: string;
  name: string;
  description?: string;
}

interface User {
  id: string;
  username: string;
  fullName: string;
  email: string;
  avatarUrl?: string;
  lastLoginAt?: string;
  roles: Role[];
}

interface AuthState {
  user: User | null;
  accessToken: string | null;
  refreshToken: string | null;
  isAuthenticated: boolean;
  setAuth: (user: User, accessToken: string, refreshToken: string) => void;
  setTokens: (accessToken: string, refreshToken: string) => void;
  logout: () => void;
}

export const useAuthStore = create<AuthState>()(
  persist(
    (set) => ({
      user: null,
      accessToken: null,
      refreshToken: null,
      isAuthenticated: false,
      setAuth: (user, accessToken, refreshToken) => 
        set({ user, accessToken, refreshToken, isAuthenticated: true }),
      setTokens: (accessToken, refreshToken) => 
        set({ accessToken, refreshToken }),
      logout: () => 
        set({ user: null, accessToken: null, refreshToken: null, isAuthenticated: false }),
    }),
    {
      name: 'edu-auth-storage',
      storage: createJSONStorage(() => localStorage),
    }
  )
);
