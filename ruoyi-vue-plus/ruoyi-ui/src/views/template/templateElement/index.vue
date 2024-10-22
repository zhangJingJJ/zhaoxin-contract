<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form v-show="showSearch" ref="queryForm" :model="queryParams" size="small" :inline="true" label-width="68px">
          <el-col :span="6">
            <el-form-item label="模板id" prop="templateId">
              <el-input
                v-model="queryParams.templateId"
                placeholder="请输入模板id"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="附件id" prop="fileId">
              <el-input
                v-model="queryParams.fileId"
                placeholder="请输入附件id"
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
                v-hasPermi="['template:templateElement:add']"
                type="primary"
                plain
                icon="el-icon-plus"
                size="mini"
                @click="handleAdd"
              >新增</el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button
                v-hasPermi="['template:templateElement:edit']"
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
                v-hasPermi="['template:templateElement:remove']"
                type="danger"
                plain
                icon="el-icon-delete"
                size="mini"
                :disabled="multiple"
                @click="handleDelete"
              >删除</el-button>
            </el-col>
            <right-toolbar :show-search.sync="showSearch" @queryTable="getList" />
          </el-row>
        </div>

        <JTable v-loading="loading" :has-c="true" :has-no="true" :data="templateElementList" @selection-change="handleSelectionChange">
          <el-table-column v-if="false" label="主键" align="center" prop="id" />
          <el-table-column label="合同要素名称" align="center" prop="elementName" />
          <el-table-column label="合同要素类型" align="center" prop="elementType" />
          <el-table-column label="关联字段" align="center" prop="inputType" />
          <el-table-column label="模板id" align="center" prop="templateId" />
          <el-table-column label="附件id" align="center" prop="fileId" />
          <el-table-column label="默认内容" align="center" prop="defaultContent" />
          <el-table-column label="长度" align="center" prop="length" />
          <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
            <template slot-scope="scope">
              <el-button
                v-hasPermi="['template:templateElement:edit']"
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
              >修改</el-button>
              <el-button
                v-hasPermi="['template:templateElement:remove']"
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDelete(scope.row)"
              >删除</el-button>
            </template>
          </el-table-column>
        </JTable>
      </div>
    </div>
    <!-- 添加或修改模板合同要素对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body :close-on-click-modal="false" class="Jdialog Jdialog_center">
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="合同要素名称" prop="elementName">
          <el-input v-model="form.elementName" placeholder="请输入合同要素名称" show-word-limit />
        </el-form-item>
        <el-form-item label="合同要素类型" prop="elementType">
          <el-radio-group v-model="form.elementType">
            <el-radio label="0">手动输入</el-radio>
            <el-radio label="1">选择条款</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="关联字段" prop="inputType">
          <el-select v-model="form.inputType" placeholder="请选择关联字段">
            <el-option
              v-for="dict in allInputType"
              :key="dict.name"
              :label="dict.name"
              :value="dict.key"
            />
          </el-select>

        </el-form-item>
        <el-form-item label="模板id" prop="templateId">
          <el-input v-model="form.templateId" placeholder="请输入模板id" show-word-limit />
        </el-form-item>
        <el-form-item label="附件id" prop="fileId">
          <el-input v-model="form.fileId" placeholder="请输入附件id" />
        </el-form-item>
        <el-form-item label="默认内容">
          <el-input v-model="form.defaultContent" type="textarea" :min-height="192" />
        </el-form-item>
        <el-form-item label="长度" prop="length">
          <el-input v-model="form.length" placeholder="请输入长度" />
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
import { listTemplateElement, getTemplateElement, delTemplateElement, addTemplateElement, updateTemplateElement, getAllInputType } from '@/api/template/templateElement'

export default {
  name: 'TemplateElement',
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
      // 模板合同要素表格数据
      templateElementList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      allInputType: [],
      // 查询参数
      queryParams: {
        templateId: undefined,
        fileId: undefined
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        id: [
          { required: true, message: '主键不能为空', trigger: 'blur' }
        ],
        elementName: [
          { required: true, message: '合同要素名称不能为空', trigger: 'blur' }
        ],
        elementType: [
          // 0 手动输入 1 选择条款
          { required: true, message: '合同要素类型不能为空', trigger: 'change' }
        ],
        inputType: [
          { required: true, message: '关联字段不能为空', trigger: 'change' }
        ],
        templateId: [
          { required: true, message: '模板id不能为空', trigger: 'blur' }
        ]
      }
    }
  },
  created() {
    this.getAllInputType()
    this.getList()
  },
  methods: {
    /** 条款类型下拉框 */
    getAllInputType() {
      getAllInputType().then(response => {
        this.allInputType = response.data
      })
    },
    /** 查询模板合同要素列表 */
    getList() {
      this.loading = true
      listTemplateElement(this.queryParams).then(response => {
        this.templateElementList = response.data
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
        elementName: undefined,
        elementType: undefined,
        inputType: undefined,
        templateId: undefined,
        fileId: undefined,
        defaultContent: undefined,
        length: undefined
      }
      this.resetForm('form')
    },
    /** 搜索按钮操作 */
    handleQuery() {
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
      this.title = '添加模板合同要素'
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true
      this.reset()
      const id = row.id || this.ids
      getTemplateElement(id).then(response => {
        this.loading = false
        this.form = response.data
        this.open = true
        this.title = '修改模板合同要素'
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs['form'].validate(valid => {
        if (valid) {
          this.buttonLoading = true
          if (this.form.id != null) {
            updateTemplateElement(this.form).then(response => {
              this.$modal.msgSuccess('修改成功')
              this.open = false
              this.getList()
            }).finally(() => {
              this.buttonLoading = false
            })
          } else {
            addTemplateElement(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除模板合同要素编号为"' + ids + '"的数据项？').then(() => {
        this.loading = true
        return delTemplateElement(ids)
      }).then(() => {
        this.loading = false
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).finally(() => {
        this.loading = false
      })
    }
  }
}
</script>
