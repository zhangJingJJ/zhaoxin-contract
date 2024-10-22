<template>
  <div style="display: flex">
    <el-row class="Jcommon-search-box" :gutter="16">
        <el-form
          ref="queryForm"
          :model="queryParams"
          size="small"
          :inline="true"
          label-width="68px"
        >
          <el-col :span="6">
            <el-form-item label="合同名称" prop="contractName">
              <el-input
                v-model="queryParams.contractName"
                placeholder="请输入合同名称"
                maxlength="40"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合同编号" prop="contractCode">
              <el-input
                v-model="queryParams.contractCode"
                placeholder="请输入合同编号"
                maxlength="40"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合同类型" prop="contractTypeArray">
              <el-cascader
                v-model="queryParams.contractTypeArray"
                :options="contractTypeOptions"
                :props="{
                  children: 'children',
                  value: 'id',
                  label: 'name',
                  checkStrictly: false,
                }"
                placeholder="请选择合同类型"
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
    <JTable
      v-loading="loading"
      :has-c="false"
      :has-n-o="true"
      :data="contractList"
    >
      <el-table-column label="合同名称" prop="contractName" />
      <el-table-column label="合同编号" prop="contractName" />
      <el-table-column label="合同进度" prop="contractName" min-width="200px">
        <template slot-scope="scope">
          <div class="item" style="font-size: 11px">
            <div class="status">
              <div class="statusItem">
                <div class="activeText">拟稿</div>
                <div class="successColor" />
              </div>
              <div class="statusItem">
                <div :class="{activeText:showActive('3' ,scope.row), grayText:showGray('3', scope.row)}" >审批</div>
                <div :class="{successColor:showActive('3' ,scope.row), grayColor:showGray('3', scope.row)}"/>
              </div>

              <div class="statusItem">
                <div :class="{activeText:showActive('4' ,scope.row), grayText:showGray('4', scope.row)}">签署</div>
                <div :class="{successColor:showActive('4' ,scope.row), grayColor:showGray('4', scope.row)}"/>
              </div>
              <div class="statusItem">
                <div :class="{activeText:showActive('6' ,scope.row), grayText:showGray('6', scope.row)}">履约</div>
                <div :class="{successColor:showActive('6' ,scope.row), grayColor:showGray('6', scope.row)}"/>
              </div>
              <div class="statusItem">
                <div :class="{activeText:showActive('8' ,scope.row), grayText:showGray('8', scope.row)}">完结</div>
                <div :class="{successColor:showActive('8' ,scope.row), grayColor:showGray('8', scope.row)}"/>
              </div>
            </div>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" prop="createTime" width="150px"/>

      <el-table-column
        label="操作"
        align="center"
        class-name="small-padding fixed-width"
        width="200px"
        fixed="right"
      >
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-search"
            @click="editDoc(scope.row)"
            v-if="scope.row.contractStatus !== '0'"
            >查看</el-button
          >
         
          <!--跳转到草拟界面-->
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="editDoc(scope.row)"
            v-if="scope.row.contractStatus == '0'"
            >跳转到合同草拟</el-button
          >

          <!--跳转到合同跟踪界面-->
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="editDoc(scope.row)"
            v-if="scope.row.contractStatus == '0'"
            >跳转到审签跟踪</el-button
          >

          <!--跳转到合同跟踪界面-->
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="editDoc(scope.row)"
            v-if="scope.row.contractStatus == '0'"
            >跳转到合同修订</el-button
          >
          <!--审核中，非修订-->
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="editDoc(scope.row)"
            v-if="scope.row.contractStatus == '3'"
            >合同跟踪</el-button
          >
          
          <el-dropdown @command="handleCommand" v-if="scope.row.contractStatus == '3'">
            <span class="el-dropdown-link">
              更多<i class="el-icon-arrow-down el-icon--right"></i>
            </span>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item command="cancelAudit(scope.row)" v-if="scope.row.contractApproveStatus == '1'">撤销审批</el-dropdown-item>
              <el-dropdown-item command="downloadDoc(scope.row)" v-if="scope.row.contractApproveStatus == '3'">重新编辑</el-dropdown-item>
              <el-dropdown-item command="downloadDoc(scope.row)" v-if="scope.row.contractApproveStatus == '3'">作废</el-dropdown-item>
              <el-dropdown-item command="downloadDoc(scope.row)" v-if="scope.row.contractApproveStatus == '2'">发起盖章</el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>

          <el-dropdown @command="handleCommand" v-if="scope.row.contractStatus == '4'">
            <span class="el-dropdown-link">
              更多<i class="el-icon-arrow-down el-icon--right"></i>
            </span>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item command="downloadDoc(scope.row)" v-if="scope.row.contractStampedStatus == '1'">下载文档</el-dropdown-item>
              <el-dropdown-item command="uploadSeal(scope.row)" v-if="scope.row.contractStampedStatus == '2'">上传双章文件</el-dropdown-item>
              <el-dropdown-item command="cancelContract(scope.row)" v-if="scope.row.contractStampedStatus == '2'">合作作废</el-dropdown-item>
              <el-dropdown-item command="cancelContract(scope.row)" v-if="scope.row.contractStampedStatus == '3'">重新编辑</el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>

          <!--审核中，非修订-->
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="editDoc(scope.row)"
            v-if="scope.row.contractStatus == '6'"
            >跳转到履行跟踪</el-button
          >
          <!--
          <el-dropdown @command="handleCommand" v-if="scope.row.contractStatus == '6'">
            <span class="el-dropdown-link">
              更多<i class="el-icon-arrow-down el-icon--right"></i>
            </span>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item command="b">变更跟踪</el-dropdown-item>
              <el-dropdown-item command="a">任务管理</el-dropdown-item>
              <el-dropdown-item command="b">关闭合同</el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown> 
          -->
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
</template>

