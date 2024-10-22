<template>
  <!-- 新增任务表单 -->
  <el-form
    ref="taskForm"
    :model="currentTask"
    :rules="addTaskRules"
    label-position="top"
  >
    <el-form-item label="任务名称" prop="label">
      <el-input
        v-model="currentTask.label"
        placeholder="请输入任务名称"
        maxlength="30"
        show-word-limit
        :disabled="isDisabled"
      />
    </el-form-item>
    <el-row :gutter="10">
      <el-col :span="12">
        <el-form-item label="任务类型" prop="taskType">
          <el-select
            v-model="currentTask.taskType"
            placeholder="请选择任务类型"
            :disabled="isDisabled"
            @change="taskTypeChange"
          >
            <el-option
              v-for="dict in dict.type.CONF_TASK_TYPE"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-form-item>
      </el-col>
      <el-col :span="12">
        <el-form-item label="金额" prop="amount">
          <MoneyInput
            ref="moneyInput"
            v-model="currentTask.amount"
            placeholder="请输入金额"
            maxlength="17"
            :disabled="isDisabled || moneyDisabled"
          />
        </el-form-item>
      </el-col>
    </el-row>
    <el-form-item label="任务执行人" prop="taskExecutor">
      <el-cascader
        v-model="currentTask.taskExecutor"
        :options="deptPersonOptions"
        :props="defaultProps"
        :filterable="true"
        :show-all-levels="false"
        :disabled="isDisabled"
      />
    </el-form-item>
    <el-row :gutter="10">
      <el-col :span="12">
        <el-form-item label="截止时间" prop="deadline">
          <el-date-picker
            v-model="currentTask.deadline"
            clearable
            style="width: 100%"
            type="date"
            value-format="timestamp"
            :picker-options="pickerOptions"
            placeholder="请选择截止时间"
            :disabled="isDisabled"
          />
        </el-form-item>
      </el-col>
      <el-col :span="12">
        <el-form-item label="任务到期提醒" prop="taskRemind">
          <el-select
            v-model="currentTask.taskRemind"
            placeholder="请选择到期提醒时间"
            :disabled="currentTask.taskType == undefined || isDisabled"
          >
            <el-option
              v-for="dict in timeSelect"
              :key="dict.value"
              :label="dict.label"
              :value="parseInt(dict.value)"
            />
          </el-select>
        </el-form-item>
      </el-col>
    </el-row>
    <el-form-item label="任务说明" prop="taskRemarks">
      <el-input
        v-model="currentTask.taskRemarks"
        placeholder="请输入任务说明"
        type="textarea"
        maxlength="200"
        show-word-limit
        :disabled="isDisabled"
      />
    </el-form-item>
    <!-- <el-form-item label="合同相关条款" prop="taskClause">
      <el-input
        v-model="currentTask.taskClause"
        placeholder="请输入合同相关条款"
        type="textarea"
        maxlength="200"
        show-word-limit
        :disabled="isDisabled"
      />
    </el-form-item> -->
    <el-form-item label="是否需要附件">
      <el-radio v-model="currentTask.attachment" :label="true" :disabled="isDisabled">需要</el-radio>
      <el-radio
        v-model="currentTask.attachment"
        :label="false"
        :disabled="isDisabled"
      >不需要</el-radio>
    </el-form-item>
    <el-form-item label="前置任务">
      <el-select v-model="currentTask.preTaskId" placeholder="选择前置任务" :disabled="isDisabled">
        <el-option
          key=" "
          label="无前置任务"
          value=""
        />
        <el-option
          v-for="dict in preTask"
          :key="dict.value"
          :label="dict.label"
          :value="dict.value"
        />
      </el-select>
    </el-form-item>
    <el-form-item>
      <el-button
        v-if="!isDisabled"
        type="primary"
        size="mini"
        :loading="nodeButtonLoading"
        @click="submitTaskAdd"
      >确 定</el-button>
      <el-button size="mini" @click="cancel">取 消</el-button>
    </el-form-item>
  </el-form>
