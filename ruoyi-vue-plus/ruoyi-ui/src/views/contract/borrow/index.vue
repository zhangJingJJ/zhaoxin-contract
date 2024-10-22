<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form
          v-show="showSearch"
          ref="queryForm"
          :model="queryParams"
          :rules="queryRules"
          size="small"
          :inline="true"
          label-width="80px"
        >
          <el-col :span="6" style="height: 47px">
            <el-form-item label="合同名称" prop="contractName">
              <el-input
                v-model="queryParams.contractName"
                placeholder="请输入合同名称"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6" style="height: 47px">
            <el-form-item label="合同编号" prop="contractCode">
              <el-input
                v-model="queryParams.contractCode"
                placeholder="请输入合同编号"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6" style="height: 47px">
            <el-form-item label="合作方" prop="partnerNames">
              <el-input
                v-model="queryParams.partnerNames"
                placeholder="请输入合同合作方"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6" style="height: 47px">
            <el-form-item label="我方主体" prop="subjectNames">
              <el-input
                v-model="queryParams.subjectNames"
                placeholder="请输入我方主体名"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6" style="height: 47px">
            <el-form-item label="合同类型" prop="contractTypeArray">
              <el-cascader
                v-model="queryParams.contractTypeArray"
                :options="contractTypeOptions"
                collapse-tags
                clearable
                :props="{
                  children: 'children',
                  value: 'id',
                  label: 'name',
                  checkStrictly: false,
                  multiple: true,
                }"
                placeholder="请选择合同类型"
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
        <el-empty v-if="showEmpty" style="margin-top:100px;" description="请先查询您要借阅的合同" />
        <JTable
          v-if="!showEmpty"
          v-loading="loading"
          :has-c="false"
          :has-no="false"
          :data="contractDraftList"
          @selection-change="handleSelectionChange"
        >
          <el-table-column v-if="false" label="主键" align="center" prop="id" />
          <el-table-column
            label="合同名称"
            align="center"
            prop="contractName"
            min-width="130"
          />
          <el-table-column
            label="合同编号"
            align="center"
            prop="contractCode"
            min-width="130"
          />
          <el-table-column label="我方主体" align="center" prop="subjectNames" min-width="130"/>
          <el-table-column label="合作方" align="center" prop="partnerNames" min-width="130"/>
          <el-table-column
            label="合同类型"
            align="center"
            prop="contractTypeName"
            width="180"
          />
          <el-table-column
            label="合同有效期"
            align="center"
            prop="contractTypeName"
            width="180"
          >
            <template slot-scope="scope">
              <span>{{ parseTime(scope.row.effectiveTime, '{y}-{m}-{d}') }}</span>
              <span>至</span>
              <span>{{ parseTime(scope.row.endTime, '{y}-{m}-{d}') }}</span>
            </template>

          </el-table-column>
          <!-- <el-table-column
            label="所属档案"
            align="center"
            prop="archivesName"
            width="180"
          /> -->
          <el-table-column
            label="合同密级"
            align="center"
            prop="archivesClassified"
          >
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.SECRET_LEVEL"
                :value="scope.row.archivesClassified"
              />
            </template>
          </el-table-column>
          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
            width="160"
            fixed="right"
          >
            <template slot-scope="scope">
              <el-button
                v-show="
                  scope.row.hasBorrowP == '0' || scope.row.hasBorrowP == '1'
                "
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleAdd(scope.row)"
              >申请借阅</el-button>
              <!-- <el-button
                size="mini"
                type="text"
                icon="el-icon-lock"
                v-show="scope.row.hasBorrowP=='1'"
                @click="handleCheck(scope.row)"
              >直接借阅</el-button> -->
              <el-button
                v-show="scope.row.hasBorrowP == '2'"
                size="mini"
                type="text"
                icon="el-icon-share"
              >已申请</el-button>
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
    <!-- 申请借阅 -->
    <el-dialog
      title="借阅申请"
      :visible.sync="open"
      width="800px"
      append-to-body
      :close-on-click-modal="false"
      class="Jdialog Jdialog_center applyForm"
    >
      <el-form ref="form" :model="form" :rules="rules">
        <h3>合同信息</h3>
        <div>
          <table style="width: 100%" cellspacing="0">
            <tr>
              <td class="tdLabel" width="15%">合同名称</td>
              <td width="35%">
                <el-form-item>{{
                  form.contractInfo.contractName
                }}</el-form-item>
              </td>
              <td class="tdLabel" width="15%">合同编号</td>
              <td width="35%">{{ form.contractInfo.contractCode }}</td>
            </tr>
            <tr>
              <td class="tdLabel" width="15%">我方签约主体</td>
              <td width="35%">
                <el-form-item>{{
                  form.contractInfo.subjectNames
                }}</el-form-item>
              </td>
              <td class="tdLabel" width="15%">合作方</td>
              <td width="35%">{{ form.contractInfo.partnerNames }}</td>
            </tr>
            <tr>
              <td class="tdLabel" width="15%">所属档案</td>
              <td width="35%">
                <el-form-item>{{
                  form.contractInfo.archivesName
                }}</el-form-item>
              </td>
              <td class="tdLabel" width="15%">合同密级</td>
              <td width="35%">
                <dict-tag
                  :options="dict.type.SECRET_LEVEL"
                  :value="form.contractInfo.archivesClassified"
                />
              </td>
            </tr>
          </table>
        </div>
        <h3>查/借阅人信息</h3>
        <div>
          <table style="width: 100%" cellspacing="0">
            <tr>
              <td class="tdLabel" width="15%">查/借阅人</td>
              <td width="35%">
                <el-form-item>
                  {{ form.borrowerName }}
                </el-form-item>
              </td>
              <td class="tdLabel" width="15%">所属部门</td>
              <td width="35%">
                {{ form.borrowerDepartName }}
              </td>
            </tr>
            <tr>
              <td class="tdLabel" width="15%">查/借阅人电话</td>
              <td width="35%">
                <el-form-item>
                  {{ form.borrowerPhone }}
                </el-form-item>
              </td>
              <td class="tdLabel" width="15%">查/借阅类型</td>
              <td width="35%">
                <el-form-item label="借阅类型" prop="borrowType">
                  <el-select
                    v-model="form.borrowType"
                    placeholder="查/借阅类型"
                    clearable
                    style="width: 100%"
                  >
                    <el-option
                      v-for="dict in dict.type.BORROW_TYPE"
                      :key="dict.value"
                      :label="dict.label"
                      :value="dict.value"
                    />
                  </el-select>
                </el-form-item>
              </td>
            </tr>
            <tr>
              <td class="tdLabel" width="15%">发起查/借阅时间</td>
              <td width="35%">
                {{ parseTime(form.applyTime, "{y}-{m}-{d} {h}:{i}:{s}") }}
              </td>
              <td class="tdLabel" width="15%">预计归还时间</td>
              <td width="35%">
                <el-form-item label="预计归还时间" prop="backPreTime">
                  <el-date-picker
                    v-model="form.backPreTime"
                    type="date"
                    placeholder="选择日期"
                    value-format="timestamp"
                  />
                </el-form-item>
              </td>
            </tr>
            <tr>
              <td class="tdLabel" width="15%">理由</td>
              <td width="85%" colspan="3">
                <el-form-item label="借阅理由" prop="borrowReason">
                  <el-input
                    v-model="form.borrowReason"
                    type="textarea"
                    placeholder="请输入借阅理由"
                    maxlength="200"
                    show-word-limit
                  />
                </el-form-item>
              </td>
            </tr>
          </table>
        </div>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button
          :loading="buttonLoading"
          type="primary"
          @click="submitForm"
        >确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { mapGetters } from 'vuex'
