<template>
  <div>
    <div class="btns" style="margin-top: 10px">
      <el-button
        v-if="contract.contractStock == '0'"
        size="small"
        type="primary"
        :loading="isSubmit || !pluginLoaded"
        @click="onCheckAudit"
      >提交审批</el-button>
      <el-button
        v-if="contract.contractStock == '1'"
        size="small"
        type="primary"
        :loading="isSubmit || !pluginLoaded"
        @click="onCheckAudit"
      >提交合同</el-button>
      <el-button
        v-show="contract.contractTemplateId && templateMergeEnable == 'true'"
        size="small"
        type="primary"
        :loading="isSubmit || !pluginLoaded"
        @click="merge"
      >文档合成</el-button>
      <el-button size="small" @click="goBack">返回编辑</el-button>
    </div>
    <div style="">
      <officeEdit
        ref="officeEdit"
        office-height="calc(100vh - 140px)"
        @officeLoaded="pluginLoaded = true"
      />
    </div>
  </div>
</template>
<script>
import officeEdit from '@/views/components/wps/templateMerge'
import { beginAudit, getContractMergeData } from '@/api/contract/contractAudit'
export default {
  name: 'ContractInfo',
  components: {
    officeEdit
  },
  data() {
    return {
      activeTab: 0,
      contract: {},
      isSubmit: false,
      pluginLoaded: false,
      mergeData: [],
      arrid: []
    }
  },
  computed: {
    templateMergeEnable() {
      return this.$store.state.settings.templateMergeEnable
    }
  },
  mounted() {},
  methods: {
    onCheckAudit() {
      if (this.$refs.onlyoffice) {
        this.$refs.officeEdit.$refs.onlyoffice.forceSave()
      }

      this.auditSubmit()
    },
    getDocMergeData() {
      getContractMergeData(this.contract.id).then((res) => {
        this.mergeData = res.data
      })
    },
    merge() {
      this.$refs.officeEdit.$refs.onlyoffice.mergeData(this.mergeData)

      const loading = this.$loading({
        lock: true,
        text: '文档合成中',
        spinner: 'el-icon-loading',
        background: 'rgba(0, 0, 0, 0.5)'
      })
      setTimeout(() => {
        loading.close()
      }, 4000)
    },
    auditSubmit() {
      const that = this
      this.isSubmit = true

      beginAudit({ contractId: this.contract.id })
        .then((res) => {
          if (this.contract.contractStock == '0') {
            that.$modal.msgSuccess('审批发起成功')
            //通知刷新待办
            this.$EventBus.$emit("updateTipCount");
            that.$router.push({
              path: "/contract/contractAudit",
            });
          } else {
            //通知刷新待办
            this.$EventBus.$emit("updateTipCount");
            that.$modal.msgSuccess('保存成功')
          }
          that.$emit('refresh')
          this.isSubmit = false
        })
        .catch(function(reason) {
          that.isSubmit = false
        })
    },
    onEdit() {
      // alert("编辑");
      this.$emit('onEdit')
    },
    loadDoc(contract) {
      this.contract = contract
      this.pluginLoaded = false
      this.$refs.officeEdit.loadContractFile(contract.id, null)
      this.$refs.officeEdit.hideSave()
      this.getDocMergeData()

      // 2秒后不是加载office文档，直接设置为true
      setTimeout(() => {
        if (!this.$refs.onlyoffice) {
          this.pluginLoaded = true
        }
      }, 2000)
    },
    goBack() {
      this.$emit('goBack')
    }
  }
}
</script>
