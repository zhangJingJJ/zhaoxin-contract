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
      >
        <el-col :span="6">
          <el-form-item label="合同名称" prop="contractName">
            <el-input
              v-model="queryParams.contractName"
              placeholder="请输入合同名称"
              clearable
              @keyup.enter.native="handleQuery"
            />
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item
            label="上传双章时间"
            label-width="160"
            prop="uploadSealTimeRange"
          >
            <el-date-picker
              v-model="queryParams.uploadSealTimeRange"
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
      <div class="Jcommon-head" />

      <JTable
        v-loading="loading"
        :has-c="false"
        :has-no="true"
        :data="reviewList"
        @selection-change="handleSelectionChange"
      >
        <el-table-column v-if="false" label="主键" align="center" prop="id" />
        <el-table-column label="合同名称" align="center" prop="contractName" />
        <el-table-column label="合同编号" align="center" prop="contractCode" />
        <el-table-column
          label="合同类型"
          align="center"
          prop="contractTypeName"
        />
        <el-table-column
          label="申请人"
          align="center"
          prop="reviewApplicantName"
        />
        <el-table-column
          label="合同负责人"
          align="center"
          prop="contractChargeName"
        />
        <el-table-column
          label="上传双章时间"
          align="center"
          prop="uploadSealTime"
          width="180"
        >
          <template slot-scope="scope">
            <span>{{ parseTime(scope.row.uploadSealTime) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="变更状态" align="center" prop="changeType">
          <template slot-scope="scope">
            <dict-tag
              :options="dict.type.CONTRACT_CHANGE_TYPE"
              :value="scope.row.changeType"
            />
          </template>
        </el-table-column>
        <el-table-column
          label="复核状态"
          align="center"
          prop="reviewSignStatus"
        >
          <template slot-scope="scope">
            <dict-tag
              :options="dict.type.CONTRACT_REAUDIT_STATUS"
              :value="scope.row.reviewSignStatus"
            />
          </template>
        </el-table-column>
        <el-table-column
          label="操作"
          align="center"
          class-name="small-padding fixed-width"
          width="160px"
        >
          <template slot-scope="scope">
            <template v-if="scope.row.applyType == '0'">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-search"
                @click="showContract(scope.row)"
              >查看合同</el-button>
            </template>
            <template v-if="scope.row.applyType == '1'">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-search"
                @click="showChange(scope.row)"
              >查看变更单</el-button>
            </template>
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
    <detail-form
      v-if="showDetailForm"
      ref="detailForm"
      @close="showDetailForm = false"
    />
  </div>
</template>

<script>
import { listReview } from '@/api/contract/contractIParticipateIn'
import contractInfoDialog from '@/views/components/BizDialog/ContractInfoDialog/index.vue'
import detailForm from '@/views/contract/changeForm/detail.vue'
export default {
  components: { contractInfoDialog, detailForm },
  dicts: ['CONTRACT_CHANGE_TYPE', 'CONTRACT_REAUDIT_STATUS'],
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
      showDetailForm: false,
      // 总条数
      total: 0,
      // 合同复核表格数据
      reviewList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 弹出层所在的id
      openId: undefined,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        contractName: undefined,
        contractCode: undefined,
        uploadSealTimeRange: undefined
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        contractChargeId: [
          { required: true, message: '合同负责人id不能为空', trigger: 'blur' }
        ]
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    showContract(row) {
      this.$refs.triggerContractDialog.show(row.contractDraftId)
    },
    showChange(row) {
      this.showDetailForm = true
      this.$nextTick(() => {
        this.$refs.detailForm.init(row.contractDraftId, row.changeId)
      })
    },

    /** 查询合同复核列表 */
    getList() {
      this.loading = true
      listReview(this.queryParams).then((response) => {
        this.reviewList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    // 表单重置
    reset() {
      this.form = {
        id: undefined,
        contractDraftId: undefined,
        applyReviewTime: undefined,
        applyType: undefined,
        takeEffectStatus: '0',
        reviewApplicant: undefined,
        reviewSignStatus: '0',
        uploadSealTime: undefined,
        reviewerId: undefined,
        reviewTime: undefined,
        contractEffectiveTime: undefined,
        contractEndTime: undefined,
        fileGroupsId: undefined,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        delFlag: undefined,
        remarks: undefined,
        tenantId: undefined
      }
      this.reviewForm = {}
      this.contractChargeForm = {
        contractChargeId: undefined
      }
      this.resetForm('form')
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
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