import {
  addBorrow,
  contractList
} from '@/api/contract/borrow'
import { getContractType } from '@/api/conf/contractType'
export default {
  dicts: ['CONTRACT_REVIEW_STATUS', 'SECRET_LEVEL', 'BORROW_TYPE'],
  data() {
    return {
      searchTypes: [
        {
          label: '合同编号',
          value: 'contractCode'
        },
        {
          label: '合同名称',
          value: 'contractName'
        }
      ],
      showEmpty: true,
      contractCollaboratorsArray: [],
      // 合同类型
      contractTypeOptions: [],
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
      contractDraftList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 是否显示协同弹出层
      collaboratorsOpen: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        contractName: undefined,
        contractCode: undefined,
        remarks: undefined,
        partnerNames: undefined,
        subjectNames: undefined,
        contractType: undefined,
        contractTypeArray: undefined,
      },
      // 表单参数
      form: {
        borrowerName: undefined,
        borrowerDepartName: undefined,
        contractInfo: {}
      },
      coordinationForm: {},
      // 表单校验
      rules: {
        borrowReason: [
          { required: true, message: '借阅理由不能为空', trigger: 'blur' }
        ],
        borrowType: [
          { required: true, message: '借阅类型不能为空', trigger: 'blur' }
        ],
        backPreTime: [
          { required: true, message: '预计归还时间不能为空', trigger: 'blur' }
        ]
      },
      queryRules: {

      }
    }
  },
  computed: {
    ...mapGetters(['userInfo'])
  },
  created() {
    this.loading = false
    this.getContractType()
  },
  methods: {
    // 更多操作
    handleCommand(command, row) {
      switch (command) {
        case 'handleCheck':
          this.handleCheck(row)
          break
        case 'handleDownload':
          this.handleDownload(row)
          break
        case 'handleDelete':
          this.handleDelete(row)
          break
        default:
          break
      }
    },
    /** 查询合同类型 */
    getContractType() {
      getContractType().then((response) => {
        this.contractTypeOptions = response.data
      })
    },
    handleChange(value) {
      const pathLabels =
        this.$refs['cascaderItem'].getCheckedNodes()[0].pathLabels
      this.form.contractTypeName = pathLabels[pathLabels.length - 1]
    },
    /** 查询合同列表 */
    getList() {
      this.loading = true
      this.showEmpty = false
      contractList(this.queryParams).then((response) => {
        this.contractDraftList = response.rows
        this.total = response.total
        this.loading = false
        if (this.total == 0) {
          this.$message({
            message: '没有找到符合条件的合同信息',
            type: 'warning'
          })
        }
      }).catch(() => {
        this.loading = false
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    coordinationFormCancel() {
      this.collaboratorsOpen = false
    },
    // 表单重置
    reset() {
      this.form = {
        id: undefined,
        borrowReason: undefined,
        contractInfo: {}
      }
    },
    // 表单重置
    resetCoordinationForm() {
      this.coordinationForm = {
        contractCollaboratorsArray: undefined
      }
      this.resetForm('coordinationForm')
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.$refs['queryForm'].validate((valid) => {
        if (valid) {
          this.queryParams.pageNum = 1
          this.getList()
        }
      })
    },
    /** 重置按钮操作 */
    resetQuery() { 
      this.resetForm('queryForm')
      this.contractDraftList = [];
      this.total = 0;
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map((item) => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd(row) {
      this.reset()
      this.form.borrowerName = this.userInfo.nickName

      this.form.borrowerDepartName = this.userInfo.deptNames.join(';')
      this.form.borrowerPhone = this.userInfo.phonenumber
      this.form.contractInfo = row
      this.form.contractDraftId = row.id
      this.form.applyTime = new Date()
      this.open = true
    },
    handleCheck(row) {
      this.$modal.confirm('请确认是否直接借阅').then(() => {
        this.loading = true
        this.form.status = 1
        this.form.contractDraftId = row.id
        addBorrow(this.form)
          .then((response) => {
            this.$modal.msgSuccess('借阅成功')
            this.getList()
          })
          .finally(() => {
            this.loading = false
          })
      })
    },

    /** 提交按钮 */
    submitForm() {
      this.$refs['form'].validate((valid) => {
        if (valid) {
          this.buttonLoading = true
          this.form.status = 0
          addBorrow(this.form)
            .then((response) => {
              this.$modal.msgSuccess('申请成功')
              //通知刷新待办
              this.$EventBus.$emit("updateTipCount");
              this.open = false
              this.getList()
            })
            .finally(() => {
              this.buttonLoading = false
            })
        }
      })
    }
  }
}
</script>
<style lang="scss" scoped>
h3 {
  background-color: rgba(249, 249, 249, 1);
  color: #409eff;
  font-size: 14px;
  font-weight: 700;
  height: 40px;
  line-height: 40px;
  padding-left: 10px;
}
table {
  border-collapse: collapse;
  td {
    border: 1px solid rgb(153, 153, 153);
    padding: 5px;
  }
}

.applyForm {
  padding: 10px;
  ::v-deep .el-form-item__label {
    display: none;
  }
  ::v-deep .el-form-item:not(.is-error) {
    margin-bottom: 0;
  }
}

.tdContent {
  text-align: center;
  font-size: 12px;
}
</style>
