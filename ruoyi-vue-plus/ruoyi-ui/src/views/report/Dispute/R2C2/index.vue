<template>
  <div>
    <el-card shadow="never" class="portal-eChart-box">
      <div slot="header" style="display: flex;align-items: center;justify-content: space-between;" class="portal-common-title">
        <span>案件类型分布</span>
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
        style="height:200px"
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
import resize from '@/views/dashboard/mixins/resize'
import { getContractType } from '@/api/conf/contractType'
import request from '@/utils/request'
import option from './option'
import dayjs from 'dayjs'
import { getDisputeArbitralAuthority, getDisputeCaseType, getDisputeType } from '@/api/report'
export default {
  mixins: [resize],
  dicts: ['CONTRACT_CURRENCY'],
  data() {
    return {
      times: [dayjs().subtract(3, 'month').format('YYYY-MM'), dayjs().format('YYYY-MM')],
      bar1: undefined
    }
  },
  mounted() {
    this.initBar1()
  },
  methods: {
    async  initBar1() {
      const [startDate, endDate] = this.times
      const { data } = await getDisputeCaseType({ startDate, endDate })
      this.bar1 = echarts.init(this.$refs.bar1)
      this.bar1.setOption(option({ ...data }))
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
