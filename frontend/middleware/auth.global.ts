/**
 * 全局路由守卫：未登录跳转 /login；已登录访问 /login 跳转用户管理
 */
export default defineNuxtRouteMiddleware((to) => {
  if (import.meta.server) return

  const auth = useAuthStore()
  auth.hydrateFromStorage()

  if (to.path === '/login') {
    if (auth.isLoggedIn) return navigateTo('/users')
    return
  }

  if (!auth.isLoggedIn) return navigateTo('/login')
})
