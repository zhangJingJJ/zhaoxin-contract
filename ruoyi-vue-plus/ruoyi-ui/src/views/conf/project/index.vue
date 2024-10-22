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
          <!--
          <el-col :span="6">
            <el-form-item label="业务归口" prop="ywgk">
              <el-select
                v-model="queryParams.ywgk"
                placeholder="请选择业务归口"
                clearable
              >
                <el-option
                  v-for="dict in dict.type.PROJECT_YWGK"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>-->
          <el-col :span="6">
            <el-form-item label="项目编号" prop="projectNumber">
              <el-input
                v-model="queryParams.projectNumber"
                placeholder="请输入项目编号"
                clearable
                show-word-limit
                maxlength="30"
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
        <div class="Jcommon-head">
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
            <el-col :span="1.5">
              <el-button
                v-hasPermi="['conf:project:import']"
                type="info"
                plain
                icon="el-icon-upload2"
                size="mini"
                @click="handleImport"
              >导入</el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button
                type="primary"
                plain
                icon="el-icon-download"
                size="mini"
                @click="handleExport"
              >导出</el-button>
            </el-col>
            <right-toolbar
              :show-search.sync="showSearch"
              @queryTable="getList"
            />
          </el-row>
        </div>

        <JTable
          v-loading="loading"
          :has-c="false"
          :has-n-o="true"
          :data="projectList"
          @selection-change="handleSelectionChange"
        >
          <el-table-column label="项目名称" align="center" prop="projectName" />
          <el-table-column
            label="项目编号"
            align="center"
            prop="projectNumber"
          />
          <!--
          <el-table-column label="业务归口" align="center" prop="ywgk">
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.PROJECT_YWGK"
                :value="scope.row.ywgk"
              />
            </template>
          </el-table-column>
          <el-table-column label="业务类型" align="center" prop="ywlx">
            <template slot-scope="scope">
              {{ selectDictLabels(dict.type.PROJECT_YWLX, scope.row.ywlx) }}
            </template>
          </el-table-column>
          <el-table-column label="行业类型" align="center" prop="hylx">
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.PROJECT_HYLX"
                :value="scope.row.hylx"
              />
            </template>
          </el-table-column>-->
          <el-table-column
            key="status"
            label="可用状态"
            align="center"
            prop="status"
            width="100"
          >
            <template slot-scope="scope">
              <el-switch
                v-model="scope.row.status"
                :active-value="0"
                :inactive-value="1"
                @change="handleStatusChange(scope.row)"
              />
            </template>
          </el-table-column>
          <el-table-column
            label="创建时间"
            align="center"
            prop="createTime"
            width="180"
          >
            <template slot-scope="scope">
              <span>{{
                parseTime(scope.row.createTime, "{y}-{m}-{d} {h}:{i}:{s}")
              }}</span>
            </template>
          </el-table-column>
          <el-table-column label="备注" align="center" prop="remarks" />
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
        <el-form-item label="项目编号" prop="projectNumber">
          <el-input
            v-model="form.projectNumber"
            placeholder="请输入项目编号"
            maxlength="30"
            show-word-limit
          />
        </el-form-item>
        <!--
        <el-form-item label="业务归口" prop="ywgk">
          <el-select v-model="form.ywgk" placeholder="请选择业务归口">
            <el-option
              v-for="dict in dict.type.PROJECT_YWGK"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="业务类型" prop="ywlxArray">
          <el-select
            v-model="form.ywlxArray"
            multiple
            placeholder="请选择业务类型"
          >
            <el-option
              v-for="dict in dict.type.PROJECT_YWLX"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="行业类型" prop="hylx">
          <el-select v-model="form.hylx" placeholder="请选择行业类型">
            <el-option
              v-for="dict in dict.type.PROJECT_HYLX"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="项目经理" prop="projectManager">
          <el-input
            v-model="form.projectManager"
            placeholder="请输入项目经理"
            maxlength="20"
            show-word-limit
          />
        </el-form-item> -->
        <!-- <el-form-item label="项目状态">
          <el-radio-group v-model="form.projectStatus">
            <el-radio
              v-for="dict in dict.type.CONF_PROJECT_STATUS"
              :key="dict.value"
              :label="dict.value"
              >{{ dict.label }}</el-radio
            >
          </el-radio-group>
        </el-form-item> -->
        <!-- <el-form-item label="项目预算" prop="projectBudget">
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
              ></el-option>
            </el-select>
          </el-col>
        </el-form-item> -->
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
    <!-- 项目导入对话框 -->
    <el-dialog
      :title="upload.title"
      :visible.sync="upload.open"
      width="400px"
      append-to-body
    >
      <el-upload
        ref="upload"
        :limit="1"
        accept=".xlsx, .xls"
        :headers="upload.headers"
        :action="upload.url + '?updateSupport=' + upload.updateSupport"
        :disabled="upload.isUploading"
        :on-progress="handleFileUploadProgress"
        :on-success="handleFileSuccess"
        :auto-upload="false"
        drag
      >
        <i class="el-icon-upload" />
        <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
        <div slot="tip" class="el-upload__tip text-center">
          <span>仅允许导入xls、xlsx格式文件。</span>
          <el-link
            type="primary"
            :underline="false"
            style="font-size: 12px; vertical-align: baseline"
            @click="importTemplate"
          >下载模板</el-link>
        </div>
      </el-upload>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitFileForm">确 定</el-button>
        <el-button @click="upload.open = false">取 消</el-button>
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
  updateProject,
  changeStatus
} from '@/api/conf/project'
import { getToken } from '@/utils/auth'

