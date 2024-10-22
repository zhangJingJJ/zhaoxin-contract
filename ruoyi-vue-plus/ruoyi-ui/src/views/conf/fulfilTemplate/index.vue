<template>
  <div class="app-container" style="min-height: 75vh">
    <el-row :gutter="20">
      <!-- 履约范例 -->
      <el-col :span="24" :xs="24" class="performance-header">
        <div style="margin-bottom: 22px">履约范例管理</div>
        <div>
          <el-form
            v-show="showSearch"
            ref="queryForm"
            :model="queryParams"
            :inline="true"
            label-width="120px"
            @submit.native.prevent
          >
            <el-form-item label="履约范例名称" prop="name">
              <el-input
                v-model="queryParams.name"
                placeholder="请输入履约范例名称"
                clearable
                size="small"
                style="width: 240px"
                maxlength="30"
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
              <el-button
                v-hasPermi="['conf:performance:add']"
                type="primary"
                plain
                icon="el-icon-plus"
                size="mini"
                @click="handleAdd"
              >新增履约范例</el-button>
            </el-form-item>
          </el-form>
        </div>
      </el-col>
      <!-- 合同类型数据 -->
      <el-col :span="6" :xs="24" class="performance-sider">
        <el-tree
          :data="contractTypeOptions"
          :props="{ children: 'children', label: 'name' }"
          :expand-on-click-node="false"
          :highlight-current="true"
          default-expand-all
          :default-expanded-keys="defaultkey"
          class="Jcommon-el-tree-custom"
          @node-click="handleNodeClick"
        />
      </el-col>
      <!-- 履约范例列表 -->
      <el-col :span="18" :xs="24" class="performance-table">
        <el-table
          v-if="this.queryParams.contractTypeId > 0"
          v-loading="loading"
          :data="performanceList"
        >
          <el-table-column
            v-if="columns[0].visible"
            key="name"
            label="履约范例名称"
            align="center"
            prop="name"
          />
          <el-table-column
            v-if="columns[1].visible"
            key="remarks"
            label="描述"
            align="center"
            prop="remarks"
            :show-overflow-tooltip="true"
          />
          <el-table-column
            v-if="columns[2].visible"
            label="最后更新时间"
            align="center"
            prop="updateTime"
            width="180"
          >
            <template slot-scope="scope">
              <span>{{ parseTime(scope.row.updateTime, '{y}-{m}-{d}') }} </span>
            </template>
          </el-table-column>
          <el-table-column
            label="操作"
            align="center"
            width="160"
            class-name="small-padding fixed-width"
          >
            <template slot-scope="scope">
              <el-button
                v-hasPermi="['conf:performance:edit']"
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
              >修改</el-button>
              <el-button
                v-hasPermi="['conf:performance:remove']"
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDelete(scope.row)"
              >删除</el-button>
            </template>
          </el-table-column>
        </el-table>

        <pagination
          v-if="this.queryParams.contractTypeId > 0"
          v-show="total > 0"
          :total="total"
          :page.sync="queryParams.pageNum"
          :limit.sync="queryParams.pageSize"
          @pagination="getList"
        />
      </el-col>
    </el-row>
    <!-- 添加或修改履约范例对话框 -->
    <el-dialog
      :title="title"
      :visible.sync="open"
      width="1000px"
      append-to-body
      :close-on-click-modal="false"
    >
      <el-row :gutter="20" style="display: flex; min-height: 400px">
        <el-col :span="6" :xs="24">
          <div class="form-header-custom">
            <span class="form-header-title">基本信息</span>
          </div>
          <el-form ref="form" :model="form" :rules="rules" label-position="top">
            <el-form-item label="履约范例名称" prop="name">
              <el-input
                v-model="form.name"
                :disabled="isDisable"
                placeholder="请输入履约范例名称"
                maxlength="30"
                show-word-limit
              />
            </el-form-item>
            <el-form-item label="合同类型" prop="contractTypeArray">
              <el-cascader
                v-model="form.contractTypeArray"
                :options="contractType"
                :disabled="isDisable"
                :props="{
                  children: 'children',
                  label: 'name',
                  value: 'id',
                  checkStrictly: false,
                }"
                clearable
              />
            </el-form-item>
            <el-form-item label="描述">
              <el-input
                v-model="form.remarks"
                type="textarea"
                placeholder="请输入描述内容"
                maxlength="200"
                show-word-limit
              />
            </el-form-item>
            <el-form-item>
              <el-button
                type="primary"
                size="mini"
                :loading="buttonLoading"
                @click="submitTemplateForm"
              >保 存</el-button>
              <el-button
                size="mini"
                @click="performanceCancel"
              >取 消</el-button>
            </el-form-item>
          </el-form>
        </el-col>
        <!-- 任务管理 -->
        <el-col
          :span="9"
          :xs="24"
          class="task-manage"
          style="max-height: 70vh; overflow-y: auto"
        >
          <div class="form-header-custom">
            <span class="form-header-title">任务管理</span>
          </div>
          <el-button
            style="margin: 20px 0"
            type="primary"
            size="mini"
            @click="(e) => appendNode(e)"
          >
            新增履约节点
          </el-button>
          <el-tree
            v-if="performanceNodeOptions.length > 0"
            :data="performanceNodeOptions"
            :props="defaultProps"
            node-key="id"
            :expand-on-click-node="false"
            :highlight-current="true"
            class="Jcommon-el-tree-custom2"
            @node-click="handleNodeEditClick"
          >
            <span slot-scope="{ node, data }" class="custom-tree-node">
              <span>{{ data.label }}</span>
              <span>
                <el-button
                  v-if="data.type == 'node'"
                  type="text"
                  size="mini"
                  @click="(e) => appendTask(e, data, node)"
                >
                  新增任务
                </el-button>
                <el-button
                  type="text"
                  size="mini"
                  @click="(e) => remove(e, node, data)"
                >
                  删除
                </el-button>
              </span>
            </span>
          </el-tree>
        </el-col>
        <el-col
          :span="9"
          :xs="24"
          class="task-node-form"
          style="max-height: 70vh; overflow-y: auto"
        >
          <div class="form-header-custom">
            <span class="form-header-title">{{ formTitle }}</span>
          </div>
          <div v-if="formType == 'nodeForm'">
            <node-form ref="nodeForm" @cancel="cancel" @submit="formSubmit" />
          </div>
          <div v-if="formType == 'taskForm'">
            <task-form ref="taskForm" @cancel="cancel" @submit="formSubmit" />
          </div>
        </el-col>
      </el-row>
    </el-dialog>
  </div>
