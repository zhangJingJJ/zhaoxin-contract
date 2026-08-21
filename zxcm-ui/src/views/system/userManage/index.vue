<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form
          :model="queryParams"
          ref="queryForm"
          size="small"
          :inline="true"
          v-show="showSearch"
          label-width="68px"
        >
          <el-col :span="6">
            <el-form-item label="管理用户" prop="managerUserName">
              <el-input
                v-model="queryParams.managerUserName"
                placeholder="请输入管理用户名"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="被管用户" prop="managedUserName">
              <el-input
                v-model="queryParams.managedUserName"
                placeholder="请输入被管理用户名"
                clearable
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
                >搜索</el-button
              >
              <el-button icon="el-icon-refresh" size="mini" @click="resetQuery"
                >重置</el-button
              >
            </el-form-item>
          </el-col>
        </el-form>
      </el-row>
      <div class="Jcommon-layout-main Jflex-main">
        <el-alert
          title="注意：当'管理用户'拥有部门及以上权限，可以查看和跟踪'被管理用户'的合同数据"
          type="success">
        </el-alert>
        <div class="Jcommon-head">
          <el-row :gutter="10" class="mb8" style="width: 100%">
            <el-col :span="1.5">
              <el-button
                type="primary"
                plain
                icon="el-icon-plus"
                size="mini"
                @click="handleAdd"
                v-hasPermi="['system:userManage:add']"
                >新增</el-button
              >
              <el-button
                plain
                 icon="el-icon-arrow-left"
                size="mini"
                @click="back"
                v-hasPermi="['system:userManage:add']"
                >返回</el-button
              >
            </el-col>
            <right-toolbar
              :showSearch.sync="showSearch"
              @queryTable="getList"
            ></right-toolbar>
          </el-row>
        </div>

        <JTable
          v-loading="loading"
          :hasC="false"
          :hasNO="false" 
          :data="userManageList"
          @selection-change="handleSelectionChange"
        >
          <el-table-column label="标题" align="center" prop="title" />
          <el-table-column label="管理用户" align="center" prop="managerUserName" />
          <el-table-column
            label="被管理用户"
            align="center"
            prop="managedUserName"
          />
          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
          >
            <template slot-scope="scope">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
                v-hasPermi="['system:userManage:edit']"
                >修改</el-button
              >
              <el-button
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDelete(scope.row)"
                v-hasPermi="['system:userManage:remove']"
                >删除</el-button
              >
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
    <!-- 添加或修改用户数据管辖功能对话框 -->
    <el-dialog
      :title="title"
      :visible.sync="open"
      width="500px"
      append-to-body
      :close-on-click-modal="false"
      class="Jdialog Jdialog_center"
    >
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="标题" prop="title">
          <el-input
            v-model="form.title"
            placeholder="请输入标题"
            maxlength="30"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="管理用户" prop="managerUser">
          <!-- <el-input
            v-model="form.managerUser"
            placeholder="请输入管理用户"
            show-word-limit
          /> -->
          <el-cascader
            ref="cascaderItem"
            v-model="form.managerUser"
            :options="deptPersonOptions"
            :props="defaultProps"
            :filterable="true"
            :show-all-levels="false"
            placeholder="请选择负责人"
          />
        </el-form-item>
        <el-form-item label="被管理用户" prop="managedUsers">
          <!-- <el-input
            v-model="form.managedUsers"
            placeholder="请输入被管理用户"
            show-word-limit
          /> -->
          <el-cascader
            ref="cascaderItem"
            v-model="form.managedUsers"
            :options="deptPersonOptions"
            :props="defaultProps"
            :filterable="true"
            :show-all-levels="false"
            placeholder="请选择负责人"
          />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button :loading="buttonLoading" type="primary" @click="submitForm"
          >确 定</el-button
        >
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  listUserManage,
  getUserManage,
  delUserManage,
  addUserManage,
  updateUserManage,
  deptTreeSelect,
} from "@/api/system/userManage";

export default {
  name: "UserManage",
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
      // 总条数
      total: 0,
      // 用户数据管辖功能表格数据
      userManageList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        managerUser: undefined,
        managedUsers: undefined,
        managerUser: undefined,
        managedUsers: undefined,
        title: undefined,
        delFlag: undefined,
        REMARK: undefined,
      },
      // 表单参数
      form: {},
      defaultProps: {
        value: "id",
        label: "name",
        disabled: "disabled",
        emitPath: false,
      },
      deptPersonOptions: undefined,
      // 表单校验
      rules: {
        id: [{ required: true, message: "主键不能为空", trigger: "blur" }],
        managerUser: [
          { required: true, message: "管理用户不能为空", trigger: "blur" },
        ],
        managedUsers: [
          { required: true, message: "被管理用户不能为空", trigger: "blur" },
        ],
        tenantId: [
          { required: true, message: "租户ID不能为空", trigger: "blur" },
        ],
        title: [{ required: true, message: "说明不能为空", trigger: "blur" }],
        delFlag: [
          {
            required: true,
            message: "0 未删除 2 已删除不能为空",
            trigger: "blur",
          },
        ],
        createBy: [
          { required: true, message: "创建者不能为空", trigger: "blur" },
        ],
        createTime: [
          { required: true, message: "创建时间不能为空", trigger: "blur" },
        ],
        updateBy: [
          { required: true, message: "更新者不能为空", trigger: "blur" },
        ],
        updateTime: [
          { required: true, message: "更新时间不能为空", trigger: "blur" },
        ],
        REMARK: [{ required: true, message: "备注不能为空", trigger: "blur" }],
      },
    };
  },
  created() {
    this.getList();
    this.getTreeselect();
  },
  methods: {
    back() {
      this.$emit("close");
    },
    /** 查询用户数据管辖功能列表 */
    getList() {
      this.loading = true;
      listUserManage(this.queryParams).then((response) => {
        this.userManageList = response.rows;
        this.total = response.total;
        this.loading = false;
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
        managerUser: undefined,
        managedUsers: undefined,
        tenantId: undefined,
        title: undefined,
        delFlag: undefined,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        REMARK: undefined,
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map((item) => item.id);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加人员管辖配置";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true;
      this.reset();
      const id = row.id || this.ids;
      getUserManage(id).then((response) => {
        this.loading = false;
        this.form = response.data;
        this.title = "修改人员管辖配置";
        this.open = true;
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate((valid) => {
        if (valid) {
          this.buttonLoading = true;
          if (this.form.id != null) {
            updateUserManage(this.form)
              .then((response) => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              })
              .finally(() => {
                this.buttonLoading = false;
              });
          } else {
            addUserManage(this.form)
              .then((response) => {
                this.$modal.msgSuccess("新增成功");
                this.open = false;
                this.getList();
              })
              .finally(() => {
                this.buttonLoading = false;
              });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal
        .confirm('是否确认删除当前数据项？')
        .then(() => {
          this.loading = true;
          return delUserManage(ids);
        })
        .then(() => {
          this.loading = false;
          this.getList();
          this.$modal.msgSuccess("删除成功");
        })
        .finally(() => {
          this.loading = false;
        });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download(
        "system/userManage/export",
        {
          ...this.queryParams,
        },
        `userManage_${new Date().getTime()}.xlsx`
      );
    },
    /** 查询部门下拉树结构 */
    getTreeselect() {
      deptTreeSelect().then((response) => {
        this.deptPersonOptions = response.data;
      });
    },
  },
};
</script>
