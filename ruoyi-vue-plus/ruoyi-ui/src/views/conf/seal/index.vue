<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form v-show="showSearch" ref="queryForm" :model="queryParams" size="small" :inline="true" label-width="68px">
          <el-col :span="6">
            <el-form-item label="印章名称" prop="sealName">
              <el-input
                v-model="queryParams.sealName"
                placeholder="请输入印章名称"
                clearable
                maxlength="100"
                show-word-limit
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="公司名称" prop="signingSubjectName" label-width="96px">
              <el-input
                v-model="queryParams.signingSubjectName"
                placeholder="请输入公司名称"
                clearable
                maxlength="100"
                show-word-limit
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="印章类型" prop="sealType">
              <el-select v-model="queryParams.sealType" placeholder="请选择印章类型" clearable @change="handleQuery">
                <el-option
                  v-for="dict in dict.type.SEAL_TYPE"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <!--
          <el-col :span="6">
            <el-form-item label="印章形态" prop="sealForm">
              <el-select v-model="queryParams.sealForm" placeholder="请选择印章类型" clearable>
                <el-option
                  v-for="dict in dict.type.SEAL_FORM"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          -->
          <el-col :span="6">
            <el-form-item label="印章状态" prop="sealStatus">
              <el-select v-model="queryParams.sealStatus" placeholder="请选择印章状态" clearable @change="handleQuery">
                <el-option
                  v-for="dict in dict.type.USE_STATUS"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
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
                v-hasPermi="['conf:seal:add']"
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

        <JTable v-loading="loading" :has-c="false" :has-n-o="true" :data="sealList" @selection-change="handleSelectionChange">
          <el-table-column v-if="false" label="主键" align="center" prop="id" />
          <el-table-column label="印章名称" align="center" prop="sealName" />
          <el-table-column label="所属主体" align="center" prop="signingSubjectName" />
          <!--
          <el-table-column label="印章形态" align="center" prop="sealForm" v-if="true">
            <template slot-scope="scope">
              <dict-tag :options="dict.type.SEAL_FORM" :value="scope.row.sealForm"/>
            </template>
          </el-table-column>
          -->
          <el-table-column label="印章类型" align="center" prop="sealType">
            <template slot-scope="scope">
              <dict-tag :options="dict.type.SEAL_TYPE" :value="scope.row.sealType" />
            </template>
          </el-table-column>
          <el-table-column label="保管部门" align="center" prop="custodyDepartmentName" />
          <el-table-column label="盖章人" align="center" prop="stampedByName" />
          <el-table-column label="印章状态" align="center" prop="sealStatus">
            <template slot-scope="scope">
              <el-switch
                v-model="scope.row.sealStatus"
                active-value="0"
                inactive-value="1"
                @change="handleStatusChange(scope.row)"
              />
            </template>
          </el-table-column>
          <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
            <template slot-scope="scope">
              <el-button
                v-hasPermi="['conf:seal:edit']"
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
              >修改</el-button>
              <el-button
                v-hasPermi="['conf:seal:remove']"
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
    <!-- 添加或修改合同印章对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="600px" append-to-body :close-on-click-modal="false">
      <el-form ref="form" :model="form" :rules="rules" label-width="150px">
        <!--
        <el-form-item label="印章形态" prop="sealForm">
          <el-radio-group v-model="form.sealForm">
            <el-radio
              v-for="dict in dict.type.SEAL_FORM"
              :key="dict.value"
              :label="dict.value"
            >{{dict.label}}</el-radio>
          </el-radio-group>
        </el-form-item>
        -->
        <el-form-item label="公司名称" prop="signingSubjectName">
          <el-select v-model="form.signingSubjectName" placeholder="请选择公司名称" filterable :disabled="form.id>0" @change="signingSubjectChange">
            <el-option
              v-for="(item,index) in signingSubject"
              :key="index"
              :label="item.signingSubjectName"
              :value="item.id"
              :disabled="item.disabled"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="印章类型" prop="sealType">
          <el-select v-model="form.sealType" placeholder="请选择印章类型" :disabled="form.id>0" @change="sealTypeChange">
            <el-option
              v-for="dict in dict.type.SEAL_TYPE"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="印章名称" prop="sealName">
          <el-input v-model="form.sealName" placeholder="请输入印章名称" show-word-limit disabled />
        </el-form-item>
        <el-form-item v-if="false" label="盖章人id" prop="stampedById">
          <el-input v-model="form.stampedById" placeholder="请输入盖章人id" show-word-limit />
        </el-form-item>
        <el-form-item v-if="false" label="盖章人名称" prop="stampedByName">
          <el-input v-model="form.stampedByName" placeholder="请输入盖章人名称" show-word-limit />
        </el-form-item>
        <el-form-item label="盖章人" prop="stampedByNameArray">
          <el-cascader
            ref="cascaderItem"
            v-model="form.stampedByNameArray"
            :options="deptPersonOptions"
            :props="defaultProps"
            :filterable="true"
            :show-all-levels="false"
            placeholder="请选择盖章人"
            @change="handleChange"
          />
        </el-form-item>
        <el-form-item v-if="false" label="保管部门id" prop="custodyDepartmentId" disabled>
          <el-input v-model="form.custodyDepartmentId" placeholder="请输入保管部门id" show-word-limit disabled />
        </el-form-item>
        <el-form-item v-if="false" label="保管部门名称" prop="custodyDepartmentName">
          <el-input v-model="form.custodyDepartmentName" placeholder="请输入保管部门名称" show-word-limit disabled />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listSeal, getSeal, delSeal, addSeal, updateSeal, listSigningSubject, deptTreeSelect, changeStatus } from '@/api/conf/seal'

