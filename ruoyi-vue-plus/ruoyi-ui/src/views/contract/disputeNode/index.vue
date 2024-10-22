<template>
  <div class="Jcommon-layout">
    <div v-show="firstShow" class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form v-show="showSearch" ref="queryForm" :model="queryParams" size="small" :inline="true" label-width="68px">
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
            <el-form-item label="纠纷状态" prop="contractDisputeStatus">
              <el-select v-model="queryParams.contractDisputeStatus" placeholder="请选择纠纷状态" clearable
                @change="handleQuery">
                <el-option
                  v-for="dict in dict.type.DISPUTE_STATUS"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item>
              <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
              <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
            </el-form-item>
          </el-col>
        </el-form>
      </el-row>
      <div class="Jcommon-layout-main Jflex-main">
        <JTable v-loading="loading" :has-c="false" :has-no="false" :data="contractDraftList" @selection-change="handleSelectionChange">
          <el-table-column label="合同编号" align="center" prop="contractCode" />
          <el-table-column label="合同名称" align="center" prop="contractName" />
          <el-table-column label="合同类型" align="center" prop="contractTypeName" />
          <el-table-column label="合同状态" align="center" prop="contractStatus">
            <template slot-scope="scope">
              <dict-tag :options="dict.type.CONTRACT_STATUS" :value="scope.row.contractStatus" />
            </template>
          </el-table-column>
          <el-table-column label="纠纷状态" align="center" prop="contractDisputeStatus">
            <template slot-scope="scope">
              <dict-tag :options="dict.type.DISPUTE_STATUS" :value="scope.row.contractDisputeStatus" />
            </template>
          </el-table-column>
          <el-table-column label="纠纷说明" align="center" prop="contractDisputesReason" />
          <el-table-column label="登记时间" align="center" prop="disputesRegisterTime" />
          <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="220">
            <template slot-scope="scope">
              <el-button
                v-hasPermi="['contract:disputeNode:viewContract']"
                size="mini"
                type="text"
                icon="el-icon-search"
                @click="handleContractView(scope.row)"
              >查看合同</el-button>
              <el-button
                v-show="scope.row.contractDisputeStatus == '0' || !scope.row.contractDisputeStatus"
                v-hasPermi="['contract:disputeNode:addContractDispute']"
                size="mini"
                type="text"
                icon="el-icon-lock"
                @click="handleAdd(scope.row)"
              >登记</el-button>
              <el-button
                v-show="scope.row.contractDisputeStatus == '1'"
                v-hasPermi="['contract:disputeNode:nodeList']"
                size="mini"
                type="text"
                icon="el-icon-unlock"
                @click="handleDisputeNode(scope.row)"
              >节点记录</el-button>
              <el-button
                v-show="scope.row.contractDisputeStatus == '1'"
                v-hasPermi="['contract:disputeNode:deleteContractDispute']"
                size="mini"
                type="text"
                icon="el-icon-folder-add"
                @click="handleDelete(scope.row)"
              >撤销</el-button>
            </template>
          </el-table-column>
        </JTable>

        <pagination
          v-show="total>0"
          :total="total"
          :page.sync="queryParams.pageNum"
          :limit.sync="queryParams.pageSize"
          @pagination="getList"
        />
      </div>
    </div>
    <!-- 登记对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="800px" append-to-body :close-on-click-modal="false" class="Jdialog Jdialog_center">

      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="12" style="display: flex;">
          <el-col :span="12">
            <el-form-item label="合同名称" prop="contractName">
              <el-input v-model="form.contractName" placeholder="请输入合同名称" readonly />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="合同编号" prop="contractCode">
              <el-input v-model="form.contractCode" placeholder="请输入合同编号" readonly />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="12" style="display: flex;">
          <el-col :span="12">
            <el-form-item label="合作方" prop="contractName">
              <el-input v-model="form.partnerNames" placeholder="请输入合作方" readonly />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="合同状态" prop="contractStatus">
              <el-input v-model="form.contractStatus" placeholder="请输入合同状态" readonly />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="12" style="display: flex;">
          <el-col :span="24">
            <el-form-item label="纠纷说明" prop="contractDisputesReason">
              <el-input v-model="form.contractDisputesReason" type="textarea" placeholder="请输入纠纷说明" maxlength="200" show-word-limit />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <div v-show="secondShow" class="Jcommon-layout-center">
      <div class="rightBtn">
        <el-row>
          <el-button style="float:right" @click="showFirst()">返 回</el-button>
        </el-row>
      </div>
      <el-row class="Jcommon-search-box" :gutter="16">

        <el-form ref="disputeForm" :model="disputeForm" label-width="100px">
          <el-row :gutter="12" style="display: flex;">
            <el-col :span="12">
              <el-form-item label="合同名称" prop="contractName">
                <el-input v-model="disputeForm.contractName" placeholder="" readonly />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="合同编号" prop="contractCode">
                <el-input v-model="disputeForm.contractCode" placeholder="" readonly />
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="12" style="display: flex;">
            <el-col :span="12">
              <el-form-item label="合作方" prop="contractName">
                <el-input v-model="disputeForm.partnerNames" placeholder="" readonly />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="合同状态" prop="contractStatus">
                <el-input v-model="disputeForm.contractStatus" placeholder="" readonly />
              </el-form-item>
            </el-col>
          </el-row>

          <el-row :gutter="12" style="display: flex;">
            <el-col :span="24">
              <el-form-item label="纠纷说明" prop="contractDisputesReason">
                <el-input v-model="disputeForm.contractDisputesReason" type="textarea" placeholder="请输入纠纷说明" readonly />
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>
      </el-row>

      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form ref="queryDisputeForm" :model="queryDisputeParams" size="small" :inline="true" label-width="68px">
          <el-col :span="6">
            <el-form-item label="节点名称" prop="name">
              <el-input v-model="queryDisputeParams.name" placeholder="请输入节点名称" clearable />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item>
              <el-button type="primary" icon="el-icon-search" size="mini" @click="handleDisputeQuery">搜索</el-button>
              <el-button icon="el-icon-refresh" size="mini" @click="resetDisputeQuery">重置</el-button>
              <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleDisputeAdd">新增</el-button>
            </el-form-item>
          </el-col>
        </el-form>
      </el-row>
      <div class="Jcommon-layout-main Jflex-main">
        <JTable v-loading="loading" :has-c="false" :has-no="false" :data="contractDisputeList" @selection-change="handleSelectionChange">
          <el-table-column label="节点时间" align="center" prop="nodeTime" />
          <el-table-column label="节点名称" align="center" prop="name" />
          <el-table-column label="情况说明" align="center" prop="remark" />
          <el-table-column label="附件" align="center" prop="fileName">
            <template slot-scope="scope">
              <el-button size="mini" type="text" @click="getDownload(scope.row.fileInfos)">{{ scope.row.fileName }}</el-button>
            </template>
          </el-table-column>
          <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
            <template slot-scope="scope">
              <el-button v-hasPermi="['contract:disputeNode:edit']" size="mini" type="text" icon="el-icon-edit" @click="handleDisputeEdit(scope.row)">修改</el-button>
              <el-button
                v-hasPermi="['contract:disputeNode:remove']"
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDisputeDelete(scope.row)"
              >删除</el-button>
            </template>
          </el-table-column>
        </JTable>

        <pagination
          v-show="disputeTotal>0"
          :total="disputeTotal"
          :page.sync="queryDisputeParams.pageNum"
          :limit.sync="queryDisputeParams.pageSize"
          @pagination="getDisputeList"
        />
      </div>
    </div>
    <!-- 登记对话框 -->
    <el-dialog :title="disputeTitle" :visible.sync="disputeOpen" width="800px" append-to-body :close-on-click-modal="false" class="Jdialog Jdialog_center">

      <el-form ref="disputeDataForm" :model="disputeDataForm" :rules="disputeDataRules" label-width="100px">
        <el-row :gutter="12" style="display: flex;">
          <el-col :span="12">
            <el-form-item label="节点时间" prop="nodeTime">
              <el-date-picker v-model="disputeDataForm.nodeTime" type="datetime" laceholder="请选择日期时间" value-format="yyyy-MM-dd HH:mm:ss" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="节点名称" prop="name">
              <el-input v-model="disputeDataForm.name" placeholder="请输入节点名称" maxlength="50" show-word-limit />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="12" style="display: flex;">
          <el-col :span="24">
            <el-form-item label="情况说明" prop="remark">
              <el-input v-model="disputeDataForm.remark" type="textarea" placeholder="请输入纠纷说明" maxlength="200" show-word-limit />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="12" style="display: flex;">
          <el-col :span="24">
            <el-form-item label="附件" prop="fileInfos">
              <FileUploadContract
                v-model="disputeDataForm.fileInfos"
                upload-module="dispute"
                :limit="1"
                :file-size="70"
                :value="fileValue"
                :file-type="fileType"
                :show-files="true"
                style="width: 100%"
              />
            </el-form-item>

          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button :loading="buttonLoading" type="primary" @click="submitDisputeForm">确 定</el-button>
        <el-button @click="disputeCancel">取 消</el-button>
      </div>
    </el-dialog>
    <contractInfo-dialog ref="triggerContractDialog" />
  </div>
