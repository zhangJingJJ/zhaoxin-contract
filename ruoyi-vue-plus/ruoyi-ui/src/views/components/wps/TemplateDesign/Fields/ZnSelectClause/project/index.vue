<template>
  <div class="zn-select-clause-list Jcommon-layout">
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
            <el-form-item label="条款名称" prop="clauseName">
              <el-input
                v-model="queryParams.clauseName"
                placeholder="请输入条款名称"
                clearable
                maxlength="30"
                show-word-limit
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="条款类型" prop="claustTypeId">
              <el-select
                v-model="queryParams.claustTypeId"
                placeholder="请选择条款类型"
                clearable
              >
                <el-option
                  v-for="dict in arrClauseType"
                  :key="dict.id"
                  :label="dict.clauseTypeName"
                  :value="dict.id"
                />
              </el-select>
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
      <div style="background: #fff;position: relative;" class="Jcommon-layout-main Jflex-main">
        <el-table
          v-loading="loading"
          stripe
          style="width: 100%;"
          :has-c="false"
          :has-n-o="true"
          border
          :data="projectList"
          @row-click="handleSelectionChange"
          @selection-change="handleSelectionChange"
        >
          <el-table-column
            label="选择项"
            align="center"
            width="60"
          >
            <template slot-scope="scope">
              <!--              <el-checkbox  v-model="tableRadio" :value="scope.row" label=""></el-checkbox>-->
              <el-radio v-model="tableRadio" :label="scope.row" />
            </template>
          </el-table-column>
          <el-table-column label="条款编号" header-align="center" align="center" prop="clauseCode" />
          <el-table-column label="条款名称" header-align="center" prop="clauseName" />

          <el-table-column label="条款内容" align="center" prop="clauseContent" />
          <el-table-column label="备注说明" align="center" prop="remarks" />

        </el-table>

        <pagination
          v-show="total > 0"
          :total="total"
          :page.sync="queryParams.pageNum"
          :limit.sync="queryParams.pageSize"
          @pagination="getList"
        />
      </div>
    </div>

  </div>
</template>

<script>
import {
  listProject,
  getProject,
  delProject,
  addProject,
  updateProject
} from '@/api/conf/project'
import { listClauseType, listClause } from '@/api/contract/wordEditor'

