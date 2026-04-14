// https://nuxt.com/docs/api/configuration/nuxt-config
export default defineNuxtConfig({
  compatibilityDate: '2024-11-01',
  devtools: { enabled: true },
  /** shadcn 风格目录：components/ui/** 统一注册为 Ui* */
  components: [
    { path: '~/components/ui', prefix: 'Ui', pathPrefix: false },
  ],
  modules: ['@pinia/nuxt', '@nuxtjs/tailwindcss'],
  css: ['~/assets/css/tailwind.css'],
  runtimeConfig: {
    public: {
      apiBase: process.env.NUXT_PUBLIC_API_BASE || 'http://localhost:8080/api',
    },
  },
  typescript: {
    strict: true,
  },
})
