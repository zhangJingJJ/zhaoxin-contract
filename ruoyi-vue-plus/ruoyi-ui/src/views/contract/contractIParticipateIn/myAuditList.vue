<template>
  <div class="Jcommon-layout-center">
    <el-row class="Jcommon-search-box" :gutter="16">
      <el-form
        v-show="showSearch"
        ref="queryForm"
        :model="queryParams"
        size="small"
        :inline="true"
        label-width="68px"
        @submit.native.prevent
      >
       <el-col :span="6" style="height: 48px">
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
        <el-col :span="6" style="height: 48px">
          <el-form-item label="合同名称" prop="contractName">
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
          <el-form-item label="合同类型" prop="contractType">
            <el-cascader
              v-model="queryParams.contractTypeArray"
              :options="contractTypeOptions"
              :props="{
                children: 'children',
                value: 'id',
                label: 'name',
                checkStrictly: false,
              }"
              placeholder="请选择合同类型"
              @change="handleQuery"
            />
          </el-form-item>
        </el-col>
        <el-col :span="6" style="height: 48px">
          <el-form-item label="合作方" prop="partnerNames">
            <el-input
              v-model="queryParams.partnerNames"
              placeholder="请输入合作方名"
              maxlength="40"
              @keyup.enter.native="handleQuery"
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
      <JTable
        v-loading="loading"
        :has-c="false"
        :has-n-o="true"
        :data="contractList"
        @selection-change="handleSelectionChange"
      >
        <el-table-column v-if="false" label="主键" align="center" prop="id" />
        <el-table-column
          label="合同名称"
          align="center"
          prop="contractName"
        />
        <el-table-column
          label="合同编号"
          align="center"
          prop="contractCode"
        >
           <template slot-scope="scope">
              <span v-if="!scope.row.contractCode" style="color:#ccc">合同审批通过后生成</span>
              <span v-if="scope.row.contractCode">{{ scope.row.contractCode }}</span>
            </template>
        </el-table-column>
        <el-table-column label="合作方" align="center" prop="partnerNames" />
        <el-table-column
          label="合同类型"
          align="center"
          prop="contractTypeName"
        />
        <el-table-column label="合同状态" align="center" prop="contractStatus">
          <template slot-scope="scope">
            <el-tag
              type="primary"
            >
              {{scope.row.statusDetailShow}}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column
          label="操作"
          align="center"
          class-name="small-padding fixed-width"
          width="160"
        >
          <template slot-scope="scope">
            <el-button
              v-if="scope.row.contractStatus != 0"
              size="mini"
              type="text"
              icon="el-icon-search"
              @click="showContract(scope.row)"
            >查看合同</el-button>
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
  </div>
</template>

<script>
import { getContractType } from '@/api/conf/contractType'
import contractInfoDialog from '@/views/components/BizDialog/ContractInfoDialog/index.vue'
import request from '@/utils/request'
export default {
  dicts: ['CONTRACT_REVIEW_STATUS', 'SEAL_TYPE', 'CONTRACT_STATUS'],
  components: { contractInfoDialog },
  data() {
    return {
      // 部门树
      deptPersonOptions: undefined,
      contractCollaboratorsArray: [],
      // 合同类型
      contractTypeOptions: [],
      // 文件类型
      fileType: ['doc', 'docx'],
      contractType: [],
      // 按钮loading
      buttonLoading: false,
      selectedFiles: [],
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
      contractList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 是否显示弹出层
      sealOpen: false,
      sealContractOpen: false,
      openId: undefined,
      sealList: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        contractCode: undefined,
        contractName: undefined,
        contractType: undefined,
        contractCollaborators: undefined,
        partnerNames: undefined,
        drafterName: undefined
      },
      sealContractForm: {}
    }
  },
  created() {
    this.getList()
    this.getContractType()
  },
  methods: {
    showContract(row) {
      this.$refs.triggerContractDialog.show(row.id)
    },
    /** 查询合同类型 */
    getContractType() {
      getContractType().then((response) => {
        this.contractTypeOptions = response.data
      })
    },
    /** 查询合同草拟列表 */
    getList() {
      this.loading = true
      request({
        url: '/activiti/process/myAuditContract',
        method: 'get',
        params: this.queryParams
      }).then((response) => {
        this.contractList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    refresh() {
      this.handleQuery()
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.queryParams.contractType = JSON.stringify(
        this.queryParams.contractTypeArray
      )
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm('queryForm')
      this.queryParams.contractTypeArray = undefined
      this.queryParams.contractType = undefined
      this.handleQuery()
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map((item) => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    }
  }
}
</script>
<style lang="scss" scoped>
.form-header-custom {
  display: flex;
  justify-content: space-between;
  align-items: center;
  border-bottom: 1px solid #dcdfe6;
  .form-header-title {
    display: inline-block;
    padding: 10px 0;
    font-size: 16px;
    font-weight: 600;
  }
}
</style>
