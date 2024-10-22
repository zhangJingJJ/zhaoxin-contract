<template>
  <el-dialog
    title="资质申请单"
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
                <div v-html='form.qualificationsName'></div>
              </el-form-item>
            </td>
          </tr>
          <tr>
            <td class="tdLabel" width="25%">理由</td>
            <td width="85%">
              <el-form-item label="借阅理由" prop="remarks">
                {{form.remarks}}
              </el-form-item>
            </td>
          </tr>
        </table>
      </div>
    </el-form>
    <div slot="footer" class="dialog-footer">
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
          { required: true, message: "资质不能为空", trigger: "blur" },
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
