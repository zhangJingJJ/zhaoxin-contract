<template>
  <div class="flow-form">
    <el-form
      ref="form"
      v-loading="pageLoading"
      :model="form"
      label-width="100px"
      label-position="top"
    >
      <h3 v-if="!isDialog">合同信息:</h3>
      <el-row v-if="!isDialog" :gutter="20">
        <el-col :span="8">
          <el-button
            type="primary"
            size="mini"
            @click="handleContractView"
          >查看合同信息</el-button>
          <el-button
            v-if="hasAudit"
            type="primary"
            size="mini"
            @click="showAudit"
          >查看审批记录</el-button>
        </el-col>
      </el-row>

      <h3>
        基本信息:
        <el-tag v-if="form.changeStatus == '0'" type="info">拟定中</el-tag>
        <el-tag v-if="form.changeStatus == '2'" type="warning">已作废</el-tag>
        <el-tag v-if="form.changeStatus == '3'">审批中</el-tag>
        <el-tag v-if="form.changeStatus == '4'">待签署</el-tag>
        <el-tag v-if="form.changeStatus == '5'">已签署</el-tag>
        <el-tag v-if="form.changeStatus == '8'" type="success">已结束</el-tag>
      </h3>
      <div class="applyForm">
        <table style="width: 100%" cellspacing="0">
          <tr>
            <td class="tdLabel" style="width：15%">变更单编号</td>
            <td style="width: 35%">
              <el-form-item label="变更单编号" prop="subjectsArray">
                {{ form.changeCode }}
              </el-form-item>
            </td>
            <td class="tdLabel" style="width: 15%">合同编号</td>
            <td style="width: 35%">
              <el-form-item label="合同编号" prop="contractCode">
                {{ contractInfo.contractCode }}
              </el-form-item>
            </td>
          </tr>
          <tr>
            <td class="tdLabel" style="width：15%">合同名</td>
            <td style="width: 35%">
              <el-form-item label="合同名" prop="contractName">
                {{ contractInfo.contractName }}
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
            <td class="tdLabel" style="width：15%">变更类型</td>
            <td style="width: 35%">
              <el-form-item label="变更类型" prop="changeType">
                {{ showDict(dict.type.CONTRACT_CHANGE_TYPE, form.changeType) }}
              </el-form-item>
            </td>
            <td class="tdLabel" style="width: 15%">变更文件是否已签署</td>
            <td>
              <el-form-item label="变更文件是否已签署">
                <span v-if="form.stampFlag == 0">否</span>
                <span v-if="form.stampFlag == 1">是</span>
              </el-form-item>
            </td>
          </tr>
          <tr>
            <td class="tdLabel" style="width：15%">
              <el-form-item>
                印章类型
              </el-form-item>
            </td>
            <td style="width: 35%">
              <el-form-item
                v-if="form.stampFlag == '0'"
                label="印章类型"
                prop="stampTypeArray"
              >
                {{ showDictArray(dict.type.SEAL_TYPE, form.stampTypeArray) }}
              </el-form-item>
            </td>
            <td class="tdLabel" style="width：15%" />
            <td />
          </tr>
          <tr>
            <td class="tdLabel" style="width：15%">变更后文件</td>
            <td colspan="1">
              <el-form-item
                label="变更后文件"
                label-width="200"
                prop="uploadFileArray"
              >
                <FileUploadView
                  v-model="form.uploadFileArray"
                  upload-module="change"
                  :limit="10"
                  :file-type="fileType"
                  :file-size="70"
                  style="width: 100%"
                  disabled
                />
              </el-form-item>
            </td>
            <td class="tdLabel" />
            <td />
          </tr>
          <tr>
            <td class="tdLabel" style="width：15%">变更事由</td>
            <td>
              <el-form-item label="变更事由" prop="changeReason">
                {{ form.changeReason }}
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
                  {{ showDict(dict.type.CONTRACT_IN_OUT_CASH, form.inouttype) }}
                </el-form-item>
              </td>
              <td class="tdLabel" style="width: 15%">合同金额（含税）</td>
              <td>
                <el-form-item label="合同金额" prop="amount">
                  {{ moneyFormat(form.amount) }}
                  {{ showDict(dict.type.CONTRACT_CURRENCY, form.currency) }}
                </el-form-item>
              </td>
            </tr>
            <tr>
              <td class="tdLabel" style="width: 15%">开票类型</td>
              <td style="width: 35%">
                <el-form-item label="开票类型" prop="invoiceType">
                  <dict-tag
                    :options="dict.type.INVOICE_TYPE"
                    :value="form.invoiceType"
                  />
                </el-form-item>
              </td>
              <td class="tdLabel" style="width: 15%">税率</td>
              <td style="width: 35%">
                <el-form-item label="税率" prop="tax">
                  {{ form.tax }} %
                </el-form-item>
              </td>
            </tr>
            <tr>
              <td class="tdLabel" style="width: 15%">合同金额（未税）</td>
              <td style="width: 35%">
                <el-form-item label="结算金额（未税）" prop="excludeTaxAmount">
                  {{ moneyFormat(form.excludeTaxAmount) }}
                </el-form-item>
              </td>
              <td class="tdLabel" style="width: 15%">增值税额</td>
              <td style="width: 35%">
                <el-form-item label="增值税额" prop="taxAmount">
                  {{ moneyFormat(form.taxAmount) }}
                </el-form-item>
              </td>
            </tr>
            <tr>
              <td class="tdLabel" style="width: 15%">
                <el-form-item>
                  截止时间
                </el-form-item></td>
              <td>
                <el-form-item label="截止时间" prop="endTime">
                  {{ parseTime(form.endTime, "{y}-{m}-{d}") }}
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
      <h3>发起人信息:</h3>
      <div class="applyForm">
        <table style="width: 100%" cellspacing="0">
          <tr>
            <td class="tdLabel" style="width：15%">申请人</td>
            <td style="width: 35%">
              <el-form-item label="申请人" prop="applyUserName">
                {{ form.applyUserName }}
              </el-form-item>
            </td>
            <td class="tdLabel" style="width: 15%">申请部门</td>
            <td style="width: 35%">
              <el-form-item label="申请部门" prop="applyDeptName">
                {{ form.applyDeptName }}
              </el-form-item>
            </td>
          </tr>
        </table>
      </div>
      <h3 v-if="showRecord">流转记录:</h3>
      <recordList v-if="showRecord" :list="recordList" />
    </el-form>
    <contractInfoDialog ref="triggerContractDialog" />
    <auditDialog ref="auditDialog" />
  </div>
