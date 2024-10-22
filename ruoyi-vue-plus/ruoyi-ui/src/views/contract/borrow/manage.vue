<template>
  <div class="Jcommon-layout" style="flex-direction: column">
    <el-tabs
      v-model="activeName"
      style="padding-left: 15px; padding-right: 15px; background-color: white"
    >
      <el-tab-pane label="合同借阅申请" name="first" />
      <el-tab-pane label="在借合同列表" name="second" />
      <el-tab-pane label="历史借阅记录" name="three" />
    </el-tabs>
    <div v-if="activeName == 'first'" class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form
          ref="queryForm"
          :model="queryParams"
          size="small"
          :inline="true"
          label-width="78px"
        >
          <el-col :span="6">
            <el-form-item label="借阅人" prop="borrowUserName">
              <el-input
                v-model="queryParams.borrowUserName"
                placeholder="请输入"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合同名称" prop="contractName">
              <el-input
                v-model="queryParams.contractName"
                placeholder="请输入"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合同编号" prop="contractCode">
              <el-input
                v-model="queryParams.contractCode"
                placeholder="请输入"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="我方主体" prop="subjectNames">
              <el-input
                v-model="queryParams.subjectNames"
                placeholder="请输入我方主体名"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合作方" prop="partnerNames">
              <el-input
                v-model="queryParams.partnerNames"
                placeholder="请输入合同合作方"
                clearable
                @keyup.enter.native="handleQuery"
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
          :hasC="false"
          :hasNO="false"
          :data="applyList"
          key="borrow1"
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
            label="所属档案"
            align="center"
            prop="contractArchivesName"
            width="180"
          />
          <el-table-column
            label="借阅人"
            align="center"
            prop="borrowUserName"
          />
          <el-table-column label="借阅类型" align="center">
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.BORROW_TYPE"
                :value="scope.row.borrowType"
              />
            </template>
          </el-table-column>
          <el-table-column label="借阅时间" align="center" prop="borrowTime" />
          <el-table-column
            label="应归还时间"
            align="center"
            prop="backPreTime"
          />
          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
            width="210"
          >
            <template slot-scope="scope">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-search"
                @click="handleContractView(scope.row)"
              >查看合同</el-button>
              <el-button
                v-hasPermi="['contract:borrow:check']"
                size="mini"
                type="text"
                icon="el-icon-share"
                @click="handleApply(scope.row)"
              >处理申请</el-button>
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
    <div v-if="activeName == 'second'" class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form
          ref="queryBorrowingForm"
          :model="queryBorrowingParams"
          size="small"
          :inline="true"
          label-width="78px"
        >
          <el-col :span="6">
            <el-form-item label="借阅人" prop="borrowUserName">
              <el-input
                v-model="queryBorrowingParams.borrowUserName"
                placeholder="请输入"
                clearable
                @keyup.enter.native="handleBorrowingQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合同名称" prop="contractName">
              <el-input
                v-model="queryBorrowingParams.contractName"
                placeholder="请输入"
                clearable
                @keyup.enter.native="handleBorrowingQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合同编号" prop="contractCode">
              <el-input
                v-model="queryBorrowingParams.contractCode"
                placeholder="请输入"
                clearable
                @keyup.enter.native="handleBorrowingQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="我方主体" prop="subjectNames">
              <el-input
                v-model="queryBorrowingParams.subjectNames"
                placeholder="请输入我方主体名"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合作方" prop="partnerNames">
              <el-input
                v-model="queryBorrowingParams.partnerNames"
                placeholder="请输入合同合作方"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item>
              <el-button
                type="primary"
                icon="el-icon-search"
                size="mini"
                @click="handleBorrowingQuery"
              >搜索</el-button>
              <el-button
                icon="el-icon-refresh"
                size="mini"
                @click="resetBorrowingQuery"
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
                icon="el-icon-check"
                size="mini"
                @click="batchBack"
                >批量收回</el-button
              >
            </el-col>

            <right-toolbar
              :show-search.sync="showSearch"
              @queryTable="getList"
            />
          </el-row>
        </div>
        <JTable
          v-loading="loading"
          @selection-change="handleSelectionChange"
          :hasNO="false"
          :hasC="true"
          :data="borrowingList"
          key="borrow2"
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
            label="所属档案"
            align="center"
            prop="contractArchivesName"
            width="180"
          />
          <el-table-column
            label="借阅人"
            align="center"
            prop="borrowUserName"
          />
          <el-table-column label="借阅类型" align="center">
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.BORROW_TYPE"
                :value="scope.row.borrowType"
              />
            </template>
          </el-table-column>
          <el-table-column label="借阅时间" align="center" prop="borrowTime" />
          <el-table-column
            label="应归还时间"
            align="center"
            prop="backPreTime"
          />
          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
            width="210"
          >
            <template slot-scope="scope">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-search"
                @click="handleContractView(scope.row)"
              >查看合同</el-button>
              <el-button
                v-hasPermi="['contract:borrow:preBack']"
                size="mini"
                type="text"
                icon="el-icon-share"
                @click="handleBack(scope.row)"
              >收回合同</el-button>
            </template>
          </el-table-column>
        </JTable>

        <pagination
          v-show="borrowingTotal > 0"
          :total="borrowingTotal"
          :page.sync="queryBorrowingParams.pageNum"
          :limit.sync="queryBorrowingParams.pageSize"
          @pagination="getBorrowingList"
        />
      </div>
    </div>
    <div v-if="activeName == 'three'" class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16" >
        <el-form
          ref="queryHisForm"
          :model="queryHisParams"
          size="small"
          :inline="true"
          label-width="78px"
          v-if="showSearch"
        >
          <el-col :span="6">
            <el-form-item label="借阅人" prop="borrowUserName">
              <el-input
                v-model="queryHisParams.borrowUserName"
                placeholder="请输入"
                clearable
                @keyup.enter.native="handleHisQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合同名称" prop="contractName">
              <el-input
                v-model="queryHisParams.contractName"
                placeholder="请输入"
                clearable
                @keyup.enter.native="handleHisQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合同编号" prop="contractCode">
              <el-input
                v-model="queryHisParams.contractCode"
                placeholder="请输入"
                clearable
                @keyup.enter.native="handleHisQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="我方主体" prop="subjectNames">
              <el-input
                v-model="queryHisParams.subjectNames"
                placeholder="请输入我方主体名"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合作方" prop="partnerNames">
              <el-input
                v-model="queryHisParams.partnerNames"
                placeholder="请输入合同合作方"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item>
              <el-button
                type="primary"
                icon="el-icon-search"
                size="mini"
                @click="handleHisQuery"
              >搜索</el-button>
              <el-button
                icon="el-icon-refresh"
                size="mini"
                @click="resetHisQuery"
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
              v-hasPermi="['contract:borrow:export']"
              type="primary"
              plain
              icon="el-icon-download"
              size="mini"
              @click="handleExport"
            >导出</el-button>
          </el-col>
          <right-toolbar
            :show-search.sync="showSearch"
            @queryTable="getList"
          />
        </el-row>
      </div>
        <JTable
          v-loading="loading"
          :data="borrowedList"
          key="borrow3"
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
            label="借阅人"
            align="center"
            prop="borrowUserName"
          />
          <el-table-column
            label="所属档案"
            align="center"
            prop="contractArchivesName"
            width="180"
          />
          <el-table-column label="借阅类型" align="center">
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.BORROW_TYPE"
                :value="scope.row.borrowType"
              />
            </template>
          </el-table-column>
          <el-table-column label="借阅时间" align="center" prop="borrowTime" />
          <el-table-column
            label="应归还时间"
            align="center"
            prop="backPreTime"
          />
          <el-table-column
            label="归还时间"
            align="center"
          >
            <template slot-scope="scope">
              {{ scope.row.backTime }}
            </template>
          </el-table-column>
          <el-table-column
            label="合同密级"
            align="center"
            prop="archivesSecretLevel"
          >
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.SECRET_LEVEL"
                :value="scope.row.archivesSecretLevel"
              />
            </template>
          </el-table-column>
          <el-table-column label="申请状态" align="center" prop="status">
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.BORROW_APPLY_STATUS"
                :value="scope.row.status"
              />
            </template>
          </el-table-column>
          <el-table-column
            label="拒绝理由"
            align="center"
            prop="refuseReason"
          />
        </JTable>

        <pagination
          v-show="hisTotal > 0"
          :total="hisTotal"
          :page.sync="queryHisParams.pageNum"
          :limit.sync="queryHisParams.pageSize"
          @pagination="getHisList"
        />
      </div>
    </div>

    <!-- 借阅详情 -->
    <el-dialog
      title="借阅详情"
      :visible.sync="open"
      width="1200px"
      append-to-body
      :close-on-click-modal="false"
      class="Jdialog Jdialog_center applyForm"
    >
      <el-form
        ref="detailForm"
        :model="detailForm"
        size="small"
        :rules="rules"
        :inline="true"
        label-width="120px"
      >
        <h3>合同信息</h3>
        <div>
          <table style="width: 100%" cellspacing="0">
            <tr>
              <td class="tdLabel" width="15%">合同名称</td>
              <td width="35%">
                <el-form-item>{{ detailForm.contractName }}</el-form-item>
              </td>
              <td class="tdLabel" width="15%">合同编号</td>
              <td width="35%">{{ detailForm.contractCode }}</td>
            </tr>
            <tr>
              <td class="tdLabel" width="15%">我方签约主体</td>
              <td width="35%">
                <el-form-item>{{ detailForm.subjectNames }}</el-form-item>
              </td>
              <td class="tdLabel" width="15%">合作方</td>
              <td width="35%">{{ detailForm.partnersNames }}</td>
            </tr>
            <tr>
              <td class="tdLabel" width="15%">所属档案</td>
              <td width="35%">
                <el-form-item>{{
                  detailForm.contractArchivesName
                }}</el-form-item>
              </td>
              <td class="tdLabel" width="15%">合同密级</td>
              <td width="35%">
                {{ detailForm.archivesSecretLevel }}
              </td>
            </tr>
          </table>
        </div>
        <h3>查/借阅人信息</h3>
        <div>
          <table style="width: 100%; margin-bottom: 100px" cellspacing="0">
            <tr>
              <td class="tdLabel" width="15%">查/借阅人</td>
              <td width="35%">
                <el-form-item>
                  {{ detailForm.borrowUserName }}
                </el-form-item>
              </td>
              <td class="tdLabel" width="15%">所属部门</td>
              <td width="35%">
                {{ detailForm.borrowerDepartName }}
              </td>
            </tr>
            <tr>
              <td class="tdLabel" width="15%">查/借阅人电话</td>
              <td width="35%">
                <el-form-item>
                  {{ detailForm.borrowerPhone }}
                </el-form-item>
              </td>
              <td class="tdLabel" width="15%">查/借阅类型</td>
              <td width="35%">
                <el-form-item label="借阅类型" prop="borrowType">
                  <dict-tag
                    :options="dict.type.BORROW_TYPE"
                    :value="detailForm.borrowType"
                  />
                </el-form-item>
              </td>
            </tr>
            <tr>
              <td class="tdLabel" width="15%">发起查/借阅时间</td>
              <td width="35%">
                {{
                  parseTime(detailForm.borrowTime, "{y}-{m}-{d} {h}:{i}:{s}")
                }}
              </td>
              <td class="tdLabel" width="15%">预计归还时间</td>
              <td width="35%">
                <el-form-item label="预计归还时间" prop="backPreTime">
                  {{
                    parseTime(detailForm.backPreTime, "{y}-{m}-{d} {h}:{i}:{s}")
                  }}
                </el-form-item>
              </td>
            </tr>
            <tr>
              <td class="tdLabel" width="15%">理由</td>
              <td width="85%" colspan="3">
                <el-form-item label="借阅理由" prop="borrowReason">
                  {{ detailForm.borrowReason }}
                </el-form-item>
              </td>
            </tr>
            <tr>
              <td class="tdLabel" width="15%">处理结果</td>
              <td>
                <el-form-item label="处理结果" prop="status">
                  <el-radio-group v-model="detailForm.status">
                    <el-radio :label="1" @change="changeStatus">同意</el-radio>
                    <el-radio :label="2" @change="changeStatus">拒绝</el-radio>
                  </el-radio-group>
                </el-form-item>
              </td>
              <td class="tdLabel" width="15%">
                <span v-if="detailForm.status == 2">拒绝理由</span>
              </td>
              <td>
                <el-form-item
                  v-if="detailForm.status == 2"
                  label="拒绝理由"
                  prop="refuseReason"
                >
                  <el-input v-model="detailForm.refuseReason" />
                </el-form-item>
              </td>
            </tr>
          </table>
        </div>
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
    <contractInfo-dialog ref="triggerContractDialog" />
  </div>
