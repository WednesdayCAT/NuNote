<template>
  <div class="min-h-screen flex items-center justify-center bg-gray-50">
    <Card class="w-[400px]">
      <CardHeader class="space-y-1">
        <CardTitle class="text-2xl text-center">用户管理系统</CardTitle>
        <CardDescription class="text-center">请输入账号密码登录</CardDescription>
      </CardHeader>
      <CardContent>
        <form @submit.prevent="handleLogin" class="space-y-4">
          <div class="space-y-2">
            <Label for="username">用户名</Label>
            <Input
              id="username"
              v-model="form.username"
              placeholder="请输入用户名"
              @keyup.enter="handleLogin"
            />
            <p v-if="errors.username" class="text-sm text-destructive">{{ errors.username }}</p>
          </div>
          <div class="space-y-2">
            <Label for="password">密码</Label>
            <Input
              id="password"
              v-model="form.password"
              type="password"
              placeholder="请输入密码"
              @keyup.enter="handleLogin"
            />
            <p v-if="errors.password" class="text-sm text-destructive">{{ errors.password }}</p>
          </div>
          <p v-if="loginError" class="text-sm text-destructive text-center">{{ loginError }}</p>
          <Button type="submit" class="w-full" :disabled="loading">
            {{ loading ? '登录中...' : '登 录' }}
          </Button>
        </form>
      </CardContent>
    </Card>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'
import { useAuthStore } from '~/stores/auth'

definePageMeta({
  layout: false,
})

const router = useRouter()
const authStore = useAuthStore()

const form = reactive({
  username: '',
  password: '',
})

const errors = reactive({
  username: '',
  password: '',
})

const loginError = ref('')
const loading = ref(false)

const validate = (): boolean => {
  let valid = true
  errors.username = ''
  errors.password = ''

  if (!form.username.trim()) {
    errors.username = '请输入用户名'
    valid = false
  }

  if (!form.password) {
    errors.password = '请输入密码'
    valid = false
  } else if (form.password.length < 6 || form.password.length > 16) {
    errors.password = '密码长度必须在6-16位之间'
    valid = false
  }

  return valid
}

const handleLogin = async () => {
  loginError.value = ''
  if (!validate()) return

  loading.value = true
  try {
    await authStore.login(form.username.trim(), form.password)
    router.push('/')
  } catch (error: any) {
    loginError.value = error.message || '登录失败，请重试'
  } finally {
    loading.value = false
  }
}
</script>
