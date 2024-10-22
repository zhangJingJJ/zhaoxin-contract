<template>
  <div>
    <el-card shadow="never" class="portal-eChart-box">
      <div slot="header" style="display: flex;align-items: center;justify-content: space-between;" class="portal-common-title">
        <span class="title">合同履约情况</span>
        <el-date-picker
          v-model="time"
          size="mini"
          style="width: 50%"
          :clearable="false"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          @change="initBar1"
        />
      </div>
      <div
        class="eChart-box-body scroll-custom"
        style="height:250px"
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
import option from './option'
import { getContractInMid2, getContractInTop1 } from '@/api/report'
import dayjs from 'dayjs'
export default {
  mixins: [resize],
  dicts: ['CONTRACT_CURRENCY'],
  data() {
    return {
      time: [dayjs().subtract(1, 'year').format('YYYY-MM-DD'), dayjs().format('YYYY-MM-DD')],
      bar1: undefined
    }
  },
  mounted() {
    this.initBar1()
  },
  methods: {

    async initBar1() {
      // 合同收款额统计
      const [startDate, endDate] = this.time
      const { data } = await getContractInMid2({ startDate, endDate })
      this.bar1 = echarts.init(this.$refs.bar1)
      this.bar1.setOption(option(data))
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
