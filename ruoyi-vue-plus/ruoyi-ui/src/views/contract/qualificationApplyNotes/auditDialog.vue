<template>
  <el-dialog
    title="资质申请审批"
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
                {{ form.applyUserName }}
              </el-form-item>
            </td>
          </tr>
          <tr>
            <td class="tdLabel" width="25%">所属部门</td>
            <td width="35%">
              <el-form-item>
                {{ form.applyUserDepts }}
              </el-form-item>
            </td>
          </tr>
          <tr>
            <td class="tdLabel" width="25%">申请时间</td>
            <td width="35%">
              <el-form-item>
                {{ parseTime(form.createTime, "{y}-{m}-{d} {h}:{i}:{s}") }}
              </el-form-item>
            </td>
          </tr>
          <tr>
            <td class="tdLabel" width="25%">预计归还时间</td>
            <td width="35%">
              <el-form-item label="预计归还时间" prop="backPreTime">
                {{ parseTime(form.backPreTime, "{y}-{m}-{d} {h}:{i}:{s}") }}
              </el-form-item>
            </td>
          </tr>
          <tr>
            <td class="tdLabel" width="25%">借阅的资质</td>
            <td width="85%">
              <el-form-item label="预计归还时间" prop="qualificationsArray">
                <div v-html="form.qualificationsName"></div>
              </el-form-item>
            </td>
          </tr>
          <tr>
            <td class="tdLabel" width="25%">理由</td>
            <td width="85%">
              <el-form-item label="借阅理由" prop="remarks">
                {{ form.remarks }}
              </el-form-item>
            </td>
          </tr>
          <tr>
            <td class="tdLabel" width="25%">审批</td>
            <td>
              <el-form-item label="处理结果" prop="qualificationApplyStatus">
                <el-radio-group v-model="form.qualificationApplyStatus">
                  <el-radio :label="2" @change="changeStatus">同意</el-radio>
                  <el-radio :label="3" @change="changeStatus">拒绝</el-radio>
                </el-radio-group>
              </el-form-item>
              <el-form-item
                v-if="form.qualificationApplyStatus == 3"
                label="拒绝原因"
                prop="qualificationRefuseReason"
              >
                <el-input
                  v-model="form.qualificationRefuseReason"
                  placeholder="请输入拒绝原因"
                  show-word-limit
                  maxlength="100"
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
import { applySign } from "@/api/contract/qualificationApply";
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
      refuseReasonStatus: false,
      type: "",
      form: {
        qualificationApplyStatus: undefined
      },
      expireTimeOption: {
        disabledDate(date) {
          return date.getTime() < Date.now();
        },
      },
      rules: {
        qualificationsArray: [
          { required: true, message: "资质不能为空", trigger: "blur" },
        ],
        backPreTime: [
          { required: true, message: "预计归还时间不能为空", trigger: "blur" },
        ],
        remarks: [
          { required: true, message: "申请理由不能为空", trigger: "blur" },
        ],
        qualificationApplyStatus: [
          { required: true, message: "申请结果不能为空", trigger: "blur" },
        ]
      },
    };
  },
  computed: {
    ...mapGetters(["userInfo"]),
  },
  methods: {
    init(infoForm) {
      this.form = infoForm;
      const tempQualificationsArray = [];
      let qualificationsName = "";
      if (
        infoForm.qualificationsArray != null &&
        infoForm.qualificationsArray.length > 0
      ) {
        for (let i = 0; i < infoForm.qualificationsArray.length; i++) {
          qualificationsName +=
            "" + infoForm.qualificationsArray[i].jointName + "</br>";
        }
      }
      this.form.qualificationsName = qualificationsName;

      this.open = true;
    },
    cancel() {
      this.open = false;
      this.$emit("close");
    },
    changeStatus() {
      if (this.form.qualificationApplyStatus == "2") {
        this.rules.qualificationRefuseReason = [{ required: false }];
        this.refuseReasonStatus = true;
      } else {
        this.rules.qualificationRefuseReason = [
          { required: true, message: "拒绝原因不能为空", trigger: "blur" },
        ];
        this.refuseReasonStatus = false;
      }
    },
    submitForm() {
      this.$refs["form"].validate((valid) => {
        if (valid) {
          if (this.form.qualificationApplyStatus == "1") {
            this.$message.error("请选择审核结果"); 
            return;
          }

          this.buttonLoading = true;
          if (this.form.id != null) {
            applySign(this.form)
              .then((response) => {
                this.$EventBus.$emit("updateTipCount");
                this.$modal.msgSuccess("审核成功");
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
