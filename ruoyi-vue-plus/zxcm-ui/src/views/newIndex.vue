<template>
  <div>
    <Todo ref="Todo" />
  </div>
</template>

<script>
// 导入待办组件
import Todo from './dashboard/todo'

export default {
  name: 'Dashboard',
  components: {
    Todo
  },
  data() {
    return {
    }
  },
  mounted() {
  },
  methods: {
  }
}

</script>

<style scoped lang="scss">

</style>
