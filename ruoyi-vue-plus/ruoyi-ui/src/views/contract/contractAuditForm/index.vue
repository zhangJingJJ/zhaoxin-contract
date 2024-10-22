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
          label-width="68px"
        >
          <el-col :span="6">
            <el-form-item label="合同id" prop="contractId">
              <el-input
                v-model="queryParams.contractId"
                placeholder="请输入合同id"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="我方主体" prop="subjects">
              <el-input
                v-model="queryParams.subjects"
                placeholder="请输入我方主体"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合作方" prop="partners">
              <el-input
                v-model="queryParams.partners"
                placeholder="请输入合作方"
                clearable
                @keyup.enter.native="handleQuery"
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
            <el-form-item label="币种" prop="currencyName">
              <el-input
                v-model="queryParams.currencyName"
                placeholder="请输入币种"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合同金额" prop="amount">
              <el-input
                v-model="queryParams.amount"
                placeholder="请输入合同金额"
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
            <el-form-item label="所属项目" prop="projectId">
              <el-input
                v-model="queryParams.projectId"
                placeholder="请输入所属项目"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="生效时间" prop="effectiveTime">
              <el-date-picker
                v-model="queryParams.effectiveTime"
                clearable
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="请选择生效时间"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="截止时间" prop="endTime">
              <el-date-picker
                v-model="queryParams.endTime"
                clearable
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="请选择截止时间"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <!-- <el-form-item label="盖章顺序" prop="stampOrder">
              <el-select
                v-model="queryParams.stampOrder"
                placeholder="请选择盖章顺序"
                clearable
              >
                <el-option
                  v-for="dict in dict.type.CONTRACT_STAMP_ORDER"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item> -->
          </el-col>
          <el-col :span="6">
            <el-form-item label="印章类型" prop="stampType">
              <el-select
                v-model="queryParams.stampType"
                placeholder="请选择印章类型"
                clearable
              >
                <el-option
                  v-for="dict in dict.type.SEAL_TYPE"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="备注" prop="remarks">
              <el-input
                v-model="queryParams.remarks"
                placeholder="请输入备注"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="扩展表单配置" prop="extForm">
              <el-input
                v-model="queryParams.extForm"
                placeholder="请输入扩展表单配置"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="扩展表单字段" prop="extData">
              <el-input
                v-model="queryParams.extData"
                placeholder="请输入扩展表单字段"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="申请人" prop="applyUserId">
              <el-input
                v-model="queryParams.applyUserId"
                placeholder="请输入申请人"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="申请部门" prop="applyDept">
              <el-input
                v-model="queryParams.applyDept"
                placeholder="请输入申请部门"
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
                v-hasPermi="['contract:contractAuditForm:add']"
                type="primary"
                plain
                icon="el-icon-plus"
                size="mini"
                @click="handleAdd"
              >新增</el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button
                v-hasPermi="['contract:contractAuditForm:edit']"
                type="success"
                plain
                icon="el-icon-edit"
                size="mini"
                :disabled="single"
                @click="handleUpdate"
              >修改</el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button
                v-hasPermi="['contract:contractAuditForm:remove']"
                type="danger"
                plain
                icon="el-icon-delete"
                size="mini"
                :disabled="multiple"
                @click="handleDelete"
              >删除</el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button
                v-hasPermi="['contract:contractAuditForm:export']"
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
          :has-c="true"
          :has-no="true"
          :data="contractAuditFormList"
          @selection-change="handleSelectionChange"
        >
          <el-table-column v-if="true" label="id" align="center" prop="id" />
          <el-table-column label="合同id" align="center" prop="contractId" />
          <el-table-column label="我方主体" align="center" prop="subjects" />
          <el-table-column label="合作方" align="center" prop="partners" />
          <el-table-column label="币种" align="center" prop="currency">
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.CONTRACT_CURRENCY"
                :value="scope.row.currency"
              />
            </template>
          </el-table-column>
          <el-table-column label="币种" align="center" prop="currencyName" />
          <el-table-column label="合同金额" align="center" prop="amount" />
          <el-table-column label="收支类型" align="center" prop="inouttype">
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.CONTRACT_IN_OUT_CASH"
                :value="scope.row.inouttype"
              />
            </template>
          </el-table-column>
          <el-table-column label="所属项目" align="center" prop="projectId" />
          <el-table-column
            label="生效时间"
            align="center"
            prop="effectiveTime"
            width="180"
          >
            <template slot-scope="scope">
              <span>{{
                parseTime(scope.row.effectiveTime, "{y}-{m}-{d}")
              }}</span>
            </template>
          </el-table-column>
          <el-table-column
            label="截止时间"
            align="center"
            prop="endTime"
            width="180"
          >
            <template slot-scope="scope">
              <span>{{ parseTime(scope.row.endTime, "{y}-{m}-{d}") }}</span>
            </template>
          </el-table-column>
          <!-- <el-table-column label="盖章顺序" align="center" prop="stampOrder">
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.CONTRACT_STAMP_ORDER"
                :value="scope.row.stampOrder"
              />
            </template>
          </el-table-column> -->
          <el-table-column label="印章类型" align="center" prop="stampType">
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.SEAL_TYPE"
                :value="scope.row.stampType"
              />
            </template>
          </el-table-column>
          <el-table-column label="备注" align="center" prop="remarks" />
          <el-table-column label="扩展表单配置" align="center" prop="extForm" />
          <el-table-column label="扩展表单字段" align="center" prop="extData" />
          <el-table-column label="申请人" align="center" prop="applyUserId" />
          <el-table-column label="申请部门" align="center" prop="applyDept" />
          <el-table-column label="租户id" align="center" prop="tenantId" />
          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
          >
            <template slot-scope="scope">
              <el-button
                v-hasPermi="['contract:contractAuditForm:edit']"
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
              >修改</el-button>
              <el-button
                v-hasPermi="['contract:contractAuditForm:remove']"
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDelete(scope.row)"
              >删除</el-button>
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
    <!-- 添加或修改合同审批单对话框 -->
    <el-dialog
      :title="title"
      :visible.sync="open"
      width="500px"
      append-to-body
      :close-on-click-modal="false"
      class="Jdialog Jdialog_center"
    >
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="合同id" prop="contractId">
          <el-input
            v-model="form.contractId"
            placeholder="请输入合同id"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="我方主体" prop="subjects">
          <el-input
            v-model="form.subjects"
            placeholder="请输入我方主体"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="合作方" prop="partners">
          <el-input
            v-model="form.partners"
            placeholder="请输入合作方"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="币种" prop="currency">
          <el-select v-model="form.currency" placeholder="请选择币种">
            <el-option
              v-for="dict in dict.type.CONTRACT_CURRENCY"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="币种" prop="currencyName">
          <el-input
            v-model="form.currencyName"
            placeholder="请输入币种"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="合同金额" prop="amount">
          <el-input
            v-model="form.amount"
            placeholder="请输入合同金额"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="收支类型" prop="inouttype">
          <el-select v-model="form.inouttype" placeholder="请选择收支类型">
            <el-option
              v-for="dict in dict.type.CONTRACT_IN_OUT_CASH"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="所属项目" prop="projectId">
          <el-input
            v-model="form.projectId"
            placeholder="请输入所属项目"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="生效时间" prop="effectiveTime">
          <el-date-picker
            v-model="form.effectiveTime"
            clearable
            type="datetime"
            value-format="yyyy-MM-dd HH:mm:ss"
            placeholder="请选择生效时间"
          />
        </el-form-item>
        <el-form-item label="截止时间" prop="endTime">
          <el-date-picker
            v-model="form.endTime"
            clearable
            type="datetime"
            value-format="yyyy-MM-dd HH:mm:ss"
            placeholder="请选择截止时间"
          />
        </el-form-item>
        <el-form-item label="盖章顺序">
          <el-radio-group v-model="form.stampOrder">
            <el-radio
              v-for="dict in dict.type.CONTRACT_STAMP_ORDER"
              :key="dict.value"
              :label="dict.value"
            >{{ dict.label }}</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="印章类型" prop="stampType">
          <el-select v-model="form.stampType" placeholder="请选择印章类型">
            <el-option
              v-for="dict in dict.type.SEAL_TYPE"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="备注" prop="remarks">
          <el-input
            v-model="form.remarks"
            type="textarea"
            placeholder="请输入内容"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="扩展表单配置" prop="extForm">
          <el-input
            v-model="form.extForm"
            placeholder="请输入扩展表单配置"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="扩展表单字段" prop="extData">
          <el-input
            v-model="form.extData"
            placeholder="请输入扩展表单字段"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="申请人" prop="applyUserId">
          <el-input
            v-model="form.applyUserId"
            placeholder="请输入申请人"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="申请部门" prop="applyDept">
          <el-input
            v-model="form.applyDept"
            placeholder="请输入申请部门"
            show-word-limit
          />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button
          :loading="buttonLoading"
          type="primary"
          @click="submitForm"
        >确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  listContractAuditForm,
  getContractAuditForm,
  delContractAuditForm,
  addContractAuditForm,
  updateContractAuditForm
} from '@/api/contract/contractAuditForm'
export default {
  dicts: [
    'CONTRACT_CURRENCY',
    'SEAL_TYPE',
    'CONTRACT_IN_OUT_CASH',
    'CONTRACT_STAMP_ORDER'
  ],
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
      // 合同审批单表格数据
      contractAuditFormList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        contractId: undefined,
        subjects: undefined,
        partners: undefined,
        currency: undefined,
        currencyName: undefined,
        amount: undefined,
        inouttype: undefined,
        projectId: undefined,
        effectiveTime: undefined,
        endTime: undefined,
        stampOrder: undefined,
        stampType: undefined,
        remarks: undefined,
        extForm: undefined,
        extData: undefined,
        applyUserId: undefined,
        applyDept: undefined,
        tenantId: undefined
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        id: [{ required: true, message: 'id不能为空', trigger: 'blur' }],
        contractId: [
          { required: true, message: '合同id不能为空', trigger: 'blur' }
        ],
        subjects: [
          { required: true, message: '我方主体不能为空', trigger: 'blur' }
        ],
        partners: [
          { required: true, message: '合作方不能为空', trigger: 'blur' }
        ],
        currency: [
          { required: true, message: '币种不能为空', trigger: 'change' }
        ],
        currencyName: [
          { required: true, message: '币种不能为空', trigger: 'blur' }
        ],
        amount: [
          { required: true, message: '合同金额不能为空', trigger: 'blur' }
        ],
        inouttype: [
          { required: true, message: '收支类型不能为空', trigger: 'change' }
        ],
        projectId: [
          { required: true, message: '所属项目不能为空', trigger: 'blur' }
        ],
        effectiveTime: [
          { required: true, message: '生效时间不能为空', trigger: 'blur' }
        ],
        endTime: [
          { required: true, message: '截止时间不能为空', trigger: 'blur' }
        ],
        stampType: [
          { required: true, message: '印章类型不能为空', trigger: 'change' }
        ],
        remarks: [{ required: true, message: '备注不能为空', trigger: 'blur' }],
        extForm: [
          { required: true, message: '扩展表单配置不能为空', trigger: 'blur' }
        ],
        extData: [
          { required: true, message: '扩展表单字段不能为空', trigger: 'blur' }
        ],
        applyUserId: [
          { required: true, message: '申请人不能为空', trigger: 'blur' }
        ],
        applyDept: [
          { required: true, message: '申请部门不能为空', trigger: 'blur' }
        ],
        delFlag: [
          {
            required: true,
            message: '0 未删除 1 已删除不能为空',
            trigger: 'blur'
          }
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
    /** 查询合同审批单列表 */
    getList() {
      this.loading = true
      listContractAuditForm(this.queryParams).then((response) => {
        this.contractAuditFormList = response.rows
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
        contractId: undefined,
        subjects: undefined,
        partners: undefined,
        currency: undefined,
        currencyName: undefined,
        amount: undefined,
        inouttype: undefined,
        projectId: undefined,
        effectiveTime: undefined,
        endTime: undefined,
        stampOrder: '0',
        stampType: undefined,
        remarks: undefined,
        extForm: undefined,
        extData: undefined,
        applyUserId: undefined,
        applyDept: undefined,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        delFlag: undefined,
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
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加合同审批单'
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true
      this.reset()
      const id = row.id || this.ids
      getContractAuditForm(id).then((response) => {
        this.loading = false
        this.form = response.data
        this.open = true
        this.title = '修改合同审批单'
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs['form'].validate((valid) => {
        if (valid) {
          this.buttonLoading = true
          if (this.form.id != null) {
            updateContractAuditForm(this.form)
              .then((response) => {
                this.$modal.msgSuccess('修改成功')
                this.open = false
                this.getList()
              })
              .finally(() => {
                this.buttonLoading = false
              })
          } else {
            addContractAuditForm(this.form)
              .then((response) => {
                this.$modal.msgSuccess('新增成功')
                this.open = false
                this.getList()
              })
              .finally(() => {
                this.buttonLoading = false
              })
          }
        }
      })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids
      this.$modal
        .confirm('是否确认删除合同审批单编号为"' + ids + '"的数据项？')
        .then(() => {
          this.loading = true
          return delContractAuditForm(ids)
        })
        .then(() => {
          this.loading = false
          this.getList()
          this.$modal.msgSuccess('删除成功')
        })
        .finally(() => {
          this.loading = false
        })
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download(
        'contract/contractAuditForm/export',
        {
          ...this.queryParams
        },
        `contractAuditForm_${new Date().getTime()}.xlsx`
      )
    }
  }
}
</script>
