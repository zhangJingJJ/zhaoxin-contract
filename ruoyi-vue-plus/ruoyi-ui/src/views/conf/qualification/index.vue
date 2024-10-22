<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
          <el-col :span="6">
            <el-form-item label="公司名称" prop="companyId">
              <el-select
                v-model="queryParams.companyId"
                placeholder="请选择公司"
                clearable
                size="small"
                :filterable="true"
                @change="handleQuery"
              >
                <el-option
                  v-for="item in signingSubjectOptions"
                  :key="item.id"
                  :label="item.signingSubjectName"
                  :value="item.id"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="资质名称" prop="qualificationName">
              <el-input
                v-model="queryParams.qualificationName"
                placeholder="请输入资质名称"
                clearable
                maxlength="40"
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="可用状态" prop="status">
              <el-select v-model="queryParams.status" placeholder="请选择可用状态" clearable
                @change="handleQuery">
                <el-option
                  v-for="dict in dict.type.USE_STATUS"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item>
              <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
              <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
            </el-form-item>
          </el-col>
        </el-form>
      </el-row>
      <div class="Jcommon-layout-main Jflex-main">
        <div class="Jcommon-head">
          <el-row :gutter="10" class="mb8" style="width:100%;">
            <el-col :span="1.5">
              <el-button
                type="primary"
                plain
                icon="el-icon-plus"
                size="mini"
                @click="handleAdd"
                v-hasPermi="['conf:qualification:add']"
              >新增</el-button>
            </el-col>
            <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
          </el-row>
        </div>
        
        <JTable v-loading="loading" :hasC="false" :hasNo="false" :data="qualificationList" @selection-change="handleSelectionChange">
          <el-table-column label="主键" align="center" prop="id" v-if="false"/>
          <el-table-column label="资质名称" align="center" prop="qualificationName" />
          <el-table-column label="公司名称" align="center" prop="signingSubjectName" />
          <!-- <el-table-column label="资质管理员" align="center" prop="headName" /> -->
          <el-table-column label="可用状态" align="center" prop="status">
            <template slot-scope="scope">
              <dict-tag :options="dict.type.USE_STATUS" :value="scope.row.status" />
            </template>
          </el-table-column>
          <el-table-column
            label="创建时间"
            align="center"
            prop="createTime"
            width="180px"
          >
            <template slot-scope="scope">
              <span>{{
                parseTime(scope.row.createTime, "{y}-{m}-{d}")
              }}</span>
            </template>
          </el-table-column>
          <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
            <template slot-scope="scope">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
                v-hasPermi="['conf:qualification:edit']"
              >编辑</el-button>
              <el-button
                size="mini"
                type="text"
               icon="el-icon-delete"
                @click="handleDelete(scope.row)"
                v-hasPermi="['conf:qualification:remove']"
              >删除</el-button>
            </template>
          </el-table-column>
        </JTable>

        <pagination
          v-show="total>0"
          :total="total"
          :page.sync="queryParams.pageNum"
          :limit.sync="queryParams.pageSize"
          @pagination="getList"
        />
      </div>
    </div>
    <!-- 添加或修改资质信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="600px" append-to-body :close-on-click-modal="false" class="Jdialog Jdialog_center">
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="资质名称" prop="qualificationName">
          <el-input v-model="form.qualificationName" placeholder="请输入资质名称" show-word-limit maxlength="40"/>
        </el-form-item>
        <el-form-item label="公司" prop="companyId">
          <el-select
                v-model="form.companyId"
                placeholder="请选择公司"
                clearable
                size="small"
                :filterable="true"
                @change="onCompanySelect"
                @focus="onCompanySelect"
              >
                <el-option
                  v-for="item in signingSubjectOptions"
                  :key="item.id"
                  :label="item.signingSubjectName"
                  :value="item.id"
                />
              </el-select>
        </el-form-item>
        <!-- <el-form-item label="资质管理员" prop="qualificationManagerId">
          <el-cascader
            ref="cascaderItem"
            v-model="form.qualificationManagerId"
            :options="deptPersonOptions"
            :props="defaultProps"
            :filterable="true"
            :show-all-levels="false"
            placeholder="请选择资质管理员"
            @change="handleChange"
            style="width: 100%"
          />
        </el-form-item> -->
        <el-form-item label="资质文件" prop="qualificationFiles">
          <FileUploadContract
            v-model="form.qualificationFiles"
            upload-module="qualification"
            :limit="10"
            :file-type="fileType"
            :file-size="70"
            style="width: 100%"
          />
        </el-form-item>
        <el-form-item label="可用状态">
          <el-radio-group v-model="form.status">
            <el-radio
              v-for="dict in dict.type.USE_STATUS"
              :key="dict.value"
              :label="dict.value"
            >{{dict.label}}</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="备注" prop="remarks">
          <el-input v-model="form.remarks" type="textarea" placeholder="请输入内容"  show-word-limit maxlength="200"/>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { 
  listQualification, 
  getQualification, 
  delQualification, 
  addQualification, 
  updateQualification,
  deptTreeSelect,
  listSigningSubject
 } from "@/api/conf/qualification";
