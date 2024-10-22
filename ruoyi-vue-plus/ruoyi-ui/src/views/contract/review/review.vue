<template>
  <!-- 复核弹出框 -->
  <el-dialog
    title="合同复核"
    :visible.sync="reviewOpen"
    width="800px"
    append-to-body
    :close-on-click-modal="false"
    class="Jdialog Jdialog_center"
  >
    <el-form ref="reviewForm" label-width="100px">
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="合同名" prop="applyType">
            {{form.contractName}}
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="申请类型" prop="applyType">
            <span v-if="form.applyType == '0'">合同复核</span>
            <span v-if="form.applyType == '1'">变更单复核</span>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="合同生效时间" prop="contractEffectiveTime">
            {{ parseTime(form.contractEffectiveTime, "{y}-{m}-{d}") }}
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="合同结束时间" prop="contractEndTime">
            <span v-if="form.endTimeType == 'open'">无固定期限</span>
            <span v-if="form.endTimeType == 'fixed'">{{ parseTime(form.contractEndTime, "{y}-{m}-{d}") }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="申请复核时间" prop="applyReviewTime">
            {{ parseTime(form.applyReviewTime, "{y}-{m}-{d}") }}
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="双章文件" prop="uploadSealTime">
            <ul class="el-upload-list">
              <li v-for="(temp, index) in form.files" :key="index">
                <el-col :span="20" style="cursor:pointer">
                  <div @click="showDoc(temp.uid)">
                    <span class="el-icon-document" />
                    {{ temp.name }}
                  </div>
                </el-col>
                <el-col :span="4">
                  <el-tag v-if="temp.type == '0'" size="mini">正文</el-tag>
                  <el-tag
                    v-if="temp.type == '1'"
                    size="mini"
                    type="success"
                  >附件</el-tag>
                </el-col>
              </li>
            </ul>
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button type="primary" @click="applyReviewPass">通 过</el-button>
      <el-button @click="applyReviewRefuse">不通过</el-button>
      <el-button @click="cancel">关 闭</el-button>
    </div>
  </el-dialog>
</template>
<script>
import {
  applyReviewPass,
  applyReviewRefuse,
  applyChangeReviewPass,
  applyChangeReviewRefuse
} from '@/api/contract/review'
export default {
  data() {
    return {
      reviewOpen: false,
      openId: undefined,
      form: {},
      type: ''
    }
  },
  methods: {
    show(row, type) {
      this.reviewOpen = true
      this.openId = row.id
      row.files = JSON.parse(row.fileJson)
      this.form = row
      this.type = type
    },
    applyReviewPass() {
      if (this.type == 'audit') {
        applyReviewPass({ id: this.openId }).then((response) => {
          //通知刷新待办
          this.$EventBus.$emit("updateTipCount");
          this.$modal.msgSuccess('复核通过')
          this.reviewOpen = false
          this.openId = undefined
          this.$emit('refresh')
        })
      }
      if (this.type == 'change') {
        applyChangeReviewPass({ id: this.openId }).then((response) => {
          //通知刷新待办
          this.$EventBus.$emit("updateTipCount");
          this.$modal.msgSuccess('复核通过')
          this.reviewOpen = false
          this.openId = undefined
          this.$emit('refresh')
        })
      }
    },
    applyReviewRefuse() {
      if (this.type == 'audit') {
        applyReviewRefuse({ id: this.openId }).then((response) => {
          //通知刷新待办
          this.$EventBus.$emit("updateTipCount");
          this.$modal.msgSuccess('复核不通过')
          this.reviewOpen = false
          this.openId = undefined
          this.$emit('refresh')
        })
      }
      if (this.type == 'change') {
        applyChangeReviewRefuse({ id: this.openId }).then((response) => {
          //通知刷新待办
          this.$EventBus.$emit("updateTipCount");
          this.$modal.msgSuccess('复核不通过')
          this.reviewOpen = false
          this.openId = undefined
          this.$emit('refresh')
        })
      }
    },
    // 取消按钮
    cancel() {
      this.reviewOpen = false
      this.reset()
    },
    showDoc(file) {
      const pathInfo = this.$router.resolve({ path: '/fileView', query: { file: file }})
      window.open(pathInfo.href, '_document')
    }
  }
}
</script>
