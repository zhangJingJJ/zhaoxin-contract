<template>
  <div class="Jcommon-layout-center">
    <el-row class="Jcommon-search-box" :gutter="16">
      <el-form
        v-show="showSearch"
        ref="queryForm"
        :model="queryParams"
        size="small"
        :inline="true"
        label-width="68px"
      >
        <el-col :span="6">
          <el-form-item label="任务名称" prop="name">
            <el-input
              v-model="queryParams.name"
              placeholder="请输入名称"
              clearable
              @keyup.enter.native="handleQuery"
            />
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="合同编号" prop="contractCode">
            <el-input
              v-model="queryParams.contractCode"
              placeholder="请输入合同编号"
              clearable
              @keyup.enter.native="handleQuery"
            />
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="合同名" prop="contractName">
            <el-input
              v-model="queryParams.contractName"
              placeholder="请输入合同名"
              clearable
              @keyup.enter.native="handleQuery"
            />
          </el-form-item>
        </el-col>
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
        :has-c="false"
        :has-n-o="true"
        :data="fulfilTaskList"
        @selection-change="handleSelectionChange"
      >
        <el-table-column label="任务名称" align="left" prop="name">
          <template slot-scope="scope">
            <!--
            <el-tooltip class="item" effect="dark" content="超期风险提醒" placement="top" v-if="scope.row.warnColor">
                <i class="el-icon-warning" :style="{ color: scope.row.warnColor }" ></i>
            </el-tooltip>
            -->
            {{ scope.row.name }}
          </template>
        </el-table-column>
        <el-table-column label="合同编号" align="center" prop="contractCode" />
        <el-table-column label="合同名" align="center" prop="contractName" />

        <el-table-column
          label="金额"
          align="right"
          prop="inOutCash"
          width="200"
        >
          <template slot-scope="scope">
            <el-tag v-if="scope.row.taskType == 1" type="success">收</el-tag>
            <el-tag
              v-else-if="scope.row.taskType == 2"
              type="danger"
            >支</el-tag>
            <el-tag v-else>非收支</el-tag>
            {{ moneyFormat(scope.row.amount) }}
          </template>
        </el-table-column>
        <el-table-column
          label="截止时间"
          align="center"
          prop="deadline"
          width="180"
        >
          <template slot-scope="scope">
            <span>{{ parseTime(scope.row.deadline, "{y}-{m}-{d}") }}</span>
          </template>
        </el-table-column>
        <el-table-column
          label="距离到期"
          align="center"
          width="100"
        >
          <template slot-scope="scope">
            <el-tag v-if="scope.row.warnLevel == '0'" effect="dark" type="danger">{{ scope.row.warnText }}</el-tag>
            <el-tag v-else-if="scope.row.warnLevel == '1'" effect="dark" type="warning">{{ scope.row.warnText }}</el-tag>
            <el-tag v-else-if="scope.row.warnLevel == '2'" effect="dark" type="success">{{ scope.row.warnText }}</el-tag>
            <el-tag v-else effect="plain" type="info">{{ scope.row.warnText }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="合同负责人" align="center" width="100" prop="contractChargeName">
        </el-table-column>
        <el-table-column label="任务说明" align="center" width="200" prop="taskDesc" :show-overflow-tooltip="true">
        </el-table-column>
        <el-table-column
          label="操作"
          fixed="right"
          width="150"
        >
          <template slot-scope="scope">
            <el-button
              v-hasPermi="['contract:fulfilTask:edit']"
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
            >处理</el-button>
            <el-button
              v-hasPermi="['contract:fulfilTask:edit']"
              type="text"
              icon="el-icon-user"
              size="mini"
              @click="changeAssignee(scope.row)"
            >移交</el-button>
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
    <taskDialog ref="taskDialog" @refresh="getList()" />
    <assigneeDialog ref="assigneeDialog" @refresh="getList()" />
  </div>
</template>

<script>
import { listTodoFulfilTask } from '@/api/contract/fulfilTask'
import taskDialog from '@/views/components/BizDialog/TaskDialog/index.vue'
import assigneeDialog from './assigneeDialog.vue'
export default {
  dicts: ['CONTRACT_IN_OUT_CASH', 'TASK_STATUS', 'TASK_TYPE'],
  components: { taskDialog, assigneeDialog },
  data() {
    return {
      // 按钮loading
      buttonLoading: false,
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
      // 履约任务表格数据
      fulfilTaskList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        name: undefined,
        contractCode: undefined,
        contractName: undefined,
        contractId: undefined,
        preTaskId: undefined,
        deadline: undefined,
        inOutCash: undefined,
        order: undefined,
        warnDate: undefined,
        assignee: undefined,
        assigneeUserId: undefined,
        remarks: undefined,
        tenantId: undefined,
        attachment: undefined,
        attachmentStatus: undefined,
        amount: undefined,
        taskStatus: undefined,
        taskType: undefined
      },
      // 表单参数
      form: {}
    }
  },
  created() {
    this.getList()
  },
  methods: {
    /** 查询履约任务列表 */
    getList() {
      this.loading = true
      listTodoFulfilTask(this.queryParams).then((response) => {
        this.fulfilTaskList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    handleUpdate(row) {
      this.$refs.taskDialog.show(row, false)
    },
    changeAssignee(row) {
      this.$refs.assigneeDialog.show(row)
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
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
