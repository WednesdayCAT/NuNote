<template>
  <Dialog :open="open" @update:open="$emit('update:open', $event)">
    <DialogContent class="sm:max-w-[425px]">
      <DialogHeader>
        <DialogTitle>{{ isEdit ? '编辑用户' : '新增用户' }}</DialogTitle>
        <DialogDescription>
          {{ isEdit ? '修改用户信息' : '填写用户信息创建新用户' }}
        </DialogDescription>
      </DialogHeader>
      <form @submit.prevent="handleSubmit" class="space-y-4 py-4">
        <div class="space-y-2">
          <Label for="form-username">用户名</Label>
          <Input id="form-username" v-model="form.username" placeholder="请输入用户名" />
          <p v-if="errors.username" class="text-sm text-destructive">{{ errors.username }}</p>
        </div>
        <div class="space-y-2">
          <Label for="form-password">密码{{ isEdit ? '（留空不修改）' : '' }}</Label>
          <Input id="form-password" v-model="form.password" type="password" :placeholder="isEdit ? '留空则不修改密码' : '请输入密码'" />
          <p v-if="errors.password" class="text-sm text-destructive">{{ errors.password }}</p>
        </div>
        <div class="space-y-2">
          <Label for="form-phone">手机号</Label>
          <Input id="form-phone" v-model="form.phone" placeholder="请输入手机号" />
          <p v-if="errors.phone" class="text-sm text-destructive">{{ errors.phone }}</p>
        </div>
        <div class="space-y-2">
          <Label>状态</Label>
          <Select v-model="form.status">
            <SelectTrigger>
              <SelectValue placeholder="请选择状态" />
            </SelectTrigger>
            <SelectContent>
              <SelectItem value="1">启用</SelectItem>
              <SelectItem value="0">禁用</SelectItem>
            </SelectContent>
          </Select>
          <p v-if="errors.status" class="text-sm text-destructive">{{ errors.status }}</p>
        </div>
        <DialogFooter>
          <Button type="button" variant="outline" @click="$emit('update:open', false)">取消</Button>
          <Button type="submit" :disabled="submitting">{{ submitting ? '提交中...' : '确定' }}</Button>
        </DialogFooter>
      </form>
    </DialogContent>
  </Dialog>
</template>

<script setup lang="ts">
import { ref, reactive, watch, computed } from 'vue'

interface UserForm {
  id?: number
  username: string
  password: string
  phone: string
  status: string
}

const props = defineProps<{
  open: boolean
  editData?: {
    id: number
    username: string
    phone: string
    status: number
  } | null
}>()

const emit = defineEmits<{
  'update:open': [val: boolean]
  submit: [data: any]
}>()

const isEdit = computed(() => !!props.editData)
const submitting = ref(false)

const form = reactive<UserForm>({
  username: '',
  password: '',
  phone: '',
  status: '1',
})

const errors = reactive({
  username: '',
  password: '',
  phone: '',
  status: '',
})

// 当 editData 变化时回显数据
watch(() => props.editData, (val) => {
  if (val) {
    form.username = val.username || ''
    form.password = ''
    form.phone = val.phone || ''
    form.status = String(val.status ?? '1')
  } else {
    form.username = ''
    form.password = ''
    form.phone = ''
    form.status = '1'
  }
}, { immediate: true })

// 打开弹窗时重置 errors
watch(() => props.open, (val) => {
  if (val) {
    errors.username = ''
    errors.password = ''
    errors.phone = ''
    errors.status = ''
  }
})

const validate = (): boolean => {
  let valid = true
  errors.username = ''
  errors.password = ''
  errors.phone = ''
  errors.status = ''

  if (!form.username.trim()) {
    errors.username = '请输入用户名'
    valid = false
  }

  // 新增时密码必填，编辑时可选
  if (!isEdit.value) {
    if (!form.password) {
      errors.password = '请输入密码'
      valid = false
    } else if (form.password.length < 6 || form.password.length > 16) {
      errors.password = '密码长度必须在6-16位之间'
      valid = false
    }
  } else if (form.password && (form.password.length < 6 || form.password.length > 16)) {
    errors.password = '密码长度必须在6-16位之间'
    valid = false
  }

  if (!form.phone.trim()) {
    errors.phone = '请输入手机号'
    valid = false
  } else if (!/^1[3-9]\d{9}$/.test(form.phone.trim())) {
    errors.phone = '手机号格式不正确'
    valid = false
  }

  if (!form.status) {
    errors.status = '请选择状态'
    valid = false
  }

  return valid
}

const handleSubmit = async () => {
  if (!validate()) return

  submitting.value = true
  try {
    const data: any = {
      username: form.username.trim(),
      phone: form.phone.trim(),
      status: parseInt(form.status),
    }
    if (form.password) {
      data.password = form.password
    }
    if (isEdit.value && props.editData) {
      data.id = props.editData.id
    }
    emit('submit', data)
  } finally {
    submitting.value = false
  }
}
</script>
