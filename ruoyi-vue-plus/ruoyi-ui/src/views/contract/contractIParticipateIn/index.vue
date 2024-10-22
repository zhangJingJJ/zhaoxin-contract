<template>
  <div class="Jcommon-layout" style="flex-direction: column">
    <el-tabs
      v-model="activeName"
      style="padding-left: 15px; padding-right: 15px; background-color: white"
    >
      <el-tab-pane label="我审批的" name="myAuditList" />
      <el-tab-pane label="我协同的" name="coordinationList" />
      <el-tab-pane label="我用印的" name="sealList" />
      <el-tab-pane label="我复核的" name="reviewList" />
    </el-tabs>
    <myAuditList v-if="activeName == 'myAuditList'" ref="myAuditList" />
    <coordinationList v-if="activeName == 'coordinationList'" ref="coordinationList" />
    <sealList v-if="activeName == 'sealList'" ref="sealList" />
    <reviewList v-if="activeName == 'reviewList'" ref="reviewList" />
  </div>
</template>

<script>
import coordinationList from './coordinationList.vue'
import myAuditList from './myAuditList.vue'
import sealList from './sealList.vue'
import reviewList from './reviewList.vue'
export default {
  name: 'Review',
  components: { coordinationList, sealList, reviewList, myAuditList },
  data() {
    return {
      activeName: 'myAuditList'
    }
  },
  created() {},
  methods: {
  }
}
</script>