import orgSelect from '@/components/OrgSelect'
export default {
  name: "Qualification",
  components: { orgSelect},
  dicts: ['USE_STATUS'],
  data() {
    return {
      // 上传的文件
      uploadFile: {},
      // 公司数据源
      signingSubjectOptions:[],
      // 人员数据源
      defaultProps: {
        value: 'id',
        label: 'name',
        disabled: 'disabled'
      },
      // 部门树
      deptPersonOptions: undefined,
      // 文件类型
      fileType: [
        'pdf',
        'png',
        'jpg',
        'jpeg'
      ],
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
      // 资质信息表格数据
      qualificationList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        qualificationName: undefined,
        companyId: undefined,
        status: undefined,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        id: [
          { required: true, message: "主键不能为空", trigger: "blur" }
        ],
        qualificationName: [
          { required: true, message: "资质名称不能为空", trigger: "blur" }
        ],
        companyId: [
          { required: true, message: "公司不能为空", trigger: "blur" }
        ],
        qualificationManagerId: [
          { required: true, message: "资质管理员不能为空", trigger: "blur" }
        ],
        qualificationFiles: [
          { required: true, message: "资质文件不能为空", trigger: "blur" }
        ],
        status: [
          { required: true, message: "可用状态不能为空", trigger: "blur" }
        ]
      }
    };
  },
  created() {
    this.getList();
    this.getCompanyOptions();
  },
  methods: {
    /** 文件上传成功 */
    fileUploadSuccess(file) {
      this.uploadFile = {
        uid: file.uid,
        name: file.name,
        form: 'upload'
      }
    },
    onCompanySelectFocus() {
      this.onCompanySelect('')
    },
    getCompanyOptions() {
      listSigningSubject().then((response) => {
        this.signingSubjectOptions = response.data
      })
    }
    ,
    /** 选择公司 */
    onCompanySelect(e) {
      this.form.signingSubjectName = e
      
    },
    /** 修改资质管理员 */
    handleChange(value) {
      if (value == undefined) return
      const userId = value[value.length - 1]
      this.form.qualificationManagerId = userId
    },
    /** 查询资质信息列表 */
    getList() {
      this.loading = true;
      listQualification(this.queryParams).then(response => {
        this.qualificationList = response.rows;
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
        qualificationName: undefined,
        companyId: undefined,
        qualificationManagerId: undefined,
        qualificationFiles: undefined,
        status: "0",
        tenantId: undefined,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        delFlag: undefined,
        remarks: undefined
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
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加资质信息";
      this.getTreeselect();
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true;
      this.reset();
      const id = row.id || this.ids;
      this.getTreeselect();
      this.onCompanySelect(row.signingSubjectName);
      getQualification(id).then(response => {
        this.loading = false;
        this.form = response.data;
        this.form.qualificationFiles = JSON.parse(
          response.data.qualificationFiles
          );
        this.open = true;
        this.title = "修改资质信息";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.buttonLoading = true;
          if (this.form.id != null) {
            if(this.form.qualificationFiles != null && this.form.qualificationFiles.length > 0){
              this.form.qualificationFiles = JSON.stringify(this.form.qualificationFiles);
            } else {
              this.form.qualificationFiles = undefined;
            }
            updateQualification(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            }).finally(() => {
              this.buttonLoading = false;
            });
          } else {
            if(this.form.qualificationFiles != null && this.form.qualificationFiles.length > 0){
              this.form.qualificationFiles = JSON.stringify(this.form.qualificationFiles);
            }
            addQualification(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            }).finally(() => {
              this.buttonLoading = false;
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除资质名称为"' + row.qualificationName + '"的数据项？').then(() => {
        this.loading = true;
        return delQualification(ids);
      }).then(() => {
        this.loading = false;
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).finally(() => {
        this.loading = false;
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('conf/qualification/export', {
        ...this.queryParams
      }, `qualification_${new Date().getTime()}.xlsx`)
    },
    /** 查询部门下拉树结构 */
    getTreeselect() {
      deptTreeSelect().then((response) => {
        this.deptPersonOptions = response.data
      })
    }
  }
};
</script>