</template>

<script>
import {
  getBorrow,
  preBack,
  batchBack,
  allHisBorrowList,
  allBorrowList,
  allApplyList,
  check
} from '@/api/contract/borrow'
import contractInfoDialog from '@/views/components/BizDialog/ContractInfoDialog/index.vue'
export default {
  dicts: [
    'CONTRACT_REVIEW_STATUS',
    'SECRET_LEVEL',
    'BORROW_APPLY_STATUS',
    'BORROW_TYPE'
  ],
  components: { contractInfoDialog },
  data() {
    return {
      activeName: 'first',
      queryParams: {
        borrowUserName: undefined,
        contractName: undefined,
        contractCode: undefined,
        subjectNames: undefined,
        partnerNames: undefined,
      },
      showSearch: true,
      queryForm: {},
      loading: false,
      applyList: [],
      borrowingList: [],
      borrowedList: [],
      total: 0,
      queryHisParams: {
        borrowUserName: undefined,
        contractName: undefined,
        contractCode: undefined,
        subjectNames: undefined,
        partnerNames: undefined,
      },
      queryHisForm: {},
      hisTotal: 0,
      queryBorrowingParams: {
        borrowUserName: undefined,
        contractName: undefined,
        contractCode: undefined,
        subjectNames: undefined,
        partnerNames: undefined,
      },
      queryBorrowingForm: {},
      borrowingTotal: 0,
      buttonLoading: false,
      open: false,
      detailForm: {},

      /** 合同多选字段 */ 
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      //选中的数据
      selection: [],
      rules: {
        status: [
          { required: true, message: '借阅意见不能为空', trigger: 'blur' }
        ],
        refuseReason: [
          { required: true, message: '拒绝原因不能为空', trigger: 'blur' }
        ]
      },
      refuseReasonStatus: false,
      busId: "",
    }
  },
  created() {
    //带有busId的，刷新列表之后，直接打开复核busId的数据
    this.busId = this.$route.query.busId;
    this.getList()
    this.getHisList()
    this.getBorrowingList()
  },
  methods: {
    // =============申请列表=============
    resetQuery() {
      this.resetForm('queryForm')
      this.queryParams.pageNum = 1
      this.getList()
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    getList() {
      this.loading = true
      allApplyList(this.queryParams).then((response) => {
        this.applyList = response.rows
        this.total = response.total
        this.loading = false
        //判断是否有busId，并且列表有有匹配的数据，则打开该数据
        if (this.busId) {
          this.applyList.forEach((item) => {
            if (item.id == this.busId) {
              this.busId = "";
              this.handleApply(item);
            }
          });
        }
      })
    },
    handleBack(row) {
      this.$modal
        .confirm('是否确认收回合同？')
        .then(() => {
          this.loading = true
          return preBack(row.id)
        })
        .then(() => {
          this.loading = false
          this.getBorrowingList()
          this.getHisList()
          this.$modal.msgSuccess('收回成功')
        })
        .finally(() => {
          this.loading = false
        })
    },
    batchBack() {
      //获取选中的id
      const ids = this.selection.map((item) => item.id);
      if (ids.length === 0) {
        this.$message.error("请选择要批量收回的合同");
        return;
      }
      
      this.$modal
        .confirm('是否确认收回合同？')
        .then(() => {
          this.loading = true
          return batchBack(ids)
        })
        .then(() => {
          this.loading = false
          this.getBorrowingList()
          this.getHisList()
          this.$modal.msgSuccess('收回成功')
        })
        .finally(() => {
          this.loading = false
        })
    },
    // =============历史记录=============
    resetHisQuery() {
      this.resetForm('queryHisForm')
      this.queryHisParams.pageNum = 1
      this.getHisList()
    },
    handleHisQuery() {
      this.queryHisParams.pageNum = 1
      this.getHisList()
    },
    getHisList() {
      this.loading = true
      allHisBorrowList(this.queryHisParams).then((response) => {
        this.borrowedList = response.rows
        this.hisTotal = response.total
        this.loading = false
      })
    },
    // =============在借=============
    resetBorrowingQuery() {
      this.resetForm('queryBorrowingForm')
      this.queryBorrowingParams.pageNum = 1
      this.getBorrowingList()
    },
    handleBorrowingQuery() {
      this.queryBorrowingParams.pageNum = 1
      this.getBorrowingList()
    },
    getBorrowingList() {
      this.loading = true
      allBorrowList(this.queryBorrowingParams).then((response) => {
        this.borrowingList = response.rows
        this.borrowingTotal = response.total
        this.loading = false
        
      })
    },
    handleApply(row) {
      this.detailForm.id = row.id
      this.loading = true
      getBorrow(row.id).then((response) => {
        this.detailForm = response.data
        this.detailForm.status = undefined
        this.open = true
        this.loading = false
      })
    },
    submitForm() {
      this.$refs['detailForm'].validate((valid) => {
        if (valid) {
          this.buttonLoading = true
          check(this.detailForm)
            .then((response) => {
              //通知刷新待办
              this.$EventBus.$emit("updateTipCount");
              this.$modal.msgSuccess('处理成功')
              this.open = false
              this.getList()
              this.getHisList()
              this.getBorrowingList()
            })
            .finally(() => {
              this.buttonLoading = false
            })
        }
      })
    },
    cancel() {
      this.open = false
    },
    changeStatus() {
      if (this.detailForm.status == '1') {
        this.rules.refuseReason = [{ required: false }]
        this.refuseReasonStatus = true
      } else {
        this.rules.refuseReason = [
          { required: true, message: '拒绝原因不能为空', trigger: 'blur' }
        ]
        this.refuseReasonStatus = false
      }
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download(
        'contract/borrow/export',
        {
          ...this.queryParams
        },
        `借阅记录_${new Date().getTime()}.xlsx`
      )
    },
    /** 查看合同明细 */
    handleContractView(row) {
      this.$refs.triggerContractDialog.show(row.contractDraftId)
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map((item) => item.id);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
      this.selection = selection;
    },
  }
}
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