</template>
<script>
import { getContractType } from '@/api/conf/contractType'
import FileUploadView from '@/components/FileUploadContract/view'
import auditDialog from '@/views/workflow/form/AuditDialog.vue'
import dynamicForm from '@/views/components/dynamicForm'
import { mapGetters } from 'vuex'
import { getTaskJson } from '@/api/contract/fulfilTask'
import recordList from '@/views/workflow/form/RecordList'

export default {
  components: {
    dynamicForm,
    auditDialog,
    contractInfoDialog: () =>
      import('@/views/components/BizDialog/ContractInfoDialog/index.vue'),
    FileUploadView,
    recordList
  },
  dicts: [
    'CONTRACT_CURRENCY',
    'SEAL_TYPE',
    'CONTRACT_IN_OUT_CASH',
    'CONTRACT_STAMP_ORDER',
    'CONTRACT_CHANGE_TYPE',
    'CONTRACT_SEAL_STATUS',
    'INVOICE_TYPE'
  ],
  data() {
    return {
      pageLoading: true,
      sealList: [],
      contractInfo: {
        auditForm: {}
      },
      fileType: ['doc', 'xls', 'docx', 'xlsx', 'pdf', 'png', 'jpg', 'jpeg'],
      instanceId: '',
      subjectsLoading: false,
      subjectsOptions: [],
      partnerLoading: false,
      partnerOptions: [],
      projectLoading: false,
      projectOptions: [],
      // 履约类型树选项
      contractType: [],
      // 表单参数
      form: {},
      isDialog: true,
      hasAudit: true,
      recordList: [],
      showRecord: false
    }
  },
  computed: {
    ...mapGetters(['userInfo'])
  },
  mounted() {
    this.getContractType()
  },
  methods: {
    setContractInfo(contractInfo) {
      this.contractInfo = contractInfo
    },
    setHasAudit(hasAudit) {
      this.hasAudit = hasAudit
    },
    setRecordList(data) {
      this.showRecord = true
      this.recordList = data
    },
    initForm(form, instanceId, extForm, extData, isDialog) {
      this.form = form
      this.instanceId = instanceId
      // 初始化 审批表扩展数据
      this.$refs.dynamicForm.init(extForm)
      this.$refs.dynamicForm.setData(JSON.parse(extData))
      this.$refs.dynamicForm.setDisabled(true)
      this.isDialog = isDialog
      this.pageLoading = false
    },
    showDict(dictType, dictValue) {
      return this.selectDictLabel(dictType, dictValue)
    },
    showDictArray(dictType, dictValues) {
      var result = ''
      dictValues.forEach((dictValue, index) => {
        result += this.selectDictLabel(dictType, dictValue) + '、'
      })
      return result.substring(0, result.length - 1)
    },
    showAudit() {
      const data = {
        processDefinitionKey: '',
        instanceId: this.instanceId,
        taskId: '',
        taskDefKey: '',
        flowType: 'change'
      }
      this.$nextTick(() => {
        this.formVisible = true
        this.$nextTick(() => {
          this.$refs.auditDialog.init(data)
        })
      })
    },
    getContractType() {
      getContractType().then((response) => {
        this.contractType = response.data
      })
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
    /** 查看合同明细 */
    handleContractView() {
      this.$refs.triggerContractDialog.show(this.form.contractId)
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
