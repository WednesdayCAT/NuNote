<template>
  <div class="flex h-screen">
    <!-- 左侧侧边栏 -->
    <AppSidebar />
    <!-- 右侧主区域 -->
    <div class="flex-1 flex flex-col overflow-hidden">
      <!-- 顶部导航栏 -->
      <header class="h-14 border-b bg-white flex items-center justify-between px-6 shrink-0">
        <h1 class="text-lg font-semibold">用户管理系统</h1>
        <div class="flex items-center gap-4">
          <span class="text-sm text-muted-foreground">{{ authStore.username }}</span>
          <Button variant="outline" size="sm" @click="handleLogout">退出登录</Button>
        </div>
      </header>
      <!-- 内容区 -->
      <main class="flex-1 overflow-auto p-6 bg-gray-50">
        <slot />
      </main>
    </div>
  </div>
</template>

<script setup lang="ts">
import { useAuthStore } from '~/stores/auth'
import { useRouter } from 'vue-router'

const authStore = useAuthStore()
const router = useRouter()

const handleLogout = () => {
  authStore.logout()
  router.push('/login')
}
</script>
