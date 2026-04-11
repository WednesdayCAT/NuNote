<template>
  <div>
    <div class="mb-6">
      <UButton to="/" variant="ghost" icon="i-heroicons-arrow-left" color="gray" size="sm">
        返回列表
      </UButton>
    </div>
    
    <div class="bg-white rounded-lg border border-slate-200">
      <div class="px-6 py-4 border-b border-slate-100">
        <h1 class="text-xl font-bold text-slate-800">新建文章</h1>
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
            保存文章
          </UButton>
          <UButton to="/" variant="soft" color="gray" size="md" icon="i-heroicons-x-mark">取消</UButton>
        </div>
      </form>
    </div>
  </div>
</template>

<script setup lang="ts">
const router = useRouter()

const form = ref({
  title: '',
  content: ''
})

const submitting = ref(false)

async function submit() {
  submitting.value = true
  
  try {
    await $fetch('/api/articles', {
      method: 'POST',
      body: form.value
    })
    router.push('/')
  } catch (err) {
    alert('保存失败')
  } finally {
    submitting.value = false
  }
}
</script>
