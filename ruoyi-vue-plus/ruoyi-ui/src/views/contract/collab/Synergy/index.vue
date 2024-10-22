<template>
  <div class="template-editor">
    <div class="header">
      <div>
        <el-tag style="margin-right: 10px">{{
          contract.contractTemplateId ? "格式合同" : "非格式合同"
        }}</el-tag>
        <span>当前文本：{{ curFile.name }}</span>
        <!-- <div style="display: inline">
          <b>({{ curVersion }})</b>
          <el-button
            style="margin-left: 20px"
            @click="showVersionList()"
            type="text"
            >切换版本</el-button
          >
        </div> -->
      </div>
      <div>
        <el-button
          v-if="isShowCheckBts"
          slot="reference"
          type="success"
          size="small"
          style="font-size: 13px; margin-right: 10px"
          @click="onConfirmCheckBts"
        >
          <i class="el-icon-document" style="font-size: 14px" />
          审批通过</el-button>
        <el-popover
          placement="bottom"
          width="500"
          style="margin-right: 10px"
          trigger="click"
          @show="onCheckPopover"
        >
          <div style="margin-bottom: 10px; float: right">
            <el-button
              plain
              type="primary"
              size="mini"
              @click="onSelect"
            >管理协同人</el-button>
          </div>
          <el-table :data="gridData">
            <el-table-column
              width="160"
              property="createTime"
              label="加入时间"
            />
            <el-table-column property="name" label="审批人" />
            <el-table-column
              width="100"
              property="type"
              align="center"
              label="审批状态"
            >
              <template slot-scope="scope">
                <el-tag v-if="scope.row.type == 0" size="small">未审批</el-tag>
                <el-tag
                  v-if="scope.row.type == 1"
                  size="small"
                  type="success"
                >已审批</el-tag>
                <el-tag
                  v-if="scope.row.type == 2"
                  size="small"
                >无需审批</el-tag>
              </template>
            </el-table-column>
            <el-table-column
              width="100"
              align="center"
              property="address"
              label="操作"
            >
              <template slot-scope="scope">
                <el-button
                  :disabled="scope.row.type != 0"
                  type="text"
                  size="small"
                  @click="handleUrgent(scope.row)"
                >催办</el-button>
              </template>
            </el-table-column>
          </el-table>
          <el-button slot="reference" size="small">
            <i class="el-icon-document" style="font-size: 14px" />
            审批人</el-button>
        </el-popover>
        <el-button
          v-if="contract.coordinationStatus > 0"
          size="small"
          @click="onCollabReord"
        >
          <i class="el-icon-document" style="font-size: 14px" />
          操作记录</el-button>
        <el-button
          v-if="isShowExit"
          size="small"
          type="warning"
          @click="onExitRemark"
        >
          <i class="el-icon-document" style="font-size: 14px" />
          退出协同</el-button>
        <!--当合同处于协同中，并且我是合同负责人可以结束协同-->
        <el-button
          v-if="isShowClose"
          size="small"
          type="warning"
          @click="onQuit"
        >
          <i class="el-icon-document" style="font-size: 14px" />
          结束协同</el-button>
        <el-button style="font-size: 13px" size="small" @click="close">
          <i class="el-icon-circle-close" style="font-size: 14px" />
          关闭</el-button>
      </div>
    </div>
    <div class="body" style="display: flex">
      <div style="flex: 1; height: 100%">
        <OnlyOffice
          ref="onlyoffice"
          style="flex: 1"
          @pluginLoaded="pluginLoadedFunction"
        />
      </div>
      <div>
        <!-- <Teamwork></Teamwork> -->
        <ExitRemark ref="ExitRemark" />
        <CollabReord ref="CollabReord" />
        <ModalUsers
          ref="ModalUsers"
          :tree-data="treeData"
          @change="onModalUsers"
        />
      </div>
    </div>
  </div>
