<template>
  <div class="app-container Jflex-main systemConfig">
    <el-tabs
      v-model="activeName"
      style="padding: 0 10px"
      @tab-click="handleClick"
    >
      <el-tab-pane
        v-for="item in billRuleList"
        :key="item.id"
        :label="item.name"
        :name="item.code"
      />
    </el-tabs>
    <div style="height: 100%">
      <el-form
        ref="form"
        :model="currentData"
        :rules="rules"
        label-width="100px"
      >
        <h3 style="padding-left: 25px">
          规则设置（编号：{{ currentData.code }}）:
        </h3>
        <el-row :gutter="20">
          <!--
              <el-col :span="12" >
                <el-form-item label="编号名" prop="name">
                  <el-input
                    v-model="form.name"
                    placeholder="请输入编号名"
                    show-word-limit
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="编号编码" prop="code">
                  <el-input
                    v-model="form.code"
                    placeholder="请输入编号编码"
                    show-word-limit
                  />
                </el-form-item>
              </el-col>
              -->
          <el-col :span="24">
            <el-form-item label="规则设置">
              <el-row
                v-for="(item, index) in currentData.ruleArray"
                :key="item.value"
              >
                <el-col :span="1" style="text-align: center">
                  {{ index + 1 }}
                </el-col>
                <el-col :span="6" style="text-align: center">
                  <el-select
                    v-model="currentData.ruleArray[index].type"
                    placeholder="请选择类型"
                    :disabled="form.id"
                    @change="typeChange($event, currentData.ruleArray[index])"
                  >
                    <el-option
                      v-for="dict in dict.type[currentData.code + '_TYPE']"
                      :key="dict.value"
                      :label="dict.label"
                      :value="dict.value"
                    />
                  </el-select>
                </el-col>
                <el-col :span="6">
                  <el-input
                    v-if="currentData.ruleArray[index].type == '1'"
                    v-model="currentData.ruleArray[index].string"
                    placeholder="请输入文本内容"
                    maxlength="10"
                    show-word-limit
                    style="width: 90%"
                  />
                  <el-input
                    v-if="currentData.ruleArray[index].type == '2'"
                    placeholder="请输入文本内容"
                    value="格式：年月日"
                    maxlength="20"
                    style="width: 90%"
                    :disabled="true"
                  />
                </el-col>
                <el-col :span="4">
                  <el-link
                    icon="el-icon-delete"
                    @click="deleteLine(currentData.ruleArray, index)"
                  >删除</el-link>
                </el-col>
              </el-row>
              <el-link
                icon="el-icon-circle-plus-outline"
                @click="addNewLine(currentData.ruleArray)"
              >添加一行</el-link>
            </el-form-item>
          </el-col>
        </el-row>
        <h3 style="padding-left: 25px">流水号设置:</h3>
        <el-row>
          <el-col :span="6">
            <el-form-item label="开始编号" prop="startNumber">
              <el-input-number
                v-model="currentData.startNumber"
                placeholder="请输入开始编号"
                :min="1"
                :max="1000"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="编号位数" prop="numberLength">
              <el-input-number
                v-model="currentData.numberLength"
                placeholder="请输入流水编号位数"
                :min="2"
                :max="10"
              />
            </el-form-item>
          </el-col>
          <!-- <el-col :span="6">
            <el-form-item label="当前流水号" prop="thisNumber">
              <el-input-number
                v-model="currentData.thisNumber"
                placeholder="当前流水号"
                :min="2"
                :max="10"
              />
            </el-form-item>
          </el-col> -->
        </el-row>
        <el-row>
          <el-col :span="6" style="margin: 30px 0">
            <el-form-item>
              <el-button
                :loading="buttonLoading"
                type="primary"
                @click="submitForm"
              >保存</el-button>
            </el-form-item>
          </el-col>
        </el-row>
        <template v-if="false">
          <h3 style="padding-left:25px">扩展设置:</h3>
          <div style="margin: 25px;padding: 20px; border:1px solid #ccc; border-radius: 5px; margin-top: 20px;">

            <el-button size="small" type="primary">添加配置</el-button>

            <el-tabs tab-position="top" style="height: 200px">
              <el-tab-pane label="用户管理">用户管理</el-tab-pane>
            </el-tabs>
          </div>
        </template>
      </el-form>
    </div>
    <!-- 添加或修改编号规则对话框 -->
    <el-dialog
      :title="title"
      :visible.sync="open"
      width="500px"
      append-to-body
      :close-on-click-modal="false"
    />
  </div>
</template>

<script>
import {
  listBillRule,
  getBillRule,
  delBillRule,
  addBillRule,
  updateBillRule
} from '@/api/conf/billRule'

