<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row v-show="showSearch" class="Jcommon-search-box" :gutter="16">
        <el-form
          ref="queryForm"
          :model="queryParams"
          size="small"
          :inline="true"

          label-width="90px"
        >

          <el-col :span="5" style="height:47px;">
            <el-form-item label="合同名" prop="contractName">
              <el-input
                v-model="queryParams.contractName"
                placeholder="请输入..."
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="5" style="height:47px;">
            <el-form-item label="合同编号" prop="contractCode">
              <el-input
                v-model="queryParams.contractCode"
                placeholder="请输入..."
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>

          <el-col :span="5" style="height:47px;">
            <el-form-item label="合作方名称" prop="contractCounterpartName">
              <el-input
                v-model="queryParams.contractCounterpartName"
                placeholder="请输入..."
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>

          <el-col :span="5" style="height:47px;">
            <el-form-item label="评分等级" prop="totalRange">
              <el-select
                v-model="queryParams.totalRange"
                placeholder="请选择..."
                clearable
                @change="handleQuery"
              >
                <el-option
                  v-for="dict in [{label:'全部',value:undefined},{label:'0~3分',value:'0'},{label:'3~4分',value:'1'},{label:'4~5分',value:'2'}]"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <!-- <el-col :span="5" style="height:47px;">
            <el-form-item label="评价年份" prop="year">
              <el-date-picker
                v-model="queryParams.year"
                type="year"
                placeholder="评价年份"
                value-format="yyyy"
                clearable
              >
              </el-date-picker>
            </el-form-item>
          </el-col> -->
          <!-- <el-col :span="5" style="height:47px;">
            <el-form-item label="创建时间" prop="createTimeRange">
              <el-date-picker
                v-model="queryParams.createTimeRange"
                type="daterange"
                range-separator="至"
                start-placeholder="生效日期"
                end-placeholder="结束日期"
                value-format="timestamp"
                clearable
              >
              </el-date-picker>
            </el-form-item>
          </el-col> -->

          <el-col :span="4" style="height:47px;">
            <el-form-item>
              <el-button
                type="primary"
                icon="el-icon-search"
                size="mini"
                @click="handleQuery"
              >搜索</el-button>
              <el-button
                icon="el-icon-refresh"
                size="mini"
                @click="resetQuery"
              >重置</el-button>
            </el-form-item>
          </el-col>
        </el-form>
      </el-row>
      <div class="Jcommon-layout-main Jflex-main">
        <el-tabs v-model="queryParams.status" style="padding-left: 15px;" @tab-click="handleQuery">
          <el-tab-pane label="待评价" name="0" />
          <el-tab-pane label="已评价" name="1" />
        </el-tabs>

        <JTable
          v-loading="loading"
          :has-c="false"
          :has-n-o="true"
          :data="contractDraftList"
        >
          <el-table-column
            label="合作方名称"
            prop="contractCounterpartName"
            align="center"
          />
          <el-table-column
            label="合同名"
            prop="contractName"
            align="center"
          />
          <el-table-column
            label="合同编号"
            prop="contractCode"
            align="center"
          />
          <el-table-column
            label="合同负责人"
            prop="contractChargeName"
            align="center"
          />
          <el-table-column
            label="评价年份"
            align="center"
            prop="year"
            width="100"
          />
          <!-- <el-table-column
            label="采购次数"
            align="center"
            prop="num"
          /> -->
          <template v-if="queryParams.status==1">
            <el-table-column
              label="响应速率"
              align="center"
              prop="speed"
            />
            <el-table-column
              label="服务评价"
              align="center"
              prop="service"
            />
            <el-table-column
              label="履约能力"
              align="center"
              prop="quality"
            />
            <el-table-column
              label="综合评分"
              align="center"
              prop="total"
            />
            <el-table-column
              label="评价人"
              align="center"
              :width="100"
              prop="evalUserName"
            />
            <el-table-column
              label="评价时间"
              align="center"
              :width="150"
              prop="evalTime"
            />
            <el-table-column
              label="备注"
              align="center"
              :width="150"
              prop="remark"
            />
          </template>
          <el-table-column
            v-if="queryParams.status==0"
            label="操作"
            align="center"
            width="100"
          >
            <template v-if="queryParams.status==0" slot-scope="scope">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-finished"
                @click="onRating(scope.row)"
              >评分</el-button>
            </template>
          </el-table-column>
        </JTable>

        <pagination
          v-show="total > 0"
          :total="total"
          :page.sync="queryParams.pageNum"
          :limit.sync="queryParams.pageSize"
          @pagination="getList"
        />
      </div>
    </div>
    <SRForm ref="SRForm" @refresh="handleQuery" />
  </div>
</template>

<script>

import { getContractType } from '@/api/conf/contractType'
import { getEvaluate } from '@/api/contract/supplier'
export default {
  components: { SRForm: () => import('./SRForm') },
  dicts: ['CONTRACT_IN_OUT_CASH', 'CONTRACT_STATUS'],
  data() {
    return {
      tabs: 'tab1',
      // 按钮loading
      buttonLoading: false,
      // 合同类型
      contractTypeOptions: [],
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 合同草拟表格数据
      contractDraftList: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        createTimeRange: undefined,
        totalRange: undefined,
        year: undefined,
        contractCounterpartName: undefined,
        status: 0,
        contractName: undefined,
        contractCode: undefined
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    onRating({ id, contractCounterpartName }) {
      this.$refs.SRForm.open({ id, contractCounterpartName })
    },
    /** 查询合同草拟列表 */
    getList() {
      this.loading = true
      getEvaluate(this.queryParams).then((response) => {
        this.contractDraftList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    /** 查询合同类型 */
    getContractType() {
      getContractType().then((response) => {
        this.contractTypeOptions = response.data
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },

    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm('queryForm')
      this.handleQuery()
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download(
        'contract/contractBook/export',
        {
          ...this.queryParams
        },
        `合同报表_${new Date().getTime()}.xlsx`
      )
    },
    /** 查看合同明细 */
    handleContractView(row) {
      this.$refs.ContractInfo.open({ contractId: row.id, contractName: row.contractName, contractCode: row.contractCode })
    }
  }
}
</script>
