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
      <span class="form-header-title">待我用印</span>
    </div>
    <el-table :data="sealDetailed" border style="width: 100%">
      <el-table-column
        label="公司名称"
        align="center"
        prop="signingSubjectName"
        width="280"
      />
      <el-table-column
        label="印章类型"
        align="center"
        prop="sealType"
        width="100px"
      >
        <template slot-scope="scope">
          <dict-tag
            :options="dict.type.SEAL_TYPE"
            :value="scope.row.sealType"
          />
        </template>
      </el-table-column>
      <!-- <el-table-column label="印章名称" align="center" prop="sealName" /> -->
      <el-table-column
        label="保管部门"
        align="center"
        prop="custodyDepartmentName"
      />
      <el-table-column label="保管人" align="center" prop="sealStampedName" />
      <el-table-column
        label="用印时间"
        align="center"
        prop="sealUseTime"
        width="150"
      >
        <template slot-scope="scope">
          <span>{{
            parseTime(scope.row.sealUseTime, "{y}-{m}-{d} {h}:{i}:{s}")
          }}</span>
        </template>
      </el-table-column>
      <el-table-column label="是否签署" align="center" prop="sealSignStatus">
        <template slot-scope="scope">
          <dict-tag
            :options="dict.type.CONTRACT_SEAL_STATUS"
            :value="scope.row.sealSignStatus"
          />
        </template>
      </el-table-column>
    </el-table>
    <div class="form-header-custom">
      <span class="form-header-title">其他用印情况</span>
    </div>
    <el-table :data="sealDetailedOther" border style="width: 100%">
      <el-table-column
        label="公司名称"
        align="center"
        prop="signingSubjectName"
        width="280"
      />
      <el-table-column
        label="印章类型"
        align="center"
        prop="sealType"
        width="100px"
      >
        <template slot-scope="scope">
          <dict-tag
            :options="dict.type.SEAL_TYPE"
            :value="scope.row.sealType"
          />
        </template>
      </el-table-column>
      <!-- <el-table-column label="印章名称" align="center" prop="sealName" /> -->
      <el-table-column
        label="保管部门"
        align="center"
        prop="custodyDepartmentName"
      />
      <el-table-column label="保管人" align="center" prop="sealStampedName" />
      <el-table-column
        label="用印时间"
        align="center"
        prop="sealUseTime"
        width="150"
      >
        <template slot-scope="scope">
          <span>{{
            parseTime(scope.row.sealUseTime, "{y}-{m}-{d} {h}:{i}:{s}")
          }}</span>
        </template>
      </el-table-column>
      <el-table-column label="是否签署" align="center" prop="sealSignStatus">
        <template slot-scope="scope">
          <dict-tag
            :options="dict.type.CONTRACT_SEAL_STATUS"
            :value="scope.row.sealSignStatus"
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
      >确认签署</el-button>
      <el-button :loading="buttonLoading" @click="applyStampRefuse">拒绝签署</el-button>
    </div>
  </el-dialog>
</template>
<script>
import {
  listSeal,
  getSealDetailed,
  applyStampPass,
  applyStampRefuse
} from '@/api/contract/seal'
export default {
  dicts: ['SEAL_TYPE', 'CONTRACT_SEAL_STATUS'],
  data() {
    return {
      sealOpen: false,
      title: '用印详情',
      sealDetailed: [],
      sealDetailedOther: [],
      openId: undefined,
      buttonLoading: false
    }
  },
  methods: {
    init(row) {
      this.sealOpen = true
      this.title = '用印详情'
      this.openId = row.id
      this.sealDetailed = []
      this.sealDetailedOther = []
      getSealDetailed(row.id).then((response) => {
        this.sealDetailed = response.data.my
        this.sealDetailedOther = response.data.other
      })
    },
    applyStampPass() {
      this.buttonLoading = true
      applyStampPass({ id: this.openId }).then((response) => {
        this.$modal.msgSuccess('确认签署成功')
        //通知刷新待办
        this.$EventBus.$emit("updateTipCount");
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
      this.$prompt('', '请输入拒绝签署原因', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        inputPlaceholder: '请输入拒绝签署原因',
        inputType: 'text',
        inputValidator: (value) => {
          if (!value) {
            return false
          }
          return !(value.length > 200)
        },

        inputErrorMessage: '拒绝签署原因是必填内容，且小于200字'
      })
        .then(({ value }) => {
          var data = {
            id: this.openId,
            sealSignRefuseReason: value
          }
          applyStampRefuse(data).then((response) => {
            //通知刷新待办
            this.$EventBus.$emit("updateTipCount");
            this.$modal.msgSuccess('拒绝签署成功')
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
