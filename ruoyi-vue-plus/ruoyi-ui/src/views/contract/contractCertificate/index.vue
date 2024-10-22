<template>
  <div class="Jcommon-layout" style="flex-direction: column">
    <el-tabs
      v-model="activeName"
      style="padding-left: 15px; padding-right: 15px; background-color: white"
    >
      <el-tab-pane label="资质申请" name="auditList" />
      <el-tab-pane label="资质使用记录" name="detailedList" />
    </el-tabs>
    <auditList v-if="activeName == 'auditList'" ref="auditList" />
    <detailedList v-if="activeName == 'detailedList'" ref="detailedList" />
  </div>
</template>

<script>
import auditList from './auditList.vue'
import detailedList from './detailedList.vue'
export default {
  components: { auditList, detailedList },
  data() {
    return {
      activeName: 'auditList'
    }
  },
  created() {},
  methods: {
  }
}
</script>
