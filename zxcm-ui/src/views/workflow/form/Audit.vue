<template>
  <transition name="el-zoom-in-center">
    <div class="Jpreview-main flow-form-main nohead">
      <div class="btns">
        <template v-if="setting.isAudit">
          <el-button type="primary" size="small" @click="approval('audit')">同 意</el-button>
          <el-button type="primary" size="small" @click="reject()">拒 绝</el-button>
          <el-button
            v-if="setting.showReject"
            type="primary"
            size="small"
            @click="jumpTo()"
          >驳 回</el-button>
          <el-button type="primary" size="small" @click="transfer()">转 办</el-button>
        </template>
        <el-button
          v-if="setting.hasCancel"
          type="danger"
          size="small"
          @click="cancel()"
        >撤 销</el-button>
        <el-button size="small" @click="goBack()">返 回</el-button>
      </div>
      <el-tabs v-model="activeTab" class="Jel_tabs" style="padding: 0 10px">
        <el-tab-pane label="审批信息">
          <simple-flow v-show="setting.flowType =='audit' || setting.flowType == 'change'" ref="simpleFlow" />
          <component
            :is="currentView"
            v-if="formShow"
            ref="form"
            :conf="setting"
            :record-list="historyList"
            @close="goBack"
          />
        </el-tab-pane>
        <el-tab-pane label="流程信息">
          <preview
            v-if="previewShow"
            ref="processPreview"
            :conf="designerImg"
          />
        </el-tab-pane>
        <el-tab-pane label="流转记录">
          <recordList v-if="recordShow" :list="historyList" />
        </el-tab-pane>
      </el-tabs>
      <Back ref="back" @backSuccess="$emit('close', true)" />
      <Agree ref="agree" @backSuccess="$emit('close', true)" />
      <TransUser ref="transUser" @backSuccess="$emit('close', true)" />
    </div>
  </transition>
</template>

