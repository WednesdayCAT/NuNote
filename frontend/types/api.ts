export interface ApiResult<T> {
  code: number
  msg: string
  data: T
}

export interface UserProfile {
  id: number
  username: string
  phone: string
  status: number
}

export interface LoginResponse {
  token: string
  user: UserProfile
}

export interface UserListItem {
  id: number
  username: string
  phone: string
  status: number
  createTime: string
}

export interface PageResult<T> {
  records: T[]
  total: number
  current: number
  size: number
}

export interface UserDetail {
  id: number
  username: string
  phone: string
  status: number
  createTime: string
  updateTime: string
}
