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

          <el-col :span="6" style="height: 48px">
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
          <el-col :span="6" style="height: 48px">
            <el-form-item label="创建部门" prop="drafterDepartArray">
              <ComSelectDept ref="ComSelectDept" v-model="queryParams.drafterDepartArray" />

            </el-form-item>
          </el-col>

          <el-col :span="6" style="height: 48px">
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

          :data="arrList"
          @selection-change="handleSelectionChange"
        >
          <el-table-column v-if="false" label="主键" align="center" prop="id" />
          <el-table-column
            label="合同类型"
            align="center"
            prop="contractTypeName"
          />
          <el-table-column align="center" label="本年度情况">
            <el-table-column
              prop="amount"
              align="center"
              label="合同金额"
              width="120"
            />
            <!-- <el-table-column
              prop="billAmount"
              label="收票金额"
              align="center"
              width="120">
            </el-table-column> -->
            <el-table-column
              prop="realAmount"
              label="付款金额"
              align="center"
              width="120"
            />
          </el-table-column>
          <el-table-column
            label="合同数量"
            prop="total"
            align="center"
            width="100"
          />
          <el-table-column align="center" label="同期完成情况">
            <el-table-column
              prop="oldAmount"
              label="合同金额"
              align="center"
              width="120"
            />
            <!-- <el-table-column
              prop="oldBillAmount"
              label="收票金额"
              align="center"
              width="120">
            </el-table-column> -->
            <el-table-column
              prop="oldRealAmount"
              label="付款金额"
              align="center"
              width="120"
            />
          </el-table-column>
          <el-table-column
            prop="addAmount"
            align="center"
            label="合同金额同比增量"
          />
          <el-table-column
            prop="addRate"
            align="center"
            label="合同金额同比增幅"
          >
            <template slot-scope="scope">
              {{ scope.row.addRate == 0 ?'-':scope.row.addRate }}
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
  </div>
</template>

<script>
import { getContractType } from '@/api/conf/contractType'
import { getContractIncome, getContractPayment } from '@/api/report'
import ComSelectDept from '../ComSelectDept/ComSelectDept.vue'
export default {
  components: { ComSelectDept },
  data() {
    return {
      arrList: [],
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
      // 合同生效管理表格数据
      fulfilApplyList: [],
      // 合同类型
      contractTypeOptions: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        drafterDepartArray: [],
        contractTypeArray: [],
        contractType: undefined,
        drafterDepartId: undefined
      }
    }
  },
  created() {
    this.getList()
    this.getContractType()
  },
  methods: {
    /** 查询合同生效管理列表 */
    getList() {
      this.loading = true
      getContractPayment(this.queryParams).then(({ data }) => {
        this.arrList = data
        this.total = 0
        this.loading = false
      })
    },
    /** 查询合同类型 */
    getContractType() {
      getContractType().then((response) => {
        this.contractTypeOptions = response.data
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.queryParams.drafterDepartId = this.$refs.ComSelectDept.getValue(true)
      if (this.queryParams.contractTypeArray && this.queryParams.contractTypeArray.length) {
        this.queryParams.contractType = this.queryParams.contractTypeArray[this.queryParams.contractTypeArray.length - 1]
      }  else {
        this.queryParams.contractType = undefined
      }
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm('queryForm')
      this.$nextTick(() => this.handleQuery())
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map((item) => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
  }
}
</script>
