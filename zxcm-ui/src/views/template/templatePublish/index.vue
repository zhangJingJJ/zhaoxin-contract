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
            align="center"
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
            show-overflow-tooltip
            align="center"
            prop="contractTypeName"
          />
          <!-- <el-table-column label="是否为关联模板" align="center" prop="linkTemplateType">
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.TEMPLATE_LINKTEMPLATETYPE_ENUMS"
                :value="scope.row.linkTemplateType"
              />
            </template>
          </el-table-column> -->
          <el-table-column label="版本号" align="center" prop="version">
            <template slot-scope="scope"> V {{ scope.row.version }} </template>
          </el-table-column>
          <!-- <el-table-column label="关联模板名称" align="center" prop="linkTemplateTypeName" /> -->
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
            align="center"
            class-name="small-padding fixed-width"
            width="260"
          >
            <template slot-scope="scope">
              <el-button
                v-hasPermi="['template:templatePublish:query']"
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
                v-hasPermi="['template:templatePublish:stop']"
                size="mini"
                type="text"
                icon="el-icon-remove"
                @click="handleStop(scope.row)"
              >停用</el-button>
              <el-dropdown v-hasPermi="['template:templatePublish:newVersion']">
                <span class="el-dropdown-link">
                  更多<i class="el-icon-arrow-down el-icon--right" />
                </span>
                <el-dropdown-menu slot="dropdown">
                  <el-dropdown-item v-hasPermi="['template:templatePublish:newVersion']">
                    <el-button
                      size="mini"
                      type="text"
                      icon="el-icon-circle-plus"
                      @click="addNewVersion(scope.row)"
                    >创建新版本
                    </el-button>
                  </el-dropdown-item>
                  <el-dropdown-item v-hasPermi="['template:templatePublish:versionList']">
                    <el-button
                      size="mini"
                      type="text"
                      icon="el-icon-setting"
                      @click="manageVersion(scope.row)"
                    >版本管理
                    </el-button>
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

    <templateDraftsViewDialog ref="templateDraftsViewDialog" />
    <fileDialog ref="fileDialog" />
    <newVersion ref="newVersion" @goToDraft="goToDraft" />
    <versionList ref="versionList" @change="getList" />
  </div>
</template>

<script>
import '@riophae/vue-treeselect/dist/vue-treeselect.css'
import { getContractType } from '@/api/conf/contractType'
import {
  listTemplatePublish,
  stopTemplateDrafts
} from '@/api/template/templatePublish'
import templateDraftsViewDialog from '../templateDrafts/TemplateDraftsViewDialog'
import fileDialog from '@/views/components/BizDialog/DocDialog/draftFiles.vue'
import newVersion from '@/views/template/templatePublish/newVersion.vue'
import versionList from '@/views/template/templatePublish/versionList.vue'

export default {
  dicts: ['TEMPLATE_LINKTEMPLATETYPE_ENUMS'],
  components: { templateDraftsViewDialog, fileDialog, newVersion, versionList },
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
    goToDraft() {
      this.$router.push({ path: '/template/templateDrafts' })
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

      listTemplatePublish(realParams).then((response) => {
        this.templateDraftsList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    addNewVersion(row) {
      this.$refs.newVersion.showDialog(row)
    },
    manageVersion(row) {
      this.$refs.versionList.show(row)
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
    handleStop(row) {
      const id = row.id || this.ids
      this.$modal
        .confirm('是否确认要停用该模板，依赖该模板的模板也会被停用？')
        .then(() => {
          this.loading = true
          stopTemplateDrafts(id).then((response) => {
            this.loading = false
            this.getList()
            this.$modal.msgSuccess('停用模板成功')
          })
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
