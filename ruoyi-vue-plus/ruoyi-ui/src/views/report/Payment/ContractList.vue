<template>
  <div class="Jcommon-layout" style="background: #fff;">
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
          <el-col :span="2" style="height: 48px">
            <el-form-item label="">
              <span
                style="margin-top: 8px;color: #303133;margin-left: 6px;border-left: 4px solid #1890ff;
    padding-left: 8px;font-size: 16px;"
              >合同明细</span>
            </el-form-item>
          </el-col>
          <el-col :span="5" style="height: 48px">
            <el-form-item label="合同类型" prop="contractTypeArray">
              <el-cascader
                v-model="queryParams.contractTypeArray"
                popper-class="popper"
                :options="contractTypeOptions"
                :props="{
                  children: 'children',
                  value: 'id',
                  label: 'name',
                  checkStrictly: false,
                }"
                placeholder="请选择合同类型"
              />
            </el-form-item>
          </el-col>
          <el-col :span="5" style="height: 48px">
            <el-form-item label="创建部门" prop="drafterDepartArray">
              <el-cascader
                ref="cascaderItem"
                v-model="queryParams.drafterDepartArray"
                :clearable="false"
                :options="deptPersonOptions"
                :props="{
                  value:'id',
                  label: 'name',
                  children: 'children',
                  disabled: 'disabled',
                }"
                :filterable="true"
                :show-all-levels="true"
                style="width: 100%"
                placeholder="请选择创建部门"
              />
            </el-form-item>

          </el-col>

          <el-col :span="4" style="height: 48px">
            <el-form-item label="合作方" prop="contractName">
              <el-input
                v-model="queryParams.partnerNames"
                placeholder="请输入合作方"
                maxlength="40"
              />
            </el-form-item>
          </el-col>
          <el-col :span="4" style="height: 48px">
            <el-form-item label="项目名" prop="projectName">
              <el-input
                v-model="queryParams.projectName"
                placeholder="请输入项目名"
                maxlength="40"
              />
            </el-form-item>
          </el-col>
          <el-col :span="4" style="height: 48px">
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
      <div class="Jcommon-layout-main Jflex-main" style="min-height:500px">
        <JTable
          ref="table"
          v-loading="loading"
          :has-c="false"
          :has-n-o="false"
          :data="arrList"
        >
          <el-table-column
            label="合同编号"
            align="center"
            prop="contractCode"
          />
          <el-table-column
            label="合同名称"
            align="center"
            prop="contractName"
          />
          <el-table-column
            label="合同类型"
            align="center"
            prop="contractTypeName"
          />
          <el-table-column
            label="合同负责人"
            align="center"
            prop="contractChargeName"
          />
          <el-table-column
            label="创建日期"
            align="center"
            prop="createTime"
          />
          <el-table-column
            label="我方签约主体"
            align="center"
            prop="subjectNames"
          />
          <el-table-column
            label="合作方"
            align="center"
            prop="partnerNames"
          />
          <el-table-column
            label="合作方联系人"
            align="center"
            prop="partnerLinkName"
          />
          <el-table-column
            label="合同总金额"
            align="center"
            prop="amount"
          />
          <el-table-column
            label="已付款金额"
            align="center"
            prop="realAmount"
          />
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

  </div>
</template>

<script>
import { getContractType } from '@/api/conf/contractType'
import { getContractOutBot } from '@/api/report'
import { getTreeSelectDept } from '@/api/report/index'
// import audit from "./audit.vue";
export default {
  // components: { audit },
  data() {
    return {
      arrList: [],
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 合同类型
      contractTypeOptions: [],
      deptPersonOptions: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        contractName: undefined,
        contractCode: undefined,
        contractType: undefined,
        drafterDepartId: undefined,
        partnerNames: undefined,
        contractTypeArray: [],
        drafterDepartArray: [],
        projectName: undefined
      }
    }
  },
  created() {
    this.getList()
    this.getTreeselect()
    this.getContractType()
  },
  methods: {
    /** 查询部门下拉树结构 */
    getTreeselect() {
      getTreeSelectDept({onlyDept:'true'}).then((response) => {
        this.deptPersonOptions = response.data
      })
    },
    /** 查询合同生效管理列表 */
    getList() {
      this.loading = true
      this.queryParams.contractType = [...this.queryParams.contractTypeArray].pop()
      this.queryParams.drafterDepartId = [...this.queryParams.drafterDepartArray].pop()
      getContractOutBot(this.queryParams).then((response) => {
        this.arrList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    /** 查询合同类型 */
    getContractType() {
      getContractType().then((response) => {
        this.contractTypeOptions = response.data
      })
    },

    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.daterangeApplyTime = []
      this.resetForm('queryForm')
      this.queryParams.partnerNames = undefined
      this.handleQuery()
    }

  }
}

</script>
<style lang="scss" scoped>
::v-deep{
  //.el-table {
  //  display: flex;
  //  flex-direction: column;
  //  .el-table__body-wrapper {
  //    order: 1;
  //  }
  //}
  .el-table .el-table__header-wrapper th:has(.hjh), .el-table .el-table__fixed-header-wrapper th:has(.hjh){
    padding: 0!important;
    .cell {
        height: 100%;

      width: 100%;
    }
  }
}

</style>
