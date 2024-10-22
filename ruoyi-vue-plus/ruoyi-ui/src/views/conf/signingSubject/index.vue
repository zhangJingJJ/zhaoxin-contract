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
            <el-form-item
              label="签约主体编号"
              prop="signingSubjectCode"
              label-width="96px"
            >
              <el-input
                v-model="queryParams.signingSubjectCode"
                placeholder="请输入签约主体编号"
                clearable
                maxlength="20"
                show-word-limit
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item
              label="签约主体名称"
              prop="signingSubjectName"
              label-width="96px"
            >
              <el-input
                v-model="queryParams.signingSubjectName"
                placeholder="请输入签约主体名称"
                clearable
                maxlength="50"
                show-word-limit
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item
              label="企业经营状态"
              prop="businessStatus"
              label-width="96px"
            >
              <el-select
                v-model="queryParams.businessStatus"
                placeholder="请选择企业经营状态"
                clearable
                @change="handleQuery"
              >
                <el-option
                  v-for="dict in dict.type.BUSINESS_STATUS"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <!-- <el-col :span="6">
            <el-form-item label="统一社会信用代码" prop="uscc">
              <el-input
                v-model="queryParams.uscc"
                placeholder="请输入统一社会信用代码"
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
            <el-col :span="1.5">
              <el-button
                v-hasPermi="['conf:signingSubject:add']"
                type="primary"
                plain
                icon="el-icon-plus"
                size="mini"
                @click="handleAdd"
              >新增</el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button
                v-hasPermi="['conf:signingSubject:edit']"
                type="info"
                plain
                icon="el-icon-upload2"
                size="mini"
                @click="handleImport"
              >导入</el-button>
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
          :data="signingSubjectList"
          @selection-change="handleSelectionChange"
        >
          <el-table-column v-if="false" label="主键" align="center" prop="id" />
          <el-table-column
            v-if="true"
            label="签约主体编号"
            align="center"
            prop="signingSubjectCode"
          />
          <el-table-column
            label="签约主体名称"
            align="center"
            prop="signingSubjectName"
          />
          
          <el-table-column
            label="统一社会信用代码"
            align="center"
            prop="uscc"
            width="220"
          />
          <el-table-column
            label="经营状态"
            align="center"
            prop="businessStatus"
            width="100"
          >
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.BUSINESS_STATUS"
                :value="scope.row.businessStatus"
              />
            </template>
          </el-table-column>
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
                active-value="0"
                inactive-value="1"
                @change="handleStatusChange(scope.row)"
              />
            </template>
          </el-table-column>
          <el-table-column label="创建时间" align="center" prop="createTime" />
          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
          >
            <template slot-scope="scope">
              <el-button
                v-hasPermi="['conf:signingSubject:edit']"
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
              >修改</el-button>
              <el-button
                v-hasPermi="['conf:signingSubject:remove']"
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
    <!-- 添加或修改签约主体对话框 -->
    <el-dialog
      :title="title"
      :visible.sync="open"
      width="1000px"
      append-to-body
      :close-on-click-modal="false"
      class="Jdialog Jdialog_center"
    >
      <el-form
        ref="form"
        :model="form"
        :rules="rules"
        label-width="140px"
        label-position="right"
      >
        <div class="dialog-card-header">
          <span class="dialog-card-title">基本信息</span>
        </div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="主体名称" prop="signingSubjectName">
              <el-input
                v-model="form.signingSubjectName"
                placeholder="请输入主体名称"
                maxlength="60"
                show-word-limit
                :disabled="formDisabled"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="主体编号" prop="signingSubjectCode">
              <el-input
                v-model="form.signingSubjectCode"
                placeholder="请输入主体编号"
                maxlength="20"
                show-word-limit
              />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="统一社会信用代码" prop="uscc">
              <el-input
                v-model="form.uscc"
                placeholder="请输入统一社会信用代码"
                maxlength="18"
                minlength="18"
                show-word-limit
                :disabled="formDisabled"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="经营状态" prop="businessStatus">
              <el-select
                v-model="form.businessStatus"
                placeholder="请选择经营状态"
                style="width: 100%"
                :disabled="formDisabled"
              >
                <el-option
                  v-for="dict in dict.type.BUSINESS_STATUS"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="法人姓名" prop="legalPersonName">
              <el-input
                v-model="form.legalPersonName"
                placeholder="请输入法人姓名"
                maxlength="15"
                show-word-limit
                :disabled="formDisabled"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="法人身份证" prop="legalPersonIdCard">
              <el-input
                v-model="form.legalPersonIdCard"
                placeholder="请输入法人身份证"
                maxlength="18"
                show-word-limit
                :disabled="formDisabled"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <div class="dialog-card-header">
          <span class="dialog-card-title">详细信息</span>
        </div>
        <div>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="注册开始时间" prop="businessStartDate">
                <el-date-picker
                  v-model="form.businessStartDate"
                  clearable
                  style="width: 100%"
                  type="date"
                  value-format="yyyy-MM-dd"
                  placeholder="请选择注册开始时间"
                  :disabled="formDisabled"
                />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="注册结束时间" prop="businessEndDate">
                <el-date-picker
                  v-model="form.businessEndDate"
                  clearable
                  style="width: 70%"
                  type="date"
                  value-format="yyyy-MM-dd"
                  placeholder="请选择注册结束时间"
                  :disabled="formDisabled || form.forever == 1"
                />
                <el-checkbox
                  v-model="form.forever"
                  :true-label="1"
                  :false-label="0"
                  style="width: 30%; padding-left: 10px"
                  :disabled="formDisabled"
                  @change="changeForever"
                >长期</el-checkbox>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="注册资本" prop="registeredCapital">
                <el-input
                  v-model="form.registeredCapital"
                  placeholder="请输入注册资本"
                  maxlength="20"
                  show-word-limit
                  :disabled="formDisabled"
                />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="公司电话" prop="tel">
                <el-input
                  v-model="form.tel"
                  placeholder="请输入公司电话"
                  maxlength="20"
                  show-word-limit
                  :disabled="formDisabled"
                />
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="公司传真" prop="fax">
                <el-input
                  v-model="form.fax"
                  placeholder="请输入公司传真"
                  maxlength="30"
                  show-word-limit
                  :disabled="formDisabled"
                />
              </el-form-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="24">
              <el-form-item label="详细地址" prop="address">
                <el-input
                  v-model="form.address"
                  placeholder="请输入详细地址"
                  maxlength="200"
                  show-word-limit
                  :disabled="formDisabled"
                />
              </el-form-item>
            </el-col>
          </el-row>
        </div>
        <el-divider />
        <div class="dialog-card-header">
          <span class="dialog-card-title">财务信息</span>
        </div>
        <el-card
          v-for="(bank, index) in form.bankJsonArray"
          :key="bank.key"
          class="dialog-card"
        >
          <div slot="header" class="clearfix">
            <span>{{ "财务信息" + (index + 1) }}</span>
            <span
              v-if="viewShow"
              class="el-icon-delete-solid"
              style="float: right"
              @click="removeBank(bank)"
            />
          </div>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item
                label="开户行"
                :prop="'bankJsonArray.' + index + '.bankName'"
                :rules="{
                  required: true,
                  message: '开户行不能为空',
                  trigger: 'blur',
                }"
                label-width="88px"
              >
                <el-input
                  v-model="bank.bankName"
                  placeholder="请输入开户行"
                  maxlength="100"
                  show-word-limit
                  :disabled="formDisabled"
                />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item
                label="银行帐号"
                :prop="'bankJsonArray.' + index + '.cardNo'"
                :rules="[
                  {
                    required: true,
                    message: '银行帐号不能为空',
                    trigger: 'blur',
                  },
                  {
                    pattern: /^[1-9]\d*$/,
                    message: '请输入合法的银行卡号',
                    trigger: 'blur',
                  },
                ]"
                label-width="88px"
              >
                <el-input
                  v-model="bank.cardNo"
                  placeholder="请输入银行帐号"
                  maxlength="24"
                  show-word-limit
                  :disabled="formDisabled"
                />
              </el-form-item>
            </el-col>
          </el-row>
        </el-card>
        <el-button
          v-if="viewShow"
          :disabled="formDisabled"
          @click="addBank"
        ><span class="el-icon-plus" /> 添加财务信息</el-button>
        <el-divider />
        <div class="dialog-card-header">
          <span class="dialog-card-title">联系人</span>
        </div>
        <el-card
          v-for="(contact, index) in form.contactsArray"
          :key="contact.key"
          class="dialog-card"
        >
          <div slot="header" class="clearfix">
            <span>{{ "联系人" + (index + 1) }}</span>
            <span
              v-if="viewShow"
              class="el-icon-delete-solid"
              style="float: right"
              @click="removeContacts(contact)"
            />
          </div>
          <el-row :gutter="20">
            <el-col :span="8">
              <el-form-item
                label="姓名"
                :prop="'contactsArray.' + index + '.name'"
                :rules="{
                  required: true,
                  message: '姓名不能为空',
                  trigger: 'blur',
                }"
                label-width="88px"
              >
                <el-input
                  v-model="contact.name"
                  placeholder="请输入姓名"
                  maxlength="15"
                  show-word-limit
                  :disabled="formDisabled"
                />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item
                label="联系方式"
                :prop="'contactsArray.' + index + '.tel'"
                :rules="[
                  {
                    required: true,
                    message: '联系方式不能为空',
                    trigger: 'blur',
                  },
                ]"
                label-width="88px"
              >
                <el-input
                  v-model="contact.tel"
                  placeholder="请输入联系方式"
                  maxlength="15"
                  show-word-limit
                  :disabled="formDisabled"
                />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item
                label="邮箱"
                :prop="'contactsArray.' + index + '.email'"
                :rules="[
                  {
                    type: 'email',
                    message: '请输入正确的邮箱地址',
                    trigger: ['blur', 'change'],
                  },
                ]"
                label-width="88px"
              >
                <el-input
                  v-model="contact.email"
                  placeholder="请输入邮箱"
                  maxlength="30"
                  show-word-limit
                  :disabled="formDisabled"
                />
              </el-form-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="24">
              <el-form-item
                label="备注"
                :prop="'contactsArray.' + index + '.remarks'"
                label-width="88px"
              >
                <el-input
                  v-model="contact.remarks"
                  type="textarea"
                  placeholder="请输入备注"
                  maxlength="200"
                  show-word-limit
                  :disabled="formDisabled"
                />
              </el-form-item>
            </el-col>
          </el-row>
        </el-card>
        <el-button
          v-if="viewShow"
          :disabled="formDisabled"
          @click="addContacts"
        ><span class="el-icon-plus" /> 添加联系人</el-button>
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
    <uploadTemplate ref="uploadTemplate" @close="getList"/>
  </div>