export default {
  dicts: ['CONF_PROJECT_TYPE', 'CONF_PROJECT_STATUS', 'CONTRACT_CURRENCY'],
  data() {
    return {
      tableRadio: null,
      arrClauseType: [],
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
      // 条款管理表格数据
      projectList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        clauseName: undefined,
        claustTypeId: undefined
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        id: [{ required: true, message: '主键不能为空', trigger: 'blur' }],
        projectName: [
          { required: true, message: '条款名称不能为空', trigger: 'blur' }
        ],
        projectType: [
          { required: true, message: '条款类型不能为空', trigger: 'change' }
        ],
        projectNo: [
          { required: true, message: '条款编号不能为空', trigger: 'blur' }
        ],
        projectStatus: [
          { required: true, message: '条款状态不能为空', trigger: 'blur' }
        ],
        projectBudget: [
          { required: true, message: '条款预算不能为空', trigger: 'blur' },
          {
            pattern: /^[1-9]\d*\.\d*|0\.\d*[1-9]\d*|0?\.0+|0|[1-9]\d*$/,
            message: '请输入正确的金额',
            trigger: 'blur'
          },
          {
            pattern: /^(([1-9]{1}\d{0,9})|(0{1}))(\.\d{0,2})?$/,
            message: '小数点前最多10位数字，小数点后最多两位',
            trigger: 'blur'
          }
        ],
        projectMoneyType: [
          { required: true, message: '条款预算币种不能为空', trigger: 'blur' }
        ],
        delFlag: [
          { required: true, message: '删除标识不能为空', trigger: 'blur' }
        ],
        remarks: [{ required: true, message: '备注不能为空', trigger: 'blur' }]
      }
    }
  },
  created() {
    this.getList()
    this.getClauseType()
  },
  methods: {
    // 条款库类型列表
    async getClauseType() {
      const { data } = await listClauseType()
      this.arrClauseType = data
      // console.log(1111,data)
    },
    // 条款库内容列表

    initData() {
      this.tableRadio = []
      this.getList()
    },
    /** 查询条款管理列表 */
    getList() {
      this.loading = true
      listClause(this.queryParams).then((response) => {
        this.projectList = response.rows
        this.total = response.total
        // this.projectList =response.data
        // this.total = 0;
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
        projectName: undefined,
        projectType: undefined,
        projectNo: undefined,
        projectStatus: '0',
        projectBudget: undefined,
        projectMoneyType: undefined,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        delFlag: undefined,
        remarks: undefined,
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
    getSelectData() {
      return this.tableRadio
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.tableRadio = selection
      // this.ids = selection.map((item) => item.id);
      // this.single = selection.length !== 1;
      // this.multiple = !selection.length;
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加条款管理'
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true
      this.reset()
      const id = row.id || this.ids
      getProject(id).then((response) => {
        this.loading = false
        this.form = response.data
        this.open = true
        this.title = '修改条款管理'
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs['form'].validate((valid) => {
        if (valid) {
          this.buttonLoading = true
          if (this.form.id != null) {
            updateProject(this.form)
              .then((response) => {
                this.$modal.msgSuccess('修改成功')
                this.open = false
                this.getList()
              })
              .finally(() => {
                this.buttonLoading = false
              })
          } else {
            addProject(this.form)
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
        .confirm('是否确认删除条款管理编号为"' + ids + '"的数据项？')
        .then(() => {
          this.loading = true
          return delProject(ids)
        })
        .then(() => {
          this.loading = false
          this.getList()
          this.$modal.msgSuccess('删除成功')
        })
        .finally(() => {
          this.loading = false
        })
    }
  }
}
</script>
<style lang="scss">
.Jcommon-layout {
  height: 100%;
  width: 100%;
  display: flex;
  position: relative;
  background: #EBEEF5;

.Jcommon-layout-left {
  width: 220px;
  padding: 0 10px;
  background-color: #fff;
  flex-shrink: 0;
  height: 100%;
  display: flex;
  flex-direction: column;
  margin-right: 10px;

.Jcommon-title {
  flex-shrink: 0;
}

.Jcommon-el-tree-scrollbar {
  flex: 1;

.el-scrollbar__wrap {
  overflow-x: hidden;
}
}

.custom-tree-node {
  width: calc(100% - 30px) !important;
}

.Jcommon-el-tree {
  flex: 1;
  overflow: auto;
  overflow-x: hidden;

.el-tree-node__content {
  height: 40px;
  line-height: 40px;
}

// .is-current>.el-tree-node__content .custom-tree-node {
   //   color: #409eff;
   // }
}
}
}

.Jcommon-layout-center {
  flex: 1;
  height: 100%;
  overflow: hidden;
  display: flex;
  flex-direction: column;

.Jcommon-layout-main {
  flex: 1;
  padding: 0 0 10px;
  background-color: #fff;
  height: 100%;
  overflow: hidden;

&.nohead {
   padding-top: 10px;
 }
}
}

.Jcommon-search-box {
  background: #fff;
  flex-shrink: 0;
  margin-bottom: 10px;
  padding: 15px 10px 0;
  position: relative;

.el-form-item {
  width: 100%;
  display: flex;
  margin-bottom: 14px !important;

.el-form-item__label {
  flex-shrink: 0;
  padding-right: 12px;
}

.el-form-item__content {
  flex: 1;
}

.el-input,
.el-select,
.el-cascader,
.comSelect-container,
.el-date-editor {
  width: 100%;
}
}

.Jcommon-search-box-right {
  position: absolute;
  right: 10px;
  top: 15px;
}
}

.JTable-delBtn {
  color: #ff3a3a !important;

&.el-button--text:hover,
&.el-button--text:focus {
   color: #ff3a3a !important;
 }

&.is-disabled {
   color: #C0C4CC !important;

&.el-button--text:hover,
&.el-button--text:focus {
   color: #C0C4CC !important;
 }
}
}

.zn-select-clause-list {
  background: #fff;
  .el-radio__label {display: none!important;}

}
.el-tooltip__popper{
  max-width:20%;
}
.el-tooltip__popper,.el-tooltip__popper.is-dark{
  background:rgb(48, 65, 86) !important;
  color: #fff !important;
  line-height: 24px;
}
</style>
