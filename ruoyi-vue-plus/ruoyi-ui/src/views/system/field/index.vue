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
            <el-form-item label="元素名称" prop="name">
              <el-input
                v-model="queryParams.name"
                placeholder="请输入元素名称"
                clearable
                maxlength="10"
                show-word-limit
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="元素ID" prop="keyId">
              <el-input
                v-model="queryParams.keyId"
                placeholder="请输入元素ID"
                clearable
                maxlength="20"
                show-word-limit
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
          <el-row :gutter="10" class="mb8" style="width: 100%">
            <el-col :span="1.5">
              <el-button
                v-hasPermi="['system:field:add']"
                type="primary"
                plain
                icon="el-icon-plus"
                size="mini"
                @click="handleAdd"
              >新增</el-button>
            </el-col>
            <!--
            <el-col :span="1.5">
              <el-button
                type="success"
                plain
                icon="el-icon-edit"
                size="mini"
                :disabled="single"
                @click="handleUpdate"
                v-hasPermi="['system:field:edit']"
                >修改</el-button
              >
            </el-col>
            <el-col :span="1.5">
              <el-button
                type="danger"
                plain
                icon="el-icon-delete"
                size="mini"
                :disabled="multiple"
                @click="handleDelete"
                v-hasPermi="['system:field:remove']"
                >删除</el-button
              >
            </el-col>

            <el-col :span="1.5">
              <el-button
                type="warning"
                plain
                icon="el-icon-download"
                size="mini"
                @click="handleExport"
                v-hasPermi="['system:field:export']"
                >导出</el-button
              >
            </el-col>-->
            <right-toolbar
              :show-search.sync="showSearch"
              @queryTable="getList"
            />
          </el-row>
        </div>

        <JTable
          v-loading="loading"
          :has-c="false"
          :has-n-o="true"
          :data="fieldList"
          row-key="id"
          :tree-props="{ children: 'children', hasChildren: 'hasC' }"
          @selection-change="handleSelectionChange"
        >
          >
          <el-table-column
            label="元素名称"
            align="left"
            prop="name"
            width="200"
          />
          <el-table-column label="元素ID" align="center" prop="keyId" />
          <el-table-column label="类型" align="center" prop="type">
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.INPUT_TYPE"
                :value="scope.row.type"
              />
            </template>
          </el-table-column>
          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
          >
            <template slot-scope="scope">
              <el-button
                v-if="scope.row.type == '8'"
                v-hasPermi="['system:field:edit']"
                size="mini"
                type="text"
                icon="el-icon-circle-plus-outline"
                @click="addTableLine(scope.row)"
              >添加表头</el-button>
              <el-button
                v-if="scope.row.type !== '8' && !scope.row.fieldId"
                v-hasPermi="['system:field:edit']"
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
              >修改</el-button>
              <el-button
                v-if="!scope.row.fieldId"
                v-hasPermi="['system:field:remove']"
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDelete(scope.row)"
              >删除</el-button>
              <el-button
                v-if="scope.row.fieldId"
                v-hasPermi="['system:field:remove']"
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleTableFieldDelete(scope.row)"
              >删除</el-button>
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
    <!-- 添加或修改元素管理对话框 -->
    <el-dialog
      :title="title"
      :visible.sync="open"
      width="500px"
      append-to-body
      :close-on-click-modal="false"
    >
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="元素名称" prop="name">
          <el-input
            v-model="form.name"
            placeholder="请输入元素名称"
            maxlength="10"
            show-word-limit
            :disabled="form.id > 0"
          />
        </el-form-item>
        <el-form-item label="元素ID" prop="keyId">
          <el-input
            v-model="form.keyId"
            placeholder="请输入元素ID"
            maxlength="20"
            show-word-limit
            :disabled="form.id > 0"
          />
        </el-form-item>
        <el-form-item label="类型" prop="type">
          <el-select
            v-model="form.type"
            placeholder="请选择类型"
            :disabled="form.id > 0"
            @change="typeChange"
          >
            <el-option
              v-for="dict in dict.type.INPUT_TYPE"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="是否必填">
          <el-checkbox v-model="form.json.required">是否必填</el-checkbox>
        </el-form-item>
        <el-form-item
          v-if="this.form.type == '7' || this.form.type == '1'"
          label="长度"
          required
        >
          <el-col :span="11">
            <el-form-item prop="json.minLength">
              <el-input
                v-model.number="form.json.minLength"
                placeholder="最小长度"
                maxlength="16"
              />
            </el-form-item>
          </el-col>
          <el-col :span="2" style="text-align: center">-</el-col>
          <el-col :span="11">
            <el-form-item prop="json.maxLength">
              <el-input
                v-model.number="form.json.maxLength"
                placeholder="最大长度"
                maxlength="16"
              />
            </el-form-item>
          </el-col>
        </el-form-item>
        <el-form-item v-if="this.form.type == '9'" label="数据区间" required>
          <el-col :span="11">
            <el-form-item prop="json.min">
              <el-input
                v-model.number="form.json.min"
                placeholder="最小值"
                maxlength="16"
              />
            </el-form-item>
          </el-col>
          <el-col :span="2" style="text-align: center">-</el-col>
          <el-col :span="11">
            <el-form-item prop="json.max">
              <el-input
                v-model.number="form.json.max"
                placeholder="最大长度"
                maxlength="16"
              />
            </el-form-item>
          </el-col>
        </el-form-item>
        <el-form-item v-if="this.form.type == 'a'" label="数据区间" required>
          <el-col :span="11">
            <el-form-item prop="json.minFloat">
              <el-input
                v-model="form.json.minFloat"
                placeholder="最小值"
                maxlength="16"
              />
            </el-form-item>
          </el-col>
          <el-col :span="2" style="text-align: center">-</el-col>
          <el-col :span="11">
            <el-form-item prop="json.maxFloat">
              <el-input
                v-model="form.json.maxFloat"
                placeholder="最大长度"
                maxlength="16"
              />
            </el-form-item>
          </el-col>
        </el-form-item>
        <el-form-item
          v-if="
            this.form.type == '2' ||
              this.form.type == '3' ||
              this.form.type == '4' ||
              this.form.type == '6'
          "
          label="可选值"
          required
        >
          <el-row
            v-for="(item, index) in this.form.json.options"
            :key="item.value"
          >
            <el-col :span="4" style="text-align: center">
              字段{{ index + 1 }}
            </el-col>
            <el-col :span="16">
              <el-input
                v-model="form.json.options[index].label"
                placeholder="请输入内容"
                maxlength="20"
                show-word-limit
                style="width: 90%"
              />
            </el-col>
            <el-col :span="4">
              <el-link
                icon="el-icon-delete"
                @click="deleteLine(index)"
              >删除</el-link>
            </el-col>
          </el-row>
          <el-link
            icon="el-icon-circle-plus-outline"
            @click="addNewLine"
          >添加一行</el-link>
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
    <add-table-line
      v-if="addTableLineShow"
      ref="addTableLine"
      @refresh="refresh"
    />
  </div>
