import apiClient from './api';
import type { Page, ApiResponse } from '@/types/api';

export interface NewsTag {
  id: string;
  name: string;
  code: string;
  description?: string;
}

export interface NewsPost {
  id: string;
  title: string;
  slug: string;
  content: string;
  summary: string;
  status: 'DRAFT' | 'PUBLISHED' | 'ARCHIVED';
  thumbnailUrl?: string;
  viewCount: number;
  authorId: string;
  authorName: string;
  tags: NewsTag[];
  publishedAt?: string;
  createdAt: string;
  updatedAt: string;
}

export interface NewsPostRequest {
  title: string;
  content: string;
  summary: string;
  status: string;
  thumbnailUrl?: string;
  tagCodes: string[];
}

export const newsService = {
  // Public
  getPublicNews: (page = 0, size = 10, search?: string) =>
    apiClient.get<ApiResponse<Page<NewsPost>>>(`/news`, { params: { page, size, search } })
      .then(res => res.data),

  getBySlug: (slug: string) =>
    apiClient.get<ApiResponse<NewsPost>>(`/news/${slug}`)
      .then(res => res.data.data),

  getAllTags: () =>
    apiClient.get<ApiResponse<NewsTag[]>>(`/news/tags`)
      .then(res => res.data.data),

  // Admin
  getAllAdmin: (page = 0, size = 10, status?: string, search?: string) =>
    apiClient.get<ApiResponse<Page<NewsPost>>>(`/admin/news`, { params: { page, size, status, search } })
      .then(res => res.data),

  create: (data: NewsPostRequest) =>
    apiClient.post<ApiResponse<NewsPost>>(`/admin/news`, data)
      .then(res => res.data.data),

  update: (id: string, data: NewsPostRequest) =>
    apiClient.put<ApiResponse<NewsPost>>(`/admin/news/${id}`, data)
      .then(res => res.data.data),

  delete: (id: string) =>
    apiClient.delete<ApiResponse<void>>(`/admin/news/${id}`)
      .then(res => res.data.data),

  createTag: (name: string, code: string, description?: string) =>
    apiClient.post<ApiResponse<NewsTag>>(`/admin/news/tags`, null, { params: { name, code, description } })
      .then(res => res.data.data),

  // Comments
  getComments: (postId: string) =>
    apiClient.get<ApiResponse<any[]>>(`/comments/post/${postId}`)
      .then(res => res.data.data),

  deleteComment: (id: string) =>
    apiClient.delete<ApiResponse<void>>(`/comments/${id}`)
      .then(res => res.data.data),
};
