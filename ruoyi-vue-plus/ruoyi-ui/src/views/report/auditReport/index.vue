<template>
  <div>
    <div class="dashboard-editor-container">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form
          ref="queryForm"
          :model="queryParams"
          size="small"
          :inline="true"
          label-width="68px"
        >
          <el-col :span="6">
            <el-form-item label="合同年份">
              <el-date-picker
                v-model="queryParams.year"
                type="year"
                format="yyyy"
                placeholder="选择年份"
                value-format="yyyy"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合同类型">
              <el-cascader
                v-model="queryParams.contractTypeArray"
                popper-class="popper"
                :options="contractTypeOptions"
                collapse-tags
                clearable
                :props="{
                  children: 'children',
                  value: 'id',
                  label: 'name',
                  checkStrictly: false,
                  multiple: true,
                }"
                placeholder="请选择合同类型"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item>
              <el-button
                type="primary"
                icon="el-icon-search"
                size="mini"
                @click="handleQuery"
              >搜索</el-button>
            </el-form-item>
          </el-col>
        </el-form>
      </el-row>
      <el-row
        v-loading="loading"
        style="
          margin-bottom: 10px;
          border-radius: 4px;
          height: 140px;
          margin-left: -5px;
          margin-right: -5px;
        "
      >
        <el-row :gutter="10" class="dataBoard">
          <el-col
            v-for="(item, i) in menuList"
            :key="i"
            :span="6"
            class="dataBoard-item"
          >
            <el-card shadow="never">
              <div class="dataBoard-body">
                <i />
                <div class="text">
                  <p class="name">{{ item.fullName }}</p>
                  <p class="num">{{ item.num }}</p>
                </div>
              </div>
            </el-card>
          </el-col>
        </el-row>
      </el-row>
      <el-row
        :gutter="10"
        style="
          margin-bottom: 10px;
          border-radius: 4px;
          height: 140px;
          margin-left: -5px;
          margin-right: -5px;
        "
      >
        <el-col :span="18">
          <div>
            <el-card shadow="never" class="portal-eChart-box">
              <div
                slot="header"
                style="display: flex;align-items: center;justify-content: space-between;"
                class="portal-common-title"
              >
                <span class="title">合同月度审批统计</span>
                <!-- <el-date-picker
                  v-model="times"
                  size="mini"
                  style="width: 300px"
                  @change="initBar1"
                  value-format="yyyy-MM-dd"
                  type="daterange"
                  range-separator="-"
                  start-placeholder="开始日期"
                  end-placeholder="结束日期"
                ></el-date-picker> -->
              </div>
              <div
                v-loading="loading"
                class="eChart-box-body scroll-custom"
                style="height: calc(100vh - 460px)"
              >
                <div
                  id="bar1"
                  ref="bar1"
                  style="width: 100%; height: 100%"
                />
              </div>
            </el-card>
          </div>
        </el-col>
        <el-col :span="6">
          <div>
            <el-card shadow="never" class="portal-eChart-box">
              <div slot="header" style="display: flex;align-items: center;justify-content: space-between;" class="portal-common-title">
                <span class="title">审批动作占比</span>
                <el-date-picker
                  v-model="time"
                  size="mini"
                  style="width: 60%"
                  :clearable="false"
                  value-format="yyyy-MM-dd"
                  type="daterange"
                  range-separator="-"
                  start-placeholder="开始日期"
                  end-placeholder="结束日期"
                  @change="initBar4"
                />
              </div>
              <div
                class="eChart-box-body scroll-custom"
                style="height: calc(100vh - 460px)"
              >
                <div
                  id="bar4"
                  ref="bar4"
                  v-loading="loading"
                  style="width: 100%; height: 100%"
                />
              </div>
            </el-card>
          </div>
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
import option from './option'
import { getContractAuditAction } from '@/api/report'
import dayjs from 'dayjs'
export default {
  mixins: [resize],
  dicts: ['CONTRACT_CURRENCY'],
  data() {
    return {
      loading: false,
      time: [dayjs().subtract(1, 'year').format('YYYY-MM-DD'), dayjs().format('YYYY-MM-DD')],
      times: [dayjs().subtract(1, 'year').format('YYYY-MM-DD'), dayjs().format('YYYY-MM-DD')],
      menuList: [],
      bar1: undefined,
      bar4: undefined,
      line1: undefined,
      monthPassNum: [],
      monthProgressNum: [],
      contractTypeOptions: [],
      queryParams: {
        year: '',
        contractTypeArray: [],
        currency: 'CNY'
      }
    }
  },
  created() {
    this.initData()
    this.queryParams.year = new Date().getFullYear().toString()
    this.$nextTick(() => {
      this.getContractType()
    })
    this.loadData()
  },
  mounted() {
    this.initBar4()
  },
  methods: {
    async initBar4() {
      const [startDate, endDate] = this.time
      const { data } = await getContractAuditAction({ startDate, endDate })
      this.bar4 = echarts.init(this.$refs.bar4)
      this.bar4.setOption(option(data))
      setTimeout(() => {
        this.$nextTick(() => {
          this.bar4.resize()
        })
      }, 50)
    },
    loadData() {
      this.loading = true
      request({
        url: '/contract/auditReport/count',
        method: 'post',
        data: { year: this.queryParams.year, contractType: this.queryParams.contractTypeArray }
      }).then((res) => {
        this.menuList[0].num = res.data.passNum
        this.menuList[1].num = res.data.duration
        this.menuList[2].num = res.data.progressNum
        this.menuList[3].num = res.data.rejectNum
        this.monthPassNum = res.data.monthPassNum
        this.monthProgressNum = res.data.monthProgressNum
        this.initBar1()
        this.loading = false
      })
    },
    initData() {
      this.menuList.push({
        fullName: '审批完成数量',
        num: 0,
        icon: 'el-icon-data-analysis'
      })
      this.menuList.push({
        fullName: '平均耗时（小时）',
        num: 0,
        icon: 'icon-ym ym-custom ym-custom-wallet'
      })
      this.menuList.push({
        fullName: '审批中数量',
        num: 0,
        icon: 'el-icon-data-analysis'
      })
      this.menuList.push({
        fullName: '审批拒绝数量',
        num: 0,
        icon: 'icon-ym ym-custom ym-custom-wallet'
      })
    },
    /** 查询合同类型 */
    getContractType() {
      getContractType().then((response) => {
        this.contractTypeOptions = response.data
      })
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm('queryForm')
      this.handleQuery()
    },
    handleQuery() {
      this.loadData()
    },
    initBar1() {
      this.bar1 = echarts.init(this.$refs.bar1)
      var option = {
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'cross',
            label: {
              backgroundColor: '#6a7985'
            }
          }
        },
        legend: {
          show: true,
          bottom: 0,
          icon: 'roundRect',
          data: ['审批通过数', '审批申请数']
        },
        grid: {
          left: 15,
          right: 15,
          bottom: 25,
          top: 20,
          containLabel: true
        },
        color: [
          '#5470c6',
          '#91cc75',
          '#fac858',
          '#ee6666',
          '#73c0de',
          '#3ba272',
          '#fc8452',
          '#9a60b4',
          '#ea7ccc'
        ],
        xAxis: {
          type: 'category',
          data: [
            '1月',
            '2月',
            '3月',
            '4月',
            '5月',
            '6月',
            '7月',
            '8月',
            '9月',
            '10月',
            '11月',
            '12月'
          ]
        },
        yAxis: {
          type: 'value'
        },
        series: [
          {
            name: '审批通过数',
            data: this.monthPassNum,
            type: 'bar'
          },
          {
            name: '审批申请数',
            data: this.monthProgressNum,
            type: 'bar'
          }
        ]
      }
      this.bar1.setOption(option)
      setTimeout(() => {
        this.$nextTick(() => {
          this.bar1.resize()
        })
      }, 50)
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
