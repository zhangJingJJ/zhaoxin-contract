<template>
  <el-tabs>
    <el-tab-pane label="合同用印" style="height:100%;">
      <sealList ref="sealList" @setCount="setSealCount" style="height:100%;"/>
    </el-tab-pane>
    <el-tab-pane label="变更单用印">
      <changeSealList ref="changeList" @setCount="setChangeCount" style="height:100%;"/>
    </el-tab-pane>
  </el-tabs>
</template>

<script>
import sealList from './sealList.vue'
import changeSealList from './changeSealList.vue'
export default {
  components: { sealList, changeSealList },
  data() {
    return {
      sealCount: 0,
      sealSetted: false,
      changeCount: 0,
      changeSetted: false
    }
  },
  created() {

  },
  methods: {
    setSealCount(count) {
      this.sealCount = count
      this.sealSetted = true
      if (this.sealSetted && this.changeSetted) {
        this.$emit('updateCount', 'sealCount', this.changeCount + this.sealCount)
      }
    },
    setChangeCount(count) {
      this.changeCount = count
      this.changeSetted = true
      if (this.sealSetted && this.changeSetted) {
        this.$emit('updateCount', 'sealCount', this.changeCount + this.sealCount)
      }
    }
  }
}
</script>
<style scoped>
::v-deep .el-tabs__content {
  height: 100%
}
</style>
