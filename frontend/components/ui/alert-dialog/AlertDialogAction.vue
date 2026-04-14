<script setup lang="ts">
import { cn } from '~/lib/utils'
import {
  AlertDialogAction,
  type AlertDialogActionProps,
} from 'radix-vue'
import { computed, type HTMLAttributes } from 'vue'

const props = defineProps<
  AlertDialogActionProps & { class?: HTMLAttributes['class'] }
>()
const delegated = computed(() => {
  const { class: _c, ...rest } = props
  return rest
})
</script>

<template>
  <AlertDialogAction v-bind="delegated" :class="cn(props.class)">
    <slot />
  </AlertDialogAction>
</template>
