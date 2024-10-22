<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form v-show="showSearch" ref="queryForm" :model="queryParams" @submit.native.prevent>
          <el-col :span="6">
            <el-form-item label="合同名称" prop="contractName">
              <el-input
                v-model="queryParams.contractName"
                placeholder="请输入合同名"
                clearable
                size="small"
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <!-- <el-col :span="6">
                          <el-form-item label="任务ID" prop="taskId">
                              <el-input v-model="queryParams.taskId" placeholder="请输入任务ID" clearable size="small" @keyup.enter.native="handleQuery" />
                          </el-form-item>
                      </el-col> -->
          <!-- <el-col :span="6">
              <el-form-item label="任务名称" prop="taskName">
                <el-input
                  v-model="queryParams.taskName"
                  placeholder="任务名称"
                  clearable
                  size="small"
                  @keyup.enter.native="handleQuery"
                />
              </el-form-item>
            </el-col> -->
          <!-- <el-col :span="6">
              <el-form-item label="流程编号" prop="businessNo">
                <el-input
                  v-model="queryParams.businessNo"
                  placeholder="请输入流程编号"
                  clearable
                  size="small"
                  @keyup.enter.native="handleQuery"
                />
              </el-form-item>
            </el-col> -->
          <el-col :span="6">
            <el-form-item>
              <el-button
                type="primary"
                icon="el-icon-search"
                size="mini"
                @click="handleQuery"
              >搜索</el-button>
              <el-button
                icon="el-icon-refresh"
                size="mini"
                @click="resetQuery"
              >重置</el-button>
            </el-form-item>
          </el-col>
        </el-form>
      </el-row>
      <div class="Jcommon-layout-main Jflex-main">
        <JTable
          v-loading="loading"
          :data="taskList"
          @selection-change="handleSelectionChange"
        >
          <!-- <el-table-column label="流程编号" align="left" prop="businessNo" width="170"/> -->
          <el-table-column label="合同名" align="center" prop="instanceTitle" min-width="150" />
          <el-table-column label="合同编号" align="center" prop="contractCode" v-if="false" min-width="110">
            <template slot-scope="scope">
              <span v-if="!scope.row.contractCode" style="color:#ccc">合同审批通过后生成</span>
              <span v-if="scope.row.contractCode">{{ scope.row.contractCode }}</span>
            </template>
          </el-table-column>

          <el-table-column label="流程类型" align="center" prop="flowType">

            <template slot-scope="scope">
              <el-tag v-if="scope.row.flowType == 'audit'">合同审批</el-tag>
              <el-tag
                v-if="scope.row.flowType == 'change'"
                type="success"
              >合同变更审批</el-tag>
              <el-tag v-if="scope.row.flowType == 'stamp'">用印审批</el-tag>
              <el-tag
                v-if="scope.row.flowType == 'stampChange'"
                type="success"
              >变更用印审批</el-tag>
            </template>
          </el-table-column>
          <el-table-column
            label="审批环节"
            align="center"
            prop="taskName"
            width="155"
          />
          <el-table-column label="申请时间" align="center" prop="applyTime" min-width="150" />
          <el-table-column label="申请人" align="center" prop="applyName" min-width="140" />
          <el-table-column label="合同摘要" align="center" prop="remarks" width="80">
            <template slot-scope="scope">
              <el-tooltip
                :content="scope.row.remarks"
                placement="top"
                effect="light"
              >
                <span class="largeText2">
                  {{ scope.row.remarks }}
                </span>
              </el-tooltip>
            </template>
          </el-table-column>
          <!-- <el-table-column label="任务ID" align="center" prop="taskId" width="150" /> -->

          <el-table-column
            label="任务创建时间"
            align="center"
            prop="createTime"
            width="150"
          />
          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
            width="220"
            fixed="right"
          >
            <template slot-scope="scope">
              <el-button
                v-if="scope.row.flowType == 'audit'"
                v-hasPermi="['contract:contractDraft:edit']"
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="editDoc(scope.row)"
              >编辑文本</el-button>
              <!-- <el-button
                v-if="scope.row.flowType == 'audit'"
                size="mini"
                type="text"
                icon="el-icon-search"
                :disabled="
                  scope.row.taskId == '-1' ||
                    scope.row.taskId == '' ||
                    scope.row.taskId == '-2'
                "
                @click="showAudit(scope.row)"
              >查看
              </el-button> -->
              <el-button
                v-if="scope.row.flowType == 'audit'"
                size="mini"
                type="text"
                icon="el-icon-document-checked"
                :disabled="
                  scope.row.taskId == '-1' ||
                    scope.row.taskId == '' ||
                    scope.row.taskId == '-2'
                "
                @click="openEditForm(scope.row)"
              >提交审批
              </el-button>
              <el-button
                v-if="scope.row.flowType == 'audit'"
                size="mini"
                type="text"
                icon="el-icon-download"
                :disabled="
                  scope.row.taskId == '-1' ||
                    scope.row.taskId == '' ||
                    scope.row.taskId == '-2'
                "
                @click="handleDownload(scope.row)"
              >下载
              </el-button>
              <el-button
                v-if="scope.row.flowType == 'audit'"
                size="mini"
                type="text"
                icon="el-icon-upload2"
                :disabled="
                  scope.row.taskId == '-1' ||
                    scope.row.taskId == '' ||
                    scope.row.taskId == '-2'
                "
                @click="handleUpdateFile(scope.row)"
              >上传新版本
              </el-button>

              <el-button
                v-if="scope.row.flowType !== 'audit'"
                size="mini"
                type="text"
                :disabled="
                  scope.row.taskId == '-1' ||
                    scope.row.taskId == '' ||
                    scope.row.taskId == '-2'
                "
                @click="toAudit(scope.row)"
              >提交审批
              </el-button>

              <el-button
                v-if="scope.row.flowType == 'audit'"
                v-hasPermi="['contract:contractDraft:trace']"
                size="mini"
                type="text"
                icon="el-icon-document"
                @click="updateRemarks(scope.row)"
              >合同跟踪</el-button>
            </template>
          </el-table-column>
        </JTable>

        <pagination
          v-show="total > 0"
          :total="total"
          :page.sync="queryParams.pageNum"
          :limit.sync="queryParams.pageSize"
          @pagination="getList"
        />
      </div>
    </div>
    <!-- 处理框-->
    <AuditForm v-if="formVisible" ref="auditForm" @close="colseForm" />
    <!-- 文本编辑框 -->
    <edit-form
      v-if="showEditForm"
      ref="editForm"
      @close="showEditForm = false"
      @refresh="refresh"
    />
    <doc-dialog ref="triggerDocDialog" />
    <new-version ref="newVersion" @reload="getList()" />
    <trace ref="trace" />
  </div>
