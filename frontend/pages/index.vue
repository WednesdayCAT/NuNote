<template>
  <div>
    <h2 class="text-2xl font-bold mb-4">用户管理</h2>

    <!-- 筛选栏 -->
    <UserFilterBar
      :filters="filters"
      :has-selection="selectedIds.length > 0"
      @search="fetchUsers"
      @reset="handleReset"
      @add="openAddDialog"
      @batch-delete="confirmBatchDelete"
    />

    <!-- 用户表格 -->
    <UserTable
      :users="users"
      :total="total"
      :page="page"
      :page-size="pageSize"
      v-model:selected-ids="selectedIds"
      @edit="openEditDialog"
      @delete="confirmDelete"
      @toggle-status="handleToggleStatus"
      @page-change="handlePageChange"
    />

    <!-- 新增/编辑弹窗 -->
    <UserFormDialog
      v-model:open="dialogOpen"
      :edit-data="editData"
      @submit="handleFormSubmit"
    />

    <!-- 删除确认弹窗 -->
    <AlertDialog :open="deleteDialogOpen" @update:open="deleteDialogOpen = $event">
      <AlertDialogContent>
        <AlertDialogHeader>
          <AlertDialogTitle>确认删除</AlertDialogTitle>
          <AlertDialogDescription>{{ deleteMessage }}</AlertDialogDescription>
        </AlertDialogHeader>
        <AlertDialogFooter>
          <AlertDialogCancel>取消</AlertDialogCancel>
          <AlertDialogAction @click="handleDeleteConfirm">确认删除</AlertDialogAction>
        </AlertDialogFooter>
      </AlertDialogContent>
    </AlertDialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { useApi } from '~/composables/useApi'

const api = useApi()

// 列表数据
const users = ref<any[]>([])
const total = ref(0)
const page = ref(1)
const pageSize = ref(10)
const selectedIds = ref<number[]>([])

// 筛选条件
const filters = reactive({
  username: '',
  phone: '',
  status: 'all',
})

// 弹窗
const dialogOpen = ref(false)
const editData = ref<any>(null)
const deleteDialogOpen = ref(false)
const deleteMessage = ref('')
const deleteAction = ref<(() => Promise<void>) | null>(null)

// 获取用户列表
const fetchUsers = async () => {
  try {
    const params: Record<string, any> = {
      page: page.value,
      pageSize: pageSize.value,
    }
    if (filters.username) params.username = filters.username
    if (filters.phone) params.phone = filters.phone
    if (filters.status !== 'all') params.status = parseInt(filters.status)

    const data = await api.get('/api/user/list', params)
    users.value = data.records || []
    total.value = data.total || 0
  } catch (error: any) {
    console.error('获取用户列表失败:', error)
  }
}

// 重置筛选
const handleReset = () => {
  page.value = 1
  fetchUsers()
}

// 翻页
const handlePageChange = (newPage: number) => {
  page.value = newPage
  fetchUsers()
}

// 新增弹窗
const openAddDialog = () => {
  editData.value = null
  dialogOpen.value = true
}

// 编辑弹窗
const openEditDialog = (user: any) => {
  editData.value = { ...user }
  dialogOpen.value = true
}

// 表单提交（新增/编辑）
const handleFormSubmit = async (data: any) => {
  try {
    if (data.id) {
      await api.put('/api/user/update', data)
    } else {
      await api.post('/api/user/add', data)
    }
    dialogOpen.value = false
    fetchUsers()
  } catch (error: any) {
    alert(error.message || '操作失败')
  }
}

// 单条删除确认
const confirmDelete = (user: any) => {
  deleteMessage.value = `确定要删除用户「${user.username}」吗？此操作不可恢复。`
  deleteAction.value = async () => {
    await api.del(`/api/user/delete/${user.id}`)
    fetchUsers()
  }
  deleteDialogOpen.value = true
}

// 批量删除确认
const confirmBatchDelete = () => {
  deleteMessage.value = `确定要删除选中的 ${selectedIds.value.length} 个用户吗？此操作不可恢复。`
  deleteAction.value = async () => {
    await api.post('/api/user/deleteBatch', { ids: selectedIds.value })
    selectedIds.value = []
    fetchUsers()
  }
  deleteDialogOpen.value = true
}

// 确认删除
const handleDeleteConfirm = async () => {
  try {
    if (deleteAction.value) {
      await deleteAction.value()
    }
  } catch (error: any) {
    alert(error.message || '删除失败')
  } finally {
    deleteDialogOpen.value = false
  }
}

// 状态切换
const handleToggleStatus = async (user: any, val: boolean) => {
  try {
    await api.put('/api/user/update', {
      id: user.id,
      username: user.username,
      phone: user.phone,
      status: val ? 1 : 0,
    })
    fetchUsers()
  } catch (error: any) {
    alert(error.message || '状态切换失败')
  }
}

onMounted(() => {
  fetchUsers()
})
</script>
