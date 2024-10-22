<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form v-show="showSearch" ref="queryForm" :model="queryParams">
          <el-col :span="6">
            <el-form-item label="合同编号" prop="contractCode">
              <el-input
                v-model="queryParams.contractCode"
                placeholder="请输入合同编号"
                clearable
                size="small"
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合同名称" prop="contractName">
              <el-input
                v-model="queryParams.contractName"
                placeholder="请输入合同名称"
                clearable
                size="small"
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="申请人" prop="applyName">
              <el-input
                v-model="queryParams.applyName"
                placeholder="请输入申请人"
                clearable
                size="small"
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="申请部门" prop="applyDeptName">
              <el-input
                v-model="queryParams.applyDeptName"
                placeholder="请输入申请部门"
                clearable
                size="small"
                @keyup.enter.native="handleQuery"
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
                >搜索</el-button
              >
              <el-button icon="el-icon-refresh" size="mini" @click="resetQuery"
                >重置</el-button
              >
            </el-form-item>
          </el-col>
        </el-form>
      </el-row>
      <div class="Jcommon-layout-main Jflex-main">
        <div class="Jcommon-head">
          <el-row :gutter="10" class="mb8" style="width: 100%">
            <el-col :span="1.5">
              <el-button
                type="primary"
                plain
                icon="el-icon-check"
                size="mini"
                @click="batchAgree"
                >批量同意</el-button
              >
            </el-col>

            <right-toolbar
              :show-search.sync="showSearch"
              @queryTable="getList"
            />
          </el-row>
        </div>
        <JTable
          v-loading="loading"
          :data="taskList"
          @selection-change="handleSelectionChange"
          :hasNO="false"
          :hasC="true"
        >
          <!-- <el-table-column label="流程编号" align="left" prop="businessNo" width="170"/> -->
          <el-table-column
            label="合同名"
            align="center"
            prop="instanceTitle"
            min-width="150"
          />
          <el-table-column
            label="合同编号"
            align="center"
            prop="contractCode"
            min-width="120"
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

          <el-table-column label="流程类型" align="center" prop="flowType">
            <template slot-scope="scope">
              <el-tag v-if="scope.row.flowType == 'audit'">合同审批</el-tag>
              <el-tag v-if="scope.row.flowType == 'change'" type="success"
                >合同变更审批</el-tag
              >
              <el-tag v-if="scope.row.flowType == 'stamp'">用印审批</el-tag>
              <el-tag v-if="scope.row.flowType == 'stampChange'" type="success"
                >变更用印审批</el-tag
              >
            </template>
          </el-table-column>
          <el-table-column
            label="审批环节"
            align="center"
            prop="taskName"
            width="150"
          />
          <el-table-column
            label="申请时间"
            align="center"
            prop="applyTime"
            min-width="150"
          />
          <el-table-column
            label="申请人"
            align="center"
            prop="applyName"
            min-width="120"
          />
          <el-table-column
            label="申请部门"
            align="center"
            prop="applyDeptName"
            min-width="100"
          />
          <el-table-column
            label="合同摘要"
            align="center"
            prop="remarks"
            width="80"
          >
            <template slot-scope="scope">
              <el-tooltip
                :content="scope.row.remarks"
                placement="top"
                effect="light"
              >
                <span class="largeText2">
                  {{ scope.row.remarks }}
                </span>
              </el-tooltip>
            </template>
          </el-table-column>
          <!-- <el-table-column label="任务ID" align="center" prop="taskId" width="150" /> -->

          <el-table-column
            label="任务创建时间"
            align="center"
            prop="createTime"
            width="150"
          />
          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
            width="80"
            fixed="right"
          >
            <template slot-scope="scope">
              <el-button
                size="mini"
                type="text"
                :disabled="
                  scope.row.taskId == '-1' ||
                  scope.row.taskId == '' ||
                  scope.row.taskId == '-2'
                "
                @click="toAudit(scope.row)"
              >
                处理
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
    <!-- 处理框-->
    <AuditForm v-if="formVisible" ref="auditForm" @close="colseForm" />
    <!--批量审批-->
    <batchAgree ref="batchAgree" @backSuccess="getList"/>
  </div>
