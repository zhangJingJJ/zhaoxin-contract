<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-left">
      <div class="Jcommon-title">
        <h2 style="margin: 0">组织机构</h2>
      </div>
      <el-scrollbar class="Jcommon-el-tree-scrollbar">
        <el-tree
          ref="treeBox"
          v-loading="treeLoading"
          element-loading-text="数据加载中"
          :data="treeData"
          :props="defaultProps"
          default-expand-all
          highlight-current
          :expand-on-click-node="false"
          node-key="id"
          class="Jcommon-el-tree"
          @node-click="handleNodeClick"
        >
          <span slot-scope="{ data }" class="custom-tree-node">
            <span class="text">{{ data.label }}</span>
          </span>
        </el-tree>
      </el-scrollbar>
    </div>
    <div class="Jcommon-layout-center Jflex-main">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form @submit.native.prevent>
          <el-col :span="6">
            <el-form-item label="关键字">
              <el-input
                v-model="params.keyword"
                placeholder="请输入关键字检索"
                size="small"
                clearable
                @keyup.enter.native="search"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="岗位类型">
              <el-select v-model="params.flowCode" placeholder="请选择类型">
                <el-option
                  v-for="dict in dict.type.PO_TYPE"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                >
                </el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item>
              <el-button type="primary" size="small" icon="el-icon-search" @click="search()">
                搜索</el-button>
              <el-button size="small"
                icon="el-icon-refresh-right"
                @click="reset()"
              >重置
              </el-button>
            </el-form-item>
          </el-col>
        </el-form>
      </el-row>
      <div class="Jcommon-layout-main Jflex-main">
        <div class="Jcommon-head">
          <el-button
            type="primary"
            plain
            icon="el-icon-plus"
            size="mini"
            @click="handleAddEdit()"
          >新增</el-button>
          <div class="Jcommon-head-right">
            <el-tooltip effect="dark" content="刷新" placement="top">
              <el-link
                icon="icon-ym icon-ym-Refresh Jcommon-head-icon"
                :underline="false"
                @click="reset()"
              />
            </el-tooltip>
          </div>
        </div>
        <JTable v-loading="listLoading" :data="tableData">
          <el-table-column prop="fullName" label="岗位名称" />
          <el-table-column prop="enCode" label="岗位编码" />
          <el-table-column prop="type" label="岗位类型">
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.PO_TYPE"
                :value="scope.row.flowCode"
              />
            </template>
          </el-table-column> 
          <el-table-column prop="flowCode" label="流程编码" />
          <el-table-column prop="organizeName" label="所属组织" />
          <el-table-column prop="description" label="岗位说明" />
          <el-table-column prop="createTime" label="创建时间" width="160" />
          <el-table-column
            prop="sortCode"
            label="排序"
            width="70"
            align="center"
          />
          <el-table-column label="操作" width="150" fixed="right">
            <template slot-scope="scope">
              <el-button
                type="text"
                size="mini"
                @click="handleAddEdit(scope.row.id)"
              >修改</el-button>
              <el-button
                type="text"
                size="mini"
                @click="handleDel(scope.row.id)"
              >删除</el-button>

              <el-dropdown hide-on-click>
                <span class="el-dropdown-link">
                  <el-button type="text" size="mini">
                    更多<i class="el-icon-arrow-down el-icon--right" />
                  </el-button>
                </span>
                <el-dropdown-menu slot="dropdown">
                  <el-dropdown-item
                    @click.native="
                      handleUserRelation(scope.row.id, scope.row.fullName)
                    "
                  >
                    岗位成员
                  </el-dropdown-item>
                </el-dropdown-menu>
              </el-dropdown>
            </template>
          </el-table-column>
        </JTable>
        <pagination
          :total="total"
          :page.sync="params.pageNum"
          :limit.sync="params.pageSize"
          @pagination="initData"
        />
      </div>
    </div>
    <Form v-if="formVisible" ref="Form" @refreshDataList="initData" />
    <Selector v-if="userRelationListVisible" ref="UserRelationList" />
  </div>
</template>

<script>
import { getPositionList, delPosition } from '@/api/system/position'
import Form from './Form'
import { treeselect } from '@/api/system/dept'
import Selector from './Selector'

export default {
  components: { Form, Selector },
  dicts: ['PO_TYPE'],
  data() {
    return {
      treeData: [],
      tableData: [],
      treeLoading: false,
      listLoading: false,
      authorizeFormVisible: false,
      userRelationListVisible: false,
      type: '',
      params: {
        organizeId: undefined,
        flowCode: undefined,
        keyword: '',
        pageNum: 1,
        pageSize: 20
      },
      defaultProps: {
        children: 'children',
        label: 'fullName'
      },
      total: 0,
      formVisible: false
    }
  },
  created() {
    this.getTreeselect()
  },
  methods: {
    /** 查询部门下拉树结构 */
    getTreeselect() {
      this.treeLoading = true
      treeselect({status:'0'})
        .then((response) => {
          this.treeData = response.data
          this.treeLoading = false
          this.initData()
        })
        .catch(() => {
          this.treeLoading = false
        })
    },
    initData() {
      this.listLoading = true
      getPositionList(this.params)
        .then((res) => {
          this.tableData = res.rows
          this.total = res.total
          this.listLoading = false
        })
        .catch(() => {
          this.listLoading = false
        })
    },
    search() {
      this.params = {
        ...this.params,
        pageNum: 1,
        pageSize: 10
      }
      this.initData()
    },
    reset() {
      this.params.keyword = ''
      this.params.flowCode = undefined
      this.search()
    },
    handleNodeClick(data) {
      if (this.params.organizeId === data.id) return
      this.params.organizeId = data.id
      this.type = data.type
      this.reset()
    },
    handleAddEdit(id) {
      this.formVisible = true
      this.$nextTick(() => {
        this.$refs.Form.init(
          id,
          this.params.organizeId
        )
      })
    },
    removeUserRelationList(isRefresh) {
      this.userRelationListVisible = false
      if (isRefresh) {
        this.keyword = ''
        this.initData()
      }
    },
    removeAuthorizeForm(isRefresh) {
      this.authorizeFormVisible = false
      if (isRefresh) {
        this.keyword = ''
        this.initData()
      }
    },
    handleDel(id) {
      this.$confirm('确认要删除当前岗位么？', '岗位删除', {
        type: 'warning'
      })
        .then(() => {
          delPosition(id).then((res) => {
            this.$message({
              type: 'success',
              message: res.msg,
              duration: 1500,
              onClose: () => {
                this.initData()
              }
            })
          })
        })
        .catch(() => {})
    },
    handleUserRelation(id, fullName) {
      this.userRelationListVisible = true
      this.$nextTick(() => {
        this.$refs.UserRelationList.init(id, fullName, 'Position')
      })
    }
  }
}
</script>
