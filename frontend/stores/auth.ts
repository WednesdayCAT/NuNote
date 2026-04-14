import { defineStore } from 'pinia'
import type { UserProfile } from '~/types/api'

const TOKEN_KEY = 'um_token'
const USER_KEY = 'um_user'

export const useAuthStore = defineStore('auth', () => {
  const token = ref<string | null>(null)
  const user = ref<UserProfile | null>(null)

  const isLoggedIn = computed(() => !!token.value)

  function hydrateFromStorage() {
    if (!import.meta.client) return
    const t = localStorage.getItem(TOKEN_KEY)
    const u = localStorage.getItem(USER_KEY)
    token.value = t
    user.value = u ? (JSON.parse(u) as UserProfile) : null
  }

  function setAuth(t: string, u: UserProfile) {
    token.value = t
    user.value = u
    if (import.meta.client) {
      localStorage.setItem(TOKEN_KEY, t)
      localStorage.setItem(USER_KEY, JSON.stringify(u))
    }
  }

  function logout() {
    token.value = null
    user.value = null
    if (import.meta.client) {
      localStorage.removeItem(TOKEN_KEY)
      localStorage.removeItem(USER_KEY)
    }
  }

  return { token, user, isLoggedIn, hydrateFromStorage, setAuth, logout }
})