<script>
import recordList from './RecordList'
import request from '@/utils/request'
import preview from '@/components/workflow/Process/preview.vue'
import { listUser } from '@/api/system/user'
import { format, formatTotalDateSub } from '@/utils/activiti/myUtil.js'
import Back from './Back.vue'
import SimpleFlow from '../designer/simpleFlow.vue'
import Agree from './Agree.vue'
import TransUser from './TransUser.vue'
export default {
  components: { recordList, preview, Back, SimpleFlow, Agree, TransUser },
  data() {
    return {
      currentView: '',
      setting: {},
      visible: false,
      treeData: [],
      fullName: '',
      activeTab: '0',
      designerImg: '',
      previewShow: false,
      historyList: [],
      formShow: false,
      recordShow: false,
      // 遮罩层
      userLoading: false,
      // 查询参数
      queryUserParams: {
        pageNum: 1,
        pageSize: 10,
        nickName: undefined,
        phonenumber: undefined,
        status: 0
      },
      // 总条数
      userTotal: 0,
      userList: [],
      historyQueryParams: {
        pageNum: 1,
        pageSize: 999,
        processInstanceId: null,
        activityName: null,
        assignee: null
      },
      taskConfig: {}
    }
  },
  methods: {
    goBack(isRefresh) {
      this.$emit('close', isRefresh)
    },
    init(data) {
      this.activeTab = '0'
      this.currentView = (resolve) =>
        require([`@/views/workflow/business/${data.flowType}`], resolve)
      this.setting = data
      this.previewShow = false
      this.formShow = true
      this.getInfo(data)
      this.$refs.simpleFlow.getData(data.instanceId)
      if (this.setting.isAudit) {
        this.getTaskConfig()
      }
    },
    async getTaskConfig() {
      const { data } = await request({
        url: `/activiti/process/taskConfig`,
        method: 'get',
        params: { processInstanceId: this.setting.instanceId, taskId: this.setting.taskId }
      })
      this.taskConfig = data.properties
    },
    getInfo(data) {
      // 查询流程图
      request({
        url: `/activiti/process/designer/` + data.instanceId,
        method: 'get'
      }).then((res) => {
        this.designerImg = res.data.model.processData
        const completeTasks = res.data.completeTasks
        const tasks = res.data.tasks

        const loop = (data, taskDefKey, className) => {
          if (Array.isArray(data)) { data.forEach((d) => loop(d, taskDefKey, className)) }
          if (data.nodeId === taskDefKey) {
            data.state = className
            return
          }
          if (data.conditionNodes && Array.isArray(data.conditionNodes)) { loop(data.conditionNodes, taskDefKey, className) }
          if (data.childNode) loop(data.childNode, taskDefKey, className)
        }

        completeTasks.forEach((task) => {
          loop(this.designerImg, task, 'complete')
        })

        tasks.forEach((task) => {
          loop(this.designerImg, task, 'active')
        })

        this.previewShow = true
      })

      // 查询历史记录
      this.historyQueryParams.processInstanceId = data.instanceId
      request({
        url: '/activiti/process/listHistory',
        method: 'post',
        data: this.historyQueryParams
      })
        .then((response) => {
          this.historyList = response.rows
          this.historyList.forEach((row) => {
            row.startTime = format(row.startTime, 'yyyy-MM-dd HH:mm:ss')
            row.endTime = format(row.endTime, 'yyyy-MM-dd HH:mm:ss')
            row.durationInMillis = formatTotalDateSub(
              row.durationInMillis / 1000
            )
          })
          this.recordShow = true
        })
        .then(() => {})
    },
    approval() {
      const taskId = this.setting.taskId
      const processInstanceId = this.setting.instanceId
      this.$refs.agree.show(processInstanceId, taskId, this.taskConfig)
    },
    // 流程回退
    jumpTo() {
      const taskId = this.setting.taskId
      const processInstanceId = this.setting.instanceId
      this.$refs.back.show(processInstanceId, taskId, this.taskConfig)
    },
    reject() {
      const taskId = this.setting.taskId
      const processInstanceId = this.setting.instanceId
      this.$prompt('', '拒绝后，流程将终止', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        inputPlaceholder: '请输入终止原因（必填）',
        inputType: 'textarea',
        inputErrorMessage: '原因不能为空,且不能超过500字',
        inputValue: '',
        inputValidator: (val) => {
          if (!val) {
            return false
          }
          return !(val.length > 500)
        },
        closeOnClickModal: false
      })
        .then(({ value }) => {
          const variables = {
            comment: '【拒绝】' + value,
            pass: 'false'
          }
          request({
            url: '/activiti/process/reject',
            method: 'post',
            data: {
              instanceId: processInstanceId,
              taskId: taskId,
              variables: JSON.stringify(variables)
            }
          })
            .then((response) => {
              //通知刷新待办
              this.$EventBus.$emit("updateTipCount");
              this.$emit('close', true)
              this.showSuccess('操作成功')
            })
            .catch(function() {})
        })
        .catch(() => {})
    },
    cancel() {
      this.$prompt('', '撤销审批不可恢复', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        inputPlaceholder: '请输入撤回原因（必填）',
        inputType: 'textarea',
        inputErrorMessage: '原因不能为空,且不能超过200字',
        inputValue: '',
        inputValidator: (val) => {
          if (!val) {
            return false
          }
          return !(val.length > 200)
        },
        closeOnClickModal: false
      })
        .then(({ value }) => {
          const data = { instanceId: this.setting.instanceId, comment: value }
          request({
            url: '/activiti/process/cancelApply',
            method: 'post',
            params: data
          })
            .then((response) => {
              //通知刷新待办
              this.$EventBus.$emit("updateTipCount");
              this.$emit('close', true)
              this.showSuccess('操作成功')
            })
            .catch(function() {})
        })
        .catch(() => {})
    },
    transfer() {
      this.$refs.transUser.init(this.setting.instanceId, this.setting.taskId, this.taskConfig);
    },
    /** 查询用户列表 */
    getUserList() {
      this.loading = true
      listUser(this.queryUserParams).then((response) => {
        this.userList = response.rows
        this.userTotal = response.total
        this.userLoading = false
      })
    },
    /** 搜索按钮操作 */
    handleUserQuery() {
      this.queryUserParams.page = 1
      this.getUserList()
    },
    /** 重置按钮操作 */
    resetUserQuery() {
      this.resetForm('queryUserForm')
      this.handleUserQuery()
    },
    // 多选框选中数据
    handleUserSelectionChange(selection) {
      this.selectedRow = selection[0]
    },
    showError(msg) {
      this.$message({ showClose: true, message: msg, type: 'error' })
    },
    showSuccess(msg) {
      this.$message({ showClose: true, message: msg, type: 'success' })
    }
  }
}
</script>
<style lang="scss" scoped>
.radio-audit {
  display: block;
  margin-bottom: 20px;
}
::v-deep .el-select--small {
  height: 33.403px;
}
</style>
