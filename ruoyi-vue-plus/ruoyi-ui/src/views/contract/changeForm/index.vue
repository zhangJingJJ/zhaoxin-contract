<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form v-show="showSearch" ref="queryForm" :model="queryParams" size="small" :inline="true" label-width="80px">
          <el-col :span="6">
            <el-form-item label="合同编号" prop="contractCode">
              <el-input
                v-model="queryParams.contractCode"
                placeholder="请输入合同编号"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合同名" prop="contractName">
              <el-input
                v-model="queryParams.contractName"
                placeholder="请输入合同名"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item>
              <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
              <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
            </el-form-item>
          </el-col>
        </el-form>
      </el-row>
      <div class="Jcommon-layout-main Jflex-main">
        <JTable v-loading="loading" :has-c="false" :has-n-o="true" :data="contractDraftList" @selection-change="handleSelectionChange">
          <el-table-column label="合同名称" align="center" prop="contractName" width="180" />
          <el-table-column label="合同编号" align="center" prop="contractCode" width="180" />
          <el-table-column label="合作方" align="center" prop="auditForm.partnerNames" />
          <el-table-column label="生效时间" align="center">
            <template slot-scope="scope">
              {{ parseTime(scope.row.effectiveTime, '{y}-{m}-{d}') }}
            </template>
          </el-table-column>
          <el-table-column label="截止时间" align="center">
            <template slot-scope="scope">
              {{ parseTime(scope.row.endTime, '{y}-{m}-{d}') }}
            </template>
          </el-table-column>
          <el-table-column label="合同状态" align="center" prop="contractStatus">
            <template slot-scope="scope">
              <el-tag> {{ getContractStatusLabel(scope.row.contractStatus) }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="合同负责人" align="center" prop="contractChargeName">
            <template slot-scope="scope">
              {{ scope.row.contractChargeName }}
            </template>
          </el-table-column>
          <el-table-column label="变更状态" align="center" prop="contractChangeStatus">
            <template slot-scope="scope">
              <el-tag v-if="scope.row.contractChangeStatus == '1'">
                变更中
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="200">
            <template slot-scope="scope">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                :disabled="scope.row.contractChangeStatus == '1'"
                @click="showApply(scope.row)"
              >申请变更</el-button>
              <el-button
                size="mini"
                type="text"
                icon="el-icon-share"
                :disabled="scope.row.contractChangeStatus != '1'"
                @click="showDetail(scope.row)"
              >查看变更</el-button>
            </template>
          </el-table-column>
        </JTable>

        <pagination
          v-show="total>0"
          :total="total"
          :page.sync="queryParams.pageNum"
          :limit.sync="queryParams.pageSize"
          @pagination="getList"
        />
      </div>
    </div>
    <apply-form
      v-if="showApplyForm"
      ref="applyForm"
      @close="showApplyForm = false"
      @refresh="refresh"
    />
    <detail-form
      v-if="showDetailForm"
      ref="detailForm"
      @close="showDetailForm = false"
      @refresh="refresh"
    />
  </div>
</template>

<script>
import { listChangeContract } from '@/api/contract/changeForm'
import applyForm from './apply.vue'
import detailForm from './detail.vue'
export default {
  components: { applyForm, detailForm },
  dicts: ['CONTRACT_STATUS'],
  data() {
    return {
      // 合同类型
      contractTypeOptions: [],
      contractType: [],
      // 按钮loading
      buttonLoading: false,
      selectedFiles: [],
      // 遮罩层
      loading: true,
      showApplyForm: false,
      showDetailForm: false,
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
        contractName: undefined,
        contractCode: undefined
      },
      // 表单参数
      form: {}
    }
  },
  created() {
    if (this.$route.query.contractCode) {
      this.queryParams.contractCode = this.$route.query.contractCode
    }
    this.loading = false
    this.getList()
  },
  methods: {
    // 显示合同变更申请表
    showApply(row) {
      this.showApplyForm = true
      this.$nextTick(() => {
        this.$refs.applyForm.init(row.id)
      })
    },
    // 显示合同变更单
    showDetail(row) {
      this.showDetailForm = true
      this.$nextTick(() => {
        this.$refs.detailForm.init(row.id, row.changeId)
      })
    },
    /** 查询合同草拟列表 */
    getList() {
      this.loading = true
      listChangeContract(this.queryParams).then(response => {
        this.contractDraftList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    refresh() {
      this.showApplyForm = false
      this.getList()
    },
    getContractStatusLabel(val) {
      for (var i = 0; i < this.dict.type.CONTRACT_STATUS.length; i++) {
        const obj = this.dict.type.CONTRACT_STATUS[i]
        if (obj.value == val) {
          return obj.label
        }
      }
    },
    // 表单重置
    reset() {
      this.form = {
        id: undefined
      }
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.$refs['queryForm'].validate(valid => {
        if (valid) {
          this.queryParams.pageNum = 1
          this.getList()
        }
      })
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm('queryForm')
      this.queryParams.contractCode = undefined
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd(row) {
      this.reset()
      this.open = true
      this.form.contractDraftId = row.id
    }
  }
}
</script>
