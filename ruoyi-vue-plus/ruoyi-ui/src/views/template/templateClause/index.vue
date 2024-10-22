<template>
  <div class="Jcommon-layout">
    <div v-if="!showClauseType" class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form v-show="showSearch" ref="queryForm" :model="queryParams" size="small" :inline="true" label-width="68px">
          <el-col :span="6">
            <el-form-item label="条款名称" prop="clauseName">
              <el-input
                v-model="queryParams.clauseName"
                placeholder="请输入条款名称"
                clearable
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
                @change="handleQuery"
              >
                <el-option
                  v-for="dict in allClauseType"
                  :key="dict.id"
                  :label="dict.clauseTypeName"
                  :value="dict.id"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合同类型" prop="contractType">
              <el-cascader
                v-model="queryParams.contractType"
                popper-class="popper"
                :options="contractType"
                :props="{
                  children: 'children',
                  label: 'name',
                  value: 'id',
                  checkStrictly: false,
                }"
                clearable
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
        <div class="Jcommon-head">
          <el-row :gutter="10" class="mb8" style="width:100%;">
            <el-col :span="1.5">
              <el-button
                v-hasPermi="['template:templateClauseType:add']"
                type="primary"
                plain
                icon="el-icon-edit-outline"
                size="mini"
                @click="handleTypeAdd"
              >条款类型管理</el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button
                v-hasPermi="['template:templateClause:add']"
                type="primary"
                plain
                icon="el-icon-plus"
                size="mini"
                @click="handleAdd"
              >新增</el-button>
            </el-col>

            <right-toolbar :show-search.sync="showSearch" @queryTable="getList" />
          </el-row>
        </div>

        <JTable v-loading="loading" :has-c="false" :has-n-o="false" :data="templateClauseList" @selection-change="handleSelectionChange">
          <el-table-column label="序号" align="center" type="index" />
          <el-table-column label="条款名称" align="center" show-overflow-tooltip prop="clauseName" />
          <el-table-column label="条款编号" align="center" :width="190" prop="clauseCode" />
          <el-table-column label="条款类型" align="center" prop="claustTypeName" />
          <el-table-column label="适用合同类型" align="center" show-overflow-tooltip prop="contractTypeNameArray" />
          <el-table-column label="使用说明" align="center" show-overflow-tooltip prop="remarks" />
          <el-table-column label="创建人" align="center" prop="createByName" />
          <el-table-column
            label="创建时间"
            align="center"
            prop="createTime"
            width="170"
          />
          <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
            <template slot-scope="scope">
              <el-button
                v-hasPermi="['template:templateClause:edit']"
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
              >修改</el-button>
              <el-button
                v-hasPermi="['template:templateClause:remove']"
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDelete(scope.row)"
              >删除</el-button>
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
    <!-- 添加或修改模板条款库对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="1000px" append-to-body :close-on-click-modal="false" class="Jdialog Jdialog_center">
      <el-form ref="form" :model="form" :rules="rules" label-width="110px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="条款编号" prop="clauseCode">
              <el-input v-model="form.clauseCode" readonly placeholder="请输入条款编号" maxlength="100" show-word-limit />
            </el-form-item>
            <el-form-item label="适用合同类型" prop="contractTypeArray">
              <el-cascader
                v-model="form.contractTypeArray"
                popper-class="popper"
                :options="contractType"
                :props="{
                  children: 'children',
                  label: 'name',
                  value: 'id',
                  checkStrictly: false,
                  multiple: true,
                }"
                style="width:100%"
                clearable
              />
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="条款名称" prop="clauseName">
              <el-input v-model="form.clauseName" placeholder="请输入条款名称" maxlength="100" show-word-limit />
            </el-form-item>

            <el-form-item label="条款类型" prop="claustTypeId">
              <el-select
                v-model="form.claustTypeId"
                placeholder="请选择条款类型"
                clearable
                @keyup.enter.native="handleQuery"
              >
                <el-option
                  v-for="dict in allClauseType"
                  :key="dict.id"
                  :label="dict.clauseTypeName"
                  :value="dict.id"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item label="使用说明">
              <el-input
                v-model="form.remarks"
                type="textarea"
                :rows="2"
                placeholder="请输入内容"
                maxlength="200"
                show-word-limit
              />
            </el-form-item>

          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item label-width="10" prop="clauseContent" label="条款内容">
              <div>
                <div style="color: #999;">说明：使用 下划线 <span style="color: red">_</span> 来占位需要填写的部分,若需要输入占位长一些就多输入几个<span style="color: red">_</span>，例如 金额 <span style="color: red">___</span> </div>
                <ZnClauseEditor v-model="form.clauseContent" style="" />
              </div>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 添加条款类型对话框 -->
    <el-dialog :title="typeTitle" :visible.sync="typeOpen" width="800px" append-to-body :close-on-click-modal="false" class="Jdialog Jdialog_center">
      <el-form ref="typeForm" :model="typeForm" :rules="typeRules" label-width="110px" style="height:200px;">
        <el-col :span="12">
          <el-form-item label="条款类型编号" prop="clauseTypeCode">
            <el-input v-model="typeForm.clauseTypeCode" placeholder="请输入条款编号" maxlength="20" show-word-limit />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="条款类型名称" prop="clauseTypeName">
            <el-input v-model="typeForm.clauseTypeName" placeholder="请输入条款名称" maxlength="20" show-word-limit />
          </el-form-item>
        </el-col>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button :loading="buttonLoading" type="primary" @click="submitTypeForm">确 定</el-button>
        <el-button @click="cancelType">取 消</el-button>
      </div>
    </el-dialog>
    <templateClauseType v-if="showClauseType" @refresh="getAllClauseType()" />
  </div>
