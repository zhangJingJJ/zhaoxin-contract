<template>
  <div class="app-container">
    <el-form
      v-show="showSearch"
      ref="queryForm"
      :model="queryParams"
      size="small"
      :inline="true"
      label-width="86px"
    >
      <el-form-item label="合同类型名" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入合同类型名"
          clearable
          maxlength="20"
          show-word-limit
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="合同类型编号" prop="code" label-width="100px">
        <el-input
          v-model="queryParams.code"
          placeholder="请输入合同类型编号"
          clearable
          maxlength="20"
          show-word-limit
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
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
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['system:form:add']"
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="info"
          plain
          icon="el-icon-sort"
          size="mini"
          @click="toggleExpandAll"
        >展开/折叠</el-button>
      </el-col>
      <right-toolbar
        :show-search.sync="showSearch"
        @queryTable="getList"
      />
    </el-row>

    <el-table
      v-if="refreshTable"
      v-loading="loading"
      :data="formList"
      row-key="id"
      :default-expand-all="isExpandAll"
      :tree-props="{ children: 'children', hasChildren: 'hasChildren' }"
    >
      <el-table-column label="合同类型名" align="left" prop="name" />
      <el-table-column label="合同类型编号" align="center" prop="code" />
      <el-table-column label="排序字段" align="center" prop="sort" />
      <el-table-column
        key="status"
        label="可用状态"
        align="center"
        prop="status"
        width="100"
      >
        <template slot-scope="scope">
          <el-switch
            v-model="scope.row.status"
            :active-value="0"
            :inactive-value="1"
            @change="handleStatusChange(scope.row)"
          />
        </template>
      </el-table-column>
      <el-table-column
        label="操作"
        align="center"
        class-name="small-padding fixed-width"
      >
        <template slot-scope="scope">
          <el-button
            v-hasPermi="['system:form:edit']"
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
          >修改</el-button>
          <el-button
            v-hasPermi="['system:form:edit']"
            size="mini"
            type="text"
            icon="el-icon-tickets"
            :disabled="isDisabled(scope.row)"
            @click="showForm(scope.row)"
          >表单预览</el-button>
          <!--
          <el-button
            size="mini"
            type="text"
            icon="el-icon-plus"
            @click="handleAdd(scope.row)"
            v-hasPermi="['system:form:add']"
          >新增</el-button>
          -->
          <el-button
            v-hasPermi="['system:form:remove']"
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 添加或修改合同类型配置对话框 -->
    <el-dialog
      title="表单预览"
      :visible.sync="formShow"
      width="800px"
      append-to-body
      :close-on-click-modal="false"
    >
      <dynamicForm ref="dynamicForm" />
    </el-dialog>

    <!-- 添加或修改合同类型配置对话框 -->
    <el-dialog
      :title="title"
      :visible.sync="open"
      width="600px"
      append-to-body
      :close-on-click-modal="false"
    >
      <el-form ref="form" :model="form" :rules="rules" label-width="110px">
        <el-form-item label="父id" prop="parentId">
          <treeselect
            v-model="form.parentId"
            :options="formOptions"
            :normalizer="normalizer"
            :disabled="form.id > 0"
            placeholder="请选择父id"
          />
        </el-form-item>
        <el-form-item label="合同类型名" prop="name">
          <el-input
            v-model="form.name"
            placeholder="请输入合同类型名"
            :disabled="form.id > 0"
            maxlength="20"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="合同类型编号" prop="code">
          <el-input
            v-model="form.code"
            placeholder="请输入合同类型编号"
            :disabled="form.id > 0"
            maxlength="10"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="排序字段" prop="sort">
          <el-input-number
            v-model="form.sort"
            :min="0"
            :max="10"
            placeholder="请输入排序字段"
          />
        </el-form-item>
        <el-form-item label="选择元素">
          <el-select
            v-model="form.jsonArray"
            filterable
            multiple
            placeholder="请选择"
            style="width: 100%"
          >
            <el-option
              v-for="item in fieldList"
              :key="item.id"
              :label="item.name"
              :value="item.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="审批流程" prop="instanceDefKeyName">
          <el-input
            v-model="form.instanceDefKeyName"
            placeholder="请选择流程"
            show-word-limit
            maxlength="40"
            width="100%"
            :readonly="true"
          >
            <el-button
              slot="append"
              type="primary"
              size="mini"
              icon="el-icon-plus"
              @click="selectFlow"
            >选择</el-button>
          </el-input>
        </el-form-item>
        <el-form-item label="变更流程" prop="changeInstanceDefKeyName">
          <el-input
            v-model="form.changeInstanceDefKeyName"
            placeholder="请选择流程"
            show-word-limit
            maxlength="40"
            width="100%"
            :readonly="true"
          >
            <el-button
              slot="append"
              type="primary"
              size="mini"
              icon="el-icon-plus"
              @click="selectChangeFlow"
            >选择</el-button>
          </el-input>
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
    <flowPane v-if="showFlow" ref="flowPane" @choiceFlow="choiceFlow" />
  </div>
