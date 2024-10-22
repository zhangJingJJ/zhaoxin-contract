<template>
  <div class="Jcommon-layout" style="flex-direction: column">
    <el-tabs
      v-model="activeName"
      style="padding-left: 15px; padding-right: 15px; background-color: white"
    >
      <el-tab-pane label="合同用印" name="auditList">
        <span slot="label"> 合同用印
          <el-badge v-if="sealCount>0" :value="sealCount" class="item" />
        </span>
      </el-tab-pane>
      <el-tab-pane label="变更单用印" name="changeList">
        <span slot="label"> 变更单用印
          <el-badge v-if="changeCount>0" :value="changeCount" class="item" /></span>
      </el-tab-pane>
      <el-tab-pane label="用印记录" name="detailedList" />
    </el-tabs>
    <auditList v-show="activeName == 'auditList'" ref="auditList" @setCount="setSealCount" @setActiveName="setActiveName"/>
    <changeList v-show="activeName == 'changeList'" ref="changeList" @setCount="setChangeCount" @setActiveName="setActiveName"/>
    <detailedList v-if="activeName == 'detailedList'" ref="detailedList" />
  </div>
</template>

<script>
import auditList from './auditList.vue'
import changeList from './changeList.vue'
import detailedList from './detailedList.vue'
export default {
  components: { auditList, changeList, detailedList },
  data() {
    return {
      activeName: 'auditList',
      sealCount: 0,
      changeCount: 0
    }
  },
  created() {},
  methods: {
    setSealCount(count) {
      this.sealCount = count
    },
    setChangeCount(count) {
      this.changeCount = count
    },
    setActiveName(name) {
      this.activeName = name;
    },
  }
}
</script>
