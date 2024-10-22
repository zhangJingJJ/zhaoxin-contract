<template>
  <div class="app-container">
    <el-row :gutter="20">
      <!--任务类型-->
      <el-col :span="4" :xs="24">
        <div class="head-container">
          <el-input
            v-model="searchTaskName"
            placeholder="请输入类型名称"
            clearable
            size="small"
            prefix-icon="el-icon-search"
            style="margin-bottom: 20px"
          />
          <el-table
            :data="taskListData"
            :show-header="false"
            style="width: 100%"
          >
            <el-table-column prop="label">
              <template slot-scope="scope">
                <a @click="taskTypeCheck(scope.row)">{{ scope.row.label }}</a>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </el-col>
      <!--任务配置-->
      <el-col :span="20" :xs="24">
        <el-container>
          <el-main>
            <el-form
              ref="form"
              :model="form"
              :rules="rules"
              label-width="150px"
            >
              <el-form-item label="任务类型" prop="taskType">
                <el-select v-model="form.taskType" placeholder="请选择任务类型" :disabled="true">
                  <el-option
                    v-for="dict in dict.type.CONF_TASK_TYPE"
                    :key="dict.value"
                    :label="dict.label"
                    :value="parseInt(dict.value)"
                  />
                </el-select>
              </el-form-item>
              <el-form-item label="超期提醒规则设置" required>
                <el-table :data="tableData" style="width: 100%">
                  <el-table-column
                    prop="level"
                    label="超期等级"
                    width="80"
                    align="center"
                  />
                  <el-table-column
                    prop="color"
                    label="颜色"
                    width="70"
                    align="center"
                  >
                    <template slot-scope="scope">
                      <div
                        :style="{ backgroundColor: scope.row.color }"
                        style="width: 20px; height: 20px; margin-left: 10px"
                      />
                    </template>
                  </el-table-column>
                  <el-table-column label="风险规则" align="center">
                    <template slot-scope="scope">
                      任务到期&nbsp;
                      <el-select
                        v-model="scope.row.firstType"
                        size="mini"
                        style="width: 70px"
                        placeholder=""
                      >
                        <el-option
                          v-for="dict in dict.type.CONF_OVERDUE_REMIND_TYPE"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        />
                      </el-select>
                      &nbsp;
                      <el-input-number
                        v-model="scope.row.firstDay"
                        size="mini"
                        :min="0"
                        label="描述文字"
                        style="width:100px"
                      />
                      &nbsp;天——
                      <el-select
                        v-model="scope.row.secondType"
                        size="mini"
                        style="width: 70px"
                        placeholder=""
                        @change="typeChange"
                      >
                        <el-option
                          v-for="dict in dict.type.CONF_OVERDUE_REMIND_TYPE"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        />
                        <el-option label="不限期" value="2" />
                      </el-select>
                      &nbsp;
                      <el-input-number
                        v-if="scope.row.secondType !== '2'"
                        v-model="scope.row.secondDay"
                        size="mini"
                        :min="0"
                        label="描述文字"
                        style="width:100px"
                      />
                      <span v-if="scope.row.secondType !== '2'">&nbsp;天</span>
                    </template>
                  </el-table-column>
                </el-table>
              </el-form-item>
              <el-form-item
                label="提醒规则"
                prop="remindRule"
                style="width: 300px"
              >
                <el-input
                  v-model="form.remindRule"
                  placeholder="请输入提醒规则"
                  show-word-limit
                />
              </el-form-item>
              <el-form-item>
                <el-button
                  :loading="buttonLoading"
                  type="primary"
                  size="small"
                  @click="submitForm"
                >保 存</el-button>
              </el-form-item>
            </el-form>
          </el-main>
        </el-container>
      </el-col>
    </el-row>
  </div>
</template>
<script>
import {
  getOverdueRemind,
  addOverdueRemind,
  updateOverdueRemind
} from '@/api/conf/overdueRemind'

