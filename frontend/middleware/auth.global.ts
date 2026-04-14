import { useAuthStore } from '~/stores/auth'

export default defineNuxtRouteMiddleware((to) => {
  const authStore = useAuthStore()

  // 客户端初始化：从 localStorage 恢复 token
  if (import.meta.client) {
    authStore.init()
  }

  // 未登录且不是 login 页面，跳转到 login
  if (!authStore.isLoggedIn && to.path !== '/login') {
    return navigateTo('/login')
  }

  // 已登录访问 login 页面，跳转到首页
  if (authStore.isLoggedIn && to.path === '/login') {
    return navigateTo('/')
  }
})