export default {
  dicts: [
    'CONF_PROJECT_TYPE',
    'CONF_PROJECT_STATUS',
    'CONTRACT_CURRENCY',
    'PROJECT_YWGK',
    'PROJECT_YWLX',
    'PROJECT_HYLX'
  ],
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
        projectNumber: undefined
      },
      // 项目导入参数
      upload: {
        // 是否显示弹出层
        open: false,
        // 弹出层标题
        title: '',
        // 是否禁用上传
        isUploading: false,
        // 是否更新已经存在的数据
        updateSupport: 0,
        // 设置上传的请求头部
        headers: { token: 'Bearer ' + getToken() },
        // 上传的地址
        url: process.env.VUE_APP_BASE_API + '/conf/project/importData'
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
        projectNumber: [
          { required: true, message: '项目编号不能为空', trigger: 'blur' }
        ],
        projectManager: [
          { required: true, message: '项目经理不能为空', trigger: 'blur' }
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
        ]
        // remarks: [{ required: true, message: "备注不能为空", trigger: "blur" }],
        // ywgk: [
        //   { required: true, message: "业务归口不能为空", trigger: "blur" },
        // ],
        // ywlxArray: [
        //   { required: true, message: "业务类型不能为空", trigger: "blur" },
        // ],
        // hylx: [
        //   { required: true, message: "行业类型不能为空", trigger: "blur" },
        // ],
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
        projectNumber: undefined,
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
    handleStatusChange(row) {
      const text = row.status === 0 ? '可用' : '不可用'
      this.$modal
        .confirm(
          '确认要将项目"' + row.projectName + '"的可用状态更改为"' + text + '"吗？'
        )
        .then(function() {
          return changeStatus(row.id, row.status)
        })
        .then(() => {
          this.$modal.msgSuccess(text + '成功')
        })
        .catch(function() {
          row.status = row.status === 0 ? 1 : 0
        })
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
      const projectNumber = row.projectNumber
      const projectName = row.projectName
      this.$modal
        .confirm(
          '是否确认删除项目编号为 "' +
            projectNumber +
            ' 名称为 ' +
            projectName +
            '"的数据项？'
        )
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
    },
    /** 导入按钮操作 */
    handleImport() {
      this.upload.title = '项目导入'
      this.upload.open = true
    },
    /** 下载模板操作 */
    importTemplate() {
      this.download(
        '/conf/project/importTemplate',
        {},
        `项目导入模板_${new Date().getTime()}.xlsx`
      )
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download(
        'conf/project/export',
        {
          ...this.queryParams
        },
        `project_${new Date().getTime()}.xlsx`
      )
    },
    // 文件上传中处理
    handleFileUploadProgress(event, file, fileList) {
      this.upload.isUploading = true
    },
    // 文件上传成功处理
    handleFileSuccess(response, file, fileList) {
      this.upload.open = false
      this.upload.isUploading = false
      this.$refs.upload.clearFiles()
      this.$alert(
        "<div style='overflow: auto;overflow-x: hidden;max-height: 70vh;padding: 10px 20px 0;'>" +
          response.msg +
          '</div>',
        '导入结果',
        { dangerouslyUseHTMLString: true }
      )
      this.getList()
    },
    // 提交上传文件
    submitFileForm() {
      this.$refs.upload.submit()
    }
  }
}
</script>
