<template>
  <div>
    <el-dialog
      class="zn-el-dialog"
      title="合同要素表单"
      :visible.sync="visible"
      width="700px"
      close-on-click-modal
    >
      <div style="height: 300px; padding: 16px">
        <el-form
          ref="ruleForm"
          :model="ruleForm"
          :rules="rules"
          label-width="110px"
          class="demo-ruleForm"
        >
          <el-form-item label="合同要素名称" prop="elementName">
            <el-input
              v-model="ruleForm.elementName"
              type="text"
              maxlength="20"
              show-word-limit
            />
          </el-form-item>
          <el-form-item label="合同要素类型" prop="elementType" required>
            <el-radio-group
              v-model="ruleForm.elementType"
              @change="onElementType"
            >
              <el-radio label="0">字段库</el-radio>
              <el-radio label="1">条款库</el-radio>
              <el-radio label="2">签约方</el-radio>
            </el-radio-group>
          </el-form-item>

          <el-form-item
            v-if="ruleForm.elementType == 0"
            :key="0"
            label="关联字段"
            prop="objectCode"
            :rules="[
              {
                required: true,
                message: '关联字段不能为空',
                trigger: 'change',
              },
            ]"
          >
            <el-select v-model="ruleForm.objectCode">
              <el-option
                v-for="item in arrFields"
                :key="item.id"
                :label="item.name"
                :value="item.id.toString()"
              />
            </el-select>
          </el-form-item>
          <!-- <el-form-item label="是否使用模板库" v-if="ruleForm.elementType == 1">
            <div>
              <el-checkbox v-model="ruleForm.isClause">是</el-checkbox>
            </div>
          </el-form-item> -->
          <el-form-item
            v-if="ruleForm.elementType == 1 "
            :key="1"
            label="关联条款库"
            prop="objectCode"
            :rules="[
              {
                required: true,
                message: '关联条款不能为空',
                trigger: 'change',
              },
            ]"
          >
            <ZnSelectClause
              ref="ZnSelectClause"
              v-model="ruleForm.objectCode"
            />
          </el-form-item>

          <el-form-item
            v-if="ruleForm.elementType == 2"
            :key="2"
            label="签约方主体"
            required
          >
            <el-row>
              <el-col :span="6">
                <el-form-item
                  label-width="10px"
                  prop="objectType"
                  :rules="[
                    {
                      required: true,
                      message: '签约方不能为空',
                      trigger: 'change',
                    },
                  ]"
                >
                  <el-select v-model="ruleForm.objectType">
                    <el-option
                      v-for="(item, index) in arrSignType"
                      :key="index"
                      value=""
                      placeholder="签约方"
                      :label="item.label"
                      :value="item.value"
                    />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="18">
                <el-form-item
                  label-width="10px"
                  prop="objectCode"
                  :rules="[
                    {
                      required: true,
                      message: '主体信息字段不能为空',
                      trigger: 'change',
                    },
                  ]"
                >
                  <el-select v-model="ruleForm.objectCode">
                    <el-option
                      v-for="(item, index) in arrSignBody"
                      :key="index"
                      value=""
                      placeholder="主体信息字段"
                      :label="item.name"
                      :value="item.keyId"
                    />
                  </el-select>
                </el-form-item>
              </el-col>
            </el-row>
          </el-form-item>
        </el-form>
      </div>
      <div
        style="border-top: 1px solid #eee; text-align: center; padding: 10px"
      >
        <el-button size="small" @click="visible = false">取 消</el-button>
        <el-button size="small" type="primary" @click="onOK">确定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import ZnSelectClause from './ZnSelectClause/index.vue'
import Genid from '@/utils/snowflake.js'

