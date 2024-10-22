<template>
  <div class="Jcommon-layout" style="flex-direction: column">
    <el-tabs v-model="activeTab" style="padding-left: 15px; padding-right: 15px; background-color: white" @tab-click="changeTab">
      <el-tab-pane label="工作移交" name="firstTab" />
      <el-tab-pane label="移交记录" name="secondTab" />
    </el-tabs>
    <div v-if="activeTab == 'firstTab'" class="Jcommon-layout-center">
      <!--人员列表-->
      <div v-show="firstShow" class="Jcommon-layout-center">
        <el-row class="Jcommon-search-box" :gutter="16">
          <el-form v-show="showSearch" ref="queryForm" :model="queryParams" size="small" :inline="true" label-width="68px" @submit.native.prevent>
            <el-col :span="6">
              <el-form-item label="移交人名" prop="nickName">
                <el-input
                  v-model="queryParams.nickName"
                  placeholder="请输入移交人名"
                  clearable
                  @keyup.enter.native="handleQuery"
                />
              </el-form-item>
            </el-col>
            <!-- <el-col :span="6">
              <el-form-item label="登录名" prop="userName">
                <el-input
                  v-model="queryParams.userName"
                  placeholder="请输入登录名"
                  clearable
                />
              </el-form-item>
            </el-col> -->
            <el-col :span="6">
              <el-form-item>
                <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
                <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
              </el-form-item>
            </el-col>
          </el-form>
        </el-row>
        <div class="Jcommon-layout-main Jflex-main">
          <JTable v-loading="loading" :has-c="false" :has-no="false" :data="userList">
            <el-table-column label="移交人" align="center" prop="nickName" />
            <el-table-column label="移交人账号" align="center" prop="userName" />
            <el-table-column label="所属部门" align="center" prop="departName" />
            <el-table-column label="角色" align="center" prop="roleName" />
            <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="240">
              <template slot-scope="scope">
                <el-button
                  v-hasPermi="['conf:handover:save']"
                  size="mini"
                  type="text"
                  icon="el-icon-search"
                  @click="handleShowSecond(scope.row)"
                >移交</el-button>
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
      <div v-show="secondShow" class="Jcommon-layout-center Jcommon-search-box" style="flex-direction: column">
        <el-form ref="uploadForm" :model="uploadForm" :rules="uploadRules" :inline="true" label-width="100px">
          <el-row style="display: flex;height: 40px;">
            <el-col :span="20">
              &nbsp;
            </el-col>
            <el-col :span="4">
              <el-button size="mini" type="text" icon="el-icon-plus" @click="submitUploadForm()">确认移交</el-button>
              <el-button size="mini" type="text" icon="el-icon-arrow-left" @click="showFirst()">返回人员列表</el-button>
            </el-col>
          </el-row>
          <el-row style="display: flex;">
            <el-col :span="8">
              <el-form-item label="移交人" prop="fromUserName">
                <el-input v-model="uploadForm.fromUserName" type="text" width="100%" :disabled="true" />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="接收人" prop="toUserArray">
                <el-cascader
                  ref="cascaderItem"
                  v-model="uploadForm.toUserArray"
                  :options="deptPersonOptions"
                  :props="defaultProps"
                  :filterable="true"
                  :show-all-levels="true"
                  style="width: 100%"
                  placeholder="请选择接收人"
                  @change="handleChange"
                />
              </el-form-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="8">
              <el-form-item label="移交理由" prop="reason">
                <el-input v-model="uploadForm.reason" type="textarea" placeholder="请输入移交理由" maxlength="200" show-word-limit />
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>
        <el-tabs v-model="activeName" style="padding-left: 15px; padding-right: 15px; background-color: white" @tab-click="handleTabStep">
          <el-tab-pane label="合同列表" name="first" />
          <el-tab-pane label="任务列表" name="second" />
        </el-tabs>
        <div v-if="activeName == 'first'" class="Jcommon-layout-main Jflex-main">
          <el-row class="Jcommon-search-box" :gutter="16">
            <el-form
              ref="queryContractForm"
              :model="queryContractParams"
              size="small"
              :inline="true"
              label-width="128px"
            >
              <el-col :span="6">
                <el-form-item label="合同名称或编号" prop="contractName">
                  <el-input
                    v-model="queryContractParams.contractName"
                    placeholder="请输入合同名称或编号"
                    clearable
                    maxlength="30"
                    show-word-limit
                  />
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item>
                  <el-button
                    type="primary"
                    icon="el-icon-search"
                    size="mini"
                    @click="handleContractQuery"
                  >搜索</el-button>
                  <el-button
                    icon="el-icon-refresh"
                    size="mini"
                    @click="resetContractQuery"
                  >重置</el-button>
                </el-form-item>
              </el-col>
            </el-form>
          </el-row>
          <JTable ref="contractTable" v-loading="loading" :has-c="true" :has-no="false" :data="contractList" @selection-change="handleSelectionChange">
            <el-table-column v-if="false" label="主键" align="center" prop="id" />
            <el-table-column label="合同编号" align="center" prop="contractCode" />
            <el-table-column label="合同名称" align="center" prop="contractName" />
            <el-table-column label="合同状态" align="center" prop="contractStatus">
              <template slot-scope="scope">
                <dict-tag :options="dict.type.CONTRACT_STATUS" :value="scope.row.contractStatus" />
              </template>
            </el-table-column>
            <el-table-column label="移交身份" align="center" prop="contractRole" />
          </JTable>
          <pagination
            v-show="contractTotal>0"
            :total="contractTotal"
            :page.sync="queryContractParams.pageNum"
            :limit.sync="queryContractParams.pageSize"
            @pagination="getContractList"
          />
        </div>
        <div v-if="activeName == 'second'" class="Jcommon-layout-main Jflex-main">
          <el-row class="Jcommon-search-box" :gutter="16">
            <el-form
              ref="queryTaskForm"
              :model="queryTaskParams"
              size="small"
              :inline="true"
              label-width="128px"
            >
              <el-col :span="6">
                <el-form-item label="合同名称或编号" prop="contractName">
                  <el-input
                    v-model="queryTaskParams.contractName"
                    placeholder="请输入合同名称或编号"
                    clearable
                    maxlength="30"
                    show-word-limit
                  />
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item>
                  <el-button
                    type="primary"
                    icon="el-icon-search"
                    size="mini"
                    @click="handleTaskQuery"
                  >搜索</el-button>
                  <el-button
                    icon="el-icon-refresh"
                    size="mini"
                    @click="resetTaskQuery"
                  >重置</el-button>
                </el-form-item>
              </el-col>
            </el-form>
          </el-row>
          <JTable ref="taskTable" v-loading="loading" :has-c="true" :has-no="false" :data="taskList" @select="handleTaskChange">
            <el-table-column v-if="false" label="主键" align="center" prop="id" />
            <el-table-column label="合同编号" align="center" prop="contractCode" />
            <el-table-column label="合同名称" align="center" prop="contractName" />
            <el-table-column label="合同状态" align="center" prop="contractStatus">
              <template slot-scope="scope">
                <dict-tag :options="dict.type.CONTRACT_STATUS" :value="scope.row.contractStatus" />
              </template>
            </el-table-column>
            <el-table-column label="任务名称" align="center" prop="name" />
            <el-table-column label="移交身份" align="center" prop="contractRole" />
          </JTable>
          <pagination
            v-show="taskTotal>0"
            :total="taskTotal"
            :page.sync="taskParams.pageNum"
            :limit.sync="taskParams.pageSize"
            @pagination="getTaskList"
          />
        </div>
      </div>
    </div>
    <div v-if="activeTab == 'secondTab'" class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form ref="workForm" :model="workParams" size="small" :inline="true" label-width="78px">
          <el-col :span="6">
            <el-form-item label="移交人名" prop="fromUserName">
              <el-input
                v-model="workParams.fromUserName"
                placeholder="请输入"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="接收人名" prop="toUserName">
              <el-input
                v-model="workParams.toUserName"
                placeholder="请输入"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="移交时间" prop="createTimeRange">
              <el-date-picker
                v-model="workParams.createTimeRange"
                type="daterange"
                range-separator="至"
                start-placeholder="开始日期"
                end-placeholder="结束日期"
                value-format="yyyy-MM-dd"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item>
              <el-button type="primary" icon="el-icon-search" size="mini" @click="handleWorkQuery">搜索</el-button>
              <el-button icon="el-icon-refresh" size="mini" @click="resetWorkQuery">重置</el-button>
            </el-form-item>
          </el-col>
        </el-form>
      </el-row>
      <div class="Jcommon-layout-main Jflex-main">
        <JTable v-loading="loading" :has-c="false" :has-no="false" :data="workList">
          <el-table-column v-if="false" label="主键" align="center" prop="id" />
          <el-table-column label="合同名称" align="center" prop="contractName" />
          <el-table-column label="合同编号" align="center" prop="contractCode" />
          <el-table-column label="移交人" align="center" prop="fromUserName" />
          <el-table-column label="移交人部门" align="center" prop="fromUserDepart" />
          <el-table-column label="移交身份" align="center" prop="handoverRole" />
          <el-table-column label="任务名称" align="center" prop="taskName" />
          <el-table-column label="接收人" align="center" prop="toUserName" />
          <el-table-column label="原因" align="center" prop="reason" />
          <el-table-column label="移交时间" align="center" prop="createTime" />
        </JTable>
        <pagination
          v-show="workTotal>0"
          :total="workTotal"
          :page.sync="workParams.pageNum"
          :limit.sync="workParams.pageSize"
          @pagination="getWorkList"
        />
      </div>
    </div>
  </div>