</template>

<script>
import Treeselect from '@riophae/vue-treeselect'
import '@riophae/vue-treeselect/dist/vue-treeselect.css'
import { getContractType } from '@/api/conf/contractType'
import { getBillCode } from '@/api/conf/billRule'
import templateClauseType from '../templateClauseType/index'
import ZnClauseEditor from '@/components/ZnClauseEditor/index.vue'
import {
  listTemplateClause,
  getTemplateClause,
  delTemplateClause,
  addTemplateClause,
  updateTemplateClause,
  addTemplateClauseType, getAllClauseType
} from '@/api/template/templateClause'
export default {
  name: 'TemplateClause',
  components: { templateClauseType, ZnClauseEditor },
  data() {
    return {
      showClauseType: false,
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
      // 模板条款库表格数据
      templateClauseList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 条款类型弹出层
      typeOpen: false,
      // 条款类型弹出层标题
      typeTitle: '',
      // 合同类型下拉框
      contractType: [],
      // 条款类型下拉框数据
      allClauseType: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        clauseName: undefined,
        contractType: undefined,
        claustTypeId: undefined
      },
      // 表单参数
      form: {},
      // 条款类型form
      typeForm: {},
      // 表单校验
      rules: {
        id: [
          { required: true, message: '主键不能为空', trigger: 'blur' }
        ],
        clauseName: [
          { required: true, message: '条款名称不能为空', trigger: 'blur' }
        ],
        clauseCode: [
          { required: true, message: '条款编号不能为空', trigger: 'blur' }
        ],
        contractTypeArray: [
          { required: true, message: '合同类型不能为空', trigger: 'change' }
        ],
        claustTypeId: [
          { required: true, message: '条款类型不能为空', trigger: 'change' }
        ],

        clauseContent: [
          { required: true, message: '条款内容必填', trigger: 'change' }
        ]
        // remarks: [
        //   { required: true, message: "使用说明不能为空", trigger: "blur" }
        // ],
      },
      typeRules: {
        clauseTypeName: [
          { required: true, message: '条款类型名称不能为空', trigger: 'blur' }
        ],
        clauseTypeCode: [
          { required: true, message: '条款类型编号不能为空', trigger: 'blur' }
        ]
      }
    }
  },
  created() {
    this.getList()
    this.getContractType()
    this.getAllClauseType()
  },
  methods: {
    /** 查询模板条款库列表 */
    getList() {
      this.loading = true

      const realParams = {
        pageNum: 1,
        pageSize: 10,
        clauseName: undefined,
        contractType: undefined,
        claustTypeId: undefined
      }
      realParams.pageNum = this.queryParams.pageNum
      realParams.pageSize = this.queryParams.pageSize
      realParams.clauseName = this.queryParams.clauseName
      realParams.claustTypeId = this.queryParams.claustTypeId
      if (this.queryParams.contractType != null && this.queryParams.contractType.length > 0) {
        realParams.contractType = this.queryParams.contractType[this.queryParams.contractType.length - 1]
      }

      listTemplateClause(realParams).then(response => {
        this.templateClauseList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    // 合同类型下拉框
    getContractType() {
      getContractType().then((response) => {
        this.contractType = response.data
      })
    },

    /** 生成条款编号 */
    getClauseCodeBySys() {
      const code = 'TEMPLATE_TERM_CODE_RULE'
      const queryCodeParams = {}
      // 流程编号
      queryCodeParams.flowCode = '1'
      // 合同类型编号
      queryCodeParams.contractTypeCode = '1'
      getBillCode(code, queryCodeParams).then(response => {
        const name = response.data
        this.form.clauseCode = name
      })
    },

    /** 条款类型下拉框 */
    getAllClauseType() {
      this.showClauseType = false
      getAllClauseType().then(response => {
        const allClauseType = response.data
        this.allClauseType = allClauseType
      })
    },

    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 条款类型表单取消按钮
    cancelType() {
      this.typeOpen = false
      this.resetType()
    },
    // 表单重置
    reset() {
      this.form = {
        id: undefined,
        clauseName: undefined,
        clauseCode: undefined,
        contractType: undefined,
        claustTypeId: undefined,
        clauseContent: undefined,
        sourceType: undefined,
        sourceTemplateId: undefined,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        delFlag: undefined,
        remarks: undefined,
        tenantId: undefined,
        sourceFileId: undefined
      }
      this.resetForm('form')
    },
    // 条款类型表单重置
    resetType() {
      this.typeForm = {
        clauseTypeName: undefined,
        clauseTypeCode: undefined
      }
      this.resetForm('typeForm')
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
      this.title = '添加模板条款库'
      this.getClauseCodeBySys()
    },
    /** 新增条款类型按钮*/
    handleTypeAdd() {
      // 跳转到合同类型管理界面
      this.showClauseType = true
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true
      this.reset()
      const id = row.id || this.ids
      getTemplateClause(id).then(response => {
        this.loading = false
        response.data.contractTypeArray = JSON.parse(
          response.data.contractType
        )
        this.form = response.data
        this.open = true
        this.title = '修改模板条款库'
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs['form'].validate(valid => {
        if (valid) {
          this.buttonLoading = true
          this.form.contractType = JSON.stringify(this.form.contractTypeArray)
          if (this.form.id != null) {
            updateTemplateClause(this.form).then(response => {
              this.$modal.msgSuccess('修改成功')
              this.open = false
              this.getList()
            }).finally(() => {
              this.buttonLoading = false
            })
          } else {
            addTemplateClause(this.form).then(response => {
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
    /** 条款类型提交按钮 */
    submitTypeForm() {
      this.$refs['typeForm'].validate(valid => {
        if (valid) {
          this.buttonLoading = true
          addTemplateClauseType(this.typeForm).then(response => {
            this.$modal.msgSuccess('条款类型新增成功')
            this.typeOpen = false
            this.getAllClauseType()
          }).finally(() => {
            this.buttonLoading = false
          })
        }
      })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids
      this.$modal.confirm('是否确认删除模板条款库编号为"' + ids + '"的数据项？').then(() => {
        this.loading = true
        return delTemplateClause(ids)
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
      this.download('template/templateClause/export', {
        ...this.queryParams
      }, `templateClause_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