import {
  draftElementCreate,
  draftElementInfo,
  draftElementUpdate,
  listClauseType,
  listFields,
  listSubjectFields
} from '@/api/contract/wordEditor'
const initFormData = {
  elementName: undefined, // 合同元素名称，word书签名
  elementType: '0', // 合同要素类型， 0 字段库 1 条款库 2签约方
  objectCode: undefined, // 对应库编号，对象的编号（ID）
  objectName: undefined, // 对应库名称，字段名/条款库名/签约方名
  objectType: undefined, // 签约方类型，甲1、乙2 丙3 丁 4； 默认是0
  content: undefined, // 元素
  docId: undefined, // 附件id
  templateId: undefined, // 模板ID
  isClause: true // 是否使用条款库
}
export default {
  name: 'ModalReminder',
  components: { ZnSelectClause },
  // beforeDestroy() {
  //   this.$refs.ruleForm.resetFields()
  // },
  inject: ['onlyoffice'],
  data() {
    return {
      arrFields: [],
      arrSignType: [
        { value: '1', label: '甲' },
        { value: '2', label: '乙' },
        { value: '3', label: '丙' },
        { value: '4', label: '丁' }
      ],
      arrSignBody: [],
      arrClauseType: [],
      visible: false,
      ruleForm: { ...initFormData },
      oldElementName: '',
      rules: {
        elementName: [
          { required: true, message: '请填写要素名称', trigger: 'blur' },
          { min: 2, max: 20, message: '长度在 3 到 5 个字符', trigger: 'blur' }
        ],
        elementType: [
          { required: true, message: '必选一个', trigger: 'change' }
        ]
      }
    }
  },
  methods: {
    onElementType() {
      (this.ruleForm.objectType = undefined),
      (this.ruleForm.objectCode = undefined),
      (this.ruleForm.objectName = undefined)
      this.$nextTick(() => {
        this.$refs.ruleForm.clearValidate()
      })
    },
    async onOK() {
      const valid = await this.$refs.ruleForm.validate()
      if (!valid) return
      if (!this.oldElementName && this.ruleForm.id) {
        this.$message.error('旧书签不存在')
        return
      }

      try {
        if (this.ruleForm.elementType == 1) {
          if (this.ruleForm.isClause) {
            const { clauseName, claustTypeId, clauseContent } =
              this.$refs.ZnSelectClause.getOptions()[0]
            this.ruleForm.objectName = clauseName
            this.ruleForm.content = clauseContent
            this.ruleForm.objectType = '1'
          } else {
            this.ruleForm.objectType = '0'
            this.ruleForm.objectName = this.ruleForm.elementName
            this.ruleForm.objectCode = '0'
          }
        }
        if (this.ruleForm.elementType == 0) {
          this.arrFields.findIndex((item) => {
            if (item.id == this.ruleForm.objectCode) {
              this.ruleForm.objectName = item.name
            }
          })
        }
        if (this.ruleForm.elementType == 2) {
          this.arrSignBody.findIndex((item) => {
            if (item.keyId == this.ruleForm.objectCode) {
              this.ruleForm.objectName = item.name
            }
          })
        }

        if (this.ruleForm.id) {
          const res = await draftElementUpdate(this.ruleForm)
          this.onlyoffice().updateContentControl('' + this.ruleForm.docId, this.ruleForm.elementName)
        } else {
          // 添加contentControl
          var tempSnowflake = new Genid({ WorkerId: 1 })
          this.ruleForm.docId = tempSnowflake.NextId()

          const res = await draftElementCreate(this.ruleForm)
          this.onlyoffice().addContentControl('' + this.ruleForm.docId, this.ruleForm.elementName)
        }

        this.$emit('change')
        this.visible = false
        this.$message.success('保存成功！')
      } catch (e) {
        this.$message.error('保存失败！')
      }
    },
    async open(data = {}) {
      this.oldElementName = ''
      this.getFields()
      this.getSubjectFields()
      this.visible = true
      if (data.id) {
        const res = await draftElementInfo(data.id)
        this.oldElementName = res.data.elementName
        data = res.data
        if (data.objectType == '1') {
          data.isClause = true
        }
      } else {
        data = Object.assign(initFormData, data)
      }

      this.$nextTick(() => {
        this.$refs.ruleForm.resetFields()
        this.ruleForm = Object.assign({}, data)
        if (
          this.ruleForm.id &&
          data.objectCode &&
          data.objectName &&
          this.ruleForm.elementType == 1
        ) {
          this.$nextTick(() => {
            if (data.isClause) {
              this.$refs.ZnSelectClause.setOptions([
                { clauseCode: data.objectCode, clauseName: data.objectName }
              ])
            }
          })
        }
      })
    },
    // 关联字段列表
    async getFields() {
      const { data } = await listFields()

      this.arrFields = data
    },

    // 签约主体库列表
    async getSubjectFields() {
      const { data } = await listSubjectFields(this.ruleForm.objectType)
      this.arrSignBody = data
    },
    close(done) {
      done()
    }
  }
}
</script>
<style>
.el-dialog:not(.is-fullscreen) {
  margin-top: 16vh !important;
}
.zn-el-dialog .el-dialog__body {
  padding: 0px !important;
}
.el-dialog__header {
  padding: 10px !important;
  border-bottom: 1px solid #eee;
}
.el-dialog__headerbtn {
  top: 13px;
}
</style>
<style lang="scss" scoped>
.zn-chat-topic-quote {
  padding: 10px;
  background: #f9f9f9;
  text-align: justify;
}
</style>
