<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form v-show="showSearch" ref="queryForm" :model="queryParams" size="small" :inline="true" label-width="68px">
          <el-col :span="6">
            <el-form-item label="用印时间" prop="sealUseTime">
              <el-date-picker
                v-model="queryParams.sealUseTime"
                clearable
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="请选择用印时间"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="印章签署状态 0 待签署 1 确认签署 2 拒绝签署" prop="sealSignStatus">
              <el-select v-model="queryParams.sealSignStatus" placeholder="请选择印章签署状态 0 待签署 1 确认签署 2 拒绝签署" clearable>
                <el-option
                  v-for="dict in dict.type.CONTRACT_SEAL_STATUS"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="租户id" prop="tenantId">
              <el-input
                v-model="queryParams.tenantId"
                placeholder="请输入租户id"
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
        <div class="Jcommon-head">
          <el-row :gutter="10" class="mb8" style="width:100%;">
            <el-col :span="1.5">
              <el-button
                v-hasPermi="['contract:saelNotes:add']"
                type="primary"
                plain
                icon="el-icon-plus"
                size="mini"
                @click="handleAdd"
              >新增</el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button
                v-hasPermi="['contract:saelNotes:edit']"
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
                v-hasPermi="['contract:saelNotes:remove']"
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
                v-hasPermi="['contract:saelNotes:export']"
                type="primary"
                plain
                icon="el-icon-download"
                size="mini"
                @click="handleExport"
              >导出</el-button>
            </el-col>
            <right-toolbar :show-search.sync="showSearch" @queryTable="getList" />
          </el-row>
        </div>

        <JTable v-loading="loading" :has-c="false" :has-no="true" :data="saelNotesList" @selection-change="handleSelectionChange">
          <el-table-column v-if="true" label="主键" align="center" prop="id" />
          <el-table-column label="合同id" align="center" prop="contractDraftId" />
          <el-table-column label="用印申请id" align="center" prop="contractSealId" />
          <el-table-column label="印章id" align="center" prop="confSealId" />
          <el-table-column label="用印时间" align="center" prop="sealUseTime" width="180">
            <template slot-scope="scope">
              <span>{{ parseTime(scope.row.sealUseTime, '{y}-{m}-{d}') }}</span>
            </template>
          </el-table-column>
          <el-table-column label="印章签署状态 0 待签署 1 确认签署 2 拒绝签署" align="center" prop="sealSignStatus" />
          <el-table-column label="印章拒绝签署原因" align="center" prop="sealSignRefuseReason" />
          <el-table-column label="签约主体名称" align="center" prop="signingSubjectName" />
          <el-table-column label="签约主体id" align="center" prop="signingSubjectId" />
          <el-table-column label="用印申请人名称" align="center" prop="sealApplicantName" />
          <el-table-column label="用印申请人id" align="center" prop="sealApplicantId" />
          <el-table-column label="备注" align="center" prop="remarks" />
          <el-table-column label="租户id" align="center" prop="tenantId" />
          <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
            <template slot-scope="scope">
              <el-button
                v-hasPermi="['contract:saelNotes:edit']"
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
              >修改</el-button>
              <el-button
                v-hasPermi="['contract:saelNotes:remove']"
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDelete(scope.row)"
              >删除</el-button>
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
    <!-- 添加或修改合同用印记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body :close-on-click-modal="false" class="Jdialog Jdialog_center">
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="用印时间" prop="sealUseTime">
          <el-date-picker
            v-model="form.sealUseTime"
            clearable
            type="datetime"
            value-format="yyyy-MM-dd HH:mm:ss"
            placeholder="请选择用印时间"
          />
        </el-form-item>
        <el-form-item label="印章签署状态 0 待签署 1 确认签署 2 拒绝签署">
          <el-radio-group v-model="form.sealSignStatus">
            <el-radio
              v-for="dict in dict.type.CONTRACT_SEAL_STATUS"
              :key="dict.value"
              :label="dict.value"
            >{{ dict.label }}</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="租户id" prop="tenantId">
          <el-input v-model="form.tenantId" placeholder="请输入租户id" show-word-limit />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listSaelNotes, getSaelNotes, delSaelNotes, addSaelNotes, updateSaelNotes } from '@/api/contract/saelNotes'

export default {
  dicts: ['CONTRACT_SEAL_STATUS'],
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
        contractDraftId: undefined,
        contractSealId: undefined,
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
        id: [
          { required: true, message: '主键不能为空', trigger: 'blur' }
        ],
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
      listSaelNotes(this.queryParams).then(response => {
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
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加合同用印记录'
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true
      this.reset()
      const id = row.id || this.ids
      getSaelNotes(id).then(response => {
        this.loading = false
        this.form = response.data
        this.open = true
        this.title = '修改合同用印记录'
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs['form'].validate(valid => {
        if (valid) {
          this.buttonLoading = true
          if (this.form.id != null) {
            updateSaelNotes(this.form).then(response => {
              this.$modal.msgSuccess('修改成功')
              this.open = false
              this.getList()
            }).finally(() => {
              this.buttonLoading = false
            })
          } else {
            addSaelNotes(this.form).then(response => {
              this.$modal.msgSuccess('新增成功')
              this.open = false
              this.getList()
            }).finally(() => {
              this.buttonLoading = false
            })
          }
        }
      })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids
      this.$modal.confirm('是否确认删除合同用印记录编号为"' + ids + '"的数据项？').then(() => {
        this.loading = true
        return delSaelNotes(ids)
      }).then(() => {
        this.loading = false
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).finally(() => {
        this.loading = false
      })
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('contract/saelNotes/export', {
        ...this.queryParams
      }, `saelNotes_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
