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
        <el-col :span="6" style="height: 48px">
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
        <el-col :span="6" style="height: 48px">
          <el-form-item label="合同名称" prop="contractName">
            <el-input
              v-model="queryParams.contractName"
              placeholder="请输入合同名"
              maxlength="40"
              @keyup.enter.native="handleQuery"
              clearable
            />
          </el-form-item>
        </el-col>
        <el-col :span="6" style="height: 48px">
          <el-form-item
            label="发起审批时间"
            prop="createTimeRange"
            label-width="120"
          >
            <el-date-picker
              v-model="queryParams.createTimeRange"
              type="daterange"
              range-separator="至"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
              value-format="timestamp"
              :default-time="['00:00:00', '23:59:59']"
              @change="handleQuery"
              clearable
            />
          </el-form-item>
        </el-col>
        <el-col :span="6" style="height: 48px">
          <el-form-item label="合同类型" prop="contractType">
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
        <el-col :span="6" style="height: 48px">
          <el-form-item label="合作方" prop="partnerNames">
            <el-input
              v-model="queryParams.partnerNames"
              placeholder="请输入合作方名"
              maxlength="40"
              @keyup.enter.native="handleQuery"
              clearable
            />
          </el-form-item>
        </el-col>
        <el-col :span="6" style="height: 48px">
          <el-form-item label="草拟人" prop="drafterName">
            <el-input
              v-model="queryParams.drafterName"
              placeholder="请输入草拟人"
              maxlength="40"
              @keyup.enter.native="handleQuery"
              clearable
            />
          </el-form-item>
        </el-col>
        <el-col :span="6" style="height: 48px">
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
          min-width="180px"
          class-name="warn-text"
        >
          <template slot-scope="scope">
            {{scope.row.contractName}}
          </template>
        </el-table-column>
        <el-table-column
          label="合同编号"
          align="center"
          prop="contractCode"
          min-width="180px"
        >
           <template slot-scope="scope">
              <span v-if="!scope.row.contractCode" style="color:#ccc">合同审批通过后生成</span>
              <span v-if="scope.row.contractCode">{{ scope.row.contractCode }}</span>
            </template>
        </el-table-column>
        <el-table-column
          label="合作方"
          align="center"
          prop="partnerNames"
          min-width="200px"
        />
        <el-table-column
          label="合同类型"
          align="center"
          prop="contractTypeName"
          min-width="120px"
        />
        <el-table-column label="合同状态" align="center" prop="contractStatus">
          <template slot-scope="scope">
            <el-tag
              type="primary"
            >
              {{scope.row.statusDetailShow}}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="草拟人" align="center" prop="drafterName" />
        <el-table-column
          label="发起审批时间"
          align="center"
          prop="createTime"
          width="180"
        >
          <template slot-scope="scope">
            <span>{{
              parseTime(scope.row.auditForm.createTime, "{y}-{m}-{d}")
            }}</span>
          </template>
        </el-table-column>
        <el-table-column label="审批环节" align="center" prop="">
          <template slot-scope="scope">
            <span>{{ scope.row.auditForm.currentTask }}</span>
          </template>
        </el-table-column>
        <el-table-column label="审批人" align="center" prop="">
          <template slot-scope="scope">
            <span>{{ scope.row.auditForm.currentAssignee }}</span>
          </template>
        </el-table-column>

        <el-table-column
          label="操作"
          align="center"
          class-name="small-padding fixed-width"
          fixed="right"
          width="320"
        >
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-search"
              @click="showContract(scope.row)"
            >查看合同</el-button>
            <template
              v-if="
                scope.row.contractStatus == '3' &&
                  scope.row.contractApproveStatus == '1'
              "
            >
              <el-button
                size="mini"
                type="text"
                icon="el-icon-back"
                v-if="!isEditNode(scope.row)"
                @click="cancelApply(scope.row)"
              >撤销审批</el-button>
              <el-button
                size="mini"
                type="text"
                icon="el-icon-s-promotion"
                v-if="isEditNode(scope.row)"
                @click="toEditPage(scope.row)"
              >前往修订</el-button>
            </template>
            <template
              v-if="
                scope.row.contractStatus == '3' &&
                  scope.row.contractApproveStatus == '3'
              "
            >
              <!--审批失败-->
              <el-button
                v-hasPermi="['contract:contractDraft:backToDraft']"
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="backToDraft(scope.row)"
              >重新编辑</el-button>
              <el-button
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDelete(scope.row)"
              >作废</el-button>
            </template>
            <template
              v-if="
                scope.row.contractStatus == '3' &&
                  scope.row.contractApproveStatus == '2'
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
            <template
              v-if="
                scope.row.contractStatus == '4' &&
                  scope.row.contractStampedStatus == '1'
              "
            >
              <!-- 盖章中-->
              <el-button
                v-hasPermi="['contract:contractDraft:edit']"
                size="mini"
                type="text"
                icon="el-icon-download"
                @click="handleDownload(scope.row)"
              >下载文档</el-button>
            </template>
            <template
              v-if="
                scope.row.contractStatus == '4' &&
                  scope.row.contractStampedStatus == '2'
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
                scope.row.contractStatus == '4' &&
                  scope.row.contractStampedStatus == '2'
              "
            >
              <!--已盖章-->
              <el-button
                v-hasPermi="['contract:contractDraft:stampCancel']"
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="cancelContract(scope.row)"
              >作废</el-button>
            </template>
            <template
              v-if="
                scope.row.contractStatus == '4' &&
                  scope.row.contractStampedStatus == '3'
              "
            >
              <!--拒绝盖章-->
              <el-button
                v-hasPermi="['contract:contractDraft:backToDraft']"
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="backToDraft(scope.row)"
              >重新编辑</el-button>
            </template>
            <!-- <template
                v-if="
                  scope.row.contractStatus == '5' &&
                  scope.row.contractReviewStatus == '4'
                "
              > -->
            <!--待复核-->
            <!-- <el-button
                  size="mini"
                  type="text"
                  icon="el-icon-edit"
                  @click="uploadSealContract(scope.row)"
                  v-hasPermi="['contract:contractDraft:edit']"
                  >上传双章合同</el-button
                >
              </template> -->
            <template
              v-if="
                scope.row.contractStatus == '5' &&
                  scope.row.contractReviewStatus == '5'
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
            <template>
              <el-button
                v-hasPermi="['contract:contractDraft:trace']"
                size="mini"
                type="text"
                icon="el-icon-document"
                @click="updateRemarks(scope.row)"
              >合同跟踪</el-button>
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

    <el-dialog
      :title="title"
      :visible.sync="remarksOpen"
      width="1000px"
      height="500px"
      append-to-body
      :close-on-click-modal="false"
      class="Jdialog Jdialog_center"
    >
      <el-form ref="remakForm" :model="remakForm" :rules="rules">
        <el-form-item label="跟踪内容" prop="remarks">
          <el-input
            v-model="remakForm.remarks"
            type="textarea"
            placeholder="请输入内容"
            maxlength="200"
            show-word-limit
          />
        </el-form-item>
      </el-form>
      <el-table :data="remarksList" border style="width: 100%">
        <el-table-column label="操作人" align="center" prop="createUserName" />
        <el-table-column label="操作时间" align="center" prop="createTime" />
        <el-table-column label="跟踪内容" align="center" prop="remarks" />
        <el-table-column
          label="操作"
          align="center"
          class-name="small-padding fixed-width"
        >
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="deleteRemark(scope.row)"
            >删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <div slot="footer" class="dialog-footer">
        <el-button
          :loading="buttonLoading"
          type="primary"
          @click="addRemark"
        >确 定</el-button>
        <el-button @click="remarkCancel">取 消</el-button>
      </div>
    </el-dialog>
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
      <div class="form-header-custom">
        <span class="form-header-title">用印信息</span>
      </div>
      <el-table :data="sealList" border style="width: 100%">
        <el-table-column
          label="公司名称"
          align="center"
          prop="signingSubjectName"
          width="280"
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
      <div slot="footer" class="dialog-footer">
        <el-button
          :loading="buttonLoading"
          type="primary"
          @click="applyStamp"
        >确 定</el-button>
        <el-button @click="applyStampCancel">取 消</el-button>
      </div>
    </el-dialog>
    
    <doc-dialog ref="triggerDocDialog" />
    <trace ref="trace" />
    <contract-cancel ref="contractCancel" @refresh="refresh" />
    <!-- 双章上传-->
    <uploadSealDialog  ref="uploadSealDialog" @close="closeForm" />
  </div>
