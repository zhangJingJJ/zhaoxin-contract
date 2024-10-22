<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row v-show="showSearch" class="Jcommon-search-box" :gutter="16">
        <el-form
          ref="queryForm"
          :model="queryParams"
          size="small"
          :inline="true"

          label-width="68px"
        >
          <el-col :span="4" style="height:47px;">
            <el-form-item label="标的类型" prop="goodsType">
              <el-select v-model="queryParams.goodsType" placeholder="请选择...">
                <el-option
                  v-for="dict in dict.type.RENT_GOODS_TYPE"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6" style="height:47px;">
            <el-form-item label="租赁单位" prop="rentCompany">
              <el-input
                v-model="queryParams.rentCompany"
                placeholder="请输入租赁单位"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6" style="height:47px;">
            <el-form-item label="租赁地址" prop="rentAddress">
              <el-input
                v-model="queryParams.rentAddress"
                placeholder="请输入租赁地址"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <!--          <el-col :span="4" style="height:47px;">-->
          <!--            <el-form-item label="合同期限" prop="contractName">-->
          <!--             <div style="display: flex;align-items: center;">-->
          <!--               <el-input-->
          <!--                 v-model="queryParams.contractName"-->
          <!--                 placeholder="请输入数字"-->
          <!--                 clearable-->
          <!--                 @keyup.enter.native="handleQuery"-->
          <!--               />-->
          <!--               <span style="margin-left: 10px">年</span>-->
          <!--             </div>-->
          <!--            </el-form-item>-->
          <!--          </el-col>-->

          <el-col :span="4" style="height:47px;">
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
        <div class="Jcommon-head">
          <el-row :gutter="10" class="mb8" style="width: 100%">
            <el-col :span="1.5">
              <!--              <el-button-->
              <!--                type="primary"-->
              <!--                plain-->
              <!--                icon="el-icon-download"-->
              <!--                size="mini"-->
              <!--                @click="handleExport"-->
              <!--                >导出</el-button-->
              <!--              >-->
            </el-col>
            <right-toolbar
              :show-search.sync="showSearch"
              @queryTable="getList"
            />
          </el-row>
        </div>

        <JTable
          v-loading="loading"
          :has-c="false"
          :has-n-o="false"
          :data="contractDraftList"
        >
          <el-table-column
            label="租赁地址"
            prop="rentAddress"
            fixed
            show-overflow-tooltip
            width="250"
          />

          <el-table-column
            label="租赁单位"
            prop="rentCompany"
            show-overflow-tooltip

            width="250"
          />
          <el-table-column
            label="标的类型"
            align="center"
            prop="goodsType"
          >
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.RENT_GOODS_TYPE"
                :value="scope.row.goodsType"
              />
            </template>
          </el-table-column>
          <el-table-column
            label="面积"
            align="center"
            prop="area"
          />
          <el-table-column
            label="租赁单价"
            align="center"
            prop="price"
          />

          <el-table-column
            label="月租金"
            align="center"
            prop="monthPrice"
          />

          <el-table-column
            label="租金涨幅"
            align="center"
            prop="rentUp"
          />

          <el-table-column
            label="合同期限"
            align="center"
            prop="range"
          />

          <el-table-column
            label="备注"
            header-align="center"
            prop="remark"
            width="250"
            show-overflow-tooltip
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
    <ContractInfo ref="ContractInfo" />
    <contractInfo-dialog ref="triggerContractDialog" />
  </div>
</template>

<script>
import { listBook } from '@/api/contract/book'
import { getContractType } from '@/api/conf/contractType'
import contractInfoDialog from '@/views/components/BizDialog/ContractInfoDialog/index.vue'
import { GetRentGoods } from '@/api/report'
export default {
  components: { contractInfoDialog },
  dicts: ['RENT_GOODS_TYPE'],
  data() {
    return {
      // 按钮loading
      buttonLoading: false,
      // 合同类型
      contractTypeOptions: [],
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
      contractDraftList: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        rentAddress: undefined,
        rentCompany: undefined,
        goodsType: undefined
      }
    }
  },
  created() {
    this.getList()
    this.getContractType()
  },
  methods: {
    /** 查询合同草拟列表 */
    getList() {
      this.loading = true
      GetRentGoods(this.queryParams).then((response) => {
        this.contractDraftList = response.rows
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
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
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
    /** 导出按钮操作 */
    handleExport() {
      this.download(
        'contract/contractBook/export',
        {
          ...this.queryParams
        },
        `合同报表_${new Date().getTime()}.xlsx`
      )
    },
    /** 查看合同明细 */
    handleContractView(row) {
      this.$refs.ContractInfo.open({ contractId: row.id, contractName: row.contractName, contractCode: row.contractCode })
    }
  }
}
</script>
