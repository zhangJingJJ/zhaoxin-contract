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
        <el-form-item label="比对的文档" prop="newFile">
          <myFileUpload
            v-model="form.attachmentsNew"
            :file-size="70"
            :limit="1"
            :file-type="type"
          />
        </el-form-item>
      </el-form>
      <compareResultDialog ref="compareResultDialog"/>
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
import compareResultDialog from '@/views/tool/pdfCompare/compareDialog'
export default {
  components: { myFileUpload, compareResultDialog },
  data() {
    return {
      loading: false,
      dialogVisible: false,
      baseUrl: process.env.VUE_APP_BASE_API,
      oldFileList: [],
      form: {
        oldFile: '',
        newFile: ''
      },
      rules: {
        oldFile: [
          { required: true, message: '原文件还没有上传', trigger: 'blur' }
        ],
        newFile: [
          { required: true, message: '新文件还没有上传', trigger: 'blur' }
        ]
      },
      // type:["pdf"]
      type: ['pdf', 'doc', 'docx', 'xls', 'xlsx']
    }
  },
  computed: {
    ...mapGetters(['userInfo'])
  },
  created() {},
  methods: {
    show(id, type) {
      this.form.oldFile = ''
      this.form.newFile = ''
      this.form.attachmentsNew = undefined
      if (type == 'audit') {
        this.getList(id)
      }
      if (type == 'change') {
        this.getChangeFile(id)
      }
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
        for (var i = 0; i < this.oldFileList; i++) {
          var suffix = this.oldFileList[i].name.substring(this.oldFileList[i].name.lastIndexOf('.'))
          if (suffix == '.doc' || suffix == '.docx' || suffix == '.pdf' || suffix == '.xls' || suffix == '.xlsx') {
            this.oldFileList[i].disabled = false
          } else {
            this.oldFileList[i].disabled = true
          }
        }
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
        for (var i = 0; i < this.oldFileList.length; i++) {
          var suffix = this.oldFileList[i].name.substring(this.oldFileList[i].name.lastIndexOf('.'))
          if (suffix == '.doc' || suffix == '.docx' || suffix == '.pdf' || suffix == '.xls' || suffix == '.xlsx') {
            this.oldFileList[i].disabled = false
          } else {
            this.oldFileList[i].disabled = true
          }
        }

        this.loading = false
      })
    },
     handleCompare() {
      if (this.form.attachmentsNew && this.form.attachmentsNew.length > 0) {
        this.form.newFile = this.form.attachmentsNew[0].url
      }

      this.$refs['ruleForm'].validate((valid) => {
        if (valid) {
          var data = {
            oldFileId: this.form.oldFile,
            newFile: this.form.newFile
          }
          this.loading = true
          const that = this
          request({
            url: '/compare/sealCompare',
            method: 'post',
            data: data,
            timeout: 3 * 60 * 1000
          }).then((res) => {
            this.loading = false
            var url1 =
              this.baseUrl +
              '/common/temp/resource?resource=' +
              res.data.destOld + '&tenantId=' + this.userInfo.tenantId;
            var url2 =
              this.baseUrl +
              '/common/temp/resource?resource=' +
              res.data.destNew + '&tenantId=' + this.userInfo.tenantId;
            res.data.destOld = url1;
            res.data.destNew = url2;
            window.sessionStorage.setItem(res.data.id, JSON.stringify(res.data));
            this.$refs.compareResultDialog.openDialog('/pdfCompare?id=' + res.data.id);
          }).catch(function() {
            that.loading = false
          })
        }
      })
    }
  }
}
</script>

<style scoped lang="scss"></style>
