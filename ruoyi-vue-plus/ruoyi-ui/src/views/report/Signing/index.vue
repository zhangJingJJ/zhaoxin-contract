<!--签定-->
<template>
  <div v-loading="loading">

    <div class="dashboard-editor-container">

      <el-row :gutter="5" class="dataBoard" style="margin-bottom: 5px;">
        <el-col
          :span="6"
          class="dataBoard-item"
        >
          <ComSum title="收款合同数" :pre-value="objTop.taskInCount" :ratio="objTop.hbinCountRate" :total="objTop.inCount" :yoy="objTop.tbinCountRate" />
        </el-col>
        <el-col
          :span="6"
          class="dataBoard-item"
        >
          <ComSum title="收款金额" pre-title="应收金额" :pre-value="objTop.preInAmount" :ratio="objTop.tboutAmountRate" :total="objTop.realInAmount" :yoy="objTop.tbinAmountRate" />
        </el-col>
        <el-col
          :span="6"
          class="dataBoard-item"
        >
          <ComSum title="付款合同数" pre-title="履约中合同" :pre-value="objTop.taskOutCount" :ratio="objTop.hboutCountRate" :total="objTop.outCount" :yoy="objTop.tboutCountRate" />
        </el-col>
        <el-col
          :span="6"
          class="dataBoard-item"
        >
          <ComSum title="付款金额" pre-title="应付金额" :pre-value="objTop.preOutAmount" :ratio="objTop.hboutAmountRate" :total="objTop.realOutAmount" :yoy="objTop.tboutAmountRate" />
        </el-col>
      </el-row>
      <el-row :gutter="5" style="margin-bottom: 5px;">
        <el-col :span="6">
          <R2C1 ref="R2C1" />
        </el-col>
        <el-col :span="6">
          <R2C2 ref="R2C2" />
        </el-col>
        <el-col :span="6">
          <R2C3 ref="R2C3" />
        </el-col>
        <el-col :span="6">
          <R2C4 ref="R2C4" />
        </el-col>
      </el-row>
      <el-row
        :gutter="5"
        style="margin-bottom: 5px;"
      >
        <el-col :span="12">
          <R3C1 ref="R3C1" />
        </el-col>
        <el-col :span="12">
          <R3C2 ref="R3C2" />
        </el-col>

      </el-row>
      <el-row
        :gutter="5"
        style="margin-bottom: 5px;"
      >
        <el-col :span="12">
          <R4C1 ref="R4C1" />
        </el-col>
        <el-col :span="12">
          <R4C2 ref="R4C2" />
        </el-col>

      </el-row>
    </div>
  </div>
</template>
<script>
import echarts from 'echarts'
import resize from '../../dashboard/mixins/resize'
import { getContractType } from '@/api/conf/contractType'
import request from '@/utils/request'
import R2C1 from './R2C1'
import R2C2 from './R2C2'
import R2C3 from './R2C3'
import R2C4 from './R2C4'
import R3C1 from './R3C1'
import R3C2 from './R3C2'
import R4C1 from './R4C1'
import R4C2 from './R4C2'
import { getContractBot, getContractMid, getContractTop } from '@/api/report'
import ComSum from '@/views/report/Signing/ComSum/ComSum.vue'
import { toEchartsDatat } from '@/views/report/libs'
export default {
  components: { ComSum, R2C1, R2C2, R2C3, R2C4, R3C1, R3C2, R4C1, R4C2 },
  data() {
    return {
      loading: false,
      objTop: {},
      queryParams: {
      }
    }
  },
  mounted() {
    this.loadData()
  },
  methods: {
    async loadData() {
      const [resTop, resMid, resBot] = await Promise.all([getContractTop(), getContractMid(), getContractBot()])
      this.objTop = resTop.data || {}
      if (resMid.data) {
        this.$refs.R2C1.initData(resMid.data.inCountList)
        const inAmountList = toEchartsDatat(resMid.data.inAmountList)
        //console.log(22222, inAmountList)
        this.$refs.R2C2.initData(inAmountList.keys, inAmountList.values)
        this.$refs.R2C3.initData(resMid.data.outCountList)
        const outAmountList = toEchartsDatat(resMid.data.outAmountList)
        this.$refs.R2C4.initData(outAmountList.keys, outAmountList.values)
      }
      if (resBot.data) {
        const inMonthCountList = toEchartsDatat(resBot.data.inMonthCountList)

        this.$refs.R3C1.initData(inMonthCountList.keys, inMonthCountList.values.data, '收款合同签约数')
        const outMonthCountList = toEchartsDatat(resBot.data.outMonthCountList)

        this.$refs.R3C2.initData(outMonthCountList.keys, outMonthCountList.values.data, '付款合同签约数')
        const inPreMonthAmountList = toEchartsDatat(resBot.data.inPreMonthAmountList)
        const inRealMonthAmountList = toEchartsDatat(resBot.data.inRealMonthAmountList)
        this.$refs.R4C1.initData([...new Set([...inPreMonthAmountList.keys, ...inRealMonthAmountList.keys])], inPreMonthAmountList.values, inRealMonthAmountList.values)
        const outPreMonthAmountList = toEchartsDatat(resBot.data.outPreMonthAmountList)
        const outRealMonthAmountList = toEchartsDatat(resBot.data.outRealMonthAmountList)
        //console.log(outRealMonthAmountList, outPreMonthAmountList)
        this.$refs.R4C2.initData([...new Set([...outPreMonthAmountList.keys, ...outRealMonthAmountList.keys])], outPreMonthAmountList.values, outRealMonthAmountList.values)
      }

      this.loading = false
      // console.log(resTop.data,resMid.data,resBot.data)
    }

  }
}
</script>
<style lang="scss" scoped>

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
