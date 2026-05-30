<template>
  <el-card shadow="never" class="portal-eChart-box">
    <div slot="header" class="portal-common-title">
      <span>{{ title }}</span>
    </div>
    <div class="eChart-box-body">
      <div
        style="
          height: calc(100vh - 330px);
          overflow-y: auto;
          overflow-x: hidden;
          min-height: 410px;
        "
      >
        <div
          v-show="!isEmpty"
          id="chart"
          ref="chart"
          style="width: 100%; min-height: 350px;height:100%"
        />
      </div>
    </div>
  </el-card>
</template>
<script>
import echarts from 'echarts'
import resize from './mixins/resize'
export default {
  mixins: [resize],
  data() {
    return {
      chart: null,
      isEmpty: false,
      title: '合同状态分布',
      option: {}
    }
  },
  watch: {},
  mounted() {},
  beforeDestroy() {
    if (!this.chart) return
    this.chart.dispose()
    this.chart = null
  },
  methods: {
    initChart(data) {
      this.chart = echarts.init(this.$refs.chart)
      var option = {
        color: [
          '#5470c6',
          '#91cc75',
          '#fac858',
          '#73c0de',
          '#3ba272',
          '#fc8452',
          '#9a60b4',
          '#ea7ccc'
        ],
        tooltip: {
          trigger: 'item'
        },
        legend: {
          top: '5%',
          left: 'center',
          data: [
            '草拟中',
            '审批中',
            '待签署',
            '已签署',
            '履行中',
            '中止',
            '已结束'
          ]
        },
        series: [
          {
            type: 'pie',
            radius: '65%',
            center: ['50%', '50%'],
            selectedMode: 'single',
            label: {
              show: true
            },
            data: [
              {
                value: data.draftCount,
                name: '草拟中'
              },
              {
                value: data.auditCount,
                name: '审批中'
              },
              {
                value: data.signingCount,
                name: '待签署'
              },
              {
                value: data.signedCount,
                name: '已签署'
              },
              {
                value: data.fulfilCount,
                name: '履行中'
              },
              {
                value: data.suspendCount,
                name: '中止'
              },
              {
                value: data.doneCount,
                name: '已结束'
              }
            ],
            emphasis: {
              itemStyle: {
                shadowBlur: 10,
                shadowOffsetX: 0,
                shadowColor: 'rgba(0, 0, 0, 0.5)'
              }
            }
          }
        ]
      }
      this.chart.setOption(option)
      setTimeout(() => {
        this.$nextTick(() => {
          this.chart.resize()
        })
      }, 50)
    }
  }
}
</script>
