<template>
  <el-dialog
    :title="pageTitle"
    :close-on-click-modal="false"
    :close-on-press-escape="false"
    :visible.sync="visible"
    lock-scroll
    append-to-body
    class="Jdialog Jdialog_center transfer-dialog"
    width="800px"
  >
    <transfer
      ref="transfer"
      v-model="dataForm.userIds"
      :loading="loading"
      :tree-data="treeData"
      type="user"
    />
    <span slot="footer" class="dialog-footer">
      <el-button @click="visible = false">取消</el-button>
      <el-button type="primary" :loading="btnLoading" @click="dataFormSubmit()">
        确认</el-button>
    </span>
  </el-dialog>
</template>
<script>

import { getUserRelationList, createUserRelation } from '@/api/system/position'
import transfer from '@/components/Transfer'
import request from '@/utils/request'

export default {
  components: { transfer },
  data() {
    return {
      visible: false,
      loading: false,
      btnLoading: false,
      pageTitle: '',
      dataForm: {
        objectId: '',
        objectType: '',
        userIds: []
      },
      treeData: [],
      selectedData: []
    }
  },
  methods: {
    init(id, fullName, type) {
      this.visible = true
      this.dataForm.objectId = id
      this.dataForm.objectType = type
      this.dataForm.userIds = [];
      this.loading = true
      this.$nextTick(() => {
        this.$refs.transfer && (this.$refs.transfer.filterText = '')
        if (type === 'Position') {
          this.pageTitle = '岗位成员' + '- ' + fullName
        } else if (type === 'Role') {
          this.pageTitle = '角色成员' + ' - ' + fullName
        }
        request({
          url: '/conf/treeSelect/userSelect',
          method: 'get'
        }).then(res => {
          this.treeData = res.data
          getUserRelationList(this.dataForm.objectId).then(res => {
            if (res.data.length > 0) {
              res.data.forEach(element => {
                element.id = element.userId
              })
            }
            this.dataForm.userIds = res.data

            this.loading = false
          })
        })
      })
    },
    dataFormSubmit() {
      this.btnLoading = true
      createUserRelation(this.dataForm).then(res => {
        this.$message({
          message: res.msg,
          type: 'success',
          duration: 1500,
          onClose: () => {
            this.visible = false
            this.btnLoading = false
          }
        })
      }).catch(() => {
        this.btnLoading = false
      })
    }
  }
}
</script>
