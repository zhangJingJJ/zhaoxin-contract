<template>
  <el-dialog
    title="模板详情"
    :visible.sync="dialogVisible"
    :width="width"
    append-to-body
    destroy-on-close
    class="Jdialog Jdialog_center"
  >
    <el-form ref="form" :model="form" label-width="120px">
      <el-col :span="12">
        <el-form-item label="模板名称">
          <el-input v-model="form.templateName" readonly disabled />
        </el-form-item>

        <el-form-item label="适用合同类型" readonly>
          <el-input v-model="form.contractTypeName" readonly disabled />
        </el-form-item>
        
        <!--
        <el-form-item label="是否为关联模板">
          <el-input v-model="form.linkTemplateTypeName" readonly disabled />
        </el-form-item>-->

        <el-form-item label="摘要">
          <el-input v-model="form.remarks" readonly disabled />
        </el-form-item>

        <!-- <el-form-item label="模板正文">
          <el-input v-model="form.mainFileName" readonly disabled/>
        </el-form-item>
        <el-form-item label ="模板正文">
          <FileUploadView
            v-model="form.mainFileArray"
            uploadModule=""
            :limit="10"
            disabled
          />
        </el-form-item> -->
        <el-form-item label="模板正文">
          <div v-for="(item, index) of form.mainFileArray" :key="index">
            <el-row style="padding-right: 10px">
              <el-col :span="6">
                <el-button type="danger" size="mini">F</el-button>
              </el-col>
              <el-col :span="18">
                <el-link
                  :underline="false"
                  type="primary"
                  @click="editDoc(item.uid)"
                >{{ item.name }}</el-link>
              </el-col>
            </el-row>
          </div>
        </el-form-item>

        <el-form-item v-show="false" label="正文格式">
          <el-input v-model="form.mainFileFormatName" readonly disabled />
        </el-form-item>

        <!-- <el-form-item label="模板附件">
          <el-input v-model="form.attachmentsArrayName" readonly disabled/>
        </el-form-item>
        <el-form-item label="模板附件">
          <FileUploadView
            v-model="form.attachmentsArray"
            uploadModule=""
            :limit="10"
            style="width: 100%"
            disabled
          />
        </el-form-item> -->
        <el-form-item label="模板附件">
          <div v-for="(item, index) of form.attachmentsArray" :key="index">
            <el-row
              style="padding-right: 10px; padding-bottom: 5px"
            >
              <el-col :span="6">
                <el-button type="danger" size="mini">F</el-button>
              </el-col>
              <el-col :span="18">
                <el-link
                  :underline="false"
                  type="primary"
                  @click="editDoc(item.uid)"
                >{{ item.name }}</el-link>
              </el-col>
            </el-row>
          </div>
        </el-form-item>
      </el-col>
      <el-col :span="12">
        <el-form-item label="模板编号">
          <el-input v-model="form.templateCode" readonly disabled />
        </el-form-item>
        <el-form-item v-if="false" label="人员使用范围">
          <el-input v-model="form.scopeUserArrayName" readonly disabled />
        </el-form-item>
        <el-form-item label="部门使用范围">
          <el-input v-model="form.scopeDeptArrayName" type="textarea" readonly disabled />
        </el-form-item>
        <!--
        <el-form-item label="关联模板">
          <el-input v-model="form.linkTemplateArrayName" readonly disabled />
        </el-form-item>-->
      </el-col>
    </el-form>
    <div slot="footer" class="dialog-footer" />
  </el-dialog>
</template>

