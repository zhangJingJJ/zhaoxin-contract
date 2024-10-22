<template>
  <transition name="el-zoom-in-center">
    <div class="Jpreview-main flow-form-main nohead">
      <div class="btns">
        <template v-if="setting.isAudit">
          <el-button type="primary" @click="approval('audit')">修订完成</el-button>
          <!-- <el-button type="primary" @click="reject()">拒 绝</el-button> -->
          <!-- <el-button type="primary" @click="jumpTo()" v-if="setting.showReject"
              >驳 回</el-button
            > -->
          <!-- <el-button type="primary" @click="transfer()">转 办</el-button> -->
        </template>
        <el-button
          v-if="setting.hasCancel"
          type="danger"
          @click="cancel()"
        >撤 销</el-button>
        <el-button @click="goBack()">返 回</el-button>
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
            @uploadid="uploadid"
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
      <!--用户列表对话框-->
      <el-dialog
        title="选择用户"
        :visible.sync="showUserTable"
        width="900px"
        append-to-body
      >
        <!--用户列表表格-->
        <div>
          <el-form
            v-show="showUserSearch"
            ref="queryUserForm"
            :model="queryUserParams"
            :inline="true"
            label-width="68px"
          >
            <el-form-item label="用户姓名" prop="nickName">
              <el-input
                v-model="queryUserParams.nickName"
                placeholder="请输入用户姓名"
                clearable
                size="small"
                style="width: 240px"
                @keyup.enter.native="handleUserQuery"
              />
            </el-form-item>
            <el-form-item label="手机号码" prop="phonenumber">
              <el-input
                v-model="queryUserParams.phonenumber"
                placeholder="请输入手机号码"
                clearable
                size="small"
                style="width: 240px"
                @keyup.enter.native="handleUserQuery"
              />
            </el-form-item>
            <el-form-item>
              <el-button
                type="primary"
                icon="el-icon-search"
                size="mini"
                @click="handleUserQuery"
              >搜索</el-button>
              <el-button
                icon="el-icon-refresh"
                size="mini"
                @click="resetUserQuery"
              >重置</el-button>
            </el-form-item>
          </el-form>

          <el-row :gutter="10" class="mb8">
            <right-toolbar
              :show-search.sync="showUserSearch"
              @queryTable="getUserList"
            />
          </el-row>

          <el-table
            v-loading="userLoading"
            :data="userList"
            @selection-change="handleUserSelectionChange"
          >
            <el-table-column type="selection" width="50" align="center" />

            <el-table-column
              label="用户账号"
              align="center"
              prop="userName"
              :show-overflow-tooltip="true"
            />
            <el-table-column
              label="用户姓名"
              align="center"
              prop="nickName"
              :show-overflow-tooltip="true"
            />
            <el-table-column
              label="部门"
              align="center"
              :show-overflow-tooltip="true"
            >
              <template slot-scope="scope">
                {{ scope.row.deptNames.join(";") }}
              </template>
            </el-table-column>
            <el-table-column
              label="手机号码"
              align="center"
              prop="phonenumber"
              width="120"
            />
            <el-table-column
              label="创建时间"
              align="center"
              prop="createTime"
              width="160"
            >
              <template slot-scope="scope">
                <span>{{ parseTime(scope.row.createTime) }}</span>
              </template>
            </el-table-column>
          </el-table>

          <pagination
            v-show="userTotal > 0"
            :total="userTotal"
            :page.sync="queryUserParams.pageNum"
            :limit.sync="queryUserParams.pageSize"
            @pagination="getUserList"
          />
        </div>
        <div slot="footer" class="dialog-footer" style="text-align: right">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="showUserTable = false">关闭</el-button>
        </div>
      </el-dialog>
    </div>
  </transition>
</template>

<script>
import recordList from './RecordList'
import request from '@/utils/request'
import preview from '@/components/workflow/Process/preview.vue'
import { listUser } from '@/api/system/user'
import { format, formatTotalDateSub } from '@/utils/activiti/myUtil.js'
import SimpleFlow from '../designer/simpleFlow.vue'

