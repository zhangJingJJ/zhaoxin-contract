<template>
  <div>
    <div>
      <el-form
        ref="queryForm"
        :model="query"
        size="small"
        label-width="120px"
        @submit.native.prevent
      >
        <el-row>
          <el-col :span="8">
            <el-form-item
              label="主体名称"
              prop="signingSubjectName"
              label-width="100"
            >
              <el-input
                v-model="query.signingSubjectName"
                placeholder="请输入主体名称搜索,最少输入4个字"
                clearable
                maxlength="60"
                show-word-limit
                @keyup.enter.native="handleQuery"
                style="width: 80%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="4">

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

          </el-col>
        </el-row>
      </el-form>
    </div>
    <ZnTableRadio
      ref="TableEntity"
      v-model="select.table1"
      :page-sizes="[5, 15, 20, 30]"
      :query.sync="query"
      :data="tableData"
      @changePage="onTableRefresh"
      @radio-select="table1Select"
      empty-text="请输入名称进行检索"
    >
      <el-table-column
        property="signingSubjectName"
        label="主体名称"
        width="420"
      />
      <el-table-column property="uscc" align="center" label="统一信用代码" />
      <el-table-column
        property="businessStatus"
        align="center"
        label="企业经营状态"
      >
        <template slot-scope="scope">
          <dict-tag
            :options="dict.type.BUSINESS_STATUS"
            :value="scope.row.businessStatus"
          />
        </template>
      </el-table-column>
    </ZnTableRadio>
    <!-- <h3>联系人信息</h3>
    <ZnTableRadio v-model="select.table2" ref="TableContacts" :data="contactsList">
      <el-table-column
        property="name"
        label="姓名"
        width="120">
      </el-table-column>
      <el-table-column
        property="tel"
        label="联系方式">
      </el-table-column>
      <el-table-column
        property="email"
        label="邮箱">
      </el-table-column>
    </ZnTableRadio>
    <h3>银行帐号</h3>
    <ZnTableRadio v-model="select.table3"  ref="TableBank" :data="bankList">
      <el-table-column
        property="bankName"
        label="开户行"
      >
      </el-table-column>
      <el-table-column
        property="cardNo"
        label="银行帐号"
      >
      </el-table-column>
    </ZnTableRadio> -->
  </div>
</template>

<script>
import ZnTableRadio from "@/components/ZnTableRadio/ZnTableRadio.vue";
import { searchSubject } from "@/api/conf/signingSubject";

export default {
  components: { ZnTableRadio },
  dicts: ["BUSINESS_STATUS", "sys_yes_no", "PARTNER_TYPE"],
  props: {
    value: {
      type: Object,
      default: {},
    },
  },
  data() {
    return {
      radioRow: {},
      query: {
        page: 1,
        pageSize: 5,
        total: 0,
        status: 0,
        signingSubjectName: undefined,
      },
      select: {
        table1: null,
        table2: null,
        table3: null,
      },
      tableData: [],
      contactsList: [],
      bankList: [],
      currentRow: null,
    };
  },
  mounted() {
    this.LoadData();
  },
  methods: {
    querySearch(queryString, cb) {
      searchSubject({ signingSubjectName: queryString }).then(
        (results) => {
          const { rows, total } = results;
          this.query.total = total;
          this.tableData = rows;
          rows.forEach((item) => {
            item.value = item.signingSubjectName;
          });
          cb(rows);
        }
      );
    },
    handleSelectionChange(val) {
      this.radioRow = val;
    },
    handleCurrentChange(val) {
      this.currentRow = val;
      this.query.total = total;
      this.tableData = rows;
      cb(results);
    },
    handleQuery() {
      this.query.pageNum = 1;
      this.LoadData();
    },
    resetQuery() {
      this.query.signingSubjectName = "";
      this.query.pageNum = 1;
      this.LoadData();
    },
    setTableVal(flag, table) {
      // console.log('赋值2', flag, table)
      if (flag === "2") {
        this.select.table2 = table;
      } else if (flag === "3") {
        this.select.table3 = table;
      } else {
      }
    },
    cancelSelect() {
      this.$refs.TableEntity.setSelect({});
    },
    onTableRefresh(e) {
      this.LoadData();
    },
    // 获取选中的数据
    getSelect() {
      if (!this.select.table1 || !this.select.table2 || !this.select.table2) {
        this.$message.error("您选择的信息不全");
        throw new Error("数据不全");
      }
      return this.select;
    },
    async LoadData() {
      const { rows, total } = await searchSubject(this.query);
      this.query.total = total;
      this.tableData = rows;
      // this.select.table1 = rows[0]
      // this.table1Select(rows[0])
    },
    table1Select(row) {
      this.contactsList = row.contacts ? JSON.parse(row.contacts) : [];
      this.bankList = row.bankJson ? JSON.parse(row.bankJson) : [];
      this.select.table2 = this.contactsList[0];
      this.select.table3 = this.bankList[0];
      this.$emit("input", this.select);
      this.$emit(
        "getData",
        "znTab2",
        this.select,
        this.contactsList,
        this.bankList
      );
    },
    onRows(row) {
      this.radioRow = row;
    },
  },
};
</script>
