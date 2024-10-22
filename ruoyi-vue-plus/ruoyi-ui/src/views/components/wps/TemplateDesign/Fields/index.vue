<template>
  <div class="fields">
    <div style="padding:8px 16px;margin-bottom:10px;border-bottom:1px solid #eee;display: flex;justify-content: space-between;align-items: center;">
      <span style="padding-left: 10px;border-left:4px solid #1890ff;border-radius: 2px;">合同要素</span>
      <el-button size="mini" type="primary" :loading="!pluginLoaded" @click="add">创建要素</el-button>
    </div>
    <div style="padding:0 10px;">
      <el-table
        size="mini"
        :data="tableData"
        height="84vh"
        style="width: 100%;"
        @row-click="onTableRow"
      >
        <el-table-column
          prop="elementName"
          label="要素名称"
        />
        <el-table-column
          prop="elementType"
          label="类型"
          align="center"
        >
          <template slot-scope="scope">
            {{ elementTypeCn[scope.row.elementType] }}
          </template>
        </el-table-column>
        <el-table-column
          prop="objectName"
          align="center"
          label="关联字段"
        />
        <el-table-column
          align="center"
          label="操作"
          width="100"
        >
          <template slot-scope="scope">
            <el-button type="text" size="small" @click="onEdite(scope.row)">编辑</el-button>
            <el-button type="text" style="color:red" size="small" @click="onRemove(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
    <ModalForm ref="ModalForm" @change="onModalForm" />
  </div>
</template>
<script>
import ModalForm from './ModalForm.vue'
import { draftElementALl, draftElementRemove } from '@/api/contract/wordEditor'
export default {
  components: { ModalForm },
  inject: ['onlyoffice'],

  data() {
    return {
      curFileId: null,
      fileList: [],
      elementTypeCn: ['字段库', '条款库', '签约方'],
      tableData: [],
      pluginLoaded: false
    }
  },
  mounted() {
    // const res = await draftInfo(this.$route.query.id)
    this.getList()
  },
  methods: {
    setPluginLoaded(data) {
      this.pluginLoaded = data
    },
    onEdite(row) {
      this.$refs.ModalForm.open({
        id: row.id
      })
    },
    onTableRow(row) {
      this.onlyoffice().selectContentControl('' + row.docId)
    },
    async getList() {
      const res = await draftElementALl(this.$route.query.id)
      this.tableData = res.data
    },
    onRemove({ id, elementName, docId }) {
      this.$modal.confirm('是否确认删除模板编号为"' + elementName + '"的数据项？').then(async() => {
        const res = await draftElementRemove(id)
        this.onlyoffice().deleteContentControl('' + docId)
        this.$modal.msgSuccess('删除成功')
        this.getList()
      }).finally(() => {
        // this.loading = false;
      })
    },
    add() {
      this.$refs.ModalForm.open({
        content: '', // 元素
        templateId: this.$route.query.id// 模板ID
      })
    },
    onModalForm() {
      this.getList()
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
