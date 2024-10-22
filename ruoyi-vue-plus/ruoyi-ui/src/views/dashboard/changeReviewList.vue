<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <div class="Jcommon-layout-main Jflex-main">
        <JTable
          v-loading="loading"
          :has-c="false"
          :has-no="true"
          :data="reviewList"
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
            min-width="180"
          />
          <el-table-column label="合作方" align="center" prop="partnerNames" min-width="180" />
          <el-table-column label="变更单号" align="center" prop="changeCode" />
          <el-table-column label="变更类型" align="center" prop="changeType">
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.CONTRACT_CHANGE_TYPE"
                :value="scope.row.changeType"
              />
            </template>
          </el-table-column>
          <el-table-column
            label="上传双章时间"
            align="center"
            prop="uploadSealTime"
            width="180"
          >
            <template slot-scope="scope">
              <span>{{
                parseTime(scope.row.uploadSealTime, "{y}-{m}-{d}")
              }}</span>
            </template>
          </el-table-column>
          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
            width="60px"
            fixed="right"
          >
            <template slot-scope="scope">
              <el-dropdown>
                <span class="el-dropdown-link">
                  操作<i class="el-icon-arrow-down el-icon--right" />
                </span>
                <el-dropdown-menu slot="dropdown">
                  <el-dropdown-item v-hasPermi="['contract:review:edit']">
                    <el-button
                      v-hasPermi="['contract:review:edit']"
                      size="mini"
                      type="text"
                      icon="el-icon-search"
                      @click="showChange(scope.row)"
                    >查看变更单</el-button>
                  </el-dropdown-item>
                  <el-dropdown-item v-hasPermi="['contract:review:edit']">
                    <el-button
                      v-hasPermi="['contract:review:edit']"
                      size="mini"
                      type="text"
                      icon="el-icon-reading"
                      @click="compare(scope.row)"
                    >文本比对</el-button>
                  </el-dropdown-item>
                  <el-dropdown-item v-hasPermi="['contract:review:edit']">
                    <el-button
                      v-hasPermi="['contract:review:edit']"
                      size="mini"
                      type="text"
                      icon="el-icon-edit"
                      @click="handleReview(scope.row)"
                    >进入复核</el-button>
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
    <!-- 复核弹出框 -->
    <el-dialog
      :title="title"
      :visible.sync="reviewOpen"
      width="800px"
      append-to-body
      :close-on-click-modal="false"
      class="Jdialog Jdialog_center"
    >
      <el-form
        ref="reviewForm"
        :model="reviewForm"
        :rules="rules"
        label-width="100px"
      />
      <div slot="footer" class="dialog-footer">
        <el-button
          :loading="buttonLoading"
          type="primary"
          @click="applyChangeReviewPass"
        >通 过</el-button>
        <el-button @click="applyChangeReviewRefuse">不通过</el-button>
        <el-button @click="cancel">关 闭</el-button>
      </div>
    </el-dialog>
    <!-- 变更负责人 -->
    <el-dialog
      :title="title"
      :visible.sync="contractChargeOpen"
      width="600px"
      append-to-body
      :close-on-click-modal="false"
      class="Jdialog Jdialog_center"
    >
      <el-form
        ref="contractChargeForm"
        :model="contractChargeForm"
        :rules="rules"
        label-width="100px"
      >
        <el-form-item label="合同负责人" prop="contractChargeId">
          <el-cascader
            ref="cascaderItem"
            v-model="contractChargeForm.contractChargeId"
            :options="deptPersonOptions"
            :props="defaultProps"
            :filterable="true"
            :show-all-levels="false"
            placeholder="请选择合同负责人"
            @change="handleChange"
          />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button
          :loading="buttonLoading"
          type="primary"
          @click="submitContractCharge"
        >确 定</el-button>
        <el-button @click="cancelContractCharge">取 消</el-button>
      </div>
    </el-dialog>
    <detail-form
      v-if="showDetailForm"
      ref="detailForm"
      @close="showDetailForm = false"
    />
    <compareDialog ref="compareDialog" />
    <reviewDialog ref="reviewDialog" @refresh="getList()" />
  </div>
</template>

