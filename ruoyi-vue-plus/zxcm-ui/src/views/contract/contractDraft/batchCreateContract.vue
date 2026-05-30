<template>
  <!-- 添加或修改合同草拟对话框 -->
  <el-dialog
    :title="title"
    :visible.sync="open"
    :width="width"
    append-to-body
    :close-on-click-modal="false"
    class="Jdialog Jdialog_center"
  >
    <div>
      <el-steps :active="activeStep" align-center style="padding-bottom: 20px">
        <el-step title="填写基本信息"></el-step>
        <el-step title="完善合同信息"></el-step>
      </el-steps>

      <el-form
        ref="form"
        :model="form"
        :rules="rules"
        label-width="80px"
        v-if="activeStep == 0"
        style="margin: 0 100px"
      >
        <el-form-item label="合同名称" prop="contractName">
          <el-input
            v-model="form.contractName"
            placeholder="请输入合同名称"
            maxlength="40"
            show-word-limit
            :readonly="!isAdd"
          />
        </el-form-item>
        <el-form-item label="合同类型" prop="contractTypeArray">
          <el-cascader
            ref="cascaderItem"
            v-model="form.contractTypeArray"
            :options="contractTypeOptions"
            :disabled="!isAdd"
            :props="{
              children: 'children',
              value: 'id',
              label: 'name',
              checkStrictly: false,
            }"
            style="width: 100%"
            placeholder="请选择合同类型"
            @change="handleChange"
          />
          <el-input v-if="false" v-model="form.contractTypeName" />
        </el-form-item>
        <el-form-item label="关联类型" prop="relatedType">
          <el-select
            v-model="form.relatedType"
            placeholder="请选择关联类型"
            :disabled="!isAdd"
            style="width: 100%"
          >
            <el-option
              v-for="dict in dict.type.relate_type"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="关联合同" prop="relatedContractId">
          <el-input
            v-model="form.relatedContractName"
            placeholder="请选择关联合同"
            :readonly="true"
            show-word-limit
          >
            <el-button
              slot="append"
              type="primary"
              icon="el-icon-search"
              @click="selectContractDialogShow"
            />
          </el-input>
        </el-form-item>
        <el-form-item label="合同份数" prop="contractNum">
          <el-input-number
            v-model="form.contractNum"
            :min="1"
            :max="100"
            placeholder="请输入合同份数"
            controls-position="right"
            style="width: 100%"
          />
        </el-form-item>
      </el-form>
      <div v-if="activeStep == 1">
        <el-row>
          <el-table :has-c="false" :has-n-o="false" :data="contractBatchList">
            <el-table-column
              label="序号"
              align="center"
              prop="contractName"
              width="80"
            >
              <template slot-scope="scope">
                合同{{ scope.$index + 1 }}
              </template>
            </el-table-column>
            <el-table-column
              label="合同名"
              align="center"
              prop="contractName"
              width="180"
            >
              <template slot-scope="scope">
                <el-input
                  v-model="scope.row.contractName"
                  placeholder="请输入合同名称"
                  maxlength="40"
                  show-word-limit
                />
              </template>
            </el-table-column>
            <el-table-column
              label="关联类型"
              align="center"
              prop="contractName"
              width="140"
            >
              <template slot-scope="scope">
                <el-select
                  v-model="scope.row.relatedType"
                  placeholder="请选择关联类型"
                  style="width: 100%"
                  @change="changeRelatedType"
                >
                  <el-option
                    v-for="dict in dict.type.relate_type"
                    :key="dict.value"
                    :label="dict.label"
                    :value="dict.value"
                  />
                </el-select>
              </template>
            </el-table-column>
            <el-table-column
              label="关联合同"
              align="center"
              prop="contractName"
              width="140"
            >
              <template slot-scope="scope">
                {{ scope.row.relatedContractName }}
              </template>
            </el-table-column>
            <el-table-column
              label="合同金额（含税）"
              align="center"
              prop="contractName"
              width="190"
            >
              <template slot-scope="scope">
                <MoneyInput
                  v-model="scope.row.amount"
                  placeholder="请输入合同金额"
                  maxlength="17"
                  show-word-limit
                  style="width: 100%"
                />
              </template>
            </el-table-column>
            <el-table-column
              label="文件上传"
              align="center"
              prop="contractName"
              width="360"
            >
              <template slot-scope="scope">
                <FileUploadContract
                  upload-module="contract"
                  :limit="200"
                  :file-size="70"
                  :file-type="fileType"
                  :show-files="false"
                  style="width: 100%"
                  @uploadSuccess="fileUploadSuccess($event, scope.row)"
                />
                <el-table
                  :data="scope.row.selectedFiles"
                  :show-header="false"
                  style="width: 100%"
                >
                  <el-table-column prop="name" label="文件名" />
                  <el-table-column label="文件类型" width="40">
                    <template slot-scope="scope1">
                      <el-tag v-if="scope1.row.type == 0" size="mini"
                        >正文</el-tag
                      >
                      <el-tag
                        v-if="scope1.row.type == 1"
                        size="mini"
                        type="success"
                        >附件</el-tag
                      >
                    </template>
                  </el-table-column>
                  <el-table-column label="操作" width="110">
                    <template slot-scope="scope1">
                      <el-button
                        :disabled="scope1.row.type == 0 "
                        size="mini"
                        type="text"
                        @click="changeMainFile(scope.row, scope1.row)"
                        >设为正文</el-button
                      >
                      <el-button
                        size="mini"
                        type="text"
                        @click="deleteSelectedFile(scope, scope1)"
                        >删除</el-button
                      >
                    </template>
                  </el-table-column>
                </el-table>
              </template>
            </el-table-column>
          </el-table>
        </el-row>
      </div>
    </div>
    <div slot="footer" class="dialog-footer">
      <el-button type="primary" @click="nextStep" v-if="activeStep==0">下一步</el-button>
      <el-button type="primary" @click="prevStep" v-if="activeStep==1">上一步</el-button>
      <el-button :loading="buttonLoading" type="primary" @click="showConfirm" v-if="activeStep==1"
        >确 定</el-button
      >
      <el-button @click="cancel">取 消</el-button>
    </div>
    <selectContractDialog
      ref="selectContractDialog"
      @addContract="addRelatedContract"
      @deleteContract="unSelectedContract"
    />
  </el-dialog>
