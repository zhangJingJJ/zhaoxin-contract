<template>
  <!-- 添加或修改草稿箱对话框 -->
  <el-dialog
    :title="title"
    :visible.sync="open"
    width="1000px"
    append-to-body
    :close-on-click-modal="false"
    class="Jdialog Jdialog_center"
  >
    <el-form ref="form" :model="form" :rules="rules" label-width="130px">
      <el-col :span="12">
        <el-form-item label="模板名称" prop="templateName">
          <el-input
            v-model="form.templateName"
            placeholder="请输入模板名称"
            maxlength="30"
            show-word-limit
          />
        </el-form-item>

        <el-form-item label="适用合同类型" prop="contractTypeArray">
          <el-cascader
            v-model="form.contractTypeArray"
            :options="contractTypeDropDownData"
            style="width: 100%"
            :props="{
              children: 'children',
              label: 'name',
              value: 'id',
              checkStrictly: false,
            }"
            clearable
          />
        </el-form-item>

        <!--
        <el-form-item label="是否为关联模板" prop="linkTemplateType">
          <el-radio-group
            v-model="form.linkTemplateType"
            @change="templateTypeChange"
          >
            <el-radio label="1">是</el-radio>
            <el-radio label="0">否</el-radio>
          </el-radio-group>
        </el-form-item>-->

        <el-form-item label="摘要">
          <el-input
            v-model="form.remarks"
            type="textarea"
            placeholder="请输入内容"
            maxlength="200"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="模板正文" prop="mainFileObj">
          <fileUploadMain v-model="form.mainFileObj" :file-size="50" />
        </el-form-item>

        <el-form-item v-show="false" label="正文格式" prop="mainFileFormat">
          <el-radio-group v-model="form.mainFileFormat">
            <el-radio label="0">格式合同</el-radio>
            <el-radio label="1">非格式合同</el-radio>
          </el-radio-group>
        </el-form-item>

        <el-form-item label="模板附件" prop="attachmentsArray">
          <FileUploadContract
            v-model="form.attachmentsArray"
            upload-module="template"
            :limit="10"
            :file-type="fileType"
            :file-size="50"
            style="width: 100%"
            disabled
          />
        </el-form-item>
      </el-col>
      <el-col :span="12">
        <el-form-item label="模板编号" prop="templateCode">
          <el-input
            v-model="form.templateCode"
            placeholder="发起审批后自动生成"
            show-word-limit
            readonly
          />
        </el-form-item>
        <el-form-item v-if="false" label="人员使用范围" prop="scopeUserArray">
          <org-select
            ref="userSelect"
            v-model="form.scopeUserArray"
            button-type="input"
            title="人员使用范围"
            type="user"
            class="mb-10"
          />
        </el-form-item>
        <el-form-item label="部门使用范围" prop="scopeDeptArray">
          <org-select
            ref="deptSelect"
            v-model="form.scopeDeptArray"
            button-type="input"
            title="部门使用范围"
            type="dept"
            class="mb-10"
          />
        </el-form-item>
        <!--
        <el-form-item
          v-if="form.linkTemplateType == '0'"
          label="关联模板"
          prop="linkTemplateArray"
        >
          <linkTemplate v-model="form.linkTemplateArray" />
        </el-form-item>-->
      </el-col>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button
        :loading="buttonLoading"
        type="primary"
        @click="submitForm"
      >确 定</el-button>
      <el-button @click="cancel">取 消</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { getContractTypeEnable } from '@/api/conf/contractType'
import { getBillCode } from '@/api/conf/billRule'
import {
  getTemplateDrafts,
  addTemplateDrafts,
  updateTemplateDrafts
} from '@/api/template/templateDrafts'
import FileUploadContract from '@/components/FileUploadContract/index'
import fileUploadMain from './fileUploadMain.vue'
import linkTemplate from './linkTemplate.vue'
import OrgSelect from '@/components/OrgSelect'
import OrgTransfer from '@/components/OrgTransfer'

