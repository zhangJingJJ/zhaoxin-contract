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
              label-width="88"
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
                @change="handleQuery"
                clearable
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
        <JTable
          v-loading="loading"
          :has-c="false"
          :has-n-o="true"
          :data="templateDraftsList"
          @selection-change="handleSelectionChange"
        >
          <el-table-column
            label="模板名称"
            align="center"
            show-overflow-tooltip
            prop="templateName"
          />
          <el-table-column
            label="模板编号"
            align="center"
            prop="templateCode"
            width="180"
          />
          <el-table-column
            label="适用合同类型"
            align="center"
            show-overflow-tooltip
            prop="contractTypeName"
          />
          <!-- <el-table-column
            label="是否为关联模板"
            align="center"
            prop="linkTemplateType"
          >
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.TEMPLATE_LINKTEMPLATETYPE_ENUMS"
                :value="scope.row.linkTemplateType"
              />
            </template>
          </el-table-column>
          <el-table-column
            label="关联模板名称"
            align="center"
            prop="linkTemplateTypeName"
          /> -->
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
            label="操作"
            header-align="center"
            class-name="small-padding fixed-width"
            width="220"
          >
            <template slot-scope="scope">

              <el-button
                v-hasPermi="['template:templateStop:query']"
                size="mini"
                type="text"
                icon="el-icon-search"
                @click="handleShowDetail(scope.row)"
              >查看模板
              </el-button>
              <el-button
                icon="el-icon-download"
                size="mini"
                type="text"
                @click="showDownload(scope.row)"
              >下载文件</el-button>
              <el-button
                v-hasPermi="['template:templateStop:rePublish']"
                size="mini"
                type="text"
                icon="el-icon-check"
                @click="handleRePublish(scope.row)"
              >重新发布</el-button>
              <!-- <el-button
                size="mini"
                type="text"
                style="margin-left: 0;"
                icon="el-icon-tickets"
                @click="onEditForm(scope.row)"
                v-hasPermi="['system:form:edit']"
              >设计表单</el-button> -->
              <el-button style="margin-left: 0;" icon="el-icon-edit" size="mini" type="text" @click="handleEditor(scope.row)">编辑文本</el-button>

              <el-button
                v-hasPermi="['template:templateStop:edit']"
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
              >重新编辑
              </el-button>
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
    <fileDialog ref="fileDialog" />
  </div>
</template>

<script>
import '@riophae/vue-treeselect/dist/vue-treeselect.css'
import { getContractType } from '@/api/conf/contractType'
import {
  listTemplateStop,
  rePublishTemplateDrafts
} from '@/api/template/templateStop'
import templateDraftsViewDialog from '../templateDrafts/TemplateDraftsViewDialog'
import templateDraftsEditDialog from '../templateDrafts/TemplateDraftsEditDialog'
import fileDialog from '@/views/components/BizDialog/DocDialog/draftFiles.vue'

export default {
  dicts: ['TEMPLATE_LINKTEMPLATETYPE_ENUMS'],
  components: {
    templateDraftsEditDialog,
    templateDraftsViewDialog,
    fileDialog
  },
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
      // 查询条件显示
      searchBtnText: '展开',
      searchBtnShow: false,
      // 总条数
      total: 0,
      // 草稿箱表格数据
      templateDraftsList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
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
      contractTypeDropDownData: [],
      // 文件弹窗显示控制
      fileDiglogOpen: false,
      fileDiglogTitle: '',
      fileDiglogForm: {}
      /* -----------------------------------custom data------------------------------------------*/
    }
  },
  created() {
    this.getList()
    this.getContractTypeDropDownData()
  },
  methods: {
    /** 编辑表单按钮操作 */
    onEditForm(row) {
      const pathInfo = this.$router.resolve({ path: '/FormEngine/designer', query: { id: row.id, mode: 'draft' }})
      window.open(pathInfo.href, '_document')
    },
    showDownload(row) {
      this.$refs.fileDialog.show(row)
    },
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

      listTemplateStop(realParams).then((response) => {
        this.templateDraftsList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    /* -----------------------------------custom method------------------------------------------*/
    // 合同类型下拉框
    getContractTypeDropDownData() {
      getContractType().then((response) => {
        this.contractTypeDropDownData = response.data
      })
    },

    /* -----------------------------------custom method------------------------------------------*/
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
    /** 编辑正文按钮操作 */
    handleEditor(row) {
      const pathInfo = this.$router.resolve({ path: '/WordEditor/Draft', query: { id: row.id }})
      window.open(pathInfo.href, '_document')
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      const id = row.id
      this.$refs.templateDraftsEditDialog.show(id)
    },
    /** 模板详细 */
    handleShowDetail(row) {
      const id = row.id
      this.$refs.templateDraftsViewDialog.show(id)
    },
    handleRePublish(row) {
      const id = row.id || this.ids
      rePublishTemplateDrafts(id).then((response) => {
        this.loading = false
        this.getList()
        this.$modal.msgSuccess('重新发布成功')
      })
    }
  }
}
</script>