</template>

<script>
import '@riophae/vue-treeselect/dist/vue-treeselect.css'
import { getContractType } from '@/api/conf/contractType'
import nodeForm from './nodeForm.vue'
import taskForm from './taskForm.vue'
import {
  listFulfilTemplate,
  getFulfilTemplate,
  delFulfilTemplate,
  addFulfilTemplate,
  updateFulfilTemplate
} from '@/api/conf/fulfilTemplate'
import { listForm } from '@/api/system/form'
export default {
  components: { nodeForm, taskForm },
  dicts: ['CONF_TASK_TYPE', 'business_status'],
  data() {
    return {
      // 遮罩层
      loading: true,
      // 显示搜索条件
      showSearch: true,
      // 履约类型树选项
      contractTypeOptions: [],
      performanceNodeOptions: [],
      defaultProps: {
        children: 'children',
        label: 'label'
      },
      // 总条数
      total: 0,
      // 履约范例表格数据
      performanceList: null,
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 履约范例按钮提交加载状态
      buttonLoading: false,
      // 是否可编辑
      isDisable: true,
      // 节点表单标题
      formTitle: '履约节点',
      // 节点表单类型
      formType: '',
      formState: 'add', // 新增还是编辑
      // 选中履约任务
      selectedTaskNode: {},
      // 表单参数
      form: {},
      // 默认显示的key
      defaultkey: [],
      contractType: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        name: undefined,
        contractTypeId: undefined
      },
      // 列信息
      columns: [
        { key: 0, label: `履约范例名称`, visible: true },
        { key: 1, label: `描述`, visible: true },
        { key: 2, label: `最后更新时间`, visible: true }
      ],
      // 履约范例表单校验
      rules: {
        id: [{ required: true, message: 'id不能为空', trigger: 'blur' }],
        name: [
          { required: true, message: '履约范例名称不能为空', trigger: 'blur' }
        ],
        contractTypeArray: [
          { required: true, message: '合同类型不能为空', trigger: 'blur' }
        ]
      }
    }
  },
  created() {
    this.getTreeselect()
    this.getList()
    this.getContractType()
  },
  methods: {
    /** 查询履约范例列表 */
    getList() {
      if (this.queryParams.contractTypeId > 0) {
        this.loading = true
        listFulfilTemplate(this.queryParams).then((response) => {
          this.performanceList = response.rows
          this.total = response.total
          this.loading = false
        })
      }
    },
    getContractType() {
      getContractType().then((response) => {
        this.contractType = response.data
      })
    },
    /** 查询合同类型下拉树结构 */
    getTreeselect() {
      listForm().then((response) => {
        this.formOptions = []
        const data = this.handleTree(response.data, 'id', 'parentId')
        this.contractTypeOptions = data
      })
    },
    formSubmit(value) {
      if (this.formType === 'nodeForm') {
        if (this.formState === 'add') {
          value.id = this.uuid()
          value.type = 'node'
          value.amountWarn = ''
          this.performanceNodeOptions.push(Object.assign({}, value))
          this.cancel()
        } else if (this.formState === 'edit') {
          Object.assign(this.selectedTaskNode, value)
          this.cancel()
        }
      } else if (this.formType === 'taskForm') {
        if (this.formState === 'add') {
          value.id = this.uuid()
          value.type = 'task'
          value.amountWarn = ''
          value.parentId = this.selectedTaskNode.id
          this.selectedTaskNode.children.push(Object.assign({}, value))
          this.cancel()
        } else if (this.formState === 'edit') {
          Object.assign(this.selectedTaskNode, value)
          this.cancel()
        }
      }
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
    // 节点单击事件
    handleNodeClick(data) {
      this.queryParams.contractTypeId = data.id
      this.handleQuery()
    },
    // 履约任务单击事件
    handleNodeEditClick(data) {
      if (data.type === 'node') {
        this.formTitle = '编辑履约节点'
        this.formType = 'nodeForm'
        this.formState = 'edit'
        this.$nextTick(() => {
          this.$refs.nodeForm.setNode(Object.assign({}, data))
        })
      }
      if (data.type === 'task') {
        this.formTitle = '编辑履约任务'
        this.formType = 'taskForm'
        this.formState = 'edit'
        this.$nextTick(() => {
          this.$refs.taskForm.setTask(Object.assign({}, data))
        })
      }
      this.selectedTaskNode = data
    },
    // 取消按钮
    cancel() {
      this.formTitle = '履约节点'
      this.formType = ''
    },
    // 表单重置
    reset() {
      this.form = {
        name: undefined,
        contractType: undefined,
        json: undefined,
        remark: undefined
      }
      this.resetForm('form')
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '新增履约范例'
      this.isDisable = false
      this.performanceNodeOptions = []
    },
    /** 编辑按钮操作 */
    handleUpdate(row) {
      this.loading = true
      this.reset()
      const id = row.id || this.ids
      getFulfilTemplate(id).then((response) => {
        this.loading = false
        response.data.contractTypeArray = JSON.parse(
          response.data.contractType
        )
        this.performanceNodeOptions = JSON.parse(response.data.json)
        this.formType = ''
        this.form = response.data
        this.open = true
        this.title = '修改履约范例配置'
        this.isDisable = true
      })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids
      this.$modal
        .confirm('是否确认删除履约范例名称为"' + row.name + '"的数据项？')
        .then(() => {
          this.loading = true
          return delFulfilTemplate(ids)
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
    // 履约表单提交
    submitTemplateForm() {
      this.$refs['form'].validate((valid) => {
        if (valid) {
          this.buttonLoading = true
          this.form.contractType = JSON.stringify(this.form.contractTypeArray)
          this.form.contractTypeId =
            this.form.contractTypeArray[this.form.contractTypeArray.length - 1]
          if (this.performanceNodeOptions.length > 0) {
            this.form.json = JSON.stringify(this.performanceNodeOptions)
          } else {
            this.$message.error('履约范例的节点数据不能为空')
            this.buttonLoading = false
            return
          }

          if (this.form.id != null) {
            updateFulfilTemplate(this.form)
              .then((response) => {
                this.$modal.msgSuccess('修改成功')
                this.open = false
                this.getList()
              })
              .finally(() => {
                this.buttonLoading = false
              })
          } else {
            addFulfilTemplate(this.form)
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
    // 履约表单取消编辑
    performanceCancel() {
      this.isDisable = true
      this.open = false
    },
    // 新增节点
    appendNode(e, data) {
      e.stopPropagation()
      this.formTitle = '新增节点'
      this.formType = 'nodeForm'
      this.formState = 'add'
      this.$nextTick(() => {
        this.$refs['nodeForm'].setNode({

        })
      })
    },
    // 新增任务
    appendTask(e, data, node) {
      e.stopPropagation()
      this.formTitle = '新增任务'
      this.formType = 'taskForm'
      this.formState = 'add'
      this.$nextTick(() => {
        this.$refs.taskForm.setTask({
          attachment: false,
          timeRemid: ''
        })
      })

      this.selectedTaskNode = data
      node.expanded = true
      if (!data.children) {
        this.$set(data, 'children', [])
      }
      node.ex
    },
    // 删除任务
    remove(e, node, data) {
      this.$modal.confirm('是否确认删除该数据').then(() => {
        const parent = node.parent
        const children = parent.data.children || parent.data
        const index = children.findIndex((d) => d.id === data.id)
        children.splice(index, 1)
        this.cancel()
      })
    },
    uuid() {
      var s = []
      var hexDigits = '0123456789abcdef'
      for (var i = 0; i < 36; i++) {
        s[i] = hexDigits.substr(Math.floor(Math.random() * 0x10), 1)
      }
      s[14] = '4' // bits 12-15 of the time_hi_and_version field to 0010
      s[19] = hexDigits.substr((s[19] & 0x3) | 0x8, 1) // bits 6-7 of the clock_seq_hi_and_reserved to 01
      s[8] = s[13] = s[18] = s[23] = '-'

      var uuid = s.join('')
      return uuid
    }
  }
}
</script>
<style lang="scss" scoped>
.performance-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  border-bottom: 1px solid #dcdfe6;
}
.performance-sider {
  border-right: 1px solid #dcdfe6;
}
.performance-table {
  margin-top: 10px;
}
.form-header-custom {
  display: flex;
  justify-content: space-between;
  align-items: center;
  border-bottom: 1px solid #dcdfe6;
  .form-header-title {
    display: inline-block;
    padding: 10px 0;
    font-size: 16px;
    font-weight: 600;
  }
}
.task-manage {
  background-color: #f9f9f9;
}
.task-node-form {
  background-color: #f5f7fa;
}
.custom-tree-node {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: space-between;
  font-size: 14px;
  padding-right: 8px;
}
.timeline-item-custom {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding-bottom: 20px;
  font-size: 14px;
  padding-right: 8px;
  cursor: pointer;
}
</style>
