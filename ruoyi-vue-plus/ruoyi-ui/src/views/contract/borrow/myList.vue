<template>
  <div class="Jcommon-layout" style="flex-direction: column">
    <el-tabs v-model="activeName" style="padding-left: 15px; padding-right: 15px; background-color: white">
      <el-tab-pane label="在借列表" name="first" />
      <el-tab-pane label="借阅记录" name="second" />
    </el-tabs>
    <div v-if="activeName == 'first'" class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form ref="queryForm" :model="queryParams" size="small" :inline="true" label-width="78px">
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
              <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
              <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
            </el-form-item>
          </el-col>
        </el-form>
      </el-row>
      <div class="Jcommon-layout-main Jflex-main">
        <JTable v-loading="loading" :has-c="false" :has-no="false" :data="borrowingList">
          <el-table-column v-if="false" label="主键" align="center" prop="id" />
          <el-table-column label="合同名称" align="center" prop="contractName" />
          <el-table-column label="合同编号" align="center" prop="contractCode" />
          <el-table-column label="所属档案" align="center" prop="contractArchivesName" width="180" />
          <el-table-column label="借阅类型" align="center">
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.BORROW_TYPE"
                :value="scope.row.borrowType"
              />
            </template>
          </el-table-column>
          <el-table-column label="借阅时间" align="center" prop="borrowTime" />
          <el-table-column label="应归还时间" align="center" prop="backPreTime" />
          <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="260">
            <template slot-scope="scope">
              <el-button
                v-if="scope.row.borrowType == '1'"
                size="mini"
                type="text"
                icon="el-icon-search"
                @click="handleContractView(scope.row)"
              >查看合同</el-button>
              <el-button
                v-if="scope.row.borrowType == '1'"
                size="mini"
                type="text"
                icon="el-icon-share"
                @click="handleDownload(scope.row)"
              >下载合同</el-button>
              <el-button
                v-if="scope.row.borrowType == '1'"
                v-hasPermi="['contract:borrow:preBack']"
                size="mini"
                type="text"
                icon="el-icon-share"
                @click="handleBack(scope.row)"
              >提前归还</el-button>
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
    <div v-if="activeName == 'second'" class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form ref="queryHisForm" :model="queryHisParams" size="small" :inline="true" label-width="78px">
          <el-col :span="6">
            <el-form-item label="合同名称" prop="contractName">
              <el-input
                v-model="queryHisParams.contractName"
                placeholder="请输入合同名称"
                clearable
                @keyup.enter.native="handleHisQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合同编号" prop="contractCode">
              <el-input
                v-model="queryHisParams.contractCode"
                placeholder="请输入合同编号"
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
                @keyup.enter.native="handleHisQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item>
              <el-button type="primary" icon="el-icon-search" size="mini" @click="handleHisQuery">搜索</el-button>
              <el-button icon="el-icon-refresh" size="mini" @click="resetHisQuery">重置</el-button>
            </el-form-item>
          </el-col>
        </el-form>
      </el-row>
      <div class="Jcommon-layout-main Jflex-main">
        <JTable v-loading="loading" :has-c="false" :has-no="false" :data="borrowedList">
          <el-table-column v-if="false" label="主键" align="center" prop="id" />
          <el-table-column label="合同名称" align="center" prop="contractName" />
          <el-table-column label="合同编号" align="center" prop="contractCode" />
          <el-table-column label="所属档案" align="center" prop="contractArchivesName" width="180" />
          <el-table-column label="借阅类型" align="center">
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.BORROW_TYPE"
                :value="scope.row.borrowType"
              />
            </template>
          </el-table-column>
          <el-table-column label="借阅时间" align="center" prop="borrowTime" />
          <el-table-column label="应归还时间" align="center" prop="backPreTime" />
          <el-table-column
            label="归还时间"
            align="center"
          >
            <template slot-scope="scope">
              {{ scope.row.backTime }}
            </template>
          </el-table-column>
          <el-table-column label="合同密级" align="center" prop="archivesSecretLevel">
            <template slot-scope="scope">
              <dict-tag :options="dict.type.SECRET_LEVEL" :value="scope.row.archivesSecretLevel" />
            </template>
          </el-table-column>
          <el-table-column label="申请状态" align="center" prop="status">
            <template slot-scope="scope">
              <dict-tag :options="dict.type.BORROW_APPLY_STATUS" :value="scope.row.status" />
            </template>
          </el-table-column>
          <el-table-column label="拒绝理由" align="center" prop="refuseReason" />

        </JTable>

        <pagination
          v-show="hisTotal>0"
          :total="hisTotal"
          :page.sync="queryHisParams.pageNum"
          :limit.sync="queryHisParams.pageSize"
          @pagination="getHisList"
        />
      </div>
    </div>
    <contractInfo-dialog ref="triggerContractDialog" />
    <doc-dialog ref="triggerDocDialog" />
  </div>
</template>

<script>
import docDialog from '../../components/BizDialog/DocDialog/index.vue'
import { myBorrowList, myHisBorrowList, preBack } from '@/api/contract/borrow'
import contractInfoDialog from '@/views/components/BizDialog/ContractInfoDialog/index.vue'
export default {
  dicts: ['CONTRACT_REVIEW_STATUS', 'SECRET_LEVEL', 'BORROW_APPLY_STATUS', 'BORROW_TYPE'],
  components: { contractInfoDialog,docDialog },
  data() {
    return {
      activeName: 'first',
      queryParams: {
        contractName: undefined,
        contractCode: undefined,
        subjectNames: undefined,
        partnerNames: undefined,
        status: 1
      },
      queryForm: {

      },
      loading: false,
      borrowingList: [],
      borrowedList: [],
      total: 0,
      queryHisParams: {
        contractName: undefined,
        contractCode: undefined,
        partnerNames: undefined,
        subjectNames: undefined,
      },
      queryHisForm: {

      },
      hisTotal: 0,
      open: false
    }
  },
  created() {
    this.getList()
    this.getHisList()
  },
  methods: {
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
      myBorrowList(this.queryParams).then(response => {
        this.borrowingList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    handleDownload(row) {
      this.$refs.triggerDocDialog.show(row.contractDraftId, row.contractName)
    },
    handleBack(row) {
      this.$modal.confirm('是否确认提前归还合同？').then(() => {
        this.loading = true
        return preBack(row.id)
      }).then(() => {
        this.loading = false
        this.getList()
        this.getHisList()
        this.$modal.msgSuccess('归还成功')
      }).finally(() => {
        this.loading = false
      })
    },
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
      myHisBorrowList(this.queryHisParams).then(response => {
        this.borrowedList = response.rows
        this.hisTotal = response.total
        this.loading = false
      })
    },
    /** 查看合同明细 */
    handleContractView(row) {
      this.$refs.triggerContractDialog.show(row.contractDraftId)
    }
  }
}
</script>
