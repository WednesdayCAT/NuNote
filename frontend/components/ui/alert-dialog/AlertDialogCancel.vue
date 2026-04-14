<script setup lang="ts">
import { cn } from '~/lib/utils'
import {
  AlertDialogCancel,
  type AlertDialogCancelProps,
} from 'radix-vue'
import { computed, type HTMLAttributes } from 'vue'

const props = defineProps<
  AlertDialogCancelProps & { class?: HTMLAttributes['class'] }
>()
const delegated = computed(() => {
  const { class: _c, ...rest } = props
  return rest
})
</script>

<template>
  <AlertDialogCancel
    v-bind="delegated"
    :class="
      cn(
        'mt-2 inline-flex h-10 items-center justify-center rounded-md border border-input bg-background px-4 py-2 text-sm font-medium ring-offset-background transition-colors hover:bg-accent hover:text-accent-foreground focus-visible:outline-none focus-visible:ring-2 focus-visible:ring-ring focus-visible:ring-offset-2 disabled:pointer-events-none disabled:opacity-50 sm:mt-0',
        props.class,
      )
    "
  >
    <slot />
  </AlertDialogCancel>
</template>