</template>

<script>
import { getContractType } from '@/api/conf/contractType'
import docDialog from '../../components/BizDialog/DocDialog/index.vue'
import orgSelect from '@/components/OrgSelect'
import request from '@/utils/request'
import {
  listContractAudit,
  auditSuccess,
  auditFail,
  backToDraft,
  getSeal,
  applyStamp,
  deptTreeSelect,
  uploadSealContract,
  getRemarks,
  addRemark,
  deleteRemark
} from '@/api/contract/contractAudit'
import { delContractDraft } from '@/api/contract/contractDraft'
import contractInfoDialog from '@/views/components/BizDialog/ContractInfoDialog/index.vue'
import contractCancel from '@/views/contract/contractAudit/contractCancel.vue'
import trace from './trace.vue'
import uploadSealDialog from "@/views/contract/contractAudit/uploadSealFile";
export default {
  dicts: ['CONTRACT_REVIEW_STATUS', 'SEAL_TYPE'],
  components: { orgSelect, contractInfoDialog, docDialog, trace, contractCancel, uploadSealDialog },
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
      // 总条数
      total: 0,
      // 合同草拟表格数据
      contractAuditList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 是否显示弹出层
      sealOpen: false,
      remarksOpen: false,
      sealContractOpen: false,
      openId: undefined,
      auditId: undefined,
      sealList: [],
      remarksList: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        contractCode: undefined,
        contractName: undefined,
        contractType: undefined,
        contractCollaborators: undefined,
        partnerNames: undefined,
        drafterName: undefined
      },
      remakForm: {},
      // 表单校验
      rules: {
        contractChargeId: [
          { required: true, message: '合同负责人不能为空', trigger: 'blur' }
        ],
        contractEffectiveTime: [
          { required: true, message: '生效时间不能为空', trigger: 'blur' }
        ],
        contractEndTime: [
          { required: true, message: '截止时间不能为空', trigger: 'blur' }
        ],
        remarks: [{ required: true, message: '备注不能为空', trigger: 'blur' }]
      },
      busId: "",
    }
  },
  computed: {
    drafterTaskName() {
      return this.$store.state.settings.drafterTask
    }
  },
  created() {
    //带有busId的，刷新列表之后，直接打开busId的数据
    this.busId = this.$route.query.busId;
    this.getList()
    this.getContractType()
  },
  methods: {
    toEditPage() {
      this.$router.push({path:'/contract/revise'});
    },
    tableRowClassName({row, rowIndex}) {
      if (row.contractStatus == '4' && row.contractStampedStatus == '2'){
        return 'warning-row';
      } else if (row.contractStatus == '5' && row.contractReviewStatus == '5') {
        return 'warning-row';
      } else {
        return '';
      }
    },
    isEditNode(row){
      if (row.auditForm.currentTask == this.drafterTaskName) {
        return true;
      } else {
        return false;
      }
    },
    showContract(row) {
      this.$refs.triggerContractDialog.show(row.id)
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
      listContractAudit(this.queryParams).then((response) => {
        this.contractAuditList = response.rows
        this.total = response.total
        this.loading = false
        //判断是否有busId，并且列表有有匹配的数据，则打开该数据
        if (this.busId) {
          this.contractAuditList.forEach((item) => {
            if (item.id == this.busId) {
              this.busId = "";
              this.updateRemarks(item);
            }
          });
        }
      })
    },
    auditSuccess(row) {
      auditSuccess({ id: row.id }).then((res) => {
        this.$modal.msgSuccess('审批成功')
        this.getList()
      })
    },
    auditFail(row) {
      auditFail({ id: row.id }).then((res) => {
        this.$modal.msgSuccess('驳回成功')
        this.getList()
      })
    },
    backToDraft(row) {
      this.$modal.confirm('确认要重新编辑吗').then(() => {
        this.loading = true
        backToDraft({ id: row.id }).then((res) => {
          this.$modal.msgSuccess('处理成功')
          this.getList()
          setTimeout(() => {
            this.$router.push({
              path: '/contract/contractDraft'
            })
          }, 500)
        })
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
          const data = { instanceId: row.auditForm.instanceId, comment: value }
          request({
            url: '/activiti/process/cancelApply',
            method: 'post',
            params: data
          })
            .then((response) => {
              this.$modal.msgSuccess('撤销成功')
              setTimeout(() => {
                this.$router.push({
                  path: '/contract/contractDraft'
                })
              }, 500)
            })
            .catch(function() {})
        })
        .catch(() => {})
    },
    handleDelete(row) {
      const id = row.id
      this.$modal
        .confirm('是否确认作废合同"' + row.contractName + '"？')
        .then(() => {
          this.loading = true
          return delContractDraft(id)
        })
        .then(() => {
          this.loading = false
          this.getList()
          this.$modal.msgSuccess('作废成功')
        })
        .finally(() => {
          this.loading = false
        })
    },
    deleteRemark(row) {
      const id = row.id
      this.$modal
        .confirm('是否确认删除该备注"？')
        .then(() => {
          this.loading = true
          return deleteRemark(id)
        })
        .then(() => {
          this.loading = false
          getRemarks(this.openId).then((response) => {
            this.remarksList = response.data
          })
          this.$modal.msgSuccess('删除成功')
        })
        .finally(() => {
          this.loading = false
        })
    },
    // 取消按钮
    cancel() {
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
      this.selectedFiles = []
      this.resetForm('form')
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
      this.queryParams.contractTypeArray = undefined
      this.queryParams.contractType = undefined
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
      const auditId = row.auditId
      this.sealOpen = true
      this.title = '用印&资质申请详情'
      this.auditId = row.auditId
      this.openId = row.id
      this.sealList = []
      getSeal(auditId).then((response) => {
        this.sealList = response.data
      })
    },
    updateRemarks(row) {
      this.$refs.trace.showRemarks(row.id, row.auditForm.instanceId)
    },

    // 用印申请
    applyStamp() {
      applyStamp({ contractId: this.openId, id: this.auditId }).then(
        (response) => {
          this.$modal.msgSuccess('提交成功')
          this.sealOpen = false
          this.openId = undefined
          this.auditId = undefined
          this.getList()
        }
      )
    },
    applyStampCancel() {
      this.sealOpen = false
      this.reset()
    },
    addRemark() {
      this.$refs['remakForm'].validate((valid) => {
        if (valid) {
          this.buttonLoading = true
          addRemark({
            contractId: this.openId,
            remarks: this.remakForm.remarks
          }).then((response) => {
            this.$modal.msgSuccess('提交成功')
            this.sealOpen = false
            this.openId = undefined
            this.auditId = undefined
            this.remarksOpen = false
            this.remakForm.remarks = undefined
            this.buttonLoading = false
            this.getList()
          })
        }
      })
    },

    remarkCancel() {
      this.remarksOpen = false
    },

    uploadSealContract(row) {
      this.$refs.uploadSealDialog.init(row);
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

      if (this.selectedFiles.length == 0) {
        data.type = 0
      }

      this.selectedFiles.push(data)
    },
    /** 查询部门下拉树结构 */
    getTreeselect() {
      deptTreeSelect().then((response) => {
        this.deptPersonOptions = response.data
      })
    },
    handleDownload(row) {
      this.$refs.triggerDocDialog.show(row.id, row.contractName)
    },
    cancelContract(row) {
      this.$refs.contractCancel.show(row)
    },
    closeForm() {
      //重新加载数据
      this.getList();
    },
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