</template>

<script>
import { getContractDraft } from '@/api/contract/contractDraft'
import { addContractDispute, delContractDispute, getDisputeNode, listDisputeNode, addDisputeNode, updateDisputeNode, delDisputeNode, contractList, getContract } from '@/api/contract/disputeNode'
import contractInfoDialog from '@/views/components/BizDialog/ContractInfoDialog/index.vue'
export default {
  dicts: ['CONTRACT_REVIEW_STATUS', 'DISPUTE_STATUS', 'CONTRACT_STATUS'],
  components: { contractInfoDialog },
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
        contractDisputeStatus: undefined
      },
      // 表单参数
      form: {},
      disputeOpen: false,
      disputeTitle: '',
      disputeForm: {

      },
      contractDisputeList: [],
      disputeTotal: 0,
      queryDisputeParams: {
        pageNum: 1,
        pageSize: 10,
        name: undefined
      },
      disputeDataForm: {
        name: undefined,
        nodeTime: undefined,
        remark: undefined,
        fileInfos: undefined
      },
      // 表单校验
      rules: {
        contractDisputesReason: [
          { required: true, message: '纠纷说明不能为空', trigger: 'blur' }
        ]
      },
      disputeDataRules: {
        name: [
          { required: true, message: '节点名不能为空', trigger: 'blur' }
        ],
        nodeTime: [
          { required: true, message: '节点时间不能为空', trigger: 'blur' }
        ],
        remark: [
          { required: true, message: '情况说明不能为空', trigger: 'blur' }
        ]
      },
      fileType: ['doc', 'docx', 'wps', 'pdf'],
      uploadFile: {},
      fileValue: []
    }
  },
  created() {
    this.getList()
  },
  methods: {

    /** 查询合同草拟列表 */
    getList() {
      this.loading = true
      contractList(this.queryParams).then(response => {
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
        contractStatus: undefined
      }
      this.resetForm('form')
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
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 查看合同明细 */
    handleContractView(row) {
      this.$refs.triggerContractDialog.show(row.id)
    },
    /** 登记操作 */
    handleAdd(row) {
      this.reset()
      this.open = true
      this.title = '登记纠纷'
      getContract(row.id).then(response => {
        this.form.contractName = row.contractName
        this.form.contractCode = row.contractCode
        this.form.contractStatus = this.getContractStatusLabel(row.contractStatus)
        this.form.id = row.id
        this.form.partnerNames = response.data.partnerNames
      }).finally(() => {
        this.loading = false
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
    /** 提交按钮 */
    submitForm() {
      this.$refs['form'].validate(valid => {
        if (valid) {
          this.buttonLoading = true
          addContractDispute(this.form).then(response => {
            this.$modal.msgSuccess('登记成功')
            this.open = false
            this.getList()
          }).finally(() => {
            this.buttonLoading = false
          })
        }
      })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id
      this.$modal.confirm('是否确认撤销合同纠纷？').then(() => {
        this.loading = true
        return delContractDispute(ids)
      }).then(() => {
        this.loading = false
        this.getList()
        this.$modal.msgSuccess('撤销纠纷成功')
      }).finally(() => {
        this.loading = false
      })
    },
    /** 打开节点管理 */
    handleDisputeNode(row) {
      this.loading = true

      getContract(row.id).then(response => {
        this.disputeForm.contractName = row.contractName
        this.disputeForm.contractCode = row.contractCode
        this.disputeForm.contractStatus = this.getContractStatusLabel(row.contractStatus)
        this.disputeForm.contractDisputesReason = row.contractDisputesReason
        this.disputeForm.partnerNames = response.data.partnerNames
        this.disputeForm.id = row.id
        this.queryDisputeParams.contractDraftId = row.id
        this.getDisputeList()
        this.firstShow = false
        this.secondShow = true
      }).finally(() => {
        this.loading = false
      })
    },
    showFirst() {
      this.firstShow = true
      this.secondShow = false
    },
    handleDisputeAdd(id) {
      this.disputeDataReset()
      this.disputeTitle = '节点添加'
      this.disputeOpen = true
    },
    handleDisputeEdit(row) {
      this.disputeDataReset()
      const id = row.id
      if (id) {
        this.loading = true
        getDisputeNode(id).then(response => {
          this.loading = false
          this.disputeDataForm = response.data
          this.disputeDataForm.fileInfos = JSON.parse(
            response.data.fileInfos
          )

          this.disputeOpen = true
          this.disputeTitle = '节点修改'
        })
      }
    },
    disputeDataReset() {
      this.disputeDataForm.name = undefined
      this.disputeDataForm.id = undefined
      this.disputeDataForm.nodeTime = undefined
      this.disputeDataForm.fileInfos = undefined
      this.disputeDataForm.remark = undefined
    },
    handleDisputeQuery() {
      this.queryDisputeParams.pageNum = 1
      this.getDisputeList()
    },
    getDisputeList() {
      this.loading = true
      this.contractDisputeList = []
      listDisputeNode(this.queryDisputeParams).then(response => {
        this.contractDisputeList = response.rows
        this.disputeTotal = response.total
        this.loading = false
      })
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm('queryForm')
      this.handleQuery()
    },
    resetDisputeQuery() {
      this.resetForm('queryDisputeForm')
      this.queryDisputeParams.pageNum = 1
      this.getDisputeList()
    },
    submitDisputeForm() {
      this.disputeDataForm.contractDraftId = this.disputeForm.id
      this.disputeDataForm.fileInfos = JSON.stringify(this.disputeDataForm.fileInfos)
      this.$refs['disputeDataForm'].validate(valid => {
        if (valid) {
          this.buttonLoading = true
          if (this.disputeDataForm.id != null) {
            updateDisputeNode(this.disputeDataForm).then(response => {
              this.$modal.msgSuccess('节点保存成功')
              this.disputeOpen = false
              this.getDisputeList()
            }).finally(() => {
              this.buttonLoading = false
            })
          } else {
            addDisputeNode(this.disputeDataForm).then(response => {
              this.$modal.msgSuccess('节点保存成功')
              this.disputeOpen = false
              this.getDisputeList()
            }).finally(() => {
              this.buttonLoading = false
            })
          }
        }
      })
    },
    /** 删除按钮操作 */
    handleDisputeDelete(row) {
      const ids = row.id
      this.$modal.confirm('是否确认删除纠纷节点' + row.id + '？').then(() => {
        this.loading = true
        return delDisputeNode(ids)
      }).then(() => {
        this.loading = false
        this.getDisputeList()
        this.$modal.msgSuccess('删除纠纷节点成功')
      }).finally(() => {
        this.loading = false
      })
    },
    // 取消按钮
    disputeCancel() {
      this.disputeOpen = false
      this.disputeDataReset()
    },
    getDownload(fileInfos) {
      if (fileInfos) {
        const infos = JSON.parse(fileInfos)
        const info = infos[0]
        var url = '/conf/file/download/' + info.uid
        this.download(url, {}, info.name)
      }
      return
    }
  }
}
</script>
