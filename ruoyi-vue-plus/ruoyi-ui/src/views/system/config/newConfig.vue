<template>
  <div class="app-container Jflex-main systemConfig">
    <el-form ref="baseForm" :model="baseForm" label-width="90px">
      <el-tabs v-model="activeName" type="border-card" class="Jel_tabs">
        <el-tab-pane label="基本设置" name="first">
          <el-row :gutter="20">
            <el-col :span="12" :offset="6" :pull="6">
              <el-form-item label="系统名称" prop="sysName">
                <el-input v-model="baseForm.sysName" clearable />
              </el-form-item>
            </el-col>
            <el-col :span="12" :offset="6" :pull="6">
              <el-form-item label="公司名称" prop="companyName">
                <el-input v-model="baseForm.companyName" clearable />
              </el-form-item>
            </el-col>
            <el-col :span="12" :offset="6" :pull="6">
              <el-form-item label="版权信息" prop="copyright">
                <el-input v-model="baseForm.copyright" clearable />
              </el-form-item>
            </el-col>
            <el-col :span="12" :offset="6" :pull="6">
              <el-form-item label="水印设置" prop="watermark">
                <el-input v-model="baseForm.watermark" clearable />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="系统描述" prop="sysDescription">
                <el-input
                  v-model="baseForm.sysDescription"
                  type="textarea"
                  :rows="6"
                />
              </el-form-item>
              <el-form-item label="配置说明">
                1. 系统名称：系统名称，用于显示在登录页面。<br>
                2. 公司名称：公司名称，用于显示在系统首页上。<br>
                3. 版权信息：版权信息，用于显示在登录页面。<br>
              </el-form-item>
              <el-form-item>
                <el-button
                  type="primary"
                  size="small"
                  :loading="btnLoading"
                  class="saveBtn"
                  @click="submitForm()"
                >保 存</el-button>
              </el-form-item>
            </el-col>
          </el-row>
        </el-tab-pane>
        <el-tab-pane label="流程设置" name="second">
          <el-row>
            <el-col :span="18">
              <el-divider content-position="left">流程设置</el-divider>
              <el-form-item
                label="启用盖章流程"
                prop="emailSsl"
                label-width="120px"
              >
                <el-switch
                  v-model="baseForm.emailSsl"
                  :active-value="1"
                  :inactive-value="0"
                />
              </el-form-item>
              <el-form-item
                label="审批支持修订"
                prop="emailSsl"
                label-width="120px"
              >
                <el-switch
                  v-model="baseForm.emailSsl"
                  :active-value="1"
                  :inactive-value="0"
                />
              </el-form-item>
              <el-form-item
                label="自动发起盖章"
                prop="emailSsl"
                label-width="120px"
              >
                <el-switch
                  v-model="baseForm.emailSsl"
                  :active-value="1"
                  :inactive-value="0"
                />
              </el-form-item>
              <el-form-item
                label="自动确认签署"
                prop="emailSsl"
                label-width="120px"
              >
                <el-switch
                  v-model="baseForm.emailSsl"
                  :active-value="1"
                  :inactive-value="0"
                />
              </el-form-item>
              <el-divider content-position="left">天眼查设置</el-divider>
              <el-form-item label="启用天眼查" prop="enable">
                <el-switch
                  v-model="baseForm.tianyancha.enable"
                  :active-value="1"
                  :inactive-value="0"
                />
              </el-form-item>
              <el-form-item
                label="天眼查token"
                prop="tianyancha.token"
                label-width="120px"
              >
                <el-input
                  v-model="baseForm.tianyancha.token"
                  clearable
                  style="width: 250px"
                />
              </el-form-item>
              <el-form-item>
                <el-button
                  type="primary"
                  size="small"
                  :loading="btnLoading"
                  class="saveBtn"
                  @click="submitForm()"
                >保 存</el-button>
              </el-form-item>
            </el-col>
          </el-row>
        </el-tab-pane>
        <el-tab-pane label="ONLYOFFICE设置" name="third">
          <el-row>
            <el-col :span="12">
              <el-form-item label="domain" prop="domain">
                <el-input
                  v-model="baseForm.onlyoffice.domain"
                  clearable
                  placeholder="onlyoffice访问的domain"
                />
              </el-form-item>
              <el-form-item label="port" prop="port">
                <el-input
                  v-model="baseForm.onlyoffice.port"
                  clearable
                  placeholder="onlyoffice访问的port"
                />
              </el-form-item>
              <el-form-item label="secret" prop="secret">
                <el-input
                  v-model="baseForm.onlyoffice.secret"
                  clearable
                  placeholder="onlyoffice设置的密钥"
                />
              </el-form-item>
              <el-form-item label="callbackUrl" prop="callbackUrl">
                <el-input
                  v-model="baseForm.onlyoffice.callbackUrl"
                  clearable
                  placeholder="onlyoffice回调接口的地址"
                />
              </el-form-item>
              <el-form-item label="pluginUrl" prop="pluginUrl">
                <el-input
                  v-model="baseForm.onlyoffice.callbackUrl"
                  clearable
                  placeholder="插件地址"
                />
              </el-form-item>

              <el-form-item>
                <el-button
                  type="primary"
                  size="small"
                  :loading="btnLoading"
                  class="saveBtn"
                  @click="submitForm()"
                >保 存</el-button>
              </el-form-item>
            </el-col>
          </el-row>
        </el-tab-pane>
        <el-tab-pane label="邮箱设置" name="four">
          <el-alert
            title="注意：系统邮件设置成功后所有邮件会由此邮箱发出"
            type="warning"
            :closable="false"
            show-icon
          />
          <el-row :gutter="20" style="margin-top: 15px">
            <el-col :span="12" :offset="6" :pull="6">
              <el-form-item label="启用邮件" prop="emailSsl">
                <el-switch
                  v-model="baseForm.emailSsl"
                  :active-value="1"
                  :inactive-value="0"
                />
              </el-form-item>
              <el-form-item label="SMTP服务" prop="emailSMTPHost">
                <el-input v-model="baseForm.emailSMTPHost" clearable />
              </el-form-item>
            </el-col>
            <el-col :span="12" :offset="6" :pull="6">
              <el-form-item label="SMTP端口" prop="emailSMTPPort">
                <el-input-number
                  v-model="baseForm.emailSMTPPort"
                  controls-position="right"
                />
              </el-form-item>
            </el-col>
            <el-col :span="12" :offset="6" :pull="6">
              <el-form-item label="显示名称">
                <el-input v-model="baseForm.emailSenderName" clearable />
              </el-form-item>
            </el-col>
            <el-col :span="12" :offset="6" :pull="6">
              <el-form-item label="回跳网址">
                <el-input v-model="baseForm.emailSenderName" clearable />
              </el-form-item>
            </el-col>
            <el-col :span="12" :offset="6" :pull="6">
              <el-form-item label="邮箱账户" prop="emailAccount">
                <el-input v-model="baseForm.emailAccount" clearable />
              </el-form-item>
            </el-col>
            <el-col :span="12" :offset="6" :pull="6">
              <el-form-item label="邮箱密码" prop="emailPassword">
                <el-input v-model="baseForm.emailPassword" show-password>
                  <el-button
                    slot="append"
                    :loading="testLoading"
                    @click="checkEmailStauts"
                  >测试连接
                  </el-button>
                </el-input>
              </el-form-item>
            </el-col>
            <el-col>
              <el-form-item label="SSL登录" prop="emailSsl">
                <el-switch
                  v-model="baseForm.emailSsl"
                  :active-value="1"
                  :inactive-value="0"
                />
              </el-form-item>

              <el-form-item>
                <el-button
                  type="primary"
                  size="small"
                  :loading="btnLoading"
                  class="saveBtn"
                  @click="submitForm()"
                >保 存</el-button>
              </el-form-item>
            </el-col>
          </el-row>
        </el-tab-pane>
        <el-tab-pane label="短信设置" name="five">
          <el-alert
            title="注意：请在短信厂家官网网站开通申请"
            type="warning"
            :closable="false"
            show-icon
          />
          <el-row style="margin-top: 15px">
            <el-col :span="12">
              <el-form-item label="启用短信" prop="emailSsl">
                <el-switch
                  v-model="baseForm.sms.enable"
                  :active-value="true"
                  :inactive-value="false"
                />
              </el-form-item>
              <el-form-item
                label="短信厂家"
                prop="smsCompany"
                label-width="120px"
              >
                <el-radio-group v-model="baseForm.smsCompany">
                  <el-radio-button label="1">阿里</el-radio-button>
                  <el-radio-button label="2">腾讯</el-radio-button>
                </el-radio-group>
              </el-form-item>
              <el-form-item
                label="accessKeyId"
                prop="accessKeyId"
                label-width="120px"
              >
                <el-input v-model="baseForm.accessKeyId" clearable />
              </el-form-item>
              <el-form-item
                label="accessKeySecret"
                prop="accessKeySecret"
                label-width="120px"
              >
                <el-input
                  v-model="baseForm.accessKeySecret"
                  show-password
                  clearable
                />
              </el-form-item>

              <el-form-item>
                <el-button
                  type="primary"
                  size="small"
                  :loading="btnLoading"
                  class="saveBtn"
                  @click="submitForm()"
                >保 存</el-button>
              </el-form-item>
            </el-col>
          </el-row>
        </el-tab-pane>
      </el-tabs>
    </el-form>
  </div>
