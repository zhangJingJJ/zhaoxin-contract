<template>
  <div>
    <JTable v-loading="loading" :data="applyList" style="min-height: 200px">
      <el-table-column
        label="合同名称"
        align="center"
        prop="contractName"
        width="180"
      />
      <el-table-column
        label="合同编号"
        align="center"
        prop="contractCode"
        width="180"
      >
         <template slot-scope="scope">
            <span v-if="!scope.row.contractCode" style="color:#ccc">合同审批通过后生成</span>
            <span v-if="scope.row.contractCode">{{ scope.row.contractCode }}</span>
          </template>
      </el-table-column>
      <el-table-column
        label="所属档案"
        align="center"
        prop="contractArchivesName"
        width="180"
      />
      <el-table-column label="借阅人" align="center" prop="borrowUserName" />
      <el-table-column label="借阅类型" align="center">
        <template slot-scope="scope">
          <dict-tag
            :options="dict.type.BORROW_TYPE"
            :value="scope.row.borrowType"
          />
        </template>
      </el-table-column>
      <el-table-column
        label="借阅时间"
        align="center"
        prop="borrowTime"
        width="180"
      />
      <el-table-column
        label="应归还时间"
        align="center"
        prop="backPreTime"
        width="100"
      >
        <template slot-scope="scope">
          {{ parseTime(scope.row.backPreTime, "{y}-{m}-{d}") }}
        </template>
      </el-table-column>
      <el-table-column
        label="操作"
        align="center"
        class-name="small-padding fixed-width"
        width="100"
        fixed="right"
      >
        <template slot-scope="scope">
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
  </div>
</template>
<script>
import {
  getBorrow,
  preBack,
  allHisBorrowList,
  allBorrowList,
  allApplyList,
  check
} from '@/api/contract/borrow'
export default {
  dicts: [
    'BORROW_TYPE'
  ],
  data() {
    return {
      activeName: 'first',
      queryParams: {
        borrowUserName: undefined,
        contractName: undefined,
        contractCode: undefined
      },
      queryForm: {},
      loading: false,
      applyList: [],
      borrowingList: [],
      borrowedList: [],
      total: 0,
      queryHisParams: {
        borrowUserName: undefined,
        contractName: undefined,
        contractCode: undefined
      },
      queryHisForm: {},
      hisTotal: 0,
      queryBorrowingParams: {
        borrowUserName: undefined,
        contractName: undefined,
        contractCode: undefined
      },
      queryBorrowingForm: {},
      borrowingTotal: 0,
      buttonLoading: false,
      open: false,
      detailForm: {},
      rules: {
        status: [
          { required: true, message: '借阅意见不能为空', trigger: 'blur' }
        ],
        refuseReason: [
          {
            required: this.needReason,
            message: '拒绝原因不能为空',
            trigger: 'blur'
          }
        ]
      },
      refuseReasonStatus: false
    }
  },
  created() {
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
        this.$emit('updateCount', 'borrowCount', response.total)
        this.loading = false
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
          this.$modal.msgSuccess('收回成功')
        })
        .finally(() => {
          this.loading = false
        })
    },
    // =============历史记录=============
    resetHisQuery() {
      this.resetForm('querHisForm')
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
      this.resetForm('querBorrowingForm')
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
              this.$modal.msgSuccess('申请成功')
              this.open = false
              this.getList()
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
    }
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
