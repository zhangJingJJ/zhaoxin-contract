<template>
  <!-- 新增履约节点表单 -->
  <el-form
    ref="nodeForm"
    :model="currentNode"
    :rules="addNodeRules"
    label-position="top"
  >
    <el-form-item label="履约节点名称" prop="label">
      <el-input
        v-model="currentNode.label"
        placeholder="请输入履约节点名称"
        maxlength="30"
        show-word-limit
        :disabled="isDisabled"
      />
    </el-form-item>
    <el-form-item label="节点金额" prop="amount">
      <MoneyInput
        ref="moneyInput"
        v-model="currentNode.amount"
        placeholder="请输入节点金额"
        maxlength="17"
        show-word-limit
        :disabled="isDisabled"
      />
    </el-form-item>
    <el-form-item label="截止时间" prop="deadline">
      <el-date-picker
        v-model="currentNode.deadline"
        :disabled="isDisabled"
        :picker-options="pickerOptions"
        type="date"
        format="yyyy-MM-dd"
        placeholder="选择日期"
        value-format="timestamp"
      />
    </el-form-item>
    <el-form-item>
      <el-button
        v-if="!isDisabled"
        type="primary"
        size="mini"
        :loading="nodeButtonLoading"
        @click="submitNodeAdd"
      >确 定</el-button>
      <el-button size="mini" @click="cancel">取 消</el-button>
    </el-form-item>
  </el-form>
</template>

<script>
import { updateNode } from '@/api/contract/fulfilTask'
export default {
  data() {
    return {
      nodeButtonLoading: false,
      contractId: '',
      isDisabled: false,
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
      currentNode: {},
      // 履约新增节点任务表单校验
      addNodeRules: {
        label: [
          { required: true, message: '节点名称不能为空', trigger: 'blur' }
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
        ]
      }
    }
  },
  created() {},
  methods: {
    setNode(node, contract) {
      if (!node.amount) {
        node.amount = 0
      }
      this.currentNode = node
      this.$refs.moneyInput.init(this.currentNode.amount)
      this.contractId = contract.contractId
      if (node.status == 2 || node.status == 3 || node.status == 4) {
        this.isDisabled = true
      } else {
        this.isDisabled = false
      }
    },
    // 取消按钮
    cancel() {
      this.$emit('cancel')
    },
    // 节点新增确认
    submitNodeAdd() {
      this.$refs['nodeForm'].validate((valid) => {
        if (valid) {
          this.nodeButtonLoading = true
          updateNode(this.contractId, this.currentNode).then(response => {
            this.$emit('submit', response.data)
            this.nodeButtonLoading = false
          })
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