</template>

<script>
import request from "@/utils/request";
import AuditForm from "../../form/Audit";
import batchAgree from "../../form/BatchAgree";
export default {
  components: { AuditForm, batchAgree },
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
      taskList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      //选中的数据
      selection: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        taskId: null,
        taskName: null,
        businessNo: null,
        contractCode: null,
        searchFlow: ["audit", "change", "stamp", "stampChange"],
        taskNameNotLike: "%拟稿人送文%",
        applyUserTask: false,
        contractName: undefined,
        applyName: undefined,
        applyDeptName: undefined,
        category: "",
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {},
      formVisible: false,
      busId: "",
    };
  },
  computed: {
    drafterTaskName() {
      return this.$store.state.settings.drafterTask;
    },
  },
  created() {
    const { url } = this.$route.query;
    if (url === "home") {
      const dataStr = window.sessionStorage.getItem("%%%%to-page-data%%%");
      if (dataStr) {
        this.toAudit(JSON.parse(dataStr));
        window.sessionStorage.setItem("%%%%to-page-data%%%", "");
      }
    }
    this.getList();

    //带有busId的，刷新列表之后，直接打开复核busId的数据
    this.busId = this.$route.query.busId;

    //监听刷新页面
    this.$EventBus.$on("reloadPage", (data) => {
      this.colseForm();
    });
    //监听刷新列条事件
    this.$EventBus.$on("listUpdate", (data) => {
      this.getList();
    });
  },
  beforeDestroy(){
    //移除监听事件
    this.$EventBus.$off("listUpdate")
    this.$EventBus.$off("reloadPage")
  },
  methods: {
    batchAgree() {
      //获取选中的id
      const ids = this.selection.map((item) => item.id);
      if (ids.length === 0) {
        this.$message.error("请选择要批量审批的合同");
        return;
      }
      
      this.$refs.batchAgree.show(this.selection);
    },
    /** 查询待办列表 */
    getList() {
      this.loading = true;
      if (this.drafterTaskName) {
        this.queryParams.taskNameNotLike = "%" + this.drafterTaskName + "%";
      }
      return request({
        url: "/activiti/process/taskList",
        method: "get",
        params: this.queryParams,
      })
        .then((response) => {
          this.taskList = response.rows;
          this.total = response.total;
          this.loading = false;

          //判断是否有busId，并且列表有有匹配的数据，则打开该数据
          if (this.busId) {
            this.taskList.forEach((item) => {
              if (item.contractId == this.busId) {
                this.busId = "";
                this.toAudit(item);
              }
            });
          }
        })
        .then(() => {});
    },
    toAudit(item) {
      const data = {
        processDefinitionKey: item.processDefinitionKey,
        instanceId: item.instanceId,
        contractId: item.contractId,
        taskId: item.taskId,
        taskDefKey: item.taskDefKey,
        isSelf: false,
        isAudit: false, // 是否可以审批
        hasCancel: false, // 可不可以撤销
        showReject: item.flowType !== "stamp", // 是否有回退按钮
        flowType: item.flowType,
      };
      if (item.taskId > 0) {
        data.isAudit = true;
        data.hasCancel = false;
      }
      this.$nextTick(() => {
        this.formVisible = true;
        this.$emit("hideTab");
        this.$nextTick(() => {
          this.$refs.auditForm.init(data);
        });
      });
    },
    colseForm(isRefresh) {
      this.formVisible = false;
      this.$emit("showTab");
      if (isRefresh) this.getList();
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        taskId: null,
        taskName: null,
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map((item) => item.id);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
      this.selection = selection;
    },
  },
};
</script>

<style scoped lang="scss">
.flow-selelct {
  ::v-deep .el-input {
    .el-input__suffix {
      height: 90%;
    }
  }
}
</style>
