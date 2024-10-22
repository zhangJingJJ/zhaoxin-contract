<template>
  <div class="Jcommon-layout" style="flex-direction: column">
    <el-tabs
      v-model="activeName"
      style="padding-left: 15px; padding-right: 15px; background-color: white"
    >
      <el-tab-pane label="合同复核" name="auditList">
        <span slot="label"> 合同复核
          <el-badge v-if="auditCount>0" :value="auditCount" class="item" />
        </span>
      </el-tab-pane>
      <el-tab-pane label="变更单复核" name="changeList">
        <span slot="label"> 变更单复核
          <el-badge v-if="changeCount>0" :value="changeCount" class="item" />
        </span>
      </el-tab-pane>
    </el-tabs>
    <auditList v-show="activeName == 'auditList'" ref="auditList" @setCount="setAuditCount" />
    <changeList v-show="activeName == 'changeList'" ref="changeList" @setCount="setChangeCount" />
  </div>
</template>

<script>
import auditList from './auditList.vue'
import changeList from './changeList.vue'
export default {
  components: { auditList, changeList },
  data() {
    return {
      activeName: 'auditList',
      auditCount: 0,
      changeCount: 0
    }
  },
  created() {},
  methods: {
    setAuditCount(count) {
      this.auditCount = count
    },
    setChangeCount(count) {
      this.changeCount = count
    }
  }
}
</script>
