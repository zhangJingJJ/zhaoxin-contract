<template>
  <!-- 添加或修改合作方对话框 -->
  <el-dialog
    :title="title"
    :visible.sync="open"
    width="1000px"
    append-to-body
    :close-on-click-modal="false"
    class="Jdialog Jdialog_center"
  >
    <el-form
      ref="form"
      :model="form"
      :rules="rules"
      label-width="140px"
      label-position="right"
    >
      <div class="dialog-card-header">
        <span class="dialog-card-title">负责人</span>
      </div>
      <el-row :gutter="20">
        <el-form-item label="负责人" prop="contractCounterpartHead">
          <el-cascader
            ref="cascaderItem"
            v-model="form.contractCounterpartHead"
            :options="deptPersonOptions"
            :props="defaultProps"
            :filterable="true"
            :show-all-levels="false"
            :disabled="formDisabled"
            placeholder="请选择负责人"
            @change="handleChange"
          />
        </el-form-item>
      </el-row>
      <div class="dialog-card-header">
        <span class="dialog-card-title">基本信息</span>
        <span style="width: 100px; float: right" v-if="usccEnable=='true'">
          <el-button size="mini" type="primary" @click="tycSearch"
            >自动录入信息</el-button
          >
        </span>
      </div>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="合作方名称" prop="contractCounterpartName">
            <el-input
              v-model="form.contractCounterpartName"
              placeholder="请输入合作方名称"
              maxlength="60"
              show-word-limit
              :disabled="formDisabled"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="合作方类型" prop="companyType">
            <el-select
              v-model="form.companyType"
              placeholder="请选择合作方类型"
              style="width: 100%"
              :disabled="formDisabled"
              
            >
              <el-option
                v-for="dict in dict.type.PARTNER_TYPE"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <!-- <el-col :span="12">
            <el-form-item label="合作方编号" prop="contractCounterpartCode">
              <el-input
                v-model="form.contractCounterpartCode"
                placeholder="大写首字母+流水号（四位数字）"
                maxlength="50"
                show-word-limit
                :disabled="formDisabled"
              />
            </el-form-item>
          </el-col> -->
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="统一社会信用代码" prop="uscc">
            <el-input
              v-model="form.uscc"
              placeholder="请输入统一社会信用代码"
              maxlength="18"
              minlength="18"
              show-word-limit
              :disabled="formDisabled"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="经营状态" prop="businessStatus">
            <el-select
              v-model="form.businessStatus"
              placeholder="请选择经营状态"
              style="width: 100%"
              :disabled="formDisabled"
            >
              <el-option
                v-for="dict in dict.type.BUSINESS_STATUS"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="法人姓名" prop="legalPersonName">
            <el-input
              v-model="form.legalPersonName"
              placeholder="请输入法人姓名"
              maxlength="15"
              show-word-limit
              :disabled="formDisabled"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="法人身份证" prop="legalPersonIdCard">
            <el-input
              v-model="form.legalPersonIdCard"
              placeholder="请输入法人身份证"
              maxlength="18"
              show-word-limit
              :disabled="formDisabled"
            />
          </el-form-item>
        </el-col>
      </el-row>
      <!-- <el-row>

      </el-row> -->
      <el-divider />
      <div class="dialog-card-header">
        <span class="dialog-card-title">合作方联系人</span>
      </div>
      <el-card
        v-for="(contact, index) in form.contactsArray"
        :key="contact.key"
        class="dialog-card"
      >
        <div slot="header" class="clearfix">
          <span>{{ "联系人" + (index + 1) }}</span>
          <span
            v-if="viewShow"
            class="el-icon-delete-solid"
            style="float: right"
            @click="removeContacts(contact)"
          />
        </div>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item
              label="姓名"
              :prop="'contactsArray.' + index + '.name'"
              :rules="{
                required: true,
                message: '姓名不能为空',
                trigger: 'blur',
              }"
              label-width="88px"
            >
              <el-input
                v-model="contact.name"
                placeholder="请输入姓名"
                maxlength="15"
                show-word-limit
                :disabled="formDisabled"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item
              label="联系方式"
              :prop="'contactsArray.' + index + '.tel'"
              :rules="[
                { validator: validatePhone, trigger: 'blur' },
              ]"
              label-width="88px"
            >
              <el-input
                v-model="contact.tel"
                placeholder="请输入联系方式"
                maxlength="15"
                show-word-limit
                :disabled="formDisabled"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item
              label="邮箱"
              :prop="'contactsArray.' + index + '.email'"
              :rules="[
                {
                  type: 'email',
                  message: '请输入正确的邮箱地址',
                  trigger: ['blur', 'change'],
                },
              ]"
              label-width="88px"
            >
              <el-input
                v-model="contact.email"
                placeholder="请输入邮箱"
                maxlength="30"
                show-word-limit
                :disabled="formDisabled"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item
              label="地址"
              :prop="'contactsArray.' + index + '.address'"
              label-width="88px"
            >
              <el-input
                v-model="contact.address"
                type="textarea"
                placeholder="请输入地址"
                maxlength="300"
                show-word-limit
                :disabled="formDisabled"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item
              label="备注"
              :prop="'contactsArray.' + index + '.remarks'"
              label-width="88px"
            >
              <el-input
                v-model="contact.remarks"
                type="textarea"
                placeholder="请输入备注"
                maxlength="200"
                show-word-limit
                :disabled="formDisabled"
              />
            </el-form-item>
          </el-col>
        </el-row>
      </el-card>
      <el-button v-if="viewShow" :disabled="formDisabled" @click="addContacts"
        ><span class="el-icon-plus" /> 添加联系人</el-button
      >
      <el-divider />
      <div class="dialog-card-header">
        <span class="dialog-card-title">详细信息</span>
      </div>
      <div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="注册开始时间" prop="businessStartDate">
              <el-date-picker
                v-model="form.businessStartDate"
                clearable
                style="width: 100%"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="请选择注册开始时间"
                :disabled="formDisabled"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="注册结束时间" prop="businessEndDate">
              <el-date-picker
                v-model="form.businessEndDate"
                clearable
                style="width: 70%"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="请选择注册结束时间"
                :disabled="formDisabled || form.forever == 1"
              />
              <el-checkbox
                v-model="form.forever"
                :true-label="1"
                :false-label="0"
                style="width: 30%; padding-left: 10px"
                :disabled="formDisabled"
                @change="changeForever"
                >长期</el-checkbox
              >
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="注册资本" prop="registeredCapital">
              <el-input
                v-model="form.registeredCapital"
                placeholder="请输入注册资本"
                maxlength="20"
                show-word-limit
                :disabled="formDisabled"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="公司电话" prop="tel">
              <el-input
                v-model="form.tel"
                placeholder="请输入公司电话"
                maxlength="20"
                show-word-limit
                :disabled="formDisabled"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="公司传真" prop="fax">
              <el-input
                v-model="form.fax"
                placeholder="请输入公司传真"
                maxlength="30"
                show-word-limit
                :disabled="formDisabled"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item label="详细地址" prop="address">
              <el-input
                v-model="form.address"
                placeholder="请输入详细地址"
                maxlength="200"
                show-word-limit
                :disabled="formDisabled"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item label="营业范围" prop="businessScope">
              <el-input
                v-model="form.businessScope"
                type="textarea"
                placeholder="请输入营业范围"
                maxlength="1000"
                show-word-limit
                :disabled="formDisabled"
                :rows="4"
              />
            </el-form-item>
          </el-col>
        </el-row>
      </div>
      <el-divider />
      <div class="dialog-card-header">
        <span class="dialog-card-title">财务信息</span>
      </div>
      <el-card
        v-for="(bank, index) in form.bankJsonArray"
        :key="bank.key"
        class="dialog-card"
      >
        <div slot="header" class="clearfix">
          <span>{{ "财务信息" + (index + 1) }}</span>
          <span
            v-if="viewShow"
            class="el-icon-delete-solid"
            style="float: right"
            @click="removeBank(bank)"
          />
        </div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item
              label="开户行"
              :prop="'bankJsonArray.' + index + '.bankName'"
              :rules="{
                required: true,
                message: '开户行不能为空',
                trigger: 'blur',
              }"
              label-width="88px"
            >
              <el-input
                v-model="bank.bankName"
                placeholder="请输入开户行"
                maxlength="100"
                show-word-limit
                :disabled="formDisabled"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item
              label="银行帐号"
              :prop="'bankJsonArray.' + index + '.cardNo'"
              :rules="[
                {
                  required: true,
                  message: '银行帐号不能为空',
                  trigger: 'blur',
                },
                {
                  pattern: /^[1-9]\d*$/,
                  message: '请输入合法的银行卡号',
                  trigger: 'blur',
                },
              ]"
              label-width="88px"
            >
              <el-input
                v-model="bank.cardNo"
                placeholder="请输入银行帐号"
                maxlength="24"
                show-word-limit
                :disabled="formDisabled"
              />
            </el-form-item>
          </el-col>
        </el-row>
      </el-card>
      <el-button v-if="viewShow" :disabled="formDisabled" @click="addBank"
        ><span class="el-icon-plus" /> 添加财务信息</el-button
      >

      <el-divider />
      <div class="dialog-card-header">
        <span class="dialog-card-title">资质信息</span>
      </div>
      <el-card
        v-for="(attachment, index) in form.attachmentsArray"
        :key="attachment.key"
        class="dialog-card"
      >
        <div slot="header" class="clearfix">
          <span>{{ "资质信息" + (index + 1) }}</span>
          <span
            v-if="viewShow"
            class="el-icon-delete-solid"
            style="float: right"
            @click="removeAttachments(attachment)"
          />
        </div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item
              label="资质文件"
              :prop="'attachmentsArray.' + index + '.name'"
              :rules="{
                required: true,
                message: '资质文件名称不能为空',
                trigger: 'blur',
              }"
              label-width="88px"
            >
              <el-input
                v-model="attachment.name"
                placeholder="请输入资质文件名称"
                maxlength="30"
                show-word-limit
                :disabled="formDisabled"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item
              label="上传附件"
              :prop="'attachmentsArray.' + index + '.files'"
              :rules="{
                required: true,
                message: '资质附件不能为空',
                trigger: 'blur',
              }"
              label-width="88px"
            >
              <FileUploadLocal
                v-model="attachment.files"
                :limit="100"
                :file-size="10"
                :file-type="fileType"
                style="width: 100%"
                :disabled="formDisabled"
                @input="fileUploadSuccess(attachment, $event)"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item
              label="开始时间"
              :prop="'attachmentsArray.' + index + '.startDate'"
              label-width="88px"
            >
              <el-date-picker
                v-model="attachment.startDate"
                clearable
                style="width: 100%"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="请选择资质开始时间"
                :disabled="formDisabled"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item
              label="结束时间"
              :prop="'attachmentsArray.' + index + '.endDate'"
              label-width="88px"
            >
              <el-date-picker
                v-model="attachment.endDate"
                clearable
                style="width: 70%"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="请选择资质结束时间"
                :disabled="formDisabled || attachment.forever == 1"
              />
              <el-checkbox
                v-model="attachment.forever"
                :true-label="1"
                :false-label="0"
                style="width: 30%; padding-left: 10px"
                :disabled="formDisabled"
                @change="changeAttachForever($event, attachment)"
                >长期</el-checkbox
              >
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item
              label="证照编号"
              :prop="'attachmentsArray.' + index + '.licenseNumber'"
              label-width="88px"
            >
              <el-input
                v-model="attachment.licenseNumber"
                placeholder="请输入证照编号"
                maxlength="100"
                show-word-limit
                :disabled="formDisabled"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item
              label="备注"
              :prop="'attachmentsArray.' + index + '.remarks'"
              label-width="88px"
            >
              <el-input
                v-model="attachment.remarks"
                type="textarea"
                placeholder="请输入备注"
                maxlength="200"
                show-word-limit
                :disabled="formDisabled"
              />
            </el-form-item>
          </el-col>
        </el-row>
      </el-card>
      <el-button
        v-if="viewShow"
        :disabled="formDisabled"
        @click="addAttachments"
        ><span class="el-icon-plus" /> 添加资质文件</el-button
      >
      <el-divider />
      <div v-if="form.id != undefined" class="dialog-card-header">
        <span class="dialog-card-title">变更记录</span>
      </div>
      <el-table
        v-if="form.id != undefined"
        :data="form.remarkJson"
        style="width: 100%"
      >
        <el-table-column prop="username" label="操作人" width="100" />
        <el-table-column prop="date" label="操作时间" width="100" />
        <el-table-column prop="result" label="修改内容" />
      </el-table>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button
        :loading="buttonLoading"
        :disabled="formDisabled"
        type="primary"
        @click="submitForm"
        >确 定</el-button
      >
      <el-button @click="cancel">取 消</el-button>
    </div>
  </el-dialog>
