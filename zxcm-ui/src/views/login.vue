<template>
  <div class="login-page">
    <!-- ========== 居中登录卡片 ========== -->
    <div class="login-card">
      <!-- 左侧品牌展示 -->
      <div class="card-brand">
        <img class="card-brand__img" :src="loginBrandImg" alt="智能合同管理，让协作更高效">
        <!-- 文字叠加层 -->
        <div class="brand-overlay">
          <div class="brand-text">
            <h1 class="brand-title">智能合同管理<br>让协作更高效</h1>
            <p class="brand-desc">覆盖合同草拟、审批、签署、履行、归档全流程</p>
            <div class="brand-tags">
              <span class="brand-tag"><i class="tag-icon">✦</i> 全过程管控</span>
              <span class="brand-tag"><i class="tag-icon">✦</i> 安全合规</span>
              <span class="brand-tag"><i class="tag-icon">✦</i> 高效协同</span>
            </div>
          </div>
          <!-- 插画周围浮动标签 -->
          <div class="brand-labels">
            <div class="float-label float-label--draft">
              <span class="float-label__name">草拟</span>
              <span class="float-label__desc">智能模板快速生成</span>
            </div>
            <div class="float-label float-label--audit">
              <span class="float-label__name">审批</span>
              <span class="float-label__desc">自动执行审批流程</span>
            </div>
            <div class="float-label float-label--sign">
              <span class="float-label__name">签署</span>
              <span class="float-label__desc">电子签章 盖章</span>
            </div>
            <div class="float-label float-label--execute">
              <span class="float-label__name">履行</span>
              <span class="float-label__desc">全程跟踪履行管理</span>
            </div>
            <div class="float-label float-label--archive">
              <span class="float-label__name">归档</span>
              <span class="float-label__desc">安全可靠可追溯</span>
            </div>
          </div>
        </div>
      </div>

      <!-- 右侧表单区 -->
      <div class="card-form">
        <div class="form-wrapper">
          <h2 class="form-title">账号登录</h2>
          <p class="form-subtitle">{{ systemName || '合同管理系统' }}</p>

          <el-form ref="loginForm" :model="loginForm" :rules="loginRules" class="login-form">
            <!-- 账号 -->
            <el-form-item prop="username">
              <el-input
                v-model="loginForm.username"
                type="text"
                auto-complete="off"
                placeholder="请输入账号"
                @blur="handleUserNameBlur"
              >
                <i slot="prefix" class="el-icon-user input-prefix-icon" />
              </el-input>
            </el-form-item>

            <!-- 密码 -->
            <el-form-item prop="password">
              <el-input
                v-model="loginForm.password"
                type="password"
                auto-complete="off"
                placeholder="请输入密码"
                show-password
                @keyup.enter.native="handleLogin"
              >
                <i slot="prefix" class="el-icon-lock input-prefix-icon" />
              </el-input>
            </el-form-item>

            <!-- 租户选择 -->
            <el-form-item v-if="tenantList.length > 1" prop="tenant">
              <el-select v-model="loginForm.tenantId" placeholder="请选择租户" style="width: 100%">
                <el-option v-for="item in tenantList" :key="item.tenantId" :label="item.name" :value="item.tenantId" />
              </el-select>
            </el-form-item>

            <!-- 验证码 -->
            <el-form-item v-if="captchaOnOff" prop="code">
              <div class="captcha-row">
                <el-input
                  v-model="loginForm.code"
                  auto-complete="off"
                  placeholder="请输入验证码"
                  @keyup.enter.native="handleLogin"
                >
                  <i slot="prefix" class="el-icon-circle-check input-prefix-icon" />
                </el-input>
                <div class="captcha-img-box" title="点击刷新验证码" @click="getCode">
                  <img v-if="codeUrl" :src="codeUrl" class="captcha-img">
                  <span v-else class="captcha-placeholder">加载中</span>
                </div>
              </div>
            </el-form-item>

            <!-- 记住密码 -->
            <div class="form-options">
              <el-checkbox v-model="loginForm.rememberMe">记住密码</el-checkbox>
            </div>

            <!-- 登录按钮 -->
            <el-form-item style="margin-bottom: 18px;">
              <el-button
                :loading="loading"
                type="primary"
                class="login-btn"
                @click.native.prevent="handleLogin"
              >
                <span v-if="!loading">登 录</span>
                <span v-else>登 录 中...</span>
              </el-button>
            </el-form-item>
          </el-form>
        </div>
      </div>
    </div>

    <!-- 底部版权 -->
    <div class="page-footer">{{ copyright }}</div>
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
      loginBrandImg: require('@/assets/images/indexImage.png'),
      loginForm: {
        username: '',
        password: '',
        rememberMe: false,
        tenantId: '',
        code: '',
        uuid: ''
      },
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

