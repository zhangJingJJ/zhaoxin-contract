<template>
  <el-dialog
    class="zn-el-dialog"
    title="退出协同原因"
    :visible.sync="visible"
    append-to-body
    width="500px"
  >
    <div style="height: 300px; padding: 32px 16px">
      <el-form
        ref="ruleForm"
        :model="ruleForm"
        :rules="rules"
        label-width="110px"
        class="demo-ruleForm"
      >
        <el-form-item label="" label-width="10px" prop="exitRemark">
          <el-input
            v-model="ruleForm.exitRemark"
            type="textarea"
            :rows="8"
            :minlength="2"
            placeholder="请填写退出原因"
            :maxlength="50"
            show-word-limit
          />
        </el-form-item>
      </el-form>
    </div>
    <div style="border-top: 1px solid #eee; text-align: center; padding: 10px">
      <el-button size="small" @click="visible = false">取 消</el-button>
      <el-button
        size="small"
        type="primary"
        @click="submitForm('ruleForm')"
      >确定</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { collabExit } from '@/api/WordEditor'

export default {
  name: 'ModalReminder',
  data() {
    return {
      visible: false,
      ruleForm: {
        exitRemark: '',
        contractId: undefined
      },
      rules: {
        exitRemark: [
          { required: true, message: '请输入退出协同原因', trigger: 'blur' },
          {
            min: 3,
            max: 50,
            message: '长度在 2 到 50 个字符',
            trigger: 'blur'
          }
        ]
      }
    }
  },
  methods: {
    open(contractId) {
      this.visible = true
      this.$nextTick(() => {
        this.resetForm('ruleForm')
        this.ruleForm.contractId = contractId
      })
    },
    close(done) {
      done()
    },
    async submitForm(formName) {
      const validate = await this.$refs[formName].validate()
      if (!validate) return
      //console.log(this.ruleForm)
      await collabExit(this.ruleForm)
      window.localStorage.setItem('yz', '退出协同')
      this.$message.success('操作成功！')
      // 广播更新
      const refreshChannel = new BroadcastChannel('refresh-channel')
      refreshChannel.postMessage('collateUpdate')
      //通知刷新待办
      this.$EventBus.$emit("updateTipCount");
      setTimeout(() => {
        window.close()
      }, 1000)
      this.visible = false
    },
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
  padding: 0px !important;
}
.el-dialog__header {
  padding: 10px !important;
  border-bottom: 1px solid #eee;
}
.el-dialog__headerbtn {
  top: 13px;
}
</style>
<style lang="scss" scoped>
.zn-chat-topic-quote {
  padding: 10px;
  background: #f9f9f9;
  text-align: justify;
}
</style>
