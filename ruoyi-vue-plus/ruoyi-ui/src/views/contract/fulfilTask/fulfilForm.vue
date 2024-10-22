<template>
  <el-dialog
    :title="title"
    :visible.sync="open"
    width="850px"
    append-to-body
    :close-on-click-modal="false"
    :before-close="handleClose"
  >
    <el-row :gutter="20" style="display: flex; min-height: 400px">
      <!-- 任务管理 -->
      <el-col
        :span="14"
        :xs="24"
        class="task-manage"
        style="max-height: 70vh; overflow-y: auto"
      >
        <div class="form-header-custom">
          <el-row style="flex: 1">
            <el-col :span="10">
              <span class="form-header-title">任务管理</span>
            </el-col>
            <el-col :span="14" style="padding-top: 5px">
              <el-col :span="6">
                <div class="form-header-money red">
                  {{ contract.nodeAmountWarn }}
                </div>
              </el-col>
              <el-col :span="7">
                <div class="form-header-money">已填金额：</div>
                <div class="form-header-money">合同金额：</div>
              </el-col>
              <el-col :span="11">
                <div class="form-header-money" style="text-align: right">
                  <span>{{ moneyFormat(contract.nodeAmount) }}</span>
                </div>
                <div class="form-header-money" style="text-align: right">
                  <span>{{ moneyFormat(contract.amount) }}</span>
                </div>
              </el-col>
            </el-col>
          </el-row>
        </div>
        <el-button
          style="margin: 20px 0"
          type="primary"
          size="mini"
          plain
          icon="el-icon-plus"
          @click="(e) => appendNode(e)"
        >
          新增履约节点
        </el-button>
        <el-button
          style="margin: 20px"
          type="primary"
          size="mini"
          plain
          icon="el-icon-collection"
          @click="selectTemplate"
        >
          选择范例
        </el-button>
        <el-tree
          v-if="performanceNodeOptions.length > 0"
          :data="performanceNodeOptions"
          :props="defaultProps"
          node-key="id"
          default-expand-all
          :expand-on-click-node="false"
          :highlight-current="true"
          class="Jcommon-el-tree-custom2"
          @node-click="handleNodeEditClick"
        >
          <div slot-scope="{ node, data }" style="width: 100%">
            <div class="custom-tree-node">
              <div class="node-title">
                <span style="font-size: 14px; font-weight: bold">
                  <i
                    v-if="data.type == 'task'"
                    class="el-icon-s-order text-primary"
                  />
                  {{ data.label }}
                  <el-tag
                    v-if="data.showStatus == 0"
                    type="danger"
                  >待完善</el-tag>
                  <el-tag
                    v-if="data.showStatus == 1"
                    type="priamry"
                  >未完成</el-tag>
                  <el-tag
                    v-if="data.showStatus == 2"
                    type="success"
                  >已完成</el-tag>
                  <el-tag v-if="data.showStatus == 3">已关闭</el-tag>
                  <el-tag v-if="data.showStatus == 4" type="">已挂起</el-tag>
                </span>
                <span>
                  <el-button
                    v-if="
                      data.type == 'node' &&
                        (data.showStatus == 0 || data.showStatus == 1)
                    "
                    type="text"
                    size="mini"
                    @click="(e) => appendTask(e, data, node)"
                  >
                    新增任务
                  </el-button>
                  <el-button
                    v-if="data.type == 'node' && data.status == 1"
                    type="text"
                    size="mini"
                    @click="(e) => completeNode(e, data, node)"
                  >
                    完成节点
                  </el-button>
                  <el-button
                    v-if="data.showStatus == 0 || data.showStatus == 1"
                    type="text"
                    size="mini"
                    @click="(e) => remove(e, node, data)"
                  >
                    删除
                  </el-button>
                </span>
              </div>
              <div class="node-time">
                截止时间：{{ parseTime(data.deadline, "{y}-{m}-{d}") }}
                <span class="yellow">{{ data.deadlineWarn }}</span>
              </div>
              <div class="node-amount">
                <!-- <span class="red" v-if="data.type == 'node'">{{
                  contract.inOut
                }}</span> -->
                <span
                  v-if="data.type == 'task' && data.taskType == 1"
                  class="text-success"
                >收款</span>
                <span
                  v-if="data.type == 'task' && data.taskType == 2"
                  class="text-danger"
                >付款</span>
                <span
                  v-if="data.type == 'task' && data.taskType == 3"
                  class="text-primary"
                >无收支</span>

                <span> {{ moneyFormat(data.amount) }} </span>
                <span class="yellow">{{ data.amountWarn }}</span>
              </div>
            </div>
          </div>
        </el-tree>
      </el-col>
      <el-col
        :span="10"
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
        <div v-if="formType == 'templateForm'">
          <template-form ref="templateForm" @submit="changeTemplate" />
        </div>
      </el-col>
    </el-row>
  </el-dialog>
</template>

