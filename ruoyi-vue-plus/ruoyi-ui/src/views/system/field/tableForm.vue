<template>
  <!-- 添加或修改元素管理对话框 -->
  <el-dialog
    :title="title"
    :visible.sync="open"
    width="500px"
    append-to-body
    :close-on-click-modal="false"
  >
    <el-form ref="form" :model="form" :rules="rules" label-width="100px">
      <el-form-item label="表头名称" prop="name">
        <el-input
          v-model="form.name"
          placeholder="请输入表头名称"
          maxlength="10"
          show-word-limit
          :disabled="form.id > 0"
        />
      </el-form-item>
      <el-form-item label="表头ID" prop="keyId">
        <el-input
          v-model="form.keyId"
          placeholder="请输入表头ID"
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
        >
          <el-option label="文本" value="1" />
          <el-option label="整型" value="9" />
          <el-option label="浮点型" value="a" />
        </el-select>
        <br>
        <el-checkbox v-model="form.json.required">必填项</el-checkbox>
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
</template>

<script>
import { addTableField, updateTableField } from '@/api/system/tableField'

export default {
  data() {
    return {
      // 按钮loading
      buttonLoading: false,
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 表单参数
      form: {
        fieldId: '',
        json: {
          required: true,
          min: 0,
          max: 99999,
          minLength: 1,
          maxLength: 20,
          minFloat: 0,
          maxFloat: 9999999999999.99
        }
      },
      // 表单校验
      rules: {
        name: [
          { required: true, message: '表头名称不能为空', trigger: 'blur' }
        ],
        keyId: [{ required: true, message: '表头ID不能为空', trigger: 'blur' }],
        type: [{ required: true, message: '类型不能为空', trigger: 'change' }],
        'json.minLength': [
          { type: 'number', message: '必须为数字值', trigger: 'blur' },
          { required: true, message: '该项为必填项', trigger: 'blur' },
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
          { required: true, message: '该项为必填项', trigger: 'blur' },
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
                if (value < this.form.minLength) {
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
          { required: true, message: '该项为必填项', trigger: 'blur' },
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
          { required: true, message: '该项为必填项', trigger: 'blur' },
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
          { required: true, message: '该项为必填项', trigger: 'blur' },
          {
            pattern: /^[1-9]\d*\.\d*|0\.\d*[1-9]\d*|0?\.0+|0|[1-9]\d*$/,
            message: '请输入正确的浮点数',
            trigger: 'blur'
          }
        ],
        'json.maxFloat': [
          { required: true, message: '该项为必填项', trigger: 'blur' },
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
  created() {},
  methods: {
    // 初始化
    create(data) {
      this.open = true
      this.form = {
        fieldId: '',
        json: {
          required: true,
          min: 0,
          max: 99999,
          minLength: 1,
          maxLength: 20,
          minFloat: 0,
          maxFloat: 9999999999999.99
        }
      }
      this.form.fieldId = data.id
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs['form'].validate((valid) => {
        if (valid) {
          this.buttonLoading = true
          if (this.form.id != null) {
            updateTableField(this.form)
              .then((response) => {
                this.$modal.msgSuccess('修改成功')
                this.open = false
                this.getList()
              })
              .finally(() => {
                this.buttonLoading = false
              })
          } else {
            addTableField(this.form)
              .then((response) => {
                this.$modal.msgSuccess('新增成功')
                this.open = false
                this.$emit('refresh', true)
              })
              .finally(() => {
                this.buttonLoading = false
              })
          }
        }
      })
    }
  }
}
</script>
