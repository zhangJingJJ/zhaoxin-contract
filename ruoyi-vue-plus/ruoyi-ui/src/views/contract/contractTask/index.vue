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
            <el-form-item label="合同名" prop="contractName">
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
        <div style="padding: 5px 0">
          <el-radio-group
            v-model="queryParams.filter"
            size="medium"
            @input="changeFilter"
          >
            <el-radio-button label="全部">全部</el-radio-button>
            <el-radio-button label="未生效">未生效</el-radio-button>
            <el-radio-button label="已生效">已生效</el-radio-button>
            <el-radio-button label="已截止">已截止</el-radio-button>
            <el-radio-button label="已结束">已结束</el-radio-button>
            <el-radio-button label="中止">中止</el-radio-button>
            <el-radio-button label="变更中">变更中</el-radio-button>
          </el-radio-group>
        </div>
        <JTable
          v-loading="loading"
          :has-c="false"
          :has-n-o="true"
          :data="contractDraftList"
          @selection-change="handleSelectionChange"
          @sort-change="onSortChange"
        >
          <el-table-column
            label="合同名称"
            align="center"
            prop="contractName"
            width="200"
          />
          <el-table-column
            label="合同编号"
            align="center"
            prop="contractCode"
            width="160"
          />
          <el-table-column
            label="合作方"
            align="center"
            prop="partnerNames"
            min-width="190px"
          />
          <el-table-column label="履约状态" align="center">
            <template slot-scope="scope">
              
              <el-tag
                type="primary"
              >{{scope.row.statusDetailShow}}</el-tag>
            </template>
          </el-table-column>
          <el-table-column
            label="生效时间"
            align="center"
            prop="effectiveTime"
            width="100"
            sortable="custom"
          >
            <template slot-scope="scope">
              {{ parseTime(scope.row.effectiveTime, "{y}-{m}-{d}") }}
            </template>
          </el-table-column>
          <el-table-column label="结束时间" align="center" prop="" width="100">
            <template slot-scope="scope">
              {{ parseTime(scope.row.endTime, "{y}-{m}-{d}") }}
            </template>
          </el-table-column>
          <el-table-column label="距离到期">
            <template slot-scope="scope">
              <el-tag :type="scope.row.warnType">{{
                scope.row.warnText
              }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="合同负责人">
            <template slot-scope="scope">
              {{ scope.row.contractChargeName }}
            </template>
          </el-table-column>
          <el-table-column label="收支类型">
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.CONTRACT_IN_OUT_CASH"
                :value="scope.row.inouttype"
              />
            </template>
          </el-table-column>
          <el-table-column label="合同金额" align="right" width="200">
            <template slot-scope="scope">
              <span v-if="scope.row.currency">
                ({{ getCurrencyName(scope.row.currency) }})</span>
              {{ moneyFormat(scope.row.amount) }}
            </template>
          </el-table-column>
          <el-table-column label="任务进度">
            <template slot-scope="scope">
              {{ scope.row.doneTaskNum }}/{{ scope.row.doneTaskNum + scope.row.undoTaskNum }}
              <el-progress :percentage="isNaN(100*scope.row.doneTaskNum/(scope.row.doneTaskNum + scope.row.undoTaskNum))?0:(100*scope.row.doneTaskNum/(scope.row.doneTaskNum + scope.row.undoTaskNum))" :show-text="false" />
            </template>
          </el-table-column>
          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
            fixed="right"
            width="240"
          >
            <template slot-scope="scope">
              <span
                v-if="
                  scope.row.contractStatus == '6' &&
                    scope.row.fulfilStatus == '4'
                "
                class="text-primary"
              >
                <el-button
                  size="mini"
                  type="text"
                  icon="el-icon-search"
                  @click="showContract(scope.row)"
                >查看</el-button>
              </span>
              <span
                v-if="
                  scope.row.contractStatus == '6' &&
                    scope.row.fulfilStatus == '2' &&
                    scope.row.endTime == undefined
                "
                class="text-primary"
              >
                <el-button
                  size="mini"
                  type="text"
                  icon="el-icon-search"
                  @click="showContract(scope.row)"
                >查看</el-button>

                <el-button
                  v-hasPermi="['contract:myContractTask:taskManage']"
                  size="mini"
                  type="text"
                  icon="el-icon-s-order"
                  @click="showTask(scope.row)"
                >任务管理</el-button>
                <el-button
                  v-hasPermi="['contract:myContractTask:closeContract']"
                  size="mini"
                  type="text"
                  icon="el-icon-finished"
                  @click="closeContract(scope.row)"
                >关闭合同</el-button>
              </span>
              <!--已截止-->
              <span
                v-if="
                  scope.row.contractStatus == '6' &&
                    scope.row.fulfilStatus == '3'
                "
                class="text-primary"
              >
                <el-button
                  size="mini"
                  type="text"
                  icon="el-icon-search"
                  @click="showContract(scope.row)"
                >查看</el-button>

                <el-button
                  v-hasPermi="['contract:myContractTask:taskManage']"
                  size="mini"
                  type="text"
                  icon="el-icon-s-order"
                  @click="showTask(scope.row)"
                >任务管理</el-button>
                <el-button
                  v-hasPermi="['contract:myContractTask:closeContract']"
                  size="mini"
                  type="text"
                  icon="el-icon-finished"
                  @click="closeContract(scope.row)"
                >关闭合同</el-button>
              </span>
              <!--履约中，即将履约，并且有截止时间-->
              <span
                v-if="
                  (scope.row.contractStatus == '6' &&
                    scope.row.fulfilStatus == '1') ||
                    (scope.row.contractStatus == '6' &&
                      scope.row.fulfilStatus == '2' &&
                      scope.row.endTime != undefined)
                "
                class="text-primary"
              >
                <el-button
                  size="mini"
                  type="text"
                  icon="el-icon-search"
                  @click="showContract(scope.row)"
                >查看</el-button>
                <el-button
                  v-hasPermi="['contract:myContractTask:taskManage']"
                  size="mini"
                  type="text"
                  icon="el-icon-s-order"
                  @click="showTask(scope.row)"
                >任务管理</el-button>
              </span>
              <span
                v-if="
                  scope.row.contractStatus == '7' ||
                    scope.row.contractStatus == '8'
                "
                class="text-primary"
              >
                <el-button
                  size="mini"
                  type="text"
                  icon="el-icon-search"
                  @click="showContract(scope.row)"
                >查看</el-button>
              </span>
              <!-- <span
                v-if="
                  scope.row.contractStatus == '6' &&
                    scope.row.fulfilStatus != '4' &&
                    scope.row.renewal == 'Y'
                "
                class="text-primary"
              >
                <el-button
                  v-hasPermi="['contract:contractDraft:renewal']"
                  size="mini"
                  type="text"
                  style="margin-left: 10px"
                  icon="el-icon-s-management"
                  @click="showRenewal(scope.row)"
                >续签</el-button>
              </span>
              <span
                class="text-primary"
              >
                <el-button
                  v-hasPermi="['contract:myContractTask:renewedContract']"
                  size="mini"
                  type="text"
                  style="margin-left: 10px"
                  icon="el-icon-s-management"
                  @click="handleRenewed(scope.row)"
                >续约设置</el-button>
              </span> -->
              <el-button
                v-hasPermi="['contract:contractDraft:changeSealFile']"
                size="mini"
                type="text"
                style="margin-left: 10px"
                icon="el-icon-upload"
                @click="changeSealFile(scope.row)"
              >变更双章</el-button>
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
    <contractInfo-dialog ref="triggerContractDialog" />
    <fulfil-form ref="fulfilForm" @refresh="getList" />
    <renewal-dialog ref="renewalDialog" @refresh="getList" />
    <changeSealFile ref="changeSealFile" @refresh="getList" />
    <renewedDialog ref="renewedDialog" @refresh="getList"/>
  </div>
</template>

<script>
import renewalDialog from '@/views/components/BizDialog/renewalDialog/index.vue'
import { myContractTaskList, closeContract } from '@/api/contract/contractTask'
import contractInfoDialog from '@/views/components/BizDialog/ContractInfoDialog/index.vue'
import fulfilForm from '../fulfilTask/fulfilForm.vue'
import { getContractType } from '@/api/conf/contractType'
import changeSealFile from '@/views/contract/contractTask/changeSealFile.vue'
import renewedDialog from "./renewedDialog.vue"
export default {
  dicts: ['CONTRACT_CURRENCY', 'CONTRACT_STATUS', 'CONTRACT_IN_OUT_CASH'],
  components: { contractInfoDialog, fulfilForm, renewalDialog, changeSealFile,renewedDialog },
  data() {
    return {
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
      // 双章弹窗
      sealContractOpen: false,
      // 合同类型
      contractTypeOptions: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        contractName: undefined,
        contractCode: undefined,
        filter: '全部',
        createTimeRange: [],
        effectiveTimeOrder: undefined
      }
    }
  },
  mounted() {
    var filter = this.$route.query.filter
    if (filter) {
      this.queryParams.filter = filter
    }
    this.getList()
    this.getContractType()
  },
  created() {
    // this.getList();
    // this.getContractType();
  },
  methods: {
    /** 查询合同类型 */
    getContractType() {
      getContractType().then((response) => {
        this.contractTypeOptions = response.data
      })
    },
    changeFilter() {
      this.getList()
    },
    /** 查询合同草拟列表 */
    getList() {
      this.loading = true
      myContractTaskList(this.queryParams).then((response) => {
        this.contractDraftList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    getCurrencyName(name) {
      return this.selectDictLabel(this.dict.type.CONTRACT_CURRENCY, name)
    },
    // 取消按钮
    cancel() {
      this.sealContractOpen = false
      this.reset()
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
    showContract(row) {
      this.$refs.triggerContractDialog.show(row.id)
    },
    showTask(row) {
      const contractType = JSON.parse(row.contractType)
      const data = {
        contractId: row.id,
        contractTypeId: contractType[contractType.length - 1],
        contractName: row.contractName,
        amount: row.amount,
        inOut: row.inouttype
      }
      this.$refs.fulfilForm.init(data)
    },
    closeContract(row) {
      this.$modal
        .confirm('确认要关闭该合同吗？关闭合同会同步关闭所有未完成的任务！')
        .then(() => {
          closeContract({ contractId: row.id }).then((response) => {
            this.getList()
          })
        })
    },
    showRenewal(row) {
      this.$refs.renewalDialog.show(row)
    },
    onSortChange(column) {
      this.column = column.prop
      if (column.prop == 'effectiveTime') {
        this.queryParams.effectiveTimeOrder = column.order
      }
      this.getList()
      this.queryParams.effectiveTimeOrder = undefined
    },

    // 更新双章
    changeSealFile(row) {
      this.$refs.changeSealFile.showDialog(row)
    },
    // 续约设置
    handleRenewed(row) {
      this.$refs.renewedDialog.init(row);
    },

  }
}
</script>
