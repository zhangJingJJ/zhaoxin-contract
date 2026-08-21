<template>
  <div>
    <h4>联系人信息</h4>
    <ZnTableRadio
      ref="TableContacts"
      v-model="select.table2"
      :data="contactsList"
      @radio-select="radioSelect1"
    >
      <el-table-column property="name" label="姓名" width="120">
        <template slot-scope="scope">
          {{ scope.row.name }}
          <span
            v-if="scope.row.remarks == 'sysUser'"
            class="text-primary"
            style="cursor: pointer"
            @click="getUserList"
          >更换</span>
        </template>
      </el-table-column>
      <el-table-column property="tel" label="联系方式" />
      <el-table-column property="email" label="邮箱" />
    </ZnTableRadio>
    <h4>银行帐号</h4>
    <ZnTableRadio
      ref="TableBank"
      v-model="select.table3"
      :data="bankList"
      @radio-select="radioSelect2"
    >
      <el-table-column property="bankName" label="开户行" />

      <el-table-column property="cardNo" label="银行帐号" />
    </ZnTableRadio>
    <!--用户列表对话框-->
    <el-dialog
      title="选择用户"
      :visible.sync="showUserTable"
      width="900px"
      append-to-body
    >
      <!--用户列表表格-->
      <div>
        <el-form
          ref="queryUserForm"
          :model="queryUserParams"
          :inline="true"
          label-width="68px"
        >
          <el-form-item label="用户姓名" prop="nickName">
              <el-input
                v-model="queryUserParams.nickName"
                placeholder="请输入用户姓名"
                clearable
                size="small"
                style="width: 240px"
                @keyup.enter.native="handleUserQuery"
              />
            </el-form-item>
          <el-form-item label="手机号码" prop="phonenumber">
            <el-input
              v-model="queryUserParams.phonenumber"
              placeholder="请输入手机号码"
              clearable
              size="small"
              style="width: 240px"
              @keyup.enter.native="handleUserQuery"
            />
          </el-form-item>
          <el-form-item>
            <el-button
              type="primary"
              icon="el-icon-search"
              size="mini"
              @click="handleUserQuery"
            >搜索</el-button>
            <el-button
              icon="el-icon-refresh"
              size="mini"
              @click="resetUserQuery"
            >重置</el-button>
          </el-form-item>
        </el-form>

        <el-row :gutter="10" class="mb8">
          <right-toolbar @queryTable="getUserList" />
        </el-row>

        <el-table v-loading="userLoading" :data="userList">
          <el-table-column
            label="用户姓名"
            align="center"
            prop="nickName"
            :show-overflow-tooltip="true"
          />
          <el-table-column
            label="部门"
            align="center"
            :show-overflow-tooltip="true"
          >
            <template slot-scope="scope">
              {{ scope.row.deptNames.join(";") }}
            </template>
          </el-table-column>
          <!-- <el-table-column
            label="联系方式"
            align="center"
            prop="phonenumber"
            width="120"
          /> -->
          <el-table-column
            label="邮箱号"
            align="center"
            prop="email"
            width="160"
          />
          <el-table-column label="操作" align="center" fixed="right">
            <template slot-scope="scope">
              <el-button size="mini" @click="handleUserSelectionChange(scope.row)">选择</el-button>
            </template>
          </el-table-column>
        </el-table>

        <pagination
          v-show="userTotal > 0"
          :total="userTotal"
          :page.sync="queryUserParams.pageNum"
          :limit.sync="queryUserParams.pageSize"
          @pagination="getUserList"
        />
      </div>

    </el-dialog>
  </div>
</template>

<script>
import ZnTableRadio from '@/components/ZnTableRadio/ZnTableRadio.vue'
import { listUser } from '@/api/system/user'
export default {
  components: { ZnTableRadio },
  dicts: ['BUSINESS_STATUS', 'sys_yes_no', 'PARTNER_TYPE'],
  props: {
    select: {
      type: Object,
      default: {}
    },
    contactsList: {
      type: Array,
      default: () => []
    },
    bankList: {
      type: Array,
      default: () => []
    }
  },
  data() {
    return {
      showUserTable: false,
      // 遮罩层
      userLoading: false,
      // 总条数
      userTotal: 0,
      userList: [],
      // 查询参数
      queryUserParams: {
        pageNum: 1,
        pageSize: 10,
        nickName: undefined,
        phonenumber: undefined,
        status: 0
      }
    }
  },
  mounted() {},
  methods: {
    radioSelect1() {
      this.$emit('selectTable', '2', this.select.table2)
    },
    radioSelect2() {
      this.$emit('selectTable', '3', this.select.table3)
    },
    getUserList() {
      this.loading = true
      this.showUserTable = true
      listUser(this.queryUserParams).then((response) => {
        this.userList = response.rows
        this.userTotal = response.total
        this.userLoading = false
      })
    },
    // 多选框选中数据
    handleUserSelectionChange(row) {
      this.selectedRow = row
      this.submitForm()
    },
    /** 提交按钮 */
    submitForm() {
      const selectedRow = this.selectedRow
      if (!selectedRow) {
        this.showError('请先选择联系人')
        return
      }
      const userInfo = {
        name: selectedRow.nickName,
        tel: selectedRow.phonenumber,
        email: selectedRow.email,
        remarks: 'sysUser',
        key: selectedRow.userId
      }
      if (!userInfo.tel) {
        this.showError('所选用户的联系方式不能为空')
        return
      }

      this.$emit('changeContact', [userInfo])
      this.showUserTable = false
    },
    /** 搜索按钮操作 */
    handleUserQuery() {
      this.queryUserParams.page = 1
      this.getUserList()
    },
    /** 重置按钮操作 */
    resetUserQuery() {
      this.resetForm('queryUserForm')
      this.handleUserQuery()
    },
    showError(msg) {
      this.$message({ showClose: true, message: msg, type: 'error' })
    }
  }
}
</script>
