<template>
  <div class="Jcommon-layout" style="flex-direction: column">
    <el-tabs
      v-show="tabsShow"
      v-model="activeName"
      style="padding-left: 15px; padding-right: 15px; background-color: white"
    >
      <el-tab-pane label="待办任务" name="todoList" />
      <el-tab-pane label="已办任务" name="dongList" />
    </el-tabs>
    <div style="display:flex;flex:1;overflow: hidden">
      <todoList v-if="activeName == 'todoList'" ref="todoList" @hideTab="hideTab" @showTab="showTab" />
      <dongList v-if="activeName == 'dongList'" ref="dongList" @hideTab="hideTab" @showTab="showTab" />
    </div>
  </div>
</template>

<script>
import todoList from './todo/index.vue'
import dongList from './done/index.vue'
export default {
  components: { todoList, dongList },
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
