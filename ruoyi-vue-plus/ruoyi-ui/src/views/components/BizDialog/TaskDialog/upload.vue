<template>
  <el-dialog
    title="附件上传"
    :visible.sync="dialogVisible"
    :width="width"
    append-to-body
    destroy-on-close
    class="Jdialog Jdialog_center"
  >
    <el-form ref="form" :model="form" :rules="rules" label-width="100px">
      <el-form-item label="文件类型" prop="fileType">
        <el-select
          v-model="form.fileType"
          placeholder="请选择文件类型"
          clearable
        >
          <el-option
            v-for="dict in dict.type.TASK_MESSAGE_FILE_TYPE"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="文件上传" prop="uploadFile">
        <FileUploadContract
          v-model="form.uploadFile"
          upload-module="task"
          :limit="1"
          :file-size="70"
          :file-type="fileType"
          style="width: 100%"
          @input="fileUploadSuccess($event)"
        />
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button type="primary" @click="handleSubmit">确 定</el-button>
      <el-button @click="dialogVisible = false">取 消</el-button>
    </div>
  </el-dialog>
</template>

<script>
import {
  listFulfilTaskMessage,
  addFulfilTaskMessage
} from '@/api/contract/fulfilTaskMessage'
export default {
  dicts: ['TASK_MESSAGE_FILE_TYPE'],
  props: {
    width: {
      type: String,
      default: '600px'
    }
  },
  data() {
    return {
      // 文件类型
      fileType: ['png', 'jpg', 'jpeg', 'pdf'],
      // 遮罩层
      dialogVisible: false,
      // 表单
      form: {
        uploadFile: [],
        fileType: ''
      },
      taskObj: {},
      rules: {
        fileType: {
          required: true,
          message: '文件类型不能为空',
          trigger: 'blur'
        },
        uploadFile: {
          required: true,
          message: '文件不能为空',
          trigger: 'blur'
        }
      }
    }
  },
  methods: {
    show(task) {
      this.dialogVisible = true
      this.taskObj = task
      this.form = {
        uploadFile: [],
        fileType: ''
      }
    },
    handleSubmit() {
      this.$refs['form'].validate((valid) => {
        if (valid) {
          const data = {
            taskId: this.taskObj.taskId,
            type: 2,
            message: '',
            fileType: this.form.fileType,
            fileId: this.form.uploadFile[0].uid,
            fileName: this.form.uploadFile[0].name
          }
          addFulfilTaskMessage(data).then((response) => {
            this.dialogVisible = false
            this.$emit('refresh')
          })
        }
      })
    },
    fileUploadSuccess(list) {}
  }
}
</script>
<style lang="scss" scoped></style>
