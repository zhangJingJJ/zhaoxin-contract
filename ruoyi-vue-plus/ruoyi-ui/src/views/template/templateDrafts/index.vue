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
            <el-form-item label="模板名称" prop="templateName">
              <el-input
                v-model="queryParams.templateName"
                placeholder="请输入模板名称"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="模板编号" prop="templateCode">
              <el-input
                v-model="queryParams.templateCode"
                placeholder="请输入模板编号"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item
              label="适用合同类型"
              prop="contractType"
              label-width="160"
            >
              <el-cascader
                v-model="queryParams.contractType"
                popper-class="popper"
                :options="contractTypeDropDownData"
                :props="{
                  children: 'children',
                  label: 'name',
                  value: 'id',
                  checkStrictly: false,
                }"
                clearable
                @change="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col v-if="false" :span="6">
            <el-form-item
              label="关联模板名称"
              prop="linkTemplateName"
              label-width="100"
            >
              <el-input
                v-model="queryParams.linkTemplateName"
                placeholder="请输入关联模板名称"
                @keyup.enter.native="handleQuery"
                clearable
              />
            </el-form-item>
          </el-col>
          <el-col v-if="searchBtnShow" :span="6">
            <el-form-item label="创建人" prop="createBy">
              <el-input
                v-model="queryParams.createBy"
                placeholder="请输入创建人"
                @keyup.enter.native="handleQuery"
                clearable
              />
            </el-form-item>
          </el-col>

          <el-col v-if="false" :span="6">
            <el-form-item
              label="是否为关联模板"
              prop="linkTemplateType"
              label-width="110"
            >
              <el-select
                v-model="queryParams.linkTemplateType"
                placeholder="请选择是否为关联模板"
                @change="handleQuery"
                clearable
              >
                <el-option
                  v-for="dict in dict.type.TEMPLATE_LINKTEMPLATETYPE_ENUMS"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>

          <el-col v-if="searchBtnShow" :span="6">
            <el-form-item label="创建时间" prop="createTime">
              <el-date-picker
                v-model="queryParams.createTime"
                size="small"
                style="width: 100%"
                value-format="yyyy-MM-dd"
                type="daterange"
                range-separator="-"
                start-placeholder="开始日期"
                end-placeholder="结束日期"
                @change="handleQuery"
              />
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item>
              <el-button type="text" size="mini" @click="showAllBtn">
                {{ searchBtnText }}
                <i
                  v-if="!searchBtnShow"
                  class="el-icon-arrow-down el-icon--right"
                />
                <i
                  v-if="searchBtnShow"
                  class="el-icon-arrow-up el-icon--right"
                />
              </el-button>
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
              <el-button
                v-hasPermi="['template:templateDrafts:add']"
                type="primary"
                plain
                icon="el-icon-plus"
                size="mini"
                @click="handleAdd"
              >新增
              </el-button>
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
          :has-n-o="true"
          :data="templateDraftsList"
          @selection-change="handleSelectionChange"
        >
          <el-table-column
            label="模板名称"
            show-overflow-tooltip
            prop="templateName"
          />
          <el-table-column
            label="模板编号"
            align="center"
            prop="templateCode"
            :width="180"
          >
            <template slot-scope="scope">
              <span
                v-if="!scope.row.templateCode"
                style="color: #ccc"
              >自动生成</span>
              <span v-if="scope.row.templateCode">{{
                scope.row.templateCode
              }}</span>
            </template>
          </el-table-column>
          <el-table-column
            label="适用合同类型"
            show-overflow-tooltip
            align="center"
            prop="contractTypeName"
          />

          <!-- <el-table-column label="关联模板" show-overflow-tooltip  align="center" prop="linkTemplateType">
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.TEMPLATE_LINKTEMPLATETYPE_ENUMS"
                :value="scope.row.linkTemplateType"
              />
            </template>
          </el-table-column>
          <el-table-column label="关联模板名称" show-overflow-tooltip align="center" prop="linkTemplateTypeName"/> -->
          <el-table-column label="版本号" align="center" prop="version">
            <template slot-scope="scope"> V {{ scope.row.version }} </template>
          </el-table-column>
          <el-table-column label="状态" align="center" prop="draftStatus">
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.TEMPLATE_DRAFT_STATUS"
                :value="scope.row.draftStatus"
              />
            </template>
          </el-table-column>
          <!-- <el-table-column label="关联模板名称" show-overflow-tooltip align="center" prop="linkTemplateTypeName"/> -->
          <el-table-column
            label="创建人"
            align="center"
            prop="createNickName"
          />
          <el-table-column
            label="创建时间"
            align="center"
            prop="createTime"
            width="170"
          />
          <el-table-column
            label="摘要"
            align="center"
            show-overflow-tooltip
            prop="remarks"
          />
          <el-table-column
            label="操作"
            header-align="center"
            :width="320"
            class-name="small-padding fixed-width"
            align="center"
          >
            <template slot-scope="scope">
              <div v-if="scope.row.draftStatus == '0' || scope.row.draftStatus == '3'">
                <el-button
                  v-hasPermi="['template:templateDrafts:publish']"
                  size="mini"
                  type="text"
                  icon="el-icon-check"
                  @click="handlePublish(scope.row)"
                >发布模板
                </el-button>
                <el-button
                  v-hasPermi="['template:templateDrafts:edit']"
                  size="mini"
                  type="text"
                  
                  icon="el-icon-edit"
                  @click="handleUpdate(scope.row)"
                >编辑模板
                </el-button>

                <el-button
                  v-if="templateMergeEnable == 'true'"
                  icon="el-icon-edit"
                  size="mini"
                  type="text"
                  @click="handleEditor(scope.row)"
                >设计模板</el-button>
                <el-button
                  v-hasPermi="['template:templateDrafts:remove']"
                  size="mini"
                  type="text"
                  icon="el-icon-delete"
                  @click="handleDelete(scope.row)"
                >删除</el-button>
              </div>
              <div v-if="scope.row.draftStatus == '1'">
                <el-button
                  size="mini"
                  type="text"
                  icon="el-icon-back"
                  @click="cancelApply(scope.row)"
                >撤销审批</el-button>
              </div>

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
    <templateDraftsEditDialog ref="templateDraftsEditDialog" />
    <templateDraftsViewDialog ref="templateDraftsViewDialog" />
  </div>
