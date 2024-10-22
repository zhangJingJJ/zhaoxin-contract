<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
          <el-col :span="6">
            <el-form-item label="申请状态" prop="qualificationApplyStatus">
              <el-select v-model="queryParams.qualificationApplyStatus" placeholder="请选择资质申请状态" clearable
                @change="handleQuery">
                <el-option
                  v-for="dict in dict.type.QUA_APPLY_STATUS"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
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
        <div class="Jcommon-head">
          <el-row :gutter="10" class="mb8" style="width:100%;">
            <el-col :span="1.5">
              <el-button
                type="primary"
                plain
                icon="el-icon-plus"
                size="mini"
                @click="handleAdd"
                v-hasPermi="['contract:qualificationApply:add']"
              >资质申请</el-button>
            </el-col>
            <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
          </el-row>
        </div>
        
        <JTable v-loading="loading" :hasC="false" :hasNo="true" :data="qualificationApplyList" @selection-change="handleSelectionChange">
          <el-table-column label="主键" align="center" prop="id" v-if="false"/>
          <el-table-column label="资质申请人名称" align="center" prop="applyUserName" />
          <el-table-column label="资质申请类型" align="center" prop="qualificationApplyType">
            <template slot-scope="scope">
              <dict-tag :options="dict.type.QUA_APPLY_TYPE" :value="scope.row.qualificationApplyType" />
            </template>
          </el-table-column>
          <el-table-column label="资质申请状态" align="center" prop="qualificationApplyStatus">
            <template slot-scope="scope">
              <dict-tag :options="dict.type.QUA_APPLY_STATUS" :value="scope.row.qualificationApplyStatus" />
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
          <el-table-column
            label="审批时间"
            align="center"
            prop="approvePassTime"
            width="180px"
          >
            <template slot-scope="scope">
              <span>{{
                parseTime(scope.row.approvePassTime, "{y}-{m}-{d} {h}:{i}:{s}")
              }}</span>
            </template>
          </el-table-column>
          <!-- <el-table-column label="申请使用天数" align="center" prop="qualificationApplyDays" /> -->
          <el-table-column
            label="预计归还时间"
            align="center"
            prop="backPreTime"
          />
          <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
            <template slot-scope="scope">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-search"
                @click="showInfo(scope.row)"
                v-hasPermi="['contract:qualificationApply:query']"
              >查看详情</el-button>
              <template
                v-if="
                  scope.row.qualificationApplyStatus == '1'
                "
                >
                <el-button
                  size="mini"
                  type="text"
                  icon="el-icon-delete"
                  @click="handleDelete(scope.row)"
                  v-hasPermi="['contract:qualificationApply:remove']"
                >删除</el-button>
              </template>
              <template
                v-if="
                  scope.row.qualificationApplyStatus == '2'
                "
                >
                <el-button
                  icon="el-icon-download"
                  size="mini"
                  type="text"
                  @click="showDownload(scope.row)"
                  v-hasPermi="['contract:qualificationApply:download']"
                >下载文件</el-button>
              </template>
              <template
                v-if="
                  scope.row.qualificationApplyStatus == '2'
                "
                >
                <el-button
                  icon="el-icon-share"
                  size="mini"
                  type="text"
                  v-hasPermi="['contract:qualificationApply:back']"
                  @click="handleBack(scope.row)"
                >归还</el-button>
              </template>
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
   
    <fileDialog ref="fileDialog" />
    <borrowDialog ref="borrowDialog" @close="getList"/>
    <borrowInfoDialog ref="borrowInfoDialog"/>
  </div>
</template>
<script>
import { 
  getQualificationApply, 
  delQualificationApply, 
  addQualificationApply, 
  updateQualificationApply, 
  deptTreeSelect,
  myListQualificationApply,
  preBack
} from "@/api/contract/qualificationApply";
import CredentialTransfer from '@/components/CredentialTransfer'
import CredentialSelect from '@/components/CredentialSelect'
import OrgSelect from '@/components/OrgSelect'
import fileDialog from '@/views/components/BizDialog/DocDialog/qualificationFiles.vue'
import borrowDialog from './borrowDialog.vue'
import borrowInfoDialog from './borrowInfoDialog.vue'

export default {
  dicts: ['QUA_APPLY_TYPE', 'QUA_APPLY_STATUS'],
  components: {
    CredentialTransfer,
    CredentialSelect,
    OrgSelect,
    fileDialog,
    borrowDialog,
    borrowInfoDialog,
  },
  name: "BorrowList",
  data() {
    return {
      expireTimeOption:{
        disabledDate(date){
          return date.getTime() < Date.now();
        }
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
      // 部门树
      deptPersonOptions: undefined,
      // 人员数据源
      defaultProps: {
        value: 'id',
        label: 'name',
        disabled: 'true'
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
        tenantId: undefined
      },
      // 表单参数
      form: {},
      infoForm: {},
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询资质申请记录列表 */
    getList() {
      this.loading = true;
      myListQualificationApply(this.queryParams).then(response => {
        this.qualificationApplyList = response.rows;
        this.total = response.total;
        this.loading = false;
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
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.$refs.borrowDialog.init();
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除该资质申请？').then(() => {
        this.loading = true;
        return delQualificationApply(ids);
      }).then(() => {
        this.loading = false;
        this.$modal.msgSuccess("删除成功");
        this.getList();
      }).finally(() => {
        this.loading = false;
      });
    },
    /** 查询部门下拉树结构 */
    getTreeselect() {
      deptTreeSelect().then((response) => {
        this.deptPersonOptions = response.data
      })
    },
    showDownload(row) {
      this.$refs.fileDialog.show(row)
    },
    /** 归还借阅的资质 */
    handleBack(row) {
      this.$modal
        .confirm('否确认收回该借阅的资质？')
        .then(() => {
          this.loading = true
          return preBack(row.id)
        })
        .then(() => {
          this.loading = false
          this.getList()
          this.$modal.msgSuccess('收回成功')
        })
        .finally(() => {
          this.loading = false
        })
    },
    showInfo(row) {
      this.loading = true;
      const id = row.id || this.ids;
      getQualificationApply(id).then(response => {
        this.loading = false;
        let infoForm = response.data;
        this.$refs.borrowInfoDialog.init(infoForm);
      });
    },
  }
};
</script>
