<template>
  <transition name="el-zoom-in-center">
    <div class="Jpreview-main flow-form-main nohead">
      <div class="btns">
        <template>
          <el-button type="primary" @click="submitForm()">提 交</el-button>
        </template>
        <el-button @click="goBack()">返 回</el-button>
      </div>
      <el-tabs class="Jel_tabs" style="padding: 0 10px">
        <el-tab-pane label="设置付款申请表">
          <h2 style="text-align: center">付款申请表</h2>
          <div class="applyForm" style="padding-bottom: 100px">
            <el-form
              ref="form"
              :model="applyForm"
              :rules="rules"
              label-width="0"
              label-position="left"
              v-loading="pageLoading"
              size="small"
            >
              <table style="width: 100%" cellspacing="0">
                <tr>
                  <td class="tdLabel" width="17%">申请人</td>
                  <td width="16%">
                    <el-form-item> {{ applyForm.applyUserName }}</el-form-item>
                  </td>
                  <td class="tdLabel" width="17%">申请部门</td>
                  <td width="16%">
                    <el-form-item> {{ applyForm.applyDeptName }}</el-form-item>
                  </td>
                  <td class="tdLabel" width="17%">申请日期</td>
                  <td width="17%">
                    <el-form-item> {{ getNowFormatDate() }}</el-form-item>
                  </td>
                </tr>
                <tr>
                  <td class="tdLabel" width="16%">
                    <span style="color: #ff6060">*</span>&nbsp;付款内容及用途
                  </td>
                  <td width="16%" colspan="5">
                    <el-form-item prop="content">
                      <el-input
                        v-model="applyForm.content"
                        type="textarea"
                        rows="3"
                        placeholder="请输入付款内容及用途"
                        show-word-limit
                        maxlength="200"
                        :readonly="formDisabled"
                      />
                    </el-form-item>
                  </td>
                </tr>
                <tr>
                  <td class="tdLabel" width="16%">付款票据</td>
                  <td width="16%" colspan="5">
                    <el-form-item prop="bill">
                      <el-input
                        v-model="applyForm.bill"
                        type="textarea"
                        rows="3"
                        placeholder="请输入付款票据"
                        show-word-limit
                        maxlength="100"
                        :readonly="formDisabled"
                      />
                    </el-form-item>
                  </td>
                </tr>
                <tr>
                  <td class="tdLabel" width="16%">
                    发票附件
                  </td>
                  <td width="16%" colspan="3">
                    <el-form-item>
                      <FileUploadContract
                        v-model="applyForm.invoiceFilesArray"
                        uploadModule="paymentApply"
                        :limit="10"
                        :fileType="fileType"
                        :fileSize="50"
                        style="width: 100%"
                        v-if="!formDisabled"
                      />
                    </el-form-item>
                  </td>
                  <td class="tdLabel" width="16%">
                    <span style="color: #ff6060">*</span>&nbsp;数量
                  </td>
                  <td width="16%">
                    <el-form-item>
                      <el-input
                        v-model="applyForm.invoiceFileNum"
                        placeholder="请输入内容"
                      >
                        <template slot="append">张</template>
                      </el-input>
                    </el-form-item>
                  </td>
                </tr>
                <tr>
                  <td class="tdLabel" width="16%">单据附件</td>
                  <td width="16%" colspan="5">
                    <el-form-item prop="billFiles">
                      <el-form-item>
                        <FileUploadContract
                          v-model="applyForm.billFilesArray"
                          uploadModule="paymentApply"
                          :limit="10"
                          :fileType="fileType"
                          :fileSize="50"
                          style="width: 100%"
                          v-if="!formDisabled"
                        />
                      </el-form-item>
                    </el-form-item>
                  </td>
                </tr>
                <tr>
                  <td rowspan="3" class="tdLabel" width="16%">收款单位</td>
                  <td class="tdLabel" width="16%">
                    <span style="color: #ff6060">*</span>&nbsp;全称
                  </td>
                  <td width="16%" colspan="4">
                    <el-form-item prop="partnerName">
                      <el-input
                        v-model="applyForm.partnerName"
                        placeholder="请输入全称"
                        show-word-limit
                        maxlength="100"
                        :readonly="formDisabled"
                      />
                    </el-form-item>
                  </td>
                </tr>
                <tr>
                  <td class="tdLabel" width="16%">
                    <span style="color: #ff6060">*</span>&nbsp;开户行
                  </td>
                  <td width="16%" colspan="4">
                    <el-form-item prop="partnerBank">
                      <el-form-item>
                        <el-input
                          v-model="applyForm.partnerBank"
                          placeholder="请输入开户行"
                          show-word-limit
                          maxlength="100"
                          :readonly="formDisabled"
                        />
                      </el-form-item>
                    </el-form-item>
                  </td>
                </tr>
                <tr>
                  <td class="tdLabel" width="16%">
                    <span style="color: #ff6060">*</span>&nbsp;账号
                  </td>
                  <td width="16%" colspan="4">
                    <el-form-item prop="partnerCard">
                      <el-input
                        v-model="applyForm.partnerCard"
                        placeholder="请输入银行账号"
                        show-word-limit
                        maxlength="30"
                        :readonly="formDisabled"
                      />
                    </el-form-item>
                  </td>
                </tr>
                <tr>
                  <td class="tdLabel" width="16%">
                    <span style="color: #ff6060">*</span>&nbsp;申请金额（小写）
                  </td>
                  <td width="16%">
                    <el-form-item prop="amount">
                      <MoneyInput
                        v-model="applyForm.amount"
                        placeholder="请输入申请金额（小写）"
                        maxlength="30"
                        show-word-limit
                        ref="moneyInput"
                        @change="toChinese()"
                      />
                    </el-form-item>
                  </td>
                  <td class="tdLabel" width="16%">申请金额（大写）</td>
                  <td width="16%">
                    <el-form-item>
                      {{ applyForm.amountChinese }}
                    </el-form-item>
                  </td>
                  <td class="tdLabel" width="18%">
                    <span style="color: #ff6060">*</span>&nbsp;付款类型
                  </td>
                  <td width="18%">
                    <el-form-item prop="paymentType">
                      <el-select
                        v-model="applyForm.paymentType"
                        placeholder="请选择付款类型"
                        clearable
                      >
                        <el-option
                          v-for="dict in dict.type.PAYMENT_APPLY_PAY_TYPE"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        />
                      </el-select>
                    </el-form-item>
                  </td>
                </tr>
                <tr>
                  <td class="tdLabel" width="16%">
                    <span style="color: #ff6060">*</span>&nbsp;付款方式
                  </td>
                  <td width="16%">
                    <el-form-item prop="paymentWay">
                      <el-select
                        v-model="applyForm.paymentWay"
                        placeholder="请选择付款类型"
                        clearable
                      >
                        <el-option
                          v-for="dict in dict.type.PAYMENT_APPLY_PAY_WAY"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        />
                      </el-select>
                    </el-form-item>
                  </td>
                  <td class="tdLabel" width="16%">
                    <span style="color: #ff6060">*</span>&nbsp;计划付款时间
                  </td>
                  <td width="16%">
                    <el-form-item prop="payTime">
                      <el-date-picker
                        v-model="applyForm.payTime"
                        type="date"
                        placeholder="选择日期"
                      >
                      </el-date-picker>
                    </el-form-item>
                  </td>
                  <td class="tdLabel" width="18%"></td>
                  <td width="18%">
                    <el-form-item></el-form-item>
                  </td>
                </tr>
              </table>
            </el-form>
          </div>
        </el-tab-pane>
      </el-tabs>
    </div>
  </transition>
