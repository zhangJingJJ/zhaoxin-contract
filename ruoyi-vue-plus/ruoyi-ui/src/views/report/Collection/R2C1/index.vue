<template>
  <div>
    <el-card shadow="never" class="portal-eChart-box">
      <div
        slot="header"
        style="display: flex;align-items: center;justify-content: space-between;"
        class="portal-common-title"
      >
        <span class="title">合同收款月度统计</span>
        <el-date-picker
          v-model="times"
          size="mini"
          style="width: 300px"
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
import { getContractInMid1 } from '@/api/report'
import dayjs from 'dayjs'
import { toEchartsDatat } from '@/views/report/libs'

export default {
  mixins: [resize],
  dicts: ['CONTRACT_CURRENCY'],
  data() {
    return {
      queryParams: {
        createTime: undefined
      },
      times: [dayjs().subtract(1, 'year').format('YYYY-MM-DD'), dayjs().format('YYYY-MM-DD')],

      bar1: undefined
    }
  },
  mounted() {
    this.initBar1()
  },
  methods: {
    async initBar1() {
      const [startDate, endDate] = this.times
      const { data } = await getContractInMid1({ startDate, endDate })
      // console.log(123, data)
      const inRealMonthAmountList = toEchartsDatat(data.inRealMonthAmountList, '收款合同实际收入')
      const inMonthAmountList = toEchartsDatat(data.inMonthAmountList, '收款合同总额')
      const inPreMonthAmountList = toEchartsDatat(data.inPreMonthAmountList, '收款合同应收金额')
      const labels = new Set([...inRealMonthAmountList.keys, ...inMonthAmountList.keys, ...inPreMonthAmountList.keys])
      const xAxisData = [...labels]
      const yAxisData = [inPreMonthAmountList.values, inRealMonthAmountList.values, inMonthAmountList.values]

      this.bar1 = echarts.init(this.$refs.bar1)

      this.bar1.setOption(option(xAxisData, yAxisData))
      this.$nextTick(() => {
        this.bar1.resize()
      })
    }
  }
}
</script>

<style scoped lang="scss">

</style>
