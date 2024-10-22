<template>
  <div class="Jcommon-layout" style="background: #fff;">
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
            <el-form-item label="项目名称" prop="projectName">
              <el-input
                v-model="queryParams.projectName"
                placeholder="请输入项目名称"
                clearable
                maxlength="30"
                show-word-limit
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="项目类型" prop="projectType">
              <el-select
                v-model="queryParams.projectType"
                placeholder="请选择项目类型"
                clearable
              >
                <el-option
                  v-for="dict in dict.type.CONF_PROJECT_TYPE"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="项目编号" prop="projectNo">
              <el-input
                v-model="queryParams.projectNo"
                placeholder="请输入项目编号"
                clearable
                show-word-limit
                maxlength="10"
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
      <div style="background: #fff;" class="Jcommon-layout-main Jflex-main">
        <div class="Jcommon-head" style="background: #fff;padding:0;">
          <el-row :gutter="10" class="mb8" style="width: 100%">
            <el-col :span="1.5">
              <el-button
                v-hasPermi="['conf:project:add']"
                type="primary"
                plain
                icon="el-icon-plus"
                size="mini"
                @click="handleAdd"
              >新增</el-button>
            </el-col>
            <right-toolbar

              :show-search.sync="showSearch"
              @queryTable="getList"
            />
          </el-row>
        </div>

        <el-table
          v-loading="loading"
          :has-c="false"
          :has-n-o="true"
          border
          :data="projectList"
          @selection-change="handleSelectionChange"
        >
          <el-table-column label="项目名称" align="center" prop="projectName" />
          <el-table-column
            label="项目编号"
            align="center"
            prop="projectNo"
          />
          <el-table-column label="项目类型" align="center" prop="projectType">
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.CONF_PROJECT_TYPE"
                :value="scope.row.projectType"
              />
            </template>
          </el-table-column>
          <el-table-column label="项目状态" align="center" prop="projectStatus">
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.CONF_PROJECT_STATUS"
                :value="scope.row.projectStatus"
              />
            </template>
          </el-table-column>
          <el-table-column
            label="项目预算"
            align="center"
            prop="projectBudgetWithMoneyType"
          />

          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
          >
            <template slot-scope="scope">
              <el-button
                v-hasPermi="['conf:project:edit']"
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
              >修改</el-button>
              <el-button
                v-hasPermi="['conf:project:remove']"
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDelete(scope.row)"
              >删除</el-button>
            </template>
          </el-table-column>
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
    <!-- 添加或修改项目管理对话框 -->
    <el-dialog
      :title="title"
      :visible.sync="open"
      width="500px"
      append-to-body
      :close-on-click-modal="false"
    >
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="项目名称" prop="projectName">
          <el-input
            v-model="form.projectName"
            placeholder="请输入项目名称"
            maxlength="30"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="项目类型" prop="projectType">
          <el-select v-model="form.projectType" placeholder="请选择项目类型">
            <el-option
              v-for="dict in dict.type.CONF_PROJECT_TYPE"
              :key="dict.value"
              :label="dict.label"
              :value="parseInt(dict.value)"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="项目编号" prop="projectNo">
          <el-input
            v-model="form.projectNo"
            placeholder="请输入项目编号"
            maxlength="10"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="项目状态">
          <el-radio-group v-model="form.projectStatus">
            <el-radio
              v-for="dict in dict.type.CONF_PROJECT_STATUS"
              :key="dict.value"
              :label="dict.value"
            >{{ dict.label }}</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="项目预算" prop="projectBudget">
          <el-col :span="14">
            <el-input
              v-model="form.projectBudget"
              placeholder="请输入项目预算"
              show-word-limit
            />
          </el-col>
          <el-col :span="10">
            <el-select v-model="form.projectMoneyType" placeholder="请选择币种">
              <el-option
                v-for="dict in dict.type.CONTRACT_CURRENCY"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-col>
        </el-form-item>
        <el-form-item label="备注" prop="remarks">
          <el-input
            v-model="form.remarks"
            type="textarea"
            placeholder="请输入内容"
            maxlength="200"
            show-word-limit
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
  listProject,
  getProject,
  delProject,
  addProject,
  updateProject
} from '@/api/conf/project'

export default {
  dicts: ['CONF_PROJECT_TYPE', 'CONF_PROJECT_STATUS', 'CONTRACT_CURRENCY'],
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
      showSearch: false,
      // 总条数
      total: 0,
      // 项目管理表格数据
      projectList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        projectName: undefined,
        projectType: undefined,
        projectNo: undefined
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        id: [{ required: true, message: '主键不能为空', trigger: 'blur' }],
        projectName: [
          { required: true, message: '项目名称不能为空', trigger: 'blur' }
        ],
        projectType: [
          { required: true, message: '项目类型不能为空', trigger: 'change' }
        ],
        projectNo: [
          { required: true, message: '项目编号不能为空', trigger: 'blur' }
        ],
        projectStatus: [
          { required: true, message: '项目状态不能为空', trigger: 'blur' }
        ],
        projectBudget: [
          { required: true, message: '项目预算不能为空', trigger: 'blur' },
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
          { required: true, message: '项目预算币种不能为空', trigger: 'blur' }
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
  },
  methods: {
    /** 查询项目管理列表 */
    getList() {
      this.loading = true
      listProject(this.queryParams).then((response) => {
        this.projectList = response.rows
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
      this.title = '添加项目管理'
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
        this.title = '修改项目管理'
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
        .confirm('是否确认删除项目管理编号为"' + ids + '"的数据项？')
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

</style>