</template>
<script>
import {mapGetters} from "vuex";
import {getAmountChinese} from "@/utils/activiti/index.js";
import {paymentApply} from "@/api/contract/fulfilTask.js";

export default {
  components: {},
  computed: {
    ...mapGetters(["userInfo"]),
  },
  dicts: ["PAYMENT_APPLY_PAY_TYPE", "PAYMENT_APPLY_PAY_WAY"],
  data() {
    return {
      row: {},
      pageLoading: false,
      rules: {
        partnerCard: [
          {
            required: true,
            message: "银行帐号不能为空",
            trigger: "blur",
          },
          {
            pattern: /^[1-9]\d*$/,
            message: "请输入合法的银行卡号",
            trigger: "blur",
          },
        ],
        partnerBank: [
          {
            required: true,
            message: "开户行不能为空",
            trigger: "blur",
          },
        ],
        partnerName: [
          {
            required: true,
            message: "全称不能为空",
            trigger: "blur",
          },
        ],
        payTime: [
          {
            required: true,
            message: "计划付款时间不能为空",
            trigger: "blur",
          },
        ],
        content: [
          {
            required: true,
            message: "付款内容及用途不能为空",
            trigger: "blur",
          },
        ],
        invoiceFileNum: [
          {
            required: true,
            message: "数量不能为空",
            trigger: "blur",
          },
          {
            pattern: /^[0-9]*$/,
            message: "格式错误",
            trigger: "blur",
          },
        ],
        paymentWay: [
          {
            required: true,
            message: "请选择付款方式",
            trigger: "change",
          },
        ],
        paymentType: [
          {
            required: true,
            message: "请选择付款类型",
            trigger: "change",
          },
        ],
        amount: [
          {
            required: true,
            message: "请输入申请金额",
            trigger: "blur",
          },
        ],
      },
      applyForm: {
        amount: "",
        amountChinese: "",
        partnerBank: "",
      },
      formDisabled: false,
      fileType: ["pdf", "png", "jpg", "jpeg"],
    };
  },
  mounted() {
  },
  created() {
  },
  methods: {
    async onORCInvoice() {
      if (!this.applyForm.invoiceFilesArray.length) {
        this.applyForm.partnerBank = '';
        this.applyForm.partnerName = '';
        this.applyForm.partnerCard = '';
        return;
      }
      const invoice = this.applyForm.invoiceFilesArray[this.applyForm.invoiceFilesArray.length-1];
      if(!invoice || !invoice.uid) return;
      try{
        this.$loading({text:'正在识别发票'})
        const res = await GetORCInvoice(invoice.uid)
        if(!res.data)  return;
        this.applyForm.partnerBank = res.data.sellerBankName;
        this.applyForm.partnerName = res.data.sellerName;
        this.applyForm.partnerCard = res.data.sellerBankCode;
        //console.log(res)
      }catch (e) {

      }finally {
        this.$loading().close()
      }
      // console.log(this.applyForm.invoiceFilesArray)
      // this.$loading({text:'正在识别发票'})

    },
    init(row) {
      this.row = row;
      this.applyForm = {
        amount: "",
        amountChinese: "",
        partnerBank: "",
      };
      this.applyForm.applyUserId = this.userInfo.userId;
      this.applyForm.applyUserName = this.userInfo.nickName;
      this.applyForm.applyDeptId = this.userInfo.deptId;
      this.applyForm.applyDeptName = this.userInfo.dept.deptName;
    },
    getNowFormatDate() {
      let date = new Date(),
        year = date.getFullYear(), //获取完整的年份(4位)
        month = date.getMonth() + 1, //获取当前月份(0-11,0代表1月)
        strDate = date.getDate(); // 获取当前日(1-31)
      if (month < 10) month = `0${month}`; // 如果月份是个位数，在前面补0
      if (strDate < 10) strDate = `0${strDate}`; // 如果日是个位数，在前面补0

      return `${year}-${month}-${strDate}`;
    },
    toChinese() {
      this.applyForm.amountChinese = getAmountChinese(this.applyForm.amount);
    },
    submitForm() {
      this.$refs["form"].validate((valid) => {
        if (valid) {
          //   //验证发票附件不能为空
          //   if (!this.applyForm.invoiceFilesArray || this.applyForm.invoiceFilesArray.length == 0) {
          //     this.$message.error("发票附件不能为空");
          //   } else {
          paymentApply(this.row.id, this.applyForm).then((response) => {
            this.$message({
              message: "申请成功",
              type: "success",
            });
            this.$emit("refresh");
            this.$emit("close");
          });
          //   }
        }
      });
    },
    goBack() {
      this.$emit("close");
    },
  },
};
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
</style>
