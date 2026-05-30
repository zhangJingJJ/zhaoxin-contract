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
        >
          <el-col :span="6">
            <el-form-item label="消息标题" prop="title">
              <el-input
                v-model="queryParams.title"
                placeholder="请输入消息标题"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="发送方式" prop="type">
              <el-select
                v-model="queryParams.type"
                placeholder="请选择发送方式"
                clearable
              >
                <el-option
                  v-for="dict in dict.type.notify_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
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
      <div class="Jcommon-layout-main Jflex-main">
        <div class="Jcommon-head">

        </div>

        <JTable
          v-loading="loading"
          :has-c="false"
          :has-no="true"
          :data="logList"
          @selection-change="handleSelectionChange"
        >
          <el-table-column label="消息标题" align="center" prop="title" />
          <el-table-column label="发送方式" align="center" prop="type">
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.notify_type"
                :value="scope.row.type"
              />
            </template>
          </el-table-column>
          <el-table-column label="接收人" align="center" prop="receiver" />
          <el-table-column
            label="推送内容"
            align="center"
            prop="content"
            width="400"
          >
            <template slot-scope="scope">
              <el-tooltip
                :content="scope.row.content"
                placement="top"
                effect="light"
              >
                <span class="largeText3">
                  {{ scope.row.content }}
                </span>
              </el-tooltip>
            </template>
          </el-table-column>
          <el-table-column
            label="推送时间"
            align="center"
            prop="sendTime"
            width="180"
          >
            <template slot-scope="scope">
              <span>{{ parseTime(scope.row.sendTime) }}</span>
            </template>
          </el-table-column>
          <el-table-column label="推送状态" align="center" prop="sendStatus" />
          <el-table-column label="发送次数" align="center" prop="sendNum" />
          <el-table-column label="失败原因" align="center" prop="result" />
          <el-table-column label="备注" align="center" prop="remarks" min-width="300px" />
        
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
    <!-- 添加或修改消息通知记录对话框 -->
    <el-dialog
      :title="title"
      :visible.sync="open"
      width="500px"
      append-to-body
      :close-on-click-modal="false"
    >
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="消息标题" prop="title">
          <el-input
            v-model="form.title"
            placeholder="请输入消息标题"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="发送方式：1短信 2邮件 3微信" prop="type">
          <el-select
            v-model="form.type"
            placeholder="请选择发送方式：1短信 2邮件 3微信"
          >
            <el-option
              v-for="dict in dict.type.notify_type"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="接收人" prop="receiver">
          <el-input
            v-model="form.receiver"
            placeholder="请输入接收人"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="发送所需参数Json格式" prop="param">
          <el-input
            v-model="form.param"
            placeholder="请输入发送所需参数Json格式"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="推送内容">
          <editor v-model="form.content" :min-height="192" />
        </el-form-item>
        <el-form-item label="推送时间" prop="sendTime">
          <el-date-picker
            v-model="form.sendTime"
            clearable
            type="datetime"
            value-format="yyyy-MM-dd HH:mm:ss"
            placeholder="请选择推送时间"
          />
        </el-form-item>
        <el-form-item
          label="推送状态 0未推送 1推送成功 2推送失败 -1失败不再发送"
        >
          <el-radio-group v-model="form.sendStatus">
            <el-radio
              v-for="dict in dict.type.notify_type"
              :key="dict.value"
              :label="dict.value"
            >{{ dict.label }}</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="发送次数 超过5次不再发送" prop="sendNum">
          <el-input
            v-model="form.sendNum"
            placeholder="请输入发送次数 超过5次不再发送"
            show-word-limit
          />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button
          :loading="buttonLoading"
          type="primary"
          @click="submitForm"
        >确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listLog, getLog, delLog, addLog, updateLog } from '@/api/notify/log'

export default {
  name: 'Log',
  dicts: ['notify_type'],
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
      // 消息通知记录表格数据
      logList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        title: undefined,
        type: undefined,
        receiver: undefined,
        param: undefined,
        content: undefined,
        sendTime: undefined,
        sendStatus: undefined,
        sendNum: undefined,
        result: undefined,
        remarks: undefined
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        id: [{ required: true, message: 'ID不能为空', trigger: 'blur' }],
        title: [
          { required: true, message: '消息标题不能为空', trigger: 'blur' }
        ],
        type: [
          {
            required: true,
            message: '发送方式：1短信 2邮件 3微信不能为空',
            trigger: 'change'
          }
        ],
        receiver: [
          { required: true, message: '接收人不能为空', trigger: 'blur' }
        ],
        param: [
          {
            required: true,
            message: '发送所需参数Json格式不能为空',
            trigger: 'blur'
          }
        ],
        content: [
          { required: true, message: '推送内容不能为空', trigger: 'blur' }
        ],
        sendTime: [
          { required: true, message: '推送时间不能为空', trigger: 'blur' }
        ],
        sendStatus: [
          {
            required: true,
            message:
              '推送状态 0未推送 1推送成功 2推送失败 -1失败不再发送不能为空',
            trigger: 'blur'
          }
        ],
        sendNum: [
          {
            required: true,
            message: '发送次数 超过5次不再发送不能为空',
            trigger: 'blur'
          }
        ],
        result: [
          { required: true, message: '推送失败原因不能为空', trigger: 'blur' }
        ],
        delFlag: [
          {
            required: true,
            message: '0 未删除 1 已删除不能为空',
            trigger: 'blur'
          }
        ],
        remarks: [{ required: true, message: '备注不能为空', trigger: 'blur' }],
        tenantId: [
          { required: true, message: '租户id不能为空', trigger: 'blur' }
        ]
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    /** 查询消息通知记录列表 */
    getList() {
      this.loading = true
      listLog(this.queryParams).then((response) => {
        this.logList = response.rows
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
        title: undefined,
        type: undefined,
        receiver: undefined,
        param: undefined,
        content: undefined,
        sendTime: undefined,
        sendStatus: '0',
        sendNum: undefined,
        result: undefined,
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
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map((item) => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
  }
}
</script>
