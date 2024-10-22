<template>
  <el-dialog
    title="资质申请"
    :visible.sync="open"
    width="600px"
    append-to-body
    :close-on-click-modal="false"
    class="Jdialog Jdialog_center applyForm"
  >
    <el-form ref="form" :model="form" :rules="rules">
      <div>
        <table style="width: 100%" cellspacing="0">
          <tr>
            <td class="tdLabel" width="25%">申请人</td>
            <td width="35%">
              <el-form-item>
                {{ form.borrowerName }}
              </el-form-item>
            </td>
          </tr>
          <tr>
            <td class="tdLabel" width="25%">所属部门</td>
            <td width="35%">
              <el-form-item>
                {{ form.borrowerDepartName }}
              </el-form-item>
            </td>
          </tr>
          <tr>
            <td class="tdLabel" width="25%">申请时间</td>
            <td width="35%">
              <el-form-item>
                {{ parseTime(form.applyTime, "{y}-{m}-{d} {h}:{i}:{s}") }}
              </el-form-item>
            </td>
          </tr>
          <tr>
            <td class="tdLabel" width="25%">预计归还时间</td>
            <td width="35%">
              <el-form-item label="预计归还时间" prop="backPreTime">
                <el-date-picker
                  v-model="form.backPreTime"
                  type="date"
                  placeholder="选择日期"
                  value-format="timestamp"
                />
              </el-form-item>
            </td>
          </tr>
          <tr>
            <td class="tdLabel" width="25%">借阅的资质</td>
            <td width="85%">
              <el-form-item label="借阅的资质" prop="qualificationsArray">
              <credential-select
                ref="credentialSelect"
                v-model="form.qualificationsArray"
                button-type="input"
                title="申请资质明细"
                type="qualification"
                class="mb-10"
              />
              </el-form-item>
            </td>
          </tr>
          <tr>
            <td class="tdLabel" width="25%">理由</td>
            <td width="85%">
              <el-form-item label="借阅理由" prop="remarks">
                <el-input
                  v-model="form.remarks"
                  type="textarea"
                  placeholder="请输入借阅理由"
                  maxlength="200"
                  show-word-limit
                />
              </el-form-item>
            </td>
          </tr>
        </table>
      </div>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button :loading="buttonLoading" type="primary" @click="submitForm"
        >确 定</el-button
      >
      <el-button @click="cancel">取 消</el-button>
    </div>
  </el-dialog>
</template>
<script>
import {
  getQualificationApply,
  delQualificationApply,
  addQualificationApply,
  updateQualificationApply,
  deptTreeSelect,
} from "@/api/contract/qualificationApply";
import CredentialTransfer from "@/components/CredentialTransfer";
import CredentialSelect from "@/components/CredentialSelect";
import { mapGetters } from "vuex";
export default {
  dicts: ["QUA_APPLY_TYPE", "QUA_APPLY_STATUS"],
  components: {
    CredentialTransfer,
    CredentialSelect,
  },
  data() {
    return {
      open: false,
      buttonLoading: false,
      type: "",
      form: {},
      expireTimeOption: {
        disabledDate(date) {
          return date.getTime() < Date.now();
        },
      },
      rules: {
        qualificationsArray: [
          { required: true, message: "资质不能为空", trigger: "change" },
        ],
        backPreTime: [
          { required: true, message: "预计归还时间不能为空", trigger: "blur" },
        ],
        remarks: [
          { required: true, message: "申请理由不能为空", trigger: "blur" },
        ],
      },
    };
  },
  computed: {
    ...mapGetters(["userInfo"]),
  },
  methods: {
    init() {
      this.form = {
        id: undefined,
        contractId: undefined,
        qualificationId: undefined,
        qualificationName: undefined,
        qualificationApplyStatus: "0",
        qualificationApplyType: undefined,
        qualificationApplyUser: undefined,
        applyUserName: undefined,
        qualificationRefuseReason: undefined,
        borrowerDepartName: undefined,
        borrowerName: undefined,
        borrowPhone: undefined,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        delFlag: undefined,
        remarks: undefined,
        tenantId: undefined,
        qualificationsArray: [],
        applyTime: new Date(),
      };
      this.form.borrowerName = this.userInfo.nickName;
      this.form.borrowerDepartName = this.userInfo.deptNames.join(";");
      this.form.borrowerPhone = this.userInfo.phonenumber;
      this.open = true;
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate((valid) => {
        if (valid) {
          this.buttonLoading = true;
          if (this.form.id != null) {
            updateQualificationApply(this.form)
              .then((response) => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
                this.$emit("close");
              })
              .finally(() => {
                this.buttonLoading = false;
              });
          } else {
            const params = {};
            params.qualificationsArray = [];
            if (
              this.form.qualificationsArray != null &&
              this.form.qualificationsArray.length > 0
            ) {
              // for (const index in this.form.qualificationsArray) {
              //   const obj = {}
              //   obj.deptId = this.form.qualificationsArray[index].id
              //   params.qualificationsArray.push(obj)
              // }
            }
            // console.log(params.qualificationsArray);
            // console.log(this.form.qualificationsArray);
            // return;

            addQualificationApply(this.form)
              .then((response) => {
                this.$modal.msgSuccess("申请成功");
                this.open = false;
                this.$emit("close");
              })
              .finally(() => {
                this.buttonLoading = false;
              });
          }
        }
      });
    },
    cancel() {
      this.open = false;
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

.tdContent {
  text-align: center;
  font-size: 12px;
}
</style>
