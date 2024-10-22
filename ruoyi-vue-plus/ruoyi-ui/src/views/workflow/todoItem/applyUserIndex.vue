<template>
  <div class="Jcommon-layout" style="flex-direction: column">
    <el-tabs
      v-show="tabsShow"
      v-model="activeName"
      style="padding-left: 15px; padding-right: 15px; background-color: white"
    >
      <el-tab-pane label="待修订" name="todoList" />
      <el-tab-pane label="已修订" name="doneList" />
    </el-tabs>
    <div style="display:flex;flex:1;overflow: hidden">
      <todoList v-if="activeName == 'todoList'" ref="todoList" @hideTab="hideTab" @showTab="showTab" />
      <doneList v-if="activeName == 'doneList'" ref="doneList" @hideTab="hideTab" @showTab="showTab" />
    </div>
  </div>
</template>

<script>
import todoList from './todo/applyUserTodo.vue'
import doneList from './done/applyUserDone.vue'
export default {
  components: { todoList, doneList },
  data() {
    return {
      activeName: 'todoList',
      tabsShow: true
    }
  },
  created() {
    this.tabsCode()
  },
  mounted() {
    this.tabsCode()
  },
  methods: {
    // 获取当前点击下标
    tabsCode() {
      // 比较结果activeName的值
      if (this.$route.query.activeName != null) {
        this.activeName = this.$route.query.activeName
      }
    },
    hideTab() {
      this.tabsShow = false
    },
    showTab() {
      this.tabsShow = true
    }
  }
}
</script>
