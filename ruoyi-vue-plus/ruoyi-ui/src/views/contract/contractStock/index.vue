<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form
          v-show="showSearch"
          ref="queryForm"
          :model="queryParams"
          size="small"
          :inline="true"
          label-width="68px"
        >
          <el-col :span="6">
            <el-form-item label="合同名" prop="contractName">
              <el-input
                v-model="queryParams.contractName"
                placeholder="请输入合同名"
                maxlength="40"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="创建时间" prop="createTimeRange">
              <el-date-picker
                v-model="queryParams.createTimeRange"
                type="daterange"
                range-separator="至"
                start-placeholder="开始日期"
                end-placeholder="结束日期"
                value-format="timestamp"
                :default-time="['00:00:00', '23:59:59']"
                clearable
                @change="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合同类型" prop="contractTypeArray">
              <el-cascader
                v-model="queryParams.contractTypeArray"
                :options="contractTypeOptions"
                :props="{
                  children: 'children',
                  value: 'id',
                  label: 'name',
                  checkStrictly: false,
                }"
                placeholder="请选择合同类型"
                @change="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item>
              <el-button
                type="primary"
                icon="el-icon-search"
                size="mini"
                @click="handleQuery"
              >搜索</el-button>
              <el-button
                icon="el-icon-refresh"
                size="mini"
                @click="resetQuery"
              >重置</el-button>
            </el-form-item>
          </el-col>
        </el-form>
      </el-row>
      <div class="Jcommon-layout-main Jflex-main">
        <div class="Jcommon-head">
          <el-row :gutter="10" class="mb8" style="width: 100%">
            <el-col :span="1.5">
              <el-button
                v-hasPermi="['contract:contractStock:add']"
                type="primary"
                plain
                icon="el-icon-plus"
                size="mini"
                @click="handleAdd"
              >创建</el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button
                v-hasPermi="['contract:contractStock:import']"
                type="primary"
                plain
                icon="el-icon-upload2"
                size="mini"
                @click="handleImport"
              >导入</el-button>
            </el-col>
            <right-toolbar
              :show-search.sync="showSearch"
              @queryTable="getList"
            />
          </el-row>
        </div>

        <JTable
          v-loading="loading"
          :has-c="false"
          :has-n-o="true"
          :data="contractDraftList"
        >
          <el-table-column v-if="false" label="主键" align="center" prop="id" />
          <el-table-column
            label="合同名称"
            align="center"
            prop="contractName"
          />
          <el-table-column
            label="合同编号"
            align="center"
            prop="contractCode"
          />
          <el-table-column
            label="合同类型"
            align="center"
            prop="contractTypeName"
            width="120"
          />
          <el-table-column
            label="合同状态"
            align="center"
            prop="contractStatus"
            width="120"
          >
            <template slot-scope="scope">
              <el-tag>
                {{ getContractStatusLabel(scope.row.contractStatus) }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column
            label="创建时间"
            align="center"
            prop="createTime"
            width="180"
          >
            <template slot-scope="scope">
              <span>{{ parseTime(scope.row.createTime, "{y}-{m}-{d}") }}</span>
            </template>
          </el-table-column>
          <el-table-column
            label="生效时间"
            align="center"
            prop="effectiveTime"
            width="180"
          >
            <template slot-scope="scope">
              <span>{{
                parseTime(scope.row.effectiveTime, "{y}-{m}-{d}")
              }}</span>
            </template>
          </el-table-column>
          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
            width="180"
          >
            <template slot-scope="scope">
              <el-button
                v-if="scope.row.contractStatus != '0'"
                size="mini"
                type="text"
                icon="el-icon-search"
                @click="showContract(scope.row)"
              >查看</el-button>
              <el-button
                v-if="scope.row.contractStatus != '0'"
                v-hasPermi="['contract:contractStock:edit']"
                size="mini"
                type="text"
                icon="el-icon-document-checked"
                @click="showEdit(scope.row)"
              >修改</el-button>
              <el-button
                v-if="scope.row.contractStatus != '0'"
                v-hasPermi="['contract:contractStock:changeFile']"
                size="mini"
                type="text"
                icon="el-icon-upload2"
                @click="changeSealFile(scope.row)"
              >变更文件</el-button>
              <el-button
                v-if="scope.row.contractStatus != '0'"
                v-hasPermi="['contract:contractStock:download']"
                size="mini"
                type="text"
                icon="el-icon-download"
                @click="handleDownload(scope.row)"
              >下载</el-button>
              <el-button
                v-if="scope.row.contractStatus == '0'"
                size="mini"
                type="text"
                icon="el-icon-document-checked"
                @click="showApply(scope.row)"
              >完善信息</el-button>
              <el-button
                v-if="scope.row.contractStatus != '0'"
                v-hasPermi="['contract:contractStock:cancel']"
                size="mini"
                type="text"
                icon="el-icon-document-remove"
                @click="cancelContract(scope.row)"
              >作废</el-button>
              <el-button
                v-if="scope.row.contractStatus != '0'"
                v-hasPermi="['contract:contractStock:delete']"
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDelete(scope.row)"
              >删除</el-button>
            </template>
          </el-table-column>
        </JTable>

        <pagination
          v-show="total > 0"
          :total="total"
          :page.sync="queryParams.pageNum"
          :limit.sync="queryParams.pageSize"
          @pagination="getList"
        />
      </div>
    </div>

    <!-- 存量合同导入对话框 -->
    <el-dialog
      :title="upload.title"
      :visible.sync="upload.open"
      width="600px"
      append-to-body
    >
      <el-alert title="使用说明" :closable="false" show-icon type="info" style="margin-bottom: 10px">
        <div slot="" style="font-size: 12px; line-height: 18px">
          如果您是第一次使用该功能，请点击下载使用手册 <el-link
            type="primary"
            :underline="false"
            style="font-size: 12px; vertical-align: baseline"
            @click="downloadTips()"
          >点击下载使用手册</el-link><br>
          <b>1:</b> 合同导入之前需要先上传合同文件  <el-link
            type="primary"
            :underline="false"
            style="font-size: 12px; vertical-align: baseline"
            @click="toDocManage()"
          >点击上传文件</el-link>
          <br>
          <b>2:</b> 下载合同模板。 <el-link
            type="primary"
            :underline="false"
            style="font-size: 12px; vertical-align: baseline"
            @click="importTemplate"
          >点击下载模板</el-link><br>
          <b>3:</b> 完善基本信息之后再上传。 <br>

        </div>
      </el-alert>
      <el-upload
        ref="upload"
        :limit="1"
        accept=".xlsx, .xls"
        :headers="upload.headers"
        :action="upload.url + '?updateSupport=' + upload.updateSupport"
        :disabled="upload.isUploading"
        :on-progress="handleFileUploadProgress"
        :on-success="handleFileSuccess"
        :auto-upload="false"
        drag
      >
        <i class="el-icon-upload" />

        <div class="el-upload__text">上传excel开始导入，<em>点击上传</em></div>

      </el-upload>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitFileForm">确 定</el-button>
        <el-button @click="upload.open = false">取 消</el-button>
      </div>
    </el-dialog>
    <contractInfo-dialog ref="triggerContractDialog" />
    <createContract ref="createContract" @reload="getList()" />
    <apply-form
      v-if="showApplyForm"
      ref="applyForm"
      @close="showApplyForm = false"
      @refresh="refresh"
    />
    <changeSealFile ref="changeSealFile" @refresh="getList" />
    <doc-dialog ref="triggerDocDialog" />
    <contract-cancel ref="contractCancel" @refresh="refresh" />
  </div>
</template>

<script>
import { getToken } from '@/utils/auth'
import { getContractTypeEnable } from '@/api/conf/contractType'
import docDialog from '@/views/components/BizDialog/DocDialog/index.vue'
import contractInfoDialog from '@/views/components/BizDialog/ContractInfoDialog/index.vue'
import createContract from '@/views/contract/contractDraft/createContract.vue'
import applyForm from '@/views/contract/contractDraft/apply.vue'
import request from '@/utils/request'
import docManage from '@/views/conf/document'
import changeSealFile from '@/views/contract/contractTask/changeSealFile.vue'
import contractCancel from '@/views/contract/contractStock/contractCancel.vue'
import {
  delContractDraft
} from '@/api/contract/contractDraft'
export default {
  dicts: ['CONTRACT_REVIEW_STATUS', 'CONTRACT_STATUS'],

  components: { docDialog, contractInfoDialog, createContract, applyForm, docManage, changeSealFile, contractCancel },
  data() {
    return {
      showApplyForm: false,
      // 合同类型
      contractTypeOptions: [],
      activeName: 'first',
      contractType: [],
      templateListLoading: false,
      templateList: [],
      // 按钮loading
      buttonLoading: false,
      selectedFiles: [],
      selectedTemplate: {},
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 合同草拟表格数据
      contractDraftList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        contractName: undefined,
        contractType: undefined,
        contractTypeArray: undefined,
        contractCollaborators: undefined,
        contractStock: '1'
      },
      // 表单参数
      form: {},
      // 存量合同导入参数
      upload: {
        // 是否显示弹出层
        open: false,
        // 弹出层标题
        title: '',
        // 是否禁用上传
        isUploading: false,
        // 是否更新已经存在的用户数据
        updateSupport: 0,
        // 设置上传的请求头部
        headers: { token: 'Bearer ' + getToken() },
        // 上传的地址
        url:
          process.env.VUE_APP_BASE_API + '/contract/contractStock/importData',
        templateUrl: '/contract/contractStock/importTemplate',
        tipsUrl: '/contract/contractStock/importTemplateTips'
      }
    }
  },
  created() {
    this.getList()
    this.getContractType()
  },
  methods: {
    toDocManage() {
      this.$router.push({ path: '/contractStock/document' })
    },
    /** 查询合同列表 */
    getList() {
      this.loading = true

      request({
        url: '/contract/contractStock/list',
        method: 'get',
        params: this.queryParams
      }).then((response) => {
        this.contractDraftList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    handleAdd() {
      this.$refs.createContract.addStock()
    },
    showContract(row) {
      this.$refs.triggerContractDialog.show(row.id)
    },
    refresh() {
      this.showApplyForm = false
      this.handleQuery()
    },
    // 显示合同审批申请框
    showApply(row) {
      this.showApplyForm = true
      this.$nextTick(() => {
        this.$refs.applyForm.init(row.id)
      })
    },
    // 显示合同修改
    showEdit(row) {
      this.showApplyForm = true
      this.$nextTick(() => {
        this.$refs.applyForm.init(row.id, false)
      })
    },
    getContractStatusLabel(val) {
      for (var i = 0; i < this.dict.type.CONTRACT_STATUS.length; i++) {
        const obj = this.dict.type.CONTRACT_STATUS[i]

        if (obj.value == val) {
          return obj.label
        }
      }
    },
    /** 查询合同类型 */
    async getContractType() {
      await getContractTypeEnable().then((response) => {
        this.contractTypeOptions = response.data

        this.form.contractTypeId = this.contractTypeOptions[0].id
        this.$forceUpdate()
      })
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm('queryForm')
      this.queryParams.contractType = undefined
      this.queryParams.contractTypeArray = undefined
      this.handleQuery()
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.queryParams.contractType = JSON.stringify(
        this.queryParams.contractTypeArray
      )
      this.getList()
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 表单重置
    reset() {},
    handleDownload(row) {
      this.$refs.triggerDocDialog.show(row.id, row.contractName)
    },
    handleChange(value) {
      const pathLabels =
        this.$refs['cascaderItem'].getCheckedNodes()[0].pathLabels
      this.form.contractTypeName = pathLabels[pathLabels.length - 1]
      // 清空选择的模板数据
      this.selectedTemplate = undefined
      this.templateList = []
      // 根据合同类型查询模板
      this.getTemplate(value[value.length - 1])
    },
    /** 导入按钮操作 */
    handleImport() {
      this.upload.title = '存量合同导入'
      this.upload.open = true
    },
    /** 下载模板操作 */
    importTemplate() {
      this.download(
        this.upload.templateUrl,
        {},
        `存量合同_${new Date().getTime()}.xlsx`
      )
    },
    // 下载使用手册
    downloadTips() {
      this.download(
        this.upload.tipsUrl,
        {},
        `存量合同使用手册_${new Date().getTime()}.docx`
      )
    },
    // 文件上传中处理
    handleFileUploadProgress(event, file, fileList) {
      this.upload.isUploading = true
    },
    // 文件上传成功处理
    handleFileSuccess(response, file, fileList) {
      this.upload.open = false
      this.upload.isUploading = false
      this.$refs.upload.clearFiles()
      this.$alert(
        "<div style='overflow: auto;overflow-x: hidden;max-height: 70vh;padding: 10px 20px 0;'>" +
          response.msg +
          '</div>',
        '导入结果',
        { dangerouslyUseHTMLString: true }
      )
      this.getList()
    },

    // 提交上传文件
    submitFileForm() {
      this.$refs.upload.submit()
    },

    // 更新双章
    changeSealFile(row) {
      this.$refs.changeSealFile.showDialog(row)
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids
      const contractName = row.contractName
      this.$modal
        .confirm('是否确认删除合同合同名称为"' + contractName + '"的数据项？')
        .then(() => {
          this.loading = true
          return delContractDraft(ids)
        })
        .then(() => {
          this.loading = false
          this.getList()
          this.$modal.msgSuccess('删除成功')
        })
        .finally(() => {
          this.loading = false
        })
    },
    cancelContract(row) {
      this.$refs.contractCancel.show(row)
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
<style>
.el-upload-dragger {
  width: 560px !important;
}
</style>
