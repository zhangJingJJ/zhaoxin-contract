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
            <el-form-item label="模板标题" prop="templateName">
              <el-input
                v-model="queryParams.templateName"
                placeholder="请输入模板标题"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="模板编码" prop="templateCode">
              <el-input
                v-model="queryParams.templateCode"
                placeholder="请输入模板CODE"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item
              label="模板类型"
              prop="templateType"
            >
              <el-select
                v-model="queryParams.templateType"
                placeholder="请选择模板类型"
                clearable
              >
                <el-option
                  v-for="dict in dict.type.notify_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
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
      <div class="Jcommon-layout-main Jflex-main">
        <div class="Jcommon-head">
          <el-row :gutter="10" class="mb8" style="width: 100%">
            <!--
            <el-col :span="1.5">
              <el-button
                type="primary"
                plain
                icon="el-icon-plus"
                size="mini"
                @click="handleAdd"
                v-hasPermi="['notify:template:add']"
                >新增</el-button
              >
            </el-col>
            <el-col :span="1.5">
              <el-button
                type="success"
                plain
                icon="el-icon-edit"
                size="mini"
                :disabled="single"
                @click="handleUpdate"
                v-hasPermi="['notify:template:edit']"
                >修改</el-button
              >
            </el-col>
            <el-col :span="1.5">
              <el-button
                type="danger"
                plain
                icon="el-icon-delete"
                size="mini"
                :disabled="multiple"
                @click="handleDelete"
                v-hasPermi="['notify:template:remove']"
                >删除</el-button
              >
            </el-col>
            <el-col :span="1.5">
              <el-button
                type="warning"
                plain
                icon="el-icon-download"
                size="mini"
                @click="handleExport"
                v-hasPermi="['notify:template:export']"
                >导出</el-button
              >
            </el-col>
            <right-toolbar
              :showSearch.sync="showSearch"
              @queryTable="getList"
            ></right-toolbar>
            -->
          </el-row>
        </div>

        <JTable
          v-loading="loading"
          :has-c="false"
          :has-no="true"
          :data="templateList"
          @selection-change="handleSelectionChange"
        >
          <el-table-column
            label="模板标题"
            align="center"
            prop="templateName"
          />
          <el-table-column
            label="模板CODE"
            align="center"
            prop="templateCode"
          />
          <el-table-column
            label="模板类型"
            align="center"
            prop="templateType"
          >
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.notify_type"
                :value="scope.row.templateType"
              />
            </template>
          </el-table-column>
          <el-table-column
            label="模板内容"
            align="center"
            prop="templateContent"
          />
          <!--
          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
          >
            <template slot-scope="scope">

              <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
                v-hasPermi="['notify:template:edit']"
                >修改</el-button
              >
              <el-button
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDelete(scope.row)"
                v-hasPermi="['notify:template:remove']"
                >删除</el-button
              >

            </template>
          </el-table-column>
          -->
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
    <!-- 添加或修改消息通知对话框 -->
    <el-dialog
      :title="title"
      :visible.sync="open"
      width="500px"
      append-to-body
      :close-on-click-modal="false"
    >
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="主键" prop="id">
          <el-input
            v-model="form.id"
            placeholder="请输入主键"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="模板标题" prop="templateName">
          <el-input
            v-model="form.templateName"
            placeholder="请输入模板标题"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="模板CODE" prop="templateCode">
          <el-input
            v-model="form.templateCode"
            placeholder="请输入模板CODE"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="模板类型：1短信 2邮件 3微信" prop="templateType">
          <el-select
            v-model="form.templateType"
            placeholder="请选择模板类型：1短信 2邮件 3微信"
          >
            <el-option
              v-for="dict in dict.type.notify_type"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="模板内容">
          <editor v-model="form.templateContent" :min-height="192" />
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
  listTemplate,
  getTemplate,
  delTemplate,
  addTemplate,
  updateTemplate
} from '@/api/notify/template'

export default {
  name: 'Template',
  dicts: ['notify_type'],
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
      // 消息通知表格数据
      templateList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        templateName: undefined,
        templateCode: undefined,
        templateType: undefined,
        templateContent: undefined,
        remarks: undefined
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        id: [{ required: true, message: '主键不能为空', trigger: 'blur' }],
        templateName: [
          { required: true, message: '模板标题不能为空', trigger: 'blur' }
        ],
        templateCode: [
          { required: true, message: '模板CODE不能为空', trigger: 'blur' }
        ],
        templateType: [
          {
            required: true,
            message: '模板类型：1短信 2邮件 3微信不能为空',
            trigger: 'change'
          }
        ],
        templateContent: [
          { required: true, message: '模板内容不能为空', trigger: 'blur' }
        ],
        delFlag: [
          {
            required: true,
            message: '0 未删除 1 已删除不能为空',
            trigger: 'blur'
          }
        ],
        remarks: [{ required: true, message: '备注不能为空', trigger: 'blur' }]
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    /** 查询消息通知列表 */
    getList() {
      this.loading = true
      listTemplate(this.queryParams).then((response) => {
        this.templateList = response.rows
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
        templateName: undefined,
        templateCode: undefined,
        templateType: undefined,
        templateContent: undefined,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        delFlag: undefined,
        remarks: undefined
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
      this.title = '添加消息通知'
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true
      this.reset()
      const id = row.id || this.ids
      getTemplate(id).then((response) => {
        this.loading = false
        this.form = response.data
        this.open = true
        this.title = '修改消息通知'
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs['form'].validate((valid) => {
        if (valid) {
          this.buttonLoading = true
          if (this.form.id != null) {
            updateTemplate(this.form)
              .then((response) => {
                this.$modal.msgSuccess('修改成功')
                this.open = false
                this.getList()
              })
              .finally(() => {
                this.buttonLoading = false
              })
          } else {
            addTemplate(this.form)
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
        .confirm('是否确认删除消息通知编号为"' + ids + '"的数据项？')
        .then(() => {
          this.loading = true
          return delTemplate(ids)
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
        'notify/template/export',
        {
          ...this.queryParams
        },
        `template_${new Date().getTime()}.xlsx`
      )
    }
  }
}
</script>