export default {
  name: 'TemplateDraftsEditDialog',
  dicts: ['TEMPLATE_LINKTEMPLATETYPE_ENUMS'],
  components: {
    OrgTransfer,
    OrgSelect,
    fileUploadMain,
    FileUploadContract,
    linkTemplate
  },
  data() {
    return {
      // 加载状态
      loading: false,
      // 按钮loading
      buttonLoading: false,
      // 遮罩层
      dialogVisible: false,
      fileType: ['doc', 'docx', 'wps'],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        id: [{ required: true, message: '主键不能为空', trigger: 'blur' }],
        templateName: [
          { required: true, message: '模板名称不能为空', trigger: 'blur' }
        ],
        contractTypeArray: [
          {
            required: true,
            message: '适用合同类型不能为空',
            trigger: 'change'
          }
        ],
        linkTemplateType: [
          {
            required: true,
            message: '是否为关联模板不能为空',
            trigger: 'blur'
          }
        ],
        mainFileObj: [
          { required: true, message: '模板正文不能为空', trigger: 'change' }
        ],
        mainFileFormat: [
          { required: true, message: '正文格式不能为空', trigger: 'blur' }
        ],
        scopeUserArray: [
          { required: true, message: '人员适用范围不能为空', trigger: 'blur' }
        ],
        scopeDeptArray: [
          { required: true, message: '部门使用范围不能为空', trigger: 'blur' }
        ]
      },
      /* -----------------------------------custom data------------------------------------------*/
      // 合同类型下拉框数据
      contractTypeDropDownData: [],
      // 文件弹窗显示控制
      fileDiglogOpen: false,
      fileDiglogTitle: '',
      fileDiglogForm: {}
      /* -----------------------------------custom data------------------------------------------*/
    }
  },
  methods: {
    // 表单重置
    reset() {
      this.form = {
        id: undefined,
        templateName: undefined,
        contractType: undefined,
        contractTypeArray: [],
        linkTemplateType: '0',
        remarks: undefined,
        mainFileObj: undefined,
        mainFileFormat: '0',
        attachmentsArray: [],
        templateCode: undefined,
        scopeUserArray: [],
        scopeDeptArray: [],
        linkTemplateArray: []
      }
      this.resetForm('form')
    },

    templateTypeChange() {
      this.form.linkTemplateArray = []
    },
    show(id) {
      this.dialogVisible = true
      this.loading = true
      this.reset()
      this.getContractTypeDropDownData()
      this.open = true
      this.title = '新增模板'
      if (id != null) {
        this.getDetail(id)
        this.title = '修改模板'
      }
    },
    close() {
      this.dialogVisible = false
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 合同类型下拉框
    getContractTypeDropDownData() {
      getContractTypeEnable().then((response) => {
        this.contractTypeDropDownData = response.data
      })
    },
    /** 生成模板编号 */
    getTemplateCodeBySys() {
      const code = 'TEMPLATE_RULE'
      const queryCodeParams = {}
      // 流程编号
      queryCodeParams.flowCode = '1'
      // 合同类型编号
      queryCodeParams.contractTypeCode = '1'
      getBillCode(code, queryCodeParams).then((response) => {
        const name = response.data
        this.form.templateCode = name
      })
    },
    fileUpload() {
      this.fileDiglogOpen = true
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs['form'].validate((valid) => {
        if (valid) {
          this.buttonLoading = true
          const params = {}
          params.id = this.form.id
          params.templateName = this.form.templateName
          params.templateCode = this.form.templateCode

          params.contractTypeArray = this.form.contractTypeArray
          if (
            params.contractTypeArray != null &&
            params.contractTypeArray.length > 0
          ) {
            params.contractType =
              params.contractTypeArray[params.contractTypeArray.length - 1]
          }
          params.remarks = this.form.remarks
          params.linkTemplateType = this.form.linkTemplateType

          params.mainFilePath = this.form.mainFileObj.url
          params.mainFileName = this.form.mainFileObj.name
          params.mainFileId = this.form.mainFileObj.fileId
          params.mainFileFormat = this.form.mainFileFormat

          params.linkTemplateArray = this.form.linkTemplateArray

          params.attachmentsArray = []
          if (
            this.form.attachmentsArray != null &&
            this.form.attachmentsArray.length > 0
          ) {
            for (const index in this.form.attachmentsArray) {
              const obj = {}

              obj.fileId = this.form.attachmentsArray[index].uid
              obj.attachmentFileName = this.form.attachmentsArray[index].name
              obj.attachmentFilePath = this.form.attachmentsArray[index].url
              obj.attachmentFileFormat =
                this.form.attachmentsArray[index].fileFormat
              params.attachmentsArray.push(obj)
            }
          }
          params.scopeUserArray = []
          if (
            this.form.scopeUserArray != null &&
            this.form.scopeUserArray.length > 0
          ) {
            for (const index in this.form.scopeUserArray) {
              const obj = {}
              // 适用类型 0 部门 1人员
              obj.userId = this.form.scopeUserArray[index].id
              obj.scopeType = '1'
              params.scopeUserArray.push(obj)
            }
          }
          params.scopeDeptArray = []
          if (
            this.form.scopeDeptArray != null &&
            this.form.scopeDeptArray.length > 0
          ) {
            for (const index in this.form.scopeDeptArray) {
              const obj = {}
              // 适用类型 0 部门 1人员
              obj.deptId = this.form.scopeDeptArray[index].id
              obj.scopeType = '0'
              params.scopeDeptArray.push(obj)
            }
          }

          if (this.form.id != null) {
            updateTemplateDrafts(params)
              .then((response) => {
                this.$modal.msgSuccess('修改成功')
                this.open = false
                this.$parent.resetQuery()
              })
              .finally(() => {
                this.buttonLoading = false
              })
          } else {
            addTemplateDrafts(params)
              .then((response) => {
                this.$modal.msgSuccess('新增成功')
                this.open = false
                this.$parent.resetQuery()
              })
              .finally(() => {
                this.buttonLoading = false
              })
          }
        }
      })
    },
    /** 查询合同模板列表 */
    getDetail(id) {
      getTemplateDrafts(id).then((response) => {
        this.loading = false
        if (
          response.data.attachmentsArray != null &&
          response.data.attachmentsArray.length > 0
        ) {
          for (const index in response.data.attachmentsArray) {
            response.data.attachmentsArray[index].uid =
              response.data.attachmentsArray[index].id
            response.data.attachmentsArray[index].name =
              response.data.attachmentsArray[index].attachmentFileName
            response.data.attachmentsArray[index].url =
              response.data.attachmentsArray[index].attachmentFilePath
            response.data.attachmentsArray[index].fileFormat =
              response.data.attachmentsArray[index].attachmentFileFormat
          }
        }
        this.form = response.data
        //console.log(this.form)
        this.form.mainFileObj = {}
        this.form.mainFileObj.name = this.form.mainFileName
        this.form.mainFileObj.url = this.form.mainFilePath
        this.form.mainFileObj.fileId = this.form.mainFileId

        const tempScopeUserArray = []
        if (
          this.form.scopeUserArray != null &&
          this.form.scopeUserArray.length > 0
        ) {
          for (const index in this.form.scopeUserArray) {
            const obj = {}
            // 适用类型 0 部门 1人员
            obj.id = this.form.scopeUserArray[index].userId
            obj.type = 'user'
            obj.name = this.form.scopeUserArray[index].name
            tempScopeUserArray.push(obj)
          }
          this.form.scopeUserArray = tempScopeUserArray
        }

        const tempScopeDeptArray = []
        if (
          this.form.scopeDeptArray != null &&
          this.form.scopeDeptArray.length > 0
        ) {
          for (const index in this.form.scopeDeptArray) {
            const obj = {}
            // 适用类型 0 部门 1人员
            obj.id = this.form.scopeDeptArray[index].deptId
            obj.type = 'dept'
            obj.name = this.form.scopeDeptArray[index].name
            tempScopeDeptArray.push(obj)
          }
          this.form.scopeDeptArray = tempScopeDeptArray
        }
      })
    }
  }
}
</script>
<style lang="scss" scoped>
::v-deep .custom-label {
  font-size: 14px !important;
  color: #909399 !important;
}

::v-deep .custom-content {
  font-size: 16px !important;
  color: #303133 !important;
  font-weight: bold !important;
}

::v-deep .el-input-group__append,
.el-input-group__prepend {
  background-color: #1890ff;
  color: #fff;
}

.task-header {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.task-title {
  display: inline-block;
  margin-right: 15px;
  font-size: 20px;
  font-weight: bold;
}

.template-number {
  padding: 10px;
  color: #909399;
}

.template-title {
  padding: 10px;
  font-size: 16px;
  line-height: 1.5;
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
