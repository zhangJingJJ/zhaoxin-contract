<template>
  <el-tabs>
    <el-tab-pane label="合同复核" style="height:100%">
      <reviewList ref="reviewList" @setCount="setReviewCount" style="height:100%"/>
    </el-tab-pane>
    <el-tab-pane label="变更单复核" style="height:100%">
      <changeReviewList ref="changeList" @setCount="setChangeCount" style="height:100%"/>
    </el-tab-pane>
  </el-tabs>
</template>

<script>
import reviewList from './reviewList.vue'
import changeReviewList from './changeReviewList.vue'
export default {
  components: { reviewList, changeReviewList },
  data() {
    return {
      reviewCount: 0,
      reviewSetted: false,
      changeCount: 0,
      changeSetted: false
    }
  },
  created() {

  },
  methods: {
    setReviewCount(count) {
      this.reviewCount = count
      this.reviewSetted = true
      if (this.reviewSetted && this.changeSetted) {
        this.$emit('updateCount', 'reviewCount', this.changeCount + this.reviewCount)
      }
    },
    setChangeCount(count) {
      this.changeCount = count
      this.changeSetted = true
      if (this.reviewSetted && this.changeSetted) {
        this.$emit('updateCount', 'reviewCount', this.changeCount + this.reviewCount)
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
