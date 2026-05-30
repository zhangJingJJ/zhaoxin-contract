<template>
  <el-dialog
    title="打印预览"
    :close-on-click-modal="false"
    class="Jdialog Jdialog_center transfer-dialog"
    lock-scroll
    append-to-body
    width="800px"
    :modal-append-to-body="false"
    :visible.sync="dialogVisible"
    :destroy-on-close="true"
  >
    <div id="printAudit" style="margin: 0 10px">
      <h2 style="text-align: center;margin:10px;">合同审批流转表</h2>

      <div class="applyForm">
        <el-form
          ref="form"
          v-loading="pageLoading"
          label-width="0"
          label-position="left"
          size="small"
        >
          <div style="margin: 0 0 10px 0">合同编号：{{ contract.contractCode }}</div>
          <table style="width: 100%; table-layout: fixed;font-size:12px;" cellspacing="0">
            <tr>
              <td style="text-align:center" width="20%">申请部门</td>
              <td style="width：30%" width="30%">
                {{ applyDept.deptName }}
              </td>
              <td style="text-align:center">申请人</td>
              <td width="30%">
                {{ applyUser.nickName }}
              </td>
            </tr>
            <tr>
              <td style="width：20%;text-align:center">合同名</td>
              <td>
                {{ auditForm.contractName }}
              </td>
              <td style="width：20%;text-align:center">申请日期</td>
              <td style="width：30%">
                {{ parseTime(auditForm.createTime, "{y}-{m}-{d}") }}
              </td>

            </tr>
            <tr>
              <td style="width：20%;text-align:center">我方主体</td>
              <td>
                {{ auditForm.subjectNames }}
              </td>
              <td style="width：20%;text-align:center">合作方</td>
              <td>{{ auditForm.partnerNames }}</td>
            </tr>
            <tr>
              <td style="width：20%;text-align:center">合同类型</td>
              <td>
                {{ contractTypes }}
              </td>
              <td style="width：20%;text-align:center">项目名称</td>
              <td>{{ projectName }}</td>
            </tr>
            <tr>
              <td style="width：20%;text-align:center">合同金额(含税)</td>
              <td>{{ moneyFormat(auditForm.amount) }} {{ currency }}</td>
              <td />
              <td />
            </tr>
            <tr>
              <td style="width：20%;text-align:center">

                合同摘要

              </td>
              <td colspan="3" style="line-height:16px;">
                {{ auditForm.remarks }}
              </td>
            </tr>
            <tr v-for="(task, index) in tasks" :key="index">
              <template v-if="task.taskName !== '合同初审' && task.taskName !== '发起审批' ">
                <td style="width：20%;text-align:center">{{ task.taskName }}</td>
                <td colspan="3">
                  <div style="margin: 0 0">
                    <div>{{ task.fullMsg }}</div>
                    <div style="width: 250px; float: right">
                      签名:<span style="padding-left:10px;">{{ task.userName }}</span>
                    </div>
                    <div style="clear: both" />
                  </div>
                </td>
              </template>
            </tr>
          </table>
        </el-form>
      </div>
    </div>
    <span slot="footer" class="dialog-footer">
      <el-button v-print="'#printAudit'" :disabled="pageLoading" type="primary">打印</el-button>
    </span>
  </el-dialog>
</template>
<script setup>
import request from '@/utils/request'
export default {
  data() {
    return {
      dialogVisible: false,
      pageLoading: false,
      tasks: [

      ],
      auditForm: {},
      contract: {

      },
      applyUser: {

      },
      applyDept: {

      },
      contractTypes: '',
      projectName: '',
      currency: ''
    }
  },
  methods: {
    print(id) {
      this.dialogVisible = true
      this.pageLoading = true
      request({
        url: '/activiti/process/printAudit?id=' + id,
        method: 'get'
      })
        .then((res) => {
          this.auditForm = res.data.auditForm
          this.contract = res.data.contract
          this.tasks = res.data.tasks
          this.applyUser = res.data.applyUser
          this.applyDept = res.data.applyDept
          this.projectName = res.data.projectName
          this.contractTypes = res.data.contractTypes
          this.currency = res.data.currency
          this.pageLoading = false
        })
        .catch(function() {})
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
    padding: 7px;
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
}
</style>

<style media="print" lang="scss">
@page {
  size: auto;
  margin: 3mm;
}
@media print {
  html {
    background-color: #ffffff;
    height: auto;
    margin: 0px;
  }

  body {
    border: solid 1px #ffffff;
    margin: 10mm 15mm 10mm 15mm;
  }

  .el-table__header-wrapper .el-table__header {
    width: 100% !important;
    border: solid 1px #f2f2f2;
  }
  .el-table__body-wrapper .el-table__body {
    width: 100% !important;
  }
  #pagetable table {
    table-layout: fixed !important;
  }
}
</style>
