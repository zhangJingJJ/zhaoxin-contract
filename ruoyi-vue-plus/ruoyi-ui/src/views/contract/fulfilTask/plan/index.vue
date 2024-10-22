<template>
  <div class="Jcommon-layout" style="flex-direction: column">
    <el-tabs
      v-model="activeName"
      style="padding-left: 15px; padding-right: 15px; background-color: white"
    >
      <el-tab-pane label="未完成" name="todo"></el-tab-pane>
      <el-tab-pane label="已完成" name="done"></el-tab-pane>
    </el-tabs>
    <todo v-if="activeName == 'todo'" ref="todo" />
    <done v-if="activeName == 'done'" ref="done" />
  </div>
</template>

<script>
import todo from "./todoPlan.vue";
import done from "./donePlan.vue";
export default {
  components: { todo, done },
  data() {
    return {
      activeName: "todo",
    };
  },
  created() {},
  methods: {
  },
};
</script>
