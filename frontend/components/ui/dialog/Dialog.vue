<script setup lang="ts">
import { DialogRoot } from 'radix-vue'

const open = defineModel<boolean>('open', { default: false })
</script>

<template>
  <DialogRoot :open="open" @update:open="open = $event">
    <slot />
  </DialogRoot>
</template>
