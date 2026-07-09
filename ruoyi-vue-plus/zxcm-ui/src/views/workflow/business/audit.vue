<template>
  <div class="flow-form">
    <el-form
      ref="form"
      v-loading="pageLoading"
      :model="form"
      label-width="100px"
      label-position="top"
    >
      <h3>合同文件:</h3>
      <el-row>
        <el-col :span="12">
          <el-form-item label="合同正文及附件" label-width="200">
            <div style="height:16px;line-height:16px;">文件版本：<b>({{ contractInfo.fileGroupsVersionName }})</b></div>

            <el-table :data="contractInfo.fileGroupJson">
              <el-table-column
                prop="name"
                label="文件名"
                width="250"
                align="left"
              >
                <template slot-scope="scope">
                  <div style="cursor: pointer" @click="showContractDoc(scope.row.uid)">
                    {{ scope.row.name }}
                  </div>
                </template>
              </el-table-column>
              <el-table-column label="文件类型" width="120" align="center">
                <template slot-scope="scope">
                  <el-tag v-if="scope.row.type == 0" size="mini">正文</el-tag>
                  <el-tag
                    v-if="scope.row.type == 1"
                    size="mini"
                    type="success"
                  >附件</el-tag>
                </template>
              </el-table-column>
              <el-table-column label="是否协同" width="120" align="center">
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
              <el-table-column label="操作" width="120" align="center">
                <template slot-scope="scope">
                  <el-button
                    type="text"
                    @click="showContractDoc(scope.row.uid)"
                  >查看</el-button>
                </template>
              </el-table-column>
            </el-table>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="审批附件（无需用印）" label-width="200">
            <div style="height:16px;" />
            <el-table :data="form.uploadFileArray">
              <el-table-column
                prop="name"
                label="文件名"
                width="250"
                align="left"
              >
                <template slot-scope="scope">
                  <div style="cursor: pointer" @click="showDoc(scope.row.uid)">
                    {{ scope.row.name }}
                  </div>
                </template>
              </el-table-column>
              <el-table-column label="文件类型" width="120" align="center">
                <template slot-scope="scope">
                  <el-tag size="mini" type="success">附件</el-tag>
                </template>
              </el-table-column>
              <el-table-column label="操作" width="120" align="center">
                <template slot-scope="scope">
                  <el-button
                    size="mini"
                    type="text"
                    icon="el-icon-edit"
                    @click="showDoc(scope.row.uid)"
                  >查看</el-button>
                </template>
              </el-table-column>
            </el-table>
          </el-form-item>
        </el-col>
      </el-row>

      <h3 v-if="this.form.relatedContractId">关联合同:</h3>
      <div v-if="this.form.relatedContractId" class="applyForm">
        <table class="table-fixed" cellspacing="0">
          <tr>
            <td class="tdLabel" style="width：15%" >关联类型</td>
            <td style="width: 35%" >
              <el-form-item>
              {{ selectDictLabels(dict.type.relate_type, form.relatedType) }}
              </el-form-item>
            </td>
            <td class="tdLabel" width="15%">关联合同</td>
            <td width="35%">
              <el-form-item>
                <el-link
                  :underline="false"
                  type="primary"
                  @click="handleContractView"
                >{{ form.relatedContractName }}</el-link>
              </el-form-item>
            </td>
          </tr>
        </table>
      </div>
      <h3>基本信息:</h3>
      <div class="applyForm">
        <merchant ref="merchant" />
        <table class="table-fixed" cellspacing="0">
          <!-- <tr>
            <td class="tdLabel" width="15%">签约主体</td>
            <td width="35%">
              <el-form-item label="签约主体" prop="subjectsArray">
                {{ form.subjectNames }}
              </el-form-item>
            </td>
            <td class="tdLabel" width="15%">合作方</td>
            <td width="35%">
              <el-form-item label="合作方" prop="partnersArray">
                {{ form.partnerNames }}
              </el-form-item>
            </td>
          </tr> -->
          <tr>
            <td class="tdLabel" style="width：15%">合同名</td>
            <td style="width: 35%">
              <el-form-item label="合同名" prop="contractName">
                {{ form.contractName }}
              </el-form-item>
            </td>
            <td class="tdLabel" style="width：15%">合同编号</td>
            <td style="width: 35%">
              <el-form-item label="合同名" prop="contractCode">
                {{ contractInfo.contractCode }}
              </el-form-item>
            </td>
          </tr>
          <tr>
            <td class="tdLabel" style="width：15%">收支类型</td>
            <td style="width: 35%">
              <el-form-item label="收支类型" prop="inouttype">
                {{ showDict(dict.type.CONTRACT_IN_OUT_CASH, form.inouttype) }}
              </el-form-item>
            </td>
            <td class="tdLabel" style="width：15%">合同金额（含税）</td>
            <td style="width: 35%">
              <el-form-item label="合同金额" prop="amount">
                <span>
                {{ moneyFormat(form.amount) }}
                {{ showDict(dict.type.CONTRACT_CURRENCY, form.currency) }}</span>
                
                <span style="margin-left:10px;color: #ff6060">大写：{{chinese}}</span>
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
            <td class="tdLabel" style="width：15%">生效时间</td>
            <td style="width: 35%">
              <el-form-item label="生效时间" prop="effectiveTime">
                {{ parseTime(form.effectiveTime, "{y}-{m}-{d}") }}
              </el-form-item>
            </td>
            <td class="tdLabel" style="width：15%">截止时间</td>
            <td style="width: 35%">
              <el-form-item label="截止时间" prop="endTime">
                <span v-if="form.endTimeType == 'open'">无固定期限</span>
                {{ parseTime(form.endTime, "{y}-{m}-{d}") }}
              </el-form-item>
            </td>
          </tr>
          <tr>
            <td class="tdLabel" style="width：15%">印章类型</td>
            <td style="width: 35%">
              <el-form-item label="印章类型" prop="stampTypeArray">
                {{ showDictArray(dict.type.SEAL_TYPE, form.stampTypeArray) }}
              </el-form-item>
            </td>
            <td class="tdLabel" style="width: 15%">&nbsp;</td>
            <td style="width: 35%" />
            <!-- <td class="tdLabel" style="width：15%">盖章顺序</td>
            <td style="width: 35%">
              <el-form-item label="盖章顺序" prop="stampOrder">
                {{ showDict(dict.type.CONTRACT_STAMP_ORDER, form.stampOrder) }}
              </el-form-item>
            </td> -->
          </tr>
          <tr>
            <td class="tdLabel" width="15%">合同摘要</td>
            <td width="35%">
              <el-form-item label="合同摘要" prop="remarks">
                {{ form.remarks }}
              </el-form-item>
            </td>
            <td class="tdLabel" style="width: 15%">
              <el-form-item>
              </el-form-item>
            </td>
            <td>
              <el-form-item>
              </el-form-item>
            </td>
          </tr>
          <!-- <tr>
            <td class="tdLabel" style="width：15%">
              <el-form-item>
                是否为公司模板
              </el-form-item>
            </td>
            <td style="width: 35%">
              <dict-tag
                :options="dict.type.sys_yes_no"
                :value="form.isTemplate"
              />
            </td>
            <td class="tdLabel" style="width：15%">账期</td>
            <td style="width: 35%">
              <el-form-item>
                {{ form.moneyPeriod }}
              </el-form-item>
            </td>
          </tr> -->

          <!-- <tr>
            <td class="tdLabel" style="width：15%">是否自动续签</td>
            <td style="width: 35%">
                <dict-tag
                  :options="dict.type.sys_yes_no"
                  :value="form.renewal"
                />
            </td>
            <td class="tdLabel" style="width：15%"></td>
            <td></td>
          </tr>
          <tr v-if="form.renewal == 'Y'">
            <td class="tdLabel" style="width：15%">
                <el-form-item>
                    续签条款
                </el-form-item>
            </td>
            <td style="width: 35%">
                <el-form-item>
                {{ form.renewalText }}
                </el-form-item>
            </td>
            <td class="tdLabel" style="width：15%">
            </td>
            <td></td>
          </tr> -->
        </table>
      </div>
      <h3>发起人信息:</h3>
      <div class="applyForm" style="">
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
              <el-form-item>
                {{ form.applyDeptName }}
              </el-form-item>
            </td>
          </tr>
        </table>
      </div>
      <h3>审批流转记录:</h3>
      <recordList :list="recordList" />
    </el-form>
    <contractInfo-dialog ref="triggerContractDialog" />
  </div>
