<template>
  <div class="fields">
    <div style="padding:8px 16px;margin-bottom:10px;border-bottom:1px solid #eee;display: flex;justify-content: space-between;align-items: center;">
      <span style="padding-left: 10px;border-left:4px solid #1890ff;border-radius: 2px;">合同要素</span>
      <el-button size="mini" type="primary" @click="add">创建要素</el-button>
    </div>
    <div style="padding:10px;">
      <el-table
        size="mini"
        :data="tableData"
        style="width: 100%;"
      >
        <el-table-column
          prop="name"
          label="要素名称"
        />
        <el-table-column
          prop="type"
          label="类型"
          header-align="center"
        />
        <el-table-column
          prop="field"
          header-align="center"
          label="关联字段"
        />
        <el-table-column
          align="center"
          label="操作"
          width="100"
        >
          <template slot-scope="scope">
            <el-button type="text" size="small" @click="handleClick(scope.row)">编辑</el-button>
            <el-button type="text" style="color:red" size="small">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
    <ModalForm ref="ModalForm" />
  </div>
</template>
<script>
import ModalForm from './ModalForm.vue'
export default {
  components: { ModalForm },
  inject: ['contractId', 'curFile'],
  data() {
    return {
      curFileId: null,
      fileList: [],
      tableData: [
        {
          name: '销售方',
          type: '字段要素',
          field: '合作方'
        }, {
          name: '付款方式',
          type: '条款要素',
          field: '付款条款'
        }]

    }
  },
  methods: {
    add() {
      this.$refs.ModalForm.open()
    },
    close() {
      window.close()
    }
  }
}
</script>
<style lang="scss">
.fields{
width: 500px;
  height: 100%;
  background: #fff;

  border-left: 1px solid #eee;
}
.el-table {
  border-top: none;
}
.el-table--mini .el-table__cell{
  padding: 2px 0;
}
.el-table .el-table__header-wrapper th, .el-table .el-table__fixed-header-wrapper th{
  height: 34px;
}
</style>