</template>

<script>
export default {
  name: 'SystemSysConfig',
  data() {
    return {
      activeName: 'first',
      listLoading: false,
      btnLoading: false,
      testLoading: false,
      baseForm: {
        base: {
          sysName: '',
          sysDescription: '',
          copyright: '',
          companyName: ''
        },
        email: {
          enable: false,
          emailSMTPHost: '',
          emailSMTPPort: '25',
          emailSenderName: '',
          emailAccount: '',
          emailPassword: '',
          emailSsl: 0
        },
        sms: {
          enable: false,
          smsCompany: '1',
          accessKeyId: '',
          accessKeySecret: ''
        },
        onlyoffice: {},
        tianyancha: {
          token: ''
        }
      }
    }
  },
  created() {
    this.initData()
  },
  methods: {
    initData() {
      this.listLoading = true
      this.$nextTick(() => {
        // 加载数据
      })
    },
    checkEmailStauts() {
      this.$refs['baseForm'].validate((valid) => {
        if (valid) {
          this.testLoading = true
          const data = {
            account: this.baseForm.emailAccount,
            password: this.baseForm.emailPassword,
            pop3Host: this.baseForm.emailPOP3Host,
            pop3Port: this.baseForm.emailPOP3Port,
            smtpHost: this.baseForm.emailSMTPHost,
            smtpPort: this.baseForm.emailSMTPPort,
            ssl: this.baseForm.emailSsl
          }
          testEmail(data)
            .then((res) => {
              this.$message({
                message: res.msg,
                type: 'success',
                duration: 1500,
                onClose: () => {
                  this.testLoading = false
                }
              })
            })
            .catch(() => {
              this.testLoading = false
            })
        }
      })
    },
    submitForm() {
      this.$refs['baseForm'].validate((valid) => {
        if (valid) {
          const data = { ...this.baseForm }
          this.btnLoading = true
          updateSystemConfig(data)
            .then((res) => {
              this.$message({
                message: res.msg,
                type: 'success',
                duration: 1500,
                onClose: () => {
                  this.btnLoading = false
                  this.initData()
                }
              })
            })
            .catch(() => {
              this.btnLoading = false
            })
        }
      })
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
