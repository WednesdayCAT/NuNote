<script setup lang="ts">
import type { PageResult, UserDetail, UserListItem } from '~/types/api'
import { Plus, Search, Trash2 } from 'lucide-vue-next'

const phoneRe = /^1[3-9]\d{9}$/

const page = reactive({ current: 1, size: 10 })
const filters = reactive({
  username: '',
  phone: '',
  status: 'all' as 'all' | '0' | '1',
})

const querySignature = computed(() =>
  JSON.stringify({ ...filters, ...page }),
)

const { data: listPage, pending, refresh } = await useAsyncData(
  'user-list',
  () =>
    apiFetch<PageResult<UserListItem>>('/user/list', {
      method: 'GET',
      query: {
        current: page.current,
        size: page.size,
        ...(filters.username.trim()
          ? { username: filters.username.trim() }
          : {}),
        ...(filters.phone.trim() ? { phone: filters.phone.trim() } : {}),
        ...(filters.status !== 'all' ? { status: Number(filters.status) } : {}),
      },
    }),
  { server: false, watch: [querySignature] },
)

const records = computed(() => listPage.value?.records ?? [])
const total = computed(() => listPage.value?.total ?? 0)
const totalPages = computed(() =>
  Math.max(1, Math.ceil(total.value / page.size)),
)

const selectedIds = ref<number[]>([])

watch(records, () => {
  selectedIds.value = selectedIds.value.filter((id) =>
    records.value.some((r) => r.id === id),
  )
})

function toggleRow(id: number, on: boolean) {
  if (on) {
    if (!selectedIds.value.includes(id)) selectedIds.value.push(id)
  } else {
    selectedIds.value = selectedIds.value.filter((x) => x !== id)
  }
}

const headerCheckboxState = computed<boolean | 'indeterminate'>(() => {
  if (records.value.length === 0) return false
  const onPage = records.value.filter((r) => selectedIds.value.includes(r.id))
  if (onPage.length === 0) return false
  if (onPage.length === records.value.length) return true
  return 'indeterminate'
})

function onHeaderCheck(v: boolean | 'indeterminate') {
  if (v === true)
    selectedIds.value = records.value.map((r) => r.id)
  else selectedIds.value = []
}

function onSearch() {
  page.current = 1
  refresh()
}

function goPage(p: number) {
  const next = Math.min(Math.max(1, p), totalPages.value)
  if (next !== page.current) {
    page.current = next
    refresh()
  }
}

const formOpen = ref(false)
const formMode = ref<'add' | 'edit'>('add')
const form = reactive({
  id: 0,
  username: '',
  password: '',
  phone: '',
  status: '1' as '0' | '1',
})
const formError = ref('')

function resetForm() {
  form.id = 0
  form.username = ''
  form.password = ''
  form.phone = ''
  form.status = '1'
  formError.value = ''
}

function openAdd() {
  formMode.value = 'add'
  resetForm()
  formOpen.value = true
}

async function openEdit(row: UserListItem) {
  formMode.value = 'edit'
  resetForm()
  formOpen.value = true
  try {
    const detail = await apiFetch<UserDetail>(`/user/detail/${row.id}`, {
      method: 'GET',
    })
    form.id = detail.id
    form.username = detail.username
    form.phone = detail.phone
    form.status = String(detail.status) as '0' | '1'
    form.password = ''
  } catch (e: unknown) {
    formError.value = e instanceof Error ? e.message : '加载失败'
    formOpen.value = false
  }
}

function validateForm(): string {
  if (!form.username.trim()) return '用户名不能为空'
  if (formMode.value === 'add') {
    if (!form.password) return '密码不能为空'
    if (form.password.length < 6 || form.password.length > 16)
      return '密码长度为6-16位'
  } else if (form.password && (form.password.length < 6 || form.password.length > 16)) {
    return '密码长度为6-16位'
  }
  if (!form.phone.trim()) return '手机号不能为空'
  if (!phoneRe.test(form.phone.trim())) return '手机号格式不正确'
  if (form.status !== '0' && form.status !== '1') return '请选择状态'
  return ''
}

const saving = ref(false)

async function submitForm() {
  formError.value = validateForm()
  if (formError.value) return
  saving.value = true
  try {
    if (formMode.value === 'add') {
      await apiFetch('/user/add', {
        method: 'POST',
        body: {
          username: form.username.trim(),
          password: form.password,
          phone: form.phone.trim(),
          status: Number(form.status),
        },
      })
    } else {
      await apiFetch('/user/update', {
        method: 'PUT',
        body: {
          id: form.id,
          username: form.username.trim(),
          phone: form.phone.trim(),
          status: Number(form.status),
          ...(form.password.trim()
            ? { password: form.password.trim() }
            : {}),
        },
      })
    }
    formOpen.value = false
    await refresh()
  } catch (e: unknown) {
    formError.value = e instanceof Error ? e.message : '保存失败'
  } finally {
    saving.value = false
  }
}