</template>
<script>
import Teamwork from './Teamwork'
import { collabQuit } from '@/api/WordEditor'
import { mapGetters } from 'vuex'
import Template from '../../../notify/template/index.vue'
import ModalUsers from './Teamwork/ModalUsers'
import { collabPutUser, getUserOrgALl } from '@/api/WordEditor'
import {
  GetCheckStatus,
  PostCollabNotify,
  PostCollabPass
} from '@/api/contract/collab'
import { collabUsers } from '@/api/WordEditor'
import OnlyOffice from '@/views/components/wps/onlyoffice.vue'
import { getConfig } from '@/api/tool/wps'
import request from '@/utils/request'
export default {
  components: {
    Template,
    Teamwork,
    OnlyOffice,
    ModalUsers,
    ExitRemark: () => import('./ExitRemark'),
    CollabReord: () => import('./CollabReord')
  },
  computed: {
    ...mapGetters(['userInfo'])
  },
  data() {
    return {
      contractId: undefined,
      curFileId: null,
      isShowCheckBts: false,
      isShowClose: false,
      isShowExit: false,
      curVersion: '',
      treeData: [],
      version: [],
      gridData: [],
      pluginLoaded: false,
      checkInfo: {},
      contract: {
        contractId: '',
        contractName: '',
        contractTemplateId: '', // 值不为空时，为格式合同
        contractTemplateType: '',
        coordinationStatus: '',
        createUser: '',
        role: 0, // 2求助 ,1提醒
        fileInfoList: []
      },
      curFile: {
        id: '',
        uid: '',
        type: '', // 0：正文，1：附件
        form: '', // "template"，1：附件
        name: ''
      },
      fileList: {
        main: {},
        annex: []
      }
    }
  },
  computed: {
    ...mapGetters(['userInfo'])
  },
  mounted() {
    this.contractId = this.$route.query.id
    this.curVersion = this.$route.query.version || undefined
    this.initLoad(this.contractId)
    this.isCheckStatus()
  },
  provide() {
    return {
      contractId: this.$route.query.id,
      curFile: this.curFile,
      contract: this.contract
    }
  },
  methods: {
    pluginLoadedFunction() {
      this.pluginLoaded = true
      this.$emit('officeLoaded')
    },
    async isCheckStatus() {
      const { data } = await GetCheckStatus(this.contractId)
      this.isShowCheckBts = data.show
      this.checkInfo = data.vo
    },
    setShowClose() {
      GetCheckStatus(this.contractId).then((res) => {
        var checkInfo = res.data.vo
        if (
          this.contract.coordinationStatus == 1 &&
          this.contract.drafterId == this.userInfo.userId
        ) {
          this.isShowClose = true
        } else {
          this.isShowClose = false
        }
        // 协同中、未完成checked=0、 未退出、而且我不能是drafter
        if (
          this.contract.coordinationStatus == 1 &&
          this.contract.drafterId != this.userInfo.userId &&
          checkInfo.checked == 0
        ) {
          this.isShowExit = true
        } else {
          this.isShowExit = false
        }
      })
    },
    async onConfirmCheckBts() {
      this.$confirm('您确定审批通过吗？', '操作提示')
        .then(async(res) => {
          await PostCollabPass(this.contractId)
          await this.isCheckStatus()
          this.setShowClose()
          this.$message.success('操作成功！')
          // 广播更新
          const refreshChannel = new BroadcastChannel('refresh-channel')
          refreshChannel.postMessage('collateUpdate')
          //通知刷新待办
          this.$EventBus.$emit("updateTipCount");
        })
        .catch(() => {})
    },
    async onCheckPopover() {
      const { rows } = await collabUsers(this.contractId)
      this.gridData = [...rows]
    },
    async handleUrgent(row) {
      // 添加计数器，30秒内不重复触发，提示稍后在催办
      if (row.urgentTime) {
        return this.$message.warning('您已发起了催办，请稍后再催办！')
      }
      row.urgentTime = new Date().getTime()
      setTimeout(async() => {
        row.urgentTime = null
      }, 30000)
      await PostCollabNotify({ userId: row.id, contractId: this.contractId })
      this.$message.success('操作成功！')
    },
    async initLoad(contractId, versionName) {
      // 拉取文件，加载文件
      request({
        url: '/contract/contractDetail/contractFiles',
        method: 'get',
        params: { contractId: contractId, versionName: versionName }
      }).then((response) => {
        this.contract = response.data.draft
        this.setShowClose()
        if (!this.curVersion) {
          // 默认版本是最新版
          this.curVersion = this.contract.fileGroupsVersionName
        }
        this.fileList = JSON.parse(response.data.files.fileGroupsJson)

        for (var i = 0; i < this.fileList.length; i++) {
          if (this.fileList[i].type == '0') {
            this.curFile = this.fileList[i]
          }
        }
        this.loadDoc(this.curFile.uid, contractId)
      })
    },
    loadDoc(fileId, contractId) {
      getConfig(fileId, 'CONTRACT', contractId, 'false', 'false').then((res) => {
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

    onCollabReord() {
      this.$refs.CollabReord.open(this.contractId)
    },
    onQuit() {
      this.$confirm('您确定结束本次协同吗？', '操作提示')
        .then(async(res) => {
          await collabQuit(this.contractId)
          window.localStorage.setItem('yz', '结束协同')
          this.$message.success('操作成功！')
          // 广播更新
          const refreshChannel = new BroadcastChannel('refresh-channel')
          refreshChannel.postMessage('collateUpdate')
          //通知刷新待办
          this.$EventBus.$emit("updateTipCount");

          setTimeout(() => {
            this.close()
          }, 1000)
        })
        .catch(() => {})
    },
    onExitRemark() {
      this.$refs.ExitRemark.open(this.contractId)
    },
    close() {
      window.close()
    },
    async onModalUsers(items) {
      if (!items) return
      const res = await collabPutUser({
        contractId: this.contractId,
        contractCollaborators: items
      })
      this.onCheckPopover()
      window.localStorage.setItem('yz', '修改参与人')
      this.options = items
      this.$message.success('修改协同人操作成功！')
      // 广播更新
      const refreshChannel = new BroadcastChannel('refresh-channel')
      refreshChannel.postMessage('collateUpdate')
      //通知刷新待办
      this.$EventBus.$emit("updateTipCount");
    },
    async onSelect() {
      const res = await collabUsers(this.contractId)
      this.$refs.ModalUsers.open(res.rows)
      const { data } = await getUserOrgALl('userSelect')
      this.treeData = []
      this.treeData = data
    }
  }
}
</script>
<style lang="scss">
.template-editor {
  display: flex;
  height: 100vh;
  width: 100vw;
  flex-direction: column;
  overflow: hidden;
  .header {
    height: 60px;
    display: flex;
    align-items: center;
    justify-content: space-between;
    padding: 16px;
    border-bottom: 1px solid #eee;
  }
  .body {
    background: #f9f9f9;
    flex: 1;
    width: 100vw;
    display: flex;
    overflow: hidden;
  }
}
.dropdown-selected {
  background-color: #e8f4ff !important;
  color: #46a6ff !important;
}
</style>
