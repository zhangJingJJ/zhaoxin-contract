<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <div class="Jcommon-layout-main Jflex-main">
        <JTable
          v-loading="loading"
          :has-c="false"
          :has-n-o="true"
          :data="contractDraftList"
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
              
              <el-tag
                type="primary"
              >{{scope.row.statusDetailShow}}</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="续签状态" align="center">
            <template slot-scope="scope">
              <el-tag type="primary" v-if="scope.row.renewedStatus == '2'">已续约</el-tag>
              <el-tag type="primary" v-else-if="scope.row.renewedStatus == '3'">不续约</el-tag>
              <el-tag type="danger" v-else>未设置</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="生效时间" align="center" prop="effectiveTime" width="100">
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
              <el-tag :type="scope.row.warnType">{{ scope.row.warnText }}</el-tag>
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
              >查看</el-button>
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
      <contractInfo-dialog ref="triggerContractDialog" />
      <createContract ref="createContract" @reload="showDraftList()" />
    </div>
  </div>
</template>

<script>
import request from '@/utils/request'
import AuditForm from '../workflow/form/Audit'
import { contractRemindList } from '@/api/contract/contractTask'
import contractInfoDialog from '@/views/components/BizDialog/ContractInfoDialog/index.vue'
import { applySign } from "@/api/contract/contractTask";
import createContract from '@/views/contract/contractDraft/createContract.vue'
export default {
  dicts: ['CONTRACT_CURRENCY',  'CONTRACT_IN_OUT_CASH'],
  components: { AuditForm, contractInfoDialog, createContract },
  data() {
    return {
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
      contractDraftList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {},
      formVisible: false
    }
  },
  created() {
    this.getList()
  },
  methods: {
    tableRowClassName({row, rowIndex}) {
      if (row.renewedStatus == '2' || row.renewedStatus == '3'){
        return '';
      } else {
        return 'warning-row';
      }
    },
    /** 查询待办列表 */
    getList() {
      this.loading = true
      contractRemindList(this.queryParams).then((response) => {
        this.contractDraftList = response.rows
        this.$emit('updateCount', 'remindCount', response.total)
        this.total = response.total
        this.loading = false
      })
    },
    getCurrencyName(name) {
      return this.selectDictLabel(this.dict.type.CONTRACT_CURRENCY, name)
    },
    showContract(row) {
      this.$refs.triggerContractDialog.show(row.id)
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
              that.getList();
              //通知刷新待办
              this.$EventBus.$emit("updateTipCount");
            })
            .finally(() => {
              
            });
        })
        .then(() => {});
    },
  }
}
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
