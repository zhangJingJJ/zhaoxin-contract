<template>
  <div>
    <el-card shadow="never" class="portal-eChart-box">

      <div slot="header" style="display: flex;align-items: center;" class="portal-common-title">
        <span>审理/仲裁机构分析</span>

        <el-date-picker
          v-model="times"
          size="mini"
          style="width: 300px;margin-left: 10px;"
          value-format="yyyy-MM"
          type="monthrange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          @change="initBar1"
        />
      </div>

      <div
        class="eChart-box-body scroll-custom"
        style="height: calc(100vh - 493px)"
      >
        <div
          id="bar1"
          ref="bar1"
          style="width: 100%; height: 100%"
        />
      </div>
    </el-card>
  </div>
</template>

<script>
import echarts from 'echarts'
import resize from '../../../dashboard/mixins/resize'
import { getContractType } from '@/api/conf/contractType'
import request from '@/utils/request'
import option from './option'
import { getDisputeArbitralAuthority, getDisputeStage } from '@/api/report'
import dayjs from 'dayjs'
// 职称结构图表
var colorList = ['#5470c6', '#91cc75', '#fac858', '#ee6666', '#73c0de', '#3ba272', '#fc8452', '#9a60b4', '#ea7ccc']
export default {
  mixins: [resize],
  dicts: ['CONTRACT_CURRENCY'],
  data() {
    return {
      bar1: undefined,
      times: [dayjs().subtract(3, 'month').format('YYYY-MM'), dayjs().format('YYYY-MM')]
    }
  },
  mounted() {
    this.initBar1()
  },
  methods: {
    async  initBar1() {
      const [startDate, endDate] = this.times
      const { data } = await getDisputeArbitralAuthority({ startDate, endDate })
      this.bar1 = echarts.init(this.$refs.bar1)
      const opt = option(data.X, data.Y)
      this.bar1.setOption(opt)
      setTimeout(() => {
        this.$nextTick(() => {
          this.bar1.resize()
        })
      }, 50)
    }
  }
}
</script>

<style scoped lang="scss">

</style>
