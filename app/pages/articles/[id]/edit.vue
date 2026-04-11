<template>
  <div>
    <div class="mb-6">
      <UButton :to="`/articles/${route.params.id}`" variant="ghost" icon="i-heroicons-arrow-left" color="gray" size="sm">
        返回文章
      </UButton>
    </div>
    
    <div v-if="pending" class="text-center py-16">
      <div class="inline-flex items-center gap-2 text-slate-400">
        <span class="w-5 h-5 border-2 border-slate-300 border-t-blue-500 rounded-full animate-spin"></span>
        <span>加载中...</span>
      </div>
    </div>
    
    <div v-else-if="error" class="text-center py-16 bg-white rounded-lg border border-slate-200">
      <p class="text-red-500 mb-3">文章不存在</p>
      <UButton to="/" color="blue" variant="soft" size="sm">返回列表</UButton>
    </div>
    
    <div v-else class="bg-white rounded-lg border border-slate-200">
      <div class="px-6 py-4 border-b border-slate-100">
        <h1 class="text-xl font-bold text-slate-800">编辑文章</h1>
      </div>
      
      <form @submit.prevent="submit" class="p-6 space-y-5">
        <div>
          <label class="block text-sm font-medium text-slate-700 mb-2">
            标题 <span class="text-red-500">*</span>
          </label>
          <UInput 
            v-model="form.title" 
            placeholder="请输入文章标题"
            color="blue"
            variant="outline"
            size="lg"
          />
        </div>
        
        <div>
          <label class="block text-sm font-medium text-slate-700 mb-2">
            内容 <span class="text-red-500">*</span>
          </label>
          <UTextarea 
            v-model="form.content" 
            placeholder="请输入文章内容..."
            color="blue"
            variant="outline"
            :rows="14"
            class="w-full"
          />
        </div>
        
        <div class="flex items-center gap-3 pt-4 border-t border-slate-100">
          <UButton
            type="submit"
            :loading="submitting"
            icon="i-heroicons-check-circle"
            color="blue"
            variant="solid"
            size="md"
            class="shadow-sm"
          >
            保存修改
          </UButton>
          <UButton :to="`/articles/${route.params.id}`" variant="soft" color="gray" size="md" icon="i-heroicons-x-mark">取消</UButton>
        </div>
      </form>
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

const route = useRoute()
const router = useRouter()

const { data: article, pending, error } = await useFetch<Article>(`/api/articles/${route.params.id}`)

const form = ref({
  title: '',
  content: ''
})

watchEffect(() => {
  if (article.value) {
    form.value.title = article.value.title
    form.value.content = article.value.content
  }
})

const submitting = ref(false)

async function submit() {
  submitting.value = true
  
  try {
    await $fetch(`/api/articles/${route.params.id}`, {
      method: 'PUT',
      body: form.value
    })
    router.push(`/articles/${route.params.id}`)
  } catch (err) {
    alert('保存失败')
  } finally {
    submitting.value = false
  }
}
</script>
