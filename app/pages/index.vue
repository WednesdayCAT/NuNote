<template>
  <div>
    <div class="flex items-center justify-between mb-6">
      <h1 class="text-2xl font-bold text-slate-800">文章列表</h1>
      <span class="text-sm text-slate-500">共 {{ articles?.length || 0 }} 篇</span>
    </div>
    
    <div v-if="pending" class="text-center py-16">
      <div class="inline-flex items-center gap-2 text-slate-400">
        <span class="w-5 h-5 border-2 border-slate-300 border-t-blue-500 rounded-full animate-spin"></span>
        <span>加载中...</span>
      </div>
    </div>
    
    <div v-else-if="error" class="text-center py-16 bg-white rounded-lg border border-slate-200">
      <p class="text-red-500 mb-3">加载失败</p>
      <UButton @click="refresh" color="blue" variant="soft" size="sm">重试</UButton>
    </div>
    
    <div v-else-if="articles.length === 0" class="text-center py-16 bg-white rounded-lg border border-slate-200">
      <div class="text-5xl mb-4">📝</div>
      <p class="text-slate-500 mb-4">还没有文章，开始创作吧</p>
      <UButton to="/articles/new" color="blue">创建第一篇文章</UButton>
    </div>
    
    <div v-else class="space-y-3">
      <article
        v-for="article in articles"
        :key="article.id"
        class="bg-white rounded-lg border border-slate-200 p-5 hover:border-blue-400 hover:shadow-md transition-all duration-200 group cursor-pointer"
        @click="$router.push(`/articles/${article.id}`)"
      >
        <div class="flex items-start justify-between gap-4">
          <div class="flex-1 min-w-0">
            <h2 class="text-lg font-semibold text-slate-800 group-hover:text-blue-600 transition-colors truncate">
              {{ article.title }}
            </h2>
            <p class="text-slate-500 text-sm mt-2 line-clamp-2 leading-relaxed">{{ article.content }}</p>
            <div class="flex items-center gap-2 mt-3 text-xs">
              <span class="text-slate-400">{{ formatDate(article.createdAt) }}</span>
              <span v-if="article.updatedAt !== article.createdAt" class="inline-flex items-center px-2 py-0.5 rounded-full text-amber-700 bg-amber-100 border border-amber-200">
                已编辑
              </span>
            </div>
          </div>
          <div class="flex items-center gap-1 opacity-0 group-hover:opacity-100 transition-opacity" @click.stop>
            <UButton
              :to="`/articles/${article.id}/edit`"
              icon="i-heroicons-pencil-square"
              color="blue"
              variant="soft"
              size="sm"
              title="编辑"
              class="shadow-sm"
            />
            <UButton
              @click="deleteArticle(article.id)"
              icon="i-heroicons-trash"
              color="red"
              variant="soft"
              size="sm"
              title="删除"
              class="shadow-sm"
            />
          </div>
        </div>
      </article>
    </div>
  </div>
</template>

<script setup lang="ts">
interface Article {
  id: number
  title: string
  content: string
  createdAt: string
  updatedAt: string
}

const { data: articles, pending, error, refresh } = await useFetch<Article[]>('/api/articles')

function formatDate(date: string) {
  return new Date(date).toLocaleString('zh-CN')
}

async function deleteArticle(id: number) {
  if (!confirm('确定要删除这篇文章吗？')) return
  
  try {
    await $fetch(`/api/articles/${id}`, { method: 'DELETE' })
    await refresh()
  } catch (err) {
    alert('删除失败')
  }
}
</script>
