<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form v-show="showSearch" ref="queryForm" :model="queryParams" size="small" :inline="true" label-width="68px">
          <el-col :span="4">
            <el-form-item label="合同名称" prop="contractName">
              <el-input
                v-model="queryParams.contractName"
                placeholder="请输入合同名称"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="合同编号" prop="contractCode">
              <el-input
                v-model="queryParams.contractCode"
                placeholder="请输入合同编号"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="操作人" prop="createByName">
              <el-input
                v-model="queryParams.createByName"
                placeholder="请输入操作人"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="合同事件" prop="pointDescribe">
              <el-select
                v-model="queryParams.pointDescribe"
                placeholder="请选择事件名称"
                clearable
                multiple
                collapse-tags
                @change="handleQuery"
              >
                <el-option
                  v-for="dict in eventList"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="操作时间" label-width="96px" prop="operateTime">
              <el-date-picker
                v-model="queryParams.operateTime"
                type="daterange"
                range-separator="至"
                start-placeholder="开始日期"
                end-placeholder="结束日期"
                value-format="timestamp"
                :default-time="['00:00:00', '23:59:59']"
                @change="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item>
              <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
              <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
            </el-form-item>
          </el-col>
        </el-form>
      </el-row>
      <div class="Jcommon-layout-main Jflex-main">

        <JTable v-loading="loading" :has-c="false" :has-no="true" :data="pointLogList" @selection-change="handleSelectionChange">
          <el-table-column label="合同名称" align="center" prop="contractName" />
          <el-table-column label="合同编号" align="center" prop="contractCode" />
          <el-table-column label="合同事件" align="center" prop="pointDescribe" />
          <el-table-column label="操作人" align="center" prop="createByName" />
          <el-table-column label="操作时间" align="center" prop="createTime" width="180">
            <template slot-scope="scope">
              <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
            </template>
          </el-table-column>
        </JTable>

        <pagination
          v-show="total>0"
          :total="total"
          :page.sync="queryParams.pageNum"
          :limit.sync="queryParams.pageSize"
          @pagination="getList"
        />
      </div>
    </div>
    <!-- 添加或修改合同节点日志对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body :close-on-click-modal="false" class="Jdialog Jdialog_center" />
  </div>
</template>

<script>
import { listPointLog, getPointLog, delPointLog, addPointLog, updatePointLog, eventList } from '@/api/contract/pointLog'

export default {
  name: 'PointLog',
  data() {
    return {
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
      // 合同节点日志表格数据
      pointLogList: [],
      // 事件列表
      eventList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        id: undefined,
        point: undefined,
        pointDescribe: undefined,
        businessJson: undefined,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        contractName: undefined,
        contractCode: undefined,
        createByName: undefined,
        operateTime: undefined
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        id: [
          { required: true, message: '主键不能为空', trigger: 'blur' }
        ],
        contractId: [
          { required: true, message: '合同id不能为空', trigger: 'blur' }
        ],
        point: [
          { required: true, message: '节点不能为空', trigger: 'blur' }
        ],
        pointDescribe: [
          { required: true, message: '节点描述不能为空', trigger: 'blur' }
        ],
        businessJson: [
          { required: true, message: '业务基本数据不能为空', trigger: 'blur' }
        ],
        createBy: [
          { required: true, message: '创建者不能为空', trigger: 'blur' }
        ],
        createTime: [
          { required: true, message: '创建日期不能为空', trigger: 'blur' }
        ],
        updateBy: [
          { required: true, message: '更新者不能为空', trigger: 'blur' }
        ],
        updateTime: [
          { required: true, message: '更新日期不能为空', trigger: 'blur' }
        ],
        delFlag: [
          { required: true, message: '0 未删除 2 已删除不能为空', trigger: 'blur' }
        ],
        remark: [
          { required: true, message: '备注不能为空', trigger: 'blur' }
        ],
        tenantId: [
          { required: true, message: '租户标识不能为空', trigger: 'blur' }
        ]
      }
    }
  },
  created() {
    this.getList()
    this.getEventList()
  },
  methods: {
    getEventList() {
      eventList().then(response => {
        this.eventList = response.data
      })
    },
    /** 查询合同节点日志列表 */
    getList() {
      this.loading = true
      listPointLog(this.queryParams).then(response => {
        this.pointLogList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.form = {
        id: undefined,
        contractId: undefined,
        point: undefined,
        pointDescribe: undefined,
        businessJson: undefined,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        delFlag: undefined,
        remark: undefined,
        tenantId: undefined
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
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加合同节点日志'
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true
      this.reset()
      const id = row.id || this.ids
      getPointLog(id).then(response => {
        this.loading = false
        this.form = response.data
        this.open = true
        this.title = '修改合同节点日志'
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs['form'].validate(valid => {
        if (valid) {
          this.buttonLoading = true
          if (this.form.id != null) {
            updatePointLog(this.form).then(response => {
              this.$modal.msgSuccess('修改成功')
              this.open = false
              this.getList()
            }).finally(() => {
              this.buttonLoading = false
            })
          } else {
            addPointLog(this.form).then(response => {
              this.$modal.msgSuccess('新增成功')
              this.open = false
              this.getList()
            }).finally(() => {
              this.buttonLoading = false
            })
          }
        }
      })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids
      this.$modal.confirm('是否确认删除合同节点日志编号为"' + ids + '"的数据项？').then(() => {
        this.loading = true
        return delPointLog(ids)
      }).then(() => {
        this.loading = false
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).finally(() => {
        this.loading = false
      })
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('contract/pointLog/export', {
        ...this.queryParams
      }, `pointLog_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