</template>

<script>
import {
  listField,
  getField,
  delField,
  addField,
  updateField
} from '@/api/system/field'
import { delTableField } from '@/api/system/tableField'
import addTableLine from './tableForm.vue'

export default {
  dicts: ['INPUT_TYPE'],
  components: { addTableLine },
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
      // 是否显示新增表头表单
      addTableLineShow: false,
      // 总条数
      total: 0,
      // 元素管理表格数据
      fieldList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        id: undefined,
        name: undefined,
        keyId: undefined
      },
      // 表单参数
      form: {
        json: {
          min: 0,
          max: 99999,
          minLength: 0,
          maxLength: 20,
          minFloat: 0,
          maxFloat: 9999999999999.99,
          options: [],
          required: false
        }
      },
      // 表单校验
      rules: {
        id: [{ required: false, message: 'id不能为空', trigger: 'blur' }],
        name: [
          { required: false, message: '元素名称不能为空', trigger: 'blur' }
        ],
        keyId: [{ required: false, message: '元素ID不能为空', trigger: 'blur' }],
        type: [{ required: false, message: '类型不能为空', trigger: 'change' }],
        'json.minLength': [
          { type: 'number', message: '必须为数字值', trigger: 'blur' },
          { required: false, message: '该项为必填项', trigger: 'blur' },
          {
            type: 'number',
            min: 0,
            max: 999,
            message: '0-999之间的数字',
            trigger: 'blur'
          }
        ],
        'json.maxLength': [
          { type: 'number', message: '必须为数字值', trigger: 'blur' },
          { required: false, message: '该项为必填项', trigger: 'blur' },
          {
            type: 'number',
            min: 1,
            max: 9999,
            message: '0-9999之间的数字',
            trigger: 'blur'
          },
          {
            validator: (rule, value, callback) => {
              if (value > 0) {
                if (value < this.form.json.minLength) {
                  callback(new Error('不能小于最小长度'))
                } else {
                  callback()
                }
              } else {
                callback()
              }
            },
            trigger: 'blur'
          }
        ],
        'json.min': [
          { type: 'number', message: '必须为数字值', trigger: 'blur' },
          { required: false, message: '该项为必填项', trigger: 'blur' },
          {
            type: 'number',
            min: 0,
            max: 999999999,
            message: '0-999之间的数字',
            trigger: 'blur'
          }
        ],
        'json.max': [
          { type: 'number', message: '必须为数字值', trigger: 'blur' },
          { required: false, message: '该项为必填项', trigger: 'blur' },
          {
            type: 'number',
            min: 1,
            max: 999999999,
            message: '0-9999之间的数字',
            trigger: 'blur'
          },
          {
            validator: (rule, value, callback) => {
              if (value > 0) {
                if (value < this.form.json.min) {
                  callback(new Error('不能小于最小值'))
                } else {
                  callback()
                }
              } else {
                callback()
              }
            },
            trigger: 'blur'
          }
        ],
        'json.minFloat': [
          { required: false, message: '该项为必填项', trigger: 'blur' },
          {
            pattern: /^[1-9]\d*\.\d*|0\.\d*[1-9]\d*|0?\.0+|0|[1-9]\d*$/,
            message: '请输入正确的浮点数',
            trigger: 'blur'
          }
        ],
        'json.maxFloat': [
          { required: false, message: '该项为必填项', trigger: 'blur' },
          {
            pattern: /^[1-9]\d*\.\d*|0\.\d*[1-9]\d*|0?\.0+|0|[1-9]\d*$/,
            message: '请输入正确的浮点数',
            trigger: 'blur'
          },
          {
            validator: (rule, value, callback) => {
              if (Number(value) > 0) {
                if (value < this.form.json.minFloat) {
                  callback(new Error('不能小于最小值'))
                } else {
                  callback()
                }
              } else {
                callback()
              }
            },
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
    /** 查询元素管理列表 */
    getList() {
      this.loading = true
      listField(this.queryParams).then((response) => {
        this.fieldList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    addTableLine(data) {
      this.addTableLineShow = true
      this.$nextTick(() => {
        this.$refs.addTableLine.create(data)
      })
    },
    refresh() {
      this.getList()
    },
    typeChange(param) {
      if (param == '7') {
        this.form.json = {
          min: 0,
          max: 99999,
          minLength: 0,
          maxLength: 2000,
          minFloat: 0,
          maxFloat: 9999999999999.99,
          required: false,
          options: [
            {
              label: '',
              value: 1
            }
          ]
        }
      } else {
        this.form.json = {
          min: 0,
          max: 99999,
          minLength: 0,
          maxLength: 20,
          minFloat: 0,
          maxFloat: 9999999999999.99,
          required: false,
          options: [
            {
              label: '',
              value: 1
            }
          ]
        }
      }
    },
    /** 可选项增加一行 */
    addNewLine(index) {
      this.form.json.options.push({
        label: ''
      })
    },
    deleteLine(index) {
      this.form.json.options.splice(index, 1)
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
        keyId: undefined,
        type: undefined,
        json: {
          min: 0,
          max: 99999,
          minLength: 0,
          maxLength: 20,
          minFloat: 0,
          maxFloat: 9999999999999.99,
          required: false,
          options: [
            {
              label: '',
              value: 1
            }
          ]
        },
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
      this.title = '添加元素管理'
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true
      this.reset()
      const id = row.id || this.ids
      getField(id).then((response) => {
        this.loading = false
        this.form = response.data
        this.form.json = JSON.parse(this.form.json)
        if (!this.form.json.required) {
          this.form.json.required = false
        }
        this.open = true
        this.title = '修改元素管理'
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs['form'].validate((valid) => {
        if (valid) {
          this.buttonLoading = true
          if (this.form.id != null) {
            updateField(this.form)
              .then((response) => {
                this.$modal.msgSuccess('修改成功')
                this.open = false
                this.getList()
              })
              .finally(() => {
                this.buttonLoading = false
              })
          } else {
            addField(this.form)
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
    handleTableFieldDelete(row) {
      const ids = row.id || this.ids
      this.$modal
        .confirm('是否确认删除编号为"' + ids + '"的表头信息？')
        .then(() => {
          this.loading = true
          return delTableField(ids)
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
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids
      this.$modal
        .confirm('是否确认删除元素ID为"' + row.keyId + '"的数据项？')
        .then(() => {
          this.loading = true
          return delField(ids)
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
        'system/field/export',
        {
          ...this.queryParams
        },
        `field_${new Date().getTime()}.xlsx`
      )
    }
  }
}
</script>
