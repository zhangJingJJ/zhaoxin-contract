<template>
  <el-dialog
    :title="title"
    :close-on-click-modal="false"
    class="Jdialog Jdialog_center transfer-dialog"
    lock-scroll
    append-to-body
    v-bind="$attrs"
    width="800px"
    :modal-append-to-body="false"
    v-on="$listeners"
    @open="onOpen"
  >
    <credentialTransfer
      v-if="type == 'qualification'"
      ref="transfer"
      v-model="selectedData"
      :loading="loading"
      :tree-data="treeData"
      :type="type"
      @updateKey="updateKey"
    />
    <span slot="footer" class="dialog-footer">
      <el-button @click="closeTransfer">取消</el-button>
      <el-button type="primary" @click="confirm">确认</el-button>
    </span>
  </el-dialog>
</template>

<script>
import transfer from '@/components/Transfer'
import credentialTransfer from '@/components/Transfer/credentialTransfer'
import request from '@/utils/request'

export default {
  name: 'CredentialTransfer',
  components: { transfer, credentialTransfer },
  props: {
    value: {
      type: Array,
      default: () => []
    },
    type: {
      type: String,
      default: 'user'
    },
    title: {
      type: String,
      default: '组织机构'
    }
  },
  data() {
    return {
      loading: false,
      treeData: [],
      selectedData: [],
      searchKey: ''
    }
  },
  methods: {
    onOpen() {
      this.dataInit()
    },
    closeTransfer() {
      this.$emit('update:visible', false)
    },
    confirm() {
      this.$emit('confirm', this.selectedData)
      this.closeTransfer()
    },
    async updateKey(key) {
      this.searchKey = key;
      this.loading = true
      let res = null
      try {
        if (this.type == 'qualification') {
          res = await request({
            url: '/conf/treeSelect/qualificationSelect',
            method: 'get',
            params:{key: this.searchKey}
          })
        } 
        this.treeData = res.data
        this.loading = false
      } catch (error) {
        this.loading = false
      }
    },
    async dataInit() {
      this.loading = true
      this.searchKey = '';
      this.selectedData = []
      this.$nextTick(() => {
        this.$refs.transfer && (this.$refs.transfer.filterText = '')
      })
      let res = null
      if (this.type == 'qualification') {
        res = await request({
          url: '/conf/treeSelect/qualificationSelect',
          method: 'get',
          params:{key: this.searchKey}
        })
      } 
      this.treeData = res.data
      this.selectedData = this.value
      this.loading = false
    }
  }
}
</script>
