<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form
          v-show="showSearch"
          ref="queryForm"
          :model="queryParams"
          size="small"
          :inline="true"
          label-width="68px"
          @submit.native.prevent
        >
          <el-col :span="6">
            <el-form-item label="推送类型" prop="bizType">
              <el-input
                v-model="queryParams.bizType"
                placeholder="请输入推送类型"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <!-- <el-col :span="6">
            <el-form-item label="额外推送用户" prop="toUsers">
              <el-input
                v-model="queryParams.toUsers"
                placeholder="请输入额外推送用户"
                clearable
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
        <div class="Jcommon-head">
          <el-row :gutter="10" class="mb8" style="width: 100%">
            <!-- <el-col :span="1.5">
              <el-button
                type="primary"
                plain
                icon="el-icon-plus"
                size="mini"
                @click="handleAdd"
                v-hasPermi="['notify:schedule:add']"
              >新增</el-button>
            </el-col> -->
            <!-- <el-col :span="1.5">
              <el-button
                type="success"
                plain
                icon="el-icon-edit"
                size="mini"
                :disabled="single"
                @click="handleUpdate"
                v-hasPermi="['notify:schedule:edit']"
              >修改</el-button>
            </el-col> -->
            <!-- <el-col :span="1.5">
              <el-button
                type="danger"
                plain
                icon="el-icon-delete"
                size="mini"
                :disabled="multiple"
                @click="handleDelete"
                v-hasPermi="['notify:schedule:remove']"
              >删除</el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button
                type="warning"
                plain
                icon="el-icon-download"
                size="mini"
                @click="handleExport"
                v-hasPermi="['notify:schedule:export']"
              >导出</el-button>
            </el-col> -->
            <right-toolbar
              :show-search.sync="showSearch"
              @queryTable="getList"
            />
          </el-row>
        </div>

        <JTable
          v-loading="loading"
          :has-c="false"
          :has-n-o="false"
          :data="scheduleList"
          @selection-change="handleSelectionChange"
        >
          <el-table-column label="推送类型" align="center" prop="bizType" />
          <el-table-column
            label="使用的模板"
            align="center"
            prop="templateCode"
          />
          <el-table-column label="推送规则" align="center" prop="spanTime">
            <template slot-scope="scope">
              <span v-if="scope.row.spanTime >= 0">
                到期前{{ scope.row.spanTime }}天
              </span>
              <span v-if="scope.row.spanTime < 0">
                到期后{{ -scope.row.spanTime }}天
              </span>
            </template>
          </el-table-column>
          <el-table-column label="今日推送的时间范围" align="center">
            <template slot-scope="scope">

              {{ parseTime(scope.row.range[0], "{y}-{m}-{d}") }}--{{ parseTime(scope.row.range[1], "{y}-{m}-{d}") }}

            </template>
          </el-table-column>
          <el-table-column label="备注" align="center" prop="remarks" />
          <el-table-column label="额外推送用户" align="center" prop="toUsersName" />
          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
          >
            <template slot-scope="scope">
              <el-button
                v-hasPermi="['notify:schedule:edit']"
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
              >修改</el-button>
              <!-- <el-button
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDelete(scope.row)"
                v-hasPermi="['notify:schedule:remove']"
                >删除</el-button
              > -->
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
    <!-- 添加或修改消息提醒计划任务对话框 -->
    <el-dialog
      :title="title"
      :visible.sync="open"
      width="500px"
      append-to-body
      :close-on-click-modal="false"
      class="Jdialog Jdialog_center"
    >
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <el-form-item label="推送时间" prop="spanTime">
          <el-input
            v-model="form.spanTime"
            placeholder="请输入推送时间"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="额外推送用户" prop="toUsers">
          <el-cascader
            ref="cascaderItem"
            v-model="form.toUsers"
            :options="deptPersonOptions"
            :props="defaultProps"
            :filterable="true"
            :show-all-levels="false"
            placeholder="请选择盖章人"
            @change="handleChange"
          />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button
          :loading="buttonLoading"
          type="primary"
          @click="submitForm"
        >确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  listSchedule,
  getSchedule,
  delSchedule,
  addSchedule,
  updateSchedule
} from '@/api/notify/schedule'
import { deptTreeSelect } from '@/api/conf/contractCounterpart'
export default {
  name: 'Schedule',
  data() {
    return {
      defaultProps: {
        value: 'id',
        label: 'name',
        disabled: 'disabled'
      },
      // 按钮loading
      buttonLoading: false,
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
      // 消息提醒计划任务表格数据
      scheduleList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        bizType: undefined,
        toUsers: undefined
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {

      },
      deptPersonOptions: undefined
    }
  },
  created() {
    this.getList()
    this.getTreeselect()
  },
  methods: {
    /** 查询消息提醒计划任务列表 */
    getList() {
      this.loading = true
      listSchedule(this.queryParams).then((response) => {
        this.scheduleList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    /** 查询部门下拉树结构 */
    getTreeselect() {
      deptTreeSelect().then((response) => {
        this.deptPersonOptions = response.data
      })
    },
    handleChange(value) {
      if (value == undefined) return
      const userId = value[value.length - 1]
      // let deptId = value[value.length-2];
      this.form.toUsers = userId
      // this.form.custodyDepartmentId = deptId;
      // const pathLabels =  this.$refs['cascaderItem'].getCheckedNodes()[0].pathLabels;
      // this.form.custodyDepartmentName = pathLabels[pathLabels.length-2];
      // this.form.stampedByName = pathLabels[pathLabels.length-1];
    },
    // 表单重置
    reset() {
      this.form = {
        id: undefined,
        bizType: undefined,
        templateCode: undefined,
        spanTime: undefined,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        delFlag: undefined,
        REMARKS: undefined,
        tenantid: undefined,
        toUsers: undefined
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
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加消息提醒计划任务'
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true
      this.reset()
      const id = row.id || this.ids
      getSchedule(id).then((response) => {
        this.loading = false
        this.form = response.data
        this.open = true
        this.title = '修改消息提醒计划任务'
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs['form'].validate((valid) => {
        if (valid) {
          this.buttonLoading = true
          if (this.form.id != null) {
            updateSchedule(this.form)
              .then((response) => {
                this.$modal.msgSuccess('修改成功')
                this.open = false
                this.getList()
              })
              .finally(() => {
                this.buttonLoading = false
              })
          } else {
            addSchedule(this.form)
              .then((response) => {
                this.$modal.msgSuccess('新增成功')
                this.open = false
                this.getList()
              })
              .finally(() => {
                this.buttonLoading = false
              })
          }
        }
      })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids
      this.$modal
        .confirm('是否确认删除消息提醒计划任务编号为"' + ids + '"的数据项？')
        .then(() => {
          this.loading = true
          return delSchedule(ids)
        })
        .then(() => {
          this.loading = false
          this.getList()
          this.$modal.msgSuccess('删除成功')
        })
        .finally(() => {
          this.loading = false
        })
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download(
        'notify/schedule/export',
        {
          ...this.queryParams
        },
        `schedule_${new Date().getTime()}.xlsx`
      )
    }
  }
}
</script>