</template>
<script>
import {
  listContractCounterpart,
  getContractCounterpart,
  delContractCounterpart,
  addContractCounterpart,
  updateContractCounterpart,
  changeStatus,
  deptTreeSelect,
} from "@/api/conf/contractCounterpart";
import { getToken } from "@/utils/auth";
import orgSelect from "@/components/OrgSelect";
import { mapGetters } from "vuex";
import { searchCompany } from "@/api/tianyan";

export default {
  dicts: ["BUSINESS_STATUS", "sys_yes_no", "PARTNER_TYPE"],
  components: { orgSelect },
  data() {
    return {
      formDisabled: false,
      viewShow: true,
      pickerOptions: {
        disabledDate: (time) => {
          const tempTime = 3600 * 1000 * 24;
          return time.getTime() > new Date() - tempTime;
        },
      },
      defaultProps: {
        value: "id",
        label: "name",
        disabled: "disabled",
      },
      // 是否显示弹出层
      open: false,
      // 弹出层标题
      title: "",
      selectedUser: [],
      // 部门树
      deptPersonOptions: undefined,
      fileType: ["png", "jpg", "jpeg", "pdf"],
      // 按钮loading
      buttonLoading: false,
      // 遮罩层
      loading: true,
      // 表单参数
      form: {
        bankJsonArray: [],
        contractCounterpartHead: "",
        contactsArray: [],
        attachmentsArray: [
          {
            name: "",
            files: "",
            remarks: "",
            realName: "",
            startDate: undefined,
            endDate: undefined,
            forever: 0,
            licenseNumber: "",
          },
        ],
        forever: 0,
      },
      // 表单校验
      rules: {
        id: [{ required: true, message: "主键不能为空", trigger: "blur" }],
        contractCounterpartName: [
          { required: true, message: "合作方名称不能为空", trigger: "blur" },
        ],
        contractCounterpartCode: [
          { required: true, message: "合作方编号不能为空", trigger: "blur" },
        ],
        companyType: [
          { required: true, message: "合作方类型不能为空", trigger: "blur" },
        ],
        contractCounterpartHead: [
          { required: true, message: "负责人不能为空", trigger: "change" },
        ],
        uscc: [
          //   {
          //     required: true,
          //     message: "统一社会信用代码不能为空",
          //     trigger: "blur",
          //   },
          {
            min: 18,
            max: 18,
            message: "统一社会信用代码长度为18位",
            trigger: "blur",
          },
          {
            pattern: /[0-9A-HJ-NPQRTUWXY]{2}\d{6}[0-9A-HJ-NPQRTUWXY]{10}/,
            message: "请输入正确的统一社会信用代码",
            trigger: "blur",
          },
        ],
        associated: [
          { required: true, message: "是否关联方不能为空", trigger: "change" },
        ],
        delFlag: [
          {
            required: true,
            message: "0 未删除 1 已删除不能为空",
            trigger: "blur",
          },
        ],
        legalPersonIdCard: [
          {
            pattern: /(^\d{15}$)|(^\d{18}$)|(^\d{17}(\d|X|x)$)/,
            message: "请输入正确的身份证号",
            trigger: "blur",
          },
        ],
        fax: [
          {
            pattern: /^(([0\+]\d{2,3}-)?(0\d{2,3})-)(\d{7,8})(-(\d{3,}))?$/,
            message: "请输入正确的传真号",
            trigger: "blur",
          },
        ],
        tel: [
          {
            pattern:
              /(^[0-9]{3,4}\-[0-9]{3,8}$)|(^[0-9]{3,8}$)|(^\([0-9]{3,4}\)[0-9]{3,8}$)|(^0{0,1}1[0-9]{10}$)/,
            message: "请输入正确的电话号",
            trigger: "blur",
          },
        ],
      },
    };
  },
  computed: {
    ...mapGetters(["userInfo"]),
    usccEnable() {
      return this.$store.state.settings.usccEnable;
    },
  },
  methods: {
    //通过天眼查接口自动输入合作方的信息
    tycSearch() {
      if (!this.form.contractCounterpartName) {
        this.$message.error("请先输入合作方名称");
        return;
      }
      searchCompany({ keyword: this.form.contractCounterpartName }).then(
        (res) => {
          this.form.uscc = res.data.creditCode;
          this.form.legalPersonName = res.data.legalPersonName;
          this.form.address = res.data.base;
          this.form.businessStatus = res.data.regStatus;
          if(res.data.estiblishTime != '-') {
            this.form.businessStartDate = res.data.estiblishTime;
          }
          this.form.registeredCapital = res.data.regCapital;
          this.$message.success("查询成功");
        }
      );
    },
    showAddMode() {
      this.reset();
      this.getTreeselect();
      this.form.contractCounterpartHead = this.userInfo.userId;
      this.open = true;
      this.title = "添加合作方";
    },
    showUpdateMode(row) {
      this.loading = true;
      this.reset();
      this.getTreeselect();
      const id = row.id || this.ids;
      getContractCounterpart(id).then((response) => {
        this.loading = false;
        response.data.contactsArray = JSON.parse(response.data.contacts);
        response.data.attachmentsArray = JSON.parse(response.data.attachments);
        response.data.bankJsonArray = JSON.parse(response.data.bankJson);
        response.data.contactsArray =
          response.data.contactsArray == null
            ? []
            : response.data.contactsArray;
        response.data.attachmentsArray =
          response.data.attachmentsArray == null
            ? []
            : response.data.attachmentsArray;
        response.data.bankJsonArray =
          response.data.bankJsonArray == null
            ? []
            : response.data.bankJsonArray;
        this.form = response.data;
        this.open = true;
        this.title = "修改合作方";
        if (response.data.remarks) {
          this.form.remarkJson = JSON.parse(response.data.remarks);
        }
      });
    },
    showViewMode(row) {
      this.loading = true;
      this.reset();
      this.getTreeselect();
      this.viewDisabled();
      const id = row.id || this.ids;
      getContractCounterpart(id).then((response) => {
        this.loading = false;
        response.data.contactsArray = JSON.parse(response.data.contacts);
        response.data.attachmentsArray = JSON.parse(response.data.attachments);
        response.data.bankJsonArray = JSON.parse(response.data.bankJson);
        response.data.contactsArray =
          response.data.contactsArray == null
            ? []
            : response.data.contactsArray;
        response.data.attachmentsArray =
          response.data.attachmentsArray == null
            ? []
            : response.data.attachmentsArray;
        response.data.bankJsonArray =
          response.data.bankJsonArray == null
            ? []
            : response.data.bankJsonArray;
        this.form = response.data;
        this.open = true;
        this.title = "查看合作方";
        if (response.data.remarks) {
          this.form.remarkJson = JSON.parse(response.data.remarks);
        }
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        id: undefined,
        contractCounterpartName: undefined,
        uscc: undefined,
        licenseFileId: undefined,
        companyType: "0",
        businessScope: undefined,
        associated: undefined,
        registeredCapital: undefined,
        address: undefined,
        legalPersonName: undefined,
        legalPersonPhone: undefined,
        legalPersonEmail: undefined,
        businessStatus: undefined,
        businessStartDate: undefined,
        businessEndDate: undefined,
        contacts: undefined,
        attachments: undefined,
        contactsArray: [],
        attachmentsArray: [],
        bankJsonArray: [],
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        delFlag: undefined,
        remarks: undefined,
        tenantId: undefined,
        forever: 0,
        contractCounterpartHead: undefined,
        remarkJson: [],
      };
      this.resetForm("form");
      this.formDisabled = false;
      this.viewShow = true;
    },

    viewDisabled() {
      this.formDisabled = true;
      this.viewShow = false;
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate((valid) => {
        if (valid) {
          this.buttonLoading = true;
          this.form.contacts = JSON.stringify(this.form.contactsArray);
          this.form.attachments = JSON.stringify(this.form.attachmentsArray);
          this.form.bankJson = JSON.stringify(this.form.bankJsonArray);
          // 最少有一个联系人信息
          // if (this.form.contactsArray.length == 0) {
          //   this.$modal.msgError('请最少输入一条联系人信息')
          //   this.buttonLoading = false
          //   return
          // }
          if (this.form.id != null) {
            updateContractCounterpart(this.form)
              .then((response) => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.$emit("getList");
              })
              .finally(() => {
                this.buttonLoading = false;
              });
          } else {
            addContractCounterpart(this.form)
              .then((response) => {
                this.$modal.msgSuccess("新增成功");
                this.open = false;
                this.$emit("getList");
              })
              .finally(() => {
                this.buttonLoading = false;
              });
          }
        } else {
          this.$nextTick(() => {
            const isError = document.getElementsByClassName("is-error");
            isError[0].scrollIntoView({
              // 滚动到指定节点
              // 值有start,center,end，nearest，当前显示在视图区域中间
              block: "center",
              // 值有auto、instant,smooth，缓动动画（当前是慢速的）
              behavior: "smooth",
            });
          });
          return false;
        }
      });
    },
    /** 表单新增银行信息 */
    addBank() {
      this.form.bankJsonArray.push({
        bankName: "",
        cardNo: "",
      });
    },
    /** 表单删除联系人操作 */
    removeBank(item) {
      var index = this.form.bankJsonArray.indexOf(item);
      if (index !== -1) {
        this.form.bankJsonArray.splice(index, 1);
      }
    },
    /** 表单新增联系人操作 */
    addContacts() {
      this.form.contactsArray.push({
        key: Date.now(),
        name: "",
        tel: "",
        email: "",
        remarks: "",
      });
    },
    /** 表单删除联系人操作 */
    removeContacts(item) {
      var index = this.form.contactsArray.indexOf(item);
      if (index !== -1) {
        this.form.contactsArray.splice(index, 1);
      }
    },
    /** 表单新增资质信息操作 */
    addAttachments() {
      this.form.attachmentsArray.push({
        key: Date.now(),
        name: "",
        files: [],
        remarks: "",
        forever: 0,
        startDate: undefined,
        endDate: undefined,
      });
    },
    /** 表单删除资质信息操作 */
    removeAttachments(item) {
      var index = this.form.attachmentsArray.indexOf(item);
      if (index !== -1) {
        this.form.attachmentsArray.splice(index, 1);
      }
    },
    fileUploadSuccess(attachment, list) {},
    changeForever(value) {
      if (value == 1) {
        this.form.businessEndDate = "";
      }
    },
    changeAttachForever(value, form) {
      if (value == 1) {
        form.endDate = "";
      }
    },
    handleChange(value) {
      if (value == undefined) return;
      const userId = value[value.length - 1];
      // let deptId = value[value.length-2];
      this.form.contractCounterpartHead = userId;
      // this.form.custodyDepartmentId = deptId;
      // const pathLabels =  this.$refs['cascaderItem'].getCheckedNodes()[0].pathLabels;
      // this.form.custodyDepartmentName = pathLabels[pathLabels.length-2];
      // this.form.stampedByName = pathLabels[pathLabels.length-1];
    },
    /** 查询部门下拉树结构 */
    getTreeselect() {
      deptTreeSelect().then((response) => {
        this.deptPersonOptions = response.data;
      });
    },
    validatePhone(rule, value, callback) {
      if (value === "") {
        callback(new Error("电话号码不能为空"));
      } else {
        const phoneRegex = /^(?:(?:\+|00)86)?1[3-9]\d{9}$/;
        const landlineRegex = /^(?:0\d{2,3}-?)?[2-9]\d{6,7}(-\d{1,4})?$/;
        if (phoneRegex.test(value) || landlineRegex.test(value)) {
          callback();
        } else {
          callback(new Error("请输入有效的手机号或座机号"));
        }
      }
    },
  },
};
</script>
<style lang="scss" scoped>
.dialog-card {
  margin-bottom: 10px;
  .clearfix:before,
  .clearfix:after {
    display: table;
    content: "";
  }
  .clearfix:after {
    clear: both;
  }
}
.dialog-card-header {
  padding-bottom: 30px;
}
.dialog-card-title {
  display: inline-block;
  padding: 0 10px;
  font-size: 16px;
  border-left: 2px solid #1890ff;
}
</style>