</template>

<script>
import request from '@/utils/request'
import AuditForm from '../../form/Edit'
import docDialog from '@/views/components/BizDialog/DocDialog/index.vue'
import editForm from '@/views/contract/contractDraft/edit.vue'
import newVersion from '@/views/contract/contractDraft/newVersion.vue'
import trace from '@/views/contract/contractAudit/trace.vue'
import {chargeIsNewVersion} from '@/api/contract/contractAudit.js'
export default {
  components: { AuditForm, editForm, docDialog, newVersion, trace },
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 待办表格数据
      taskList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        taskId: null,
        businessNo: null,
        contractCode: null,
        searchFlow: ['audit', 'change', 'stamp', 'stampChange'],
        taskNameLike: '%拟稿人送文%',
        applyUserTask: true,
        contractName: undefined,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {},
      formVisible: false,
      showEditForm: false
    }
  },
  computed: {
    drafterTaskName() {
      return this.$store.state.settings.drafterTask
    }
  },
  created() {
    const { url } = this.$route.query
    if (url === 'home') {
      const dataStr = window.sessionStorage.getItem('%%%%to-page-data%%%')
      if (dataStr) {
        this.toAudit(JSON.parse(dataStr))
        window.sessionStorage.setItem('%%%%to-page-data%%%', '')
      }
    }
    this.getList()

    //监听刷新列条事件
    this.$EventBus.$on("listUpdate", (data) => {
      this.getList();
    });
    //监听刷新页面
    this.$EventBus.$on("reloadPage", (data) => {
      this.showEditForm = false;
      this.colseForm();
    });
  },
  beforeDestroy(){
    //移除监听事件
    this.$EventBus.$off("listUpdate")
    this.$EventBus.$off("reloadPage")
  },
  methods: {
    /** 查询待办列表 */
    getList() {
      this.loading = true
      if (this.drafterTaskName) {
        this.queryParams.taskNameLike = '%' + this.drafterTaskName + '%'
      }
      return request({
        url: '/activiti/process/taskList',
        method: 'get',
        params: this.queryParams
      })
        .then((response) => {
          this.taskList = response.rows
          this.total = response.total
          this.loading = false
        })
        .then(() => {})
    },
    showAudit(item) {
      const data = {
        processDefinitionKey: item.processDefinitionKey,
        instanceId: item.instanceId,
        contractId: item.contractId,
        taskId: item.taskId,
        taskDefKey: item.taskDefKey,
        isSelf: false,
        isAudit: false, // 是否可以审批
        hasCancel: false, // 可不可以撤销
        showReject: false, // 是否有回退按钮
        flowType: item.flowType
      }
      if (item.taskId > 0) {
        data.isAudit = false
        data.hasCancel = false
      }
      this.$nextTick(() => {
        this.formVisible = true
        this.$emit('hideTab')
        this.$nextTick(() => {
          this.$refs.auditForm.init(data)
        })
      })
    },
    editDoc(row) {
      //如果最后一个版本是当前用户提交的什么都不做，如果不是生成一个新的版本。
      chargeIsNewVersion({contractId: row.contractId}).then(res => {
        const pathInfo = this.$router.resolve({ path: '/contractFileEdit', query: { id: row.contractId }})
        window.open(pathInfo.href, '_document')
      })
    },
    //合同跟踪
    updateRemarks(row) {
      this.$refs.trace.showRemarks(row.contractId, row.instanceId)
    },
    toAudit(item) {
      const data = {
        processDefinitionKey: item.processDefinitionKey,
        instanceId: item.instanceId,
        contractId: item.contractId,
        taskId: item.taskId,
        taskDefKey: item.taskDefKey,
        isSelf: false,
        isAudit: false, // 是否可以审批
        hasCancel: false, // 可不可以撤销
        showReject: true, // 是否有回退按钮
        flowType: item.flowType
      }
      if (item.taskId > 0) {
        data.isAudit = true
        data.hasCancel = false
      }
      this.$nextTick(() => {
        this.formVisible = true
        this.$emit('hideTab')
        this.$nextTick(() => {
          this.$refs.auditForm.init(data)
        })
      })
    },
    openEditForm(row) {
      this.showEditForm = true
      this.$emit('hideTab')
      this.$nextTick(() => {
        this.$refs.editForm.init(row.contractId, row.taskId, row.instanceId)
      })
    },
    handleDownload(row) {
      this.$refs.triggerDocDialog.show(row.contractId, row.instanceTitle, row.contractCode)
    },
    /** 上传新版本 */
    handleUpdateFile(row) {
      this.$refs.newVersion.showDialog(row.contractId)
    },
    refresh() {
      this.$emit('showTab')
      this.getList()
      this.showEditForm = false
    },
    colseForm(isRefresh) {
      this.formVisible = false
      this.$emit('showTab')
      if (isRefresh) this.getList()
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        taskId: null,
        taskName: null
      }
      this.resetForm('form')
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm('queryForm')
      this.handleQuery()
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map((item) => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    }
  }
}
</script>
