<template>
  <el-dialog
    title="下载模板文件"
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
      <el-table-column
        property="type"
        width="150"
        label="文件类型"
      >
        <template slot-scope="scope">
          <el-tag v-if="scope.row.type == '0'">正文</el-tag>
          <el-tag v-else type="info">附件</el-tag>
        </template>
      </el-table-column>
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
      <el-table-column
        label="操作"
      >
        <template slot-scope="scope">
          <el-button type="text" size="mini" @click="handleDownload(scope.row)">下载</el-button>
        </template>
      </el-table-column>
    </el-table>
    <div slot="footer" class="dialog-footer">
      <el-button @click="dialogVisible = false">关 闭</el-button>
    </div>
  </el-dialog>
</template>

<script>
import request from '@/utils/request'
import { getTemplateDraftsDetail } from '@/api/template/templateDrafts'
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
      contractId: undefined,
      contractName: undefined,
      mainFile: {},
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
      this.getTemplateFile(row.id)
      this.dialogVisible = true
    },
    getTemplateFile(templateId) {
      this.loading = true
      this.docsList = []
      getTemplateDraftsDetail(templateId).then((response) => {
        this.mainFile = {
          id: response.data.mainFileId,
          name: response.data.mainFileName,
          url: response.data.mainFilePath,
          type: '0'
        }
        this.docsList.push(this.mainFile)
        for (var i = 0; i < response.data.attachmentsArray.length; i++) {
          this.docsList.push({
            id: response.data.attachmentsArray[i].fileId,
            name: response.data.attachmentsArray[i].attachmentFileName,
            url: response.data.attachmentsArray[i].attachmentFilePath,
            type: '1'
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
    handleDownload(row) {
      this.download(
        '/conf/file/download/' + row.id,
        {},
        row.name
      )
    }
  }
}
</script>
<style lang="scss" scoped>
</style>
