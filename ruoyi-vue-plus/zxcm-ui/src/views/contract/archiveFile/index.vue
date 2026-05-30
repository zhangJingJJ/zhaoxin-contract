<template>
  <div class="Jcommon-layout">
    <div v-show="firstShow" class="Jcommon-layout-center">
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
            <el-form-item label="合同编号" prop="contractCode">
              <el-input
                v-model="queryParams.contractCode"
                placeholder="请输入合同编号"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合同名称" prop="contractName">
              <el-input
                v-model="queryParams.contractName"
                placeholder="请输入合同名称"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="所属归档" prop="archivesId">
              <el-select
                v-model="queryParams.archivesId"
                placeholder="请选择档案"
                clearable
                size="small"
                :filterable="true"
                :filter-method="onArchiveSelect"
                @focus="onArchiveSelectFocus"
                @change="handleQuery"
              >
                <el-option
                  v-for="item in archiveOptions"
                  :key="item.id"
                  :label="item.archivesName"
                  :value="item.id"
                />
              </el-select>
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
                type="primary"
                plain
                icon="el-icon-download"
                size="mini"
                @click="batchArchive"
              >批量归档</el-button>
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
          :has-no="false"
          :data="contractDraftList"
        >
          <el-table-column
            label="合同编号"
            align="center"
            prop="contractCode"
          />
          <el-table-column
            label="合同名称"
            align="center"
            prop="contractName"
          />
          <el-table-column
            label="合同负责人"
            align="center"
            prop="contractChargeName"
          />
          <el-table-column
            label="所属档案"
            align="center"
            prop="archivesName"
          />
          <el-table-column
            label="归档时间"
            align="center"
            prop="contractArchivesTime"
          />
          <el-table-column
            label="合同正文是否归档"
            align="center"
            prop="mainFileToArchive"
          >
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.BOOLEAN_STATUS"
                :value="scope.row.mainFileToArchive"
              />
            </template>
          </el-table-column>
          <el-table-column
            label="所有文件已归档"
            align="center"
            prop="mainFileToArchive"
          >
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.BOOLEAN_STATUS"
                :value="scope.row.noArchive == '1' ? '0' : '1'"
              />
            </template>
          </el-table-column>

          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
            width="240"
            fixed="right"
          >
            <template slot-scope="scope">
              <el-button
                v-hasPermi="['contract:activeFile:viewContract']"
                size="mini"
                type="text"
                icon="el-icon-search"
                @click="handleContractView(scope.row)"
              >查看合同</el-button>
              <el-button
                v-if="scope.row.contractArchivesId == null"
                size="mini"
                type="text"
                icon="el-icon-lock"
                @click="handleOpenArchives(scope.row)"
              >选择档案</el-button>
              <el-button
                v-if="scope.row.contractArchivesId != null"
                size="mini"
                type="text"
                icon="el-icon-lock"
                @click="handleOpenArchives(scope.row)"
              >更换档案</el-button>
              <el-button
                v-hasPermi="['contract:activeFile:handle']"
                size="mini"
                type="text"
                icon="el-icon-unlock"
                :disabled="
                  scope.row.contractArchivesId == null
                "
                @click="handleShowSecond(scope.row)"
              >文件归档</el-button>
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
    <!-- 登记对话框 -->
    <el-dialog
      title="选择档案"
      :visible.sync="open"
      width="1200px"
      append-to-body
      :close-on-click-modal="false"
      class="Jdialog Jdialog_center"
    >
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form
          ref="queryArchiveForm"
          :model="queryArchiveParams"
          size="small"
          :inline="true"
          label-width="68px"
        >
          <el-col :span="6" v-if="false">
            <el-form-item label="档案编号" prop="archivesCode" >
              <el-input
                v-model="queryArchiveParams.archivesCode"
                placeholder="请输入档案编号"
                clearable
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="档案名称" prop="archivesName">
              <el-input
                v-model="queryArchiveParams.archivesName"
                placeholder="请输入档案名称"
                clearable
                @keyup.enter.native="handleArchiveQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="存放地点" prop="archivesStorageLocation">
              <el-input
                v-model="queryArchiveParams.archivesStorageLocation"
                placeholder="请输存放地点"
                clearable
                @keyup.enter.native="handleArchiveQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item>
              <el-button
                type="primary"
                icon="el-icon-search"
                size="mini"
                @click="handleArchiveQuery"
              >搜索</el-button>
              <el-button
                icon="el-icon-refresh"
                size="mini"
                @click="resetArchiveQuery"
              >重置</el-button>
            </el-form-item>
          </el-col>
        </el-form>
      </el-row>
      <div class="Jcommon-layout-main Jflex-main">
        <el-table
          v-loading="loading"
          :has-c="false"
          :has-no="false"
          :data="archiveList"
          style="min-height: 150px"
        >
          <el-table-column
            label="档案编号"
            align="center"
            prop="archivesCode"
            v-if="false"
          />
          <el-table-column
            label="档案名称"
            align="center"
            prop="archivesName"
          />
          <el-table-column label="档案年份" align="center" prop="archivesYear">
            <template slot-scope="scope">
              <span>{{ parseTime(scope.row.archivesYear, "{y}") }}</span>
            </template>
          </el-table-column>
          <el-table-column
            label="档案密级"
            align="center"
            prop="archivesClassified"
          >
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.SECRET_LEVEL"
                :value="scope.row.archivesClassified"
              />
            </template>
          </el-table-column>
          <el-table-column
            label="存放地点"
            align="center"
            prop="archivesStorageLocation"
          />
          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
          >
            <template slot-scope="scope">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleSelectArchive(scope.row)"
              >选择</el-button>
            </template>
          </el-table-column>
        </el-table>

        <pagination
          v-show="archiveTotal > 0"
          :total="archiveTotal"
          :page.sync="queryArchiveParams.pageNum"
          :limit.sync="queryArchiveParams.pageSize"
          @pagination="getArchiveList"
        />
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="cancel">关 闭</el-button>
      </div>
    </el-dialog>

    <div
      v-show="secondShow"
      class="Jcommon-layout-center"
      style="flex-direction: column"
    >
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-col :span="18">
          <div
            class="el-col el-col-8"
            style="padding-left: 8px; padding-right: 8px"
          >
            <div class="el-form-item el-form-item--small">
              <label
                for="contractCode"
                class="el-form-item__label"
                style="width: 68px"
              >合同名称</label>
              <div class="el-form-item__content">
                <div class="el-input el-input--small el-input--suffix">
                  {{ selectContractName }}
                </div>
                <!---->
              </div>
            </div>
          </div>
        </el-col>
        <el-col :span="6" style="display:flex; justify-content:flex-end">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-plus"
            @click="handleAdd()"
          >{{ buttonName }}</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-arrow-left"
            @click="showFirst()"
          >返回合同列表</el-button>
        </el-col>
      </el-row>
      <el-tabs
        v-model="activeName"
        style="padding-left: 15px; padding-right: 15px; background-color: white"
        @tab-click="handleTabStep"
      >
        <el-tab-pane label="文件归档" name="first" />
        <el-tab-pane label="履行凭证" name="second" />
      </el-tabs>
      <div v-if="activeName == 'first'" class="Jcommon-layout-main Jflex-main">
        <JTable
          v-loading="loading"
          :has-c="false"
          :has-no="false"
          :data="archiveFileList"
        >
          <el-table-column v-if="false" label="主键" align="center" prop="id" />
          <el-table-column
            label="文件类型"
            align="center"
            prop="contractArchiveType"
          >
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.CONTRACT_FILE_TYPE"
                :value="scope.row.contractArchiveType"
              />
            </template>
          </el-table-column>
          <el-table-column label="文件名称" align="center" prop="fileName" />
          <el-table-column
            label="上传人"
            align="center"
            prop="uploadUserName"
          />
          <el-table-column
            label="文件归档时间"
            align="center"
            prop="archiveTime"
          />
          <el-table-column label="是否归档" align="center" prop="status">
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.CONTRACT_FILING_STATUS"
                :value="scope.row.status"
              />
            </template>
          </el-table-column>
          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
            width="300"
          >
            <template slot-scope="scope">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-view"
                @click="handleView(scope.row)"
              >查看文件</el-button>
              <el-button
                size="mini"
                type="text"
                icon="el-icon-lock"
                :disabled="scope.row.status != '1'"
                @click="handleFiling(scope.row)"
              >确认归档</el-button>

              <el-button
                v-show="scope.row.id != null && scope.row.otherId == null"
                size="mini"
                type="text"
                icon="el-icon-delete"
                :disabled="scope.row.status != '1'"
                @click="handleDelFiling(scope.row)"
              >删除</el-button>

            </template>
          </el-table-column>
        </JTable>
      </div>
      <div v-if="activeName == 'second'" class="Jcommon-layout-main Jflex-main">
        <JTable
          v-loading="loading"
          :has-c="false"
          :has-no="false"
          :data="pingjuFileList"
        >
          <el-table-column v-if="false" label="主键" align="center" prop="id" />
          <el-table-column
            label="文件类型"
            align="center"
            prop="contractArchiveType"
          >
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.JOB_LEAVE_MESSAGE_FILE_TYPE"
                :value="scope.row.contractArchiveType"
              />
            </template>
          </el-table-column>
          <el-table-column label="文件名称" align="center" prop="fileName" />
          <el-table-column
            label="上传人"
            align="center"
            prop="uploadUserName"
          />
          <el-table-column
            label="文件归档时间"
            align="center"
            prop="archiveTime"
          />
          <el-table-column label="是否归档" align="center" prop="status">
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.CONTRACT_FILING_STATUS"
                :value="scope.row.status"
              />
            </template>
          </el-table-column>
          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
            width="300"
          >
            <template slot-scope="scope">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-view"
                @click="handleView(scope.row)"
              >查看文件</el-button>
              <el-button
                size="mini"
                type="text"
                icon="el-icon-lock"
                :disabled="scope.row.status != '1'"
                @click="handleFiling(scope.row)"
              >确认归档</el-button>
              <el-button
                v-show="scope.row.id != null && scope.row.otherId == null"
                size="mini"
                type="text"
                icon="el-icon-delete"
                :disabled="scope.row.status != '1'"
                @click="handleDelFiling(scope.row)"
              >删除</el-button>
            </template>
          </el-table-column>
        </JTable>
      </div>
    </div>
    <!-- 上传文件 -->
    <el-dialog
      title="上传文件"
      :visible.sync="uploadOpen"
      width="600px"
      append-to-body
      :close-on-click-modal="false"
      class="Jdialog Jdialog_center"
    >
      <el-form
        ref="uploadForm"
        :model="uploadForm"
        :rules="uploadRules"
        label-width="100px"
      >
        <el-row
          v-if="contractArchiveTypeShow1"
          :gutter="12"
          style="display: flex"
        >
          <el-col :span="24">
            <el-form-item label="文件类型" prop="contractArchiveType">
              <el-select
                v-model="uploadForm.contractArchiveType"
                placeholder="请选择文件类型"
                clearable
              >
                <el-option
                  v-for="dict in dict.type.CONTRACT_FILING_FILE_TYPE"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row
          v-if="contractArchiveTypeShow2"
          :gutter="12"
          style="display: flex"
        >
          <el-col :span="24">
            <el-form-item label="文件类型" prop="contractArchiveType">
              <el-select
                v-model="uploadForm.contractArchiveType"
                placeholder="请选择文件类型"
                clearable
              >
                <el-option
                  v-for="dict in dict.type.JOB_LEAVE_MESSAGE_FILE_TYPE"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="12" style="display: flex">
          <el-col :span="24">
            <el-form-item label="附件" prop="fileId">
              <FileUploadContract
                upload-module="archivesFile"
                :limit="1"
                :file-size="70"
                :value="fileValue"
                :file-type="fileType"
                :show-files="true"
                style="width: 100%"
                @uploadSuccess="fileUploadSuccess($event)"
              />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button
          :loading="buttonLoading"
          type="primary"
          @click="submitUploadForm"
        >确 定</el-button>
        <el-button @click="uploadCancel">取 消</el-button>
      </div>
    </el-dialog>
    <contractInfo-dialog ref="triggerContractDialog" />
    <batch-archive ref="batchArchive" @close="handleQuery"/>
  </div>
