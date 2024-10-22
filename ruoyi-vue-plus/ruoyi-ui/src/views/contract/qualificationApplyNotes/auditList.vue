<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form
          :model="queryParams"
          ref="queryForm"
          size="small"
          :inline="true"
          v-show="showSearch"
          label-width="68px"
          @submit.native.prevent
        >
          <el-col :span="6">
            <el-form-item label="申请人" prop="applyUserName">
              <el-input
                v-model="queryParams.applyUserName"
                maxlength="40"
                placeholder="请输入资质申请人名称"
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
        <div class="Jcommon-head">
          <el-row :gutter="10" class="mb8" style="width: 100%">
            <el-col :span="1.5">
              <el-button
                type="primary"
                plain
                icon="el-icon-plus"
                size="mini"
                @click="handleAdd"
                v-hasPermi="['contract:qualificationApply:proxyAdd']"
                >资质代申请</el-button
              >
            </el-col>
            <right-toolbar
              :showSearch.sync="showSearch"
              @queryTable="getList"
            ></right-toolbar>
          </el-row>
        </div>
        <JTable
          v-loading="loading"
          :hasC="false"
          :hasNo="true"
          :data="qualificationApplyList"
          @selection-change="handleSelectionChange"
        >
          <el-table-column label="主键" align="center" prop="id" v-if="false" />
          <el-table-column
            label="资质申请人名称"
            align="center"
            prop="applyUserName"
          />
          <el-table-column
            label="资质申请类型"
            align="center"
            prop="qualificationApplyType"
          >
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.QUA_APPLY_TYPE"
                :value="scope.row.qualificationApplyType"
              />
            </template>
          </el-table-column>
          <el-table-column
            label="资质申请状态"
            align="center"
            prop="qualificationApplyStatus"
          >
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.QUA_APPLY_STATUS"
                :value="scope.row.qualificationApplyStatus"
              />
            </template>
          </el-table-column>
          <el-table-column
            label="申请时间"
            align="center"
            prop="createTime"
            width="180px"
          >
            <template slot-scope="scope">
              <span>{{
                parseTime(scope.row.createTime, "{y}-{m}-{d} {h}:{i}:{s}")
              }}</span>
            </template>
          </el-table-column>
          <!-- <el-table-column label="申请使用天数" align="center" prop="qualificationApplyDays" /> -->
          <el-table-column
            label="预计归还时间"
            align="center"
            prop="backPreTime"
          />
          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
          >
            <template slot-scope="scope">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleAudit(scope.row)"
                v-hasPermi="['contract:qualificationApply:query']"
                >进入审批</el-button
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
    <borrowDialog ref="borrowDialog" @close="getList" />
    <auditDialog ref="auditDialog" @close="getList"/>
  </div>
</template>

<script>
import { listQualificationApply,getQualificationApply } from "@/api/contract/qualificationApply";
import CredentialTransfer from "@/components/CredentialTransfer";
import CredentialSelect from "@/components/CredentialSelect";
import OrgSelect from "@/components/OrgSelect";
import borrowDialog from "./borrowDialog.vue";
import auditDialog from "./auditDialog.vue";

export default {
  dicts: ["QUA_APPLY_TYPE", "QUA_APPLY_STATUS"],
  components: {
    CredentialTransfer,
    CredentialSelect,
    OrgSelect,
    borrowDialog,
    auditDialog,
  },
  name: "AuditList",
  data() {
    return {
      expireTimeOption: {
        disabledDate(date) {
          return date.getTime() < Date.now();
        },
      },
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
      // 资质申请记录表格数据
      qualificationApplyList: [],
      // 弹出层标题
      title: "",
      // 部门树
      deptPersonOptions: undefined,
      // 人员数据源
      defaultProps: {
        value: "id",
        label: "name",
        disabled: "disabled",
      },
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        contractId: undefined,
        qualificationId: undefined,
        qualificationName: undefined,
        qualificationApplyStatus: undefined,
        qualificationApplyType: undefined,
        qualificationApplyUser: undefined,
        applyUserName: undefined,
        qualificationRefuseReason: undefined,
        remarks: undefined,
        tenantId: undefined,
      },
      busId: "",
    };
  },
  created() {
    //带有busId的，刷新列表之后，直接打开复核busId的数据
    this.busId = this.$route.query.busId;
    this.getList();

    //监听刷新列条事件
    this.$EventBus.$on("listUpdate", (data) => {
      this.getList();
    });
  },
  beforeDestroy(){
    //移除监听事件
    this.$EventBus.$off("listUpdate")
  },
  methods: {
    /** 查询资质申请记录列表 */
    getList() {
      this.loading = true;
      listQualificationApply(this.queryParams).then((response) => {
        this.qualificationApplyList = response.rows;
        this.total = response.total;
        this.loading = false;
        //判断是否有busId，并且列表有有匹配的数据，则打开该数据
        if (this.busId) {
          this.qualificationApplyList.forEach((item) => {
            if (item.id == this.busId) {
              this.busId = "";
              this.handleAudit(item);
            }
          });
        }
      });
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
    /** 新增按钮操作 */
    handleAdd() {
      this.$refs.borrowDialog.init();
    },
    handleAudit(row) {
      this.loading = true;
      const id = row.id || this.ids;
      getQualificationApply(id).then(response => {
        this.loading = false;
        let infoForm = response.data;
        this.$refs.auditDialog.init(infoForm);
      });
      
    },
  },
};
</script>
