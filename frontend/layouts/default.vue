<script setup lang="ts">
import { LayoutDashboard, LogOut, Users } from 'lucide-vue-next'

const auth = useAuthStore()
const route = useRoute()

function logout() {
  auth.logout()
  navigateTo('/login')
}

const nav = [
  { to: '/users', label: '用户管理', icon: Users },
]
</script>

<template>
  <div class="flex min-h-screen bg-muted/30">
    <aside class="hidden w-56 shrink-0 border-r bg-card md:flex md:flex-col">
      <div class="flex h-14 items-center border-b px-4 text-lg font-semibold">
        <LayoutDashboard class="mr-2 h-5 w-5" />
        后台管理
      </div>
      <nav class="flex flex-1 flex-col gap-1 p-3">
        <NuxtLink
          v-for="item in nav"
          :key="item.to"
          :to="item.to"
          class="flex items-center gap-2 rounded-md px-3 py-2 text-sm font-medium transition-colors hover:bg-accent"
          :class="
            route.path.startsWith(item.to) ? 'bg-accent text-accent-foreground' : ''
          "
        >
          <component :is="item.icon" class="h-4 w-4" />
          {{ item.label }}
        </NuxtLink>
      </nav>
    </aside>

    <div class="flex min-w-0 flex-1 flex-col">
      <header
        class="flex h-14 items-center justify-between border-b bg-card px-4 md:px-6"
      >
        <div class="font-medium text-muted-foreground">
          {{ auth.user?.username ? `当前用户：${auth.user.username}` : '' }}
        </div>
        <UiButton variant="outline" size="sm" @click="logout">
          <LogOut class="mr-2 h-4 w-4" />
          退出登录
        </UiButton>
      </header>
      <main class="flex-1 p-4 md:p-6">
        <slot />
      </main>
    </div>
  </div>
</template>
