<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form
          v-show="showSearch"
          ref="queryForm"
          :model="queryParams"
          size="small"
          :inline="true"
          label-width="80px"
        >
          <el-col :span="6">
            <el-form-item label="合同编号" prop="contractCode">
              <el-input
                v-model="queryParams.contractCode"
                placeholder="请输入合同编号"
                maxlength="40"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合同名称" prop="contractName">
              <el-input
                v-model="queryParams.contractName"
                placeholder="请输入合同名称"
                maxlength="40"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合同类型" prop="contractTypeArray">
              <el-cascader
                v-model="queryParams.contractTypeArray"
                :options="contractTypeOptions"
                :props="contractTypeProps"
                placeholder="请选择合同类型"
                clearable
                @change="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合同状态" prop="contractStatus">
              <el-select
                v-model="queryParams.contractStatus"
                placeholder="请选择合同状态"
                multiple
                clearable
                collapse-tags
                @change="handleQuery"
              >
                <el-option
                  v-for="dict in dict.type.CONTRACT_STATUS"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="签约主体" prop="subject">
              <el-input
                v-model="queryParams.subject"
                placeholder="请输入签约主体"
                maxlength="40"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="相对方" prop="partner">
              <el-input
                v-model="queryParams.partner"
                placeholder="请输入相对方"
                maxlength="40"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="收支类型" prop="inouttype">
              <el-select
                v-model="queryParams.inouttype"
                placeholder="请选择收支类型"
                clearable
                @change="handleQuery"
              >
                <el-option
                  v-for="dict in dict.type.CONTRACT_IN_OUT_CASH"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="拟稿人" prop="drafterName">
              <el-input
                v-model="queryParams.drafterName"
                placeholder="请输入拟稿人"
                maxlength="30"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="创建时间" prop="createTimeRange">
              <el-date-picker
                v-model="queryParams.createTimeRange"
                type="daterange"
                range-separator="至"
                start-placeholder="开始日期"
                end-placeholder="结束日期"
                value-format="timestamp"
                :default-time="['00:00:00', '23:59:59']"
                clearable
                @change="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="生效时间" prop="effectiveTimeRange">
              <el-date-picker
                v-model="queryParams.effectiveTimeRange"
                type="daterange"
                range-separator="至"
                start-placeholder="开始日期"
                end-placeholder="结束日期"
                value-format="timestamp"
                :default-time="['00:00:00', '23:59:59']"
                clearable
                @change="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="截止时间" prop="endTimeRange">
              <el-date-picker
                v-model="queryParams.endTimeRange"
                type="daterange"
                range-separator="至"
                start-placeholder="开始日期"
                end-placeholder="结束日期"
                value-format="timestamp"
                :default-time="['00:00:00', '23:59:59']"
                clearable
                @change="handleQuery"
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
        <div class="Jcommon-head">
          <el-row :gutter="10" class="mb8" style="width: 100%">
            <el-col :span="1.5">
              <el-button
                v-hasPermi="['contract:report:list']"
                type="primary"
                plain
                icon="el-icon-download"
                size="mini"
                @click="handleExport"
              >导出</el-button>
            </el-col>
            <right-toolbar
              :show-search.sync="showSearch"
              @queryTable="getList"
            />
          </el-row>
        </div>

        <JTable
          v-loading="loading"
          :has-c="false"
          :has-n-o="true"
          :data="contractBookList"
          @selection-change="handleSelectionChange"
        >
          <el-table-column label="合同名称" align="center" prop="contractName" min-width="180" />
          <el-table-column label="合同编号" align="center" prop="contractCode" min-width="180">
            <template slot-scope="scope">
              <span v-if="scope.row.contractCode">{{ scope.row.contractCode }}</span>
              <span v-else class="muted">合同审批通过后生成</span>
            </template>
          </el-table-column>
          <el-table-column label="签约主体" align="center" prop="subjectNames" min-width="180" show-overflow-tooltip />
          <el-table-column label="相对方" align="center" prop="partnerNames" min-width="180" show-overflow-tooltip />
          <el-table-column label="合同类型" align="center" prop="contractTypeName" min-width="140" />
          <el-table-column label="合同状态" align="center" prop="contractStatus" width="110">
            <template slot-scope="scope">
              <dict-tag :options="dict.type.CONTRACT_STATUS" :value="scope.row.contractStatus" />
            </template>
          </el-table-column>
          <el-table-column label="收支类型" align="center" prop="inouttype" width="110">
            <template slot-scope="scope">
              <dict-tag :options="dict.type.CONTRACT_IN_OUT_CASH" :value="getField(scope.row, 'inouttype')" />
            </template>
          </el-table-column>
          <el-table-column label="合同金额" align="right" prop="amount" width="140">
            <template slot-scope="scope">
              <span>{{ formatAmount(getField(scope.row, 'amount')) }}</span>
            </template>
          </el-table-column>
          <el-table-column label="币种" align="center" prop="currency" width="100">
            <template slot-scope="scope">
              <dict-tag :options="dict.type.CONTRACT_CURRENCY" :value="getField(scope.row, 'currency')" />
            </template>
          </el-table-column>
          <el-table-column label="生效时间" align="center" prop="effectiveTime" width="120">
            <template slot-scope="scope">
              <span>{{ parseTime(getField(scope.row, 'effectiveTime'), '{y}-{m}-{d}') }}</span>
            </template>
          </el-table-column>
          <el-table-column label="截止时间" align="center" prop="endTime" width="120">
            <template slot-scope="scope">
              <span>{{ parseTime(getField(scope.row, 'endTime'), '{y}-{m}-{d}') }}</span>
            </template>
          </el-table-column>
          <el-table-column label="审批通过时间" align="center" prop="contractApprovePassTime" width="150">
            <template slot-scope="scope">
              <span>{{ parseTime(scope.row.contractApprovePassTime, '{y}-{m}-{d}') }}</span>
            </template>
          </el-table-column>
          <el-table-column label="档案" align="center" prop="archivesName" min-width="150" show-overflow-tooltip />
          <el-table-column label="拟稿人" align="center" prop="drafterName" width="110" />
          <el-table-column label="负责人" align="center" prop="contractChargeName" width="110" />
          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
            fixed="right"
            width="110"
          >
            <template slot-scope="scope">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-search"
                @click="showContract(scope.row)"
              >查看</el-button>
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
    <contract-info-dialog ref="triggerContractDialog" />
  </div>
