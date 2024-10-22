<template>
  <transition name="el-zoom-in-center">
    <div>
      <div v-show="step == 1" class="Jpreview-main flow-form-main nohead">
        <div class="btns">
          <template>
            <el-button
              type="primary"
              :disabled="isSubmit"
              size="small"
              @click="submitForm()"
            >提交审批</el-button>
            <el-button
              type="primary"
              :disabled="isSubmit"
              size="small"
              @click="browserSave()"
            >临时保存</el-button>
          </template>
          <el-button size="small" @click="goBack()">返 回</el-button>
        </div>
        <el-tabs v-model="activeTab" class="Jel_tabs" style="padding: 0 10px">
          <el-tab-pane :label="tabTitle">
            <div class="flow-form">
              <el-form
                ref="form"
                v-loading="pageLoading"
                :model="form"
                :rules="rules"
                label-width="0"
                label-position="left"
                size="small"
              >
                <h3>合同文件:</h3>
                <el-row>
                  <el-col :span="12">
                    <el-form-item label="合同正文及附件" label-width="200">
                      <el-table :data="contractInfo.fileGroupJson">
                        <el-table-column
                          prop="name"
                          label="文件名"
                          width="250"
                          align="left"
                        />
                        <el-table-column
                          label="文件类型"
                          width="120"
                          align="center"
                        >
                          <template slot-scope="scope">
                            <el-tag
                              v-if="scope.row.type == 0"
                              size="mini"
                            >正文</el-tag>
                            <el-tag
                              v-if="scope.row.type == 1"
                              size="mini"
                              type="success"
                            >附件</el-tag>
                          </template>
                        </el-table-column>
                        <el-table-column
                          label="是否协同"
                          width="120"
                          align="center"
                        >
                          <template slot-scope="scope">
                            <span
                              v-if="contractInfo.coordinationStatus != '0'"
                              class="text-success"
                            >已协同</span>
                            <span
                              v-if="contractInfo.coordinationStatus == '0'"
                              class="text-danger"
                            >未协同</span>
                          </template>
                        </el-table-column>
                      </el-table>
                    </el-form-item>
                  </el-col>
                  <el-col v-show="contractInfo.contractStock != '1'" :span="12">
                    <el-form-item label="审批附件" label-width="200">
                      <FileUploadContract
                        v-model="form.uploadFileArray"
                        upload-module="contract"
                        :limit="10"
                        :file-type="fileType"
                        :file-size="70"
                        style="width: 100%"
                      />
                    </el-form-item>
                  </el-col>
                </el-row>

                <h3>关联合同:</h3>
                <div class="applyForm">
                  <table
                    style="width: 100%; table-layout: fixed"
                    cellspacing="0"
                  >
                    <tr>
                      <td class="tdLabel" style="width：15%">关联合同</td>
                      <td style="width: 35%">
                        <el-form-item label="合同名" prop="relatedContractId">
                          <el-input
                            v-model="form.relatedContractName"
                            placeholder="请选择关联合同"
                            :readonly="true"
                            show-word-limit
                          >
                            <el-button
                              slot="append"
                              type="primary"
                              icon="el-icon-search"
                              @click="selectContractDialogShow"
                            />
                          </el-input>
                        </el-form-item>
                      </td>
                      <td style="width：15%" />
                      <td style="width: 35%" />
                    </tr>
                  </table>
                </div>

                <h3>基本信息:</h3>
                <div class="applyForm">
                  <merchant ref="merchant" />
                  <table style="width: 100%" cellspacing="0">
                    <!-- <tr>
                      <td class="tdLabel" style="width：15%">
                        <span style="color: #ff6060">*</span>&nbsp;签约主体
                      </td>
                      <td style="width: 35%">
                        <el-form-item label="签约主体" prop="subjectsArray">
                          <el-select
                            v-model="form.subjectsArray"
                            multiple
                            filterable
                            remote
                            reserve-keyword
                            placeholder="请输入关键词"
                            :remote-method="searchSubjects"
                            :loading="subjectsLoading"
                            style="width: 100%"
                          >
                            <el-option
                              v-for="item in subjectsOptions"
                              :key="item.id"
                              :label="item.signingSubjectName"
                              :value="item.id"
                            >
                            </el-option>
                          </el-select>
                        </el-form-item>
                      </td>
                      <td class="tdLabel" style="width: 15%">
                        <span style="color: #ff6060">*</span>&nbsp;合作方
                      </td>
                      <td>
                        <el-form-item label="合作方" prop="partnersArray">
                          <el-select
                            v-model="form.partnersArray"
                            multiple
                            filterable
                            remote
                            reserve-keyword
                            placeholder="请输入关键词"
                            :remote-method="searchPartner"
                            :loading="partnerLoading"
                            style="width: 100%"
                          >
                            <el-option
                              v-for="item in partnerOptions"
                              :key="item.id"
                              :label="item.contractCounterpartName"
                              :value="item.id"
                            >
                            </el-option>
                          </el-select>
                        </el-form-item>
                      </td>
                    </tr> -->
                    <tr>
                      <td class="tdLabel" style="width: 15%">
                        <span style="color: #ff6060">*</span>&nbsp;合同名
                      </td>
                      <td>
                        <el-form-item label="合同名" prop="contractName">
                          <el-input
                            v-model="form.contractName"
                            placeholder="请输入名"
                            show-word-limit
                            maxlength="40"
                            width="100%"
                            :readonly="true"
                          />
                        </el-form-item>
                      </td>
                      <td class="tdLabel" style="width: 15%">
                        <span style="color: #ff6060">*</span>&nbsp;合同编号
                      </td>
                      <td>
                        <el-form-item label="合同编号" prop="contractCode">
                          <el-input
                            v-model="form.contractCode"
                            width="100%"
                            :readonly="contractInfo.contractStock == '0'"
                            placeholder="自动生成"
                          />
                        </el-form-item>
                      </td>
                    </tr>
                    <tr>
                      <td class="tdLabel" style="width: 15%">
                        <span style="color: #ff6060">*</span>&nbsp;收支类型
                      </td>
                      <td>
                        <el-form-item label="收支类型" prop="inouttype">
                          <el-select
                            v-model="form.inouttype"
                            placeholder="请选择收支类型"
                            style="width: 100%"
                            @change="inouttypeChange"
                          >
                            <el-option
                              v-for="dict in dict.type.CONTRACT_IN_OUT_CASH"
                              :key="dict.value"
                              :label="dict.label"
                              :value="dict.value"
                            />
                          </el-select>
                        </el-form-item>
                      </td>
                      <td class="tdLabel" style="width: 15%">
                        <span style="color: #ff6060">*</span>&nbsp;合同金额(含税)
                      </td>
                      <td>
                        <el-form-item label="合同金额" prop="amount">
                          <MoneyInput
                            ref="moneyInput"
                            v-model="form.amount"
                            placeholder="请输入合同金额"
                            maxlength="17"
                            show-word-limit
                            style="width: 70%"
                            :disabled="this.form.inouttype == '0'"
                            @change="changeAmount"
                          />
                          <el-select
                            v-model="form.currency"
                            placeholder="请选择币种"
                            style="width: 30%"
                          >
                            <el-option
                              v-for="dict in dict.type.CONTRACT_CURRENCY"
                              :key="dict.value"
                              :label="dict.label"
                              :value="dict.value"
                            />
                          </el-select>
                        </el-form-item>
                      </td>
                    </tr>
                    <tr>
                      <td class="tdLabel" style="width: 15%">
                        <span style="color: #ff6060">*</span>&nbsp;开票类型
                      </td>
                      <td style="width: 35%">
                        <el-form-item label="开票类型" prop="invoiceType">
                          <el-select
                            v-model="form.invoiceType"
                            placeholder="请选择收支类型"
                            style="width: 100%"
                          >
                            <el-option
                              v-for="dict in dict.type.INVOICE_TYPE"
                              :key="dict.value"
                              :label="dict.label"
                              :value="dict.value"
                            />
                          </el-select>
                        </el-form-item>
                      </td>
                      <td class="tdLabel" style="width: 15%">
                        <span style="color: #ff6060">*</span>&nbsp;税率
                      </td>
                      <td style="width: 35%">
                        <el-form-item label="税率" prop="tax">
                          <el-input
                            v-model="form.tax"
                            placeholder="请输入税率"
                            maxlength="30"
                            @change="changeTax"
                          >
                            <template slot="append">%</template>
                          </el-input>
                        </el-form-item>
                      </td>
                    </tr>
                    <tr>
                      <td class="tdLabel" style="width: 15%">
                        <span style="color: #ff6060">*</span>&nbsp;合同金额（未税）
                      </td>
                      <td style="width: 35%">
                        <el-form-item
                          label="结算金额（未税）"
                          prop="excludeTaxAmount"
                        >
                          <MoneyInput
                            ref="moneyInput2"
                            v-model="form.excludeTaxAmount"
                            placeholder="请输入结算金额（未税）"
                            maxlength="17"
                            show-word-limit
                            :disabled="this.form.inouttype == '0'"
                            @change="changeTaxExcludedAmount"
                          />
                        </el-form-item>
                      </td>
                      <td class="tdLabel" style="width: 15%">
                        <span style="color: #ff6060">*</span>&nbsp;增值税额
                      </td>
                      <td style="width: 35%">
                        <el-form-item label="增值税额" prop="taxAmount">
                          <el-input
                            v-model="form.taxAmount"
                            placeholder="根据税率自动计算"
                            maxlength="30"
                            :readonly="true"
                            :disabled="this.form.inouttype == '0'"
                          />
                        </el-form-item>
                      </td>
                    </tr>
                    <tr>
                      <td class="tdLabel" style="width: 15%">
                        <span style="color: #ff6060">*</span>&nbsp;生效时间
                      </td>
                      <td>
                        <el-form-item label="生效时间" prop="effectiveTime">
                          <el-date-picker
                            v-model="form.effectiveTime"
                            clearable
                            type="date"
                            value-format="yyyy-MM-dd 00:00:00"
                            placeholder="请选择生效时间"
                            style="width: 100%"
                          />
                        </el-form-item>
                      </td>
                      <td class="tdLabel" style="width: 15%">
                        <span style="color: #ff6060">*</span>&nbsp;截止时间
                      </td>
                      <td>
                        <el-form-item label="截止时间" prop="endTime">
                          <el-select
                            v-model="form.endTimeType"
                            placeholder=""
                            style="width: 29%"
                            @change="handleEndTimeTypeChange"
                          >
                            <el-option
                              v-for="dict in dict.type.end_time_type"
                              :key="dict.value"
                              :label="dict.label"
                              :value="dict.value"
                            />
                          </el-select>
                          <el-date-picker
                            v-model="form.endTime"
                            clearable
                            type="date"
                            value-format="yyyy-MM-dd 00:00:00"
                            placeholder="请选择截止时间"
                            style="width: 70%"
                            :disabled="form.endTimeType == 'open'"
                          />
                        </el-form-item>
                      </td>
                    </tr>
                    <tr>
                      <td class="tdLabel" style="width: 15%">
                        <span style="color: #ff6060">*</span>&nbsp;印章类型
                      </td>
                      <td>
                        <el-form-item label="印章类型" prop="stampTypeArray">
                          <el-select
                            v-model="form.stampTypeArray"
                            placeholder="请选择印章类型"
                            multiple
                            style="width: 100%"
                          >
                            <el-option
                              v-for="dict in dict.type.SEAL_TYPE"
                              :key="dict.value"
                              :label="dict.label"
                              :value="dict.value"
                            />
                          </el-select>
                        </el-form-item>
                      </td>
                      <td class="tdLabel" style="width: 15%">
                        资质信息
                      </td>
                      <td>
                        <el-form-item
                          label="申请资质明细"
                          prop="qualifications"
                        >
                          <credential-select
                            ref="credentialSelect"
                            v-model="form.qualifications"
                            button-type="input"
                            title="申请资质明细"
                            type="qualification"
                          />
                        </el-form-item>
                      </td>
                    </tr>
                    <tr>
                      <td class="tdLabel" style="width: 15%">所属项目</td>
                      <td>
                        <el-form-item label="所属项目" prop="projectId">
                          <el-select
                            v-model="form.projectId"
                            placeholder="请搜索并选择项目"
                            style="width: 100%"
                            clearable
                            filterable
                            @change="projectChange"
                          >
                            <el-option
                              v-for="item in projectOptions"
                              :key="item.id"
                              :label="item.projectName"
                              :value="item.id"
                            />
                          </el-select>
                        </el-form-item>
                      </td>
                      <td class="tdLabel" style="width: 15%">项目编号</td>
                      <td>
                        <el-form-item label="项目编号" prop="projectCode">
                          <el-input
                            v-model="form.projectCode"
                            placeholder="选择项目后自动获取"
                            maxlength="30"
                            :readonly="true"
                          />
                        </el-form-item>
                      </td>
                    </tr>
                    <tr>
                      <!-- <td class="tdLabel" style="width: 15%">项目经理</td>
                      <td>
                        <el-form-item label="项目经理" prop="projectManager">
                          <el-input
                            v-model="form.projectManager"
                            placeholder="请输入项目经理"
                            maxlength="30"
                          />
                        </el-form-item>
                      </td> -->
                      <td class="tdLabel">
                        <span style="color: #ff6060">*</span>&nbsp;合同摘要
                      </td>
                      <td>
                        <el-form-item label="合同摘要" prop="remarks">
                          <el-input
                            v-model="form.remarks"
                            type="textarea"
                            placeholder="请输入内容"
                            show-word-limit
                            maxlength="300"
                            :rows="4"
                          />
                        </el-form-item>
                      </td>
                      <td class="tdLabel" style="width: 15%"></td>
                      <td>
                        
                        <!-- <el-form-item label="盖章顺序" prop="stampOrder">
                          <el-radio-group v-model="form.stampOrder">
                            <el-radio
                              v-for="dict in dict.type.CONTRACT_STAMP_ORDER"
                              :key="dict.value"
                              :label="dict.value"
                            >{{ dict.label }}</el-radio>
                          </el-radio-group>
                        </el-form-item> -->
                      </td>
                    </tr>
                    <!-- <tr>
                      <td class="tdLabel" style="width: 15%">
                        <span style="color: #ff6060">*</span>&nbsp;是否为公司模板
                      </td>
                      <td>
                        <el-form-item label="项目编号" prop="isTemplate">
                          <el-radio-group v-model="form.isTemplate">
                            <el-radio
                              v-for="dict in dict.type.sys_yes_no"
                              :key="dict.value"
                              :label="dict.value"
                            >{{ dict.label }}</el-radio>
                          </el-radio-group>
                        </el-form-item>
                      </td>
                      <td class="tdLabel" style="width: 15%">
                        <span style="color: #ff6060">*</span>&nbsp;账期
                      </td>
                      <td>
                        <el-form-item label="账期" prop="moneyPeriod">
                          <el-input
                            v-model="form.moneyPeriod"
                            placeholder="请输入账期"
                            maxlength="20"
                          />
                        </el-form-item>
                      </td>
                    </tr> -->
                    
                  </table>
                </div>
                <h3 v-if="hasExt">扩展信息:</h3>
                <dynamic-form ref="dynamicForm" />
                <clause v-show="contractInfo.contractTemplateId" ref="clause" />
                <h3 v-show="contractInfo.contractStock != '1'">
                  发起人&流程信息:
                </h3>
                <div
                  v-show="contractInfo.contractStock != '1'"
                  class="applyForm"
                >
                  <table style="width: 100%" cellspacing="0">
                    <tr>
                      <td class="tdLabel" style="width：15%">申请人</td>
                      <td style="width: 35%">
                        <el-form-item label="申请人" prop="applyUserName">
                          <el-input
                            v-model="form.applyUserName"
                            placeholder="请输入申请人"
                            show-word-limit
                            :disabled="true"
                          />
                        </el-form-item>
                      </td>
                      <td class="tdLabel" style="width: 15%">申请部门</td>
                      <td style="width: 35%">
                        <el-form-item label="申请部门" prop="applyDept">
                          <el-input
                            v-model="form.applyDeptName"
                            placeholder="请输入申请部门"
                            show-word-limit
                            :disabled="true"
                          />
                        </el-form-item>
                      </td>
                    </tr>
                    <tr>
                      <td class="tdLabel">
                        <span style="color: #ff6060">*</span>&nbsp;选择流程
                      </td>
                      <td>
                        <el-form-item label="审批流程" prop="instanceDefKey">
                          <el-input
                            v-model="form.instanceDefKeyName"
                            placeholder="请选择流程"
                            show-word-limit
                            maxlength="40"
                            width="100%"
                            :readonly="true"
                          >
                            <el-button
                              slot="append"
                              type="primary"
                              size="mini"
                              icon="el-icon-plus"
                              :disabled="flowChooseDisabled"
                              @click="selectFlow"
                            >选择</el-button>
                          </el-input>
                        </el-form-item>
                      </td>
                      <td class="tdLabel">&nbsp;</td>
                      <td />
                    </tr>
                  </table>
                </div>
              </el-form>
            </div>
          </el-tab-pane>
        </el-tabs>
        <flowPane v-if="showFlow" ref="flowPane" @choiceFlow="choiceFlow" />
        <selectContractDialog
          ref="selectContractDialog"
          @addContract="addRelatedContract"
          @deleteContract="unSelectedContract"
        />
      </div>
    </div>
  </transition>