export default {
  dicts: ['SEAL_TYPE', 'SEAL_FORM', 'USE_STATUS'],
  data() {
    return {
      parentId: [],
      defaultProps: {
        value: 'id',
        label: 'name',
        disabled: 'disabled'
      },
      seal_name: '',
      signing_subject_name: '',
      selectedUser: [],
      // 部门树
      deptPersonOptions: undefined,
      // 签约主体
      signingSubject: undefined,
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
      // 合同印章表格数据
      sealList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        sealForm: undefined,
        signingSubjectId: undefined,
        signingSubjectName: undefined,
        sealType: undefined,
        sealName: undefined,
        stampedById: undefined,
        stampedByName: undefined,
        custodyDepartmentId: undefined,
        custodyDepartmentName: undefined,
        sealStatus: undefined,
        remarks: undefined,
        tenantId: undefined
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        id: [
          { required: true, message: '主键不能为空', trigger: 'blur' }
        ],
        sealForm: [
          { required: true, message: '印章形态不能为空', trigger: 'blur' }
        ],
        signingSubjectName: [
          { required: true, message: '公司名称不能为空', trigger: 'blur' }
        ],
        sealType: [
          { required: true, message: '印章类型不能为空', trigger: 'change' }
        ],
        sealName: [
          { required: true, message: '印章名称不能为空', trigger: 'blur' }
        ],
        stampedById: [
          { required: true, message: '盖章人id不能为空', trigger: 'blur' }
        ],
        stampedByName: [
          { required: true, message: '盖章人名称不能为空', trigger: 'blur' }
        ],
        stampedByNameArray: [
          { required: true, message: '盖章人名称不能为空', trigger: 'blur' }
        ],
        custodyDepartmentId: [
          { required: true, message: '保管部门id不能为空', trigger: 'blur' }
        ],
        custodyDepartmentName: [
          { required: true, message: '保管部门名称不能为空', trigger: 'blur' }
        ],
        sealStatus: [
          { required: true, message: '印章状态不能为空', trigger: 'blur' }
        ]
      }
    }
  },
  created() {
    this.getList()
    this.getSelect()
  },
  methods: {
    /** 更换签约主体动态赋值 */
    signingSubjectChange(value) {
      //console.log(value)
      let obj = {}
      obj = this.signingSubject.find((item) => {
        return item.id === value
      })
      this.form.signingSubjectId = value
      this.signing_subject_name = obj.signingSubjectName
      this.form.sealName = this.signing_subject_name + '-' + this.seal_name
      this.form.signingSubjectName = obj.signingSubjectName
    },
    sealTypeChange(value) {
      let obj = {}
      obj = this.dict.type.SEAL_TYPE.find((item) => {
        return item.value === value
      })
      this.seal_name = obj.label
      this.form.sealName = this.signing_subject_name + '-' + this.seal_name
      this.form.sealType = value
    },
    handleChange(value) {
      if (value == undefined) return
      const userId = value[value.length - 1]
      const deptId = value[value.length - 2]
      this.form.stampedById = userId
      this.form.custodyDepartmentId = deptId
      const pathLabels = this.$refs['cascaderItem'].getCheckedNodes()[0].pathLabels
      this.form.custodyDepartmentName = pathLabels[pathLabels.length - 2]
      this.form.stampedByName = pathLabels[pathLabels.length - 1]
      // this.form.stampedByName= pathLabels[pathLabels.length-1];
    },
    /** 查询部门下拉树结构 */
    getTreeselect() {
      deptTreeSelect().then(response => {
        this.deptPersonOptions = response.data
      })
    },
    /** 查询合作主体 */
    getSelect() {
      listSigningSubject().then(response => {
        this.signingSubject = response.data
      })
    },
    /** 查询合同印章列表 */
    getList() {
      this.loading = true
      listSeal(this.queryParams).then(response => {
        this.sealList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
      this.seal_name = ''
      this.signing_subject_name = ''
    },
    // 表单重置
    reset() {
      this.form = {
        id: undefined,
        sealForm: undefined,
        signingSubjectId: undefined,
        signingSubjectName: undefined,
        sealType: undefined,
        sealName: undefined,
        stampedById: undefined,
        stampedByName: undefined,
        custodyDepartmentId: undefined,
        custodyDepartmentName: undefined,
        sealStatus: '0',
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
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.getSelect()
      this.getTreeselect()
      this.open = true
      this.title = '添加印章'
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true
      this.reset()
      this.getTreeselect()
      const id = row.id || this.ids
      getSeal(id).then(response => {
        this.loading = false
        this.form = response.data
        this.open = true
        this.title = '修改印章'
        this.signing_subject_name = this.form.signingSubjectName
        let obj = {}
        obj = this.dict.type.SEAL_TYPE.find((item) => {
          return item.value === this.form.sealType
        })
        this.seal_name = obj.label
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs['form'].validate(valid => {
        if (valid) {
          this.buttonLoading = true
          if (this.form.id != null) {
            updateSeal(this.form).then(response => {
              this.$modal.msgSuccess('修改成功')
              this.open = false
              this.getList()
            }).finally(() => {
              this.buttonLoading = false
            })
          } else {
            addSeal(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除印章名称为"' + row.sealName + '"的数据项？').then(() => {
        this.loading = true
        return delSeal(ids)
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
      this.download('demo/seal/export', {
        ...this.queryParams
      }, `seal_${new Date().getTime()}.xlsx`)
    },
    /** 修改印章可用状态 */
    handleStatusChange(row) {
      const text = row.sealStatus === '0' ? '可用' : '不可用'
      this.$modal.confirm('确认要将"' + row.sealName + '"的印章状态更改为"' + text + '"吗？').then(function() {
        return changeStatus(row.id, row.sealStatus)
      }).then(() => {
        this.$modal.msgSuccess(text + '成功')
      }).catch(function() {
        row.status = row.status === '0' ? '1' : '0'
      })
    }
  }
}
</script>
