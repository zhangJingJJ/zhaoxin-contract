<template>
  <div class="Jcommon-layout" style="flex-direction: column">
    <el-tabs
      v-model="activeName"
      style="padding-left: 15px; padding-right: 15px; background-color: white"
    >
      <el-tab-pane label="资质申请列表" name="auditList"/>
      <el-tab-pane label="在借列表" name="borrowList"/>
      <el-tab-pane label="资质申请记录" name="detailedList" />
    </el-tabs>
    <auditList v-if="activeName == 'auditList'" ref="auditList"/>
    <borrowList v-if="activeName == 'borrowList'" ref="borrowList"/>
    <detailedList v-if="activeName == 'detailedList'" ref="detailedList" />
  </div>
</template>

<script>
import auditList from './auditList.vue'
import borrowList from './borrowList.vue'
import detailedList from './detailedList.vue'
export default {
  components: { auditList, borrowList, detailedList },
  data() {
    return {
      activeName: 'auditList',
      sealCount: 0,
      changeCount: 0
    }
  },
  created() {},
  methods: {
  }
}
</script>
