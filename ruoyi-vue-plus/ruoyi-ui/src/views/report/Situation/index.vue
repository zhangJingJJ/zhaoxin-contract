<template>
  <div class="Jcommon-layout" style="flex-direction: column">
    <el-tabs
      v-model="activeName"
      style="padding-left: 15px; padding-right: 15px; background-color: white"
    >
      <el-tab-pane label="收款类" name="applyList" />
      <el-tab-pane label="付款类" name="auditedList" />
    </el-tabs>
    <applyList v-if="activeName == 'applyList'" ref="applyList" />
    <auditedList v-if="activeName == 'auditedList'" ref="auditedList" />
  </div>
</template>

<script>
import applyList from './applyList.vue'
import auditedList from './auditedList.vue'
export default {
  components: { applyList, auditedList },
  data() {
    return {
      activeName: 'applyList'
    }
  },
  created() {},
  methods: {
  }
}
</script>
