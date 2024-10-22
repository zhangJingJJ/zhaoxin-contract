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
          @submit.native.prevent
        >
          <el-col :span="6" style="height: 47px">
            <el-form-item label="搜索内容" prop="content">
              <el-input
                v-model="queryParams.content"
                placeholder="请输入文件正文内容"
                clearable
                max="200"
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6" style="height: 47px">
            <el-form-item>
              <el-button
                type="primary"
                icon="el-icon-search"
                size="mini"
                @click="handleQuery"
              >搜索</el-button>
              <el-button
                v-hasPermi="['contract:lucene:reCreate']"
                type="primary"
                icon="el-icon-search"
                size="mini"
                @click="reCreateIndex"
              >重建索引</el-button>
            </el-form-item>
          </el-col>
        </el-form>
      </el-row>
      <div class="Jcommon-layout-main Jflex-main">
        <el-empty
          v-if="!showResult"
          description="请输入文档内容进行检索"
          style="margin-top: 100px"
        />
        <JTable
          v-if="showResult"
          v-loading="loading"
          :has-c="false"
          :has-n-o="false"
          :data="searchTableData"
        >
          <el-table-column label="搜索结果" prop="fileName">
            <template slot="header"> 搜索结果:
              <span v-if="total != 0" style="color:#909399">匹配的结果<span style="color:#F56C6C">{{ total }}</span>个</span>
              <span v-if="total>=showMax" style="color:#909399">,显示数<span style="color:#F56C6C">{{ showMax }}</span>个</span>
            </template>
            <template #default="scope">
              <div style="width: 70%; max-width: 800px">
                <el-button
                  type="text"
                  size="medium"
                  style="border: none; font-size: large"
                  @click="showDoc(scope.row)"
                >
                  <span v-html="scope.row.fileName" />
                </el-button>

                <div
                  style="margin-top: 5px; color: rgb(113, 119, 125)"
                  v-html="scope.row.contentShow"
                />

                <div style="margin-top: 5px">
                  <span>合同名：<el-link
                    type="primary"
                    @click="showContract(scope.row)"
                  >{{ scope.row.contractName }}</el-link></span>
                  <span
                    style="margin-left: 15px"
                  >编号：<el-link
                    type="primary"
                    @click="showContract(scope.row)"
                  >{{ scope.row.contractCode }}</el-link></span>
                  <span
                    style="margin-left: 15px"
                  >负责人：{{ scope.row.chargeName }}</span>
                </div>
              </div>
            </template>
          </el-table-column>
        </JTable>
      </div>
    </div>
    <contractInfo-dialog ref="triggerContractDialog" />
  </div>
</template>
<script>
import contractInfoDialog from '@/views/components/BizDialog/ContractInfoDialog/index.vue'
import request from '@/utils/request'
export default {
  components: { contractInfoDialog },
  data() {
    return {
      queryParams: {
        content: ''
      },
      total: 0,
      showSearch: true,
      searchTableData: [],
      showResult: false,
      loading: false,
      showMax: 0
    }
  },
  methods: {
    handleQuery() {
      this.pageShow = false
      if (!this.queryParams.content) {
        this.$message.warning('请输入搜索内容')
        return
      }
      request({
        url: '/lucene/search',
        method: 'get',
        params: { content: this.queryParams.content }
      }).then((res) => {
        this.showResult = true
        this.searchTableData = res.data.documents
        this.total = res.data.total
        this.showMax = res.data.showMax
      })
    },
    reCreateIndex() {
      request({
        url: '/lucene/reCreate',
        method: 'get'
      }).then((res) => {
        this.$message({
          message: '提交成功',
          type: 'success'
        })
      })
    },
    test() {
      request({
        url: '/lucene/test',
        method: 'get'
      }).then((res) => {
        this.$message({
          message: '提交成功',
          type: 'success'
        })
      })
    },
    showDoc(row) {
      const pathInfo = this.$router.resolve({
        path: '/fileView',
        query: { id: row.contractId, file: row.fileId }
      })
      window.open(pathInfo.href, '_document')
    },
    showContract(row) {
      this.$refs.triggerContractDialog.show(row.contractId)
    }
  }
}
</script>
