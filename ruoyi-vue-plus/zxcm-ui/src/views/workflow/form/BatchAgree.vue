<template>
  <el-dialog
    title="审批同意"
    :visible.sync="visible"
    width="600px"
    destroy-on-close
    append-to-body
  >
    <el-form
      ref="formData"
      v-loading="loading"
      :rules="rules"
      :model="formData"
      status-icon
    >
      <el-form-item label="审批意见" prop="comment" label-width="120px">
        <el-input
          v-model="formData.comment"
          type="textarea"
          maxlength="300"
          placeholder="请输入审批意见"
          :autosize="{ minRows: 4 }"
          show-word-limit
        />
      </el-form-item>
      <el-form-item align="center">
        <el-button
          type="primary"
          size="mini"
          @click="submitForm('formData')"
        >提交</el-button>
        <el-button size="mini" @click="visible = false">取消</el-button>
      </el-form-item>
    </el-form>
  </el-dialog>
</template>
<script>
import request from '@/utils/request'

export default {
  props: {
    task: Object
  },

  data() {
    return {
      visible: false, // 弹出窗口，true弹出
      loading: false,
      formData: {
        nextNode: null,
        comment: '同意'
      },
      rows: [],
      nextNodeKey: '',
      rules: {
        nextNode: [
          { required: true, message: '请选择任务目标', trigger: 'change' }
        ],
        comment: [
          { required: true, message: '请输入审批意见', trigger: 'change' }
        ]
      },
    }
  },

  methods: {
    async show(rows) {
      this.rows = rows
      this.nextNodeKey = ''
      this.visible = true
    },
    // 提交表单数据
    submitForm(formName) {
      this.$refs[formName].validate(async(valid) => {
        if (valid) {
          // 校验通过，提交表单数据
          this.loading = true
          try {
            const variables = {
              comment: '【同意】' + this.formData.comment,
              pass: 'true'
            }

            request({
              url: '/activiti/process/batchComplete',
              method: 'post',
              data: {
                rows: this.rows,
                taskId: this.taskId,
                variables: JSON.stringify(variables),
              }
            })
              .then((response) => {
                if (response.code == 200) {
                  this.$message.success('提交成功')
                  // 将表单清空
                  this.$refs['formData'].resetFields()
                  // 关闭窗口
                  this.visible = false
                  //通知刷新待办
                  this.$EventBus.$emit("updateTipCount");
                  // 事件
                  this.$emit('backSuccess')
                }
                this.loading = false
              })
              .catch((error) => {
                this.loading = false
                //通知刷新待办
                this.$EventBus.$emit("updateTipCount");
                // 事件
                this.$emit('backSuccess')
              })
          } catch (e) {
            this.loading = false
          }
        }
      })
    }
  }
}
</script>
