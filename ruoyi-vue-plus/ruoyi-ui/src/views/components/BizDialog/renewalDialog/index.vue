<template>
  <el-dialog
    title="合同续签"
    :visible.sync="dialogVisible"
    :width="width"
    append-to-body
    destroy-on-close
    class="Jdialog Jdialog_center"
  >
    <div v-if="dialogVisible" class="dialog-body">
      <el-form ref="form" :model="form" label-width="100px">
        <el-form-item label="原合同有效期" prop="renewalTime">
          <el-row>
            <el-col :span="8">
              {{ parseTime(contract.effectiveTime, "{y}-{m}-{d}") }}
            </el-col>
            <el-col :span="4"> 到 </el-col>
            <el-col :span="11">
              {{ parseTime(contract.endTime, "{y}-{m}-{d}") }}
            </el-col>
          </el-row>
        </el-form-item>
        <el-form-item label="续签后有效期" prop="renewalMoney">
          <el-row>
            <el-col :span="8">
              {{ parseTime(contract.effectiveTime, "{y}-{m}-{d}") }}
            </el-col>
            <el-col :span="4"> 到 </el-col>
            <el-col :span="11">
              <el-date-picker
                v-model="form.newEndTime"
                type="date"
                placeholder="选择日期"
                value-format="yyyy-MM-dd"
                style="width: 100%"
                width="100"
              />
            </el-col>
          </el-row>
        </el-form-item>
      </el-form>
    </div>
    <!-- 底部 -->
    <div slot="footer" class="dialog-footer">
      <el-button
        :loading="buttonLoading"
        type="primary"
        @click="submitForm"
      >确 定</el-button>
    </div>
  </el-dialog>
</template>

<script>
import request from '@/utils/request'
export default {
  props: {
    width: {
      type: String,
      default: '500px'
    }
  },
  data() {
    return {
      // 加载状态
      loading: false,
      // 遮罩层
      dialogVisible: false,
      contract: undefined,
      newEndTime: '',
      buttonLoading: false,
      // 表单
      form: {
        newEndTime: ''
      }
    }
  },
  methods: {
    show(row) {
      this.dialogVisible = true
      this.contract = row
      this.form.newEndTime = undefined
      request({
        url: '/contract/contractAudit/renewInfo/' + row.id,
        method: 'get'
      })
        .then((res) => {
          this.form.newEndTime = res.data.newEndTime
        })
        .catch(() => {})
    },
    submitForm() {
      this.buttonLoading = true
      request({
        url: '/contract/contractAudit/renew/' + this.contract.id,
        method: 'post',
        data: this.form
      })
        .then((res) => {
          this.buttonLoading = false
          this.$message.success('合同续签成功')
          this.dialogVisible = false
          this.$emit('refresh')
        })
        .catch(() => {
          this.buttonLoading = false
        })
    }
  }
}
</script>
<style lang="scss" scoped></style>
