<template>
  <div style="height: calc(100vh - 160px)">
    <div
      id="bar1"
      ref="bar1"
      style="width: 100%; height: 100%"
    />
  </div>
</template>
<script>
import echarts from 'echarts'
import resize from '../../../dashboard/mixins/resize'
import option from './option'
export default {
  mixins: [resize],
  data() {
    return {
      bar1: undefined,
      queryParams: {
        year: '',
        contractTypeArray: [],
        currency: 'CNY'
      }
    }
  },
  mounted() {
    this.initBar1([], [])
  },
  methods: {
    initBar1(yAxisData = [], seriesData = []) {
      this.bar1 = echarts.init(this.$refs.bar1)
      this.bar1.setOption(option(yAxisData, seriesData))
      setTimeout(() => {
        this.$nextTick(() => {
          this.bar1.resize()
        })
      }, 50)
    }
  }
}
</script>

