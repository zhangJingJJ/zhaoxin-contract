<template>
  <el-dialog
    title="续约设置"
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
            <td class="tdLabel" width="25%">合同名称</td>
            <td width="35%">
              <el-form-item>
                {{ form.contractName }}
              </el-form-item>
            </td>
          </tr>
          <tr>
            <td class="tdLabel" width="25%">合同编号</td>
            <td width="35%">
              <el-form-item>
                {{ form.contractCode }}
              </el-form-item>
            </td>
          </tr>
          <tr>
            <td class="tdLabel" width="25%">合作方</td>
            <td width="35%">
              <el-form-item>
                {{ form.partnerNames }}
              </el-form-item>
            </td>
          </tr>
          <tr>
            <td class="tdLabel" width="25%">生效时间</td>
            <td width="35%">
              <el-form-item label="生效时间" prop="effectiveTime">
                {{ parseTime(form.effectiveTime, "{y}-{m}-{d}") }}
              </el-form-item>
            </td>
          </tr>
          <tr>
            <td class="tdLabel" width="25%">
              <el-form-item>
              结束时间
              </el-form-item>
            </td>
            <td width="35%">
              <el-form-item label="结束时间" prop="endTime">
                {{ parseTime(form.endTime, "{y}-{m}-{d}") }}
              </el-form-item>
            </td>
          </tr>
          <tr>
            <td class="tdLabel" width="25%">合同负责人</td>
            <td width="85%">
              <el-form-item label="合同负责人" prop="contractChargeName">
                {{ form.contractChargeName }}
              </el-form-item>
            </td>
          </tr>
          <tr>
            <td class="tdLabel" width="25%">续约</td>
            <td>
              <el-form-item label="处理结果" prop="renewedStatus">
                <el-radio-group v-model="form.renewedStatus">
                  <el-radio label="2" >已续约</el-radio>
                  <el-radio label="3" >不续约</el-radio>
                </el-radio-group>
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
import { applySign } from "@/api/contract/contractTask";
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
        renewedStatus: undefined
      },
      expireTimeOption: {
        disabledDate(date) {
          return date.getTime() < Date.now();
        },
      },
      rules: {
        renewedStatus: [
          { required: true, message: "续约不能为空", trigger: "blur" },
        ]
      },
    };
  },
  computed: {
    ...mapGetters(["userInfo"]),
  },
  methods: {
    init(row) {
      this.form = row;
      this.open = true;
    },
    cancel() {
      this.open = false;
      this.$emit("close");
    },
    submitForm() {
      this.$refs["form"].validate((valid) => {
        if (valid) {
          if (this.form.renewedStatus == "1") {
            this.$message.error("请选择续约结果"); 
            return;
          }

          this.buttonLoading = true;
          if (this.form.id != null) {
            applySign({ id: this.form.id ,renewedStatus : this.form.renewedStatus})
              .then((response) => {
                this.$modal.msgSuccess("设置成功");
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
