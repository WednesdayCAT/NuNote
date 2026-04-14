<template>
  <div class="flex flex-wrap items-center gap-3 mb-4">
    <Input v-model="filters.username" placeholder="用户名" class="w-40" />
    <Input v-model="filters.phone" placeholder="手机号" class="w-40" />
    <Select v-model="filters.status">
      <SelectTrigger class="w-32">
        <SelectValue placeholder="状态" />
      </SelectTrigger>
      <SelectContent>
        <SelectItem value="all">全部</SelectItem>
        <SelectItem value="1">启用</SelectItem>
        <SelectItem value="0">禁用</SelectItem>
      </SelectContent>
    </Select>
    <Button @click="$emit('search')">搜索</Button>
    <Button variant="outline" @click="handleReset">重置</Button>
    <Button variant="outline" @click="$emit('add')">新增用户</Button>
    <Button variant="destructive" :disabled="!hasSelection" @click="$emit('batchDelete')">批量删除</Button>
  </div>
</template>

<script setup lang="ts">
const props = defineProps<{
  filters: {
    username: string
    phone: string
    status: string
  }
  hasSelection: boolean
}>()

const emit = defineEmits<{
  search: []
  add: []
  batchDelete: []
  reset: []
}>()

const handleReset = () => {
  props.filters.username = ''
  props.filters.phone = ''
  props.filters.status = 'all'
  emit('reset')
}
</script>
