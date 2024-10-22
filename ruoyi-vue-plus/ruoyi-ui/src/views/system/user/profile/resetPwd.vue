<template>
  <el-form ref="form" :model="user" :rules="rules" label-width="80px">
    <el-form-item label="旧密码" prop="oldPassword">
      <el-input v-model="user.oldPassword" placeholder="请输入旧密码" type="password" show-password />
    </el-form-item>
    <el-form-item label="新密码" prop="newPassword">
      <el-input v-model="user.newPassword" placeholder="请输入新密码" type="password" show-password />
    </el-form-item>
    <el-form-item label="确认密码" prop="confirmPassword">
      <el-input v-model="user.confirmPassword" placeholder="请确认密码" type="password" show-password />
    </el-form-item>
    <el-form-item>
      <el-button type="primary" size="mini" @click="submit">保存</el-button>
      <el-button type="danger" size="mini" @click="close">关闭</el-button>
    </el-form-item>
  </el-form>
</template>

<script>
import { updateUserPwd } from '@/api/system/user'

export default {
  data() {
    const validatePass = (rule, value, callback) => {
      //是否包含数字
      const containsNumbers = /[0-9]+/
      //是否包含小写字符
      const includeLowercaseLetters = /[a-z]+/
      //是否包含大写字符
      const includeUppercaseLetters = /[A-Z]+/
      //是否包含字符
      const containsCharacters = /\W/
      const containsCharacters2 = /_/

      if ( value == undefined || value === '') {
        callback(new Error('新密码不能为空'));
      } else if(this.passwordSetting.passwordStrengthLimit == 1){
        if(this.passwordSetting.passwordLengthMin){
          if(value.length<this.passwordSetting.passwordLengthMinNumber){
            callback(new Error('新密码长度不能小于'+this.passwordSetting.passwordLengthMinNumber+'位'));
          }
        }
        if(this.passwordSetting.containsNumbers){
          if (!containsNumbers.test(value)) {
            callback(new Error('新密码必须包含数字'));
          }
        }
        if(this.passwordSetting.includeLowercaseLetters){
          if (!includeLowercaseLetters.test(value)) {
            callback(new Error('新密码必须包含小写字母'));
          }
        }
        if(this.passwordSetting.includeUppercaseLetters){
          if (!includeUppercaseLetters.test(value)) {
            callback(new Error('新密码必须包含大写字母'));
          }
        }
        if(this.passwordSetting.containsCharacters){
          if (!containsCharacters.test(value) && !containsCharacters2.test(value)) {
            callback(new Error('新密码必须包含字符'));
          }
        }
        const hasConsecutiveCharacters = function (password) {
          const consecutiveCount = 4; // 定义连续字符的数量
          for (let i = 0; i < password.length - consecutiveCount; i++) {
            const code0 = password.charCodeAt(i);
            const code1 = password.charCodeAt(i + 1);
            const code2 = password.charCodeAt(i + 2);
            const code3 = password.charCodeAt(i + 3);

            // 检查是否为连续的字母或数字
            if (
              (code0 === code1 - 1 && code1 === code2 - 1 && code2 === code3 - 1) ||
              (code0 === code1 + 1 && code1 === code2 + 1 && code2 === code3 + 1)
            ) {
              return true;
            }
          }
          return false;
        }

        if (hasConsecutiveCharacters(value)) {
          callback(new Error('新密码中连续的字符不能超过4个'));
        }
        if (this.user.confirmPassword !== '') {
          this.$refs.form.validateField('confirmPassword');
        }
        callback();
      }else{
        if (this.user.confirmPassword !== '') {
          this.$refs.form.validateField('confirmPassword');
        }
        callback();
      }
    }
    const equalToPassword = (rule, value, callback) => {
      if (this.user.newPassword !== value) {
        callback(new Error('两次输入的密码不一致'))
      } else {
        callback()
      }
    }
    return {
      user: {
        oldPassword: undefined,
        newPassword: undefined,
        confirmPassword: undefined
      },
      passwordSetting:{
        passwordStrengthLimit:1,
        passwordLengthMin:true,
        passwordLengthMinNumber:6,
        containsNumbers:true,
        includeLowercaseLetters:true,
        includeUppercaseLetters:false,
        containsCharacters:false,
      },
      // 表单校验
      rules: {
        oldPassword: [
          { required: true, message: '旧密码不能为空', trigger: 'blur' }
        ],
        newPassword: [
          { required: true, validator: validatePass, trigger: 'blur' }
        ],
        confirmPassword: [
          { required: true, message: '确认密码不能为空', trigger: 'blur' },
          { required: true, validator: equalToPassword, trigger: 'blur' }
        ]
      }
    }
  },
  methods: {
    submit() {
      let that = this;
      this.$refs['form'].validate(valid => {
        if (valid) {
          updateUserPwd(this.user.oldPassword, this.user.newPassword).then(response => {
            that.$store.dispatch('GetInfo').then(() => {
              that.$modal.msgSuccess('修改成功')
            })
            
          })
        }
      })
    },
    close() {
      this.$tab.closePage()
    }
  }
}
</script>
