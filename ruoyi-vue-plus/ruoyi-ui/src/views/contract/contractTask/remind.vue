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
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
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
                clearable
                @change="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6" style="height: 48px">
            <el-form-item label="收支类型" prop="inouttype" label-width="120">
              <el-select
                v-model="queryParams.inouttype"
                placeholder="请选择收支类型"
                clearable
                @change="handleQuery"
              >
                <el-option
                  v-for="dict in dict.type.CONTRACT_IN_OUT_CASH"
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
                >搜索</el-button
              >
              <el-button icon="el-icon-refresh" size="mini" @click="resetQuery"
                >重置</el-button
              >
            </el-form-item>
          </el-col>
        </el-form>
      </el-row>
      <div class="Jcommon-layout-main Jflex-main">
        <JTable
          v-loading="loading"
          :has-c="false"
          :has-n-o="true"
          :data="contractDraftList"
          @selection-change="handleSelectionChange"
          @sort-change="onSortChange"
          :row-class-name="tableRowClassName"
        >
          <el-table-column
            label="合同名称"
            align="center"
            prop="contractName"
            width="200"
            class-name="warn-text"
          />
          <el-table-column
            label="合同编号"
            align="center"
            prop="contractCode"
            width="180"
          />
          <el-table-column
            label="合作方"
            align="center"
            prop="partnerNames"
            min-width="190px"
          />
          <el-table-column label="合同状态" align="center">
            <template slot-scope="scope">
              <el-tag type="primary">{{ scope.row.statusDetailShow }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="续签状态" align="center">
            <template slot-scope="scope">
              <el-tag type="primary" v-if="scope.row.renewedStatus == '2'">已续约</el-tag>
              <el-tag type="primary" v-else-if="scope.row.renewedStatus == '3'">不续约</el-tag>
              <el-tag type="danger" v-else>未设置</el-tag>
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
                ({{ getCurrencyName(scope.row.currency) }})</span
              >
              {{ moneyFormat(scope.row.amount) }}
            </template>
          </el-table-column>
          <!-- <el-table-column label="任务进度">
            <template slot-scope="scope">
              {{scope.row.doneTaskNum}}/{{scope.row.doneTaskNum + scope.row.undoTaskNum}}
              <el-progress :percentage="isNaN(100*scope.row.doneTaskNum/(scope.row.doneTaskNum + scope.row.undoTaskNum))?0:(100*scope.row.doneTaskNum/(scope.row.doneTaskNum + scope.row.undoTaskNum))" :show-text="false"></el-progress>
            </template>
          </el-table-column> -->
          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
            width="200"
            fixed="right"
          >
            <template slot-scope="scope">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-search"
                @click="showContract(scope.row)"
                >查看</el-button
              >
              <el-button
                size="mini"
                type="text"
                icon="el-icon-circle-check"
                @click="renewed(scope.row)"
                :disabled="scope.row.renewedStatus == '2'"
                >续签</el-button
              >
              <el-button
                size="mini"
                type="text"
                icon="el-icon-circle-close"
                @click="noRenewed(scope.row)"
                :disabled="scope.row.renewedStatus == '3'"
                >不续签</el-button
              >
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
    <createContract ref="createContract" @reload="showDraftList()" />
  </div>
</template>

<script>
import { contractRemindList } from "@/api/contract/contractTask";
import contractInfoDialog from "@/views/components/BizDialog/ContractInfoDialog/index.vue";
import fulfilForm from "../fulfilTask/fulfilForm.vue";
import { getContractType } from "@/api/conf/contractType";
import { applySign } from "@/api/contract/contractTask";
import createContract from '@/views/contract/contractDraft/createContract.vue'
export default {
  dicts: ["CONTRACT_CURRENCY", "CONTRACT_STATUS", "CONTRACT_IN_OUT_CASH"],
  components: { contractInfoDialog, fulfilForm, createContract },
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
      title: "",
      // 是否显示弹出层
      open: false,
      // 合同类型
      contractTypeOptions: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        contractName: undefined,
        contractCode: undefined,
        inouttype: undefined,
        createTimeRange: [],
        effectiveTimeOrder: undefined,
      },
    };
  },
  created() {
    this.getList();
    this.getContractType();
  },
  methods: {
    tableRowClassName({row, rowIndex}) {
      if (row.renewedStatus == '2' || row.renewedStatus == '3'){
        return '';
      } else {
        return 'warning-row';
      }
    },
    /** 查询合同类型 */
    getContractType() {
      getContractType().then((response) => {
        this.contractTypeOptions = response.data;
      });
    },
    /** 查询合同草拟列表 */
    getList() {
      this.loading = true;
      contractRemindList(this.queryParams).then((response) => {
        this.contractDraftList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    getCurrencyName(name) {
      return this.selectDictLabel(this.dict.type.CONTRACT_CURRENCY, name);
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map((item) => item.id);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    showContract(row) {
      this.$refs.triggerContractDialog.show(row.id);
    },
    onSortChange(column) {
      this.column = column.prop;
      if (column.prop == "effectiveTime") {
        this.queryParams.effectiveTimeOrder = column.order;
      }
      this.getList();
      this.queryParams.effectiveTimeOrder = undefined;
    },
    renewed(row) {
      //弹出新发起合同的框
      this.$refs.createContract.renew(row);
    },
    noRenewed(row) {
      let that = this;
      //弹窗提示是否确认不续约
      this.$confirm("要将该合同标记为“不续约”吗?", "警告", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      })
        .then(function () {
          applySign({ id: row.id, renewedStatus: 3 })
            .then((response) => {
              that.$modal.msgSuccess("设置成功");
              that.handleQuery();
              this.$EventBus.$emit("updateTipCount");
            })
            .finally(() => {
              
            });
        })
        .then(() => {});
    },
    showDraftList(){
      //跳转到
    }
  },
};
</script>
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
