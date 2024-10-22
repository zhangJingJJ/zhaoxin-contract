<template>
  <div>
    <changeView ref="changeView" />
  </div>
</template>
<script>
import {
  getChangeFormByInstanceId
} from '@/api/contract/changeForm'
import { mapGetters } from 'vuex'
import changeView from '@/views/contract/changeForm/view'
export default {
  components: { changeView },
  props: ['conf', 'recordList'],
  dicts: [
  ],
  data() {
    return {
      pageLoading: false,
      activeSeal: [0],
      sealList: [],
      contractInfo: {
        auditForm: {}
      },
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
        changeType: '1'
      }
    }
  },
  computed: {
    ...mapGetters(['userInfo'])
  },
  created() {
    // 通过instanceId，查询contractId和changeId
    this.init(this.conf.instanceId)
  },
  methods: {
    init(instanceId) {
      this.pageLoading = true
      this.form.stopTaskFlag = '0'

      getChangeFormByInstanceId(instanceId).then((response) => {
        response.data.contract.contractfileGroupJson = JSON.parse(
          response.data.contract.fileGroup
        )
        response.data.contract.contractTypeArray = JSON.parse(
          response.data.contract.contractType
        )
        this.contractInfo = response.data.contract
        this.form.inouttype = this.contractInfo.inouttype
        this.pageLoading = false

        this.form.amount = response.data.form.amount
        this.form.contractId = response.data.contract.id
        this.form.currency = response.data.form.currency
        this.form.endTime = response.data.form.endTime
        this.form.changeReason = response.data.form.changeReason
        this.form.changeCode = response.data.form.changeCode
        this.form.changeType = response.data.form.changeType
        this.form.uploadFileArray = JSON.parse(response.data.form.uploadFile)
        this.form.stampTypeArray = JSON.parse(response.data.form.stampType)
        this.form.stampFlag = response.data.form.stampFlag
        this.form.changeStatus = response.data.form.changeStatus
        this.form.applyUserName = response.data.form.applyUserName
        this.form.applyDeptName = response.data.form.applyDeptName
        this.form.tax = response.data.form.tax
        this.form.taxAmount = response.data.form.taxAmount
        this.form.invoiceType = response.data.form.invoiceType
        this.form.excludeTaxAmount = response.data.form.excludeTaxAmount
        this.sealList = response.data.form.sealDetail

        this.$refs.changeView.setContractInfo(this.contractInfo)
        this.$refs.changeView.initForm(this.form, instanceId, response.data.form.form, response.data.form.extData, false)
        this.$refs.changeView.setHasAudit(false)
        this.$refs.changeView.setRecordList(this.recordList)
      })
    }
  }
}
</script>