export default {
  name: 'BillRule',
  dicts: [
    'APPROVE_ORDER_RULE_TYPE',
    'CODE_RULE_TYPE',
    'SUB_CODE_RULE_TYPE',
    'SA_CODE_RULE_TYPE',
    'TEMPLATE_TERM_CODE_RULE_TYPE',
    'ARCHIVE_RULE_TYPE',
    'TEMPLATE_RULE_TYPE',
    'CHANGE_ORDER_RULE_TYPE',
    'CONTRACT_ARCHIVE_CODE_RULE_TYPE'
  ],
  data() {
    return {
      activeName: 'APPROVE_ORDER_RULE',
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
      // 编号规则表格数据
      billRuleList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      currentData: {
        rules: [{ type: '1', string: 'abc' }]
      },
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        name: undefined,
        code: undefined,
        rule: undefined,
        thisNumber: undefined,
        startNumber: undefined,
        numberLength: undefined,
        numberType: undefined,
        thisNumberDate: undefined
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        id: [{ required: true, message: 'id不能为空', trigger: 'blur' }],
        name: [{ required: true, message: '编号名不能为空', trigger: 'blur' }],
        code: [
          { required: true, message: '编号编码不能为空', trigger: 'blur' }
        ],
        rule: [
          { required: true, message: '规则设置不能为空', trigger: 'blur' }
        ],
        thisNumber: [
          { required: true, message: '当前流水号不能为空', trigger: 'blur' }
        ],
        startNumber: [
          { required: true, message: '开始编号不能为空', trigger: 'blur' }
        ],
        numberLength: [
          { required: true, message: '流水编号位数不能为空', trigger: 'blur' }
        ],
        numberType: [
          { required: true, message: '编号类型不能为空', trigger: 'change' }
        ],
        thisNumberDate: [
          {
            required: true,
            message: '当前编号生成的时间不能为空',
            trigger: 'blur'
          }
        ]
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    handleClick(tab, event) {
      for (var i in this.billRuleList) {
        if (tab.name == this.billRuleList[i].code) {
          this.currentData = this.billRuleList[i]
          // console.log(this.currentData.code+'_TYPE')
          // console.log(this.dict.type[this.currentData.code+'_TYPE']);
        }
      }
    },
    typeChange(param1, param2) {
      param2.string = ''
    },
    /** 可选项增加一行 */
    addNewLine(data) {
      data.push({
        type: '1'
      })
    },
    deleteLine(data, index) {
      data.splice(index, 1)
    },
    /** 查询编号规则列表 */
    getList() {
      this.loading = true
      listBillRule(this.queryParams).then((response) => {
        this.billRuleList = response.rows
        this.total = response.total
        this.activeName = response.rows[0].code
        this.currentData = response.rows[0]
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
        name: undefined,
        code: undefined,
        rule: undefined,
        thisNumber: undefined,
        startNumber: undefined,
        numberLength: undefined,
        numberType: undefined,
        thisNumberDate: undefined,
        delFlag: undefined,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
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
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加编号规则'
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true
      this.reset()
      const id = row.id || this.ids
      getBillRule(id).then((response) => {
        this.loading = false
        this.form = response.data
        this.open = true
        this.title = '修改编号规则'
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs['form'].validate((valid) => {
        if (valid) {
          this.buttonLoading = true
          if (this.currentData.id != null) {
            updateBillRule(this.currentData)
              .then((response) => {
                this.$modal.msgSuccess('修改成功')
                this.open = false
                // this.getList();
              })
              .finally(() => {
                this.buttonLoading = false
              })
          } else {
            addBillRule(this.currentData)
              .then((response) => {
                this.$modal.msgSuccess('新增成功')
                this.open = false
                this.getList()
              })
              .finally(() => {
                this.buttonLoading = false
              })
          }
        }
      })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids
      this.$modal
        .confirm('是否确认删除编号规则编号为"' + ids + '"的数据项？')
        .then(() => {
          this.loading = true
          return delBillRule(ids)
        })
        .then(() => {
          this.loading = false
          this.getList()
          this.$modal.msgSuccess('删除成功')
        })
        .finally(() => {
          this.loading = false
        })
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download(
        'conf/billRule/export',
        {
          ...this.queryParams
        },
        `billRule_${new Date().getTime()}.xlsx`
      )
    }
  }
}
</script>
<style lang="scss" scoped>
.systemConfig {
  padding: 0;
  >>> .el-card__header {
    padding: 6px 20px;
  }
  >>> .el-tabs--border-card {
    box-shadow: none;
    height: calc(100vh - 120px);
  }
  >>> .el-tabs--border-card > .el-tabs__content {
    padding: 30px 36px 10px 36px;
  }
  .saveBtn {
    width: 100px;
  }
}
</style>
