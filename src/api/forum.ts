import axios from 'axios'

const api = axios.create()

api.interceptors.request.use(config => {
  const token = localStorage.getItem('token')
  if (token) config.headers.Authorization = `Bearer ${token}`
  return config
})

api.interceptors.response.use(
  res => res.data,
  err => {
    if (err.response?.status === 401) {
      localStorage.removeItem('token')
      localStorage.removeItem('displayName')
    }
    return Promise.reject(err.response?.data || err)
  }
)

export interface PostItem {
  id: number
  title: string
  content: string
  authorId: number
  authorName: string
  isPinned: boolean
  likeCount: number
  commentCount: number
  createdAt: string
  updatedAt: string
  liked: boolean
}

export interface CommentItem {
  id: number
  content: string
  postId: number
  authorId: number
  authorName: string
  floorNumber: number
  isPinned: boolean
  likeCount: number
  createdAt: string
  liked: boolean
}

export interface LikeResult {
  liked: boolean
  likeCount: number
}

interface ApiResult<T> {
  code: number
  data: T
  message: string
}

export interface UserInfo {
  id: number
  username: string
  nickname: string
  avatar: string
  role: string
  createdAt: string
}

export const login = (data: { username: string; password: string }) =>
  api.post('/api/auth/login', data) as Promise<ApiResult<string>>

export const register = (data: { username: string; password: string; nickname: string }) =>
  api.post('/api/auth/register', data) as Promise<ApiResult<string>>

export const getMe = () =>
  api.get('/api/auth/me') as Promise<ApiResult<UserInfo>>

export const updateNickname = (nickname: string) =>
  api.put('/api/auth/nickname', { nickname }) as Promise<ApiResult<null>>

export const getPosts = (params?: { sortField?: string; sortDir?: string; title?: string }) =>
  api.get('/api/posts', { params }) as Promise<ApiResult<PostItem[]>>

export const getPost = (id: number) =>
  api.get(`/api/posts/${id}`) as Promise<ApiResult<PostItem>>

export const createPost = (data: { title: string; content: string }) =>
  api.post('/api/posts', data) as Promise<ApiResult<PostItem>>

export const togglePinPost = (id: number) =>
  api.put(`/api/posts/${id}/pin`) as Promise<ApiResult<null>>

export const deletePost = (id: number) =>
  api.delete(`/api/posts/${id}`) as Promise<ApiResult<null>>

export const getComments = (postId: number, params?: { sortField?: string; sortDir?: string }) =>
  api.get(`/api/posts/${postId}/comments`, { params }) as Promise<ApiResult<CommentItem[]>>

export const addComment = (postId: number, data: { content: string }) =>
  api.post(`/api/posts/${postId}/comments`, data) as Promise<ApiResult<CommentItem>>

export const togglePinComment = (postId: number, commentId: number) =>
  api.put(`/api/posts/${postId}/comments/${commentId}/pin`) as Promise<ApiResult<null>>

export const deleteComment = (postId: number, commentId: number) =>
  api.delete(`/api/posts/${postId}/comments/${commentId}`) as Promise<ApiResult<null>>

export const toggleLike = (targetType: number, targetId: number) =>
  api.post('/api/likes', null, { params: { targetType, targetId } }) as Promise<ApiResult<LikeResult>>
