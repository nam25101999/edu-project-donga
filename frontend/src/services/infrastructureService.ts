import apiClient from './api';
import type { ApiResponse } from '@/types/api';

export interface Building {
  id: string;
  code: string;
  name: string;
  description?: string;
  location?: string;
  isActive: boolean;
}

export interface Floor {
  id: string;
  buildingId: string;
  floorNumber: number;
  name: string;
  description?: string;
  isActive: boolean;
}

export interface Room {
  id: string;
  floorId: string;
  roomNumber: string;
  roomType: string;
  capacity: number;
  description?: string;
  isActive: boolean;
}

export const infrastructureService = {
  // Buildings
  getAllBuildings: () =>
    apiClient.get<ApiResponse<Building[]>>('/buildings')
      .then(res => res.data.data),

  createBuilding: (data: Partial<Building>) =>
    apiClient.post<ApiResponse<Building>>('/buildings', data)
      .then(res => res.data.data),

  updateBuilding: (id: string, data: Partial<Building>) =>
    apiClient.put<ApiResponse<Building>>(`/buildings/${id}`, data)
      .then(res => res.data.data),

  deleteBuilding: (id: string) =>
    apiClient.delete<ApiResponse<void>>(`/buildings/${id}`)
      .then(res => res.data.data),

  // Floors
  getFloorsByBuilding: (buildingId: string) =>
    apiClient.get<ApiResponse<Floor[]>>(`/floors/building/${buildingId}`)
      .then(res => res.data.data),

  createFloor: (data: Partial<Floor>) =>
    apiClient.post<ApiResponse<Floor>>('/floors', data)
      .then(res => res.data.data),

  updateFloor: (id: string, data: Partial<Floor>) =>
    apiClient.put<ApiResponse<Floor>>(`/floors/${id}`, data)
      .then(res => res.data.data),

  deleteFloor: (id: string) =>
    apiClient.delete<ApiResponse<void>>(`/floors/${id}`)
      .then(res => res.data.data),

  // Rooms
  getRoomsByFloor: (floorId: string) =>
    apiClient.get<ApiResponse<Room[]>>(`/rooms/floor/${floorId}`)
      .then(res => res.data.data),

  createRoom: (data: Partial<Room>) =>
    apiClient.post<ApiResponse<Room>>('/rooms', data)
      .then(res => res.data.data),

  updateRoom: (id: string, data: Partial<Room>) =>
    apiClient.put<ApiResponse<Room>>(`/rooms/${id}`, data)
      .then(res => res.data.data),

  deleteRoom: (id: string) =>
    apiClient.delete<ApiResponse<void>>(`/rooms/${id}`)
      .then(res => res.data.data),
};
