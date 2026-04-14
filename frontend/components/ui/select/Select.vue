<script setup lang="ts">
import { SelectRoot } from 'radix-vue'

const model = defineModel<string | undefined>({ required: false })
</script>

<template>
  <SelectRoot
    :model-value="model"
    @update:model-value="model = $event"
  >
    <slot />
  </SelectRoot>
</template>
