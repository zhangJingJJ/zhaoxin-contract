<template>
  <div class="Jcommon-layout-center">
    <el-row class="Jcommon-search-box" :gutter="16">
      <el-form
        v-show="showSearch"
        ref="queryForm"
        :model="queryParams"
        size="small"
        :inline="true"
        label-width="68px"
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
              placeholder="请输入合同名"
              maxlength="40"
              clearable
              @keyup.enter.native="handleQuery"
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
              v-hasPermi="['contract:saelNotes:export']"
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
        :has-no="true"
        :data="saelNotesList"
        @selection-change="handleSelectionChange"
      >
        <el-table-column label="合同名称" align="center" prop="contractName" min-width="150" />
        <el-table-column label="合同编号" align="center" prop="contractCode" min-width="150" />
        <el-table-column
          label="我方主体"
          align="center"
          prop="signingSubjectName"
          min-width="150"
        />
        <el-table-column
          label="合作方"
          align="center"
          prop="partnerNames"
          min-width="190px"
        />
        <el-table-column label="申请人" align="center" prop="applicantName" />
        <el-table-column label="申请类型" align="center" prop="applyType">
          <template slot-scope="scope">
            <dict-tag
              :options="dict.type.APPLY_TYPE"
              :value="scope.row.applyType"
            />
          </template>
        </el-table-column>
        <el-table-column label="用印类型" align="center" prop="sealTypeName">
          <template slot-scope="scope">
            <dict-tag
              :options="dict.type.SEAL_TYPE"
              :value="scope.row.sealTypeName"
            />
          </template>
        </el-table-column>
        <el-table-column label="变更状态" align="center" prop="changeType">
          <template slot-scope="scope">
            <dict-tag
              :options="dict.type.CONTRACT_CHANGE_TYPE"
              :value="scope.row.changeType"
            />
          </template>
        </el-table-column>
        <el-table-column label="是否签署" align="center" prop="sealSignStatus">
          <template slot-scope="scope">
            <dict-tag
              :options="dict.type.CONTRACT_SEAL_STATUS"
              :value="scope.row.sealSignStatus"
            />
          </template>
        </el-table-column>
        <el-table-column
          label="盖章人"
          align="center"
          prop="sealStampedName"
        />
        <el-table-column
          label="拒绝原因"
          align="center"
          prop="sealSignRefuseReason"
          min-width="150px"
        />
        <el-table-column
          label="用印登记时间"
          align="center"
          prop="sealUseTime"
          width="180"
        >
          <template slot-scope="scope">
            <span>{{
              parseTime(scope.row.sealUseTime, "{y}-{m}-{d} {h}:{i}:{s}")
            }}</span>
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
</template>

<script>
import { listSaelNotes } from '@/api/contract/saelNotes'

export default {
  dicts: ['CONTRACT_SEAL_STATUS', 'APPLY_TYPE', 'CONTRACT_CHANGE_TYPE', 'SEAL_TYPE'],
  name: 'SaelNotes',
  data() {
    return {
      // 按钮loading
      buttonLoading: false,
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
      // 合同用印记录表格数据
      saelNotesList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        contractCode: undefined,
        contractName: undefined,
        confSealId: undefined,
        sealUseTime: undefined,
        sealSignStatus: undefined,
        sealSignRefuseReason: undefined,
        signingSubjectName: undefined,
        signingSubjectId: undefined,
        sealApplicantName: undefined,
        sealApplicantId: undefined,
        remarks: undefined,
        tenantId: undefined
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        id: [{ required: true, message: '主键不能为空', trigger: 'blur' }],
        contractDraftId: [
          { required: true, message: '合同id不能为空', trigger: 'blur' }
        ],
        contractSealId: [
          { required: true, message: '用印申请id不能为空', trigger: 'blur' }
        ],
        confSealId: [
          { required: true, message: '印章id不能为空', trigger: 'blur' }
        ],
        tenantId: [
          { required: true, message: '租户id不能为空', trigger: 'blur' }
        ]
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    /** 查询合同用印记录列表 */
    getList() {
      this.loading = true
      listSaelNotes(this.queryParams).then((response) => {
        this.saelNotesList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.form = {
        id: undefined,
        contractDraftId: undefined,
        contractSealId: undefined,
        confSealId: undefined,
        sealUseTime: undefined,
        sealSignStatus: '0',
        sealSignRefuseReason: undefined,
        signingSubjectName: undefined,
        signingSubjectId: undefined,
        sealApplicantName: undefined,
        sealApplicantId: undefined,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        delFlag: undefined,
        remarks: undefined,
        tenantId: undefined
      }
      this.resetForm('form')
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
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map((item) => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download(
        'contract/saelNotes/export',
        {
          ...this.queryParams
        },
        `用印记录_${new Date().getTime()}.xlsx`
      )
    }
  }
}
</script>
