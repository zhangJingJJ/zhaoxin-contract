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
    <deptTransfer
      v-if="type == 'dept'"
      ref="transfer"
      v-model="selectedData"
      :loading="loading"
      :tree-data="treeData"
      :type="type"
    />
    <transfer
      v-else
      ref="transfer"
      v-model="selectedData"
      :loading="loading"
      :tree-data="treeData"
      :type="type"
      :selectNum="selectNum"
    />
    <span slot="footer" class="dialog-footer">
      <el-button @click="closeTransfer">取消</el-button>
      <el-button type="primary" @click="confirm">确认</el-button>
    </span>
  </el-dialog>
</template>

<script>
import transfer from '@/components/Transfer'
import deptTransfer from '@/components/Transfer/deptTransfer'
import request from '@/utils/request'

export default {
  name: 'OrgTransfer',
  components: { transfer, deptTransfer },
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
    },
    selectNum: {
      type: Number,
      default: undefined
    }
  },
  data() {
    return {
      loading: false,
      treeData: [],
      selectedData: []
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
      if (this.selectNum && this.selectedData.length > this.selectNum) {
        this.$message.error(`最多选择${this.selectNum}个数据`)
        return
      }
      this.$emit('confirm', this.selectedData)
      this.closeTransfer()
    },
    async dataInit() {
      this.loading = true
      this.selectedData = []
      this.$nextTick(() => {
        this.$refs.transfer && (this.$refs.transfer.filterText = '')
      })
      let res = null
      if (this.type == 'role') {
        res = await request({
          url: '/conf/treeSelect/roleSelect',
          method: 'get'
        })
      } else if (this.type == 'dept') {
        res = await request({
          url: '/conf/treeSelect/deptSelect',
          method: 'get',
          params: {onlyDept:"false"},
        })
      } else {
        res = await request({
          url: '/conf/treeSelect/userSelect',
          method: 'get'
        })
      }
      this.treeData = res.data
      this.selectedData = this.value
      this.loading = false
    }
  }
}
</script>
