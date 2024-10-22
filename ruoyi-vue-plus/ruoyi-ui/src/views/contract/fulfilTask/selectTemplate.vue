<template>
  <!-- 选择履约范例 -->
  <div>
    <el-table v-loading="loading" :data="templateList">
      <el-table-column
        key="name"
        label="履约范例名称"
        align="left"
        prop="name"
      />
      <el-table-column
        label="操作"
        align="center"
        width="160"
        class-name="small-padding fixed-width"
      >
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            @click="selectTemplate(scope.row)"
          >选择</el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script>
import { listAllFulfilTemplate } from '@/api/conf/fulfilTemplate'
import { changeTemplate } from '@/api/contract/fulfilTask'
export default {
  data() {
    return {
      nodeButtonLoading: false,
      contract: {},
      loading: false,
      templateList: [],
      templateNode: {},
      addTemplateRules: {}
    }
  },
  created() {},
  methods: {
    init(contract) {
      this.contract = contract

      // 查询模板列表
      this.loading = true
      listAllFulfilTemplate({ contractTypeId: contract.contractTypeId }).then(
        (response) => {
          this.templateList = response.data
          this.loading = false
        }
      )
    },
    // 取消按钮
    cancel() {
      this.$emit('cancel')
    },
    // 节点新增确认
    selectTemplate(row) {
      this.$confirm('选择范例会清空已创建的所有任务，确认要执行么?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        changeTemplate({
          contractId: this.contract.contractId,
          templateId: row.id
        }).then((response) => {
          this.loading = false
          this.$emit('submit', response.data)
        })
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