</template>

<script>
import {
  pageContract,
  updateArchive,
  listArchiveInfos,
  updateArchivesFile,
  delArchivesFile,
  addArchivesFile
} from '@/api/contract/archivesFile'
import { listArchives } from '@/api/conf/archives'
import contractInfoDialog from '@/views/components/BizDialog/ContractInfoDialog/index.vue'
import batchArchive from "./batchArchive.vue"
export default {
  dicts: [
    'BOOLEAN_STATUS',
    'JOB_LEAVE_MESSAGE_FILE_TYPE',
    'CONTRACT_FILE_TYPE',
    'CONTRACT_FILING_STATUS',
    'CONTRACT_FILING_FILE_TYPE',
    'SECRET_LEVEL'
  ],
  components: { contractInfoDialog, batchArchive },
  data() {
    return {
      // 合同类型
      contractTypeOptions: [],
      contractType: [],
      // 按钮loading
      buttonLoading: false,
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
      // 第一屏显示 和第二屏幕
      firstShow: true,
      secondShow: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        contractName: undefined,
        contractCode: undefined,
        archivesId: undefined
      },
      queryArchiveOptions: {
        pageNum: 1,
        pageSize: 10,
        archivesName: undefined
      },
      archiveOptions: [],
      // 表单参数
      form: {},
      disputeOpen: false,
      disputeTitle: '',
      queryArchiveForm: {},
      archiveList: [],
      archiveTotal: 0,
      queryArchiveParams: {
        pageNum: 1,
        pageSize: 10,
        archivesCode: undefined,
        archivesName: undefined,
        archivesStorageLocation: undefined
      },
      disputeDataForm: {
        name: undefined,
        nodeTime: undefined,
        remark: undefined,
        fileId: undefined
      },
      // 表单校验
      rules: {
        contractDisputesReason: [
          { required: true, message: '纠纷说明不能为空', trigger: 'blur' }
        ]
      },
      uploadRules: {
        contractArchiveType: [
          { required: true, message: '文件类型不能为空', trigger: 'blur' }
        ],
        fileId: [{ required: true, message: '文件必须上传', trigger: 'blur' }]
      },
      fileType: ['doc', 'docx', 'wps', 'xls', 'xlsx', 'pdf', 'jpg', 'png'],
      uploadFile: {},
      fileValue: [],
      selectContractName: '',
      buttonName: '上传合同文件',
      activeName: 'first',
      archiveFileList: [],
      pingjuFileList: [],
      selectArchiveParams: {},
      listArchiveParams: {
        contractFileType: '1'
      },
      uploadOpen: false,
      uploadForm: {
        contractArchiveType: undefined
      },
      contractArchiveTypeShow1: true,
      contractArchiveTypeShow2: false
    }
  },
  created() {
    this.getList()
    // 监听更新事件
    this.$EventBus.$on("reloadPage", (data) => {
      this.firstShow = true
      this.secondShow = false
      this.getList();
    }); 
  },
  beforeDestroy(){
      //移除监听事件
      this.$EventBus.$off("reloadPage")
  },
  methods: {
    batchArchive() {
      this.$refs.batchArchive.init();
    },
    /** 查询合同草拟列表 */
    getList() {
      this.loading = true
      pageContract(this.queryParams).then((response) => {
        this.contractDraftList = response.rows
        this.total = response.total

        this.loading = false
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.form = {
        id: undefined,
        contractName: undefined,
        contractCode: undefined,
        archiveName: undefined
      }
      this.resetForm('form')
    },
    onArchiveSelectFocus() {
      this.onArchiveSelect('')
    },
    onArchiveSelect(e) {
      this.queryArchiveOptions.archivesName = e
      listArchives(this.queryArchiveOptions).then((response) => {
        this.archiveOptions = response.rows
      })
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm('queryForm')
      this.handleQuery()
    },
    showFirst() {
      this.firstShow = true
      this.secondShow = false
      this.getList()
    },
    fileUploadSuccess(file) {
      this.uploadFile = {
        uid: file.uid,
        name: file.name,
        form: 'upload'
      }
    },
    // 档案管理查询
    handleArchiveQuery() {
      this.queryArchiveParams.pageNum = 1
      this.getArchiveList()
    },
    handleView(row) {
      const pathInfo = this.$router.resolve({
        path: '/fileView',
        query: { id: '', file: row.fileId }
      })
      window.open(pathInfo.href, '_document')
    },
    resetArchiveQuery() {
      this.resetForm('queryArchiveForm')
      this.handleArchiveQuery()
    },
    getArchiveList() {
      this.loading = true
      listArchives(this.queryArchiveParams).then((response) => {
        this.archiveList = response.rows
        this.archiveTotal = response.total
        this.loading = false
      })
    },
    handleOpenArchives(row) {
      this.selectArchiveParams.id = row.id
      this.open = true
      this.handleArchiveQuery()
    },
    /** 选择档案 */
    handleSelectArchive(row) {
      this.loading = true
      updateArchive({
        archivesId: row.id,
        archivesName: row.archivesName,
        id: this.selectArchiveParams.id
      }).then((response) => {
        this.getList()
        this.$modal.msgSuccess('归档成功')
        this.open = false
        this.loading = false
      })
    },
    handleShowSecond(row) {
      this.firstShow = false
      this.secondShow = true
      this.selectContractName = row.contractName
      this.listArchiveParams.contractDraftId = row.id
      this.handleListArchiveInfos()
    },
    handleTabStep() {
      if (this.activeName === 'first') {
        this.buttonName = '上传合同文件'
        this.listArchiveParams.contractFileType = '1'
        this.handleListArchiveInfos()
      } else {
        this.buttonName = '上传履行凭证'
        this.listArchiveParams.contractFileType = '2'
        this.handleListArchiveInfos()
      }
    },
    handleListArchiveInfos() {
      this.loading = true
      listArchiveInfos(this.listArchiveParams).then((response) => {
        if (this.listArchiveParams.contractFileType === '2') {
          this.pingjuFileList = response.rows
        } else {
          this.archiveFileList = response.rows
        }

        this.loading = false
      })
    },
    handleFiling(row) {
      this.$modal
        .confirm('是否确认归档选择数据项？')
        .then(() => {
          this.loading = true
          return updateArchivesFile({
            id: row.id,
            contractDraftId: this.listArchiveParams.contractDraftId,
            contractFileType: this.listArchiveParams.contractFileType,
            contractArchiveType: row.contractArchiveType,
            fileName: row.fileName,
            fileId: row.fileId,
            uploadUserName: row.uploadUserName,
            otherId: row.otherId
          })
        })
        .then(() => {
          this.loading = false
          this.handleListArchiveInfos()
          this.$modal.msgSuccess('归档成功')
        })
        .finally(() => {
          this.loading = false
        })
    },
    handleDelFiling(row) {
      this.$modal
        .confirm('是否确认删除选择数据项？')
        .then(() => {
          this.loading = true
          return delArchivesFile(row.id)
        })
        .then(() => {
          this.loading = false
          this.handleListArchiveInfos()
          this.$modal.msgSuccess('删除成功')
        })
        .finally(() => {
          this.loading = false
        })
    },
    handleAdd() {
      this.uploadFormReset()
      this.uploadOpen = true
      if (this.listArchiveParams.contractFileType === '1') {
        this.contractArchiveTypeShow1 = true
        this.contractArchiveTypeShow2 = false
      } else {
        this.contractArchiveTypeShow2 = true
        this.contractArchiveTypeShow1 = false
      }
    },
    uploadCancel() {
      this.uploadOpen = false
      this.uploadFormReset()
    },
    uploadFormReset() {
      this.resetForm('uploadForm')
      this.fileValue = []
    },
    submitUploadForm() {
      this.uploadForm.contractDraftId = this.listArchiveParams.contractDraftId
      this.uploadForm.contractFileType =
        this.listArchiveParams.contractFileType === undefined
          ? '1'
          : this.listArchiveParams.contractFileType
      this.uploadForm.fileId = this.uploadFile.uid
      this.uploadForm.fileName = this.uploadFile.name

      this.$refs['uploadForm'].validate((valid) => {
        if (valid) {
          this.buttonLoading = true
          addArchivesFile(this.uploadForm)
            .then((response) => {
              this.$modal.msgSuccess('保存成功')
              this.uploadOpen = false
              this.handleListArchiveInfos()
            })
            .finally(() => {
              this.buttonLoading = false
            })
        }
      })
    },
    /** 查看合同明细 */
    handleContractView(row) {
      this.$refs.triggerContractDialog.show(row.id)
    }
  }
}
</script>