</template>

<script>
import '@riophae/vue-treeselect/dist/vue-treeselect.css'
import { getContractType } from '@/api/conf/contractType'
import {
  listTemplateDrafts,
  publishTemplateDrafts,
  delTemplateDrafts
} from '@/api/template/templateDrafts'
import templateDraftsViewDialog from './TemplateDraftsViewDialog'
import templateDraftsEditDialog from './TemplateDraftsEditDialog'
import { beginAudit } from '@/api/template/templateAudit'
import request from '@/utils/request'

export default {
  dicts: ['TEMPLATE_LINKTEMPLATETYPE_ENUMS', 'TEMPLATE_DRAFT_STATUS'],
  components: { templateDraftsEditDialog, templateDraftsViewDialog },
  data() {
    return {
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
      // 草稿箱表格数据
      templateDraftsList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询条件显示
      searchBtnText: '展开',
      searchBtnShow: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        linkTemplateType: undefined,
        linkTemplateName: undefined,
        createBy: undefined,
        createTime: [],
        templateName: undefined,
        templateCode: undefined,
        contractType: undefined
      },
      /* -----------------------------------custom data------------------------------------------*/
      // 合同类型下拉框数据
      contractTypeDropDownData: []
      /* -----------------------------------custom data------------------------------------------*/
    }
  },
  computed: {
    templateMergeEnable() {
      return this.$store.state.settings.templateMergeEnable
    }
  },
  created() {
    this.getList()
    this.getContractTypeDropDownData()
  },
  methods: {
    // 合同类型下拉框
    getContractTypeDropDownData() {
      getContractType().then((response) => {
        this.contractTypeDropDownData = response.data
      })
    },
    // 查询条件显示隐藏
    showAllBtn() {
      if (this.searchBtnShow) {
        this.searchBtnText = '展开'
        this.searchBtnShow = false
      } else {
        this.searchBtnText = '收起'
        this.searchBtnShow = true
      }
    },
    /** 查询草稿箱列表 */
    getList() {
      this.loading = true

      const realParams = {}
      realParams.pageNum = this.queryParams.pageNum
      realParams.pageSize = this.queryParams.pageSize
      realParams.linkTemplateType = this.queryParams.linkTemplateType
      realParams.linkTemplateName = this.queryParams.linkTemplateName
      realParams.createBy = this.queryParams.createBy
      realParams.templateName = this.queryParams.templateName
      realParams.templateCode = this.queryParams.templateCode
      if (
        this.queryParams.contractType != null &&
        this.queryParams.contractType.length > 0
      ) {
        realParams.contractType =
          this.queryParams.contractType[
            this.queryParams.contractType.length - 1
          ]
      }
      if (
        this.queryParams.createTime != null &&
        this.queryParams.createTime.length > 0
      ) {
        const createTimeArr = this.queryParams.createTime
        realParams.beginCreateTime = createTimeArr['0']
        realParams.endCreateTime = createTimeArr['1']
      }

      listTemplateDrafts(realParams).then((response) => {
        this.templateDraftsList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    cancelApply(row) {
      this.$prompt('', '撤销审批不可恢复', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        inputPlaceholder: '请输入撤回原因（必填）',
        inputType: 'textarea',
        inputErrorMessage: '原因不能为空,且不能超过200字',
        inputValue: '',
        inputValidator: (val) => {
          if (!val) {
            return false
          }
          return !(val.length > 200)
        },
        closeOnClickModal: false
      })
        .then(({ value }) => {
          //console.log(row)
          const data = { instanceId: row.instanceId, comment: value }
          request({
            url: '/activiti/process/cancelApply',
            method: 'post',
            params: data
          })
            .then((response) => {
              this.$modal.msgSuccess('撤销成功')
              this.getList()
            })
            .catch(function() {})
        })
        .catch(() => {})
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
    /*
    发布草稿箱
     */
    handlePublish(row) {
      const id = row.id || this.ids
      publishTemplateDrafts(id).then((response) => {
        this.loading = false
        this.getList()
        this.$modal.msgSuccess('发布成功')
      })
    },
    handleBeginAudit(row) {
      beginAudit(row).then((response) => {
        this.loading = false
        this.getList()
        this.$modal.msgSuccess('发起审批成功')
      })
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.$refs.templateDraftsEditDialog.show(null)
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      const id = row.id
      this.$refs.templateDraftsEditDialog.show(id)
    },
    /** 编辑表单按钮操作 */
    onEditForm(row) {
      const pathInfo = this.$router.resolve({
        path: '/FormEngine/designer',
        query: { id: row.id, mode: 'draft' }
      })
      window.open(pathInfo.href, '_document')
    },
    /** 编辑正文按钮操作 */
    handleEditor(row) {
      const pathInfo = this.$router.resolve({
        path: '/WordEditor/TemplateDesign',
        query: { id: row.id }
      })
      window.open(pathInfo.href, '_document')
    },

    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids
      this.$modal
        .confirm('是否确认删除模板编号为"' + row.templateCode + '"的数据项？')
        .then(() => {
          this.loading = true
          return delTemplateDrafts(ids)
        })
        .then(() => {
          this.loading = false
          this.getList()
          this.$modal.msgSuccess('删除成功')
        })
        .finally(() => {
          this.loading = false
        })
    },
    /** 模板详细 */
    handleShowDetail(row) {
      const id = row.id
      this.$refs.templateDraftsViewDialog.show(id)
    }
  }
}
</script>
