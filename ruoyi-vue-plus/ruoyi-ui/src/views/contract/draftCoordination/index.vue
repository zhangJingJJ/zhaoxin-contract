<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form v-show="showSearch" ref="queryForm" :model="queryParams" size="small" :inline="true" label-width="68px">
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
          <el-col :span="6" v-if="false">
            <el-form-item label="协同状态" prop="checkedStatus">
              <el-select v-model="queryParams.checkedStatus" @change="handleQuery">
                <el-option value="" label="全部">全部</el-option>
                <el-option value="0" label="协同中">协同中</el-option>
                <el-option value="1" label="完成协同">完成协同</el-option>
              </el-select>
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item>
              <el-button type="primary" icon="el-icon-search" size="small" @click="handleQuery">搜索</el-button>
              <el-button icon="el-icon-refresh" size="small" @click="resetQuery">重置</el-button>
            </el-form-item>
          </el-col>
        </el-form>
      </el-row>
      <div class="Jcommon-layout-main Jflex-main">
        <div class="Jcommon-head" />

        <JTable v-loading="loading" :has-c="false" :has-n-o="true" :data="draftCoordinationList">
          <el-table-column label="合同名称" prop="contractName" />
          <el-table-column label="邀请时间">
            <template slot-scope="scope">
              {{ parseTime(scope.row.createTime, "{y}-{m}-{d}") }}
            </template>
          </el-table-column>
          <el-table-column label="邀请人" prop="byUserName" />
          <el-table-column label="发起人" prop="createUserName" />
          <el-table-column label="协同人" :show-overflow-tooltip="true" prop="contractCollaboratorsName" />
          <el-table-column label="协同状态" prop="checked">
            <template slot-scope="scope">
              <el-tag v-if="scope.row.delFlag!=2 && scope.row.checked=='0'" size="mini">协同中</el-tag>
              <el-tag v-if="scope.row.delFlag!=2 && scope.row.checked=='1'" size="mini" type="success">已完成</el-tag>
              <el-tag v-if="scope.row.delFlag==2" size="mini" type="danger">已退出</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
            <template slot-scope="scope">
              <el-button
                v-if="scope.row.coordinationStatus=='1' && scope.row.delFlag!=2"
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="editDoc(scope.row)"
              >进入协同</el-button>
            </template>
          </el-table-column>
        </JTable>

        <pagination
          v-show="total>0"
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
import { listDraftCoordination } from '@/api/contract/collab'

export default {
  data() {
    return {
      // 按钮loading
      buttonLoading: false,
      // 遮罩层
      loading: true,
      // 非单个禁用
      single: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 合同协同表格数据
      draftCoordinationList: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        userId: undefined,
        contractId: undefined,
        coordinationStatus: "1",
        checkedStatus: undefined,
      },
      // 表单参数
      form: {},
      refreshChannel: undefined,
    }
  },
  created() {
    this.getList()
    // 监听更新事件
    this.refreshChannel = new BroadcastChannel('refresh-channel')
    this.refreshChannel.onmessage = (event) => {
      if (event.data === 'collateUpdate') {
        this.getList()
      }
    }
  },
  beforeDestroy(){
    // 关闭通道以取消绑定
    this.refreshChannel.close();
  },
  methods: {
    /** 查询合同协同列表 */
    getList() {
      this.loading = true
      listDraftCoordination(this.queryParams).then(response => {
        this.draftCoordinationList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    editDoc(row) {
      const pathInfo = this.$router.resolve({ path: '/WordEditor/Synergy', query: { id: row.contractId }})
      window.open(pathInfo.href, '_document')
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
    }
  }
}
</script>
