<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16" type="flex">
        <el-form
          v-show="showSearch"
          ref="queryForm"
          :model="queryParams"
          size="small"
          :inline="true"
          label-width="80px"
        >
          <el-col :span="6">
            <el-form-item
              label="合作方名称"
              prop="contractCounterpartName"
              label-width="100"
            >
              <el-input
                v-model="queryParams.contractCounterpartName"
                placeholder="请输入合作方名称"
                clearable
                maxlength="40"
                show-word-limit
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <!-- <el-col :span="6">
            <el-form-item
              label="合作方编号"
              prop="contractCounterpartCode"
              label-width="100"
            >
              <el-input
                v-model="queryParams.contractCounterpartCode"
                placeholder="请输入合作方编号"
                clearable
                @keyup.enter.native="handleQuery"
                maxlength="20"
                show-word-limit
              />
            </el-form-item>
          </el-col> -->
          <el-col :span="6">
            <el-form-item
              label="统一社会信用代码"
              prop="uscc"
              label-width="150"
            >
              <el-input
                v-model="queryParams.uscc"
                placeholder="请输入统一社会信用代码"
                clearable
                maxlength="18"
                show-word-limit
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="经营状态" prop="businessStatus">
              <el-select
                v-model="queryParams.businessStatus"
                placeholder="请选择企业经营状态"
                clearable
                @change="handleQuery"
              >
                <el-option
                  v-for="dict in dict.type.BUSINESS_STATUS"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item
              label="合作方类型"
              prop="companyType"
              label-width="100"
            >
              <el-select
                v-model="queryParams.companyType"
                placeholder="请选择合作方类型"
                style="width: 100%"
                clearable
                @change="handleQuery"
              >
                <el-option
                  v-for="dict in dict.type.PARTNER_TYPE"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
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
                v-hasPermi="['conf:contractCounterpart:add']"
                type="primary"
                plain
                icon="el-icon-plus"
                size="mini"
                @click="handleAdd"
              >新增</el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button
                v-hasPermi="['conf:contractCounterpart:export']"
                type="primary"
                plain
                icon="el-icon-download"
                size="mini"
                @click="handleExport"
              >导出</el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button
                v-hasPermi="['conf:contractCounterpart:import']"
                type="info"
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
          :data="contractCounterpartList"
          @selection-change="handleSelectionChange"
        >
          <el-table-column v-if="false" label="主键" align="center" prop="id" />
          <!-- <el-table-column
            label="合作方编号"
            align="center"
            prop="contractCounterpartCode"
          /> -->
          <el-table-column
            label="合作方名称"
            align="center"
            prop="contractCounterpartName"
            min-width="220"
          />
          <el-table-column
            label="统一社会信用代码"
            align="center"
            prop="uscc"
            min-width="200"
          />
          <el-table-column
            label="合作方类型"
            align="center"
            prop="companyType"
            min-width="80px"
          >
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.PARTNER_TYPE"
                :value="scope.row.companyType"
              />
            </template>
          </el-table-column>
          <!-- <el-table-column
            label="经营状态"
            align="center"
            prop="businessStatus"
            width="100px"
          >
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.BUSINESS_STATUS"
                :value="scope.row.businessStatus"
              />
            </template>
          </el-table-column> -->

          <el-table-column
            key="status"
            label="可用状态"
            align="center"
            prop="status"
            width="80"
          >
            <template slot-scope="scope">
              <!--有管理权限可以都修改，其他人都不能修改-->
              <el-switch
                v-model="scope.row.status"
                v-hasPermi="['conf:contractCounterpart:allEdit']"
                :active-value="0"
                :inactive-value="1"
                @change="handleStatusChange(scope.row)"
              />
              <span v-notHasPermi="['conf:contractCounterpart:allEdit']">
                <el-tag
                  v-if="scope.row.status == '0'"
                  type="primary"
                >可用</el-tag>
                <el-tag
                  v-if="scope.row.status == '1'"
                  type="danger"
                >不可用</el-tag>
              </span>
            </template>
          </el-table-column>
          <el-table-column
            v-if="tianyanchaEnable == 'true'"
            property="lastCredit"
            align="center"
            width="150px"
            label="最近一次信用查询时间"
          />

          <el-table-column
            v-if="tianyanchaEnable == 'true'"
            property="creditStatus"
            align="center"
            label="信用状态"
            width="150px"
          >
            <template slot-scope="scope">
              <el-tag
                v-if="scope.row.creditStatus"
                :type="
                  scope.row.creditStatus === 'normal' ? 'success' : 'danger'
                "
                disable-transitions
              >
                {{ scope.row.creditStatus === "normal" ? "正常" : "" }}
                {{ scope.row.creditStatus === "bzx" ? "被执行" : "" }}
                {{ scope.row.creditStatus === "zdwf" ? "重大违法" : "" }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column
            property="disputeStatus"
            align="center"
            label="纠纷状态"
            width="120px"
          >
            <template slot-scope="scope">
              <el-tag
                v-if="scope.row.disputeStatus"
                :type="scope.row.disputeStatus === '0' ? 'success' : 'danger'"
                disable-transitions
              >
                {{ scope.row.disputeStatus === "0" ? "无纠纷" : "" }}
                {{ scope.row.disputeStatus === "1" ? "有纠纷" : "" }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column
            property="averageScore"
            align="center"
            label="评价均分"
            width="150px"
          />
          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
            width="240px"
            fixed="right"
          >
            <template slot-scope="scope"> 
              <el-button
                v-if="tianyanchaEnable == 'true'"
                v-hasPermi="['conf:contractCounterpart:query']"
                size="mini"
                type="text"
                icon="el-icon-search"
                @click.stop="onZnQcc(scope.row)"
              >信用查询</el-button>
              <el-button
                v-hasPermi="['conf:contractCounterpart:query']"
                size="mini"
                type="text"
                icon="el-icon-search"
                @click="handleView(scope.row)"
              >查看</el-button>
              <el-button
                v-if="scope.row.contractCounterpartHead == userInfo.userId"
                v-hasPermi="['conf:contractCounterpart:edit']"
                v-notHasPermi="['conf:contractCounterpart:allEdit']"
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
              >修改</el-button>
              <el-button
                v-hasPermi="['conf:contractCounterpart:allEdit']"
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
              >修改</el-button>
              <el-dropdown>
                <span class="el-dropdown-link">
                  更多<i class="el-icon-arrow-down el-icon--right" />
                </span>
                <el-dropdown-menu slot="dropdown">
                  <el-dropdown-item
                    v-hasPermi="['conf:contractCounterpart:edit']"
                    @click.native="changeDisputeStatus(scope.row)"
                  >
                    <el-button
                      v-hasPermi="['conf:contractCounterpart:edit']"
                      size="mini"
                      type="text"
                      icon="el-icon-aim"
                    >
                      修改纠纷状态</el-button>
                  </el-dropdown-item>
                  <el-dropdown-item
                    v-hasPermi="['conf:contractCounterpart:ban']"
                    @click.native="handleBan(scope.row)"
                  >
                    <el-button
                      v-hasPermi="['conf:contractCounterpart:ban']"
                      size="mini"
                      type="text"
                      icon="el-icon-lock"
                    >拉黑</el-button>
                  </el-dropdown-item>
                  <el-dropdown-item
                    v-hasPermi="['conf:contractCounterpart:remove']"
                    @click.native="handleDelete(scope.row)"
                  >
                    <el-button
                      v-hasPermi="['conf:contractCounterpart:remove']"
                      size="mini"
                      type="text"
                      icon="el-icon-delete"
                    >删除</el-button>
                  </el-dropdown-item>
                </el-dropdown-menu>
              </el-dropdown>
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

    <!-- 合作方导入对话框 -->
    <el-dialog
      :title="upload.title"
      :visible.sync="upload.open"
      width="400px"
      append-to-body
    >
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
        <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
        <div slot="tip" class="el-upload__tip text-center">
          <span>仅允许导入xls、xlsx格式文件。</span>
          <el-link
            type="primary"
            :underline="false"
            style="font-size: 12px; vertical-align: baseline"
            @click="importTemplate"
          >下载模板</el-link>
        </div>
      </el-upload>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitFileForm">确 定</el-button>
        <el-button @click="upload.open = false">取 消</el-button>
      </div>
    </el-dialog>
    <ZnQcc ref="ZnQcc" />
    <edit ref="edit" @getList="getList" />
  </div>
</template>

<script>
import {
  listContractCounterpart,
  getContractCounterpart,
  delContractCounterpart,
  addContractCounterpart,
  updateContractCounterpart,
  changeStatus,
  deptTreeSelect,
  ban
} from '@/api/conf/contractCounterpart'
import { getToken } from '@/utils/auth'
import ZnQcc from '@/components/ZnQcc'
import orgSelect from '@/components/OrgSelect'
import { mapGetters } from 'vuex'
import edit from './edit'

export default {
  name: 'ContractCounterpart',
  dicts: ['BUSINESS_STATUS', 'sys_yes_no', 'PARTNER_TYPE'],
  components: { orgSelect, ZnQcc, edit },
  data() {
    return {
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
      // 合作方表格数据
      contractCounterpartList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        contractCounterpartName: undefined,
        contractCounterpartCode: undefined,
        uscc: undefined,
        companyType: undefined,
        associated: undefined,
        companyType: undefined,
        businessStatus: undefined,
        ban: '0'
      },

      // 合作方导入参数
      upload: {
        // 是否显示弹出层（合作方导入）
        open: false,
        // 弹出层标题（合作方导入）
        title: '',
        // 是否禁用上传
        isUploading: false,
        // 是否更新已经存在的合作方数据
        updateSupport: 0,
        // 设置上传的请求头部
        headers: { token: 'Bearer ' + getToken() },
        // 上传的地址
        url:
          process.env.VUE_APP_BASE_API + '/conf/contractCounterpart/importData',
        templateUrl: '/conf/contractCounterpart/importTemplate'
      }
    }
  },
  computed: {
    tianyanchaEnable() {
      return this.$store.state.settings.tianyanchaEnable
    },
    ...mapGetters(['userInfo'])
  },
  created() {
    this.getList()
  },
  methods: {
    /** 查询合作方列表 */
    getList() {
      this.loading = true
      listContractCounterpart(this.queryParams).then((response) => {
        this.contractCounterpartList = response.rows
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
        contractCounterpartName: undefined,
        uscc: undefined,
        licenseFileId: undefined,
        companyType: '0',
        businessScope: undefined,
        associated: undefined,
        registeredCapital: undefined,
        address: undefined,
        legalPersonName: undefined,
        legalPersonPhone: undefined,
        legalPersonEmail: undefined,
        businessStatus: undefined,
        businessStartDate: undefined,
        businessEndDate: undefined,
        contacts: undefined,
        attachments: undefined,
        contactsArray: [],
        attachmentsArray: [],
        bankJsonArray: [],
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        delFlag: undefined,
        remarks: undefined,
        tenantId: undefined,
        forever: 0,
        contractCounterpartHead: undefined,
        remarkJson: []
      }
      this.resetForm('form')
      this.formDisabled = false
      this.viewShow = true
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
      this.ids = selection.map((item) => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.$refs.edit.showAddMode()
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.$refs.edit.showUpdateMode(row)
    },
    /** 查看按钮操作 */
    handleView(row) {
      this.$refs.edit.showViewMode(row)
    },
    changeDisputeStatus(row) {
      const result = row.disputeStatus == '0' ? '有纠纷' : '无纠纷'
      this.$modal

        .confirm(
          '是否修改合作方"' +
            row.contractCounterpartName +
            '"为' +
            result +
            '状态？',
          '警告'
        )
        .then(() => {
          this.buttonLoading = true

          updateContractCounterpart({
            ...row,
            disputeStatus: row.disputeStatus == '0' ? '1' : '0'
          })
            .then((response) => {
              this.$modal.msgSuccess('修改纠纷状态成功')
              this.getList()
            })
            .finally(() => {
              this.buttonLoading = false
            })
        })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids
      const contractCounterpartName = row.contractCounterpartName
      this.$modal
        .confirm(
          '是否确认删除合作方名称为"' + contractCounterpartName + '"的数据项？'
        )
        .then(() => {
          this.loading = true
          return delContractCounterpart(ids)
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
    /** 拉黑操作 */
    handleBan(row) {
      const id = row.id
      this.$prompt('', '拉黑合作方', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        inputPlaceholder: '请输入拉黑原因（必填）',
        inputType: 'textarea',
        inputErrorMessage: '拉黑原因不能为空,且不能超过200个字',
        inputValue: '',
        inputValidator: (val) => {
          if (!val) {
            return false
          }
          return !(val.length > 200)
        },
        closeOnClickModal: false
      }).then(({ value }) => {
        const variables = {
          banReason: value,
          id: row.id
        }

        ban(variables).then((response) => {
          this.loading = false
          this.getList()
          this.$modal.msgSuccess('拉黑成功')
        })
      })
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download(
        'conf/contractCounterpart/export',
        {
          ...this.queryParams
        },
        `合作方_${new Date().getTime()}.xlsx`
      )
    },

    // 合作方状态修改
    handleStatusChange(row) {
      const text = row.status === 0 ? '可用' : '不可用'
      this.$modal
        .confirm(
          '确认要将名称"' +
            row.contractCounterpartName +
            '"的可用状态更改为"' +
            text +
            '"吗？'
        )
        .then(function() {
          return changeStatus(row.id, row.status)
        })
        .then(() => {
          this.$modal.msgSuccess(text + '成功')
        })
        .catch(function() {
          row.status = row.status === 0 ? 1 : 0
        })
    },

    /** 导入按钮操作 */
    handleImport() {
      this.upload.title = '合作方导入'
      this.upload.open = true
    },
    /** 下载模板操作 */
    importTemplate() {
      this.download(
        this.upload.templateUrl,
        {},
        `partner_template_${new Date().getTime()}.xlsx`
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

    onZnQcc(data) {
      this.$refs.ZnQcc.open(data.contractCounterpartName)
    }
  }
}
</script>
<style lang="scss" scoped>
.dialog-card {
  margin-bottom: 10px;
  .clearfix:before,
  .clearfix:after {
    display: table;
    content: "";
  }
  .clearfix:after {
    clear: both;
  }
}
.dialog-card-header {
  padding-bottom: 30px;
}
.dialog-card-title {
  display: inline-block;
  padding: 0 10px;
  font-size: 16px;
  border-left: 2px solid #1890ff;
}
</style>
