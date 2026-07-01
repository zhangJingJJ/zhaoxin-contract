<template>
  <div>
    <div class="sidebar-logo-link">
      <h1 class="sidebar-title" style="padding-left: 15px">
        合同名：{{ draft.contractName }}
      </h1>
      <div class="contractInfo">
        <div class="file-choose">
          <el-dropdown trigger="click">
            <div class="el-dropdown-link">
              <div class="file-show">
                <div class="file">
                  <el-tag v-if="selectedFile.type == '0'">正文</el-tag>
                  <el-tag v-else type="success">附件</el-tag>
                  {{ selectedFile.name }}
                </div>
                <div class="file-select-icon">
                  <i class="el-icon-arrow-down el-icon--right" />
                </div>
              </div>
            </div>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item
                v-for="(item) in fileList"
                :key="item.uid"
              >
                <div class="file-hide" @click="changeDoc(item)">
                  <el-tag v-if="item.type == '0'">正文</el-tag>
                  <el-tag v-else type="success">附件</el-tag>
                  {{ item.name }}
                </div>
              </el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>
        </div>
      </div>
    </div>
    <div style="display: flex" :style="{ height: officeHeight }">
      <div
        v-if="viewFile == 'office' || viewFile == 'pdf'"
        id="viewFileContainer"
        style="width: calc(100vw - 0px)"
        :style="{ height: officeHeight }"
      >
        <OnlyOffice
          ref="onlyoffice"
          style="flex: 1"
          @pluginLoaded="pluginLoadedFunction"
        />
      </div>
      <el-image
        v-show="viewFile == 'image'"
        style="height: calc(100vh - 65px); width: calc(100vw - 0px)"
        :src="url"
        fit="scale-down"
      />
    </div>
  </div>
</template>
<script>
import { getConfig } from '@/api/tool/wps'
import request from '@/utils/request'
import { getToken } from '@/utils/auth'
import OnlyOffice from './onlyoffice.vue'
export default {
  components: { OnlyOffice },
  props: {
    officeHeight: {
      type: String,
      default: 'calc(100vh - 20px)'
    }
  },
  data() {
    return {
      logo: window.location.origin + '/logo.png',
      value: '',
      fileList: [],
      selectedFile: '',
      contractId: '',
      draft: {},
      viewFile: '',
      url: '',
      baseURL: process.env.VUE_APP_BASE_API,
      onlyofficeLoaded: false,
      editorType: '',
      showSaveButton: true,
      pluginLoaded: false
    }
  },
  mounted() {
    var id = this.$route.query.id
    if (id) {
      this.contractId = id
      var file = this.$route.query.file
      this.loadContractFile(id, file)
    }
  },
  methods: {
    pluginLoadedFunction() {
      this.pluginLoaded = true
      this.$emit('officeLoaded')
    },
    saveDoc() {
      if (this.$refs.onlyoffice) {
        this.$refs.onlyoffice.forceSave()
        setTimeout(() => {
          this.$message.success('保存成功')
        }, 1500)
      }
    },
    // 隐藏保存按钮
    hideSave() {
      this.showSaveButton = false
    },
    // 打开文件
    openFile(file) {
      this.viewFile = true
      this.selectedFile = file
    },
    // 关闭文件
    closeFile() {
      this.viewFile = false
    },
    loadContractFile(contractId, file) {
      request({
        url: '/contract/contractDetail/contractFiles',
        method: 'get',
        params: { contractId: contractId }
      }).then((response) => {
        this.draft = response.data.draft
        this.fileList = JSON.parse(response.data.files.fileGroupsJson)

        let attachmentidarr = []
        if (response.data.form) {
          var auditFiles = JSON.parse(response.data.form.uploadFile)
          if (auditFiles && auditFiles.length > 0) {
            attachmentidarr = auditFiles.map((item) => item.uid)
            this.fileList = this.fileList.concat(auditFiles)
          }
        }

        // 文件的 uid
        const contractidarr = this.fileList.map((item) => item.uid)
        this.$emit('uploadid', { contractidarr, attachmentidarr })

        if (!file) {
          this.selectedFile = this.fileList[0]
        } else {
          this.selectedFile = this.fileList[0]
          for (var i = 0; i < this.fileList.length; i++) {
            if (this.fileList[i].uid == file) {
              this.selectedFile = this.fileList[i]
            }
          }
        }
        this.loadDoc(this.selectedFile.uid, contractId)
      })
    },
    changeDoc(item) {
      this.saveDoc()
      this.selectedFile = item
      this.loadDoc(item.uid, this.contractId)
    },
    loadDoc(fileId, contractId) {
      getConfig(fileId, 'CONTRACT', contractId, 'true', 'false').then((res) => {
        this.editorType = res.data.editorType
        // 获取最后一个 . 的位置
        var index = res.data.fileName.lastIndexOf('.')
        // 获取后缀
        var ext = res.data.fileName.substring(index + 1)
        if (ext == 'png' || ext == 'jpg' || ext == 'jpeg' || ext == 'gif') {
          this.viewFile = 'image'
          this.url =
            this.baseURL +
            '/conf/file/download/' +
            fileId +
            '?token=Bearer ' +
            getToken() +
            '&t=' +
            Date.now()
        } else if (res.data.editorType == 'onlyoffice') {
          this.viewFile = 'office'
          this.$nextTick(() => {
            this.viewFile = 'office'
            this.$refs.onlyoffice.loadDoc(
              fileId,
              'CONTRACT',
              contractId,
              'true'
            )
          })
        }
      })
    }
  }
}
</script>
<style lang="scss" scoped>
.file {
  overflow: hidden;
  white-space: nowrap;
  text-overflow: ellipsis;
  width: 200px;
  height: 30px;
  line-height: 30px;
}

.file-hide {
  overflow: hidden;
  white-space: nowrap;
  text-overflow: ellipsis;
  width: 200px;
  height: 50px;
  line-height: 30px;
  padding: 10px;
}

.contractInfo {
  position: absolute;
  left: 50%;
  transform: translateX(-50%);
  top: 0;
  margin-top: 5px;
  height: 50px;
  line-height: 50px;
  width: 300px;
}
.file-choose {
  width: 250px;
  background-color: white;
  border-radius: 10px;

  & .file-show {
    display: flex;
    flex-direction: row;
    margin: 10px;

    & .file-select-icon {
      height: 30px;
      line-height: 30px;
      width: 20px;
    }
  }
}
.sidebar-logo-link {
  width: 100%;
  box-shadow: inset 0 -1px 0 0 #ccc;
  & .sidebar-logo {
    width: 40px;
    height: 40px;
    vertical-align: middle;
    margin-right: 12px;
    margin-left: 12px;
  }

  & .sidebar-title {
    display: inline-block;
    margin: 0;
    font-weight: 600;
    line-height: 60px;
    font-size: 18px;
    font-family: Avenir, Helvetica Neue, Arial, Helvetica, sans-serif;
    vertical-align: middle;
  }
}
</style>