</template>

<script>
import { listContractBook } from '@/api/contract/book'
import { getContractTypeEnable } from '@/api/conf/contractType'
import contractInfoDialog from '@/views/components/BizDialog/ContractInfoDialog/index.vue'

export default {
  name: 'ContractBook',
  dicts: ['CONTRACT_STATUS', 'CONTRACT_IN_OUT_CASH', 'CONTRACT_CURRENCY'],
  components: { contractInfoDialog },
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      contractBookList: [],
      contractTypeOptions: [],
      contractTypeProps: {
        children: 'children',
        value: 'id',
        label: 'name',
        checkStrictly: false
      },
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        contractCode: undefined,
        contractName: undefined,
        contractType: undefined,
        contractTypeArray: undefined,
        contractStatus: [],
        subject: undefined,
        partner: undefined,
        inouttype: undefined,
        drafterName: undefined,
        createTimeRange: [],
        effectiveTimeRange: [],
        endTimeRange: []
      }
    }
  },
  created() {
    this.getContractType()
    this.getList()
  },
  methods: {
    getContractType() {
      getContractTypeEnable().then((response) => {
        this.contractTypeOptions = response.data
      })
    },
    getList() {
      this.loading = true
      listContractBook(this.buildQueryParams()).then((response) => {
        this.contractBookList = response.rows
        this.total = response.total
        this.loading = false
      }).catch(() => {
        this.loading = false
      })
    },
    buildQueryParams() {
      const params = { ...this.queryParams }
      params.contractType = params.contractTypeArray && params.contractTypeArray.length
        ? JSON.stringify(params.contractTypeArray)
        : undefined
      return params
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.resetForm('queryForm')
      this.queryParams.contractType = undefined
      this.queryParams.contractTypeArray = undefined
      this.queryParams.contractStatus = []
      this.queryParams.createTimeRange = []
      this.queryParams.effectiveTimeRange = []
      this.queryParams.endTimeRange = []
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.ids = selection.map((item) => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    showContract(row) {
      this.$refs.triggerContractDialog.show(row.id)
    },
    handleExport() {
      this.download(
        'contract/book/export',
        this.buildQueryParams(),
        `合同台账_${new Date().getTime()}.xlsx`
      )
    },
    getField(row, field) {
      if (row[field] !== undefined && row[field] !== null && row[field] !== '') {
        return row[field]
      }
      return row.auditForm ? row.auditForm[field] : undefined
    },
    formatAmount(value) {
      if (value === undefined || value === null || value === '') {
        return '-'
      }
      const number = Number(value)
      if (Number.isNaN(number)) {
        return value
      }
      return number.toLocaleString('zh-CN', {
        minimumFractionDigits: 2,
        maximumFractionDigits: 2
      })
    }
  }
}
</script>

<style lang="scss" scoped>
.muted {
  color: #c0c4cc;
}
</style>
