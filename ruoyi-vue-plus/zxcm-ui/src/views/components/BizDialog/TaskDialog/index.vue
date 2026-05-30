<template>
  <el-dialog
    title=""
    :visible.sync="dialogVisible"
    :width="width"
    append-to-body
    destroy-on-close
    class="Jdialog Jdialog_center"
  >
    <div slot="title" class="task-header">
      <div>
        <div>
          <span class="task-title">{{ taskObj.taskName }} </span>
          <el-tag
            effect="dark"
            :type="taskObj.taskStatus === 2 ? 'success' : 'warning'"
          >{{ taskObj.taskStatus === 2 ? "已完成" : "未完成" }}</el-tag>
        </div>
      </div>
      <div style="padding-right: 35px">
        <el-button
          v-if="!formDisabled"
          type="primary"
          size="mini"
          icon="el-icon-check"
          @click="completeTask"
        >完成</el-button>
      </div>
    </div>
    <el-descriptions
      title=""
      direction="vertical"
      :colon="false"
      label-class-name="custom-label"
      content-class-name="custom-content"
      :column="4"
    >
      <el-descriptions-item
        label="合同名"
      >{{ taskObj ? taskObj.contractName : "" }}
      </el-descriptions-item>
      <el-descriptions-item
        label="截止时间"
      >
        {{ parseTime(taskObj.taskEndTime, "{y}-{m}-{d}") }}
      </el-descriptions-item>
      <el-descriptions-item label="任务金额(CNY)">
        <span
          v-if="taskObj.taskType == 2 && taskObj.taskAmount"
          class="amount-type red"
        >支</span>
        <span
          v-if="taskObj.taskType == 1 && taskObj.taskAmount"
          class="amount-type green"
        >收</span>
        <span
          v-if="taskObj.taskType == 3 && taskObj.taskAmount"
          class="amount-type"
        >非收支</span>
        {{ taskObj ? taskObj.taskAmount : "-" }}
      </el-descriptions-item>
      <el-descriptions-item label="前置任务">{{
        taskObj ? taskObj.preTaskName : "-"
      }}</el-descriptions-item>
    </el-descriptions>

    <el-row style="margin-top: 20px">
      <el-col :span="12" style="background: #f2f6fc">
        <div class="timeline-title">任务跟踪详情</div>
        <el-timeline
          class="activityList"
          style="height: 180px; overflow-y: auto"
          reverse
        >
          <el-timeline-item
            v-for="(activity, index) in activities"
            :key="index"
            type="info"
            color="#C0C4CC"
            size="large"
            placement="top"
            :timestamp="activity.createTime"
          >
            <div class="timeline-content">
              {{ activity.recordUser }}
              <span v-if="activity.type === 1">发表留言</span>
              <span
                v-if="activity.type === 2"
              >上传了<el-button
                type="text"
                @click="downloadFile(activity.fileId, activity.fileName)"
              >
                <i class="el-icon-link" />{{ activity.fileName }}
              </el-button></span>
            </div>
            <div v-if="activity.type === 1" class="timeline-content">
              {{ activity.message }}
            </div>
          </el-timeline-item>
        </el-timeline>
        <el-form
          :model="form"
          :rules="rules"
          label-position="top"
          style="margin: 0 38px"
        >
          <el-form-item v-if="!formDisabled" label="" prop="message">
            <el-input
              v-model="form.message"
              placeholder="请输入留言内容"
              maxlength="150"
            >
              <el-button
                slot="append"
                type="primary"
                icon="el-icon-position"
                @click="handleSendMsg"
              >发 送</el-button>
            </el-input>
          </el-form-item>
        </el-form>
      </el-col>
      <el-col :span="12">
        <div style="width: 360px; margin: 0 auto">
          <div style="margin-top: 10px; margin-bottom: 20px">
            <el-row>
              <el-col :span="22">附件: </el-col>
              <el-col
                :span="2"
              ><el-button
                size="mini"
                type="primary"
                :disabled="formDisabled"
                @click="showUploadDialog"
              >上传文件</el-button></el-col>
            </el-row>
          </div>
          <div style="margin-left: 30px">
            <fileupload ref="upload" @refresh="getList" />
          </div>
        </div>
      </el-col>
    </el-row>

    <div slot="footer" class="dialog-footer">
      <el-button @click="dialogVisible = false">返 回</el-button>
    </div>
  </el-dialog>
