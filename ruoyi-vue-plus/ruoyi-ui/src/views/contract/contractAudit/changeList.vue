<template>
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
          <el-form-item label="合同编号" prop="contractCode">
            <el-input
              v-model="queryParams.contractCode"
              placeholder="请输入合同编号"
              maxlength="40"
              @keyup.enter.native="handleQuery"
              clearable
            />
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="变更单号" prop="changeCode">
            <el-input
              v-model="queryParams.changeCode"
              placeholder="请输入变更单号"
              maxlength="40"
              @keyup.enter.native="handleQuery"
              clearable
            />
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="变更类型" prop="changeType">
            <el-select
              v-model="queryParams.changeType"
              placeholder="变更类型"
              clearable
              style="width: 100%"
              @change="handleQuery"
            >
              <el-option
                v-for="dict in dict.type.CONTRACT_CHANGE_TYPE"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="合作方" prop="partnerNames">
            <el-input
              v-model="queryParams.partnerNames"
              placeholder="请输入合同合同合作方"
              maxlength="60"
              @keyup.enter.native="handleQuery"
              clearable
            />
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="负责人" prop="contractChargeName">
            <el-input
              v-model="queryParams.contractChargeName"
              placeholder="请输入负责人"
              maxlength="60"
              @keyup.enter.native="handleQuery"
              clearable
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
      <JTable
        v-loading="loading"
        :has-c="false"
        :has-n-o="true"
        :data="contractAuditList"
        @selection-change="handleSelectionChange"
        :row-class-name="tableRowClassName"
      >
        <el-table-column v-if="false" label="主键" align="center" prop="id" />
        <el-table-column
          label="合同名称"
          align="center"
          prop="contractName"
          min-width="180"
          class-name="warn-text"
        />
        <el-table-column
          label="合同编号"
          align="center"
          prop="contractCode"
          min-width="140"
        />
        <el-table-column
          label="合作方"
          align="center"
          prop="partnerNames"
          min-width="200"
        />
        <el-table-column
          label="变更单号"
          align="center"
          prop="changeCode"
          min-width="140"
        />
        <el-table-column
          label="审批通过时间"
          align="center"
          prop="createTime"
          width="180"
        >
          <template slot-scope="scope">
            <span>{{
              parseTime(scope.row.createTime, "{y}-{m}-{d} {h}:{i}")
            }}</span>
          </template>
        </el-table-column>

        <el-table-column
          label="变更单状态"
          align="center"
          prop="contractStatus"
        >
          <template slot-scope="scope">
            <el-tag
              v-if="
                scope.row.changeStatus == '3' &&
                  scope.row.changeAuditStatus == '1'
              "
              type="primary"
            >
              审批中
            </el-tag>
            <el-tag
              v-if="
                scope.row.changeStatus == '3' &&
                  scope.row.changeAuditStatus == '3'
              "
              type="danger"
            >
              审批不通过
            </el-tag>
            <el-tag
              v-if="
                scope.row.changeStatus == '3' &&
                  scope.row.changeAuditStatus == '2'
              "
              type="success"
            >
              审批通过
            </el-tag>
            <el-tag
              v-if="
                scope.row.changeStatus == '4' &&
                  scope.row.changeStampStatus == '1'
              "
              type="primary"
            >
              盖章中
            </el-tag>
            <el-tag
              v-if="
                scope.row.changeStatus == '4' &&
                  scope.row.changeStampStatus == '2'
              "
              type="success"
            >
              已盖章
            </el-tag>
            <el-tag
              v-if="
                scope.row.changeStatus == '4' &&
                  scope.row.changeStampStatus == '3'
              "
              type="danger"
            >
              拒绝盖章
            </el-tag>
            <el-tag
              v-if="
                scope.row.changeStatus == '5' &&
                  scope.row.changeReviewStatus == '4'
              "
              type="text-primary"
            >
              待复核
            </el-tag>
            <el-tag
              v-if="
                scope.row.changeStatus == '5' &&
                  scope.row.changeReviewStatus == '5'
              "
              type="text-danger"
            >
              复核失败
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="合同负责人" align="center" prop="currentTask">
          <template slot-scope="scope">
            <span>{{ scope.row.contractChargeName }}</span>
          </template>
        </el-table-column>
        <el-table-column label="审批环节" align="center" prop="">
          <template slot-scope="scope">
            <span>{{ scope.row.currentTask }}</span>
          </template>
        </el-table-column>
        <el-table-column label="审批人" align="center" prop="">
          <template slot-scope="scope">
            <span>{{ scope.row.currentAssignee }}</span>
          </template>
        </el-table-column>
        <el-table-column
          label="操作"
          align="center"
          class-name="small-padding fixed-width"
          width="300"
          fixed="right"
        >
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-search"
              @click="showChange(scope.row)"
            >查看变更单</el-button>
            <template
              v-if="
                scope.row.changeStatus == '3' &&
                  scope.row.changeAuditStatus == '1'
              "
            >
              <el-button
                size="mini"
                type="text"
                icon="el-icon-back"
                @click="cancelApply(scope.row)"
              >撤销审批</el-button>
            </template>
            <template
              v-if="
                scope.row.changeStatus == '3' &&
                  scope.row.changeAuditStatus == '3'
              "
            >
              <!--审批失败-->
              <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="auditCancel(scope.row)"
              >撤销变更</el-button>
            </template>
            <template
              v-if="
                scope.row.changeStatus == '3' &&
                  scope.row.changeAuditStatus == '2'
              "
            >
              <!--审批通过-->
              <el-button
                size="mini"
                type="text"
                icon="el-icon-s-check"
                @click="handleSeal(scope.row)"
              >发起盖章</el-button>
            </template>
            <template v-if="scope.row.changeStatus == '4'">
              <!-- 盖章中-->
              <el-button
                size="mini"
                type="text"
                icon="el-icon-download"
                @click="handleDownload(scope.row)"
              >下载文档</el-button>
            </template>
            <template
              v-if="
                scope.row.changeStatus == '4' &&
                  scope.row.changeStampStatus == '3'
              "
            >
              <!--盖章失败-->
              <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="auditCancel(scope.row)"
              >撤销变更</el-button>
            </template>
            <template
              v-if="
                scope.row.changeStatus == '4' &&
                  scope.row.changeStampStatus == '2'
              "
            >
              <!--已盖章-->
              <el-button
                v-hasPermi="['contract:contractDraft:uploadStampedContract']"
                size="mini"
                type="text"
                icon="el-icon-upload"
                @click="uploadSealContract(scope.row)"
              >上传双章合同</el-button>
            </template>
            <template
              v-if="
                scope.row.changeStatus == '5' &&
                  scope.row.changeReviewStatus == '4'
              "
            />

            <template
              v-if="
                scope.row.changeStatus == '5' &&
                  scope.row.changeReviewStatus == '5'
              "
            >
              <!--复核失败-->
              <el-button
                v-hasPermi="['contract:contractDraft:uploadStampedContract']"
                size="mini"
                type="text"
                icon="el-icon-upload"
                @click="uploadSealContract(scope.row)"
              >上传双章合同</el-button>
            </template>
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
    <contractInfo-dialog ref="triggerContractDialog" />
    <!-- 发起盖章弹出框 -->
    <el-dialog
      :title="title"
      :visible.sync="sealOpen"
      width="1000px"
      height="500px"
      append-to-body
      :close-on-click-modal="false"
      class="Jdialog Jdialog_center"
    >
      <!-- <JTable v-loading="loading" :hasC="false" :hasNo="false" :data="sealList" lenght="500px"> -->
      <el-table :data="sealList" border style="width: 100%">
        <el-table-column
          label="公司名称"
          align="center"
          prop="signingSubjectName"
        />
        <el-table-column label="印章信息">
          <template slot-scope="scope">
            <el-table border :data="scope.row.sealList">
              <el-table-column
                label="印章类型"
                align="center"
                prop="sealType"
                width="100px"
              >
                <template slot-scope="scope">
                  <dict-tag
                    :options="dict.type.SEAL_TYPE"
                    :value="scope.row.sealType"
                  />
                </template>
              </el-table-column>
              <!-- <el-table-column
                label="印章名称"
                align="center"
                prop="sealName"
              /> -->
              <el-table-column
                label="盖章部门"
                align="center"
                prop="custodyDepartmentName"
              />
              <el-table-column
                label="盖章人"
                align="center"
                prop="stampedByName"
              />
            </el-table>
          </template>
        </el-table-column>
      </el-table>
      <!-- </JTable> -->
      <div slot="footer" class="dialog-footer">
        <el-button
          :loading="buttonLoading"
          type="primary"
          @click="applyStamp"
        >确 定</el-button>
        <el-button @click="applyStampCancel">取 消</el-button>
      </div>
    </el-dialog>
    <!-- 上传双章合同 -->
    <el-dialog
      :title="title"
      :visible.sync="sealContractOpen"
      width="600px"
      append-to-body
      :close-on-click-modal="false"
      class="Jdialog Jdialog_center"
    >
      <el-form
        ref="sealContractForm"
        :model="sealContractForm"
        :rules="rules"
        label-width="100px"
      >
        <el-form-item label="双章合同文件" prop="fileGroupsId">
          <FileUploadContract
            upload-module="contract"
            :limit="20"
            :file-size="70"
            :file-type="fileType"
            :show-files="false"
            style="width: 100%"
            @uploadSuccess="fileUploadSuccess($event)"
          />
        </el-form-item>
        <el-form-item label="" prop="">
          <el-table :data="selectedFiles" :show-header="false">
            <el-table-column prop="name" label="文件名" width="200" />
            <el-table-column label="文件类型" width="70">
              <template slot-scope="scope">
                <el-tag size="mini" type="success">附件</el-tag>
              </template>
            </el-table-column>
            <el-table-column label="操作" width="122.5">
              <template slot-scope="scope">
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
      <div slot="footer" class="dialog-footer">
        <el-button
          :loading="buttonLoading"
          type="primary"
          @click="submitForm"
        >确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <doc-dialog ref="triggerDocDialog" />
    <detail-form v-if="showDetailForm" ref="detailForm" @close="hideChange" />
  </div>
