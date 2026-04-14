import { defineStore } from 'pinia'

interface AuthState {
  token: string
  username: string
}

export const useAuthStore = defineStore('auth', {
  state: (): AuthState => ({
    token: '',
    username: '',
  }),

  getters: {
    isLoggedIn: (state) => !!state.token,
  },

  actions: {
    init() {
      if (import.meta.client) {
        this.token = localStorage.getItem('token') || ''
        this.username = localStorage.getItem('username') || ''
      }
    },

    async login(username: string, password: string) {
      const res = await $fetch<{ code: number; msg: string; data: { token: string; username: string } }>('/api/user/login', {
        method: 'POST',
        body: { username, password },
      })

      if (res.code !== 200) {
        throw new Error(res.msg || '登录失败')
      }

      this.token = res.data.token
      this.username = res.data.username

      if (import.meta.client) {
        localStorage.setItem('token', this.token)
        localStorage.setItem('username', this.username)
      }
    },

    logout() {
      this.token = ''
      this.username = ''
      if (import.meta.client) {
        localStorage.removeItem('token')
        localStorage.removeItem('username')
      }
    },
  },
})