</template>

<script>
import {
  listFulfilTaskMessage,
  addFulfilTaskMessage
} from '@/api/contract/fulfilTaskMessage'
import { completeTask } from '@/api/contract/fulfilTask'
import fileupload from './upload'
export default {
  components: { fileupload },
  props: {
    width: {
      type: String,
      default: '900px'
    }
  },
  data() {
    return {
      // 加载状态
      loading: false,
      // 遮罩层
      dialogVisible: false,
      formDisabled: false,
      // 任务详情
      taskObj: {
        contractName: undefined,
        taskId: undefined,
        taskName: undefined,
        taskType: undefined,
        taskStatus: undefined,
        taskEndTime: undefined,
        taskAmountType: undefined,
        taskAmount: undefined,
        preTaskName: undefined
      },
      // 活动时间线
      activities: [],
      // 表单
      form: {},
      rules: {}
    }
  },
  methods: {
    show(row, disabled) {
      this.dialogVisible = true
      this.formDisabled = disabled
      this.taskObj = {
        contractName: row.contractName,
        taskId: row.id,
        taskName: row.name,
        taskType: row.taskType,
        taskStatus: row.taskStatus,
        taskEndTime: row.deadline,
        taskAmountType: row.amount,
        taskAmount: row.amount,
        preTaskName: row.preTaskName
      }
      this.getList()
    },
    getList() {
      listFulfilTaskMessage({ taskId: this.taskObj.taskId }).then(
        (response) => {
          this.activities = response.data
          this.scrollToBottom()
        }
      )
    },
    // 滚动条保持最底部方法
    scrollToBottom() {
      this.$nextTick(() => {
        var container = this.$el.querySelector('.activityList')
        container.scrollTop = container.scrollHeight
      })
    },
    downloadFile(fileId, fileName) {
      var url = '/conf/file' + '/download/' + fileId
      this.download(url, {}, fileName)
    },
    showUploadDialog() {
      this.$refs.upload.show(this.taskObj)
    },
    handleSubmit() {},
    completeTask() {
      this.$confirm('确认完成该任务吗?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        const data = {
          taskId: this.taskObj.taskId
        }
        completeTask(data).then((response) => {
          this.$message({
            message: '任务处理成功',
            type: 'success'
          })
          //通知刷新待办
          this.$EventBus.$emit("updateTipCount");
          this.dialogVisible = false
          this.$emit('refresh')
         
        })
      })
    },
    handleSendMsg() {
      const data = {
        taskId: this.taskObj.taskId,
        type: 1,
        message: this.form.message
      }
      addFulfilTaskMessage(data).then((response) => {
        this.getList()
        this.form.message = ''
      })
    }
  }
}
</script>
<style lang="scss" scoped>
::v-deep .custom-label {
  font-size: 14px !important;
  color: #909399 !important;
}

::v-deep .custom-content {
  font-size: 16px !important;
  color: #303133 !important;
  font-weight: bold !important;
}
::v-deep .el-input-group__append,
.el-input-group__prepend {
  background-color: #1890ff;
  color: #fff;
}
.task-header {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: space-between;
}
.task-title {
  display: inline-block;
  margin-right: 15px;
  font-size: 20px;
  font-weight: bold;
}
.task-type {
  font-size: 14px;
  color: #909399;
}
.amount-type {
  display: inline-block;
  margin-right: 5px;
  &.red {
    color: #ff4949;
  }
  &.green {
    color: #13ce66;
  }
}
.timeline-title {
  padding: 15px 38px;
  font-size: 18px;
  font-weight: bold;
}
.timeline-content {
  color: #606266;
  line-height: 1.5;
}
</style>
