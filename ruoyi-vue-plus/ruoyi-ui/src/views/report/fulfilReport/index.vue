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
          <!-- <el-col :span="6">
            <el-form-item label="币种">
              <el-select
                v-model="queryParams.currency"
                placeholder="请选择币种"
                style="width: 100%"
              >
                <el-option
                  v-for="dict in dict.type.CONTRACT_CURRENCY"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select> </el-form-item
          ></el-col> -->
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
                <i
                  :class="
                    item.icon +
                      ' dataBoard-body-item dataBoard-body-item' +
                      (i + 1)
                  "
                />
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
        <el-col :span="12">
          <div>
            <el-card shadow="never" class="portal-eChart-box">
              <div slot="header" class="portal-common-title">
                <span class="title">收入合同月度签约数</span>
              </div>
              <div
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
        <el-col :span="12">
          <div>
            <el-card shadow="never" class="portal-eChart-box">
              <div slot="header" class="portal-common-title">
                <span class="title">支出合同月度签约数</span>
              </div>
              <div
                class="eChart-box-body scroll-custom"
                style="height: calc(100vh - 460px)"
              >
                <div
                  id="bar2"
                  ref="bar2"
                  style="width: 100%; height: 100%"
                />
              </div>
            </el-card>
          </div>
        </el-col>

        <el-col :span="12" style="margin-top: 10px">
          <div>
            <el-card shadow="never" class="portal-eChart-box">
              <div slot="header" class="portal-common-title">
                <span class="title">收入合同金额统计</span>
              </div>
              <div
                class="eChart-box-body scroll-custom"
                style="height: calc(100vh - 460px)"
              >
                <div
                  id="line1"
                  ref="line1"
                  style="width: 100%; height: 100%"
                />
              </div>
            </el-card>
          </div>
        </el-col>
        <el-col :span="12" style="margin-top: 10px">
          <div>
            <el-card shadow="never" class="portal-eChart-box">
              <div slot="header" class="portal-common-title">
                <span class="title">支出合同金额统计</span>
              </div>
              <div
                class="eChart-box-body scroll-custom"
                style="height: calc(100vh - 460px)"
              >
                <div
                  id="line2"
                  ref="line2"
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
export default {
  mixins: [resize],
  dicts: ['CONTRACT_CURRENCY'],
  data() {
    return {
      menuList: [],
      bar1: undefined,
      bar2: undefined,
      line1: undefined,
      line2: undefined,
      incomeMonthNum: [],
      incomeMonthMoney: [],
      incomeMonthTaskMoney: [],
      expenseMonthNum: [],
      expenseMonthMoney: [],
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
  methods: {
    loadData() {
      request({
        url: '/contract/fulfilReport/income',
        method: 'post',
        data: {
          year: this.queryParams.year,
          currency: this.queryParams.currency,
          contractType: this.queryParams.contractTypeArray
        }
      }).then((res) => {
        // console.log(res);
        this.menuList[0].num = res.data.incomeNum
        this.menuList[1].num = res.data.incomeTotal + ' 万'
        this.incomeMonthMoney = res.data.incomeMonthMoney
        this.incomeMonthTaskMoney = res.data.incomeMonthFulfilMoney
        this.incomeMonthNum = res.data.incomeMonthNum
        this.initBar1()
        this.initLine1()
      })
      request({
        url: '/contract/fulfilReport/expense',
        method: 'post',
        data: {
          year: this.queryParams.year,
          currency: this.queryParams.currency,
          contractType: this.queryParams.contractTypeArray
        }
      }).then((res) => {
        // console.log(res);
        this.menuList[2].num = res.data.expenseNum
        this.menuList[3].num = res.data.expenseTotal + ' 万'
        this.expenseMonthMoney = res.data.expenseMonthMoney
        this.expenseMonthTaskMoney = res.data.expenseMonthFulfilMoney
        this.expenseMonthNum = res.data.expenseMonthNum
        this.initBar2()
        this.initLine2()
      })
    },
    initData() {
      this.menuList.push({
        fullName: '收入合同数',
        num: 0,
        icon: 'el-icon-data-analysis'
      })
      this.menuList.push({
        fullName: '收入合同总金额',
        num: 0,
        icon: 'icon-ym ym-custom ym-custom-wallet'
      })
      this.menuList.push({
        fullName: '支出合同数',
        num: 0,
        icon: 'el-icon-data-analysis'
      })
      this.menuList.push({
        fullName: '支出合同总金额',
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
        grid: {
          left: 15,
          right: 15,
          bottom: 20,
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
            name: '合同数',
            data: this.incomeMonthNum,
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
    },
    initBar2() {
      this.bar2 = echarts.init(this.$refs.bar2)
      var option = {
        color: [
          '#91cc75',
          '#ee6666',
          '#73c0de',
          '#3ba272',
          '#fc8452',
          '#9a60b4',
          '#ea7ccc'
        ],
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'cross',
            label: {
              backgroundColor: '#6a7985'
            }
          }
        },
        grid: {
          left: 15,
          right: 15,
          bottom: 20,
          top: 20,
          containLabel: true
        },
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
            name: '合同数',
            data: this.expenseMonthNum,
            type: 'bar'
          }
        ]
      }
      this.bar2.setOption(option)
      setTimeout(() => {
        this.$nextTick(() => {
          this.bar2.resize()
        })
      }, 50)
    },
    initLine1() {
      this.line1 = echarts.init(this.$refs.line1)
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
        grid: {
          left: 15,
          right: 15,
          bottom: 20,
          top: 20,
          containLabel: true
        },
        color: [
          '#5470c6',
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
          type: 'value',
          axisLabel: {
            formatter: '{value} 万'
          }
        },
        series: [
          {
            name: '合同金额',
            type: 'line',
            // stack: "Total",
            smooth: true,
            areaStyle: {},
            emphasis: {
              focus: 'series'
            },
            animationDuration: 2800,
            animationEasing: 'cubicInOut',
            data: this.incomeMonthMoney
          },
          {
            name: '已履行金额',
            type: 'line',
            // stack: "Total",
            smooth: true,
            areaStyle: {},
            emphasis: {
              focus: 'series'
            },
            data: this.incomeMonthTaskMoney
          }
        ]
      }
      this.line1.setOption(option)
      setTimeout(() => {
        this.$nextTick(() => {
          this.line1.resize()
        })
      }, 50)
    },
    initLine2() {
      this.line2 = echarts.init(this.$refs.line2)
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
        grid: {
          left: 15,
          right: 15,
          bottom: 20,
          top: 20,
          containLabel: true
        },
        color: [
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
          type: 'value',
          axisLabel: {
            formatter: '{value} 万'
          }
        },
        series: [
          {
            name: '合同金额',
            type: 'line',
            // stack: "Total",
            smooth: true,
            areaStyle: {},
            emphasis: {
              focus: 'series'
            },
            data: this.expenseMonthMoney
          },
          {
            name: '已履行金额',
            type: 'line',
            // stack: "Total",
            smooth: true,
            areaStyle: {},
            emphasis: {
              focus: 'series'
            },
            data: this.expenseMonthTaskMoney
          }
        ]
      }
      this.line2.setOption(option)
      setTimeout(() => {
        this.$nextTick(() => {
          this.line2.resize()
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
