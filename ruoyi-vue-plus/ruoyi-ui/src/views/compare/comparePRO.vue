<template>
  <div>
    <iframe v-if="preview_url" :src="preview_url" style="width: 100%;height: 100vh;border: none;" />
    <div v-else style="width: 900px;margin:150px auto;">
      <el-row>
        <el-col :span="12">
          <h3>标准文档</h3>
          <el-upload
            class="upload-demo"
            :multiple="false"
            :limit="1"
            :on-change="upload1Change"
            :on-remove="upload1Remove"
            drag
            action=""
            :auto-upload="false"
          >
            <i class="el-icon-upload" />
            <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
            <div slot="tip" class="el-upload__tip">只能上传.doc/.pdf文件，且不超过100MB</div>
          </el-upload>
        </el-col>
        <el-col :span="12">
          <h3>对比文档</h3>
          <el-upload
            :on-change="upload2Change"
            :on-remove="upload2Remove"
            class="upload-demo"
            drag
            :multiple="false"
            :limit="1"

            action=""
            :auto-upload="false"
          >
            <i class="el-icon-upload" />
            <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
            <div slot="tip" class="el-upload__tip">只能上传.doc/.pdf文件，且不超过100MB</div>
          </el-upload>
        </el-col>
      </el-row>
      <div style="text-align: center;padding: 100px 32px;">
        <el-button type="primary" size="medium" @click="fnBd">开始比对</el-button>
      </div>
    </div>
  </div>
</template>

<script>
import axios from 'axios'
import { Loading } from 'element-ui'
// 图片文件转为 base64
const file2Base64 = (file) => {
  return new Promise((resolve, reject) => {
    const reader = new FileReader()
    reader.readAsDataURL(file)
    reader.onload = () => resolve(reader.result)
    reader.onerror = (error) => reject(error)
  })
}
export default {
  name: 'ContractDraft',
  data() {
    return {
      preview_url: '',
      standard_doc: {
        'filedata': '',
        'filename': ''
      },
      compare_doc: {
        'filedata': '',
        'filename': ''
      }
    }
  },

  methods: {
    async fnBd() {
      if (!this.standard_doc.filedata) {
        this.$message.error('请上传标准文档')
        return
      }
      if (!this.compare_doc.filedata) {
        this.$message.error('请上传比对文档')
        return
      }
      const loadingInstance = Loading.service({ fullscreen: true, text: '正在比对' })
      const { data } = await axios.post(
        '/hehe/doc_compare/create',
        {
          'convert_arg': {
            'remove_stamp': 1,
            'remove_comments': 0,
            'remove_footnote': 0,
            'remove_headerfooter': 0,
            'remove_symbol': 1
          },
          'standard_doc': [this.standard_doc],
          'compare_doc': [this.compare_doc]
        },
        {
          headers: {
            'content-Type': 'application/json',
            'app-key': 'ef1b9e4fd98552a31278594a5926a82b',
            'app-secret': '1edc25bf605459b38d8769a49348f45a'
          }
        })
      loadingInstance.close()
      if (data.code != 200) {
        this.$alert('比对失败！', '请求出错', { confirmButtonText: '确定', callback: action => {} })
        return
      }
      if (data.result && data.result.preview_url) {
        this.preview_url = data.result.preview_url
      }
    },
    async upload1Change({ name, raw }) {
      const base64 = await file2Base64(raw)
      this.standard_doc.filename = name
      this.standard_doc.filedata = base64
      return false
    },
    upload1Remove() {
      this.standard_doc.filename = ''
      this.standard_doc.filedata = ''
    },
    async upload2Change({ name, raw }) {
      const base64 = await file2Base64(raw)
      this.compare_doc.filename = name
      this.compare_doc.filedata = base64
      return false
    },
    upload2Remove() {
      this.compare_doc.filename = ''
      this.compare_doc.filedata = ''
    }
  }
}
</script>

