<template>
  <div class="Jcommon-layout" style="flex-direction: column">
    <el-tabs
      v-show="tabsShow"
      v-model="activeName"
      style="padding-left: 15px; padding-right: 15px; background-color: white"
    >
      <el-tab-pane label="待办理" name="todo" />
      <el-tab-pane label="已办理" name="done" />
      <el-tab-pane v-if="checkPermi(['contract:fulfilTask:deptTask'])" label="下属的任务" name="deptTask" />
      <el-tab-pane v-if="checkPermi(['contract:fulfilTask:myPlan'])" label="我负责的" name="myPlan" />
      <el-tab-pane v-if="checkPermi(['contract:fulfilTask:deptPlan'])" label="下属负责的" name="deptPlan" />
    </el-tabs>
    <todo v-if="activeName == 'todo'" ref="todo" @hideTab="hideTab" @showTab="showTab" />
    <done v-if="activeName == 'done'" ref="done" @hideTab="hideTab" @showTab="showTab" />
    <deptTask v-if="activeName == 'deptTask'" ref="deptTask" @hideTab="hideTab" @showTab="showTab" />
    <myPlan v-if="activeName == 'myPlan'" ref="myPlan" @hideTab="hideTab" @showTab="showTab" />
    <deptPlan v-if="activeName == 'deptPlan'" ref="deptPlan" @hideTab="hideTab" @showTab="showTab" />
  </div>
</template>

<script>
import todo from './todo.vue'
import done from './done.vue'
import myPlan from './plan/myPlan.vue'
import deptPlan from './plan/deptPlan.vue'
import deptTask from './plan/deptTask.vue'
import { checkPermi } from '@/utils/permission' // 权限判断函数
export default {
  components: { todo, done, myPlan, deptPlan, deptTask},
  data() {
    return {
      activeName: 'todo',
      tabsShow: true
    }
  },
  created() {},
  methods: {
    checkPermi,
    hideTab() {
      this.tabsShow = false
    },
    showTab() {
      this.tabsShow = true
    }
  }
}
</script>
