<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form v-show="showSearch" ref="queryForm" :model="queryParams" size="small" :inline="true" label-width="68px">
          <el-col :span="6">
            <el-form-item label="协同状态" prop="coordinationStatus">
              <el-select v-model="queryParams.coordinationStatus" placeholder="请选择协同状态" clearable>
                <!--
                <el-option
                  v-for="dict in dict.type.dictType"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
                -->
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
                v-hasPermi="['contract:contractDraftFiles:add']"
                type="primary"
                plain
                icon="el-icon-plus"
                size="mini"
                @click="handleAdd"
              >新增</el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button
                v-hasPermi="['contract:contractDraftFiles:edit']"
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
                v-hasPermi="['contract:contractDraftFiles:remove']"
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
                v-hasPermi="['contract:contractDraftFiles:export']"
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

        <JTable v-loading="loading" :has-c="true" :has-no="true" :data="contractDraftFilesList" @selection-change="handleSelectionChange">
          <el-table-column v-if="true" label="主键" align="center" prop="id" />
          <el-table-column label="草拟合同id" align="center" prop="contractDraftId" />
          <el-table-column label="文件id" align="center" prop="mainFileId" />
          <el-table-column label="${comment}" align="center" prop="mainFileName" />
          <el-table-column label="${comment}" align="center" prop="fileGroupsVersion" />
          <el-table-column label="${comment}" align="center" prop="fileGroupsVersionName" />
          <el-table-column label="协同人" align="center" prop="contractCollaborators" />
          <el-table-column label="协同状态" align="center" prop="coordinationStatus" />
          <el-table-column label="备注" align="center" prop="remarks" />
          <el-table-column label="租户id" align="center" prop="tenantId" />
          <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
            <template slot-scope="scope">
              <el-button
                v-hasPermi="['contract:contractDraftFiles:edit']"
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
              >修改</el-button>
              <el-button
                v-hasPermi="['contract:contractDraftFiles:remove']"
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
    <!-- 添加或修改合同文件对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body :close-on-click-modal="false" class="Jdialog Jdialog_center">
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="协同状态">
          <el-radio-group v-model="form.coordinationStatus">
            <!--
            <el-radio
              v-for="dict in dict.type.dictType"
              :key="dict.value"
:label="dict.value"
            >{{dict.label}}</el-radio>
            -->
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
import { listContractDraftFiles, getContractDraftFiles, delContractDraftFiles, addContractDraftFiles, updateContractDraftFiles } from '@/api/contract/contractDraftFiles'

export default {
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
      // 合同文件表格数据
      contractDraftFilesList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        contractDraftId: undefined,
        mainFileId: undefined,
        mainFileName: undefined,
        fileGroupsVersion: undefined,
        fileGroupsVersionName: undefined,
        contractCollaborators: undefined,
        coordinationStatus: undefined,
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
          { required: true, message: '草拟合同id不能为空', trigger: 'blur' }
        ],
        mainFileId: [
          { required: true, message: '文件id不能为空', trigger: 'blur' }
        ],
        mainFileName: [
          { required: true, message: '$comment不能为空', trigger: 'blur' }
        ],
        fileGroupsVersion: [
          { required: true, message: '$comment不能为空', trigger: 'blur' }
        ],
        fileGroupsVersionName: [
          { required: true, message: '$comment不能为空', trigger: 'blur' }
        ],
        contractCollaborators: [
          { required: true, message: '协同人不能为空', trigger: 'blur' }
        ],
        coordinationStatus: [
          { required: true, message: '协同状态不能为空', trigger: 'blur' }
        ],
        delFlag: [
          { required: true, message: '0 未删除 1 已删除不能为空', trigger: 'blur' }
        ],
        remarks: [
          { required: true, message: '备注不能为空', trigger: 'blur' }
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
    /** 查询合同文件列表 */
    getList() {
      this.loading = true
      listContractDraftFiles(this.queryParams).then(response => {
        this.contractDraftFilesList = response.rows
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
        mainFileId: undefined,
        mainFileName: undefined,
        fileGroupsVersion: undefined,
        fileGroupsVersionName: undefined,
        contractCollaborators: undefined,
        coordinationStatus: '0',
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
      this.title = '添加合同文件'
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true
      this.reset()
      const id = row.id || this.ids
      getContractDraftFiles(id).then(response => {
        this.loading = false
        this.form = response.data
        this.open = true
        this.title = '修改合同文件'
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs['form'].validate(valid => {
        if (valid) {
          this.buttonLoading = true
          if (this.form.id != null) {
            updateContractDraftFiles(this.form).then(response => {
              this.$modal.msgSuccess('修改成功')
              this.open = false
              this.getList()
            }).finally(() => {
              this.buttonLoading = false
            })
          } else {
            addContractDraftFiles(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除合同文件编号为"' + ids + '"的数据项？').then(() => {
        this.loading = true
        return delContractDraftFiles(ids)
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
      this.download('contract/contractDraftFiles/export', {
        ...this.queryParams
      }, `contractDraftFiles_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
