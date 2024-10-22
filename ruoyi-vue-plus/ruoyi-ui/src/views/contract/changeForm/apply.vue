<template>
  <transition name="el-zoom-in-center">
    <div class="Jpreview-main flow-form-main nohead">
      <div class="btns">
        <template>
          <el-button type="primary" @click="submitForm()">提 交</el-button>
        </template>
        <el-button @click="goBack()">返 回</el-button>
      </div>
      <el-tabs v-model="activeTab" class="Jel_tabs" style="padding: 0 10px">
        <el-tab-pane label="发起变更申请">
          <div class="flow-form">
            <el-form
              ref="form"
              v-loading="pageLoading"
              :model="form"
              :rules="rules"
              label-width="100px"
              label-position="top"
            >
              <h3>合同信息:</h3>
              <el-row :gutter="20">
                <el-col :span="8">
                  <el-button
                    type="primary"
                    size="mini"
                    @click="handleContractView"
                  >查看合同信息</el-button>
                </el-col>
              </el-row>
              <h3>基本信息:</h3>
              <div class="applyForm">
                <table style="width: 100%" cellspacing="0">
                  <tr>
                    <td class="tdLabel" style="width：15%">变更单编号</td>
                    <td style="width: 35%">
                      <el-form-item label="变更单编号" prop="">
                        <el-input
                          v-model="form.changeCode"
                          placeholder="变更单编号"
                          show-word-limit
                          maxlength="40"
                          width="100%"
                          readonly
                          disabled
                        />
                      </el-form-item>
                    </td>
                    <td class="tdLabel" style="width: 15%">合同编号</td>
                    <td>
                      <el-form-item label="合同编号" prop="contractCode">
                        <el-input
                          v-model="contractInfo.contractCode"
                          placeholder="请输入名"
                          show-word-limit
                          maxlength="40"
                          width="100%"
                          readonly
                          disabled
                        />
                      </el-form-item>
                    </td>
                  </tr>
                  <tr>
                    <td class="tdLabel" style="width：15%">合同名</td>
                    <td style="width: 35%">
                      <el-form-item label="合同名" prop="contractName">
                        <el-input
                          v-model="contractInfo.contractName"
                          placeholder="请输入名"
                          show-word-limit
                          maxlength="40"
                          width="100%"
                          readonly
                          disabled
                        />
                      </el-form-item>
                    </td>
                    <td class="tdLabel" style="width: 15%">合同类型</td>
                    <td>
                      <el-form-item label="合同类型" prop="contractType">
                        <el-cascader
                          v-model="contractInfo.contractTypeArray"
                          :options="contractType"
                          :props="{
                            children: 'children',
                            label: 'name',
                            value: 'id',
                            checkStrictly: false,
                          }"
                          disabled
                          readonly
                          style="width: 100%"
                        />
                      </el-form-item>
                    </td>
                  </tr>
                  <tr>
                    <td class="tdLabel" style="width：15%">
                      <span style="color: #ff6060">*</span>&nbsp;变更类型
                    </td>
                    <td style="width: 35%">
                      <el-form-item label="变更类型" prop="changeType">
                        <el-select
                          v-model="form.changeType"
                          placeholder="变更类型"
                          clearable
                          size="small"
                          style="width: 100%"
                        >
                          <el-option
                            v-for="dict in dict.type.CONTRACT_CHANGE_TYPE"
                            :key="dict.value"
                            :label="dict.label"
                            :value="dict.value"
                          />
                        </el-select>
                      </el-form-item>
                    </td>
                    <td class="tdLabel" style="width: 15%">
                      <span style="color: #ff6060">*</span>&nbsp;变更文件是否已签署
                    </td>
                    <td>
                      <el-form-item label="变更文件是否已签署" prop="stampFlag">
                        <el-radio-group v-model="form.stampFlag">
                          <el-radio label="0">否</el-radio>
                          <el-radio label="1">是</el-radio>
                        </el-radio-group>
                      </el-form-item>
                    </td>
                  </tr>
                  <tr>
                    <td class="tdLabel" style="width：15%">
                      <el-form-item>
                        <span style="color: #ff6060">*</span>&nbsp;印章类型
                      </el-form-item>
                    </td>
                    <td style="width: 35%">
                      <el-form-item
                        v-if="form.stampFlag == '0'"
                        label="印章类型"
                        prop="stampTypeArray"
                      >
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
                    <td class="tdLabel" style="width：15%" />
                    <td />
                  </tr>
                  <!-- <tr>
                    <td class="tdLabel" style="width: 15%"><span style="color: #ff6060">*</span>&nbsp;是否挂起任务</td>
                    <td colspan="3">
                      <el-form-item label="是否挂起任务" prop="stopTaskFlag">
                        <el-radio-group v-model="form.stopTaskFlag">
                          <el-radio label="0">否</el-radio>
                          <el-radio label="1">是</el-radio>
                        </el-radio-group>
                        <el-table
                          v-if="form.stopTaskFlag == '1'"
                          :data="taskData"
                          style="width: 886px; margin-bottom: 20px"
                          row-key="taskId"
                          border
                          default-expand-all
                          @selection-change="handleSelectionChange"
                          :tree-props="{
                            children: 'children',
                            hasChildren: 'hasChildren',
                          }"
                        >
                          <el-table-column
                            type="selection"
                            width="55"
                            :selectable="selected"
                          ></el-table-column>
                          <el-table-column
                            prop="label"
                            label="名称"
                            width="250"
                          >
                            <template slot-scope="scope">
                              <i
                                class="el-icon-s-order text-primary"
                                v-if="scope.row.type == 'task'"
                              />{{ scope.row.label }}
                            </template>
                          </el-table-column>
                          <el-table-column
                            prop="deadline"
                            label="截止时间"
                            width="180"
                          >
                            <template slot-scope="scope">
                              {{ parseTime(scope.row.deadline, "{y}-{m}-{d}") }}
                            </template>
                          </el-table-column>
                          <el-table-column
                            label="金额"
                            align="right"
                            prop="inOutCash"
                            width="200"
                          >
                            <template slot-scope="scope">
                              <span v-if="scope.row.type == 'task'">
                                <el-tag
                                  type="success"
                                  v-if="scope.row.taskType == 1"
                                  >收</el-tag
                                >
                                <el-tag
                                  type="danger"
                                  v-else-if="scope.row.taskType == 2"
                                  >支</el-tag
                                >
                                <el-tag v-else>非收支</el-tag>
                              </span>
                              {{ moneyFormat(scope.row.amount) }}
                            </template>
                          </el-table-column>
                          <el-table-column
                            label="执行状态"
                            align="center"
                            width="200"
                          >
                            <template slot-scope="scope">
                              {{ getTaskStatus(scope.row.status) }}
                            </template>
                          </el-table-column>
                        </el-table>
                      </el-form-item>
                    </td>
                  </tr> -->
                  <tr>
                    <td class="tdLabel" style="width：15%">
                      <span style="color: #ff6060">*</span>&nbsp;变更后文件
                    </td>
                    <td colspan="1">
                      <el-form-item
                        label="变更后文件"
                        label-width="200"
                        prop="uploadFileArray"
                      >
                        <FileUploadContract
                          v-model="form.uploadFileArray"
                          upload-module="change"
                          :limit="10"
                          :file-type="fileType"
                          :file-size="70"
                          style="width: 100%"
                        />
                      </el-form-item>
                    </td>
                    <td class="tdLabel" />
                    <td />
                  </tr>
                  <tr>
                    <td class="tdLabel" style="width：15%">
                      <span style="color: #ff6060">*</span>&nbsp;变更事由
                    </td>
                    <td>
                      <el-form-item label="变更事由" prop="changeReason">
                        <el-input
                          v-model="form.changeReason"
                          type="textarea"
                          placeholder="请输入内容"
                          show-word-limit
                          maxlength="100"
                          :rows="4"
                        />
                      </el-form-item>
                    </td>
                    <td class="tdLabel" />
                    <td />
                  </tr>
                </table>
              </div>
              <div v-show="form.changeType == '1'">
                <h3>变更基本信息:</h3>
                <div class="applyForm">
                  <table style="width: 100%" cellspacing="0">
                    <tr>
                      <td class="tdLabel" style="width: 15%">收支类型</td>
                      <td>
                        <el-form-item label="收支类型" prop="inouttype">
                          <el-select
                            v-model="form.inouttype"
                            placeholder="请选择收支类型"
                            style="width: 100%"
                            disabled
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
                        合同金额（含税）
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
                            disabled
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
                    <tr v-if="form.changeType == '1'">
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
                    <tr v-if="form.changeType == '1'">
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
                        <el-form-item> <span style="color: #ff6060">*</span>&nbsp;截止时间 </el-form-item>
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
                      <td class="tdLabel" style="width: 15%" />
                      <td style="width: 35%" />
                    </tr>
                  </table>
                </div>
                <h3>变更扩展信息:</h3>
                <dynamic-form ref="dynamicForm" />
              </div>
              <h3>申请人&流程信息</h3>
              <div class="applyForm">
                <table style="width: 100%" cellspacing="0">
                  <tr>
                    <td class="tdLabel" style="width: 15%">申请人</td>
                    <td style="width: 35%">
                      <el-form-item label="申请人" prop="applyUserName">
                        <el-input
                          v-model="form.applyUserName"
                          placeholder="请输入申请人"
                          show-word-limit
                          readonly
                        />
                      </el-form-item>
                    </td>
                    <td class="tdLabel" style="width: 15%">申请部门</td>
                    <td style="width: 35%">
                      <el-form-item label="申请部门" prop="applyDept">
                        <el-select
                          v-model="form.applyDept"
                          placeholder="请选择部门"
                        >
                          <el-option
                            v-for="item in myDepts"
                            :key="item.value"
                            :label="item.label"
                            :value="item.value"
                          />
                        </el-select>
                      </el-form-item>
                    </td>
                  </tr>
                  <tr>
                    <td class="tdLabel" style="width: 15%">选择流程</td>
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
                           
                            @click="selectFlow"
                          >选择</el-button>
                        </el-input>
                      </el-form-item>
                    </td>
                    <td class="tdLabel" style="width: 15%" />
                    <td />
                  </tr>
                </table>
              </div>
              <div style="height: 120px" />
            </el-form>
          </div>
        </el-tab-pane>
      </el-tabs>
      <contractInfo-dialog ref="triggerContractDialog" />
      <flowPane v-if="showFlow" ref="flowPane" @choiceFlow="choiceFlow" />
    </div>
  </transition>
