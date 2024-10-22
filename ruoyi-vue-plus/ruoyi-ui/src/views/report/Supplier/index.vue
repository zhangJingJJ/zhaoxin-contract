<!--供应商-->
<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form
          ref="queryForm"
          :model="queryParams"
          size="small"
          :inline="true"
          label-width="68px"
        >
          <el-col :span="6">
            <el-form-item label="合同类型" prop="contractTypeArray">
              <el-cascader
                v-model="queryParams.contractTypeArray"
                popper-class="popper"
                :options="contractTypeOptions"
                :props="{
                  children: 'children',
                  value: 'id',
                  label: 'name',
                  checkStrictly: false,
                }"
                placeholder="请选择合同类型"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="币种" prop="currency">
              <el-select
                v-model="queryParams.currency"
                placeholder="请选择币种"
                clearable
              >
                <el-option
                  v-for="dict in dict.type.CONTRACT_CURRENCY"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item label="创建部门" prop="drafterDepartArray">
              <ComSelectDept ref="ComSelectDept" v-model="queryParams.drafterDepartArray" />
            </el-form-item>
          </el-col>

          <el-col :span="6">

            <el-form-item label="供应商" prop="partnerNames">
              <el-input
                v-model="queryParams.partnerNames"
                placeholder="请输入供应商"
                maxlength="40"
              />
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item label="创建时间" prop="dates">

              <el-date-picker
                v-model="queryParams.dates"
                type="daterange"
                range-separator="至"
                start-placeholder="开始日期"
                end-placeholder="结束日期"
                value-format="timestamp"
                :default-time="['00:00:00', '23:59:59']"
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
              >搜索
              </el-button>
              <el-button
                icon="el-icon-refresh"
                size="mini"
                @click="resetQuery"
              >重置
              </el-button>
            </el-form-item>
          </el-col>
        </el-form>
      </el-row>
      <div class="Jcommon-layout-main Jflex-main">
        <R1C1 ref="R1C1" />
      </div>
    </div>
  </div>
</template>
<script>
import { getContractType } from '@/api/conf/contractType'
import R1C1 from './R1C1/index.vue'
import ComSelectDept from '../ComSelectDept/ComSelectDept.vue'
import { getContractPartner } from '@/api/report'
import { toEchartsDatat } from '@/views/report/libs'
import dayjs from 'dayjs'

export default {
  dicts: ['CONTRACT_CURRENCY'],
  components: { R1C1, ComSelectDept },
  data() {
    return {
      // 合同类型
      contractTypeOptions: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        drafterDepartArray: [],
        contractTypeArray: [],
        contractType: undefined, // 合同类型
        drafterDepartId: undefined, // 部门ID
        currency: undefined, // 币种
        partnerNames: undefined, // 合作方名称
        dates: [dayjs().subtract(1, 'month').valueOf(), dayjs().valueOf()] // 日期
      },
      status: {
        1: 'warning',
        2: 'exception',
        3: 'success'
      }
    }
  },
  mounted() {
    this.getList()
    this.getContractType()
  },
  methods: {
    /** 查询合同类型 */
    getContractType() {
      getContractType().then((response) => {
        this.contractTypeOptions = response.data
      })
    },
    // 表单重置
    resetCoordinationForm() {
      this.coordinationForm = {
        initRemark: '',
        contractCollaboratorsArray: []
      }
      this.resetForm('coordinationForm')
    },
    refresh() {
      this.showApplyForm = false
      this.handleQuery()
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.queryParams.pageNum = 1
      this.queryParams.drafterDepartId = this.$refs.ComSelectDept.getValue(true)
      if (this.queryParams.contractTypeArray && this.queryParams.contractTypeArray.length) {
        this.queryParams.contractType = this.queryParams.contractTypeArray[this.queryParams.contractTypeArray.length - 1]
      }

      this.getList()
    },
    async getList() {
      const { data } = await getContractPartner({ ...this.queryParams })
      const outAmountList = toEchartsDatat(data.outAmountList, '合同应付金额')
      const outRealAmountList = toEchartsDatat(data.outRealAmountList, '合同已付金额')
      // const outRetainAmountList = toEchartsDatat(data.outRetainAmountList, '合同未付款金额')
      const labels = new Set([...outAmountList.keys, ...outRealAmountList.keys])
      const yAxisData = [...labels]
      const seriesData = [outAmountList.values, outRealAmountList.values]
      this.$refs.R1C1.initBar1(yAxisData, seriesData)
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm('queryForm')
      this.queryParams.contractType = undefined
      this.queryParams.contractTypeArray = undefined
      this.handleQuery()
    },
    format(percentage) {
      return `${percentage}次`
    }
  }
}
</script>
<style lang="scss" scoped>
::v-deep {
  .el-progress-bar__outer {
  }

  .el-progress-bar__inner, .el-progress-bar__outer {
    border-radius: 0;
  }
}

.report-tpl-list {
  display: flex;
  align-items: center;
  padding: 10px;

  .title {
    color: #999;
    font-size: 14px;
  }

  .serial {
    border-radius: 100px;
    background: #0a84ff;
    height: 38px;
    width: 38px;
    display: flex;
    justify-content: center;
    align-items: center;
    color: #FFFFFF;
    overflow: hidden;
  }
}

.report-tpl-list:nth-child(1) {
  .serial {
    background: #67c23a;

  }

  ::v-deep {
    .el-progress-bar__inner {
      background: #67c23a;
    }
  }
}

.report-tpl-list:nth-child(2) {
  .serial {
    background: #e6a23c;

  }

  ::v-deep {
    .el-progress-bar__inner {
      background: #e6a23c;
    }
  }
}

.report-tpl-list:nth-child(3) {
  .serial {
    background: #f56c6c;

  }

  ::v-deep {
    .el-progress-bar__inner {
      background: #f56c6c;
    }
  }
}
</style>