export default {
  components: { recordList, preview, SimpleFlow },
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
      showUserTable: false,
      showUserSearch: true,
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
      idarr: []
    }
  },
  methods: {
    uploadid(value) {
      this.idarr = [...value.contractidarr, ...value.attachmentidarr]
    },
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
    approval(eventType) {
      const taskId = this.setting.taskId
      const processInstanceId = this.setting.instanceId
      this.$prompt('', '确认已完成修订', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        inputPlaceholder: '请输入备注',
        inputType: 'textarea',
        inputErrorMessage: '请输入备注',
        inputValue: '',
        inputValidator: (val) => {
          return true
        },
        closeOnClickModal: false
      }).then(({ value }) => {
        // //查看子流程中是否有自定义提交的内容，有就先执行
        // if(this.$refs.form.validate && this.$refs.form.submit){
        //   var result = this.$refs.form.validate();
        //   if (!result) {
        //     return;
        //   }
        //   this.$refs.form.submit();
        // }

        const variables = {
          comment: '' + value,
          pass: 'true'
        }

        request({
          url: '/activiti/process/complete',
          method: 'post',
          data: {
            instanceId: processInstanceId,
            taskId: taskId,
            variables: JSON.stringify(variables)
          }
        }).then((response) => {
          //通知刷新待办
          this.$EventBus.$emit("updateTipCount");
          this.$emit('close', true)
          this.showSuccess('提交成功')
          this.showUserTable = false
        })
      })
    },
    // 流程回退
    // jumpTo() {
    //   const taskId = this.setting.taskId
    //   const processInstanceId = this.setting.instanceId
    //   this.$prompt('', '驳回流程', {
    //     confirmButtonText: '确定',
    //     cancelButtonText: '取消',
    //     inputPlaceholder: '请输入驳回原因（必填）',
    //     inputType: 'textarea',
    //     inputErrorMessage: '原因不能为空,且不能超过200字',
    //     inputValue: '',
    //     inputValidator: (val) => {
    //       if (!val) {
    //         return false
    //       }
    //       return !(val.length > 200)
    //     },
    //     closeOnClickModal: false
    //   })
    //     .then(({ value }) => {
    //       request({
    //         url: '/activiti/process/jumpTo',
    //         method: 'post',
    //         data: {
    //           processInstanceId: processInstanceId,
    //           taskId: taskId,
    //           comment: value
    //         }
    //       }).then((response) => {
    //         this.$emit('close', true)
    //         this.showSuccess('驳回成功')
    //         this.showUserTable = false
    //       })
    //     })
    //     .catch(() => {})
    // },
    // reject() {
    //   const taskId = this.setting.taskId
    //   const processInstanceId = this.setting.instanceId
    //   this.$prompt('', '拒绝后，流程将终止', {
    //     confirmButtonText: '确定',
    //     cancelButtonText: '取消',
    //     inputPlaceholder: '请输入终止原因（必填）',
    //     inputType: 'textarea',
    //     inputErrorMessage: '原因不能为空,且不能超过200字',
    //     inputValue: '',
    //     inputValidator: (val) => {
    //       if (!val) {
    //         return false
    //       }
    //       return !(val.length > 200)
    //     },
    //     closeOnClickModal: false
    //   })
    //     .then(({ value }) => {
    //       const variables = {
    //         comment: '【拒绝】' + value,
    //         pass: 'false'
    //       }
    //       request({
    //         url: '/activiti/process/reject',
    //         method: 'post',
    //         data: {
    //           instanceId: processInstanceId,
    //           taskId: taskId,
    //           variables: JSON.stringify(variables)
    //         }
    //       })
    //         .then((response) => {
    //           this.$emit('close', true)
    //           this.showSuccess('操作成功')
    //         })
    //         .catch(function() {})
    //     })
    //     .catch(() => {})
    // },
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
      this.showUserTable = true
      this.getUserList()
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
    /** 提交按钮 */
    submitForm() {
      const taskId = this.setting.taskId
      const selectedRow = this.selectedRow
      const processInstanceId = this.setting.instanceId
      if (!selectedRow) {
        this.showError('请先选择要转办的用户')
        return
      }
      if (selectedRow.userName === this.$store.state.user.name) {
        this.showError('不能转办给自己')
        return
      }
      this.$confirm('是否确认转办给' + selectedRow.nickName + '?', '警告', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(function() {
          return request({
            url: '/activiti/process/delegate',
            method: 'post',
            params: {
              taskId: taskId,
              instanceId: processInstanceId,
              delegateToUser: selectedRow.userName
            }
          })
        })
        .then(() => {
          //通知刷新待办
          this.$EventBus.$emit("updateTipCount");
          this.$emit('close', true)
          this.showSuccess('操作成功')
          this.showUserTable = false
        })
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
