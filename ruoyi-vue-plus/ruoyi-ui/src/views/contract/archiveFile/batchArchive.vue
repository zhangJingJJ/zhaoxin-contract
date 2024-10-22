<template>
  <el-dialog
    title="合同批量归档"
    :visible.sync="open"
    width="900px"
    append-to-body
    :close-on-click-modal="false"
    class="Jdialog Jdialog_center applyForm"
  >
    <el-form ref="form" :model="form" :rules="rules">
      <div style="margin-bottom: 20px">
        <el-steps :active="step" align-center>
          <el-step title="筛选合同"></el-step>
          <el-step title="确认合同并归档"></el-step>
        </el-steps>
      </div>
      <div v-loading="pageLoading">
        <div style="height: 300px; padding-top: 20px" v-if="step == 0">
          <table style="width: 100%" cellspacing="0">
            <tr>
              <td class="tdLabel" width="15%">
                <span style="color: red">*</span>
                归档到的分类
              </td>
              <td width="35%">
                <el-form-item prop="archiveId">
                  <el-select
                    v-model="form.archiveId"
                    placeholder="请选择合同要归档到的分类"
                    clearable
                    filterable
                  >
                    <el-option
                      v-for="dict in archives"
                      :key="dict.id"
                      :label="dict.archivesName"
                      :value="dict.id"
                    />
                  </el-select>
                </el-form-item>
              </td>
            </tr>
            <tr>
              <td class="tdLabel" width="15%">合同归属部门</td>
              <td width="35%">
                <el-form-item>
                  <ComSelectDept
                    ref="ComSelectDept"
                    v-model="form.drafterDepartArray"
                    clearable
                  />
                </el-form-item>
              </td>
            </tr>
            <tr>
              <td class="tdLabel" width="15%">合同类型</td>
              <td width="35%">
                <el-form-item>
                  <el-cascader
                    v-model="form.contractTypeArray"
                    :options="contractTypeOptions"
                    collapse-tags
                    clearable
                    :props="{
                      children: 'children',
                      value: 'id',
                      label: 'name',
                      checkStrictly: false,
                      multiple: false,
                    }"
                    style="width: 100%"
                    placeholder="请选择合同类型"
                  />
                </el-form-item>
              </td>
            </tr>
            <tr>
              <td class="tdLabel" width="15%">合同生效时间</td>
              <td width="35%">
                <el-form-item>
                  <el-date-picker
                    v-model="form.effectiveTimeRange"
                    type="daterange"
                    range-separator="至"
                    start-placeholder="生效开始日期"
                    end-placeholder="生效截止日期"
                    value-format="timestamp"
                    clearable
                    style="width: 100%"
                  />
                </el-form-item>
              </td>
            </tr>
          </table>
        </div>
        <div style="height: 300px" v-if="step == 1">
          <JTable :has-c="true" :hasNO="false" :data="selectedContract" ref="selectedTable">
            <el-table-column
              label="合同编号"
              align="center"
              prop="contractCode"
              min-width="130"
            />
            <el-table-column
              label="合同名称"
              align="center"
              prop="contractName"
              min-width="130"
            />
            <el-table-column label="我方主体" align="center" prop="subjectNames" min-width="130"/>
            <el-table-column label="合作方" align="center" prop="partnerNames" min-width="130"/>
            <el-table-column
              label="合同有效期"
              align="center"
              prop="contractTypeName"
              width="180"
            >
              <template slot-scope="scope">
                <span>{{
                  parseTime(scope.row.effectiveTime, "{y}-{m}-{d}")
                }}</span>
                <span>至</span>
                <span>{{ parseTime(scope.row.endTime, "{y}-{m}-{d}") }}</span>
              </template>
            </el-table-column>
            <el-table-column
              label="合同负责人"
              align="center"
              prop="contractChargeName"
              min-width="80"
            />
          </JTable>
        </div>
        <div style="height: 300px" v-if="step == 2">
          <table style="width: 100%" cellspacing="0">
            <tr>
              <td class="tdLabel" width="15%">
                <span style="color: red">*</span>
                归档到的分类
              </td>
              <td width="35%">
                <el-form-item prop="archiveId">
                  <el-select
                    v-model="form.archiveId"
                    placeholder="请选择合同要归档到的分类"
                    clearable
                    filterable
                  >
                    <el-option
                      v-for="dict in archives"
                      :key="dict.id"
                      :label="dict.archivesName"
                      :value="dict.id"
                    />
                  </el-select>
                </el-form-item>
              </td>
            </tr>
            <tr>
              <td class="tdLabel" width="15%">合同归属部门</td>
              <td width="35%">
                <el-form-item>
                  <ComSelectDept
                    ref="ComSelectDept"
                    v-model="form.drafterDepartArray"
                    clearable
                  />
                </el-form-item>
              </td>
            </tr>
            <tr>
              <td class="tdLabel" width="15%">合同类型</td>
              <td width="35%">
                <el-form-item>
                  <el-cascader
                    v-model="form.contractTypeArray"
                    :options="contractTypeOptions"
                    collapse-tags
                    clearable
                    :props="{
                      children: 'children',
                      value: 'id',
                      label: 'name',
                      checkStrictly: false,
                      multiple: false,
                    }"
                    style="width: 100%"
                    placeholder="请选择合同类型"
                  />
                </el-form-item>
              </td>
            </tr>
            <tr>
              <td class="tdLabel" width="15%">合同生效时间</td>
              <td width="35%">
                <el-form-item>
                  <el-date-picker
                    v-model="form.effectiveTimeRange"
                    type="daterange"
                    range-separator="至"
                    start-placeholder="生效开始日期"
                    end-placeholder="生效截止日期"
                    value-format="timestamp"
                    clearable
                    style="width: 100%"
                  />
                </el-form-item>
              </td>
            </tr>
          </table>
        </div>
      </div>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button :loading="buttonLoading" type="primary" @click="prev"
        >上一步</el-button
      >
      <el-button :loading="buttonLoading" type="primary" v-if="step == 0" @click="submitForm1"
        >下一步</el-button
      >
      <el-button :loading="buttonLoading" type="primary" v-if="step == 1" @click="checkInfo"
        >确认</el-button
      >
      <el-button @click="cancel">取 消</el-button>
    </div>
  </el-dialog>