</template>
<script>
import recordList from '../form/RecordList'
import request from '@/utils/request'
import { mapGetters } from 'vuex'
import contractInfoDialog from '@/views/components/BizDialog/ContractInfoDialog/index.vue'
import merchant from '@/views/contract/contractDraft/merchant'
import {getAmountChinese} from '@/utils/activiti'
export default {
  components: { contractInfoDialog, recordList, merchant },
  props: ['conf', 'recordList'],
  dicts: [
    'CONTRACT_CURRENCY',
    'SEAL_TYPE',
    'CONTRACT_IN_OUT_CASH',
    'CONTRACT_STAMP_ORDER',
    'INVOICE_TYPE',
    'sys_yes_no',
    'relate_type'
  ],
  data() {
    return {
      pageLoading: false,
      contractInfo: {},
      auditForm: {},
      // 表单参数
      form: {
        contractId: undefined,
        contractTypeId: undefined,
        currency: 'CNY',
        applyUserId: undefined,
        applyDept: undefined,
        applyUserName: undefined,
        applyDeptName: undefined,
        stampTypeArray: [],
        contractName: undefined,
        amount: 0,
        instanceDefKey: '',
        instanceDefKeyName: ''
      }
    }
  },
  computed: {
    ...mapGetters(['userInfo']),
    reviseEnable() {
      return this.$store.state.settings.reviseEnable
    },
    chinese(){
      return getAmountChinese(this.form.amount) 
    }
  },
  mounted() {},
  created() {
    this.init()
  },
  methods: {
    parseJson(value, fallback) {
      if (value === undefined || value === null || value === '') {
        return fallback
      }
      if (typeof value !== 'string') {
        return value
      }
      try {
        return JSON.parse(value)
      } catch (e) {
        return fallback
      }
    },
    parseJsonArray(value) {
      const result = this.parseJson(value, [])
      return Array.isArray(result) ? result : []
    },
    parseMerchant(value) {
      const result = this.parseJson(value, { sfs: [], cfs: [] })
      return result && typeof result === 'object'
        ? Object.assign({ sfs: [], cfs: [] }, result)
        : { sfs: [], cfs: [] }
    },
    init() {
      this.pageLoading = true
      request({
        url: `/contract/contractDetail/audit`,
        method: 'get',
        params: { instanceId: this.conf.instanceId, contractId: this.conf.contractId }
      }).then((res) => {
        this.pageLoading = false
        const data = res.data || {}
        const form = data.form || {}
        const draft = data.draft || {}
        const draftFiles = data.files || data.draftFiles || {}

        this.form = form
        this.form.applyUserName = data.applyUser
        this.form.uploadFileArray = this.parseJsonArray(form.uploadFile)
        this.form.stampTypeArray = this.parseJsonArray(form.stampType)

        // 初始化文件
        this.contractInfo = Object.assign({}, draft, {
          fileGroupJson: this.parseJsonArray(draftFiles.fileGroupsJson),
          fileGroupsVersionName: draftFiles.fileGroupsVersionName || draft.fileGroupsVersionName,
          coordinationStatus: draftFiles.coordinationStatus === undefined
            ? draft.coordinationStatus
            : draftFiles.coordinationStatus
        })

        if (this.$refs.merchant) {
          this.$refs.merchant.setReadonly(true)
          this.$refs.merchant.setValue(this.parseMerchant(form.merchant || draft.merchant))
        }

      })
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
    showDoc(file) {
      const pathInfo = this.$router.resolve({
        path: '/fileView',
        query: { id: this.contractInfo.id, file: file }
      })
      window.open(pathInfo.href, '_document')
    },
    showContractDoc(fileId) {
      const pathInfo = this.$router.resolve({
        path: '/contractFileView',
        query: { id: this.contractInfo.id, file: fileId }
      })
      window.open(pathInfo.href, '_document')
    },
    inouttypeChange(data) {
      if (data == '0') {
        this.form.amount = '0'
        this.$refs.moneyInput.init(this.form.amount)
      }
    },
    goBack() {
      this.$emit('close')
    },
    /** 查看关联合同明细 */
    handleContractView() {
      this.$refs.triggerContractDialog.show(this.form.relatedContractId)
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
  .table-fixed {
    width: 100%;
    table-layout: fexed;
  }
}
</style>
