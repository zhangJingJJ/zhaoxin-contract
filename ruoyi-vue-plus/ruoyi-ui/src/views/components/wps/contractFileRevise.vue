<template>
  <!-- <el-dialog
    title="创建修订版"
    :visible.sync="dialogVisible"
    width="100%"
    height="100%"
    append-to-body
    :show-close="false"
  > -->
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
        style="height: calc(100vh - 60px); width: calc(100vw - 0px)"
        :src="url"
        fit="scale-down"
      />
    </div>
  </div>
  <!-- </el-dialog> -->
</template>
<script>
import WpsSdk from '@/static/web-office-sdk-solution-v2.0.5.es.js'
import { getConfig } from '@/api/tool/wps'
import request from '@/utils/request'
import { getToken } from '@/utils/auth'
import OnlyOffice from './onlyoffice.vue'

export default {
  components: { OnlyOffice },
  props: {
    officeHeight: {
      type: String,
      default: 'calc(100vh - 60px)'
    }
  },
  data() {
    return {
      jssdk: undefined,
      logo: window.location.origin + '/logo.png',
      value: '',
      fileList: [],
      fileLists: {},
      selectedFile: '',
      contractId: '',
      draft: {},
      viewFile: '',
      url: '',
      baseURL: process.env.VUE_APP_BASE_API,
      onlyofficeLoaded: false,
      editorType: '', // 目前的编辑器
      versionName: '',
      taskId: '',
      dialogVisible: false,
      pluginLoaded: false
    }
  },
  mounted() {
    var id = this.$route.query.id
    var taskId = this.$route.query.taskId
    if (id && taskId) {
      this.show(id, taskId)
    }
  },
  methods: {
    pluginLoadedFunction() {
      this.pluginLoaded = true
      this.$emit('officeLoaded')
    },
    onClose() {
      window.open('about:blank', '_self')
      window.close()
    },
    show(id, taskId) {
      this.dialogVisible = true
      this.contractId = id
      this.taskId = taskId
      this.loadAuditForm(id)
    },
    saveDoc() {
      if (this.$refs.onlyoffice) {
        this.$refs.onlyoffice.forceSave()
        // 延迟1.5秒执行
        setTimeout(async() => {
          this.$message.success('保存成功！')
        }, 1500)
      }
    },
    loadAuditForm(id, file) {
      request({
        url: '/contract/contractAuditForm/' + id,
        method: 'get'
      }).then((response) => {
        this.draft = response.data
        // console.log(response.data);
        this.fileLists = JSON.parse(response.data.modifyFiles)
        if (this.fileLists[this.taskId]) {
          this.fileList = this.fileLists[this.taskId]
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
        this.loadDoc(this.selectedFile.uid, '')
      })
    },
    changeDoc(item) {
      this.selectedFile = item
      this.loadDoc(item.uid, this.contractId)
    },
    loadDoc(fileId, contractId) {
      getConfig(fileId, 'CONTRACT', contractId, 'true', 'true').then((res) => {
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
          // this.viewFile = "office";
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
          this.$nextTick(() => {
            this.viewFile = 'office'
            this.$refs.onlyoffice.loadDoc(
              fileId,
              'CONTRACT',
              contractId,
              'true',
              'true'
            )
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

::v-deep .el-dialog__body {
  padding: 0 !important;
}
::v-deep .el-dialog {
  margin: 0 !important;
}
</style>
