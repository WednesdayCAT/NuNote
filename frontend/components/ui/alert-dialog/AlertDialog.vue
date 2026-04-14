<script setup lang="ts">
import { AlertDialogRoot } from 'radix-vue'

const open = defineModel<boolean>('open', { default: false })
</script>

<template>
  <AlertDialogRoot :open="open" @update:open="open = $event">
    <slot />
  </AlertDialogRoot>
</template>
