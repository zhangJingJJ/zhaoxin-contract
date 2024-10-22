<template>
  <el-dialog
    title="查看合作方"
    :visible.sync="open"
    width="800px"
    append-to-body
    :close-on-click-modal="false"
    class="Jdialog Jdialog_center applyForm"
  >
    <el-form ref="form" style="padding-bottom: 30px">
      <h3>合作方信息</h3>
      <div>
        <table style="width: 100%" cellspacing="0">
          <tr>
            <td class="tdLabel" width="15%">合作方名</td>
            <td width="35%">
              <el-form-item>
                {{ info.contractCounterpartName }}
              </el-form-item>
            </td>
            <td class="tdLabel" width="15%">合作方类型</td>
            <td width="35%">
              <dict-tag
                :options="dict.type.PARTNER_TYPE"
                :value="info.companyType"
              />
            </td>
          </tr>
          <tr>
            <td class="tdLabel" width="15%">
              <el-form-item>信用状态</el-form-item>
            </td>
            <td width="35%">
              <el-form-item>
                <el-tag
                  v-if="info.creditStatus"
                  :type="info.creditStatus === 'normal' ? 'success' : 'danger'"
                  disable-transitions
                >
                  {{ info.creditStatus === "normal" ? "正常" : "" }}
                  {{ info.creditStatus === "bzx" ? "被执行" : "" }}
                  {{ info.creditStatus === "zdwf" ? "重大违法" : "" }}
                </el-tag>
              </el-form-item>
            </td>
            <td class="tdLabel" width="15%">拉黑状态</td>
            <td width="35%">
              <el-tag
                v-if="info.ban"
                :type="info.ban === '0' ? 'success' : 'danger'"
                disable-transitions
              >
                {{ info.ban === "0" ? "正常" : "" }}
                {{ info.ban === "1" ? "已拉黑" : "" }}
              </el-tag>
            </td>
          </tr>
          <tr>
            <td class="tdLabel" width="15%">
              <el-form-item>纠纷状态</el-form-item>
            </td>
            <td width="35%">
              <el-form-item>
                <el-tag
                  v-if="info.disputeStatus"
                  :type="info.disputeStatus === '0' ? 'success' : 'danger'"
                  disable-transitions
                >
                  {{ info.disputeStatus === "0" ? "无纠纷" : "" }}
                  {{ info.disputeStatus === "1" ? "有纠纷" : "" }}
                </el-tag>
              </el-form-item>
            </td>
            <td class="tdLabel" width="15%">评价均分</td>
            <td width="35%">
              {{ info.averageScore }}
            </td>
          </tr>
          <tr v-if="tianyanchaEnable == 'true'">
            <td class="tdLabel" width="15%">
              <el-form-item>信用查询时间</el-form-item>
            </td>
            <td width="35%">
              <el-form-item>
                {{ info.lastCredit }}
              </el-form-item>
            </td>
            <td class="tdLabel" width="15%">信用查询</td>
            <td width="35%">
              <el-button
                size="mini"
                icon="el-icon-search"
                type="text"
                @click.stop="onZnQcc(info)"
              >查询信用</el-button>
            </td>
          </tr>
        </table>
        <h3>联系人信息</h3>
        <table style="width: 100%" cellspacing="0">
          <tr>
            <td class="tdLabel" width="15%">
              <el-form-item>姓名</el-form-item>
            </td>
            <td width="35%">
              <el-form-item>
                {{ userInfo.name }}
              </el-form-item>
            </td>
            <td class="tdLabel" width="15%">联系方式</td>
            <td width="35%">
              {{ userInfo.tel }}
            </td>
          </tr>
          <tr>
            <td class="tdLabel" width="15%">
              <el-form-item>邮箱</el-form-item>
            </td>
            <td width="35%">
              <el-form-item>
                {{ userInfo.email }}
              </el-form-item>
            </td>
            <td class="tdLabel" width="15%" />
            <td width="35%" />
          </tr>
        </table>
        <h3>银行帐号</h3>
        <table style="width: 100%" cellspacing="0">
          <tr>
            <td class="tdLabel" width="15%">
              <el-form-item>开户行</el-form-item>
            </td>
            <td width="35%">
              {{ bankInfo.bankName }}
            </td>
            <td class="tdLabel" width="15%">银行账号</td>
            <td width="35%">
              {{ bankInfo.cardNo }}
            </td>
          </tr>
        </table>
      </div>
      <ZnQcc ref="ZnQcc" />
    </el-form>
  </el-dialog>
</template>
<script>
import ZnQcc from '../ZnQcc/index.vue'
export default {
  components: { ZnQcc },
  dicts: ['BUSINESS_STATUS', 'sys_yes_no', 'PARTNER_TYPE'],
  data() {
    return {
      open: false,
      info: {},
      bankInfo: {},
      userInfo: {}
    }
  },
  computed: {
    tianyanchaEnable() {
      return this.$store.state.settings.tianyanchaEnable
    }
  },
  methods: {
    handleOpen() {
      this.open = true
    },
    setData(data) {
      this.info = data
      if (data.contacts && data.contacts.length > 0) {
        this.userInfo = data.contacts[0]
      }
      if (data.bankJson && data.bankJson.length > 0) {
        this.bankInfo = data.bankJson[0]
      }
      this.handleOpen()
    },
    onZnQcc({ contractCounterpartName }) {
      this.$refs.ZnQcc.open(contractCounterpartName)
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
    padding: 5px;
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

.tdContent {
  text-align: center;
  font-size: 12px;
}
</style>
