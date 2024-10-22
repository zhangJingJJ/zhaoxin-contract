<template>
  <el-dialog
    v-loading="loading"
    title="创建新版本"
    :visible.sync="dialogVisible"
    width="400px"
    :before-close="handleClose"
    class="Jdialog Jdialog_center transfer-dialog"
    :close-on-click-modal="false"
  >
    <el-form style="padding:20px;">
      <el-row :gutter="40">
        <el-col :span="24">
          <el-form-item label="当前版本号" label-width="200">
            <el-input v-model="oldVersion" readonly />
          </el-form-item>
          <el-form-item label="新版本号" label-width="200">
            <el-input v-model="newVersion" />
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>
    <span slot="footer" class="dialog-footer">
      <el-button @click="dialogVisible = false">取 消</el-button>
      <el-button type="primary" @click="submit">确 定</el-button>
    </span>
  </el-dialog>
</template>
<script>
import { addNewVersion } from '@/api/template/templatePublish'

export default {
  data() {
    return {
      dialogVisible: false,
      loading: true,
      template: {},
      oldVersion: '',
      oldVerionShow: '',
      newVersion: '',
      newVersionShow: '',
      form: {

      }
    }
  },
  methods: {
    showDialog(template) {
      this.dialogVisible = true
      this.loading = true
      this.selectedFiles = []
      this.template = template
      this.oldVersion = template.version
      this.newVersion = (parseInt(this.oldVersion) + 1) + '.0'
    },
    submit() {
      this.form.fileGroupsVersionName = this.newVersion
      this.form.fileGroupsJson = JSON.stringify(this.selectedFiles)
      addNewVersion({
        newVersion: this.newVersion,
        templateId: this.template.id
      }).then(
        res => {
          this.$modal.msgSuccess('创建新版本成功')
          this.$emit('reload')
          this.dialogVisible = false
          this.$emit('goToDraft')
        }
      )
    },
    handleClose(done) {
      done()
    }
  }
}
</script>