</template>

<script>
import { getContractType } from '@/api/conf/contractType'
import orgSelect from '@/components/OrgSelect'
import {
  listChangeForm,
  auditSuccess,
  auditFail,
  auditCancel,
  getSeal,
  applyStamp,
  deptTreeSelect,
  uploadSealContract
} from '@/api/contract/changeForm'
import contractInfoDialog from '@/views/components/BizDialog/ContractInfoDialog/index.vue'
import docDialog from '../../components/BizDialog/DocDialog/index.vue'
import detailForm from '@/views/contract/changeForm/detail.vue'
import request from '@/utils/request'
export default {
  dicts: ['CONTRACT_CHANGE_TYPE', 'SEAL_TYPE'],
  components: { orgSelect, contractInfoDialog, docDialog, detailForm },
  data() {
    return {
      defaultProps: {
        value: 'id',
        label: 'name',
        disabled: 'disabled'
      },
      // 部门树
      deptPersonOptions: undefined,
      contractCollaboratorsArray: [],
      // 合同类型
      contractTypeOptions: [],
      // 文件类型
      fileType: ['pdf'],
      contractType: [],
      // 按钮loading
      buttonLoading: false,
      selectedFiles: [],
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
      showDetailForm: false,
      // 总条数
      total: 0,
      // 合同草拟表格数据
      contractAuditList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 是否显示盖章弹出层
      sealOpen: false,
      sealContractOpen: false,
      openId: undefined,
      // 印章详情
      sealList: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        contractCode: undefined,
        changeCode: undefined,
        changeType: undefined,
        contractName: undefined,
        contractType: undefined,
        contractCollaborators: undefined,
        contractChargeName: undefined
      },
      sealContractForm: {},
      // 表单校验
      rules: {
        contractChargeId: [
          { required: true, message: '合同负责人不能为空', trigger: 'blur' }
        ],
        contractEffectiveTime: [
          { required: true, message: '生效时间不能为空', trigger: 'blur' }
        ],
        contractEndTime: [
          { required: true, message: '截至时间不能为空', trigger: 'blur' }
        ]
      },
      busId: "",
    }
  },
  created() {
    //带有busId的，刷新列表之后，直接打开busId的数据
    this.busId = this.$route.query.busId;
    this.getList()
    this.getContractType()
  },
  methods: {
    tableRowClassName({row, rowIndex}) {
      if (row.changeStatus == '4' && row.changeStampStatus == '2'){
        return 'warning-row';
      } else if (row.changeStatus == '5' && row.changeReviewStatus == '5') {
        return 'warning-row';
      } else {
        return '';
      }
    },
    showChange(row) {
      this.showDetailForm = true
      this.$emit('hideTab')
      this.$nextTick(() => {
        this.$refs.detailForm.init(row.contractId, row.id)
      })
    },
    hideChange() {
      this.showDetailForm = false
      this.$emit('showTab')
    },
    /** 查询合同类型 */
    getContractType() {
      getContractType().then((response) => {
        this.contractTypeOptions = response.data
      })
    },
    /** 查询合同草拟列表 */
    getList() {
      this.loading = true
      listChangeForm(this.queryParams).then((response) => {
        this.contractAuditList = response.rows
        this.total = response.total
        this.$emit("setCount", this.total);
        this.loading = false
         //判断是否有busId，并且列表有有匹配的数据，则打开该数据
        if (this.busId) {
          this.contractAuditList.forEach((item) => {
            if (item.contractId == this.busId) {
              this.busId = "";
              this.showChange(item);
            }
          });
        }
      })
    },
    cancelApply(row) {
      this.$prompt('', '撤销审批不可恢复', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        inputPlaceholder: '请输入撤回原因（必填）',
        inputType: 'textarea',
        inputErrorMessage: '原因不能为空,且不能超过200字',
        inputValue: '',
        inputValidator: (val) => {
          if (!val) {
            return false
          }
          return !(val.length > 200)
        },
        closeOnClickModal: false
      })
        .then(({ value }) => {
          const data = { instanceId: row.instanceId, comment: value }
          request({
            url: '/activiti/process/cancelApply',
            method: 'post',
            params: data
          })
            .then((response) => {
              this.$modal.msgSuccess('撤销成功')
              this.getList()
            })
            .catch(function() {})
        })
        .catch(() => {})
    },
    auditSuccess(row) {
      auditSuccess({ id: row.id }).then((res) => {
        this.$modal.msgSuccess('变更单审批成功')
        this.getList()
      })
    },
    auditFail(row) {
      auditFail({ id: row.id }).then((res) => {
        this.$modal.msgSuccess('变更单驳回成功')
        this.getList()
      })
    },
    auditCancel(row) {
      auditCancel({ id: row.id }).then((res) => {
        this.$modal.msgSuccess('撤销申请成功')
        this.getList()
      })
    },
    handleDownload(row) {
      this.$refs.triggerDocDialog.changeFileShow(row.id, row.contractName)
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.sealContractOpen = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.form = {
        id: undefined,
        contractName: undefined,
        contractType: undefined,
        projectId: undefined
      }
      this.sealContractForm = {
        id: undefined,
        contractChargeId: undefined,
        effectiveTime: undefined,
        endTime: undefined
      }
      this.selectedFiles = []
      this.resetForm('form')
      this.resetForm('sealContractForm')
    },
    refresh() {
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
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm('queryForm')
      this.handleQuery()
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map((item) => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    // 查询需要盖章的用印明细
    handleSeal(row) {
      const id = row.id
      this.sealOpen = true
      this.title = '用印详情'
      this.openId = row.id
      this.sealList = []
      getSeal(id).then((response) => {
        this.sealList = response.data
      })
    },
    // 用印申请
    applyStamp() {
      applyStamp({ id: this.openId }).then((response) => {
        this.$modal.msgSuccess('提交成功')
        this.sealOpen = false
        this.openId = undefined
        this.getList()
      })
    },
    applyStampCancel() {
      this.sealOpen = false
      this.reset()
    },
    uploadSealContract(row) {
      this.reset()
      this.getTreeselect()
      this.sealContractOpen = true
      this.openId = row.id
      this.title = '上传双章合同'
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
    // 文件上传回调
    fileUploadSuccess(file) {
      const data = {
        uid: file.uid,
        name: file.name,
        form: 'upload',
        type: 1 // 0正文，1附件
      }
      this.selectedFiles.push(data)
    },
    /** 查询部门下拉树结构 */
    getTreeselect() {
      deptTreeSelect().then((response) => {
        this.deptPersonOptions = response.data
      })
    },
    handleChange(value) {
      const userId = value[value.length - 1]
      const deptId = value[value.length - 2]
      this.sealContractForm.contractChargeId = userId
    },
    /** 提交按钮 */
    submitForm(row) {
      this.sealContractForm.fileGroupsId = JSON.stringify(this.selectedFiles)
      this.$refs['sealContractForm'].validate((valid) => {
        if (valid) {
          this.buttonLoading = true
          this.sealContractForm.fileGroupsId = JSON.stringify(
            this.selectedFiles
          )
          this.sealContractForm.auditId = this.openId
          uploadSealContract(this.sealContractForm)
            .then((response) => {
              //通知刷新待办
              this.$EventBus.$emit("updateTipCount");
              this.$modal.msgSuccess('提交成功')
              this.sealContractOpen = false
              this.getList()
            })
            .finally(() => {
              this.buttonLoading = false
            })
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
</style>
<style lang="scss">
  .el-table .warning-row {
    .warn-text{
      .cell {
      border-left: 3px solid rgb(252, 132, 82);
      margin-left: 5px;
      }
    }
  }
</style>
