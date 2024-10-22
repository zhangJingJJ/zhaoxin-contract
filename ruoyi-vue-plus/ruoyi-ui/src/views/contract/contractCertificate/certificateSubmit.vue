<template>
  <el-dialog
    :title="title"
    :visible.sync="sealOpen"
    width="1000px"
    height="500px"
    append-to-body
    :close-on-click-modal="false"
    class="Jdialog Jdialog_center"
  >
    <div class="form-header-custom">
      <span class="form-header-title">待我处理</span>
    </div>
    <el-table :data="sealDetailed" border style="width: 100%">
      <el-table-column
        label="我方主体"
        align="center"
        prop="signingSubjectName"
        width="280"
      />
      <el-table-column
        label="资质类型"
        align="center"
        prop="certificateType"
      >
        <template slot-scope="scope">
          <dict-tag
            :options="dict.type.CERTIFICATE_TYPE"
            :value="scope.row.certificateType"
          />
        </template>
      </el-table-column>
      <el-table-column
        label="申请时间"
        align="center"
        prop="createTime"
        width="150"
      >
        <template slot-scope="scope">
          <span>{{
            parseTime(scope.row.createTime, "{y}-{m}-{d} {h}:{i}:{s}")
          }}</span>
        </template>
      </el-table-column>
      <el-table-column label="已确认" align="center" prop="certificateSignStatus">
        <template slot-scope="scope">
          <dict-tag
            :options="dict.type.CONTRACT_SEAL_STATUS"
            :value="scope.row.certificateSignStatus"
          />
        </template>
      </el-table-column>
    </el-table>
    <!-- </JTable> -->
    <div slot="footer" class="dialog-footer">
      <el-button
        :loading="buttonLoading"
        type="primary"
        @click="applyStampPass"
      >确认</el-button>
      <el-button :loading="buttonLoading" @click="applyStampRefuse">拒绝</el-button>
    </div>
  </el-dialog>
</template>
<script>
import {
  getSealDetailed,
  applyStampPass,
  applyStampRefuse
} from '@/api/contract/contractCertificate'
export default {
  dicts: ['CERTIFICATE_TYPE', 'CONTRACT_SEAL_STATUS'],
  data() {
    return {
      sealOpen: false,
      title: '资质申请详情',
      sealDetailed: [],
      sealDetailedOther: [],
      openId: undefined,
      buttonLoading: false
    }
  },
  methods: {
    init(row) {
      this.sealOpen = true
      this.title = '资质申请详情'
      this.openId = row.id
      this.sealDetailed = []
      this.sealDetailedOther = []
      getSealDetailed(row.id).then((response) => {
        this.sealDetailed = response.data.my
        // this.sealDetailedOther = response.data.other;
      })
    },
    applyStampPass() {
      this.buttonLoading = true
      applyStampPass({ id: this.openId }).then((response) => {
        this.$modal.msgSuccess('确认成功')
        this.sealOpen = false
        this.openId = undefined
        this.buttonLoading = false
        this.$emit('refresh')
      }).catch(() => {
        this.buttonLoading = false
      })
    },
    applyStampRefuse() {
      this.buttonLoading = true
      this.$prompt('', '请输入拒绝原因', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        inputPlaceholder: '请输入拒绝原因',
        inputType: 'text',
        inputValidator: (value) => {
          if (!value) {
            return false
          }
          return !(value.length > 500)
        },

        inputErrorMessage: '拒绝原因是必填内容，且小于500字'
      })
        .then(({ value }) => {
          var data = {
            id: this.openId,
            sealSignRefuseReason: value
          }
          applyStampRefuse(data).then((response) => {
            this.$modal.msgSuccess('拒绝成功')
            this.sealOpen = false
            this.openId = undefined
            this.buttonLoading = false
            this.$emit('refresh')
          })
        })
        .catch(() => {
          this.buttonLoading = false
        //   this.$message({
        //     type: "info",
        //     message: "取消输入",
        //   });
        })
    }
  }
}
</script>
<style lang="scss" scoped>
.form-header-custom {
  display: flex;
  justify-content: space-between;
  align-items: center;
  border-bottom: 1px solid #dcdfe6;
  .form-header-title {
    display: inline-block;
    padding: 10px 0;
    font-size: 16px;
    font-weight: 600;
  }
}
</style>
