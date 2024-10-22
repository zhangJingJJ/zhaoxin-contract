<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form v-show="showSearch" ref="queryForm" :model="queryParams">
          <el-col :span="6">
            <el-form-item label="合同编号" prop="contractCode">
              <el-input
                v-model="queryParams.contractCode"
                placeholder="请输入合同编号"
                clearable
                size="small"
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
             <el-form-item label="合同名称" prop="contractName">
              <el-input
                v-model="queryParams.contractName"
                placeholder="请输入合同名称"
                clearable
                size="small"
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <!-- <el-col :span="6">
            <el-form-item label="合同名称" prop="contractName">
              <el-input
                v-model="queryParams.contractName"
                placeholder="请输入合同名称"
                clearable
                size="small"
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="申请人" prop="applyName">
              <el-input
                v-model="queryParams.applyName"
                placeholder="请输入申请人"
                clearable
                size="small"
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="申请部门" prop="applyDeptName">
              <el-input
                v-model="queryParams.applyDeptName"
                placeholder="请输入申请部门"
                clearable
                size="small"
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col> -->
          <!-- <el-col :span="6">
            <el-form-item label="流程类型" prop="category">
              <el-select class="flow-selelct" size="small" placeholder="请输入流程类型" v-model="queryParams.category" @change="handleQuery" clearable >
                <el-option value="audit" label="合同审批"></el-option>
                <el-option value="stamp" label="用印审批"></el-option>
              </el-select>
            </el-form-item>
          </el-col> -->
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
          <el-table-column label="合同编号" align="center" prop="contractCode" min-width="150">
            <template slot-scope="scope">
              <span v-if="!scope.row.contractCode" style="color:#ccc">合同审批通过后生成</span>
              <span v-if="scope.row.contractCode">{{ scope.row.contractCode }}</span>
            </template>
          </el-table-column>
          <el-table-column label="合同名" align="center" prop="instanceTitle" min-width="135" />
          <el-table-column label="流程类型" align="center" prop="flowType">
            <template slot-scope="scope">
              <el-tag v-if="scope.row.flowType == 'audit'">合同审批</el-tag>
              <el-tag v-if="scope.row.flowType == 'change'" type="success">合同变更审批</el-tag>
              <el-tag v-if="scope.row.flowType == 'stamp'">用印审批</el-tag>
              <el-tag v-if="scope.row.flowType == 'stampChange'" type="success">变更用印审批</el-tag>
            </template>
          </el-table-column>
          <el-table-column
            label="审批环节"
            align="center"
            prop="taskName"
            width="110"
          />
          <el-table-column label="申请时间" align="center" prop="applyTime" width="150" />
          <el-table-column label="申请人" align="center" prop="applyName" width="95" />
          <!-- <el-table-column label="合同摘要" align="center" prop="remarks" width="80">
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
          </el-table-column> -->
          <!-- <el-table-column label="任务ID" align="center" prop="taskId" width="150" /> -->

          <el-table-column
            label="办理人"
            align="center"
            prop="assigneeName"
            width="95"
          />
          <el-table-column
            label="开始时间"
            align="center"
            prop="startTime"
            width="150"
          />
          <el-table-column
            label="结束时间"
            align="center"
            prop="endTime"
            width="150"
          />
          <el-table-column
            label="操作"
            align="center"
            fixed="right"
            width="80"
            class-name="small-padding fixed-width"
          >
            <template slot-scope="scope">
              <el-button
                size="mini"
                type="text"
                @click="toDetail(scope.row)"
              >查看</el-button>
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
    <AuditForm v-if="formVisible" ref="auditForm" @close="colseForm" />
  </div>
</template>

<script>
import request from '@/utils/request'
import AuditForm from '../../form/Audit'
export default {
  components: { AuditForm },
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
      // 已办表格数据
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
        taskName: null,
        businessN: null,
        contractCode: null,
        // searchFlow:['audit','change']
        searchFlow: ['audit', 'change', 'stamp', 'stampChange'],
        taskNameLike: '%拟稿人送文%',
        applyUserTask: true,
        contractName: undefined,
        applyName: undefined,
        applyDeptName: undefined,
        category: undefined
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {},
      formVisible: false
    }
  },
  computed: {
    drafterTaskName() {
      return this.$store.state.settings.drafterTask
    }
  },
  created() {
    this.getList()
    if (this.$route.query.url == 'homedone') {
      if (window.sessionStorage.getItem('doneList-list')) {
        this.toDetail(JSON.parse(window.sessionStorage.getItem('doneList-list')))

        window.sessionStorage.setItem('doneList-list', '')
      }
    }
  },
  methods: {
    /** 查询已办列表 */
    getList() {
      this.loading = true
      if (this.drafterTaskName) {
        this.queryParams.taskNameLike = '%' + this.drafterTaskName + '%'
      }
      return request({
        url: '/activiti/process/taskDoneList',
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
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    colseForm(isRefresh) {
      this.formVisible = false
      this.$emit('showTab')
      if (isRefresh) this.getList()
    },
    toDetail(item) {
      const data = {
        processDefinitionKey: item.processDefinitionKey,
        instanceId: item.instanceId,
        contractId: item.contractId,
        delegateId: item.delegateId,
        taskId: item.taskId,
        taskDefKey: item.taskDefKey,
        id: item.id,
        isSelf: false,
        isAudit: false, // 是否可以审批
        hasCancel: false, // 可不可以撤销
        showReject: true, // 是否有回退按钮
        flowType: item.flowType
      }
      this.$nextTick(() => {
        this.formVisible = true
        this.$emit('hideTab')
        this.$nextTick(() => {
          this.$refs.auditForm.init(data)
        })
      })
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

