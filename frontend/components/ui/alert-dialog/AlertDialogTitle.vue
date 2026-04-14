<script setup lang="ts">
import { cn } from '~/lib/utils'
import {
  AlertDialogTitle,
  type AlertDialogTitleProps,
} from 'radix-vue'
import { computed, type HTMLAttributes } from 'vue'

const props = defineProps<
  AlertDialogTitleProps & { class?: HTMLAttributes['class'] }
>()
const delegated = computed(() => {
  const { class: _c, ...rest } = props
  return rest
})
</script>

<template>
  <AlertDialogTitle
    v-bind="delegated"
    :class="cn('text-lg font-semibold', props.class)"
  >
    <slot />
  </AlertDialogTitle>
</template>
