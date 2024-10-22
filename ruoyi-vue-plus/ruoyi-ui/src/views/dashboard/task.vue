<template>
  <div>
    <JTable
      v-loading="loading"
      :data="fulfilTaskList"
      style="min-height:200px"
      @selection-change="handleSelectionChange"
    >
      <el-table-column label="任务名称" align="center" prop="name" width="180">
        <template slot-scope="scope">
          <el-tooltip
            v-if="scope.row.warnColor"
            class="item"
            effect="dark"
            content="超期风险提醒"
            placement="top"
          >
            <i
              class="el-icon-warning"
              :style="{ color: scope.row.warnColor }"
            />
          </el-tooltip>
          {{ scope.row.name }}
        </template>
      </el-table-column>
      <el-table-column label="合同编号" align="center" prop="contractCode" width="180" />
      <el-table-column label="合同名" align="center" prop="contractName" width="210" />

      <el-table-column label="金额" align="right" prop="inOutCash" width="200">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.taskType == 1" type="success">收</el-tag>
          <el-tag v-else-if="scope.row.taskType == 2" type="danger">支</el-tag>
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
        label="操作"
        fixed="right"
      >
        <template slot-scope="scope">
          <el-dropdown>
            <span class="el-dropdown-link">
              操作<i class="el-icon-arrow-down el-icon--right" />
            </span>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item
                v-hasPermi="['contract:fulfilTask:edit']"
              ><el-button
                v-hasPermi="['contract:fulfilTask:edit']"
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
              >处理</el-button></el-dropdown-item>
              <el-dropdown-item
                v-hasPermi="['contract:fulfilTask:edit']"
              ><el-button
                v-hasPermi="['contract:fulfilTask:edit']"
                type="text"
                icon="el-icon-user"
                size="mini"
                @click="changeAssignee(scope.row)"
              >移交</el-button></el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>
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
    <taskDialog ref="taskDialog" @refresh="getList()" />
    <assigneeDialog ref="assigneeDialog" @refresh="getList()" />
  </div>
</template>
<script>
import { listTodoFulfilTask } from '@/api/contract/fulfilTask'
import taskDialog from '@/views/components/BizDialog/TaskDialog/index.vue'
import assigneeDialog from '@/views/contract/fulfilTask/assigneeDialog.vue'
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
        this.$emit('updateCount', 'taskCount', response.total)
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
