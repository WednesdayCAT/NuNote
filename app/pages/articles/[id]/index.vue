<template>
  <div>
    <div class="mb-6">
      <UButton to="/" variant="ghost" icon="i-heroicons-arrow-left" color="gray" size="sm">
        返回列表
      </UButton>
    </div>
    
    <div v-if="pending" class="text-center py-16">
      <div class="inline-flex items-center gap-2 text-slate-400">
        <span class="w-5 h-5 border-2 border-slate-300 border-t-blue-500 rounded-full animate-spin"></span>
        <span>加载中...</span>
      </div>
    </div>
    
    <div v-else-if="error" class="text-center py-16 bg-white rounded-lg border border-slate-200">
      <p class="text-red-500 mb-3">文章不存在或加载失败</p>
      <UButton to="/" color="blue" variant="soft" size="sm">返回列表</UButton>
    </div>
    
    <article v-else class="bg-white rounded-lg border border-slate-200">
      <div class="px-6 py-5 border-b border-slate-100">
        <h1 class="text-2xl font-bold text-slate-800 leading-tight">{{ article?.title }}</h1>
        <div class="flex items-center gap-2 mt-3 text-sm text-slate-400">
          <span>{{ formatDate(article?.createdAt || '') }}</span>
          <span v-if="article?.updatedAt !== article?.createdAt" class="text-slate-300">·</span>
          <span v-if="article?.updatedAt !== article?.createdAt" class="text-amber-600 bg-amber-50 px-2 py-0.5 rounded text-xs">已编辑</span>
        </div>
      </div>
      
      <div class="px-6 py-6">
        <div class="prose prose-slate max-w-none whitespace-pre-wrap text-slate-700 leading-relaxed">
          {{ article?.content }}
        </div>
      </div>
      
      <div class="px-6 py-4 bg-slate-50 border-t border-slate-100 rounded-b-lg">
        <div class="flex items-center gap-3">
          <UButton
            :to="`/articles/${article?.id}/edit`"
            icon="i-heroicons-pencil-square"
            color="blue"
            variant="solid"
            size="sm"
            class="shadow-sm"
          >
            编辑文章
          </UButton>
          <UButton
            @click="deleteArticle"
            icon="i-heroicons-trash"
            color="red"
            variant="soft"
            size="sm"
          >
            删除文章
          </UButton>
        </div>
      </div>
    </article>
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

const route = useRoute()
const router = useRouter()

const { data: article, pending, error } = await useFetch<Article>(`/api/articles/${route.params.id}`)

function formatDate(date: string) {
  return new Date(date).toLocaleString('zh-CN')
}

async function deleteArticle() {
  if (!confirm('确定要删除这篇文章吗？')) return
  
  try {
    await $fetch(`/api/articles/${route.params.id}`, { method: 'DELETE' })
    router.push('/')
  } catch (err) {
    alert('删除失败')
  }
}
</script>
