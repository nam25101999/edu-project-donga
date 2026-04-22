import { create } from 'zustand';
import { persist } from 'zustand/middleware';
import i18n from '../i18n';

interface NotificationSettings {
  email: boolean;
  browser: boolean;
  academic: boolean;
  marketing: boolean;
}

interface SettingsState {
  language: 'vi' | 'en' | 'ja' | 'ko';
  notifications: NotificationSettings;
  setLanguage: (lang: 'vi' | 'en' | 'ja' | 'ko') => void;
  updateNotifications: (key: keyof NotificationSettings, value: boolean) => void;
}

export const useSettingsStore = create<SettingsState>()(
  persist(
    (set) => ({
      language: 'vi',
      notifications: {
        email: true,
        browser: true,
        academic: true,
        marketing: false,
      },
      setLanguage: (language) => {
        set({ language });
        i18n.changeLanguage(language);
      },
      updateNotifications: (key, value) => set((state) => ({
        notifications: { ...state.notifications, [key]: value }
      })),
    }),
    {
      name: 'user-settings-storage',
    }
  )
);