async function toggleStatus(row: UserListItem) {
  const next = row.status === 1 ? 0 : 1
  try {
    await apiFetch('/user/update', {
      method: 'PUT',
      body: {
        id: row.id,
        username: row.username,
        phone: row.phone,
        status: next,
      },
    })
    await refresh()
  } catch {
    /* apiFetch 已提示 */
  }
}

const singleDeleteOpen = ref(false)
const deleteTargetId = ref<number | null>(null)

function askDeleteOne(id: number) {
  deleteTargetId.value = id
  singleDeleteOpen.value = true
}

async function confirmDeleteOne() {
  if (deleteTargetId.value == null) return
  const id = deleteTargetId.value
  try {
    await apiFetch(`/user/delete/${id}`, {
      method: 'DELETE',
    })
    singleDeleteOpen.value = false
    deleteTargetId.value = null
    selectedIds.value = selectedIds.value.filter((x) => x !== id)
    await refresh()
  } catch {
    /* handled */
  }
}

const batchDeleteOpen = ref(false)

async function confirmBatchDelete() {
  if (selectedIds.value.length === 0) return
  try {
    await apiFetch('/user/deleteBatch', {
      method: 'POST',
      body: { ids: selectedIds.value },
    })
    batchDeleteOpen.value = false
    selectedIds.value = []
    await refresh()
  } catch {
    /* handled */
  }
}

function formatTime(s: string) {
  if (!s) return '-'
  const d = new Date(s)
  return Number.isNaN(d.getTime()) ? s : d.toLocaleString('zh-CN')
}
</script>