</template>
<script>
import selectContractDialog from "@/views/components/BizDialog/SelectContractDialog";
import { getContractTypeEnable } from "@/api/conf/contractType";
import { parseTime } from "@/utils/ruoyi";
import {
  listContractTemplate,
  listContractDraft,
  getContractDraft,
  delContractDraft,
  addContractDraft,
  addContractDraftBatch,
  updateContractDraft,
} from "@/api/contract/contractDraft";
import { applySign } from "@/api/contract/contractTask";
export default {
  dicts: ["CONTRACT_REVIEW_STATUS", "relate_type"],
  components: {
    selectContractDialog,
  },
  data() {
    return {
      width: "900px",
      activeStep: 0,
      title: "",
      // 合同类型
      contractTypeOptions: [],
      contractType: [],
      templateListLoading: false,
      templateList: [],
      //合同数组
      contractBatchList: [],
      isAdd: true,
      // 是否显示弹出层
      open: false,
      // 表单参数
      form: {
        id: undefined,
        contractName: undefined,
        contractType: undefined,
        relatedContractId: undefined,
        relatedContractName: undefined,
        relatedContractCode: undefined,
        relatedType: "main",
        relatedTime: undefined,
        contractTemplateId: undefined,
        contractTemplateType: undefined,
        drafterName: undefined,
        drafterId: undefined,
        fileGroup: undefined,
        fileGroupsVersion: undefined,
        fileGroupsVersionName: undefined,
        currentReviewer: undefined,
        currentReviewerId: undefined,
        projectId: undefined,
        projectName: undefined,
        projectCode: undefined,
        fileGroupsId: undefined,
        coordinationStatus: "0",
        contractCollaborators: undefined,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        delFlag: undefined,
        remarks: undefined,
        tenantId: undefined,
        contractTypeName: undefined,
        selectedFiles: [],
        contractStock: "0",
        contractNum: 5,
      },
      loading: false,
      selectedTemplate: {},
      selectedFiles: [],
      activeName: "first",
      buttonLoading: false,
      isRenew: false,
      oldContract: {},
      contractList: [],
      // 文件类型
      // xlsx  doc  docx xls pdf png jpg jpeg
      fileType: [
        "doc",
        "docx",
        "wps",
        "xls",
        "xlsx",
        "pdf",
        "png",
        "jpg",
        "jpeg",
      ],
      // 表单校验
      rules: {
        id: [{ required: true, message: "主键不能为空", trigger: "blur" }],
        contractName: [
          { required: true, message: "合同名称不能为空", trigger: "blur" },
        ],
        contractTypeArray: [
          { required: true, message: "合同类型不能为空", trigger: "change" },
        ],
      },
    };
  },
  created() {
    this.getContractType();
  },
  methods: {
    add() {
      this.reset();
      this.activeStep = 0;
      this.open = true;
      this.isAdd = true;
      this.isRenew = false;
      this.title = "合并创建合同";
      this.contractBatchList = [];
    },
    nextStep() {
      //验证表单
      if (this.form.contractNum && this.form.contractNum < 2) {
        this.$message({
          message: "合同数量必须大于2",
          type: "warning",
        });
        return;
      } else {
        this.$refs["form"].validate((valid) => {
        if (valid) {
          this.contractBatchList = [];
          for (var i = 0; i < this.form.contractNum; i++) {
            this.contractBatchList.push({
              contractName: this.form.contractName,
              relatedContractId: this.form.relatedContractId,
              relatedContractName: this.form.relatedContractName
                ? this.form.relatedContractName
                : "无",
              relatedContractCode: this.form.relatedContractCode,
              relatedType: this.form.relatedType,
              selectedFiles: [],
            });
          }
          this.width = "1200px";
          this.activeStep = 1;
        }});
      }
    },
    prevStep() {
      this.width = "900px";
      this.activeStep = 0;
      
    },
    showConfirm() {
      //验证信息
      //合同名不能为空，合同文件必须有，合同文件必须有正文，合同金额必须大于等于0
      for (let index = 0; index < this.contractBatchList.length; index++) {
        let item = this.contractBatchList[index];
        if (item.contractName.trim() == "") {
          //提示合同名不能为空
          this.$message.error("‘合同" + (index + 1) +"’的合同名不能为空");
          return;
        }
        //合同金额，字符串转数字判断不能小于0，不能为空
        if (item.amount == "" || item.amount < 0) {
          //提示合同金额不能为空且必须大于等于0
          this.$message.error("‘合同" + (index + 1) +"’的合同金额不能为空且必须大于等于0");
          return;
        }
        //合同文件必须有
        if (item.selectedFiles.length == 0) {
          //提示合同文件必须有
          this.$message.error("‘合同" + (index + 1) +"’的合同文件必须上传");
          return;
        } else {
          var hasMainFile = false;
          item.selectedFiles.forEach((file) => {
            if (file.type == "0") {
             hasMainFile = true;
            } 
          });

          if (!hasMainFile) {
            //提示合同文件必须有正文
            this.$message.error("‘合同" + (index + 1) +"’的合同文件必须有正文");
            return;
          }
        }
        
      };

      //弹出框让用户确认是否已经确认信息无误要提交
      this.$confirm("一旦提交，合同内容将无法进行修改，是否确认提交？", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      })
        .then(() => {
          this.submitForm();
        })
        .catch(() => {
          
        });
    },
    updateContract(row) {
      this.loading = true;
      this.reset();
      const id = row.id || this.ids;
      getContractDraft(id).then((response) => {
        response.data.contractTypeArray = JSON.parse(
          response.data.contractType
        );
        this.selectedFiles = JSON.parse(response.data.fileGroup);
        this.loading = false;
        this.form = response.data;
        this.open = true;
        this.isAdd = false;
        this.title = "修改合同";
      });
    },
    // 文件上传回调
    fileUploadSuccess(file, row) {
      const data = {
        uid: file.uid,
        name: file.name,
        from: "upload",
        type: 1, // 0正文，1附件
      };

      if (row.selectedFiles.length == 0) {
        data.type = 0;
      }

      row.selectedFiles.push(data);
    },
    changeMainFile(row, data) {
      this.$confirm("确认要修改合同主文件吗?", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      })
        .then(() => {
          // 遍历文件
          for (let i = 0; i < row.selectedFiles.length; i++) {
            if (row.selectedFiles[i].uid === data.uid) {
              row.selectedFiles[i].type = "0";
            } else {
              row.selectedFiles[i].type = "1";
            }
          }
        })
        .catch(() => {});
    },
    deleteSelectedFile(scope, scope1) {
      this.$confirm("确认要删除 " + scope1.row.name + "?", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      }).then(() => {
        scope.row.selectedFiles.splice(scope1.$index, 1);
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    update() {},
    /** 查询合同类型 */
    getContractType() {
      getContractTypeEnable().then((response) => {
        this.contractTypeOptions = response.data;
      });
    },
    handleChange(value) {
      if (value != undefined && value.length > 0) {
        const pathLabels =
          this.$refs["cascaderItem"].getCheckedNodes()[0].pathLabels;
        this.form.contractTypeName = pathLabels[pathLabels.length - 1];
        // 清空选择的模板数据
        this.selectedTemplate = undefined;
        this.templateList = [];
        // 根据合同类型查询模板
        this.getTemplate(value[value.length - 1]);
      }
    },
    getTemplate(contractType) {
      this.templateListLoading = true;
      listContractTemplate({ contractType: contractType }).then((res) => {
        res.data = res.data.map((x) => {
          x.borderColor = "#e6ebf5";
          x.selected = false;
          x.num = x.attachmentsArray ? x.attachmentsArray.length + 1 : 1;
          return x;
        });
        this.templateList = res.data;
        this.templateListLoading = false;
      });
    },
    changeTemplate(data) {
      if (data.selected) {
        this.templateList = this.templateList.map((x) => {
          x.borderColor = "#e6ebf5";
          x.selected = false;
          return x;
        });
        data.selected = false;
        data.borderColor = "#e6ebf5";
        this.selectedTemplate = undefined;
      } else {
        this.templateList = this.templateList.map((x) => {
          x.borderColor = "#e6ebf5";
          x.selected = false;
          return x;
        });
        data.selected = true;
        data.borderColor = "#1890ff";
        this.selectedTemplate = data;
      }

      // 将主文件都改为附件
      for (let i = 0; i < this.selectedFiles.length; i++) {
        this.selectedFiles[i].type = "1";
      }
    },
    // 表单重置
    reset() {
      this.form = {
        id: undefined,
        contractName: undefined,
        contractType: undefined,
        relatedContractId: undefined,
        relatedContractName: undefined,
        relatedContractCode: undefined,
        relatedType: "main",
        relatedTime: undefined,
        contractTemplateId: undefined,
        contractTemplateType: undefined,
        drafterName: undefined,
        drafterId: undefined,
        fileGroup: undefined,
        fileGroupsVersion: undefined,
        fileGroupsVersionName: undefined,
        currentReviewer: undefined,
        currentReviewerId: undefined,
        projectId: undefined,
        projectName: undefined,
        projectCode: undefined,
        fileGroupsId: undefined,
        coordinationStatus: "0",
        contractCollaborators: undefined,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        delFlag: undefined,
        remarks: undefined,
        tenantId: undefined,
        contractTypeName: undefined,
        selectedFiles: [],
        contractStock: "0",
        contractNum: 5,
      };
      this.selectedFiles = [];
      this.selectedTemplate = undefined;
      this.templateList = [];
      this.resetForm("form");
    },
    selectContractDialogShow() {
      this.$refs.selectContractDialog.show();
    },
    addRelatedContract(row) {
      this.form.relatedContractId = row.id;
      this.form.relatedContractName = row.contractName;
    },
    unSelectedContract() {
      this.form.relatedContractId = undefined;
      this.form.relatedContractName = undefined;
    },
    /** 提交按钮 */
    submitForm() {
      let that = this;
      this.buttonLoading = true;
      this.form.contractType = JSON.stringify(this.form.contractTypeArray);

      this.form.contractTemplateId = undefined;
      this.form.batchJson = this.contractBatchList;

      addContractDraftBatch(this.form)
        .then((response) => {
          let contractInfo = response.data;
          if (that.isRenew) {
            //续签的标注原合同状态
            applySign({ id: that.oldContract.id, renewedStatus: 2 })
              .then((response) => {
                this.$modal.msgSuccess("新增成功");
                this.open = false;
                //通知刷新待办
                this.$EventBus.$emit("updateTipCount");
                this.$router.push({
                  path: "/contract/contractDraft",
                  query: { openId: contractInfo.id },
                });
              })
              .finally(() => {});
          } else {
            this.$modal.msgSuccess("新增成功");
            this.open = false;

            this.$emit("applyAudit", contractInfo);
            //this.$emit('reload')
          }
        })
        .finally(() => {
          this.buttonLoading = false;
        });
    },
    changeRelatedType() {
      //如果第一个合同是主合同，后面的合同改为子合同或者补充协议，则需要清空关联合同
      if (this.contractBatchList[0].relatedType == "main") {
        this.contractBatchList.forEach((item) => {
          if (item.relatedType != "main") {
            item.relatedContractId = "";
            item.relatedContractCode = "";
            item.relatedContractName = "合同1";
          } else {
            item.relatedContractId = this.form.relatedContractId;
            item.relatedContractName = this.form.relatedContractName
              ? this.form.relatedContractName
              : "无";
            item.relatedContractCode = this.form.relatedContractCode;
          }
        });
      } else {
        this.contractBatchList.forEach((item) => {
          item.relatedContractId = this.form.relatedContractId;
          item.relatedContractName = this.form.relatedContractName
            ? this.form.relatedContractName
            : "无";
          item.relatedContractCode = this.form.relatedContractCode;
        });
      }
    },
  },
};
</script>
<style lang="scss" scoped>
.form-header-custom {
  display: flex;
  justify-content: space-between;
  align-items: center;
  border-bottom: 1px solid #dcdfe6;
  .form-header-title {
    display: inline-block;
    padding: 10px 0;
    font-size: 16px;
    font-weight: 600;
  }
}

.template-number {
  padding: 10px;
  color: #909399;
}

.template-title {
  padding: 10px;
  font-size: 16px;
  line-height: 1.5;
  //设置只显示一行，超过一行显示...
  white-space: nowrap;
  text-overflow: ellipsis;
  overflow: hidden;
}

.template-info {
  padding: 10px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  font-size: 12px;

  &.bg {
    background: #ebeef5;
  }

  .template-time {
    color: #909399;
  }
}
</style>
