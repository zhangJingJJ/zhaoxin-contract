<template>
  <div class="login">
    <!-- 头部 -->
    <!-- <div class="loginHeader">
      <div class="pwcontainer">
        <div><img src="../assets/images/company_logo.png" alt="" width="190px" height="36px"></div>
        <a class="targetBtn" href="#" target="_blank">首页</a>
      </div>
    </div> -->
    <!-- 中间部分 -->
    <div class="pwcontainer" style="justify-content: center;">
      <!-- 左图片部分 -->
      <div style="margin-right: 90px;">
        <img src="../assets/images/login_img1.png" alt="" width="640px" height="480px">
      </div>
      <!-- 右表单部分 -->
      <div class="loginContainer">
        <div class="formHeader">欢迎使用<br>{{ systemName }}</div>

        <el-form ref="loginForm" :model="loginForm" :rules="loginRules" class="formBody">
          <el-form-item prop="username" class="formItem" :class="focusCase1 && 'focus'">
            <el-input
              v-model="loginForm.username"
              type="text"
              auto-complete="off"
              placeholder="账号"
              @focus="focusCase1=true"
              @blur="handleUserNameBlur"
            >
              <!-- <svg-icon slot="prefix" icon-class="user" class="el-input__icon input-icon" /> -->
            </el-input>
          </el-form-item>
          <el-form-item prop="password" class="formItem" :class="focusCase2 && 'focus'">
            <el-input
              v-model="loginForm.password"
              type="password"
              auto-complete="off"
              placeholder="密码"
              @focus="focusCase2=true"
              @blur="focusCase2=false"
              @keyup.enter.native="handleLogin"
            >
              <!-- <svg-icon slot="prefix" icon-class="password" class="el-input__icon input-icon" /> -->
            </el-input>
          </el-form-item>

          <el-form-item v-if="tenantList.length > 1" prop="tenant" class="formItem">
            <el-select v-model="loginForm.tenantId" placeholder="请选择" style="width: 100%">
              <el-option v-for="item in tenantList" :key="item.tenantId" :label="item.name" :value="item.tenantId" />
              <!-- <svg-icon slot="prefix" icon-class="peoples" class="el-input__icon input-icon" /> -->
            </el-select>
          </el-form-item>

          <el-form-item v-if="captchaOnOff" prop="code" class="formItem" :class="focusCase3 && 'focus'">
            <el-input
              v-model="loginForm.code"
              auto-complete="off"
              placeholder="验证码"
              style="width: 63%"
              @focus="focusCase3=true"
              @blur="focusCase3=false"
              @keyup.enter.native="handleLogin"
            >
              <!-- <svg-icon slot="prefix" icon-class="validCode" class="el-input__icon input-icon" /> -->
            </el-input>
            <div class="login-code">
              <img :src="codeUrl" class="login-code-img" @click="getCode">
            </div>
          </el-form-item>
          <div style="display: flex;padding: 5px 0 15px 10px">
            <el-checkbox v-model="loginForm.rememberMe">记住密码</el-checkbox>
          </div>
          <el-form-item style="width: 100%">
            <el-button
              :loading="loading"
              size="large"
              type="primary"
              style="width: 100%; height: 48px;  font-size: 16px; font-weight: 600;"
              @click.native.prevent="handleLogin"
            >
              <span v-if="!loading">登 录</span>
              <span v-else>登 录 中...</span>
            </el-button>
          </el-form-item>

          <div class="thirdLogin">
          其他登录方式:
          <!-- <span class="item" @click="qywxLogin">
            <img :src="qywxLogo" style="width: 15px" />企业微信
          </span> -->
          <span class="item" @click="dingdingLogin">
            <img :src="dingdingLogo" style="width: 15px" />钉钉登录
          </span>
        </div>
          <!-- <div style="float: right" v-if="register">
            <router-link class="link-type" :to="'/register'">立即注册</router-link>
          </div> -->
          <div class="copyright">
            {{ copyright }}
          </div>
        </el-form>
        <!-- <div class="formFooter" >
          <img @click="qywxLogin"  :src="qywxLogo" style="width: 32px; margin-right: 10px;" /><span @click="qywxLogin">使用企业微信登录</span>
        </div> -->
      </div>
    </div>
  </div>
