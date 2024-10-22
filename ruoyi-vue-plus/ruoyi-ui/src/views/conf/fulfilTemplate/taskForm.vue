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
      />
    </el-form-item>
    <el-row :gutter="10">
      <el-col :span="12">
        <el-form-item label="任务类型" prop="taskType">
          <el-select
            v-model="currentTask.taskType"
            placeholder="请选择任务类型"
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
        <el-form-item label="金额" prop="taskAmount">
          <el-select v-model="currentTask.taskAmount" placeholder="请选择">
            <el-option
              v-for="item in moneyOptions"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            />
          </el-select>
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
      />
    </el-form-item>
    <el-row>
      <!--
      <el-col :span="12">
        <el-form-item label="截止时间" prop="taskEndTime">
          <el-date-picker
            clearable
            v-model="currentTask.taskEndTime"
            style="width: 100%"
            type="datetime"
            value-format="yyyy-MM-dd HH:mm:ss"
            placeholder="请选择截止时间"
          >
          </el-date-picker>
        </el-form-item>
      </el-col>
      -->
      <el-col :span="12">
        <el-form-item label="任务到期提醒" prop="taskRemind">
          <el-select
            v-model="currentTask.taskRemind"
            placeholder="请选择到期提醒时间"
            :disabled="currentTask.taskType == undefined"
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
      />
    </el-form-item>
    <!-- <el-form-item label="合同相关条款" prop="taskClause">
      <el-input
        v-model="currentTask.taskClause"
        placeholder="请输入合同相关条款"
        type="textarea"
        maxlength="200"
        show-word-limit
      />
    </el-form-item> -->
    <el-form-item label="是否需要附件">
      <el-radio v-model="currentTask.attachment" :label="true">需要</el-radio>
      <el-radio
        v-model="currentTask.attachment"
        :label="false"
      >不需要</el-radio>
    </el-form-item>
    <el-form-item>
      <el-button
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
export default {
  dicts: ['CONF_TASK_TYPE'],
  data() {
    return {
      currentTask: {},
      timeSelect: [],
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
    },
    setTask(node) {
      this.currentTask = node
      if (this.currentTask.taskType !== undefined) {
        getOverdueRemind(this.currentTask.taskType).then((response) => {
          this.timeSelect = response.data.remindRuleArray
        })
      }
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
          // console.log(this.currentTask);
          this.$emit('submit', this.currentTask)
          this.nodeButtonLoading = false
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