<script>
import '@riophae/vue-treeselect/dist/vue-treeselect.css'
import { getContractType } from '@/api/conf/contractType'
import nodeForm from './nodeForm.vue'
import taskForm from './taskForm.vue'
import templateForm from './selectTemplate.vue'
import { listForm } from '@/api/system/form'
import {
  getTaskJson,
  delFulfilTask,
  completeNode
} from '@/api/contract/fulfilTask'
export default {
  components: { nodeForm, taskForm, templateForm },
  dicts: ['CONF_TASK_TYPE', 'business_status'],
  data() {
    return {
      contract: {},
      // 遮罩层
      loading: true,
      // 履约类型树选项
      contractTypeOptions: [],
      performanceNodeOptions: [],
      defaultProps: {
        children: 'children',
        label: 'label'
      },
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
      // 默认显示的key
      defaultkey: [],
      contractType: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        name: undefined,
        contractTypeId: undefined
      }
    }
  },
  created() {
    this.getTreeselect()
    this.getContractType()
  },
  methods: {
    /** init */
    init(contract) {
      this.loading = false
      this.performanceNodeOptions = []
      this.formType = ''
      this.open = true
      this.title = '管理履约任务'
      this.isDisable = true
      this.contract = contract
      if (!this.contract.amount) {
        this.contract.amount = 0
      }
      getTaskJson(this.contract.contractId).then((response) => {
        this.validateStatus(response.data)
        this.validateJson(response.data)
        this.performanceNodeOptions = response.data
      })
    },
    getContractType() {
      getContractType().then((response) => {
        this.contractType = response.data
      })
    },
    /** 选择模板 */
    selectTemplate() {
      this.formTitle = '选择履约范例'
      this.formType = 'templateForm'
      this.formState = 'edit'
      this.$nextTick(() => {
        this.$refs.templateForm.init(this.contract)
      })
    },
    changeTemplate(data) {
      this.validateStatus(data)
      this.validateJson(data)
      this.performanceNodeOptions = data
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
      if (this.formType == 'nodeForm') {
        if (this.formState == 'add') {
          value.id = this.uuid()
          value.type = 'node'
          value.amountWarn = ''
          this.performanceNodeOptions.push(
            Object.assign({ showStatus: 0 }, value)
          )
          this.cancel()
        } else if (this.formState == 'edit') {
          Object.assign(this.selectedTaskNode, value)
          this.cancel()
        }
      } else if (this.formType == 'taskForm') {
        if (this.formState == 'add') {
          value.id = this.uuid()
          value.type = 'task'
          value.amountWarn = ''
          value.nodeId = this.selectedTaskNode.taskId
          this.selectedTaskNode.children.push(
            Object.assign({ showStatus: 0 }, value)
          )
          this.cancel()
        } else if (this.formState == 'edit') {
          Object.assign(this.selectedTaskNode, value)
          this.cancel()
        }
      }

      this.validateStatus(this.performanceNodeOptions)
      this.validateJson(this.performanceNodeOptions)
    },
    validateStatus(json) {
      for (let i = 0; i < json.length; i++) {
        const node = json[i]
        if (node.status == 0 || node.status == 1) {
          if (!node.deadline || !node.amount) {
            node.showStatus = 0
          } else {
            node.showStatus = 1
          }
        } else {
          node.showStatus = node.status
        }

        if (node.children) {
          for (let j = 0; j < json[i].children.length; j++) {
            const task = node.children[j]

            if (task.status == 0 || task.status == 1) {
              if (!task.deadline || !task.amount) {
                task.showStatus = 0
              } else {
                task.showStatus = 1
              }
            } else {
              task.showStatus = task.status
            }
          }
        }
      }
    },
    // 数据校验
    validateJson(json) {
      if (json.length == 0) {
        return
      }
      this.contract.nodeAmountWarn = ''
      this.contract.nodeAmount = '0'
      let nodeAmount = 0
      for (let i = 0; i < json.length; i++) {
        const node = json[i]
        node.deadlineWarn = ''
        if (!node.amount) {
          node.amount = 0
        }
        let taskAmount = 0

        // 关闭和中止的不计算金额
        if (
          node.amount &&
          (node.status == 0 || node.status == 1 || node.status == 2)
        ) {
          nodeAmount += Number(node.amount)
        }

        if (node.children) {
          for (let j = 0; j < json[i].children.length; j++) {
            const task = json[i].children[j]
            // 中止或者结束的任务不做验证
            if (task.status == 3 || task.status == 4) {
              continue
            }

            task.deadlineWarn = ''
            if (json[i].children[j].amount) {
              // 判断收支类型和合同的收支类型是否一致,一致+不一致-
              if (this.contract.inOut == json[i].children[j].taskType) {
                taskAmount += Number(json[i].children[j].amount)
              } else {
                taskAmount -= Number(json[i].children[j].amount)
              }
            }

            // 任务的截止时间不能超过节点的截止时间
            if (
              task.deadline &&
              node.deadline &&
              task.deadline > node.deadline
            ) {
              task.deadlineWarn = '！截止时间超限'
              continue
            }

            // 任务之间，前置任务的截止时间需要大于等于后面任务的截止时间
            if (task.deadline && task.preTaskId) {
              for (let k = 0; k < json[i].children.length; k++) {
                const currentTask = json[i].children[k]
                if (currentTask.taskId == task.preTaskId) {
                  if (
                    currentTask.deadline &&
                    currentTask.deadline > task.deadline
                  ) {
                    task.deadlineWarn = '！与前置任务不匹配'
                  }
                  continue
                }
              }
            }
          }
        }
         // 判断任务的金额总和与node是否相同
        if (Number(node.amount).toFixed(2) != taskAmount.toFixed(2)) {
          json[i].amountWarn = '！与子任务金额不匹配'
        } else {
          json[i].amountWarn = ''
        }
      }
      // 更新总金额，判断总金额是否与合同金额匹配，匹配或者小于标绿，大于标红
      this.contract.nodeAmount = nodeAmount
      if (nodeAmount.toFixed(2) != Number(this.contract.amount).toFixed(2)) {
        this.contract.nodeAmountWarn = '！不匹配'
      } else {
        this.contract.nodeAmountWarn = ''
      }
    },
    // 履约任务单击事件
    handleNodeEditClick(data, node) {
      if (data.type == 'node') {
        this.formTitle = '编辑履约节点'
        this.formType = 'nodeForm'
        this.formState = 'edit'
        this.$nextTick(() => {
          this.$refs.nodeForm.setNode(Object.assign({}, data), this.contract)
        })
      }
      if (data.type == 'task') {
        this.formTitle = '编辑履约任务'
        this.formType = 'taskForm'
        this.formState = 'edit'
        this.$nextTick(() => {
          this.$refs.taskForm.setTask(
            Object.assign({}, data),
            node.parent.data,
            this.contract
          )
        })
      }
      this.selectedTaskNode = data
    },
    // 取消按钮
    cancel() {
      this.formTitle = '履约节点'
      this.formType = ''
    },
    // 履约表单提交
    submitTemplateForm() {},
    // 履约表单取消编辑
    performanceCancel() {
      this.isDisable = true
      this.open = false
      this.$EventBus.$emit("updateTipCount");
    },
    // 新增节点
    appendNode(e, data) {
      this.formTitle = '新增节点'
      this.formType = 'nodeForm'
      this.formState = 'add'
      this.$nextTick(() => {
        this.$refs['nodeForm'].setNode(
          {
            deadline: '',
            amount: '0.00',
            type: 'node'
          },
          this.contract
        )
      })
    },
    // 完成节点
    completeNode(e, data, node) {
      e.stopPropagation()
      this.$modal.confirm('是否确认完成当前节点').then(() => {
        completeNode(data.taskId).then((response) => {
          data.status = 2
          data.showStatus = 2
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
        this.$refs.taskForm.setTask(
          {
            attachment: false,
            timeRemid: '',
            deadline: '',
            amount: '0.00',
            nodeId: this.selectedTaskNode.taskId,
            type: 'task'
          },
          this.selectedTaskNode,
          this.contract
        )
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
        delFulfilTask(data.taskId).then((response) => {
          const parent = node.parent
          const children = parent.data.children || parent.data
          const index = children.findIndex((d) => d.id === data.id)
          children.splice(index, 1)
          this.cancel()
          this.validateStatus(this.performanceNodeOptions)
          this.validateJson(this.performanceNodeOptions)
        })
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
    },
    handleClose() {
      this.$EventBus.$emit("updateTipCount");
      this.$emit('refresh')
      this.open = false
    }
  }
}
</script>
<style lang="scss" scoped>
::v-deep .el-tree-node.is-current > .el-tree-node__content {
  border: 1px dashed #188ae2 !important;
}
::v-deep .el-tree-node__content {
  border: 1px dashed #ccc;
  border-radius: 10px;
  margin: 5px 0;
}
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
  .form-header-money {
    font-size: 12px;
    height: 16px;
    line-height: 16px;
  }
}
.task-manage {
  background-color: #f9f9f9;
}
.task-node-form {
  background-color: #f5f7fa;
}
.custom-tree-node {
  padding-right: 8px;
  flex-direction: column;
  align-items: flex-start;

  .node-title {
    flex: 1;
    display: flex;
    align-items: center;
    justify-content: space-between;
    padding: 5px 0;
    font-size: 16px !important;
    width: 100%;
  }
  .node-time {
    font-size: 12px;
    color: #909399;
    padding: 0 5px;
  }
  .node-amount {
    font-size: 12px;
    color: #909399;
    padding: 0 5px;
  }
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
.red {
  color: #ff4949;
}
.green {
  color: #13ce66;
}
.blue {
  color: #409eff;
}
.yellow {
  color: #e6a23c;
}
</style>
