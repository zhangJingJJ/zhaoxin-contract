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
      />
    </el-form-item>
    <el-form-item label="节点金额" prop="nodeAmount">
      <el-select v-model="currentNode.nodeAmount" placeholder="请选择" style="width:100%">
        <el-option
          v-for="item in moneyOptions"
          :key="item.value"
          :label="item.label"
          :value="item.value"
        />
      </el-select>
    </el-form-item>
    <el-form-item>
      <el-button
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
export default {
  data() {
    return {
      nodeButtonLoading: false,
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
        nodeAmount: [
          { required: true, message: '节点金额不能为空', trigger: 'blur' }
        ]
      }
    }
  },
  created() {},
  methods: {
    setNode(node) {
      this.currentNode = node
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
          this.$emit('submit', this.currentNode)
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
