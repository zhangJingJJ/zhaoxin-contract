<template>
  <div v-loading="loading" style="background-color:white;">
    <div style="border-radius: 2px;padding-top:30px;">
      <div style="text-align:center;font-size:24px;padding:30px;">合同比对工具</div>
      <div style="text-align:center;">
        <b>为提高比对准确度，请尽量使用相同格式的文档做比对</b> <br>
        本算法仅支持文本内容的比对，图片部分仍然需要操作人员来核对
      </div>
    </div>
    <div>
      <el-form ref="ruleForm" :model="form" :rules="rules" label-width="100px" style="padding:80px 0;width:500px;margin:0 auto;">
        <el-form-item label="原文件" prop="oldFile">
          <myFileUpload v-model="form.attachmentsOld" :file-size="70" :limit="1" :file-type="type" />
        </el-form-item>
        <el-form-item label="新文件" prop="newFile">
          <myFileUpload v-model="form.attachmentsNew" :file-size="70" :limit="1" :file-type="type" />
        </el-form-item>
        <el-form-item>
          <el-button
            type="primary"
            @click="handleCompare"
          >开始比对</el-button>
        </el-form-item>
      </el-form>
    </div>
    <compareResultDialog ref="compareResultDialog"/>
  </div>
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
      baseUrl: process.env.VUE_APP_BASE_API,
      form: {
        oldFile: '',
        newFile: ''
      },
      rules: {
        oldFile: [{ required: true, message: '请选择定稿合同文档', trigger: 'blur' }],
        newFile: [{ required: true, message: '请上传要比对的文档', trigger: 'blur' }]
      },
      // type:["pdf"]
      type: ['pdf', 'doc', 'docx', 'xls', 'xlsx']
    }
  },
  computed: {
    ...mapGetters(['userInfo'])
  },
  created() {

  },
  methods: {
    handleCompare() {
      if (this.form.attachmentsOld && this.form.attachmentsOld.length > 0) {
        this.form.oldFile = this.form.attachmentsOld[0].url
      }
      if (this.form.attachmentsNew && this.form.attachmentsNew.length > 0) {
        this.form.newFile = this.form.attachmentsNew[0].url
      }

      this.$refs['ruleForm'].validate((valid) => {
        if (valid) {
          var data = {
            oldFile: this.form.oldFile,
            newFile: this.form.newFile
          }
          this.loading = true
          const that = this
          request({
            url: '/compare/fileCompare',
            method: 'post',
            data: data,
            timeout: 3 * 60 * 1000
          }).then(res => {
            this.loading = false
            var url1 = this.baseUrl + '/common/temp/resource?resource=' + res.data.destOld + '&tenantId=' + this.userInfo.tenantId
            var url2 = this.baseUrl + '/common/temp/resource?resource=' + res.data.destNew + '&tenantId=' + this.userInfo.tenantId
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

<style scoped lang="scss">

</style>
