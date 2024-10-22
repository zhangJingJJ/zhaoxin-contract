<template>
  <el-dialog
    v-loading="loading"
    title="文档比对"
    :visible.sync="dialogVisible"
    width="300"
  >
    <div>
      <el-form
        ref="ruleForm"
        :model="form"
        :rules="rules"
        label-width="200px"
        style=""
      >
        <el-form-item label="定稿合同文档" prop="oldFile">
          <el-select v-model="form.oldFile" placeholder="请选择文件">
            <el-option
              v-for="item in oldFileList"
              :key="item.uid"
              :label="item.name"
              :value="item.uid"
              :disabled="item.disabled"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="双章文档" prop="newFile">
          <el-select v-model="form.newFile" placeholder="请选择文件">
            <el-option
              v-for="item in newFileList"
              :key="item.uid"
              :label="item.name"
              :value="item.uid"
              :disabled="item.disabled"
            />
          </el-select>
        </el-form-item>
      </el-form>
    </div>
    <span slot="footer" class="dialog-footer">
      <el-button @click="dialogVisible = false">取 消</el-button>
      <el-button type="primary" @click="handleCompare">比 对</el-button>
    </span>
  </el-dialog>
</template>

<script>
import myFileUpload from './fileUpload.vue'
import request from '@/utils/request'
import { mapGetters } from 'vuex'
export default {
  components: { myFileUpload },
  data() {
    return {
      loading: false,
      dialogVisible: false,
      baseUrl: process.env.VUE_APP_BASE_API,
      oldFileList: [],
      newFileList: [],
      form: {
        oldFile: '',
        newFile: ''
      },
      rules: {
        oldFile: [
          { required: true, message: '定稿合同文档还没有上传', trigger: 'blur' }
        ],
        newFile: [
          { required: true, message: '双章文档还没有上传', trigger: 'blur' }
        ]
      },
      // type:["pdf"]
      type: ['pdf', 'doc', 'docx', 'xls', 'xlsx']
    }
  },
  created() {},
  computed: {
    ...mapGetters(['userInfo'])
  },
  methods: {
    show(id, type, files) {
      this.form.oldFile = ''
      this.form.newFile = ''
      if (type == 'audit') {
        this.getList(id)
      }
      if (type == 'change') {
        this.getChangeFile(id)
      }
      this.newFileList = JSON.parse(files)
      this.setDisabled(this.newFileList)

      this.dialogVisible = true
    },
    getChangeFile(changeId) {
      this.loading = true
      request({
        url: '/contract/contractDetail/changeFiles',
        method: 'get',
        params: { changeId: changeId }
      }).then((response) => {
        this.oldFileList = JSON.parse(response.data.files)
        this.setDisabled(this.oldFileList)
        this.loading = false
      })
    },
    getList(contractId) {
      this.loading = true
      request({
        url: '/contract/contractDetail/contractFiles',
        method: 'get',
        params: { contractId: contractId }
      }).then((response) => {
        this.oldFileList = JSON.parse(response.data.files.fileGroupsJson)
        if (response.data.form) {
          var auditFiles = JSON.parse(response.data.form.uploadFile)
          if (auditFiles && auditFiles.length > 0) {
            this.oldFileList = this.oldFileList.concat(auditFiles)
          }
        }
        this.setDisabled(this.oldFileList)

        this.loading = false
      })
    },
    setDisabled(list) {
      for (var i = 0; i < list; i++) {
        var suffix = list[i].name.substring(list.name.lastIndexOf('.'))
        if (suffix == '.doc' || suffix == '.docx' || suffix == '.pdf' || suffix == '.xls' || suffix == '.xlsx') {
          list.disabled = false
        } else {
          list.disabled = true
        }
      }
    },
    handleCompare() {
      if (this.form.attachmentsOld && this.form.attachmentsOld.length > 0) {
        this.form.oldFile = this.form.attachmentsOld[0].uid
      }
      if (this.form.attachmentsNew && this.form.attachmentsNew.length > 0) {
        this.form.newFile = this.form.attachmentsNew[0].uid
      }

      this.$refs['ruleForm'].validate((valid) => {
        if (valid) {
          var data = {
            oldFileId: this.form.oldFile,
            newFileId: this.form.newFile
          }
          this.loading = true
          const that = this
          window.open(
              '/showTwoPdf?oldFileId=' + data.oldFileId + "&newFileId=" + data.newFileId,
              '_blank'
            )
          this.loading = false;
        }
      })
    }
  }
}
</script>

<style scoped lang="scss"></style>
