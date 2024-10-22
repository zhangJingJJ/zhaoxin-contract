<!--签定-->
<template>
  <div>

    <div class="dashboard-editor-container">

      <div style="background: #ffff;display: flex;margin-bottom: 5px;justify-content: space-between;">
        <ComSum :value="count.top1" label="胜诉率" style="width: 28%" />
        <ComSum :value="count.top2" label="结案率" style="width: 28%" />
        <ComSum :value="count.top3" label="重大诉讼占比" style="width: 28%" />
      </div>
      <el-row :gutter="5" style="margin-bottom: 5px;">
        <el-col :span="8">
          <R2C1 />
        </el-col>
        <el-col :span="8">
          <R2C2 />
        </el-col>
        <el-col :span="8">
          <R2C3 />
        </el-col>

      </el-row>
      <el-row
        :gutter="5"
        style="margin-bottom: 5px;"
      >
        <el-col :span="12">
          <R3C1 />
        </el-col>
        <el-col :span="12">
          <R3C2 />
        </el-col>

      </el-row>
      <el-row
        :gutter="5"
        style="margin-bottom: 5px;"
      >
        <el-col :span="24">
          <R4C1 />
        </el-col>

      </el-row>
    </div>
  </div>
</template>
<script>
import R2C1 from './R2C1'
import R2C2 from './R2C2'
import R2C3 from './R2C3'
import R3C1 from './R3C1'
import R3C2 from './R3C2'
import R4C1 from './R4C1'
import { getDisputeCaseNum } from '@/api/report'
export default {
  components: { R2C1, R2C2, R2C3, R3C1, R3C2, R4C1, ComSum: () => import('./ComSum/ComSum.vue') },
  data() {
    return {
      count: {
        top1: 0,
        top2: 0,
        top3: 0

      }
    }
  },
  mounted() {
    this.loadData()
  },
  methods: {
    async loadData() {
      const { data } = await getDisputeCaseNum()
      this.count.top1 = Number((data.victoryNum / data.totalNum * 100).toFixed(2))
      this.count.top2 = Number((data.closeNum / data.totalNum * 100).toFixed(2))
      this.count.top3 = parseFloat((data.importantNum / data.totalNum * 100).toFixed(2))
      // totalNum:'',
      //   importantNum:'',
      //   closeNum:'',
      //   victoryNum:''
    }
  }
}
</script>
<style lang="scss" scoped>
::v-deep{
  .statistic-vertical {
    display: flex;flex-direction: column;align-items: flex-start;
    .title{
      font-size: 14px;
    }
    .number{
      font-family: "Arial Negreta", "Arial Normal", Arial, sans-serif;
      font-weight: 700;
      font-style: normal;
      font-size: 32px;
      margin: 16px 0;

    }
  }
  .statistic-level {
    display: flex;
    align-items: center;
    margin-bottom: 5px;
    .head {
      margin: 0;
      margin-right:10px ;

    }
    .number,.title{
      font-size: 14px;
      margin: 0;
    }
  }
}
.dataBoard {
  height: 100%;
  overflow: hidden;
  .dataBoard-item {
    height: 100%;
  }
  ::v-deep .el-card {
    width: 100%;
    height: 100%;
    .el-card__body {
      padding: 0;
      height: 100%;
    }
  }
  .dataBoard-body {
    padding-left: 30px;
    height: 100%;
    display: flex;
    align-items: center;
    .dataBoard-body-item {
      width: 66px;
      height: 66px;
      margin-right: 16px;
      border-radius: 50%;
      text-align: center;
      line-height: 66px;
      font-size: 36px;
      flex-shrink: 0;
      &.dataBoard-body-item1 {
        background: #f2ebfb;
        color: #7b1ae1;
      }
      &.dataBoard-body-item2 {
        background: #edf8fe;
        color: #4ab8ff;
      }
      &.dataBoard-body-item3 {
        background: #fff7e4;
        color: #ff8b58;
      }
      &.dataBoard-body-item4 {
        background: #f0f5ff;
        color: #20a0ff;
      }
      &.dataBoard-body-item5 {
        background: #edf8fe;
        color: #4ab8ff;
      }
    }
    .text {
      display: inline-block;
      height: 56px;
      .num {
        font-size: 20px;
        line-height: 36px;
        margin: 0;
      }
      .name {
        font-size: 14px;
        color: #666;
        margin: 0;
      }
    }
  }
}
</style>
