<template>
  <div>
    <div>
      <el-form
        ref="queryForm"
        :model="query"
        size="small"
        label-width="80px"
        @submit.native.prevent
      >
        <el-row>
          <el-col :span="8">
            <el-form-item
              label="合作方名称"
              prop="contractCounterpartName"
              label-width="100"
            >
              <el-autocomplete
                v-model="query.contractCounterpartName"
                :fetch-suggestions="querySearch"
                placeholder="请输入主体名称"
                :trigger-on-focus="false"
                @keyup.enter.native="handleQuery"
                :maxlength="60"
                show-word-limit
                style="width:75%"
                @select="LoadData()"
              ></el-autocomplete>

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
              <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
              <el-button
                icon="el-icon-circle-plus-outline"
                size="mini"
                @click="addPartner"
              >新建合作方</el-button>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </div>
    <ZnTableRadio
      ref="TableEntity"
      v-model="select.table1"
      :page-sizes="[10, 15, 20, 30]"
      :query.sync="query"
      :data="tableData"
      @changePage="onTableRefresh"
      @radio-select="table1Select"
    >
      <el-table-column
        property="contractCounterpartName"
        label="合作方名称"
        width="260"
      />
      <el-table-column property="companyType" align="center" label="合作方类型">
        <template slot-scope="scope">
          <dict-tag
            :options="dict.type.PARTNER_TYPE"
            :value="scope.row.companyType"
          />
        </template>
      </el-table-column>
      <el-table-column
        v-if="tianyanchaEnable == 'true'"
        property="lastCredit"
        align="center"
        width="180px"
        label="最近一次信用查询时间"
      />

      <el-table-column v-if="tianyanchaEnable == 'true'" property="creditStatus" align="center" label="信用状态">
        <template slot-scope="scope">
          <el-tag
            v-if="scope.row.creditStatus"
            :type="scope.row.creditStatus === 'normal' ? 'success' : 'danger'"
            disable-transitions
          >
            {{ scope.row.creditStatus === "normal" ? "正常" : "" }}
            {{ scope.row.creditStatus === "bzx" ? "被执行" : "" }}
            {{ scope.row.creditStatus === "zdwf" ? "重大违法" : "" }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column property="ban" align="center" label="拉黑状态">
        <template slot-scope="scope">
          <el-tag
            v-if="scope.row.ban"
            :type="scope.row.ban === '0' ? 'success' : 'danger'"
            disable-transitions
          >
            {{ scope.row.ban === "0" ? "正常" : "" }}
            {{ scope.row.ban === "1" ? "已拉黑" : "" }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column property="disputeStatus" align="center" label="纠纷状态">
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
      <el-table-column property="averageScore" align="center" label="评价均分" />
      <el-table-column
        v-if="tianyanchaEnable == 'true'"
        property="businessStatus"
        align="center"
        :width="100"
        label="操作"
      >
        <template slot-scope="scope">
          <el-button
            size="mini"
            icon="el-icon-search"
            type="text"
            @click.stop="onZnQcc(scope.row)"
          >查询信用</el-button>
        </template>
      </el-table-column>
    </ZnTableRadio>
    <!-- <h3>联系人信息</h3>
    <ZnTableRadio
      v-model="select.table2"
      ref="TableContacts"
      :data="contactsList"
    >
      <el-table-column property="name" label="姓名" width="120">
      </el-table-column>
      <el-table-column property="tel" label="联系方式"> </el-table-column>
      <el-table-column property="email" label="邮箱"> </el-table-column>
    </ZnTableRadio>
    <h3>银行帐号</h3>
    <ZnTableRadio v-model="select.table3" ref="TableBank" :data="bankList">
      <el-table-column property="bankName" label="开户行"> </el-table-column>
      <el-table-column property="cardNo" label="银行帐号"> </el-table-column>
    </ZnTableRadio> -->

    <ZnQcc ref="ZnQcc" @handleClose="loadData()" />
    <partnerEdit ref="partnerEdit" @getList="handleQuery" />
  </div>
</template>

<script>
import ZnTableRadio from '@/components/ZnTableRadio/ZnTableRadio.vue'
import { listContractCounterpart } from '../../api/conf/contractCounterpart'
import ZnQcc from '../ZnQcc/index.vue'
import partnerEdit from '@/views/conf/contractCounterpart/edit.vue'

export default {
  components: { ZnTableRadio, ZnQcc, partnerEdit },
  dicts: ['BUSINESS_STATUS', 'sys_yes_no', 'PARTNER_TYPE'],
  props: {
    value: {
      type: Object,
      default: {}
    }
  },
  data() {
    return {
      radioRow: {},
      query: {
        pageNum: 1,
        pageSize: 10,
        total: 0,
        contractCounterpartName: '',
        status: '0'
      },
      select: {
        table1: null,
        table2: null,
        table3: null
      },
      tableData: [],
      contactsList: [],
      bankList: [],
      currentRow: null
    }
  },
  computed: {
    tianyanchaEnable() {
      return this.$store.state.settings.tianyanchaEnable
    }
  },
  mounted() {
    this.LoadData()
  },
  methods: {
    querySearch(queryString, cb) {
      listContractCounterpart({ contractCounterpartName: queryString }).then(
        (results) => {
          const { rows, total } = results;
          this.query.total = total;
          this.tableData = rows;
          rows.forEach((item) => {
            item.value = item.contractCounterpartName;
          });
          cb(rows);
        }
      );
    },
    cancelSelect() {
      this.$refs.TableEntity.setSelect({})
    },
    addPartner() {
      this.$refs.partnerEdit.showAddMode()
    },
    handleQuery() {
      this.query.pageNum = 1
      this.LoadData()
    },
    resetQuery() {
      this.query.contractCounterpartName = ''
      this.query.pageNum = 1
      this.LoadData()
    },
    onZnQcc({ contractCounterpartName }) {
      this.$refs.ZnQcc.open(contractCounterpartName)
    },
    onTableRefresh(e) {
      this.LoadData()
    },
    // 获取选中的数据
    getSelect() {
      if (!this.select.table1) {
        this.$message.error('您选择的信息不全')
        throw new Error('数据不全')
      }
      return this.select
    },
    async LoadData() {
      const { rows, total } = await listContractCounterpart({
        ...this.query,
        status: 0
      })
      this.query.total = total
      this.tableData = rows
    },
    table1Select(row) {
      if (row.ban == '1') {
        this.$modal
          .confirm(
            '合作方"' + row.contractCounterpartName + '"已经被拉黑，是否继续选择？'
          )
          .then(() => {
            this.contactsList = row.contacts ? JSON.parse(row.contacts) : []
            this.bankList = row.bankJson ? JSON.parse(row.bankJson) : []
            this.select.table2 = this.contactsList[0]
            this.select.table3 = this.bankList[0]
            this.$emit('input', this.select)
            this.$emit('getData', 'znTab1', this.select, this.contactsList, this.bankList)
          })
          .catch(() => {
            this.contactsList = []
            this.bankList = []
            this.select.table1 = null
            this.select.table2 = null
            this.select.table3 = null
            this.$emit('input', this.select)
            this.$emit('getData', 'znTab1', this.select, this.contactsList, this.bankList)
          })
      } else {
        this.contactsList = row.contacts ? JSON.parse(row.contacts) : []
        this.bankList = row.bankJson ? JSON.parse(row.bankJson) : []
        this.select.table2 = this.contactsList[0]
        this.select.table3 = this.bankList[0]
        this.$emit('input', this.select)
        this.$emit('getData', 'znTab1', this.select, this.contactsList, this.bankList)
      }
    },
    setTableVal(flag, table) {
      console.log('赋值1', flag, table)
      if (flag === '2') {
        this.select.table2 = table
      } else if (flag === '3') {
        this.select.table3 = table
      } else {

      }
    },

    onRows(row) {
      this.radioRow = row
    }
  }
}
</script>

<style lang="scss" scoped>
.el-col-6 {
  width: unset;
}
</style>