</template>

<script>
import {
  listSigningSubject,
  getSigningSubject,
  delSigningSubject,
  addSigningSubject,
  updateSigningSubject,
  changeStatus
} from '@/api/conf/signingSubject'
import uploadTemplate from  "./upload.vue"

export default {
  dicts: ['BUSINESS_STATUS'],
  components: {
    uploadTemplate
  },
  data() {
    return {
      // 按钮loading
      buttonLoading: false,
      viewShow: true,
      // 表单禁用
      formDisabled: false,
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
      // 签约主体表格数据
      signingSubjectList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        signingSubjectCode: undefined,
        signingSubjectName: undefined,
        businessStatus: undefined,
        uscc: undefined,
        remarks: undefined
      },
      // 表单参数
      form: {
        bankJsonArray: [],
        contactsArray: [],
        forever: 0
      },
      // 表单校验
      rules: {
        id: [{ required: true, message: '主键不能为空', trigger: 'blur' }],
        signingSubjectCode: [
          { required: true, message: '主体编号不能为空', trigger: 'blur' }
        ],
        signingSubjectName: [
          { required: true, message: '主体名称不能为空', trigger: 'blur' }
        ],
        businessStatus: [
          { required: true, message: '企业经营状态不能为空', trigger: 'blur' }
        ],
        uscc: [
          {
            required: true,
            message: '统一社会信用代码不能为空',
            trigger: 'blur'
          },
          {
            min: 18,
            max: 18,
            message: '统一社会信用代码长度为18位',
            trigger: 'blur'
          },
          {
            pattern: /[0-9A-HJ-NPQRTUWXY]{2}\d{6}[0-9A-HJ-NPQRTUWXY]{10}/,
            message: '请输入正确的统一社会信用代码',
            trigger: 'blur'
          }
        ],
        legalPersonIdCard: [
          {
            pattern: /(^\d{15}$)|(^\d{18}$)|(^\d{17}(\d|X|x)$)/,
            message: '请输入正确的身份证号',
            trigger: 'blur'
          }
        ],
        fax: [
          {
            pattern: /^(([0\+]\d{2,3}-)?(0\d{2,3})-)(\d{7,8})(-(\d{3,}))?$/,
            message: '请输入正确的传真号',
            trigger: 'blur'
          }
        ],
        tel: [
          {
            pattern:
              /(^[0-9]{3,4}\-[0-9]{3,8}$)|(^[0-9]{3,8}$)|(^\([0-9]{3,4}\)[0-9]{3,8}$)|(^0{0,1}13[0-9]{9}$)/,
            message: '请输入正确的电话号',
            trigger: 'blur'
          }
        ]
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    /** 查询签约主体列表 */
    getList() {
      this.loading = true
      listSigningSubject(this.queryParams).then((response) => {
        this.signingSubjectList = response.rows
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
        signingSubjectCode: undefined,
        signingSubjectName: undefined,
        businessStatus: undefined,
        uscc: undefined,
        version: undefined,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        delFlag: undefined,
        remarks: undefined,
        tenantId: undefined,
        bankJsonArray: [],
        contactsArray: [],
        forever: 0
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
      this.title = '添加签约主体'
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true
      this.reset()
      const id = row.id || this.ids
      getSigningSubject(id).then((response) => {
        response.data.bankJsonArray = JSON.parse(response.data.bankJson)
        response.data.bankJsonArray =
          response.data.bankJsonArray == null
            ? []
            : response.data.bankJsonArray

        response.data.contactsArray = JSON.parse(response.data.contacts)
        response.data.contactsArray =
          response.data.contactsArray == null
            ? []
            : response.data.contactsArray
        this.loading = false
        this.form = response.data
        this.open = true
        this.title = '修改签约主体'
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs['form'].validate((valid) => {
        if (valid) {
          //   if(!this.form.businessEndDate && !this.form.forever ){
          //     this.$message.error('注册结束时间必须选')
          //     return ;
          //   }
          this.buttonLoading = true
          this.form.contacts = JSON.stringify(this.form.contactsArray)
          this.form.bankJson = JSON.stringify(this.form.bankJsonArray)

          // //最少有一个联系人信息
          // if (this.form.contactsArray.length == 0) {
          //     this.$modal.msgError("请最少输入一条联系人信息");
          //     this.buttonLoading = false;
          //     return;
          //   }
          if (this.form.id != null) {
            updateSigningSubject(this.form)
              .then((response) => {
                this.$modal.msgSuccess('修改成功')
                this.open = false
                this.getList()
              })
              .finally(() => {
                this.buttonLoading = false
              })
          } else {
            addSigningSubject(this.form)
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
        .confirm('是否确认删除签约主体编号为"' + ids + '"的数据项？')
        .then(() => {
          this.loading = true
          return delSigningSubject(ids)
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
        'demo/signingSubject/export',
        {
          ...this.queryParams
        },
        `signingSubject_${new Date().getTime()}.xlsx`
      )
    },
    // 用户状态修改
    handleStatusChange(row) {
      const text = row.status === '0' ? '可用' : '不可用'
      this.$modal
        .confirm(
          '确认要将名称"' +
            row.signingSubjectName +
            '"的可用状态更改为"' +
            text +
            '"吗？'
        )
        .then(function() {
          return changeStatus(row.id, row.status)
        })
        .then(() => {
          this.$modal.msgSuccess(text + '成功')
        })
        .catch(function() {
          row.status = row.status === '0' ? '1' : '0'
        })
    },
    changeForever(value) {
      if (value === 1) {
        this.form.businessEndDate = ''
      }
    },
    /** 表单新增银行信息 */
    addBank() {
      this.form.bankJsonArray.push({
        bankName: '',
        cardNo: ''
      })
    },
    /** 表单删除联系人操作 */
    removeBank(item) {
      var index = this.form.bankJsonArray.indexOf(item)
      if (index !== -1) {
        this.form.bankJsonArray.splice(index, 1)
      }
    },
    /** 表单新增联系人操作 */
    addContacts() {
      this.form.contactsArray.push({
        key: Date.now(),
        name: '',
        tel: '',
        email: '',
        remarks: ''
      })
    },
    /** 表单删除联系人操作 */
    removeContacts(item) {
      var index = this.form.contactsArray.indexOf(item)
      if (index !== -1) {
        this.form.contactsArray.splice(index, 1)
      }
    },
    handleImport(){ 
      this.$refs.uploadTemplate.init();
    }
  }
}
</script>
<style lang="scss" scoped>
.dialog-card {
  margin-bottom: 10px;
  .clearfix:before,
  .clearfix:after {
    display: table;
    content: "";
  }
  .clearfix:after {
    clear: both;
  }
}
.dialog-card-header {
  padding-bottom: 30px;
}
.dialog-card-title {
  display: inline-block;
  padding: 0 10px;
  font-size: 16px;
  border-left: 2px solid #1890ff;
}
</style>
