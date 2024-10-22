<template>
  <el-dialog
    class="zn-el-dialog"
    title="创建合同要素"
    :visible.sync="visible"
    width="500px"
  >
    <div style="height: 300px;padding:32px 16px;">
      <el-form ref="ruleForm" :model="ruleForm" :rules="rules" label-width="110px" class="demo-ruleForm">
        <el-form-item label="合同要素名称" prop="desc" required>
          <el-input v-model="ruleForm.desc" type="input" />
        </el-form-item>
        <el-form-item label="合同要素类型" prop="mode" required>
          <el-radio-group v-model="ruleForm.mode">
            <el-radio :label="1">表单字段</el-radio>
            <el-radio :label="2">合同条款</el-radio>
          </el-radio-group>

        </el-form-item>
        <el-form-item v-if="ruleForm.mode==1" label="关联字段" prop="desc" required>
          <el-input v-model="ruleForm.desc" type="input" />
        </el-form-item>
        <el-form-item v-if="ruleForm.mode==2" label="关联条款" prop="desc" required>
          <el-input v-model="ruleForm.desc" type="input" />
        </el-form-item>
      </el-form>

    </div>
    <div style="border-top: 1px solid #eee;text-align: center;padding: 10px;">
      <el-button size="small" @click="visible = false">取 消</el-button>
      <el-button size="small" type="primary" @click="visible = true">确定</el-button>
    </div>
  </el-dialog>
</template>

<script>
export default {
  name: 'ModalReminder',
  data() {
    return {
      datas: { type: 'topic',
        title: '大河坎开始打',
        desc: '三大航空黑色柳丁哈萨克等哈手打',
        quote: '稍等哈力度偶的哦速度阿萨老大奶萨，多喝水快点哈看的华师大,如果 visible 属性绑定的变量位于 Vuex 的 store 内，那么 .sync 不会正常工作。此时需要去除 .sync 修饰符，同时监听 Dialog 的 open 和 close 事件，在事件回调中执行 Vuex 中对应的 mutation 更新 visible 属性绑定的变量的值', dateTime: '2023-09-07 16:11:22' },
      visible: false,
      ruleForm: {
        mode: 1,
        name: '',
        region: '',
        date1: '',
        date2: '',
        delivery: false,
        type: [],
        resource: '',
        desc: ''
      },
      rules: {
        name: [
          { required: true, message: '请输入活动名称', trigger: 'blur' },
          { min: 3, max: 5, message: '长度在 3 到 5 个字符', trigger: 'blur' }
        ],
        region: [
          { required: true, message: '请选择活动区域', trigger: 'change' }
        ],
        date1: [
          { type: 'date', required: true, message: '请选择日期', trigger: 'change' }
        ],
        date2: [
          { type: 'date', required: true, message: '请选择时间', trigger: 'change' }
        ],
        type: [
          { type: 'array', required: true, message: '请至少选择一个活动性质', trigger: 'change' }
        ],
        resource: [
          { required: true, message: '请选择活动资源', trigger: 'change' }
        ],
        desc: [
          { required: true, message: '请填写活动形式', trigger: 'blur' }
        ]
      }
    }
  },
  methods: { open() {
    this.visible = true
  },
  close(done) {
    done()
  },
  submitForm(formName) {
    this.$refs[formName].validate((valid) => {
      if (valid) {
        alert('submit!')
      } else {
        console.log('error submit!!')
        return false
      }
    })
  },
  resetForm(formName) {
    this.$refs[formName].resetFields()
  }
  }
}
</script>
<style>
.el-dialog:not(.is-fullscreen) {
  margin-top: 16vh !important;
}
.zn-el-dialog .el-dialog__body {
  padding: 0px!important;
}
.el-dialog__header {
  padding: 10px!important;
  border-bottom: 1px solid #eee;
}
.el-dialog__headerbtn {
  top:13px
}
</style>
<style lang="scss" scoped>
.zn-chat-topic-quote {
  padding: 10px;
  background: #f9f9f9;
  text-align: justify;
}

</style>