</template>

<script>
import { pageUsers, pageContracts, pageTasks, page, save } from '@/api/conf/workHandover.js'
import { deptTreeSelect } from '@/api/conf/seal'
export default {
  dicts: ['CONTRACT_STATUS'],
  components: { },
  data() {
    return {
      activeTab: 'firstTab',
      // 遮罩层
      loading: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 人员列表
      userList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 第一屏显示 和第二屏幕
      firstShow: true,
      secondShow: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        nickName: undefined,
        userName: undefined
      },
      // 表单参数
      form: {},
      uploadFile: {},
      activeName: 'first',
      uploadForm: {
        reason: undefined,
        toUserArray: []
      },
      uploadRules: {
        toUserArray: [
          { required: true, message: '接收人不能为空', trigger: 'blur' }
        ],
        reason: [
          { required: true, message: '移交理由不能为空', trigger: 'blur' }
        ]
      },
      defaultProps: {
        value: 'id',
        label: 'name',
        disabled: 'disabled'
      },
      deptPersonOptions: undefined,
      contractList: [],
      contractTotal: 0,
      taskList: [],
      taskTotal: 0,
      taskParams: {},
      workList: [],
      workTotal: 0,
      workParams: {
        pageNum: 1,
        pageSize: 10,
        fromUserName: undefined,
        toUserName: undefined,
        createTimeRange: undefined
      },
      workForm: {

      },
      queryContractParams: {
        pageNum: 1,
        pageSize: 50,
        contractName: undefined
      },
      queryContractForm: {},
      queryTaskParams: {
        pageNum: 1,
        pageSize: 10,
        contractName: undefined
      },
      queryTaskForm: {},
      selectTaskIds: [],
      selectContractIds: [],
      selectContracting: false
    }
  },
  created() {
    this.getList()
    this.getTreeselect()
    // 监听更新事件
    this.$EventBus.$on("reloadPage", (data) => {
        this.firstShow = true
        this.secondShow = false
        this.getList();
    });
  },
  beforeDestroy(){
    //移除监听事件
    this.$EventBus.$off("reloadPage")
  },
  methods: {
    /** 查询合同草拟列表 */
    getList() {
      this.loading = true
      pageUsers(this.queryParams).then(response => {
        this.userList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.form = {
        id: undefined,
        contractName: undefined,
        contractCode: undefined,
        archiveName: undefined
      }
      this.resetForm('form')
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
    },
    showFirst() {
      this.uploadFormReset()
      this.firstShow = true
      this.secondShow = false
      this.getList()
    },
    handleShowSecond(row) {
      this.firstShow = false
      this.secondShow = true
      this.selectUserId = row.userId
      this.uploadForm.fromUserName = row.nickName
      this.uploadForm.fromUserId = row.userId
      this.uploadForm.fromUserDepart = row.departName
      this.activeName = 'first'

      this.getContractList()
    },
    handleTabStep() {
      if (this.activeName === 'first') {
        this.getContractList()
      } else {
        this.getTaskList()
      }
    },
    uploadFormReset() {
      // this.resetForm("uploadForm");
      this.uploadForm.fromUserName = undefined
      this.uploadForm.fromUserId = undefined
      this.uploadForm.fromUserDepart = undefined
      this.uploadForm.reason = undefined
      this.uploadForm.toUserArray = undefined
      this.uploadForm.selectContractIds = undefined
      this.uploadForm.selectTaskIds = undefined
    },
    submitUploadForm() {
      this.$refs['uploadForm'].validate(valid => {
        if (valid) {
          if ((!this.selectContractIds || this.selectContractIds.length == 0) && (!this.selectTaskIds || this.selectTaskIds.length === 0)) {
            //
            this.$modal.msgError('请选择移交内容')
            return
          }

          this.loading = true
          var toUserArray = this.uploadForm.toUserArray
          if (toUserArray) {
            var userId = toUserArray[toUserArray.length - 1]
            var departId = toUserArray[toUserArray.length - 2].replace('dept', '')
            this.uploadForm.toUserId = userId
            this.uploadForm.toUserDepartId = departId
          }
          this.uploadForm.selectContractIds = this.selectContractIds
          this.uploadForm.selectTaskIds = this.selectTaskIds

          save(this.uploadForm).then(response => {
            this.$modal.msgSuccess('合同移交成功')
            this.uploadFormReset()
            this.getWorkList()
            this.activeTab = 'secondTab'
            this.selectContractIds = [] // 清空选择的内容
            this.selectTaskIds = [] // 清空选择的任务
            this.showFirst()
          }).finally(() => {
            this.loading = false
          })
        }
      })
    },
    /** 查询部门下拉树结构 */
    getTreeselect() {
      deptTreeSelect().then((response) => {
        this.deptPersonOptions = response.data
      })
    },
    handleChange(value) {
    },
    getTaskList() {
      this.loading = true
      pageTasks({
        userId: this.selectUserId,
        contractName: this.queryTaskParams.contractName
      }).then(response => {
        this.taskList = response.rows
        this.taskTotal = response.total
        this.loading = false
        this.$nextTick(function() {
          this.selectTasks()
        })
      })
    },
    getContractList() {
      this.loading = true
      pageContracts({
        userId: this.selectUserId,
        contractName: this.queryContractParams.contractName
      }).then(response => {
        this.contractList = response.rows
        this.contractTotal = response.total
        this.loading = false

        this.$nextTick(function() {
          this.selectContracts()
        })
      })
    },
    getWorkList() {
      this.loading = true
      page(this.workParams).then(response => {
        this.workList = response.rows
        this.workTotal = response.total
        this.loading = false
      })
    }, /** 搜索按钮操作 */
    handleWorkQuery() {
      this.workParams.pageNum = 1
      this.getWorkList()
    },
    /** 重置按钮操作 */
    resetWorkQuery() {
      this.resetForm('workForm')
      this.handleWorkQuery()
    },
    changeTab(tab, event) {
      if (tab.name === 'secondTab') {
        this.handleWorkQuery()
      }
    },
    handleTaskQuery() {
      this.queryTaskParams.pageNum = 1
      this.getTaskList()
    },
    /** 重置按钮操作 */
    resetTaskQuery() {
      this.resetForm('queryTaskForm')
      this.handleTaskQuery()
    },
    handleContractQuery() {
      this.queryContractParams.pageNum = 1
      this.getContractList()
    },
    /** 重置按钮操作 */
    resetContractQuery() {
      this.resetForm('queryContractForm')
      this.handleContractQuery()
    },
    handleSelectionChange(selection) {
      // console.log(selection);
      if (this.selectContracting) {
        return
      }
      const selectIds = selection.map((item) => item.id)
      const ids = this.contractList.map((item) => item.id)
      // 本页没选择的ids
      const arr = ids.filter((itemA) => !selectIds.some((itemB) => itemA === itemB))
      // 去除没有选择Ids
      const array = this.selectContractIds.filter((itemA) => !arr.some((itemB) => itemA === itemB))
      const array1 = array.concat(selectIds)
      const r = Array.from(new Set(array1))
      this.selectContractIds = r
    },
    handleTaskChange(selection) {
      const selectIds = selection.map((item) => item.id)
      const ids = this.contractList.map((item) => item.id)
      // 本页没选择的ids
      const arr = ids.filter((itemA) => !selectIds.some((itemB) => itemA === itemB))
      // 去除没有选择Ids
      const array = this.selectTaskIds.filter((itemA) => !arr.some((itemB) => itemA === itemB))
      const array1 = array.concat(selectIds)
      const r = Array.from(new Set(array1))
      this.selectTaskIds = r
    },
    selectContracts() {
      for (let i = 0; i < this.contractList.length; i++) {
        if (this.selectContractIds && this.selectContractIds.indexOf(this.contractList[i].id) >= 0) {
          this.$refs.contractTable.$refs.JTable.toggleRowSelection(this.contractList[i], true)
        }
      }
    },
    selectTasks() {
      for (let i = 0; i < this.taskList.length; i++) {
        if (this.selectTaskIds && this.selectTaskIds.indexOf(this.taskList[i].id) >= 0) {
          this.$refs.taskTable.$refs.JTable.toggleRowSelection(this.taskList[i], true)
        }
      }
    }
  }

}
</script>
