<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <div class="Jcommon-layout-main Jflex-main">
        <JTable
          v-loading="loading"
          :has-c="false"
          :has-no="true"
          :data="sealList"
          @selection-change="handleSelectionChange"
        >
          <el-table-column v-if="false" label="主键" align="center" prop="id" />
          <el-table-column
            label="合同名称"
            align="center"
            prop="contractName"
            min-width="180"
          />
          <el-table-column
            label="合同编号"
            align="center"
            prop="contractCode"
          />
          <el-table-column
            label="变更单编号"
            align="center"
            prop="changeCode"
          />
          <el-table-column label="变更类型" align="center" prop="changeType">
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.CONTRACT_CHANGE_TYPE"
                :value="scope.row.changeType"
              />
            </template>
          </el-table-column>
          <el-table-column
            label="申请人"
            align="center"
            prop="sealApplicantName"
          />
          <el-table-column
            label="审批通过时间"
            align="center"
            prop="contractApprovePassTime"
            width="180px"
          >
            <template slot-scope="scope">
              <span>{{
                parseTime(
                  scope.row.contractApprovePassTime,
                  "{y}-{m}-{d} {h}:{i}:{s}"
                )
              }}</span>
            </template>
          </el-table-column>
          <el-table-column
            label="发起时间"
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
            label="操作"
            align="center"
            fixed="right"
            class-name="small-padding fixed-width"
            width="60px"
          >
            <template slot-scope="scope">
              <el-dropdown>
                <span class="el-dropdown-link">
                  操作<i class="el-icon-arrow-down el-icon--right" />
                </span>
                <el-dropdown-menu slot="dropdown">
                  <el-dropdown-item v-hasPermi="['contract:seal:edit']">
                    <el-button
                      v-hasPermi="['contract:seal:edit']"
                      size="mini"
                      type="text"
                      icon="el-icon-search"
                      @click="showChange(scope.row)"
                    >查看变更单</el-button>
                  </el-dropdown-item>
                  <el-dropdown-item v-hasPermi="['contract:seal:edit']">
                    <el-button
                      v-hasPermi="['contract:seal:edit']"
                      size="mini"
                      type="text"
                      icon="el-icon-reading"
                      @click="compare(scope.row)"
                    >文本比对</el-button>
                  </el-dropdown-item>
                  <el-dropdown-item v-hasPermi="['contract:seal:edit']">
                    <el-button
                      v-hasPermi="['contract:seal:edit']"
                      size="mini"
                      type="text"
                      icon="el-icon-edit"
                      @click="handleSeal(scope.row)"
                    >用印登记</el-button>
                  </el-dropdown-item>
                  <el-dropdown-item v-hasPermi="['contract:seal:edit']">
                    <el-button
                      v-hasPermi="['contract:seal:edit']"
                      size="mini"
                      type="text"
                      icon="el-icon-download"
                      @click="handleDownload(scope.row)"
                    >下载文档</el-button>
                  </el-dropdown-item>
                </el-dropdown-menu>
              </el-dropdown>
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
    <doc-dialog ref="triggerDocDialog" />
    <detail-form
      v-if="showDetailForm"
      ref="detailForm"
      @close="showDetailForm = false"
    />
    <compareDialog ref="compareDialog" />
    <sealSubmit ref="sealSubmit" @refresh="getList()" />
  </div>
</template>

<script>
import {
  changeList
} from '@/api/contract/seal'
import contractInfoDialog from '@/views/components/BizDialog/ContractInfoDialog/index.vue'
import docDialog from '@/views/components/BizDialog/DocDialog/index.vue'
import detailForm from '@/views/contract/changeForm/detail.vue'
import compareDialog from '@/views/compare/compareDialog.vue'
import sealSubmit from '@/views/contract/seal/sealSubmit.vue'
export default {
  dicts: [ 'CONTRACT_CHANGE_TYPE'],
  components: { contractInfoDialog, docDialog, detailForm, compareDialog, sealSubmit },
  data() {
    return {
      // 用印登记弹出层
      sealOpen: false,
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
      // 用印管理表格数据
      sealList: [],
      sealDetailed: [],
      sealDetailedOther: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        sealApplicant: undefined,
        createTime: undefined
      },
      openId: undefined,
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      }
    }
  },
  created() {
    this.getList()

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
    showChange(row) {
      this.showDetailForm = true
      this.$nextTick(() => {
        this.$refs.detailForm.init(row.contractDraftId, row.auditId)
      })
    },
    /** 查询用印管理列表 */
    getList() {
      this.loading = true
      changeList(this.queryParams).then((response) => {
        this.sealList = response.rows
        this.total = response.total
        this.$emit('setCount', this.total)
        this.loading = false
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.form = {
        id: undefined,
        contractDraftId: undefined,
        applySealTime: undefined,
        applyType: undefined,
        takeEffectStatus: '0',
        sealApplicant: undefined,
        sealStampedIds: undefined,
        sealSignStatus: '0',
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        delFlag: undefined,
        remarks: undefined,
        tenantId: undefined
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
    },
    handleSeal(row) {
      this.$refs.sealSubmit.init(row)
    },
    compare(row) {
      if (row.applyType == '0') {
        this.$refs.compareDialog.show(row.contractDraftId, 'audit')
      }
      if (row.applyType == '1') {
        this.$refs.compareDialog.show(row.auditId, 'change')
      }
    },
    handleDownload(row) {
      if (row.applyType == '0') {
        this.$refs.triggerDocDialog.show(row.contractDraftId, row.contractName)
      }
      if (row.applyType == '1') {
        this.$refs.triggerDocDialog.changeFileShow(
          row.auditId,
          row.contractName
        )
      }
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
