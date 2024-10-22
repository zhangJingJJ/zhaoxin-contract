<template>
  <el-dialog
    class="zn-el-dialog"
    title="协同日志列表"
    :visible.sync="visible"
    append-to-body
    width="500px"
  >
    <div style="height: 500px;padding:32px 16px;overflow: auto;">
      <el-timeline>
        <el-timeline-item v-for="(item,index) in arrList" :key="index" color="#0bbd87" :timestamp="item.createTime" placement="top">
          <el-card shadow="never">
            <h4 style="margin-bottom: 10px;">{{ item.userName }} <span style="color: #0a84ff;">{{ typeCn[item.type] }}</span> </h4>
            <p>{{ item.remark }}</p>
          </el-card>
        </el-timeline-item>

      </el-timeline>
    </div>
    <!--    <div style="border-top: 1px solid #eee;text-align: center;padding: 10px;">-->
    <!--      <el-button  size="small"  @click="visible = false">取 消</el-button>-->
    <!--      <el-button size="small" type="primary" @click="submitForm('ruleForm')">确定</el-button>-->
    <!--    </div>-->
  </el-dialog>
</template>

<script>
import { collabReord } from '@/api/WordEditor'

export default {
  name: 'ModalReminder',
  data() {
    return {
      visible: false,
      arrList: [],
      ruleForm: {
        exitRemark: '',
        contractId: undefined
      },
      typeCn: {
        1: '发起协同',
        2: '修改正文文档',
        3: '退出协同',
        8: '修改协同人',
        9: '结束协同'
      },
      rules: {
        exitRemark: [
          { required: true, message: '请输入退出协同原因', trigger: 'blur' },
          { min: 3, max: 50, message: '长度在 2 到 50 个字符', trigger: 'blur' }
        ]
      }
    }
  },
  methods: {
    async open(contractId) {
      this.visible = true
      const res = await collabReord(contractId)
      console.log(res)
      this.arrList = res.rows
    },
    close(done) {
      done()
    },
    // async submitForm(formName) {
    //   const validate = await this.$refs[formName].validate()
    //   if (!validate) return
    //   console.log(this.ruleForm)
    //   await collabExit(this.ruleForm)
    //   this.$message.success('操作成功！')
    //   setTimeout(() => {
    //     window.close()
    //   }, 500)
    //   this.visible = false
    // },
    resetForm(formName) {
      this.$refs[formName].resetFields()
    }
  }
}
</script>
<style>
.el-dialog:not(.is-fullscreen) {
  margin-top: 16vh !important;
}
.zn-el-dialog .el-dialog__body {
  padding: 0px!important;
}
.el-dialog__header {
  padding: 10px!important;
  border-bottom: 1px solid #eee;
}
.el-dialog__headerbtn {
  top:13px
}
</style>
<style lang="scss" scoped>
.zn-chat-topic-quote {
  padding: 10px;
  background: #f9f9f9;
  text-align: justify;
}

</style>
