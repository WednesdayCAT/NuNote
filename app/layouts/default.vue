<template>
  <div class="min-h-screen bg-slate-50 text-slate-900">
    <nav class="bg-white border-b border-slate-200 sticky top-0 z-50">
      <div class="max-w-4xl mx-auto px-4 sm:px-6 lg:px-8">
        <div class="flex items-center justify-between h-16">
          <NuxtLink to="/" class="flex items-center gap-2 text-xl font-bold text-slate-800 hover:text-blue-600 transition">
            <span class="text-2xl">📝</span>
            <span>文章管理</span>
          </NuxtLink>
          <div class="flex items-center gap-2">
            <UButton 
              to="/figma" 
              icon="i-heroicons-paint-brush" 
              color="purple"
              variant="soft"
              size="sm"
            >
              Figma 演示
            </UButton>
            <UButton 
              to="/articles/new" 
              icon="i-heroicons-plus" 
              color="blue"
              variant="solid"
              size="sm"
            >
              新建文章
            </UButton>
          </div>
        </div>
      </div>
    </nav>
    <main class="max-w-4xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
      <slot />
    </main>
  </div>
</template>
