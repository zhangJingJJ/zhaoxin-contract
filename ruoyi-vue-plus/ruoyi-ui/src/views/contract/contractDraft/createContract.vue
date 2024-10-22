<template>
  <!-- 添加或修改合同草拟对话框 -->
  <el-dialog
    :title="title"
    :visible.sync="open"
    width="1200px"
    append-to-body
    :close-on-click-modal="false"
    class="Jdialog Jdialog_center"
  >
    <el-row :gutter="20" style="display: flex; min-height: 400px">
      <el-col :span="9" :xs="24">
        <div class="form-header-custom">
          <span class="form-header-title">基本信息</span>
        </div>
        &#160;
        <el-form ref="form" :model="form" :rules="rules" label-width="80px">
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
          <el-form-item v-if="selectedTemplate" label="模板文件">
            <ul class="el-upload-list">
              <li>
                <el-col :span="20">
                  <span class="el-icon-document">
                    {{ selectedTemplate.mainFileName }}</span>
                </el-col>
                <el-col :span="4">
                  <el-tag size="mini">正文</el-tag>
                </el-col>
              </li>
              <li
                v-for="(temp, index) in selectedTemplate.attachmentsArray"
                :key="index"
              >
                <el-col :span="20">
                  <span class="el-icon-document">
                    {{ temp.attachmentFileName }}
                  </span>
                </el-col>
                <el-col :span="4">
                  <el-tag size="mini" type="success">附件</el-tag>
                </el-col>
              </li>
            </ul>
          </el-form-item>

          <el-form-item label="上传文件" prop="fileGroup">
            <FileUploadContract
              upload-module="contract"
              :limit="200"
              :file-size="70"
              :file-type="fileType"
              :show-files="false"
              style="width: 100%"
              @uploadSuccess="fileUploadSuccess($event)"
            />
          </el-form-item>

          <el-form-item label="" prop="">
            <el-table
              :data="selectedFiles"
              :show-header="false"
              style="width: 100%"
            >
              <el-table-column prop="name" label="文件名" />
              <el-table-column label="文件类型" width="40">
                <template slot-scope="scope">
                  <el-tag v-if="scope.row.type == 0" size="mini">正文</el-tag>
                  <el-tag
                    v-if="scope.row.type == 1"
                    size="mini"
                    type="success"
                  >附件</el-tag>
                </template>
              </el-table-column>
              <el-table-column label="操作" width="110">
                <template slot-scope="scope">
                  <el-button
                    :disabled="scope.row.type == 0 || selectedTemplate"
                    size="mini"
                    type="text"
                    @click="changeMainFile(scope.row)"
                  >设为正文</el-button>
                  <el-button
                    size="mini"
                    type="text"
                    @click="deleteSelectedFile(scope)"
                  >删除</el-button>
                </template>
              </el-table-column>
            </el-table>
          </el-form-item>
        </el-form>
      </el-col>
      <el-col :span="15" :xs="24" style="max-height: 70vh; overflow-y: auto">
        <el-tabs v-model="activeName">
          <el-tab-pane-ext
            v-loading="templateListLoading"
            label="模板库"
            name="first"
          >
            <template #content>
              <el-row :gutter="12">
                <el-col
                  v-for="(temp, index) in templateList"
                  :key="index"
                  :span="8"
                  style="margin-bottom: 12px"
                >
                  <el-card
                    shadow="hover"
                    :body-style="{ padding: '0px' }"
                    :style="{ borderColor: temp.borderColor }"
                  >
                    <div class="template-number">
                      {{ temp.templateCode }}
                    </div>
                    <el-tooltip
                      class="item"
                      effect="dark"
                      :content="temp.templateName"
                      placement="top"
                    >
                      <div class="template-title">{{ temp.templateName }}</div>
                    </el-tooltip>

                    <div class="template-info">
                      <span>模板文件数：{{ temp.num }}</span>
                      <el-link
                        :underline="false"
                        type="primary"
                        @click="changeTemplate(temp)"
                      >{{ temp.selected ? "取消选择" : "选择模板" }}</el-link>
                    </div>
                    <div class="template-info bg">
                      <span style="display: none">创建人：</span>
                      <span
                        class="template-time"
                      >发布时间：{{
                        parseTime(temp.createTime, "{y}-{m}-{d}")
                      }}</span>
                    </div>
                  </el-card>
                </el-col>
              </el-row>
              <el-empty
                v-if="templateList.length == 0"
                description="未找到合适的模板"
              />
            </template>
          </el-tab-pane-ext>
        </el-tabs>
      </el-col>
    </el-row>
    <div slot="footer" class="dialog-footer">
      <el-button
        :loading="buttonLoading"
        type="primary"
        @click="submitForm"
      >确 定</el-button>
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
import selectContractDialog from '@/views/components/BizDialog/SelectContractDialog'
import { getContractTypeEnable } from '@/api/conf/contractType'
import { parseTime } from '@/utils/ruoyi'
import {
  listContractTemplate,
  listContractDraft,
  getContractDraft,
  delContractDraft,
  addContractDraft,
  updateContractDraft
} from '@/api/contract/contractDraft'
import { applySign } from "@/api/contract/contractTask";
export default {
  dicts: ['CONTRACT_REVIEW_STATUS', 'relate_type'],
  components: {
    selectContractDialog
  },
  data() {
    return {
      title: '',
      // 合同类型
      contractTypeOptions: [],
      contractType: [],
      templateListLoading: false,
      templateList: [],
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
        relatedType: 'main',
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
        coordinationStatus: '0',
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
        contractStock: '0'
      },
      loading: false,
      selectedTemplate: {},
      selectedFiles: [],
      activeName: 'first',
      buttonLoading: false,
      isRenew: false,
      oldContract: {},
      // 文件类型
      // xlsx  doc  docx xls pdf png jpg jpeg
      fileType: [
        'doc',
        'docx',
        'wps',
        'xls',
        'xlsx',
        'pdf',
        'png',
        'jpg',
        'jpeg'
      ],
      // 表单校验
      rules: {
        id: [{ required: true, message: '主键不能为空', trigger: 'blur' }],
        contractName: [
          { required: true, message: '合同名称不能为空', trigger: 'blur' }
        ],
        contractTypeArray: [
          { required: true, message: '合同类型不能为空', trigger: 'change' }
        ]
        // fileGroup : [
        //   { required: true, message: "合同文件不能为空", trigger: "change" },
        // ],
      }
    }
  },
  created() {
    this.getContractType()
  },
  methods: {
    add() {
      this.reset()
      this.open = true
      this.isAdd = true
      this.isRenew = false;
      this.title = '创建合同'
    },
    renew(row) {
      this.reset()
      this.open = true
      this.isRenew = true
      this.isAdd = true
      this.title = '合同续签'
      this.form.contractType = row.contractType;
      this.form.relatedContractId = row.id;
      this.form.contractTypeName = row.contractTypeName;
      this.form.relatedContractName = row.contractName;
      this.form.contractTypeArray = JSON.parse(row.contractType);
      this.oldContract = row;
      
      //加载模板
      this.getTemplate(this.form.contractTypeArray[this.form.contractTypeArray.length - 1])
    },

    addStock() {
      this.reset()
      this.open = true
      this.isAdd = true
      this.title = '创建存量合同'
      this.isRenew = false;
      this.form.contractStock = '1'
    },
    updateContract(row) {
      this.loading = true
      this.reset()
      const id = row.id || this.ids
      getContractDraft(id).then((response) => {
        response.data.contractTypeArray = JSON.parse(
          response.data.contractType
        )
        this.selectedFiles = JSON.parse(response.data.fileGroup)
        this.loading = false
        this.form = response.data
        this.open = true
        this.isAdd = false
        this.title = '修改合同'
      })
    },
    // 文件上传回调
    fileUploadSuccess(file) {
      const data = {
        uid: file.uid,
        name: file.name,
        from: 'upload',
        type: 1 // 0正文，1附件
      }

      if (this.selectedFiles.length == 0 && this.selectedTemplate == undefined) {
        data.type = 0
      }

      this.selectedFiles.push(data)
    },
    changeMainFile(data) {
      this.$confirm('确认要修改合同主文件吗?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(() => {
          // 遍历文件
          for (let i = 0; i < this.selectedFiles.length; i++) {
            if (this.selectedFiles[i].uid === data.uid) {
              this.selectedFiles[i].type = '0'
            } else {
              this.selectedFiles[i].type = '1'
            }
          }
        })
        .catch(() => {})
    },
    deleteSelectedFile(scope) {
      this.$confirm('确认要删除 ' + scope.row.name + '?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.selectedFiles.splice(scope.$index, 1)
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    update() {},
    /** 查询合同类型 */
    getContractType() {
      getContractTypeEnable().then((response) => {
        this.contractTypeOptions = response.data
      })
    },
    handleChange(value) {
      if (value != undefined && value.length > 0) {
        const pathLabels =
          this.$refs['cascaderItem'].getCheckedNodes()[0].pathLabels
        this.form.contractTypeName = pathLabels[pathLabels.length - 1]
        // 清空选择的模板数据
        this.selectedTemplate = undefined
        this.templateList = []
        // 根据合同类型查询模板
        this.getTemplate(value[value.length - 1])
      }
    },
    getTemplate(contractType) {
      this.templateListLoading = true
      listContractTemplate({ contractType: contractType }).then((res) => {
        res.data = res.data.map((x) => {
          x.borderColor = '#e6ebf5'
          x.selected = false
          x.num = x.attachmentsArray ? x.attachmentsArray.length + 1 : 1
          return x
        })
        this.templateList = res.data
        this.templateListLoading = false
      })
    },
    changeTemplate(data) {
      if (data.selected) {
        this.templateList = this.templateList.map((x) => {
          x.borderColor = '#e6ebf5'
          x.selected = false
          return x
        })
        data.selected = false
        data.borderColor = '#e6ebf5'
        this.selectedTemplate = undefined
      } else {
        this.templateList = this.templateList.map((x) => {
          x.borderColor = '#e6ebf5'
          x.selected = false
          return x
        })
        data.selected = true
        data.borderColor = '#1890ff'
        this.selectedTemplate = data
      }

      // 将主文件都改为附件
      for (let i = 0; i < this.selectedFiles.length; i++) {
        this.selectedFiles[i].type = '1'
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
        relatedType: 'main',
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
        coordinationStatus: '0',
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
        contractStock: '0'
      }
      this.selectedFiles = []
      this.selectedTemplate = undefined
      this.templateList = []
      this.resetForm('form')
    },
    selectContractDialogShow() {
      this.$refs.selectContractDialog.show()
    },
    addRelatedContract(row) {
      this.form.relatedContractId = row.id
      this.form.relatedContractName = row.contractName
    },
    unSelectedContract() {
      this.form.relatedContractId = undefined
      this.form.relatedContractName = undefined
    },
    /** 提交按钮 */
    submitForm() {
      let that = this;
      this.form.fileGroup = JSON.stringify(this.selectedFiles)
      this.$refs['form'].validate((valid) => {
        if (valid) {
          this.buttonLoading = true
          this.form.contractType = JSON.stringify(this.form.contractTypeArray)
          if (this.selectedTemplate != undefined) {
            this.form.contractTemplateId = this.selectedTemplate.id
            this.form.fileGroup = JSON.stringify([])
          } else {
            this.form.contractTemplateId = undefined
            this.form.fileGroup = JSON.stringify(this.selectedFiles)
          }

          if (this.form.id != null) {
            updateContractDraft(this.form)
              .then((response) => {
                this.$modal.msgSuccess('修改成功')
                this.open = false
                this.$emit('reload')
              })
              .finally(() => {
                this.buttonLoading = false
              })
          } else {
            addContractDraft(this.form)
              .then((response) => {
                let contractInfo = response.data;
                if (that.isRenew ) {
                  //续签的标注原合同状态
                  applySign({ id: that.oldContract.id, renewedStatus: 2 })
                    .then((response) => {
                      this.$modal.msgSuccess('新增成功')
                      this.open = false
                      //通知刷新待办
                      this.$EventBus.$emit("updateTipCount");
                      this.$router.push({ path: '/contract/contractDraft', query: {openId: contractInfo.id}})
                    })
                    .finally(() => {
                      
                    });
                } else {
                  this.$modal.msgSuccess('新增成功')
                  this.open = false
                  
                  this.$emit("applyAudit", contractInfo);
                  //this.$emit('reload')
                }
              })
              .finally(() => {
                this.buttonLoading = false
              })
          }
        }
      })
    }
  }
}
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

