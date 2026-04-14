import { useAuthStore } from '~/stores/auth'

interface ApiResult<T = any> {
  code: number
  msg: string
  data: T
}

export const useApi = () => {
  const authStore = useAuthStore()
  const router = useRouter()

  const request = async <T = any>(
    url: string,
    options: any = {}
  ): Promise<T> => {
    const headers: Record<string, string> = {}
    if (authStore.token) {
      headers['Authorization'] = `Bearer ${authStore.token}`
    }

    try {
      const res = await $fetch<ApiResult<T>>(url, {
        ...options,
        headers: {
          ...headers,
          ...options.headers,
        },
      })

      if (res.code === 401) {
        authStore.logout()
        router.push('/login')
        throw new Error(res.msg || '未登录')
      }

      if (res.code !== 200) {
        throw new Error(res.msg || '请求失败')
      }

      return res.data
    } catch (error: any) {
      // 处理 $fetch 的 HTTP 错误
      if (error?.response?.status === 401) {
        authStore.logout()
        router.push('/login')
      }
      throw error
    }
  }

  const get = <T = any>(url: string, params?: Record<string, any>) => {
    return request<T>(url, { method: 'GET', params })
  }

  const post = <T = any>(url: string, body?: any) => {
    return request<T>(url, { method: 'POST', body })
  }

  const put = <T = any>(url: string, body?: any) => {
    return request<T>(url, { method: 'PUT', body })
  }

  const del = <T = any>(url: string) => {
    return request<T>(url, { method: 'DELETE' })
  }

  return { get, post, put, del, request }
}