</template>

<script>
import { getCodeImg, getTenantList } from '@/api/login'
import Cookies from 'js-cookie'
import { encrypt, decrypt } from '@/utils/jsencrypt'
import { qywxUrl } from '@/api/qywx/user'

export default {
  name: 'Login',
  data() {
    return {
      codeUrl: '',
      qywxLogo: require('@/assets/images/qywx.jpg'),
      dingdingLogo: require('@/assets/images/dingding.png'),
      loginForm: {
        username: '',
        password: '',
        rememberMe: false,
        tenantId: '',
        code: '',
        uuid: ''
      },
      focusCase1: false,
      focusCase2: false,
      focusCase3: false,
      loginRules: {
        username: [
          { required: true, trigger: 'blur', message: '请输入您的账号' }
        ],
        password: [
          { required: true, trigger: 'blur', message: '请输入您的密码' }
        ],
        code: [{ required: true, trigger: 'change', message: '请输入验证码' }]
      },
      loading: false,
      // 验证码开关
      captchaOnOff: true,
      // 注册开关
      register: false,
      redirect: undefined,
      tenantList: []
    }
  },
  computed: {
    copyright() {
      return this.$store.state.settings.copyright
    },
    companyName() {
      return this.$store.state.settings.companyName
    },
    systemName() {
      return this.$store.state.settings.systemName
    }
  },
  watch: {
    $route: {
      handler: function(route) {
        this.redirect = route.query && route.query.redirect
      },
      immediate: true
    }
  },
  beforeCreate() { },
  created() {
    this.getCode()
    this.getCookie()
    this.$store.dispatch('settings/getCompanyConfig')
  },
  methods: {
    qywxLogin() {
      const oauthCallback = encodeURI(
        window.location.protocol + '//' + window.location.host + '/wxCallback'
      )
      const params = { oauth_callback: oauthCallback }
      qywxUrl(params).then((res) => {
        window.location.href = res.data.oauth_url
      })
    },
    dingdingLogin() {
      const oauthUrl = process.env.VUE_APP_BASE_API + '/syncData/oauth/login/dingtalk'
      window.location.href = oauthUrl;
    },
    getCode() {
      getCodeImg().then((res) => {
        this.captchaOnOff =
          res.data.captchaOnOff === undefined ? true : res.data.captchaOnOff
        if (this.captchaOnOff) {
          this.codeUrl = 'data:image/gif;base64,' + res.data.img
          this.loginForm.uuid = res.data.uuid
        }
      })
    },
    getCookie() {
      const username = Cookies.get('username')
      const password = Cookies.get('password')
      const rememberMe = Cookies.get('rememberMe')
      const tenantId = Cookies.get('tenantId')
      this.loginForm = {
        username: username === undefined ? this.loginForm.username : username,
        password:
          password === undefined ? this.loginForm.password : decrypt(password),
        rememberMe: rememberMe === undefined ? false : Boolean(rememberMe),
        tenantId: tenantId === undefined ? this.loginForm.tenantId : tenantId
      }
    },
    handleLogin() {
      this.$refs.loginForm.validate((valid) => {
        if (valid) {
          this.loading = true
          if (this.loginForm.rememberMe) {
            Cookies.set('username', this.loginForm.username, { expires: 30 })
            Cookies.set('password', encrypt(this.loginForm.password), {
              expires: 30
            })
            Cookies.set('rememberMe', this.loginForm.rememberMe, {
              expires: 30
            })
            Cookies.set('tenantId', this.loginForm.tenantId, { expires: 30 })
          } else {
            Cookies.remove('username')
            Cookies.remove('password')
            Cookies.remove('rememberMe')
            Cookies.remove('tenantId')
          }
          if (!this.loginForm.tenantId) {
            if (this.tenantList.length > 0) {
              this.$modal.msgWarning('请选择账户所属租户')
              return
            }
            getTenantList(this.loginForm.username).then((response) => {
              if (response.data.length == 0) {
                this.$modal.msgError('账户信息不存在，请检查登录名是否正确')
                this.loading = false
                return
              } else if (response.data.length == 1) {
                this.loginForm.tenantId = response.data[0].tenantId
              } else {
                this.tenantList = response.data
                this.$modal.msgWarning('请选择账户所属租户')
                this.loading = false
                return
              }
              this.login()
            })
          } else {
            this.login()
          }
        }
      })
    },
    login() {
      this.$store
        .dispatch('Login', this.loginForm)
        .then(() => {
          this.$router.push({ path: this.redirect || '/' }).catch(() => { })
        })
        .catch(() => {
          this.loading = false
          if (this.captchaOnOff) {
            this.getCode()
          }
        })
    },
    handleUserNameBlur() {
      this.focusCase1 = false
      getTenantList(this.loginForm.username).then((response) => {
        if (response.data.length == 0) {
          this.$modal.msgError('账户信息不存在，请检查登录名是否正确')
        } else if (response.data.length == 1) {
          this.loginForm.tenantId = response.data[0].tenantId
        } else {
          this.tenantList = response.data
          this.loginForm.tenantId = response.data[0].tenantId
        }
      })
    }
  }
}
</script>

