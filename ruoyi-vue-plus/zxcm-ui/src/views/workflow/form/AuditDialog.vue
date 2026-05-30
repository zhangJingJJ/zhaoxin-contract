<template>
  <el-dialog
    title="审批信息"
    :visible.sync="dialogVisible"
    width="70%"
    class="Jdialog Jdialog_center"
    append-to-body
  >
    <el-tabs v-model="activeTab" class="Jel_tabs" style="padding: 0 10px">
      <el-tab-pane label="审批信息">
        <component
          :is="currentView"
          v-if="formShow"
          ref="form"
          :conf="setting"
          :record-list="historyList"
        />
      </el-tab-pane>
      <el-tab-pane label="流程信息">
        <preview v-if="previewShow" ref="processPreview" :conf="designerImg" />
      </el-tab-pane>
      <el-tab-pane label="流转记录">
        <recordList v-if="recordShow" :list="historyList" />
      </el-tab-pane>
    </el-tabs>
  </el-dialog>
</template>

<script>
import recordList from './RecordList'
import request from '@/utils/request'
import preview from '@/components/workflow/Process/preview.vue'
import { listUser } from '@/api/system/user'
import { format, formatTotalDateSub } from '@/utils/activiti/myUtil.js'
export default {
  components: { recordList, preview },
  data() {
    return {
      dialogVisible: false,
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
      showUserTable: false,
      showUserSearch: true,
      // 遮罩层
      userLoading: false,
      // 查询参数
      queryUserParams: {
        pageNum: 1,
        pageSize: 10,
        userName: undefined,
        phonenumber: undefined,
        status: undefined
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
      }
    }
  },
  methods: {
    init(data) {
      this.activeTab = '0'
      this.currentView = (resolve) =>
        require([`@/views/workflow/business/${data.flowType}`], resolve)
      this.setting = data
      this.formShow = true
      this.previewShow = false
      this.dialogVisible = true
      this.getInfo(data)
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
