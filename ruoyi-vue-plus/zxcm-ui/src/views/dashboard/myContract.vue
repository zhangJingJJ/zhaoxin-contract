<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <div class="Jcommon-layout-main Jflex-main">
        <JTable v-loading="loading" :data="contractList" :has-c="false" :has-n-o="true">
          <el-table-column label="合同名称" align="left" prop="contractName" min-width="180" show-overflow-tooltip />
          <el-table-column label="合同编号" align="center" prop="contractCode" width="180">
            <template slot-scope="scope">
              <span v-if="!scope.row.contractCode" style="color:#ccc">审批通过后生成</span>
              <span v-else>{{ scope.row.contractCode }}</span>
            </template>
          </el-table-column>
          <el-table-column label="合作方" align="center" prop="partnerNames" min-width="160" show-overflow-tooltip />
          <el-table-column label="合同状态" align="center" prop="contractStatusShow" width="100">
            <template slot-scope="scope">
              <el-tag size="small">{{ scope.row.contractStatusShow }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="创建时间" align="center" prop="createTime" width="170" />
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
  </div>
</template>

<script>
import request from '@/utils/request'
export default {
  data() {
    return {
      loading: true,
      contractList: [],
      total: 0,
      queryParams: {
        pageNum: 1,
        pageSize: 10
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      request({
        url: '/contract/dashboard/myContractList',
        method: 'get',
        params: this.queryParams
      }).then((response) => {
        this.contractList = response.rows
        this.total = response.total
        this.loading = false
      })
    }
  }
}
</script>