</template>

<script>
import request from '@/utils/request'
import {
  listForm,
  getForm,
  delForm,
  addForm,
  updateForm,
  changeStatus
} from '@/api/system/form'
import { listAllField } from '@/api/system/field'
import Treeselect from '@riophae/vue-treeselect'
import '@riophae/vue-treeselect/dist/vue-treeselect.css'
import dynamicForm from '@/views/components/dynamicForm'
import flowPane from '@/views/workflow/myApply/create'

export default {
  components: {
    Treeselect,
    dynamicForm,
    flowPane
  },
  data() {
    return {
      // 流程显示
      showFlow: false,
      // 按钮loading
      buttonLoading: false,
      // 遮罩层
      loading: true,
      formShow: false,
      // 显示搜索条件
      showSearch: true,
      // 合同类型配置表格数据
      formList: [],
      fieldList: [],
      // 合同类型配置树选项
      formOptions: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 是否展开，默认全部展开
      isExpandAll: true,
      // 重新渲染表格状态
      refreshTable: true,
      // 查询参数
      queryParams: {
        parentId: undefined,
        name: undefined,
        code: undefined,
        sort: undefined,
        json: undefined
      },
      // 表单参数
      form: {
        instanceDefKey: '',
        instanceDefKeyName: '',
        changeInstanceDefKey: '',
        changeInstanceDefKeyName: ''
      },
      // 表单校验
      rules: {
        id: [{ required: true, message: 'id不能为空', trigger: 'blur' }],
        parentId: [
          { required: true, message: '父id不能为空', trigger: 'blur' }
        ],
        name: [
          { required: true, message: '合同类型名不能为空', trigger: 'blur' }
        ],
        code: [
          { required: true, message: '合同类型编号不能为空', trigger: 'blur' }
        ],
        sort: [
          { required: true, message: '排序字段不能为空', trigger: 'blur' }
        ],
        json: [
          { required: true, message: '表单配置不能为空', trigger: 'blur' }
        ],
        jsonArray: [
          { required: true, message: '元素不能为空', trigger: 'blur' }
        ],
        instanceDefKeyName: [
          { required: true, message: '审批流程不能为空', trigger: 'change' }
        ],
        changeInstanceDefKeyName: [
          {
            required: true,
            message: '变更审批流程不能为空',
            trigger: 'change'
          }
        ]
      }
    }
  },
  created() {
    this.getList()
    this.listAllField()
  },
  methods: {
    listAllField() {
      listAllField({}).then((response) => {
        this.fieldList = response.data
        this.loading = false
      })
    },
    /** 查询合同类型配置列表 */
    getList() {
      this.loading = true
      listForm(this.queryParams).then((response) => {
        this.formList = this.handleTree(response.data, 'id', 'parentId')
        this.loading = false
      })
    },
    showForm(row) {
      this.formShow = true
      this.$nextTick(() => {
        this.$refs.dynamicForm.init(row)
      })
    },
    /** 转换合同类型配置数据结构 */
    normalizer(node) {
      if (node.children && !node.children.length) {
        delete node.children
      }
      return {
        id: node.id,
        label: node.name,
        children: node.children
      }
    },
    handleStatusChange(row) {
      const text = row.status === 0 ? '可用' : '不可用'
      this.$modal
        .confirm(
          '确认要将合同类型"' + row.name + '"的可用状态更改为"' + text + '"吗？'
        )
        .then(function() {
          return changeStatus(row.id, row.status)
        })
        .then(() => {
          this.$modal.msgSuccess(text + '成功')
        })
        .catch(function() {
          row.status = row.status === 0 ? 1 : 0
        })
    },
    handleConfig() {},
    /** 查询合同类型配置下拉树结构 */
    getTreeselect() {
      listForm().then((response) => {
        this.formOptions = []
        const data = { id: 0, name: '顶级节点', children: [] }
        data.children = this.handleTree(response.data, 'id', 'parentId')
        this.formOptions.push(data)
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
        id: null,
        parentId: null,
        name: null,
        code: null,
        sort: null,
        json: null,
        delFlag: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        tenantId: null,
        instanceDefKey: '',
        instanceDefKeyName: '',
        changeInstanceDefKey: '',
        changeInstanceDefKeyName: ''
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
    /** 新增按钮操作 */
    handleAdd(row) {
      this.reset()
      this.getTreeselect()
      if (row != null && row.id) {
        this.form.parentId = row.id
      } else {
        this.form.parentId = 0
      }
      this.open = true
      this.title = '添加合同类型配置'
    },
    /** 展开/折叠操作 */
    toggleExpandAll() {
      this.refreshTable = false
      this.isExpandAll = !this.isExpandAll
      this.$nextTick(() => {
        this.refreshTable = true
      })
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true
      this.reset()
      this.getTreeselect()
      const code = row.instanceDefKey
      const changeCode = row.changeInstanceDefKey
      if (row != null) {
        this.form.parentId = row.id
      }
      getForm(row.id).then((response) => {
        this.loading = false
        this.form = response.data
        if (code != null) {
          this.getWorkflowName(code, 'audit')
        }
        if (changeCode != null) {
          this.getWorkflowName(changeCode, 'change')
        }
        this.open = true
        this.title = '修改合同类型配置'
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs['form'].validate((valid) => {
        if (valid) {
          this.buttonLoading = true
          if (this.form.id != null) {
            updateForm(this.form)
              .then((response) => {
                this.$modal.msgSuccess('修改成功')
                this.open = false
                this.getList()
              })
              .finally(() => {
                this.buttonLoading = false
              })
          } else {
            addForm(this.form)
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
      this.$modal
        .confirm('是否确认删除合同类型编号为"' + row.code + '"的数据项？')
        .then(() => {
          this.loading = true
          return delForm(row.id)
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
    choiceFlow(item) {
      if (item.category == 'change') {
        this.form.changeInstanceDefKey = item.enCode
        this.form.changeInstanceDefKeyName = item.fullName
      } else if (item.category == 'audit') {
        this.form.instanceDefKey = item.enCode
        this.form.instanceDefKeyName = item.fullName
      }

      this.showFlow = false
    },
    selectFlow() {
      // 显示流程面板
      this.showFlow = true
      this.$nextTick(() => {
        this.$refs.flowPane.init('audit')
      })
    },
    selectChangeFlow() {
      // 显示流程面板
      this.showFlow = true
      this.$nextTick(() => {
        this.$refs.flowPane.init('change')
      })
    },
    getWorkflowName(code, type) {
      request({
        url: `/workflow/designer/getWorkflowName/` + code,
        method: 'get'
      }).then((res) => {
        if (type == 'change') {
          this.form.changeInstanceDefKeyName = res.data.fullName
        } else if (type == 'audit') {
          this.form.instanceDefKeyName = res.data.fullName
        }
      })
    },
    isDisabled(row) {
      if (row.jsonArray.length > 0) {
        return false
      } else {
        return true
      }
    }
  }
}
</script>
