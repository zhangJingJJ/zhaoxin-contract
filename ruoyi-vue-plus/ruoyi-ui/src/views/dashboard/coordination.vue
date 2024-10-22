<template>
  <div style="display:flex;">
    <JTable v-loading="loading" :has-c="false" :has-n-o="true" :data="draftCoordinationList" style="min-height:200px">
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
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right">
        <template slot-scope="scope">
          <el-button
            v-if="scope.row.coordinationStatus=='1'"
            v-hasPermi="['contract:draftCoordination:query']"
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
</template>

<script>
import { listDraftCoordination } from '@/api/contract/collab'

export default {
  data() {
    return {
      // 遮罩层
      loading: true,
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
        coordinationStatus: '1'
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
        this.$emit('updateCount', 'coordinationCount', response.total)
        this.loading = false
      })
    },
    editDoc(row) {
      const pathInfo = this.$router.resolve({ path: '/WordEditor/Synergy', query: { id: row.contractId }})
      window.open(pathInfo.href, '_document')
    }
  }
}
</script>