<style rel="stylesheet/scss" lang="scss">
.login {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  background-color: #F7F9FD;
  // background-image: url("../assets/images/login-background5.jpeg");
  // background-size: cover;
}

.loginHeader {
  width: 100%;
  padding: 23px 0;
  background-color: #fff;
  position: absolute;
  left: 0;
  top: 0;
  right: 0;
  z-index: 10;
}

.pwcontainer {
  width: 1200px;
  margin: 0 auto;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.targetBtn {
  display: inline-block;
  width: 86px;
  background: #ff772b;
  border-radius: 8px;
  text-align: center;
  font-size: 16px;
  color: #fff;
  line-height: 32px;
  font-weight: 600;
}

.loginContainer {
  background: #ffffff;
  width: 420px;
  box-shadow: 0px 20px 40px 0px rgba(166, 169, 176, 0.1);
  border-radius: 20px;
}

.formHeader {
  padding: 30px 0 5px;
  color: #252525;
  font-size: 24px;
  line-height: 32px;
  text-align: center;
  font-weight: 600;
}

.formBody {
  padding: 30px 40px 30px;

  .el-input {
    height: 40px;
    input {
      height: 40px;
      border: none;
    }
  }

  .formItem {
    border-bottom: 1px solid #ddd;
    // &:last-child {
    //   margin-bottom: 30px;
    // }
    &.focus {
      border-bottom: 1px solid #0076E9;
    }
  }

  .input-icon {
    height: 39px;
    width: 14px;
    margin-left: 2px;
  }
}

.formFooter {
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 22px 0;
  border-top: 1px solid #ececec;
  color: #7b7b7b;
  font-size: 14px;
  line-height: 20px;
  cursor: pointer;
}

.copyright {
  margin-top: 20px;
  margin-bottom: 10px;
  text-align: center;
  color: #ccc;
  font-family: Arial;
  font-size: 12px;
  letter-spacing: 1px;
}

.login-form {
  // border-radius: 6px;
  // background: #ffffff;
  // width: 420px;
  // // padding: 25px 25px 5px 25px;
  // box-shadow: 0 0 3px 3px #ddd;

  .el-input {
    height: 38px;

    input {
      height: 38px;
    }
  }

  .input-icon {
    height: 39px;
    width: 14px;
    margin-left: 2px;
  }
}

.login-tip {
  font-size: 13px;
  text-align: center;
  color: #bfbfbf;
}

.login-code {
  width: 33%;
  height: 38px;
  float: right;

  img {
    cursor: pointer;
    vertical-align: middle;
  }
}

.thirdLogin {
  vertical-align: middle;
  font-size: 14px;

  .item {
    padding-left: 15px;
    cursor: pointer;
  }

  img {
    width: 15px;
  }
}

.el-login-footer {
  height: 40px;
  line-height: 40px;
  position: fixed;
  bottom: 0;
  width: 100%;
  text-align: center;
  color: #fff;
  font-family: Arial;
  font-size: 12px;
  letter-spacing: 1px;
}

.login-code-img {
  height: 38px;
}
</style>