<script>
import { getTemplateDrafts } from '@/api/template/templateDrafts'
import FileUploadView from '@/components/FileUploadContract/view'
export default {
  name: 'TemplateDraftsViewDialog',
  components: { FileUploadView },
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
      // 表单参数
      form: {}
    }
  },
  methods: {
    editDoc(file) {
      const pathInfo = this.$router.resolve({
        path: '/fileView',
        query: { file: file }
      })
      window.open(pathInfo.href, '_document')
    },
    show(id) {
      this.dialogVisible = true
      this.loading = true
      this.getDetail(id)
    },
    close() {
      this.dialogVisible = false
    },
    /** 查询合同模板列表 */
    getDetail(id) {
      getTemplateDrafts(id).then(response => {
        this.loading = false
        this.form = response.data
        if (this.form.linkTemplateType == 0) {
          this.form.linkTemplateTypeName = '否'
        } else {
          this.form.linkTemplateTypeName = '是'
        }
        // 0 格式合同 1 非格式合同
        if (this.form.mainFileFormat == 0) {
          this.form.mainFileFormatName = '格式合同'
        } else {
          this.form.mainFileFormatName = '非格式合同'
        }
        let attachmentsArrayName = '暂无附件'
        if (this.form.attachmentsArray != null && this.form.attachmentsArray.length > 0) {
          attachmentsArrayName = ''
          for (let i = 0; i < this.form.attachmentsArray.length; i++) {
            attachmentsArrayName += ',' + this.form.attachmentsArray[i].attachmentFileName
          }
          attachmentsArrayName = attachmentsArrayName.substring(1, attachmentsArrayName.length)
        }
        this.form.attachmentsArrayName = attachmentsArrayName

        let scopeUserArrayName = ''
        if (this.form.scopeUserArray != null && this.form.scopeUserArray.length > 0) {
          for (let i = 0; i < this.form.scopeUserArray.length; i++) {
            scopeUserArrayName += ',' + this.form.scopeUserArray[i].name
          }
          scopeUserArrayName = scopeUserArrayName.substring(1, scopeUserArrayName.length)
        }
        this.form.scopeUserArrayName = scopeUserArrayName

        let scopeDeptArrayName = ''
        if (this.form.scopeDeptArray != null && this.form.scopeDeptArray.length > 0) {
          for (let i = 0; i < this.form.scopeDeptArray.length; i++) {
            scopeDeptArrayName += '、' + this.form.scopeDeptArray[i].name
          }
          scopeDeptArrayName = scopeDeptArrayName.substring(1, scopeDeptArrayName.length)
        }
        this.form.scopeDeptArrayName = scopeDeptArrayName

        let linkTemplateArrayName = '无'
        if (this.form.linkTemplateArray != null && this.form.linkTemplateArray.length > 0) {
          linkTemplateArrayName = ''
          for (let i = 0; i < this.form.linkTemplateArray.length; i++) {
            linkTemplateArrayName += ',' + this.form.linkTemplateArray[i].templateName
          }
          linkTemplateArrayName = linkTemplateArrayName.substring(1, linkTemplateArrayName.length)
        }
        this.form.linkTemplateArrayName = linkTemplateArrayName
        this.form.mainFileArray = [
          {
            uid: this.form.mainFileId,
            name: this.form.mainFileName
          }
        ]
        if (
          this.form.attachmentsArray != null &&
          this.form.attachmentsArray.length > 0
        ) {
          for (const index in this.form.attachmentsArray) {
            this.form.attachmentsArray[index].uid = this.form.attachmentsArray[index].fileId
            this.form.attachmentsArray[index].name = this.form.attachmentsArray[index].attachmentFileName
            this.form.attachmentsArray[index].url = this.form.attachmentsArray[index].attachmentFilePath
            this.form.attachmentsArray[index].fileFormat = this.form.attachmentsArray[index].attachmentFileFormat
          }
        }
      })
    }
  }
}
</script>
<style lang="scss" scoped>
::v-deep .custom-label {
  font-size: 14px !important;
  color: #909399 !important;
}

::v-deep .custom-content {
  font-size: 16px !important;
  color: #303133 !important;
  font-weight: bold !important;
}

::v-deep .el-input-group__append,
.el-input-group__prepend {
  background-color: #1890ff;
  color: #fff;
}

.task-header {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.task-title {
  display: inline-block;
  margin-right: 15px;
  font-size: 20px;
  font-weight: bold;
}

.template-number {
  padding: 10px;
  color: #909399;
}

.template-title {
  padding: 10px;
  font-size: 16px;
  line-height: 1.5;
}

.template-info {
  padding: 10px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  font-size: 12px;

  &.bg {
    background: #ebeef5;
  }

  .template-time {
    color: #909399;
  }
}
</style>
