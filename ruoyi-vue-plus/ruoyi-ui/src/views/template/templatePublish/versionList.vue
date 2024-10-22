<template>
  <el-dialog
    title="版本管理"
    :visible.sync="dialogVisible"
    :width="width"
    append-to-body
    destroy-on-close
    class="Jdialog Jdialog_center"
  >
    <div>
      <el-table v-loading="loading" :data="templates">
        <el-table-column property="templateName" width="180" label="模板名" />
        <el-table-column property="templateCode" width="180" label="模板编号" />
        <el-table-column property="version" width="80" label="版本号" />
        <el-table-column property="versionShow" width="80" label="版本状态">
          <template slot-scope="scope">
            <el-tag
              v-if="scope.row.versionShow === '0'"
              type="info"
            >停用</el-tag>
            <el-tag
              v-else-if="scope.row.versionShow === '1'"
              type="primary"
            >发布中</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="发布时间" prop="publishTime" width="150" />
        <el-table-column label="操作">
          <template slot-scope="scope">
            <el-button
              type="text"
              size="mini"
              :disabled="scope.row.versionShow === '1'"
              @click="changeVersion(scope.row)"
            >发布</el-button>
            <el-button
              icon="el-icon-download"
              size="mini"
              type="text"
              @click="showDownload(scope.row)"
            >下载文件</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
    <div slot="footer" class="dialog-footer">
      <el-button @click="dialogVisible = false">关 闭</el-button>
    </div>
    <fileDialog ref="fileDialog" />
  </el-dialog>
</template>

<script>
import request from '@/utils/request'
import { versionList, changeVersion } from '@/api/template/templatePublish'
import fileDialog from '@/views/components/BizDialog/DocDialog/draftFiles.vue'
export default {
  components: { fileDialog },
  props: {
    width: {
      type: String,
      default: '900px'
    }
  },
  data() {
    return {
      // 加载状态
      loading: false,
      // 遮罩层
      dialogVisible: false,
      templates: [],
      template: {}
    }
  },
  methods: {
    show(row) {
      this.template = row
      this.getVersionList()
    },
    showDownload(row) {
      this.$refs.fileDialog.show(row)
    },
    getVersionList() {
      versionList({ templateCode: this.template.templateCode }).then((res) => {
        this.templates = res.data
        this.dialogVisible = true
      })
    },
    changeVersion(row) {
      // elementUI弹窗确认是否要变更
      this.$confirm('确认要更换当前版本吗？', '提示', { type: 'warning' }).then(
        () => {
          changeVersion({ templateId: row.id }).then((res) => {
            this.$modal.msgSuccess('更换版本成功')
            this.getVersionList()
            this.$emit('change')
          })
        }
      )
    }
  }
}
</script>
<style lang="scss" scoped></style>
