<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <div class="Jcommon-layout-main Jflex-main">
        <JTable
          v-loading="loading"
          :has-c="false"
          :has-n-o="true"
          :data="contractAuditList"
        >
          <el-table-column v-if="false" label="主键" align="center" prop="id" />
          <el-table-column
            label="合同名称"
            align="center"
            prop="contractName"
            min-width="180px"
          />
          <el-table-column
            label="合同编号"
            align="center"
            prop="contractCode"
            min-width="180px"
          >
            <template slot-scope="scope">
              <span v-if="!scope.row.contractCode" style="color: #ccc"
                >合同审批通过后生成</span
              >
              <span v-if="scope.row.contractCode">{{
                scope.row.contractCode
              }}</span>
            </template>
          </el-table-column>
          <el-table-column
            label="合作方"
            align="center"
            prop="partnerNames"
            min-width="200px"
          />
          <el-table-column
            label="合同类型"
            align="center"
            prop="contractTypeName"
            min-width="120px"
          />
          <el-table-column
            label="合同状态"
            align="center"
            prop="contractStatus"
          >
            <template slot-scope="scope">
              <el-tag type="primary">
                {{ scope.row.statusDetailShow }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column label="草拟人" align="center" prop="drafterName" />
          <el-table-column
            label="发起审批时间"
            align="center"
            prop="createTime"
            width="180"
          >
            <template slot-scope="scope">
              <span>{{
                parseTime(scope.row.auditForm.createTime, "{y}-{m}-{d}")
              }}</span>
            </template>
          </el-table-column>
          <el-table-column label="审批环节" align="center" prop="">
            <template slot-scope="scope">
              <span>{{ scope.row.auditForm.currentTask }}</span>
            </template>
          </el-table-column>
          <el-table-column label="审批人" align="center" prop="">
            <template slot-scope="scope">
              <span>{{ scope.row.auditForm.currentAssignee }}</span>
            </template>
          </el-table-column>

          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
            fixed="right"
            width="120"
          >
            <template slot-scope="scope">
              <template
                v-if="
                  scope.row.contractStatus == '4' &&
                  scope.row.contractStampedStatus == '2'
                "
              >
                <!--已盖章-->
                <el-button
                  v-hasPermi="['contract:contractDraft:uploadStampedContract']"
                  size="mini"
                  type="text"
                  icon="el-icon-upload"
                  @click="uploadSealContract(scope.row)"
                  >上传双章合同</el-button
                >
              </template>

              <template
                v-if="
                  scope.row.contractStatus == '5' &&
                  scope.row.contractReviewStatus == '5'
                "
              >
                <!--复核失败-->
                <el-button
                  v-hasPermi="['contract:contractDraft:uploadStampedContract']"
                  size="mini"
                  type="text"
                  icon="el-icon-upload"
                  @click="uploadSealContract(scope.row)"
                  >上传双章合同</el-button
                >
              </template>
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
    <!-- 处理框-->
    <uploadSealDialog  ref="uploadSealDialog" @close="closeForm" />
  </div>
</template>

<script>
import request from "@/utils/request";
import AuditForm from "../workflow/form/Audit";
import uploadSealDialog from "@/views/contract/contractAudit/uploadSealFile";
export default {
  components: { AuditForm, uploadSealDialog },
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
      // 待办表格数据
      contractAuditList: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
      },
    };
  },
  computed: {},
  created() {
    this.getList();
  },
  methods: {
    getList() {
      this.loading = true;
      return request({
        url: "/contract/contractAudit/uploadSealList",
        method: "get",
        params: this.queryParams,
      })
        .then((response) => {
          this.contractAuditList = response.rows;
          this.$emit("updateCount", "uploadSealCount", response.total);
          this.total = response.total;
          this.loading = false;
        })
        .then(() => {});
    },
    closeForm() {
      //重新加载数据
      this.getList();
    },
    uploadSealContract(row) {
      this.$refs.uploadSealDialog.init(row);
    },
  },
};
</script>