<style rel="stylesheet/scss" lang="scss" scoped>
/* ========== 设计变量 ========== */
$primary: #4361ee;
$primary-dark: #364ebe;

/* ========== 页面容器 ========== */
.login-page {
  position: relative;
  display: flex;
  align-items: center;
  justify-content: center;
  min-height: 100vh;
  background: url('~@/assets/images/login_bg.png') center center / cover no-repeat;
  background-color: #eaf5ff;
  overflow: auto;
  padding: 24px;
}

/* ========== 居中卡片 ========== */
.login-card {
  position: relative;
  z-index: 1;
  display: flex;
  width: 960px;
  min-height: 558px;
  border-radius: 20px;
  overflow: hidden;
  background: #fff;
  box-shadow: 0 20px 60px rgba(56, 111, 240, 0.07), 0 4px 20px rgba(0, 0, 0, 0.06);
  animation: cardFadeIn 0.7s cubic-bezier(0.23, 1, 0.32, 1) both;
}

/* ===== 左侧品牌图 ===== */
.card-brand {
  position: relative;
  flex: 0 0 480px;
  padding: 0;
  background: #386ff0;
  overflow: hidden;
}

.card-brand__img {
  position: absolute;
  top: 0;
  left: 0;
  width: 480px;
  height: 558px;
  object-fit: cover;
  object-position: center;
  display: block;
  animation: brandImgFadeIn 0.65s cubic-bezier(0.23, 1, 0.32, 1) 0.15s both;
}

.brand-overlay {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  height: 558px;
  z-index: 1;
  display: flex;
  flex-direction: column;
  pointer-events: none;
}

.brand-text {
  padding: 48px 40px 0;
}

.brand-title {
  font-size: 26px;
  font-weight: 700;
  color: #fff;
  line-height: 1.4;
  margin: 0 0 14px;
  letter-spacing: 1px;
  text-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  animation: fadeUp 0.7s cubic-bezier(0.23, 1, 0.32, 1) 0.3s both;
}

.brand-desc {
  font-size: 13px;
  color: rgba(255, 255, 255, 0.82);
  line-height: 1.8;
  margin: 0 0 20px;
  animation: fadeUp 0.7s cubic-bezier(0.23, 1, 0.32, 1) 0.45s both;
}

.brand-tags {
  display: flex;
  gap: 10px;
  flex-wrap: wrap;
}

.brand-tag {
  display: inline-flex;
  align-items: center;
  gap: 4px;
  padding: 5px 14px;
  border: 1px solid rgba(255, 255, 255, 0.35);
  border-radius: 20px;
  font-size: 12px;
  color: #fff;
  background: rgba(255, 255, 255, 0.12);
  animation: fadeUp 0.6s cubic-bezier(0.23, 1, 0.32, 1) both;

  &:nth-child(1) { animation-delay: 0.6s; }
  &:nth-child(2) { animation-delay: 0.72s; }
  &:nth-child(3) { animation-delay: 0.84s; }

  .tag-icon {
    font-style: normal;
    font-size: 10px;
    opacity: 0.8;
  }
}

/* 浮动标签 */
.brand-labels {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
}

.float-label {
  position: absolute;
  display: flex;
  flex-direction: column;
  align-items: center;
  animation: fadeUp 0.6s cubic-bezier(0.23, 1, 0.32, 1) both;

  .float-label__name {
    font-size: 13px;
    font-weight: 600;
    color: #fff;
    margin-bottom: 2px;
  }

  .float-label__desc {
    font-size: 10px;
    color: rgba(255, 255, 255, 0.7);
    white-space: nowrap;
  }

  &.float-label--draft { left: 8%; top: 53%; animation-delay: 0.95s; }
  &.float-label--audit { left: 51%; top: 40%; animation-delay: 1.05s; }
  &.float-label--sign { right: 5%; top: 63%; animation-delay: 1.15s; }
  &.float-label--execute { left: 10%; bottom: 16%; animation-delay: 1.25s; }
  &.float-label--archive { left: 52%; bottom: 3%; animation-delay: 1.35s; }
}

/* ===== 右侧表单区 ===== */
.card-form {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 48px 40px;
  background: #fff;
  position: relative;
  animation: cardFormEnter 0.6s cubic-bezier(0.23, 1, 0.32, 1) 0.4s both;
}

.form-wrapper {
  width: 100%;
  max-width: 340px;
}

.form-title {
  font-size: 22px;
  font-weight: 700;
  color: #1a1a2e;
  margin: 0 0 4px;
}