export default {
  name: 'OverdueRemind',
  dicts: ['CONF_OVERDUE_REMIND_TYPE', 'CONF_TASK_TYPE'],
  data() {
    return {
      // 按钮loading
      buttonLoading: false,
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
      // 超期提醒表格数据
      overdueRemindList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      taskListData: undefined,
      searchTaskName: undefined,
      tableData: [
        {
          level: '高',
          id: 'HIGH',
          color: '#F56C6C',
          firstType: '',
          firstDay: '',
          secondType: '',
          secondDay: ''
        },
        {
          level: '中',
          id: 'MIDDLE',
          color: '#E6A23C',
          firstType: '',
          firstDay: '',
          secondType: '',
          secondDay: ''
        },
        {
          level: '低',
          id: 'LOW',
          color: '#00FF66',
          firstType: '',
          firstDay: '',
          secondType: '',
          secondDay: ''
        }
      ],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        taskType: undefined,
        taskName: undefined
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        id: [{ required: true, message: '主键不能为空', trigger: 'blur' }],
        taskType: [
          { required: true, message: '任务类型不能为空', trigger: 'change' }
        ],
        remindRule: [
          { required: true, message: '提醒规则不能为空', trigger: 'blur' }
        ],
        highFirstType: [
          {
            required: true,
            message: '高级第一个类型不能为空',
            trigger: 'change'
          }
        ],
        highFirstDay: [
          {
            required: true,
            message: '高级第一个天数不能为空',
            trigger: 'blur'
          }
        ],
        highSecondType: [
          {
            required: true,
            message: '高级第二个类型不能为空',
            trigger: 'change'
          }
        ],
        highSecondDay: [
          { required: true, message: '高级第二个天不能为空', trigger: 'blur' }
        ],
        middleFirstType: [
          {
            required: true,
            message: '中间第一个类型不能为空',
            trigger: 'change'
          }
        ],
        middleFirstDay: [
          {
            required: true,
            message: '中间第一个天数不能为空',
            trigger: 'blur'
          }
        ],
        middleSecondType: [
          {
            required: true,
            message: '中间第二个类型不能为空',
            trigger: 'change'
          }
        ],
        middleSecondDay: [
          {
            required: true,
            message: '中间第二个天数不能为空',
            trigger: 'blur'
          }
        ],
        lowFirstType: [
          {
            required: true,
            message: '低第一个类型不能为空',
            trigger: 'change'
          }
        ],
        lowFirstDay: [
          { required: true, message: '低第一个天不能为空', trigger: 'blur' }
        ],
        lowSecondType: [
          {
            required: true,
            message: '低第二个类型不能为空',
            trigger: 'change'
          }
        ],
        lowSecodeDay: [
          { required: true, message: '低第二个天不能为空', trigger: 'blur' }
        ]
      }
    }
  },
  watch: {
    // 任务类型查询筛选
    searchTaskName(val) {
      const tmplist = this.dict.type['CONF_TASK_TYPE']
      this.taskListData = tmplist.filter((data) => {
        return data.label.indexOf(val) > -1
      })
    }
  },
  created() {
    this.getTaskListData()
  },
  methods: {
    typeChange(value) {
      // console.log(value);
    },
    getTaskListData() {
      this.taskListData = this.dict.type['CONF_TASK_TYPE']
      const row = {
        label: '收款任务',
        value: '1'
      }
      this.taskTypeCheck(row)
    },
    // 表单重置
    reset() {
      this.form = {
        id: undefined,
        taskType: undefined,
        remindRule: undefined,
        highFirstType: undefined,
        highFirstDay: undefined,
        highSecondType: undefined,
        highSecondDay: undefined,
        middleFirstType: undefined,
        middleFirstDay: undefined,
        middleSecondType: undefined,
        middleSecondDay: undefined,
        lowFirstType: undefined,
        lowFirstDay: undefined,
        lowSecondType: undefined,
        lowSecodeDay: undefined,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        delFlag: undefined,
        remarks: undefined,
        tenantId: undefined
      }
      this.resetForm('form')
    },

    /** 提交按钮 */
    submitForm() {
      this.$refs['form'].validate((valid) => {
        if (valid) {
          this.buttonLoading = true
          // 封装数据
          this.form.highFirstType = this.tableData[0].firstType
          this.form.highFirstDay = this.tableData[0].firstDay
          this.form.highSecondType = this.tableData[0].secondType
          if (this.form.highSecondType === '2') {
            this.form.highSecondDay = 0
          } else {
            this.form.highSecondDay = this.tableData[0].secondDay
          }

          this.form.middleFirstType = this.tableData[1].firstType
          this.form.middleFirstDay = this.tableData[1].firstDay
          this.form.middleSecondType = this.tableData[1].secondType
          this.form.middleSecondDay = this.tableData[1].secondDay
          this.form.lowFirstType = this.tableData[2].firstType
          this.form.lowSecondType = this.tableData[2].secondType
          this.form.lowFirstDay = this.tableData[2].firstDay
          this.form.lowSecodeDay = this.tableData[2].secondDay

          if (this.form.id != null) {
            updateOverdueRemind(this.form)
              .then((response) => {
                this.$modal.msgSuccess('修改成功')
                this.open = false
              })
              .finally(() => {
                this.buttonLoading = false
              })
          } else {
            addOverdueRemind(this.form)
              .then((response) => {
                this.$modal.msgSuccess('新增成功')
                this.open = false
              })
              .finally(() => {
                this.buttonLoading = false
              })
          }
        }
      })
    },
    // 任务类型点击事件
    taskTypeCheck(row) {
      this.queryParams.taskType = row.value
      this.queryParams.taskName = row.label

      this.loading = true
      this.reset()
      const taskType = row.value
      getOverdueRemind(taskType).then((response) => {
        this.loading = false
        // 解析
        this.tableData[0].firstType = response.data.highFirstType
        this.tableData[0].firstDay = response.data.highFirstDay
        this.tableData[0].secondType = response.data.highSecondType
        this.tableData[0].secondDay = response.data.highSecondDay
        this.tableData[1].firstType = response.data.middleFirstType
        this.tableData[1].firstDay = response.data.middleFirstDay
        this.tableData[1].secondType = response.data.middleSecondType
        this.tableData[1].secondDay = response.data.middleSecondDay
        this.tableData[2].firstType = response.data.lowFirstType
        this.tableData[2].secondType = response.data.lowSecondType
        this.tableData[2].firstDay = response.data.lowFirstDay
        this.tableData[2].secondDay = response.data.lowSecodeDay
        this.form = response.data
      })
    }
  }
}
</script>
