<template>
  <el-dialog
    class="zn-el-dialog"
    :title="`发起${this.ruleForm.type==2?'求助':'风险提醒'}`"
    :visible.sync="visible"
    width="500px"
  >
    <div style="height: 500px;padding: 16px;overflow: auto">
      <el-form ref="ruleForm" :model="ruleForm" :rules="rules" label-width="80px" class="demo-ruleForm">
        <el-form-item label="问题" prop="remarks">
          <el-input
            v-model="ruleForm.remarks"
            type="textarea"
            :rows="8"
            maxlength="500"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="引用正文" prop="content">
          <el-input v-model="ruleForm.content" type="textarea" :disabled="true" />
        </el-form-item>
        <el-form-item label="审批人员" prop="checkers">
          <el-checkbox-group v-model="ruleForm.checkers">
            <el-checkbox v-for="(item ,index) in arrUserList" :key="index" :label="item" style="width: 90%" name="type">{{ item.name }}</el-checkbox>

          </el-checkbox-group>
        </el-form-item>

      </el-form>

    </div>
    <div style="border-top: 1px solid #eee;text-align: center;padding: 10px;">
      <el-button size="small" @click="visible = false">取 消</el-button>
      <el-button size="small" type="primary" @click="submitForm('ruleForm')">确定</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { collabInfoCreate, collabUsers } from '@/api/WordEditor'

export default {
  name: 'ModalReminder',
  inject: ['contractId', 'curFile'],
  data() {
    return {
      visible: false,
      arrUserList: [],
      ruleForm: {
        checkers: [], // 选择的审查人员名单JSON，求助才填写；风险直接默认发起人
        content: '', // word选择的内容
        contractId: '', // 合同ID
        fileId: '', // 文件ID
        position: '', // 原文所在位置，用于快速定位
        remarks: '', // 提醒或求助描述，<500字；风险和求助都需要填写
        type: '' // 类型 1提醒  2求助
      },
      rules: {
        remarks: [
          { required: true, message: '请输入提醒或求助描述', trigger: 'blur' },
          { min: 3, max: 500, message: '长度在 3 到 500 个字符', trigger: 'blur' }
        ],
        checkers: [
          { type: 'array', required: true, message: '请至少选择一个人', trigger: 'change' }
        ]
      }
    }
  },
  methods: {
    async open(data) {
      this.visible = true

      this.$nextTick(() => {
        this.resetForm('ruleForm')
        Object.assign(this.ruleForm, data)
      })
      const res = await collabUsers(this.contractId)
      this.arrUserList = res.rows
    },
    close(done) {
      done()
    },
    async submitForm(formName) {
      const valid = await this.$refs[formName].validate()
      if (!valid) return
      const res = await collabInfoCreate({
        ...this.ruleForm,
        checkers: JSON.stringify(this.ruleForm.checkers)
      })

      this.visible = false
      this.$emit('change', this.ruleForm.position)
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
