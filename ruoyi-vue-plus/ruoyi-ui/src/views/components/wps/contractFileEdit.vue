<template>
  <div>
    <div
      v-if="viewFile == 'office'"
      style="position: absolute; right: 30px; top: 13px"
    >
      <el-button type="primary" size="small" @click="saveDoc">保存</el-button>

      <el-button type="primary" size="small" @click="onClose">关闭</el-button>
    </div>
    <div class="sidebar-logo-link">
      <img :src="logo" class="sidebar-logo">
      <h1 class="sidebar-title">合同名：{{ draft.contractName }}</h1>
      <div class="contractInfo">
        <div class="file-choose">
          <el-dropdown trigger="click">
            <div class="el-dropdown-link">
              <div class="file-show">
                <div class="file">
                  <el-tag v-if="this.selectedFile.type == '0'">正文</el-tag>
                  <el-tag v-else type="success">附件</el-tag>
                  {{ this.selectedFile.name }}
                </div>
                <div class="file-select-icon">
                  <i class="el-icon-arrow-down el-icon--right" />
                </div>
              </div>
            </div>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item
                v-for="(item, index) in fileList"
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
    <div style="height: calc(100vh - 60px); display: flex">
      <div
        v-if="viewFile == 'office' || viewFile == 'pdf'"
        id="viewFileContainer"
        style="height: calc(100vh - 65px); width: calc(100vw - 0px)"
      >
        <OnlyOffice
          v-show="editorType == 'onlyoffice'"
          ref="onlyoffice"
          style="flex: 1"
          @pluginLoaded="pluginLoadedFunction"
        />
        <Wps v-show="editorType == 'wps'" ref="wps" />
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
import { getConfig, getUrl } from '@/api/tool/wps'
import request from '@/utils/request'
import { getToken } from '@/utils/auth'
import OnlyOffice from './onlyoffice.vue'
import Wps from './wps.vue'
export default {
  components: { OnlyOffice, Wps },
  data() {
    return {
      jssdk: undefined,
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
      pluginLoaded: false,
      editorType: ''
    }
  },
  mounted() {
    var id = this.$route.query.id
    this.contractId = id
    var file = this.$route.query.file
    var revise = this.$route.query.revise
    if (revise) {
      this.loadContractFile(id, file, revise)
    } else {
      this.loadContractFile(id, file)
    }
  },
  methods: {
    saveDoc() {
      if (this.$refs.onlyoffice) {
        this.$refs.onlyoffice.forceSave()
        // 延迟1.5秒执行
        setTimeout(async() => {
          this.$message.success('保存成功！')
        }, 1500)
      }
    },
    onClose() {
      window.open('about:blank', '_self')
      window.close()
    },
    pluginLoadedFunction() {
      this.pluginLoaded = true
      this.$emit('officeLoaded')
    },
    loadContractFile(contractId, file, revise = false) {
      request({
        url: '/contract/contractDetail/contractFiles',
        method: 'get',
        params: { contractId: contractId }
      }).then((response) => {
        this.draft = response.data.draft
        this.fileList = JSON.parse(response.data.files.fileGroupsJson)
        if (response.data.form) {
          var auditFiles = JSON.parse(response.data.form.uploadFile)
          if (auditFiles && auditFiles.length > 0) {
            this.fileList = this.fileList.concat(auditFiles)
          }
        }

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
        this.loadDoc(this.selectedFile.uid, contractId, revise)
      })
    },
    changeDoc(item) {
      this.selectedFile = item
      this.loadDoc(item.uid, this.contractId)
    },
    loadDoc(fileId, contractId, revise = false) {
      getUrl(fileId, 'CONTRACT', contractId, 'true', 'false').then((res) => {
        //
        this.editorType = res.data.editorType
        // 获取最后一个.的位置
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
        // } else if (ext == "pdf") {
        //   this.viewFile = "pdf";
        //   this.url =
        //     this.baseURL +
        //     "/conf/file/download/" +
        //     fileId +
        //     "?token=Bearer " +
        //     getToken();
        //   this.$refs.pdfView.loadPdf(this.url);
        } else if (res.data.editorType == 'wps') {
          this.viewFile = 'office'
          this.editorType = 'wps'
          this.$nextTick(() => {
            this.$refs.wps.init(fileId)
          })
          // this.$nextTick(() => {
          //   const jssdk = WpsSdk.config({
          //     mount: document.querySelector("#viewFile"),
          //     cooperUserAttribute: {
          //       isCooperUsersAvatarVisible: true, // 是否显示协作用户头像
          //     },
          //     url: res.data.wpsUrl, // 该地址需要后端提供
          //   });
          //   jssdk.setToken({
          //     token: res.data.token, // 根据自身的业务需求，通过异步请求或者模板输出的方式，取得 token
          //     timeout: 8 * 24 * 60 * 60 * 1000, // token 超时时间，可配合 refreshToken 配置函数使用，在超时前调用 refreshToken 重新刷新 token
          //   });
          //   // 打开文档结果
          //   jssdk.on("fileOpen", (data) => {
          //     //
          //   });
          //   this.jssdk = jssdk;
          //   this.disableMore();
          // });
        } else if (res.data.editorType == 'onlyoffice') {
          this.viewFile = 'office'
          this.editorType = 'onlyoffice'
          this.$nextTick(() => {
            this.viewFile = 'office'
            this.$refs.onlyoffice.loadDoc(fileId, 'CONTRACT', contractId, 'true', revise)
          })
        }
      })
    },
    async disableMore() {
      await this.jssdk.ready()
      const app = this.jssdk.Application
      // 更多菜单
      const moreMenus = await app.CommandBars('MoreMenus')
      const TabPrintPreview = await app.CommandBars('TabPrintPreview')
      const HistoryVersion = await app.CommandBars('HistoryVersion')
      // HistoryRecord
      // const HeaderHistoryMenuBtn = await app.CommandBars('TabPrintPreview');
      // const DownloadImg =  await app.CommandBars('TabPrintPreview');
      // 控制更多菜单隐藏
      HistoryVersion.Enabled = false
      moreMenus.Enabled = false
      TabPrintPreview.Enabled = false
    }
  }
}
</script>
<style lang="scss" scoped>
.file {
  /*第一步： 溢出隐藏 */
  overflow: hidden;
  /* 第二步：让文本不会换行， 在同一行继续 */
  white-space: nowrap;
  /* 第三步：用省略号来代表未显示完的文本 */
  text-overflow: ellipsis;
  width: 200px;
  height: 30px;
  line-height: 30px;
}

.file-hide {
  /*第一步： 溢出隐藏 */
  overflow: hidden;
  /* 第二步：让文本不会换行， 在同一行继续 */
  white-space: nowrap;
  /* 第三步：用省略号来代表未显示完的文本 */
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