</template>
<script>
import { getOverdueRemind } from '@/api/conf/overdueRemind'
import { deptTreeSelect } from '@/api/conf/seal'
import { updateTask } from '@/api/contract/fulfilTask'
import { firstErrorFocus } from '@/utils/validate'
export default {
  dicts: ['CONF_TASK_TYPE'],
  data() {
    return {
      currentTask: {},
      timeSelect: [],
      contractId: '',
      isDisabled: false,
      moneyDisabled: false,
      preTask: [],
      pickerOptions: {
        // disabledDate: (time) => {
        //   return time.getTime() < Date.now() - 8.64e7;
        // },
      },
      moneyOptions: [
        {
          value: 'input',
          label: '创建时填写'
        }
      ],
      defaultProps: {
        value: 'id',
        label: 'name',
        disabled: 'disabled'
      },
      nodeButtonLoading: false,
      // 可选的提醒时间
      setMarkRange: [],
      // 履约编辑节点任务表单校验
      addTaskRules: {
        taskId: [{ required: true, message: 'id不能为空', trigger: 'blur' }],
        label: [
          { required: true, message: '任务名称不能为空', trigger: 'blur' }
        ],
        taskType: [
          { required: true, message: '任务类型不能为空', trigger: 'blur' }
        ],
        taskAmount: [
          { required: true, message: '金额不能为空', trigger: 'blur' }
        ],
        amount: [
          { required: true, message: '节点金额不能为空', trigger: 'blur' },
          {
            pattern: /^(([1-9]{1}\d{0,9})|(0{1}))(\.\d{0,2})?$/,
            message: '小数点前最多10位数字，小数点后最多两位',
            trigger: 'blur'
          }
        ],
        deadline: [
          { required: true, message: '截止时间不能为空', trigger: 'blur' }
        ],
        taskRemind: [
          { required: true, message: '任务到期提醒不能为空', trigger: 'blur' }
        ],
        taskExecutor: [
          { required: true, message: '任务执行人不能为空', trigger: 'blur' }
        ]
      },
      // 部门树
      deptPersonOptions: undefined
    }
  },
  created() {
    this.getTreeselect()
  },
  methods: {
    taskTypeChange(selected) {
      this.$set(this.currentTask, 'taskRemind', '')
      getOverdueRemind(selected).then((response) => {
        this.timeSelect = response.data.remindRuleArray
      })
      this.updateMoney()
    },
    updateMoney() {
      if (this.currentTask.taskType != 1 && this.currentTask.taskType != 2) {
        this.$set(this.currentTask, 'amount', '0')
        this.$refs.moneyInput.init(this.currentTask.amount)
        this.moneyDisabled = true
      } else {
        this.moneyDisabled = false
      }
    },
    setTask(node, parent, contract) {
      this.currentTask = node
      this.$refs.moneyInput.init(this.currentTask.amount)
      if (this.currentTask.taskType != undefined) {
        getOverdueRemind(this.currentTask.taskType).then((response) => {
          this.timeSelect = response.data.remindRuleArray
        })
      }

      this.contractId = contract.contractId
      if (node.status == 2 || node.status == 3 || node.status == 4) {
        this.isDisabled = true
      } else {
        this.isDisabled = false
      }

      // 封装可选的前置任务
      this.preTask = []
      for (let i = 0; i < parent.children.length; i++) {
        if (
          parent.children[i].taskId &&
          node.taskId !== parent.children[i].taskId
        ) {
          this.preTask.push({
            label: parent.children[i].label,
            value: parent.children[i].taskId
          })
        }
      }

      this.updateMoney()
    },
    /** 查询部门下拉树结构 */
    getTreeselect() {
      deptTreeSelect().then((response) => {
        this.deptPersonOptions = response.data
      })
    },
    // 取消按钮
    cancel() {
      this.$emit('cancel')
    },
    // 任务新增表单提交
    submitTaskAdd() {
      this.$refs['taskForm'].validate((valid) => {
        if (valid) {
          this.nodeButtonLoading = true
          updateTask(this.contractId, this.currentTask).then((response) => {
            this.$emit('submit', response.data)
            this.nodeButtonLoading = false
          })
        } else {
          firstErrorFocus()
        }
      })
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