</template>
<script>
import request from '@/utils/request'
import { getContractType } from '@/api/conf/contractType'
import {
  getContractInfo,
  createCode,
  addChangeForm
} from '@/api/contract/changeForm'
import dynamicForm from '@/views/components/dynamicForm'
import { mapGetters } from 'vuex'
import flowPane from '@/views/workflow/myApply/create'
import { getTaskJson } from '@/api/contract/fulfilTask'
import { firstErrorFocus } from '@/utils/validate'
import contractInfoDialog from '@/views/components/BizDialog/ContractInfoDialog/index.vue'
import { getMyDept } from "@/api/system/dept";
import {
  highPrecisionAdd,
  highPrecisionReduce,
  highPrecisionMul,
  highPrecisionDiv
} from '@/utils/math'
export default {
  components: { dynamicForm, contractInfoDialog, flowPane },
  dicts: [
    'CONTRACT_CURRENCY',
    'SEAL_TYPE',
    'CONTRACT_IN_OUT_CASH',
    'CONTRACT_STAMP_ORDER',
    'CONTRACT_CHANGE_TYPE',
    'INVOICE_TYPE',
    "end_time_type",
  ],
  data() {
    return {
      activeTab: 0,
      pageLoading: false,
      showFlow: false,
      fileType: [
        'doc',
        'xls',
        'wps',
        'docx',
        'xlsx',
        'pdf',
        'png',
        'jpg',
        'jpeg'
      ],
      contractInfo: {
        auditForm: {}
      },
      subjectsLoading: false,
      subjectsOptions: [],
      partnerLoading: false,
      partnerOptions: [],
      projectLoading: false,
      projectOptions: [],
      // 履约类型树选项
      contractType: [],
      myDepts: [],
      // 表单参数
      form: {
        contractId: undefined,
        contractTypeId: undefined,
        currency: 'CNY',
        applyUserId: undefined,
        applyDept: undefined,
        applyUserName: undefined,
        applyDeptName: undefined,
        amount: undefined,
        stampTypeArray: [],
        selectedTask: [],
        stampFlag: '0',
        stopTaskFlag: '0',
        changeType: '1',
        endTime: undefined,
        instanceDefKey: '',
        instanceDefKeyName: '',
        taxAmount: '',
        excludeTaxAmount: '',
        tax: '',
        invoiceType: '',
        endTimeType: undefined,
      },
      // 表单校验
      rules: {
        changeType: [
          { required: true, message: '变更类型不能为空', trigger: 'change' }
        ],
        stampFlag: [
          {
            required: true,
            message: '请选择变更文件是否已经签署',
            trigger: 'change'
          }
        ],
        stopTaskFlag: [
          {
            required: true,
            message: '请选择是否中止原合同任务',
            trigger: 'change'
          }
        ],
        currency: [
          { required: true, message: '币种不能为空', trigger: 'change' }
        ],
        amount: [
          { required: true, message: '合同金额不能为空', trigger: 'blur' }
        ],
        stampTypeArray: [
          { required: true, message: '印章类型不能为空', trigger: 'change' }
        ],
        remarks: [{ required: true, message: '备注不能为空', trigger: 'blur' }],
        uploadFileArray: [
          { required: true, message: '变更后的文件不能为空', trigger: 'blur' }
        ],
        changeReason: [
          { required: true, message: '变更事由不能为空', trigger: 'blur' }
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
        endTime: [
          { validator: this.checkEndTime, trigger: 'blur' },
        ],
      },
      taskData: []
    }
  },
  computed: {
    ...mapGetters(['userInfo'])
  },
  mounted() {
    this.getContractType()
    this.createCode()
  },
  methods: {
    init(contractId) {
      this.pageLoading = true
      this.form.applyUserId = this.userInfo.userId
      this.form.applyUserName = this.userInfo.nickName
      this.form.applyDept = ""+this.userInfo.deptIds[0]
      this.form.applyDeptName = this.userInfo.deptNames[0]
      this.form.contractId = contractId
      this.form.stampFlag = '0'
      this.form.stopTaskFlag = '0'
      this.form.changeType = '1'
      // 将deptIds和deptNames组成一个数组对象
      getMyDept()
        .then((res) => {
          this.myDepts = [];
          if (res.data.length > 0) {
            this.form.applyDept = "" + res.data[0].deptId;
            this.form.applyDeptName = res.data[0].deptName;
          }
          for (var i = 0; i < res.data.length; i++) {
            this.myDepts.push({
              value: "" + res.data[i].deptId,
              label: "" + res.data[i].deptName,
            });
          }
        })
        .catch((err) => {});

      getContractInfo(contractId).then((response) => {
        response.data.fileGroupJson = JSON.parse(response.data.fileGroup)
        response.data.contractTypeArray = JSON.parse(
          response.data.contractType
        )
        this.contractInfo = response.data
        this.form.contractTypeId = this.contractInfo.form.id
        this.form.amount = this.contractInfo.amount
        this.$refs.moneyInput.init(this.form.amount)
        this.form.currency = this.contractInfo.currency
        this.form.endTime = this.contractInfo.endTime
        this.form.tax = this.contractInfo.tax
        this.form.taxAmount = this.contractInfo.taxAmount
        this.form.endTimeType = this.contractInfo.endTimeType
        this.form.invoiceType = this.contractInfo.invoiceType
        this.form.excludeTaxAmount = this.contractInfo.excludeTaxAmount
        this.$refs.moneyInput2.init(this.form.excludeTaxAmount)
        this.form.inouttype = this.contractInfo.auditForm.inouttype
        this.pageLoading = false

        // 初始化 审批表扩展数据
        this.$refs.dynamicForm.init(this.contractInfo.form)

        this.$refs.dynamicForm.setData(JSON.parse(this.contractInfo.extData))
        if (this.contractInfo.form.changeInstanceDefKey) {
          this.form.instanceDefKey =
            this.contractInfo.form.changeInstanceDefKey
          this.getWorkflowName(
            this.contractInfo.form.changeInstanceDefKey,
            'change'
          )
        }
      })

      this.searchTask()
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
    choiceFlow(item) {
      this.form.instanceDefKey = item.enCode
      this.form.instanceDefKeyName = item.fullName
      this.showFlow = false
    },
    selectFlow() {
      // 显示流程面板
      this.showFlow = true
      this.$nextTick(() => {
        this.$refs.flowPane.init('change')
      })
    },
    getContractType() {
      getContractType().then((response) => {
        this.contractType = response.data
      })
    },
    selected(row, index) {
      if (row.type === 'task') {
        if (row.status == '1') {
          return true
        }
        return false
      } else {
        return false // 不可选择
      }
    },
    /** 生成编号 */
    createCode() {
      const code = 'CHANGE_ORDER_RULE'
      const queryCodeParams = {}
      queryCodeParams.flowCode = ''
      queryCodeParams.contractTypeCode = ''
      createCode(code, queryCodeParams).then((response) => {
        this.form.changeCode = response.data
      })
    },
    goBack() {
      this.$emit('close')
    },
    searchTask() {
      getTaskJson(this.form.contractId).then((response) => {
        this.taskData = response.data
      })
    },
    getTaskStatus(status) {
      if (status == '0') {
        return '预创建'
      } else if (status == '1') {
        return '未完成'
      } else if (status == '2') {
        return '已完成'
      } else if (status == '3') {
        return '已关闭'
      } else if (status == '4') {
        return '已挂起'
      }
    },
    handleSelectionChange(val) {
      this.form.selectedTask = val
    },
    /** 查看合同明细 */
    handleContractView() {
      this.$refs.triggerContractDialog.show(this.form.contractId)
    },
    submitForm() {
      // 验证动态表单
      this.$refs.dynamicForm.$refs.generateForm
        .getData(true)
        .then((data) => {})
      this.$refs['form'].validate((valid) => {
        if (valid) {
          const that = this
          // 验证动态表单
          this.$refs.dynamicForm.$refs.generateForm
            .getData(true)
            .then((data) => {
              // 封装动态表单字段;
              const form = that.$refs.dynamicForm.getForm()
              that.form.extForm = JSON.stringify(form)
              that.form.extData = JSON.stringify(data)
              that.form.stampType = JSON.stringify(that.form.stampTypeArray)
              that.form.uploadFile = JSON.stringify(that.form.uploadFileArray)

              // 提交数据
              addChangeForm(that.form).then((res) => {
                that.$modal.msgSuccess('申请变更成功')
                this.$emit('refresh')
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
    changeAmount() {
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
    },
    getWorkflowName(code, type) {
      request({
        url: `/workflow/designer/getWorkflowName/` + code,
        method: 'get'
      }).then((res) => {
        if (type == 'change') {
          this.form.instanceDefKeyName = res.data.fullName
        }
      })
    },
    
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