<template>
  <div class="space-y-6">
    <UiCard>
      <UiCardHeader class="flex flex-row items-center justify-between space-y-0 pb-4">
        <UiCardTitle>用户管理</UiCardTitle>
        <UiButton @click="openAdd">
          <Plus class="mr-2 h-4 w-4" />
          新增用户
        </UiButton>
      </UiCardHeader>
      <UiCardContent class="space-y-4">
        <div
          class="flex flex-col gap-3 md:flex-row md:flex-wrap md:items-end"
        >
          <div class="space-y-2 md:w-48">
            <UiLabel>用户名</UiLabel>
            <UiInput v-model="filters.username" placeholder="模糊查询" />
          </div>
          <div class="space-y-2 md:w-48">
            <UiLabel>手机号</UiLabel>
            <UiInput v-model="filters.phone" placeholder="模糊查询" />
          </div>
          <div class="space-y-2 md:w-44">
            <UiLabel>状态</UiLabel>
            <UiSelect v-model="filters.status">
              <UiSelectTrigger>
                <UiSelectValue placeholder="全部" />
              </UiSelectTrigger>
              <UiSelectContent>
                <UiSelectItem value="all">全部</UiSelectItem>
                <UiSelectItem value="1">启用</UiSelectItem>
                <UiSelectItem value="0">禁用</UiSelectItem>
              </UiSelectContent>
            </UiSelect>
          </div>
          <UiButton variant="secondary" @click="onSearch">
            <Search class="mr-2 h-4 w-4" />
            查询
          </UiButton>
          <UiButton
            variant="destructive"
            :disabled="selectedIds.length === 0"
            @click="batchDeleteOpen = true"
          >
            <Trash2 class="mr-2 h-4 w-4" />
            批量删除
          </UiButton>
        </div>

        <div class="rounded-md border">
          <UiTable>
            <UiTableHeader>
              <UiTableRow>
                <UiTableHead class="w-12">
                  <UiCheckbox
                    :checked="headerCheckboxState"
                    @update:checked="onHeaderCheck"
                  />
                </UiTableHead>
                <UiTableHead>ID</UiTableHead>
                <UiTableHead>用户名</UiTableHead>
                <UiTableHead>手机号</UiTableHead>
                <UiTableHead>状态</UiTableHead>
                <UiTableHead>创建时间</UiTableHead>
                <UiTableHead class="text-right">操作</UiTableHead>
              </UiTableRow>
            </UiTableHeader>
            <UiTableBody>
              <UiTableRow v-if="pending">
                <UiTableCell colspan="7" class="text-center text-muted-foreground">
                  加载中…
                </UiTableCell>
              </UiTableRow>
              <UiTableRow v-else-if="records.length === 0">
                <UiTableCell colspan="7" class="text-center text-muted-foreground">
                  暂无数据
                </UiTableCell>
              </UiTableRow>
              <UiTableRow v-for="row in records" v-else :key="row.id">
                <UiTableCell>
                  <UiCheckbox
                    :checked="selectedIds.includes(row.id)"
                    @update:checked="(v) => toggleRow(row.id, v === true)"
                  />
                </UiTableCell>
                <UiTableCell>{{ row.id }}</UiTableCell>
                <UiTableCell>{{ row.username }}</UiTableCell>
                <UiTableCell>{{ row.phone }}</UiTableCell>
                <UiTableCell>
                  <UiBadge :variant="row.status === 1 ? 'secondary' : 'destructive'">
                    {{ row.status === 1 ? '启用' : '禁用' }}
                  </UiBadge>
                </UiTableCell>
                <UiTableCell>{{ formatTime(row.createTime) }}</UiTableCell>
                <UiTableCell class="text-right space-x-2">
                  <UiButton size="sm" variant="outline" @click="toggleStatus(row)">
                    {{ row.status === 1 ? '禁用' : '启用' }}
                  </UiButton>
                  <UiButton size="sm" variant="secondary" @click="openEdit(row)">
                    编辑
                  </UiButton>
                  <UiButton size="sm" variant="destructive" @click="askDeleteOne(row.id)">
                    删除
                  </UiButton>
                </UiTableCell>
              </UiTableRow>
            </UiTableBody>
          </UiTable>
        </div>

        <div class="flex flex-col items-center justify-between gap-2 sm:flex-row">
          <p class="text-sm text-muted-foreground">
            共 {{ total }} 条，第 {{ page.current }} / {{ totalPages }} 页
          </p>
          <div class="flex items-center gap-2">
            <UiButton
              variant="outline"
              size="sm"
              :disabled="page.current <= 1"
              @click="goPage(page.current - 1)"
            >
              上一页
            </UiButton>
            <UiButton
              variant="outline"
              size="sm"
              :disabled="page.current >= totalPages"
              @click="goPage(page.current + 1)"
            >
              下一页
            </UiButton>
          </div>
        </div>
      </UiCardContent>
    </UiCard>

    <UiDialog v-model:open="formOpen">
      <UiDialogContent class="sm:max-w-md">
        <UiDialogHeader>
          <UiDialogTitle>
            {{ formMode === 'add' ? '新增用户' : '编辑用户' }}
          </UiDialogTitle>
          <UiDialogDescription>
            请填写用户信息，带 * 为必填项
          </UiDialogDescription>
        </UiDialogHeader>
        <div class="grid gap-4 py-2">
          <div class="space-y-2">
            <UiLabel for="fu-name">用户名 *</UiLabel>
            <UiInput id="fu-name" v-model="form.username" />
          </div>
          <div class="space-y-2">
            <UiLabel for="fu-pwd">
              密码
              {{ formMode === 'add' ? '*' : '（留空不修改）' }}
            </UiLabel>
            <UiInput
              id="fu-pwd"
              v-model="form.password"
              type="password"
              autocomplete="new-password"
            />
          </div>
          <div class="space-y-2">
            <UiLabel for="fu-phone">手机号 *</UiLabel>
            <UiInput id="fu-phone" v-model="form.phone" />
          </div>
          <div class="space-y-2">
            <UiLabel>状态 *</UiLabel>
            <UiSelect v-model="form.status">
              <UiSelectTrigger id="fu-status">
                <UiSelectValue placeholder="选择状态" />
              </UiSelectTrigger>
              <UiSelectContent>
                <UiSelectItem value="1">启用</UiSelectItem>
                <UiSelectItem value="0">禁用</UiSelectItem>
              </UiSelectContent>
            </UiSelect>
          </div>
          <p v-if="formError" class="text-sm text-destructive">{{ formError }}</p>
        </div>
        <UiDialogFooter>
          <UiButton variant="outline" @click="formOpen = false">取消</UiButton>
          <UiButton :disabled="saving" @click="submitForm">
            {{ saving ? '保存中…' : '保存' }}
          </UiButton>
        </UiDialogFooter>
      </UiDialogContent>
    </UiDialog>

    <UiAlertDialog v-model:open="singleDeleteOpen">
      <UiAlertDialogContent>
        <UiAlertDialogHeader>
          <UiAlertDialogTitle>确认删除？</UiAlertDialogTitle>
          <UiAlertDialogDescription>
            删除后不可恢复，是否删除该用户？
          </UiAlertDialogDescription>
        </UiAlertDialogHeader>
        <UiAlertDialogFooter>
          <UiAlertDialogCancel>取消</UiAlertDialogCancel>
          <UiAlertDialogAction as-child>
            <UiButton variant="destructive" @click="confirmDeleteOne">
              删除
            </UiButton>
          </UiAlertDialogAction>
        </UiAlertDialogFooter>
      </UiAlertDialogContent>
    </UiAlertDialog>

    <UiAlertDialog v-model:open="batchDeleteOpen">
      <UiAlertDialogContent>
        <UiAlertDialogHeader>
          <UiAlertDialogTitle>批量删除确认</UiAlertDialogTitle>
          <UiAlertDialogDescription>
            将删除选中的 {{ selectedIds.length }} 个用户，是否继续？
          </UiAlertDialogDescription>
        </UiAlertDialogHeader>
        <UiAlertDialogFooter>
          <UiAlertDialogCancel>取消</UiAlertDialogCancel>
          <UiAlertDialogAction as-child>
            <UiButton variant="destructive" @click="confirmBatchDelete">
              删除
            </UiButton>
          </UiAlertDialogAction>
        </UiAlertDialogFooter>
      </UiAlertDialogContent>
    </UiAlertDialog>
  </div>
</template>