.form-subtitle {
  font-size: 13px;
  color: #8c8c9a;
  margin: 0 0 32px;
}

/* 表单 */
.login-form {
  ::v-deep .el-form-item {
    margin-bottom: 22px;
  }

  ::v-deep .el-input__inner {
    height: 44px;
    line-height: 44px;
    border-radius: 8px;
    background: #fafbfc;
    border: 1px solid #dcdfe6;
    padding-left: 38px;
    transition: all 0.25s;

    &:hover {
      background: #fff;
      border-color: #c0c4cc;
    }

    &:focus {
      background: #fff;
      border-color: $primary;
      box-shadow: 0 0 0 2px rgba(67, 97, 238, 0.12);
    }
  }

  ::v-deep .el-input__prefix {
    left: 10px;
    display: flex;
    align-items: center;
  }

  .input-prefix-icon {
    font-size: 16px;
    color: #b0b5bd;
  }
}

/* 验证码行 */
.captcha-row {
  display: flex;
  align-items: center;
  gap: 12px;
  width: 100%;

  .el-input {
    flex: 1;
  }
}

.captcha-img-box {
  width: 120px;
  height: 44px;
  border-radius: 8px;
  overflow: hidden;
  cursor: pointer;
  flex-shrink: 0;
  background: #f5f7fa;
  border: 1px solid #dcdfe6;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.2s;

  &:hover {
    border-color: $primary;
    opacity: 0.9;
  }
}

.captcha-img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.captcha-placeholder {
  font-size: 12px;
  color: #c0c4cc;
}

/* 记住密码 */
.form-options {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 0 14px 2px;
  margin-top: -8px;

  ::v-deep .el-checkbox__label {
    font-size: 13px;
    color: #909399;
  }
}

/* 登录按钮 */
.login-btn {
  width: 100%;
  height: 46px;
  font-size: 15px;
  font-weight: 600;
  border-radius: 8px;
  border: none;
  letter-spacing: 4px;
  background: $primary;
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);

  &:hover,
  &:focus {
    background: $primary-dark;
    box-shadow: 0 6px 20px rgba(56, 111, 240, 0.35);
    transform: translateY(-1px);
  }

  &:active {
    transform: translateY(0);
    box-shadow: 0 2px 8px rgba(56, 111, 240, 0.25);
  }
}

/* ===== 第三方登录 ===== */
.third-login {
  margin-top: 4px;

  .third-login__divider {
    display: flex;
    align-items: center;
    margin-bottom: 16px;
    color: #c0c4cc;
    font-size: 12px;

    &::before,
    &::after {
      content: "";
      flex: 1;
      height: 1px;
      background: #ebeef5;
    }

    span {
      padding: 0 14px;
    }
  }

  .third-login__icons {
    display: flex;
    justify-content: center;
    gap: 20px;
  }

  .third-login__item {
    display: flex;
    flex-direction: column;
    align-items: center;
    gap: 6px;
    cursor: pointer;
    transition: all 0.25s;

    img {
      width: 40px;
      height: 40px;
      border-radius: 10px;
      border: 1px solid #ebeef5;
      padding: 7px;
      background: #fafbfc;
      transition: all 0.25s;
      object-fit: contain;
    }

    span {
      font-size: 11px;
      color: #8c8c9a;
      transition: color 0.25s;
    }

    &:hover {
      transform: translateY(-2px);

      img {
        border-color: $primary;
        background: #eef4ff;
        box-shadow: 0 3px 10px rgba(56, 111, 240, 0.12);
      }

      span {
        color: $primary;
      }
    }
  }
}

/* 底部版权 */
.page-footer {
  position: absolute;
  bottom: 20px;
  left: 0;
  right: 0;
  text-align: center;
  font-size: 12px;
  color: #8b90a0;
  letter-spacing: 0.5px;
}

/* ===== 动画 ===== */
@keyframes cardFadeIn {
  from {
    opacity: 0;
    transform: translateY(30px) scale(0.98);
  }
  to {
    opacity: 1;
    transform: translateY(0) scale(1);
  }
}

@keyframes brandImgFadeIn {
  from { opacity: 0; transform: scale(1.04); }
  to { opacity: 1; transform: scale(1); }
}

@keyframes cardFormEnter {
  from { opacity: 0; transform: translateX(20px); }
  to { opacity: 1; transform: translateX(0); }
}

@keyframes fadeUp {
  from { opacity: 0; transform: translateY(12px); }
  to { opacity: 1; transform: translateY(0); }
}

/* 响应式：窄屏隐藏品牌图 */
@media screen and (max-width: 860px) {
  .login-card {
    width: 420px;
    min-height: auto;
  }
  .card-brand {
    display: none;
  }
}
</style>
