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
          <el-col :span="6">
            <el-form-item label="合同类型" prop="contractTypeArray">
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
            min-width="150px"
          />
          <el-table-column
            label="合同编号"
            align="center"
            prop="contractCode"
            min-width="120px"
          />
          <el-table-column
            label="合同类型"
            align="center"
            prop="contractTypeName"
          />
          <el-table-column
            label="我方主体"
            align="center"
            prop="subjectNames"
            min-width="180px"
          />
          <el-table-column
            label="合作方"
            align="center"
            prop="partnerNames"
            min-width="190px"
          />
          <el-table-column
            label="创建时间"
            align="center"
            prop="createTime"
            width="150"
          >
            <template slot-scope="scope">
              <span>{{ parseTime(scope.row.createTime, "{y}-{m}-{d}") }}</span>
            </template>
          </el-table-column>
          <el-table-column
            label="合同状态"
            align="center"
            prop="contractStatus"
          >
            <template slot-scope="scope">
              {{ scope.row.contractStampStatus }}
              <el-tag
                v-if="
                  scope.row.contractStatus == '3' &&
                    scope.row.contractApproveStatus == '1'
                "
                type="primary"
              >
                审批中
              </el-tag>
              <el-tag
                v-if="
                  scope.row.contractStatus == '3' &&
                    scope.row.contractApproveStatus == '3'
                "
                type="danger"
              >
                审批不通过
              </el-tag>
              <el-tag
                v-if="
                  scope.row.contractStatus == '3' &&
                    scope.row.contractApproveStatus == '2'
                "
                type="success"
              >
                审批通过
              </el-tag>
              <el-tag
                v-if="
                  scope.row.contractStatus == '4' &&
                    scope.row.contractStampedStatus == '1'
                "
                type="primary"
              >
                盖章中
              </el-tag>
              <el-tag
                v-if="
                  scope.row.contractStatus == '4' &&
                    scope.row.contractStampedStatus == '2'
                "
                type="success"
              >
                已盖章
              </el-tag>
              <el-tag
                v-if="
                  scope.row.contractStatus == '4' &&
                    scope.row.contractStampedStatus == '3'
                "
                type="danger"
              >
                拒绝盖章
              </el-tag>
              <el-tag
                v-if="
                  scope.row.contractStatus == '5' &&
                    scope.row.contractReviewStatus == '4'
                "
                type="primary"
              >
                待复核
              </el-tag>
              <el-tag
                v-if="
                  scope.row.contractStatus == '5' &&
                    scope.row.contractReviewStatus == '5'
                "
                type="danger"
              >
                复核失败
              </el-tag>
              <el-tag
                v-if="
                  scope.row.contractStatus == '6' &&
                    scope.row.fulfilStatus == '1'
                "
                type="primary"
              >未生效</el-tag>
              <el-tag
                v-if="
                  scope.row.contractStatus == '6' &&
                    scope.row.fulfilStatus == '2'
                "
                type="primary"
              >已生效</el-tag>
              <el-tag
                v-if="
                  scope.row.contractStatus == '6' &&
                    scope.row.fulfilStatus == '3'
                "
                type="primary"
              >已截止</el-tag>
              <el-tag
                v-if="
                  scope.row.contractStatus == '6' &&
                    scope.row.fulfilStatus == '4'
                "
                type="primary"
              >变更中</el-tag>
              <el-tag
                v-if="scope.row.contractStatus == '7'"
                type="primary"
              >中止</el-tag>
              <el-tag
                v-if="scope.row.contractStatus == '8'"
                type="primary"
              >已结束</el-tag>
            </template>
          </el-table-column>
          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
            fixed="right"
            width="120"
          >
            <template slot-scope="scope">
              <el-button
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
    </div>
    <contractInfo-dialog ref="triggerContractDialog" />
  </div>
</template>

<script>
import { getContractType } from '@/api/conf/contractType'
import { listContract } from '@/api/contract/iCreatedContract'
import contractInfoDialog from '@/views/components/BizDialog/ContractInfoDialog/index.vue'
export default {
  name: 'ContractDraft',
  dicts: ['CONTRACT_REVIEW_STATUS', 'SEAL_TYPE'],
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
      listContract(this.queryParams).then((response) => {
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
      this.queryParams.contractType = undefined
      this.queryParams.contractTypeArray = undefined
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
