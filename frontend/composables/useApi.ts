import type { ApiResult } from '~/types/api'

/**
 * 统一解析后端 { code, msg, data }；code !== 200 抛错
 */
export function unwrapApi<T>(res: ApiResult<T>): T {
  if (res.code !== 200) throw new Error(res.msg || '请求失败')
  return res.data
}

/**
 * 基于 $fetch 的 API 调用；自动附加 Authorization，401 时登出并跳转登录页
 */
export async function apiFetch<T>(
  path: string,
  options: Parameters<typeof $fetch>[1] = {},
): Promise<T> {
  const config = useRuntimeConfig()
  const auth = useAuthStore()
  const url = `${config.public.apiBase}${path}`
  try {
    const res = await $fetch<ApiResult<T>>(url, {
      ...options,
      headers: {
        ...((options.headers as Record<string, string>) || {}),
        ...(auth.token ? { Authorization: `Bearer ${auth.token}` } : {}),
      },
    })
    return unwrapApi(res)
  } catch (e: unknown) {
    const err = e as {
      statusCode?: number
      status?: number
      data?: ApiResult<unknown>
      response?: { _data?: ApiResult<unknown> }
    }
    const status = err.statusCode ?? err.status
    if (status === 401) {
      auth.logout()
      await navigateTo('/login')
    }
    const body = err.data ?? err.response?._data
    const msg = body?.msg
    if (typeof msg === 'string' && msg) throw new Error(msg)
    throw e
  }
}
