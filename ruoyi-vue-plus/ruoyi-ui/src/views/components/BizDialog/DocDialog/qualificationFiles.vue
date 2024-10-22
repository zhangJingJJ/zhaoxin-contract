<template>
  <el-dialog
    title="下载文档"
    :visible.sync="dialogVisible"
    :width="width"
    append-to-body
    destroy-on-close
    class="Jdialog Jdialog_center"
  >

    <el-table
      v-loading="loading"
      :data="docsList"
      @selection-change="handleSelectionChange"
    >
      <el-table-column v-if="false" label="主键" align="center" prop="docId" />
      <el-table-column type="selection" width="50" align="center" />
      <!-- <el-table-column
        property="type"
        width="150"
        label="文件类型"
      >
        <template slot-scope="scope">
          <el-tag v-if="scope.row.type == '0'">正文</el-tag>
          <el-tag v-else type="info">附件</el-tag>
        </template>
      </el-table-column> -->
      <el-table-column
        label="文件名称"
        prop="name"
      >
        <template slot-scope="scope">
          <!--
            <el-button v-if="scope.row.type == '0'" type="primary" size="mini">正</el-button>
            <el-button v-if="scope.row.type == '1'" type="warning" size="mini" icon="el-icon-paperclip"></el-button>
            -->
          <i class="el-icon-notebook-2" style="color:black;" />
          {{ scope.row.name }}
        </template>
      </el-table-column>
    </el-table>
    <div slot="footer" class="dialog-footer">
      <el-button type="primary" @click="handleDownload">下 载</el-button>
      <el-button @click="dialogVisible = false">取 消</el-button>
    </div>
  </el-dialog>
</template>

<script>
import request from '@/utils/request'
export default {
  props: {
    width: {
      type: String,
      default: '800px'
    }
  },
  data() {
    return {
      // 加载状态
      loading: false,
      // 遮罩层
      dialogVisible: false,
      // 文档表格数据
      docsList: [],
      // 选中数组
      ids: [],
      // 表单
      form: {}
    }
  },
  methods: {
    show(row) {
      this.getList(row.id)
      this.ids = []
      this.dialogVisible = true
    },
    getList(id) {
      this.loading = true
      this.docsList = []; 
      request({
        url: '/contract/qualificationApply/details/'+ id,
        method: 'get',
      }).then((response) => {
        for (var i = 0; i < response.data.qualificationFilesArray.length; i++) {
          this.docsList.push({
            uid: response.data.qualificationFilesArray[i].uid,
            name: response.data.qualificationFilesArray[i].name,
            url: response.data.qualificationFilesArray[i].url
          })
        }
        this.loading = false
      })
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.uid)
    },
    // 下载文档
    handleDownload() {
      if (this.ids.length == 0) {
        this.$message.error('请先选择要下载的文件')
      } else {
        this.$download.zipPost('/contract/qualificationApply/downloadZip/', this.ids,`资质文件${new Date().getTime()}`)
      }
    }
  }
}
</script>
<style lang="scss" scoped>
</style>
