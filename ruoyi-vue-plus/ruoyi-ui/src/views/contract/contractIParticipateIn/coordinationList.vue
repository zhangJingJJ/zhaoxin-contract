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
        <el-col :span="6">
          <el-form-item label="合同名称" prop="contractName">
            <el-input
              v-model="queryParams.contractName"
              placeholder="请输入合同名称"
              maxlength="40"
              clearable
              @keyup.enter.native="handleQuery"
            />
          </el-form-item>
        </el-col>
        <!-- <el-col :span="6">
          <el-form-item label="邀请时间" prop="inviteTimeRange">
            <el-date-picker
              v-model="queryParams.inviteTimeRange"
              type="daterange"
              range-separator="至"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
              value-format="timestamp"
            >
            </el-date-picker>
          </el-form-item>
        </el-col> -->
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
        <el-table-column
          label="申请人"
          align="center"
          prop="createUserName"
        />

        <el-table-column label="邀请时间" align="center">
          <template slot-scope="scope">
            {{ parseTime(scope.row.createTime, "{y}-{m}-{d}") }}
          </template>
        </el-table-column>
        <el-table-column
          label="协同人"
          align="center"
          show-overflow-tooltip
          prop="contractCollaboratorsName"
        />
        <el-table-column
          label="合同状态"
          align="center"
          prop="contractStatus"
        >
          <template slot-scope="scope">
            <dict-tag
              :options="dict.type.CONTRACT_STATUS"
              :value="scope.row.contractStatus"
            />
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
import { contractCollabList } from '../../../api/WordEditor'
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
        contractName: undefined,
        contractType: undefined,
        contractCollaborators: undefined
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
      this.$refs.triggerContractDialog.show(row.contractId)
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
      contractCollabList({ ...this.queryParams, type: 1 }).then((response) => {
        this.contractList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    // 表单重置
    reset() {
      this.form = {
        id: undefined,
        contractName: undefined,
        contractType: undefined,
        projectId: undefined
      }
      this.resetForm('form')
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
