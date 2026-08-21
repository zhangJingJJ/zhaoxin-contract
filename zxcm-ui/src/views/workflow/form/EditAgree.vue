
<template>
  <el-dialog
    title="修订送文"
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
      <el-form-item label="修订说明" prop="comment" label-width="120px">
        <el-input
          v-model="formData.comment"
          type="textarea"
          maxlength="300"
          placeholder="请输入修订说明"
          :autosize="{ minRows: 4 }"
          show-word-limit
        />
      </el-form-item>
      <!-- <el-form-item
        label="提交到"
        prop="nextNode"
        label-width="120px"
        v-if="options.length > 0"
      >
        <el-select v-model="formData.nextNode" placeholder="请选择">
          <el-option
            v-for="(item,index) of options"
            :key="index"
            :value="item"
            :label="item"
          >
          </el-option>
        </el-select>
      </el-form-item> -->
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
        comment: null
      },
      taskId: '',
      processInstanceId: '',
      nextNodeKey: '',
      rules: {
        nextNode: [
          { required: true, message: '请选择任务目标', trigger: 'change' }
        ],
        comment: [
          { required: true, message: '请输入修订说明', trigger: 'change' }
        ]
      },
      options: []
    }
  },

  methods: {
    async show(processInstanceId, taskId) {
      this.options = []
      this.taskId = taskId
      this.nextNodeKey = ''
      this.processInstanceId = processInstanceId
      // const { data } = await request({
      //   url: "/activiti/process/toTasks",
      //   method: "get",
      //   params: {
      //     processInstanceId: processInstanceId,
      //     taskId: taskId,
      //   },
      // });
      // console.log(data);
      this.visible = true
      // this.options = data.nextNode;
      // this.nextNodeKey = data.nextNodeKey;
    },
    // 提交表单数据
    submitForm(formName) {
      this.$refs[formName].validate(async(valid) => {
        if (valid) {
          // 校验通过，提交表单数据
          this.loading = true
          try {
            const variables = {
              comment: '' + this.formData.comment,
              pass: 'true'
            }

            request({
              url: '/activiti/process/complete',
              method: 'post',
              data: {
                instanceId: this.processInstanceId,
                taskId: this.taskId,
                variables: JSON.stringify(variables),
                nextNode: this.formData.nextNode,
                nextNodeKey: this.nextNodeKey
              }
            })
              .then((response) => {
                if (response.code == 200) {
                  //通知刷新待办
                  this.$EventBus.$emit("updateTipCount");
                  this.$message.success('提交成功')
                  // 将表单清空
                  this.$refs['formData'].resetFields()
                  // 关闭窗口
                  this.visible = false
                  // 事件
                  this.$emit('backSuccess')
                }
                this.loading = false
              })
              .catch((error) => {
                this.loading = false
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
