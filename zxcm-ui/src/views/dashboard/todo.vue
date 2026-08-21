<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <div class="Jcommon-layout-main Jflex-main">
        <JTable v-loading="loading" :data="taskList">
          <el-table-column
            label="合同名"
            align="left"
            prop="instanceTitle"
            min-width="180"
          />
          <el-table-column
            label="合同编号"
            align="left"
            prop="contractCode"
            min-width="180"
          >
            <template slot-scope="scope">
              <span v-if="!scope.row.contractCode" style="color:#ccc">合同审批通过后生成</span>
              <span v-if="scope.row.contractCode">{{ scope.row.contractCode }}</span>
            </template>
          </el-table-column>
          <el-table-column label="流程类型" align="center" prop="flowType">
            <template slot-scope="scope">
              <el-tag v-if="scope.row.flowType == 'audit'">合同审批</el-tag>
              <el-tag
                v-if="scope.row.flowType == 'change'"
                type="success"
              >合同变更审批</el-tag>
            </template>
          </el-table-column>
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
            min-width="150"
          />
          <el-table-column
            label="合同摘要"
            align="center"
            prop="remarks"
            width="180"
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
          <!-- <el-table-column label="流程编号" align="left" prop="businessNo" width="170"/>
                    <el-table-column label="合同名" align="left" prop="instanceTitle" min-width="180"/>
                    <el-table-column label="流程类型" align="center" prop="flowType">
                        <template slot-scope="scope">
                            <el-tag v-if="scope.row.flowType == 'audit'">合同审批</el-tag>
                            <el-tag type="success" v-if="scope.row.flowType == 'change'">合同变更审批</el-tag>
                        </template>
                    </el-table-column>
                    <el-table-column label="合同编号" align="left" prop="contractCode" width="150"/>
                    <el-table-column label="任务名称" align="center" prop="taskName" width="150" /> -->
          <el-table-column
            label="任务创建时间"
            align="center"
            prop="createTime"
            width="180"
          />
          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
            width="120"
            fixed="right"
          >
            <template slot-scope="scope">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-s-promotion"
                :disabled="
                  scope.row.taskId == '-1' ||
                    scope.row.taskId == '' ||
                    scope.row.taskId == '-2'
                "
                @click="toAuditPage(scope.row)"
              >
                跳转审批管理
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
  </div>
</template>

<script>
import request from '@/utils/request'
import AuditForm from '../workflow/form/Audit'
export default {
  components: { AuditForm },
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
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        taskId: null,
        taskName: null,
        businessNo: null,
        searchFlow: ['audit', 'change', 'stamp', 'stampChange'],
        taskNameNotLike: '%拟稿人送文%',
        applyUserTask: false
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {},
      formVisible: false
    }
  },
  computed: {
    drafterTaskName() {
      return this.$store.state.settings.drafterTask
    }
  },
  created() {
    this.getList()

    //监听刷新列条事件
    this.$EventBus.$on("listUpdate", (data) => {
      this.getList();
    });
  },
  beforeDestroy(){
    //移除监听事件
    this.$EventBus.$off("listUpdate")
  },
  methods: {
    /** 查询待办列表 */
    getList() {
      this.loading = true
      if (this.drafterTaskName) {
        this.queryParams.taskNameNotLike = '%' + this.drafterTaskName + '%'
      }
      return request({
        url: '/activiti/process/taskList', 
        method: 'get',
        params: this.queryParams
      })
        .then((response) => {
          this.taskList = response.rows
          this.$emit('updateCount', 'auditCount', response.total)
          this.total = response.total
          this.loading = false
        })
        .then(() => {})
    },
    toAuditPage(row) {
      window.sessionStorage.setItem('%%%%to-page-data%%%', JSON.stringify(row))
      this.$router.push({ path: "/auditFlow/contractAuditForm", query: {url: 'home'} });
    }
  }
}
</script>
