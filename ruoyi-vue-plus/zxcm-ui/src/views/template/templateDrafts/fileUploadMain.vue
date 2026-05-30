<template>
  <div class="upload-file">
    <el-upload
      ref="upload"
      :action="uploadFileUrl"
      :before-upload="handleBeforeUpload"
      :on-error="handleUploadError"
      :on-success="handleUploadSuccess"
      :headers="headers"
      :show-file-list="false"
      class="upload-file-uploader"
    >
      <!-- 上传按钮 -->
      <el-input v-model="file.name" :placeholder="'支持'+fileType.join('/')+'文件'" :readonly="true" :disabled="true">
        <el-button slot="append" size="mini" type="primary">{{ butText }}</el-button>
      </el-input>

    </el-upload>
  </div>
</template>

<script>
import { getToken } from '@/utils/auth'

export default {
  name: 'FileUpload',
  props: {
    // 值
    value: [String, Object, Array],
    // 大小限制(MB)
    fileSize: {
      type: Number,
      default: 10
    },
    // 文件类型, 例如['png', 'jpg', 'jpeg']
    fileType: {
      type: Array,
      default: () => ['doc', 'docx', 'wps']
    },
    uploadModule: {
      type: String,
      default: 'template'
    }
  },
  data() {
    return {
      baseUrl: process.env.VUE_APP_BASE_API,
      uploadFileUrl: process.env.VUE_APP_BASE_API + '/conf/file/upload/' + this.uploadModule, // 上传的图片服务器地址
      downloadFileUrl: '/conf/file' + '/download/',
      headers: {
        token: 'Bearer ' + getToken()
      },
      file: {},
      butText: '上传'
    }
  },
  watch: {
    value: {
      handler(val) {
        if (val) {
          this.file = val
        } else {
          this.file = {}
          return {}
        }
      },
      deep: true,
      immediate: true
    }
  },
  methods: {
    // 上传前校检格式和大小
    handleBeforeUpload(file) {
      // 校检文件类型
      if (this.fileType) {
        let fileExtension = ''
        if (file.name.lastIndexOf('.') > -1) {
          fileExtension = file.name.slice(file.name.lastIndexOf('.') + 1)
        }

        const isTypeOk = this.fileType.some((type) => {
          if (fileExtension == type) return true
          //   if (file.type.indexOf(type) > -1) return true;
          //   if (fileExtension && fileExtension.indexOf(type) > -1) return true;
          return false
        })
        if (!isTypeOk) {
          this.$message.error(
            `文件格式不正确, 请上传${this.fileType.join('/')}格式文件!`
          )
          return false
        }
      }
      // 校检文件大小
      if (this.fileSize) {
        const isLt = file.size / 1024 / 1024 < this.fileSize
        if (!isLt) {
          this.$message.error(`上传文件大小不能超过 ${this.fileSize} MB!`)
          return false
        }
      }
      return true
    },
    // 上传失败
    handleUploadError() {
      this.$message.error('上传失败, 请重试')
    },
    // 上传成功回调
    handleUploadSuccess(res, file) {
      this.$message.success('上传成功')
      this.file = {
        fileId: res.data.fileId,
        name: res.data.fileName,
        url: res.data.url
      }
      this.butText = '重新上传'
      this.$emit('input', this.file)
    }
  }
}
</script>

<style lang="scss"></style>
<style scoped lang="scss">
.upload-file-uploader {
  margin-bottom: 5px;
}
.upload-file-list .el-upload-list__item {
  border: 1px solid #e4e7ed;
  line-height: 2;
  margin-bottom: 10px;
  position: relative;
}
.upload-file-list .ele-upload-list__item-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  color: inherit;
}
.ele-upload-list__item-content-action .el-link {
  margin-right: 10px;
}
</style>