<script>
import request from "@/utils/request";
export default {
  data() {
    return {
      // 遮罩层
      loading: true,
      // 总条数
      total: 0,
      // 合同数据
      contractList: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        contractId: undefined,
        contractName: undefined,
      },
      // 表单参数
      form: {},
    };
  },
  created() {
    this.getList();
    // // 监听更新事件
    // const refreshChannel = new BroadcastChannel('refresh-channel')
    // refreshChannel.onmessage = (event) => {
    //   if (event.data === 'collateUpdate') {
    //     this.getList()
    //   }
    // }
  },
  methods: {
    showActive(index,contractInfo){
      if(contractInfo.contractStatus >= index) {
        return true;
      }
      return false;
    },
    showGray(index,contractInfo){
      if(contractInfo.contractStatus < index) {
        return true;
      }
      return false;
    },
    /** 查询合同协同列表 */
    getList() {
      this.loading = true;
      request({
        url: "/contract/dashboard//myContractList",
        method: "get",
      }).then((res) => {
        this.contractList = res.rows;
        this.total = res.total;
        this.loading = false;
      });
    },
    editDoc(row) {
      const pathInfo = this.$router.resolve({
        path: "/WordEditor/Synergy",
        query: { id: row.contractId },
      });
      window.open(pathInfo.href, "_document");
    },
  },
};
</script>
<style lang="scss" scoped>
.status {
  display: flex;
  flex-flow: row;
  margin-top: 0;
  .statusItem {
    width: 50px;
    margin-right: 3px;

    .activeText {
      color: rgba(52, 52, 52, 1);
    }
    .grayText {
      color: rgb(156, 156, 156);
    }
    .activeColor {
      background-color: #409eff;
      height: 4px;
      margin-top: 5px;
      border-radius: 2px;
    }
    .grayColor {
      background-color: rgb(238, 238, 238);
      height: 4px;
      margin-top: 5px;
      border-radius: 2px;
    }
    .successColor {
      background-color: #67c23a;
      height: 4px;
      margin-top: 5px;
      border-radius: 2px;
    }
  }
}
</style>
