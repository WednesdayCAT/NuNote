<template>
  <div class="bg-white rounded-lg border">
    <Table>
      <TableHeader>
        <TableRow>
          <TableHead class="w-12">
            <Checkbox :checked="isAllSelected" @update:checked="toggleSelectAll" />
          </TableHead>
          <TableHead>ID</TableHead>
          <TableHead>用户名</TableHead>
          <TableHead>手机号</TableHead>
          <TableHead>状态</TableHead>
          <TableHead>创建时间</TableHead>
          <TableHead class="text-right">操作</TableHead>
        </TableRow>
      </TableHeader>
      <TableBody>
        <TableRow v-for="user in users" :key="user.id">
          <TableCell>
            <Checkbox :checked="selectedIds.includes(user.id)" @update:checked="(val: boolean) => toggleSelect(user.id, val)" />
          </TableCell>
          <TableCell>{{ user.id }}</TableCell>
          <TableCell>{{ user.username }}</TableCell>
          <TableCell>{{ user.phone }}</TableCell>
          <TableCell>
            <Switch
              :checked="user.status === 1"
              @update:checked="(val: boolean) => $emit('toggleStatus', user, val)"
            />
            <Badge :variant="user.status === 1 ? 'default' : 'secondary'" class="ml-2">
              {{ user.status === 1 ? '启用' : '禁用' }}
            </Badge>
          </TableCell>
          <TableCell>{{ formatTime(user.createTime) }}</TableCell>
          <TableCell class="text-right space-x-2">
            <Button variant="outline" size="sm" @click="$emit('edit', user)">编辑</Button>
            <Button variant="destructive" size="sm" @click="$emit('delete', user)">删除</Button>
          </TableCell>
        </TableRow>
        <TableRow v-if="users.length === 0">
          <TableCell :colspan="7" class="text-center text-muted-foreground py-8">暂无数据</TableCell>
        </TableRow>
      </TableBody>
    </Table>

    <!-- 分页 -->
    <div class="flex items-center justify-between px-4 py-3 border-t">
      <span class="text-sm text-muted-foreground">共 {{ total }} 条</span>
      <div class="flex items-center gap-2">
        <Button variant="outline" size="sm" :disabled="page <= 1" @click="$emit('pageChange', page - 1)">上一页</Button>
        <span class="text-sm">{{ page }} / {{ totalPages }}</span>
        <Button variant="outline" size="sm" :disabled="page >= totalPages" @click="$emit('pageChange', page + 1)">下一页</Button>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { computed } from 'vue'

interface User {
  id: number
  username: string
  phone: string
  status: number
  createTime: string
}

const props = defineProps<{
  users: User[]
  total: number
  page: number
  pageSize: number
  selectedIds: number[]
}>()

const emit = defineEmits<{
  edit: [user: User]
  delete: [user: User]
  toggleStatus: [user: User, val: boolean]
  pageChange: [page: number]
  'update:selectedIds': [ids: number[]]
}>()

const totalPages = computed(() => Math.max(1, Math.ceil(props.total / props.pageSize)))

const isAllSelected = computed(() => {
  return props.users.length > 0 && props.users.every(u => props.selectedIds.includes(u.id))
})

const toggleSelectAll = (checked: boolean) => {
  if (checked) {
    const allIds = props.users.map(u => u.id)
    const merged = [...new Set([...props.selectedIds, ...allIds])]
    emit('update:selectedIds', merged)
  } else {
    const currentPageIds = props.users.map(u => u.id)
    emit('update:selectedIds', props.selectedIds.filter(id => !currentPageIds.includes(id)))
  }
}

const toggleSelect = (id: number, checked: boolean) => {
  if (checked) {
    emit('update:selectedIds', [...props.selectedIds, id])
  } else {
    emit('update:selectedIds', props.selectedIds.filter(i => i !== id))
  }
}

const formatTime = (time: string) => {
  if (!time) return ''
  return time.replace('T', ' ').substring(0, 19)
}
</script>
