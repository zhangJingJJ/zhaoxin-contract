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
          <el-form-item label="申请时间" prop="createTimeRange">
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
      <JTable
        v-loading="loading"
        :has-c="false"
        :has-no="true"
        :data="saelNotesList"
        @selection-change="handleSelectionChange"
      >
        <el-table-column label="合同名称" align="center" prop="contractName" />
        <el-table-column label="合同编号" align="center" prop="contractCode" />
        <el-table-column label="合作方" align="center" prop="partnerNames" />
        <el-table-column
          label="合同类型"
          align="center"
          prop="contractTypeName"
        />
        <el-table-column label="申请人" align="center" prop="applicantName" />
        <el-table-column
          label="申请时间"
          align="center"
          prop="createTime"
          width="180"
        >
          <template slot-scope="scope">
            <span>{{
              parseTime(scope.row.createTime, "{y}-{m}-{d} {h}:{i}:{s}")
            }}</span>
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
        <el-table-column label="签署状态" align="center" prop="sealSignStatus">
          <template slot-scope="scope">
            <dict-tag
              :options="dict.type.CONTRACT_SEAL_STATUS"
              :value="scope.row.sealSignStatus"
            />
          </template>
        </el-table-column>
        <el-table-column
          label="操作"
          align="center"
          class-name="small-padding fixed-width"
          width="160"
        >
          <template slot-scope="scope">
            <template v-if="scope.row.applyType == '0'">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-search"
                @click="showContract(scope.row)"
              >查看合同</el-button>
            </template>
            <template v-if="scope.row.applyType == '1'">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-search"
                @click="showChange(scope.row)"
              >查看变更单</el-button>
            </template>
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
    <contractInfo-dialog ref="triggerContractDialog" />
    <detail-form
      v-if="showDetailForm"
      ref="detailForm"
      @close="showDetailForm = false"
    />
  </div>
</template>

<script>
import { listSaelNotes } from '@/api/contract/contractIParticipateIn'
import contractInfoDialog from '@/views/components/BizDialog/ContractInfoDialog/index.vue'
import detailForm from '@/views/contract/changeForm/detail.vue'

export default {
  dicts: ['CONTRACT_SEAL_STATUS', 'CONTRACT_CHANGE_TYPE'],
  name: 'SaelNotes',
  components: { contractInfoDialog, detailForm },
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
      showDetailForm: false,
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
    showContract(row) {
      this.$refs.triggerContractDialog.show(row.contractDraftId)
    },
    showChange(row) {
      this.showDetailForm = true
      this.$nextTick(() => {
        this.$refs.detailForm.init(row.contractDraftId, row.changeId)
      })
    },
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
    }
  }
}
</script>
