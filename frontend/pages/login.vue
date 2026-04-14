<script setup lang="ts">
import type { LoginResponse } from '~/types/api'

definePageMeta({ layout: false })

const auth = useAuthStore()
const username = ref('')
const password = ref('')
const loading = ref(false)
const errorMsg = ref('')

const usernameError = computed(() => {
  if (!username.value.trim()) return '账号不能为空'
  return ''
})

const passwordError = computed(() => {
  if (!password.value) return '密码不能为空'
  if (password.value.length < 6 || password.value.length > 16)
    return '密码长度为6-16位'
  return ''
})

const canSubmit = computed(
  () => !usernameError.value && !passwordError.value,
)

async function onSubmit() {
  errorMsg.value = ''
  if (!canSubmit.value) {
    errorMsg.value = usernameError.value || passwordError.value
    return
  }
  loading.value = true
  try {
    const data = await apiFetch<LoginResponse>('/user/login', {
      method: 'POST',
      body: {
        username: username.value.trim(),
        password: password.value,
      },
    })
    auth.setAuth(data.token, data.user)
    await navigateTo('/users')
  } catch (e: unknown) {
    errorMsg.value = e instanceof Error ? e.message : '登录失败'
  } finally {
    loading.value = false
  }
}
</script>

<template>
  <div
    class="flex min-h-screen items-center justify-center bg-muted/40 px-4"
  >
    <UiCard class="w-full max-w-md shadow-md">
      <UiCardHeader>
        <UiCardTitle>用户管理系统</UiCardTitle>
      </UiCardHeader>
      <UiCardContent>
        <form class="space-y-4" @submit.prevent="onSubmit">
          <div class="space-y-2">
            <UiLabel for="username">账号</UiLabel>
            <UiInput
              id="username"
              v-model="username"
              type="text"
              autocomplete="username"
              placeholder="请输入用户名"
            />
            <p v-if="usernameError" class="text-sm text-destructive">
              {{ usernameError }}
            </p>
          </div>
          <div class="space-y-2">
            <UiLabel for="password">密码</UiLabel>
            <UiInput
              id="password"
              v-model="password"
              type="password"
              autocomplete="current-password"
              placeholder="请输入密码"
            />
            <p v-if="passwordError" class="text-sm text-destructive">
              {{ passwordError }}
            </p>
          </div>
          <p v-if="errorMsg" class="text-sm text-destructive">{{ errorMsg }}</p>
          <UiButton type="submit" class="w-full" :disabled="loading">
            {{ loading ? '登录中…' : '登录' }}
          </UiButton>
          <p class="text-center text-xs text-muted-foreground">
            默认管理员：admin / 123456
          </p>
        </form>
      </UiCardContent>
    </UiCard>
  </div>
</template>