</template>
<script>
import request from '@/utils/request'
import {
  searchProject,
  searchPartner,
  searchSubject,
  addContractAudit
} from '@/api/contract/contractAudit'
import flowPane from '@/views/workflow/myApply/create'
import { getContractDraft } from "@/api/contract/contractDraft";
import dynamicForm from '@/views/components/dynamicForm'
import { mapGetters } from 'vuex'
import { firstErrorFocus } from '@/utils/validate'
import selectContractDialog from '@/views/components/BizDialog/SelectContractDialog'
import {
  highPrecisionAdd,
  highPrecisionReduce,
  highPrecisionMul,
  highPrecisionDiv
} from '@/utils/math'
import merchant from './merchant.vue'
import clause from './clause.vue'
import CredentialTransfer from "@/components/CredentialTransfer";
import CredentialSelect from "@/components/CredentialSelect";
export default {
  components: {
    dynamicForm,
    flowPane,
    selectContractDialog,
    merchant,
    clause,
    CredentialTransfer,
    CredentialSelect,
  },
  dicts: [
    'CONTRACT_CURRENCY',
    'SEAL_TYPE',
    'CONTRACT_IN_OUT_CASH',
    'CONTRACT_STAMP_ORDER',
    'INVOICE_TYPE',
    'sys_yes_no',
    'CERTIFICATE_TYPE',
    "end_time_type",
  ],
  data() {
    return {
      tabTitle: '',
      step: 1,
      flowChooseDisabled: false, // 是否禁用流程选择按钮
      activeTab: 0,
      pageLoading: false,
      showFlow: false,
      fileType: [
        'doc',
        'docx',
        'wps',
        'xls',
        'xlsx',
        'pdf',
        'png',
        'jpg',
        'jpeg'
      ],
      contractInfo: {},
      subjectsLoading: false,
      subjectsOptions: [],
      partnerLoading: false,
      partnerOptions: [],
      projectLoading: false,
      projectOptions: [],
      isSubmit: false,
      myDepts: [],
      taskId: '',
      instanceId: '',
      hasExt: false,
      // 表单参数
      form: {
        contractId: undefined,
        contractCode: undefined,
        contractTypeId: undefined,
        currency: 'CNY',
        applyUserId: undefined,
        applyDept: undefined,
        applyUserName: undefined,
        applyDeptName: undefined,
        stampTypeArray: [],
        certificateType: [],
        subjectsArray: [],
        partnersArray: [],
        certificateTypeArray: [],
        uploadFileArray: [],
        contractName: undefined,
        amount: 0,
        instanceDefKey: '',
        instanceDefKeyName: '',
        relatedContractId: undefined,
        relatedContractName: undefined,
        effectiveTime: undefined,
        endTime: undefined,
        inouttype: undefined,
        taxAmount: '0',
        excludeTaxAmount: '0',
        tax: '0',
        stampOrder: undefined,
        invoiceType: 'special',
        remarks: '',
        projectId: '',
        isTemplate: undefined,
        renewal: undefined,
        renewalText: undefined,
        projectManager: undefined,
        moneyPeriod: '',
        clauses: '',
        merchant: '',
        endTimeType: undefined,
        qualifications: [],
        relatedType: undefined,
      },
      // 表单校验
      rules: {
        contractName: [
          { required: true, message: '合同名不能为空', trigger: 'blur' }
        ],
        contractId: [
          { required: true, message: '合同id不能为空', trigger: 'blur' }
        ],
        subjectsArray: [
          { required: true, message: '我方主体不能为空', trigger: 'change' }
        ],
        partnersArray: [
          { required: true, message: '合作方不能为空', trigger: 'change' }
        ],
        currency: [
          { required: true, message: '币种不能为空', trigger: 'change' }
        ],
        amount: [
          { required: true, message: '合同金额不能为空', trigger: 'blur' }
        ],
        inouttype: [
          { required: true, message: '收支类型不能为空', trigger: 'change' }
        ],
        effectiveTime: [
          { required: true, message: '生效时间不能为空', trigger: 'blur' }
        ],
        stampOrder: [
          { required: true, message: '盖章顺序不能为空', trigger: 'change' }
        ],
        stampTypeArray: [
          { required: true, message: '印章类型不能为空', trigger: 'change' }
        ],
        instanceDefKey: [
          { required: true, message: '审批流程不能为空', trigger: 'change' }
        ],
        tax: [
          { required: true, message: '税率不能为空', trigger: 'blur' },
          {
            pattern: /^(([1-9]{1}\d{0,9})|(0{1}))(\.\d{0,2})?$/,
            message: '税率格式不正确',
            trigger: 'blur'
          }
        ],
        excludeTaxAmount: [
          {
            required: true,
            message: '金额（不含税）不能为空',
            trigger: 'blur'
          },
          {
            pattern: /^(([1-9]{1}\d{0,9})|(0{1}))(\.\d{0,2})?$/,
            message: '金额（不含税）格式不正确',
            trigger: 'blur'
          }
        ],
        taxAmount: [
          { required: true, message: '增值税额不能为空', trigger: 'change' }
        ],
        invoiceType: [
          { required: true, message: '开票类型不能为空', trigger: 'change' }
        ],
        isTemplate: [
          {
            required: true,
            message: '请选择是否为公司模板',
            trigger: 'change'
          }
        ],
        moneyPeriod: [
          { required: true, message: '账期是必填信息', trigger: 'change' }
        ],
        renewal: [
          { required: true, message: '请选择是否自动续签', trigger: 'change' }
        ],
        renewalText: [
          { required: true, message: '请输入续签条款', trigger: 'blur' }
        ],
        remarks: [
          { required: true, message: '请输入合同摘要', trigger: 'blur' }
        ],
        endTime: [
          { validator: this.checkEndTime, trigger: 'blur' },
        ],
        
      }
    }
  },
  computed: {
    ...mapGetters(['userInfo'])
  },
  mounted() {},
  methods: {
    init(contractId, taskId, instanceId) {
      this.pageLoading = true
      this.taskId = taskId
      this.instanceId = instanceId
      getContractDraft(contractId).then((response) => {
        response.data.fileGroupJson = JSON.parse(response.data.fileGroup)
        this.contractInfo = response.data
        var oldDynamicForm
        const code = response.data.form.instanceDefKey
        if (code != null) {
          this.getWorkflowName(code)
          this.flowChooseDisabled = true
        }
        if (this.contractInfo.auditForm) {
          this.form.id = this.contractInfo.auditForm.id
          this.form.applyUserId = this.contractInfo.auditForm.applyUserId
          this.form.applyUserName = this.contractInfo.auditForm.applyUserName
          this.form.applyDept = this.contractInfo.auditForm.applyDept
          this.form.applyDeptName = this.contractInfo.auditForm.applyDeptName
          this.form.contractId = this.contractInfo.auditForm.contractId
          this.form.tax = this.contractInfo.auditForm.tax
          this.form.amount = this.contractInfo.auditForm.amount
          this.form.currency = this.contractInfo.auditForm.currency
          this.form.endTime = this.contractInfo.auditForm.endTime
          this.form.endTimeType = this.contractInfo.auditForm.endTimeType;
          this.form.contractType = this.contractInfo.auditForm.contractType
          this.form.projectId = this.contractInfo.auditForm.projectId
          this.form.projectName = this.contractInfo.auditForm.proejctName
          this.form.projectCode = this.contractInfo.auditForm.projectCode
          this.form.projectManager = this.contractInfo.auditForm.projectManager
          this.form.effectiveTime = this.contractInfo.auditForm.effectiveTime
          this.form.isTemplate = this.contractInfo.auditForm.isTemplate
          this.form.moneyPeriod = this.contractInfo.auditForm.moneyPeriod
          this.form.renewalText = this.contractInfo.auditForm.renewalText
          this.form.renewal = this.contractInfo.auditForm.renewal
          this.form.relatedType = this.contractInfo.relatedType;

          if (
            this.contractInfo.auditForm.qualificationsArray != null &&
            this.contractInfo.auditForm.qualificationsArray.length > 0
          ) {
            this.form.qualifications = JSON.parse(
              this.contractInfo.auditForm.qualificationsArray
            );
          }

          this.form.certificateTypeArray = JSON.parse(
            this.contractInfo.auditForm.certificateType
          )

          if (this.contractInfo.auditForm.applyDept) {
            this.form.applyDept = this.contractInfo.auditForm.applyDept
            this.form.applyDeptName = this.contractInfo.auditForm.applyDeptName
          }

          // 初始化合作方和签约主体
          const subjectNamesArray =
            this.contractInfo.auditForm.subjectNames.split('、')
          const partnerNamesArray =
            this.contractInfo.auditForm.partnerNames.split('、')
          const subjectsArray = JSON.parse(this.contractInfo.auditForm.subjects)
          const partnersArray = JSON.parse(this.contractInfo.auditForm.partners)

          for (var i = 0; i < subjectsArray.length; i++) {
            this.subjectsOptions.push({
              id: subjectsArray[i],
              signingSubjectName: subjectNamesArray[i]
            })
          }
          for (var i = 0; i < partnersArray.length; i++) {
            this.partnerOptions.push({
              id: partnersArray[i],
              contractCounterpartName: partnerNamesArray[i]
            })
          }

          this.form.subjectsArray = JSON.parse(
            this.contractInfo.auditForm.subjects
          )
          this.form.partnersArray = JSON.parse(
            this.contractInfo.auditForm.partners
          )
          this.form.uploadFileArray = JSON.parse(
            this.contractInfo.auditForm.uploadFile
          )
          this.form.stampTypeArray = JSON.parse(
            this.contractInfo.auditForm.stampType
          )
          this.form.certificateType = JSON.parse(
            this.contractInfo.auditForm.certificateType
          )
          this.form.tax = this.contractInfo.auditForm.tax
          this.form.taxAmount = this.contractInfo.auditForm.taxAmount
          this.form.invoiceType = this.contractInfo.auditForm.invoiceType
          this.form.excludeTaxAmount =
            this.contractInfo.auditForm.excludeTaxAmount
          this.form.stampOrder = this.contractInfo.auditForm.stampOrder
          this.form.inouttype = this.contractInfo.auditForm.inouttype
          this.form.remarks = this.contractInfo.auditForm.remarks
          // 解析条款
          if (this.contractInfo.auditForm.clauses) {
            this.form.clauses = this.contractInfo.auditForm.clauses
          }

          // 解析签约方
          if (this.contractInfo.auditForm.merchant) {
            this.form.merchant = this.contractInfo.auditForm.merchant
          }

          oldDynamicForm = JSON.parse(this.contractInfo.auditForm.extForm)
        }
        this.form.contractTypeId = this.contractInfo.form.id
        this.form.contractName = this.contractInfo.contractName
        this.form.contractCode = this.contractInfo.contractCode
        this.form.relatedContractId = this.contractInfo.relatedContractId
        this.form.relatedContractName = this.contractInfo.relatedContractName
        this.pageLoading = false
        this.$refs.moneyInput.init(this.form.amount)
        this.$refs.moneyInput2.init(this.form.excludeTaxAmount)

        if (oldDynamicForm != undefined) {
          this.$refs.dynamicForm.init(this.contractInfo.form)
          this.$refs.dynamicForm.setData(
            JSON.parse(this.contractInfo.auditForm.extData)
          )

          if (oldDynamicForm.jsonArray.length > 0) {
            this.hasExt = true
          }
        }

        if (this.contractInfo.contractTemplateId) {
          // 首先需要是模板合同
          if (this.form.clauses) {
            this.$refs.clause &&
              this.$refs.clause.setValue(JSON.parse(this.form.clauses))
          } else {
            this.$refs.clause &&
              this.$refs.clause.getClause(this.contractInfo.contractTemplateId)
          }
        }

        if (this.contractInfo.merchant) {
          this.$refs.merchant.setValue(JSON.parse(this.contractInfo.merchant))
        }

        if (
          this.contractInfo.contractStock &&
          this.contractInfo.contractStock == '1'
        ) {
          this.tabTitle = '合同信息完善'
        } else {
          this.tabTitle = '修改合同审批单'
        }

        // 拉取临时保存的数据
        this.browserGet()
      })
      this.searchProject()
    },
     // 验证结束时间
    checkEndTime(rule, value, callback) {
      if (this.form.endTimeType === 'fixed' && !value) {
        return callback(new Error('固定时间类型下截止时间是必填项'));
      } else {
        callback();
      }
    },
    handleEndTimeTypeChange(newValue) {
      if (newValue === 'open') {
        // 选择 '无固定期限' 时，清空 endTime 并禁用输入框
        this.form.endTime = undefined;
      }
      this.$refs.form.validateField('endTime', (valid) => {
        if (!valid) {
          //不通过
        } else {
          //通过
        }
      });
    },
    // 获取流程名称
    getWorkflowName(code) {
      request({
        url: `/workflow/designer/getWorkflowName/` + code,
        method: 'get'
      }).then((res) => {
        this.form.instanceDefKey = res.data.enCode
        this.form.instanceDefKeyName = res.data.fullName
      })
    },
    choiceFlow(item) {
      this.form.instanceDefKey = item.enCode
      this.form.instanceDefKeyName = item.fullName
      this.showFlow = false
    },
    selectFlow() {
      // 显示流程面板
      this.showFlow = true
      this.$nextTick(() => {
        this.$refs.flowPane.init('audit')
      })
    },
    searchSubjects(text) {
      if (text !== '') {
        this.subjectsLoading = true
        searchSubject({ text: text }).then((res) => {
          this.subjectsOptions = res.data
          this.subjectsLoading = false
        })
      } else {
        this.subjectsOptions = []
      }
    },
    searchPartner(text) {
      if (text !== '') {
        this.partnerLoading = true
        searchPartner({ text: text }).then((res) => {
          this.partnerOptions = res.data
          this.partnerLoading = false
        })
      } else {
        this.partnerOptions = []
      }
    },
    searchProject(text) {
      searchProject({ status: 0, text: '' }).then((res) => {
        this.projectOptions = res.data
      })
    },
    inouttypeChange(data) {
      if (data == '0') {
        this.form.amount = '0'
        this.form.taxAmount = '0'
        this.form.excludeTaxAmount = '0'
        this.form.tax = '0'

        this.$refs.moneyInput.init(this.form.amount)
        this.$refs.moneyInput2.init(this.form.excludeTaxAmount)
        this.$refs.dynamicForm.setData(
          JSON.parse(this.contractInfo.auditForm.extData)
        )
      }
    },
    projectChange(data) {
      if (data) {
        for (var i = 0; i < this.projectOptions.length; i++) {
          if (this.projectOptions[i].id == data) {
            this.form.projectName = this.projectOptions[i].projectName
            // this.form.projectManager =this.projectOptions[i].projectManager;
            this.form.projectCode = this.projectOptions[i].projectNumber
          }
        }
      } else {
        this.form.projectName = ''
        // this.form.projectManager = "";
        this.form.projectCode = ''
      }
    },
    // 临时保存
    browserSave() {
      // 验证合作方是否选择完成
      if (this.$refs.merchant.getValueNoCheck() != undefined) {
        this.form.merchant = JSON.stringify(
          this.$refs.merchant.getValueNoCheck()
        )
      }

      // 获取条款信息
      if (this.contractInfo.contractTemplateId) {
        if (this.$refs.clause) { this.form.clauses = JSON.stringify(this.$refs.clause.getValue()) }
      }
      localStorage.setItem(
        'contract' + this.form.contractId,
        JSON.stringify(this.form)
      )

      this.$refs.dynamicForm.$refs.generateForm.getData(false).then((data) => {
        // 保存动态表单
        localStorage.setItem(
          'contract_form' + this.form.contractId,
          JSON.stringify(data)
        )
      })
      this.$modal.msgSuccess('保存成功')
    },
    browserRemove() {
      localStorage.removeItem('contract' + this.form.contractId)
      localStorage.removeItem('contract_form' + this.form.contractId)
    },
    browserGet() {
      var contract = localStorage.getItem('contract' + this.form.contractId)
      var data = localStorage.getItem('contract_form' + this.form.contractId)
      if (contract) {
        contract = JSON.parse(contract)
        if (contract.merchant) {
          this.$refs.merchant.setValue(JSON.parse(contract.merchant))
        }
        if (contract.clauses) {
          if (this.$refs.clause) { this.$refs.clause.setValue(JSON.parse(contract.clauses)) }
        }
        this.form = contract
        if (this.$refs.moneyInput) this.$refs.moneyInput.init(this.form.amount)
        if (this.$refs.moneyInput2) { this.$refs.moneyInput2.init(this.form.excludeTaxAmount) }
      }
      if (data) {
        this.$refs.dynamicForm.setData(JSON.parse(data))
      }
    },
    createTask() {
      const data = {
        contractId: this.form.contractId,
        contractTypeId: this.form.contractTypeId,
        contractName: this.form.contractName,
        amount: this.form.amount,
        inOut: this.form.inoutType
      }
      this.$refs.fulfilForm.init(data)
    },
    goBack() {
      this.$emit('close')
    },
    toStep1() {
      this.step = 1
    },
    applySuccess() {
      this.$emit('refresh')
    },
    submitForm() {
      // 验证合作方是否选择完成
      if (
        this.$refs.merchant.getValue().sfs.length == 0 ||
        this.$refs.merchant.getValue().cfs.length == 0
      ) {
        return false
      }

      if (this.$refs.merchant.getValue() != undefined) {
        this.form.merchant = JSON.stringify(this.$refs.merchant.getValue())
      } else {
        return
      }

      // 获取条款信息
      if (this.contractInfo.contractTemplateId) {
        if (this.$refs.clause) { this.form.clauses = JSON.stringify(this.$refs.clause.getValue()) }
      }

      // 验证动态表单
      this.$refs.dynamicForm.$refs.generateForm.getData(true).then((data) => {
        // 啥也不干
      })
      this.$refs['form'].validate((valid) => {
        if (valid) {
          const that = this

          // 验证动态表单
          this.$refs.dynamicForm.$refs.generateForm
            .getData(true)
            .then((data) => {
              that.isSubmit = true
              // 封装动态表单字段
              const form = that.$refs.dynamicForm.getForm()
              that.form.extForm = JSON.stringify(form)
              that.form.extData = JSON.stringify(data)
              that.form.subjects = JSON.stringify(that.form.subjectsArray)
              that.form.partners = JSON.stringify(that.form.partnersArray)
              that.form.stampType = JSON.stringify(that.form.stampTypeArray)
              that.form.certificateType = JSON.stringify(
                that.form.certificateTypeArray
              )
              that.form.uploadFile = JSON.stringify(that.form.uploadFileArray)

              // 提交数据
              addContractAudit(that.form)
                .then((res) => {
                  that.isSubmit = false
                  this.browserRemove()

                  // 重新提交审批
                  this.flowApproval()
                })
                .catch(function(reason) {
                  that.isSubmit = false
                })
            })
            .catch(function(reason) {
              firstErrorFocus()
            })
        } else {
          firstErrorFocus()
        }
      })
    },
    flowApproval() {
      const taskId = this.taskId
      const processInstanceId = this.instanceId

      this.$prompt('', '确认已完成修订', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        inputPlaceholder: '请输入说明',
        inputType: 'textarea',
        inputErrorMessage: '请输入说明',
        inputValue: '',
        inputValidator: (val) => {
          return true
        },
        closeOnClickModal: false
      }).then(({ value }) => {
        const variables = {
          comment: '' + value,
          pass: 'true'
        }

        // 重新提交审批
        request({
          url: '/activiti/process/complete',
          method: 'post',
          data: {
            instanceId: processInstanceId,
            taskId: taskId,
            variables: JSON.stringify(variables)
          }
        }).then((response) => {
          //通知刷新待办
          this.$EventBus.$emit("updateTipCount");
          this.$emit('refresh', true)
          this.showSuccess('提交成功')

        })
      })
    },
    selectContractDialogShow() {
      this.$refs.selectContractDialog.show()
    },
    addRelatedContract(row) {
      this.form.relatedContractId = row.id
      this.form.relatedContractName = row.contractName
    },
    unSelectedContract() {
      this.form.relatedContractId = undefined
      this.form.relatedContractName = undefined
    },
    changeTax() {
      if (this.form.amount && this.form.tax) {
        // 计算不含税金额
        this.form.excludeTaxAmount = highPrecisionDiv(
          this.form.amount,
          highPrecisionAdd(1, highPrecisionDiv(this.form.tax, 100, 4), 4)
        ).toFixed(2)
        this.$refs.moneyInput2.init(this.form.excludeTaxAmount)
        this.form.taxAmount = highPrecisionReduce(
          this.form.amount,
          this.form.excludeTaxAmount
        )
      } else if (this.form.tax && this.form.excludeTaxAmount) {
        // 计算含税金额
        this.form.amount = highPrecisionMul(
          this.form.excludeTaxAmount,
          highPrecisionAdd(1, highPrecisionDiv(this.form.tax, 100, 4), 4)
        ).toFixed(2)
        this.$refs.moneyInput.init(this.form.amount)
        this.form.taxAmount = highPrecisionReduce(
          this.form.amount,
          this.form.excludeTaxAmount
        )
      }
    },
    showSuccess(msg) {
      this.$message({ showClose: true, message: msg, type: 'success' })
    },
    changeAmount() {
      if (this.form.tax) {
        // 计算不含税金额
        this.form.excludeTaxAmount = highPrecisionDiv(
          this.form.amount,
          highPrecisionAdd(1, highPrecisionDiv(this.form.tax, 100, 4), 4)
        ).toFixed(2)
        this.$refs.moneyInput2.init(this.form.excludeTaxAmount)
        this.form.taxAmount = highPrecisionReduce(
          this.form.amount,
          this.form.excludeTaxAmount
        )
      }
    },
    changeTaxExcludedAmount() {
      if (
        this.form.tax &&
        this.form.excludeTaxAmount &&
        this.form.amount &&
        this.form.amount != 0
      ) {
        this.form.taxAmount = highPrecisionReduce(
          this.form.amount,
          this.form.excludeTaxAmount
        )
      }
      if (
        this.form.tax &&
        this.form.excludeTaxAmount &&
        (this.form.amount == undefined || this.form.amount == 0)
      ) {
        // 计算含税金额
        this.form.amount = highPrecisionMul(
          this.form.excludeTaxAmount,
          highPrecisionAdd(1, highPrecisionDiv(this.form.tax, 100, 4), 4)
        ).toFixed(2)
        this.$refs.moneyInput.init(this.form.amount)
        this.form.taxAmount = highPrecisionReduce(
          this.form.amount,
          this.form.excludeTaxAmount
        )
      }
    }
  }
}
</script>
<style lang="scss" scoped>
h3 {
  background-color: rgba(249, 249, 249, 1);
  color: #409eff;
  font-size: 14px;
  font-weight: 700;
  height: 40px;
  line-height: 40px;
  padding-left: 10px;
}
table {
  border-collapse: collapse;
  td {
    border: 1px solid rgb(153, 153, 153);
    padding: 5px;
  }
}

.applyForm {
  padding: 10px;
  ::v-deep .el-form-item__label {
    display: none;
  }
  ::v-deep .el-form-item:not(.is-error) {
    margin-bottom: 0;
  }
}
</style>