</template>
<script>
import { listAllArchives } from "@/api/conf/archives.js";
import CredentialTransfer from "@/components/CredentialTransfer";
import CredentialSelect from "@/components/CredentialSelect";
import { getContractType } from "@/api/conf/contractType";
import { mapGetters } from "vuex";
import ComSelectDept from "@/views/report/ComSelectDept/ComSelectDept.vue";
import {
  batchArchiveStep1,
  batchArchiveStep2,
} from "@/api/contract/archivesFile";
export default {
  components: {
    CredentialTransfer,
    CredentialSelect,
    ComSelectDept,
  },
  data() {
    return {
      open: false,
      step: 0,
      buttonLoading: false,
      type: "",
      archives: [],
      // 合同类型
      contractTypeOptions: [],
      pageLoading: false,
      selectedContract: [],
      form: {
        contractChargeName: undefined,
        contractChargeId: undefined,
        endTime: undefined, //合同结束时间
        effectiveTime: undefined, //合同生效时间
        contractType: undefined,
        renewedStatus: undefined,
        applyDeptId: undefined,
        archiveId: undefined,
        contractTypeArray: [],
        drafterDepartArray: [],
        drafterDepartId: undefined,
        effectiveTimeRange: undefined,
        archiveContractIds: [],
      },
      rules: {
        archiveId: [
          { required: true, message: "请选择档案分类", trigger: "change" },
        ],
      },
    };
  },
  computed: {
    ...mapGetters(["userInfo"]),
  },
  created() {
    this.getContractType();
    this.getArchives();
  },
  methods: {
    init() {
      this.open = true;
      this.step = 0;
      this.form = {
        contractChargeName: undefined,
        contractChargeId: undefined,
        endTime: undefined, //合同结束时间
        effectiveTime: undefined, //合同生效时间
        contractType: undefined,
        renewedStatus: undefined,
        applyDeptId: undefined,
        archiveId: undefined,
        contractTypeArray: [],
        drafterDepartArray: [],
        drafterDepartId: undefined,
        effectiveTimeRange: undefined,
        archiveContractIds: [],
      };
    },
    prev(){
      if(this.step  > 0){
        this.step = this.step - 1;
      }
    },
    getArchives() {
      listAllArchives().then((res) => {
        // console.log(res);
        this.archives = res.data;
      });
    },
    cancel() {
      this.open = false;
      this.$emit("close");
    },
    /** 查询合同类型 */
    getContractType() {
      getContractType().then((response) => {
        this.contractTypeOptions = response.data;
      });
    },
    submitForm1() {
      this.$refs["form"].validate((valid) => {
        if (valid) {
          this.form.drafterDepartId = this.form.drafterDepartArray.length
            ? this.form.drafterDepartArray[
                this.form.drafterDepartArray.length - 1
              ]
            : undefined;
          this.pageLoading = true;
          batchArchiveStep1(this.form)
            .then((res) => {
              this.selectedContract = res.data;
              //console.log(this.selectedContract);
              this.step = 1;
              this.pageLoading = false;
            })
            .catch(() => {
              this.pageLoading = false;
            });
        }
      });
    },
    checkInfo() {
      let data = this.$refs.selectedTable.$refs.JTable.selection;
      if (data.length == 0) {
        this.$message({
          type: "error",
          message: "请选择要归档的合同",
        });
      } else {
        this.$confirm('共选择了'+data.length+'份合同，是否确认归档?', '提示', {
              confirmButtonText: '确定',
              cancelButtonText: '取消',
              type: 'warning'
            }).then(() => {
              //data数据转为id数组
              this.form.archiveContractIds = data.map((item) => item.id);
              this.submitForm2();
            });
      }
    },
    
    submitForm2() {
      this.pageLoading = true;
      batchArchiveStep2(this.form)
        .then((res) => {
          this.pageLoading = false;
          this.$message({
            type: "success",
            message: "归档成功!",
          });
          this.open = false;
          this.$emit("close");
        })
        .catch(() => {
          this.pageLoading = false;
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
