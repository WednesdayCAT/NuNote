<template>
  <aside class="w-56 bg-white border-r h-screen flex flex-col shrink-0">
    <div class="h-14 flex items-center justify-center border-b">
      <h2 class="text-lg font-bold">管理后台</h2>
    </div>
    <nav class="flex-1 p-4 space-y-1">
      <NuxtLink
        to="/"
        class="flex items-center gap-3 rounded-lg px-3 py-2 text-sm font-medium transition-colors hover:bg-accent hover:text-accent-foreground"
        :class="{ 'bg-accent text-accent-foreground': $route.path === '/' }"
      >
        <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M16 21v-2a4 4 0 0 0-4-4H6a4 4 0 0 0-4 4v2"/><circle cx="9" cy="7" r="4"/><path d="M22 21v-2a4 4 0 0 0-3-3.87"/><path d="M16 3.13a4 4 0 0 1 0 7.75"/></svg>
        用户管理
      </NuxtLink>
    </nav>
  </aside>
</template>