<script>
import {
  lisChangeReview,
  getReview,
  addReview,
  updateReview,
  applyChangeReviewPass,
  deptTreeSelect,
  contractCharge
} from '@/api/contract/review'
import contractInfoDialog from '@/views/components/BizDialog/ContractInfoDialog/index.vue'
import detailForm from '@/views/contract/changeForm/detailDialog.vue'
import compareDialog from '@/views/compare/compareDialog.vue'
import reviewDialog from '@/views/contract/review/review.vue'
export default {
  dicts: ['CONTRACT_CHANGE_TYPE'],
  components: { contractInfoDialog, detailForm, compareDialog, reviewDialog },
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
      // 是否显示复核弹出层
      reviewOpen: false,
      // 变更负责人弹出层
      contractChargeOpen: false,
      // 部门树
      deptPersonOptions: undefined,
      // 弹出层所在的id
      openId: undefined,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        contractName: undefined,
        contractCode: undefined
      },
      defaultProps: {
        value: 'id',
        label: 'name',
        disabled: 'disabled'
      },
      // 表单参数
      form: {},
      reviewForm: {},
      contractChargeForm: {},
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
    /** 查询合同复核列表 */
    getList() {
      this.loading = true
      lisChangeReview(this.queryParams).then((response) => {
        this.reviewList = response.rows
        this.$emit('setCount', response.total)
        this.total = response.total
        this.loading = false
      })
    },
    // 取消按钮
    cancel() {
      this.reviewOpen = false
      this.reset()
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
      this.resetForm('reviewForm')
      this.resetForm('contractChargeForm')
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
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true
      this.reset()
      const id = row.id || this.ids
      getReview(id).then((response) => {
        this.loading = false
        this.form = response.data
        this.open = true
        this.title = '修改合同复核'
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs['form'].validate((valid) => {
        if (valid) {
          this.buttonLoading = true
          if (this.form.id != null) {
            updateReview(this.form)
              .then((response) => {
                this.$modal.msgSuccess('修改成功')
                this.open = false
                this.getList()
              })
              .finally(() => {
                this.buttonLoading = false
              })
          } else {
            addReview(this.form)
              .then((response) => {
                this.$modal.msgSuccess('新增成功')
                this.open = false
                this.getList()
              })
              .finally(() => {
                this.buttonLoading = false
              })
          }
        }
      })
    },
    handleReview(row) {
      this.$refs.reviewDialog.show(row, 'change')
    },
    applyChangeReviewPass() {
      applyChangeReviewPass({ id: this.openId }).then((response) => {
        this.$modal.msgSuccess('复核通过')
        this.reviewOpen = false
        this.openId = undefined
        this.getList()
      })
    },
    applyChangeReviewRefuse() {
      applyChangeReviewRefuse({ id: this.openId }).then((response) => {
        this.$modal.msgSuccess('复核不通过')
        this.reviewOpen = false
        this.openId = undefined
        this.getList()
      })
    },
    /** 查询部门下拉树结构 */
    getTreeselect() {
      deptTreeSelect().then((response) => {
        this.deptPersonOptions = response.data
      })
    },
    handleChange(value) {
      const userId = value[value.length - 1]
      this.contractChargeForm.contractChargeId = userId
    },
    changeContractCharge(row) {
      this.reset()
      this.getTreeselect()
      this.contractChargeOpen = true
      this.openId = row.id
      this.title = '变更合同负责人'
    },
    // 变更合同负责人
    submitContractCharge() {
      this.$refs['contractChargeForm'].validate((valid) => {
        if (valid) {
          this.buttonLoading = true
          this.contractChargeForm.id = this.openId
          contractCharge(this.contractChargeForm)
            .then((response) => {
              this.$modal.msgSuccess('变更负责人成功')
              this.contractChargeOpen = false
              this.getList()
            })
            .finally(() => {
              this.buttonLoading = false
            })
        }
      })
    },
    cancelContractCharge() {
      this.contractChargeOpen = false
      this.openId = undefined
    },
    compare(row) {
      if (row.applyType == '0') {
        this.$refs.compareDialog.show(
          row.contractDraftId,
          'audit',
          row.fileJson
        )
      }
      if (row.applyType == '1') {
        this.$refs.compareDialog.show(row.auditId, 'change', row.fileJson)
      }
    }
  }
}
</script>
