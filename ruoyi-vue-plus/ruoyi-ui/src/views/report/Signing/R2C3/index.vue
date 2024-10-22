<template>
  <div>
    <el-card shadow="never" class="portal-eChart-box">
      <div slot="header" style="display: flex;align-items: center;justify-content: space-between;" class="portal-common-title">
        <span>付款合同类型占比</span>

      </div>
      <div
        class="eChart-box-body scroll-custom"
        style="height:150px"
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
import { getContractInTop1 } from '@/api/report'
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
    this.initData()
  },
  methods: {
    async initData(data = []) {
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
