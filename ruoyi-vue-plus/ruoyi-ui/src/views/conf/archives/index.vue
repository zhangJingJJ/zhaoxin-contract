<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form v-show="showSearch" ref="queryForm" :model="queryParams" size="small" :inline="true" label-width="68px">
          <el-col :span="6">
            <el-form-item label="档案名称" prop="archivesName">
              <el-input
                v-model="queryParams.archivesName"
                placeholder="请输入档案名称"
                clearable
                maxlength="20"
                show-word-limit
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6" v-if="false">
            <el-form-item label="档案编号" prop="archivesCode">
              <el-input
                v-model="queryParams.archivesCode"
                placeholder="请输入档案编号"
                clearable
                maxlength="40"
                show-word-limit
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="档案年份" prop="archivesYear">
              <el-date-picker
                v-model="queryParams.archivesYear"
                clearable
                type="year"
                value-format="yyyy-MM-dd"
                placeholder="请选择档案年份"
                @change="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="档案密级" prop="archivesClassified">
              <el-select v-model="queryParams.archivesClassified" placeholder="请选择档案密级" clearable @change="handleQuery">
                <el-option
                  v-for="dict in dict.type.SECRET_LEVEL"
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
                v-hasPermi="['conf:archives:add']"
                type="primary"
                plain
                icon="el-icon-plus"
                size="mini"
                @click="handleAdd"
              >新增</el-button>
            </el-col>
            <right-toolbar :show-search.sync="showSearch" @queryTable="getList" />
          </el-row>
        </div>

        <JTable v-loading="loading" :has-c="false" :has-n-o="true" :data="archivesList" @selection-change="handleSelectionChange">
          <el-table-column v-if="false" label="主键" align="center" prop="id" />
          <el-table-column label="档案编号" align="center" prop="archivesCode" v-if="false"/>
          <el-table-column label="档案名称" align="center" prop="archivesName" />
          <el-table-column label="档案密级" align="center" prop="archivesClassified">
            <template slot-scope="scope">
              <dict-tag :options="dict.type.SECRET_LEVEL" :value="scope.row.archivesClassified" />
            </template>
          </el-table-column>
          <el-table-column label="档案年份" align="center" prop="archivesYear" width="180">
            <template slot-scope="scope">
              <span>{{ parseTime(scope.row.archivesYear, '{y}') }}</span>
            </template>
          </el-table-column>
          <el-table-column label="存放地点" align="center" prop="archivesStorageLocation" />
          <el-table-column label="备注" align="center" prop="remarks">
            <template slot-scope="scope">
              <span
                :title="scope.row.remarks"
                style="
              white-space:nowrap;
              text-overflow:ellipsis;
              overflow:hidden;
              width: 120px;
              display:block"
              >{{ scope.row.remarks }}
              </span>
            </template>
          </el-table-column>
          <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
            <template slot-scope="scope">
              <el-button
                v-hasPermi="['conf:archives:edit']"
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
              >修改</el-button>
              <el-button
                v-hasPermi="['conf:archives:remove']"
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDelete(scope.row)"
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
    <!-- 添加或修改档案管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="600px" append-to-body :close-on-click-modal="false">
      <el-form ref="form" :model="form" :rules="rules" label-width="150px">
        <el-form-item label="档案名称" prop="archivesName">
          <el-input v-model="form.archivesName" placeholder="请输入档案名称" maxlength="20" show-word-limit :disabled="archivesNameDisabled" />
        </el-form-item>
        <el-form-item label="档案年份" prop="archivesYear">
          <el-date-picker
            v-model="form.archivesYear"
            clearable
            type="year"
            value-format="yyyy-MM-dd"
            placeholder="请选择档案年份"
            :disabled="archivesYearDisabled"
          />
        </el-form-item>
        <el-form-item label="档案编号" prop="archivesCode" v-if="false">
          <el-col :span="24">
            <el-input v-model="form.archivesCode" placeholder="请输入档案编号" maxlength="40" show-word-limit style="width: 70%;" :disabled="archivesCodeDisabled" />&#160;
            <el-button v-if="createCode.show" type="primary" style="width: 20%;" @click="createCode">生成</el-button>
          </el-col>
        </el-form-item>
        <el-form-item label="档案密级" prop="archivesClassified">
          <el-select v-model="form.archivesClassified" placeholder="请选择档案密级">
            <el-option
              v-for="dict in dict.type.SECRET_LEVEL"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="档案存放地点" prop="archivesStorageLocation">
          <el-input v-model="form.archivesStorageLocation" placeholder="请输入档案存放地点" maxlength="30" show-word-limit />
        </el-form-item>
        <el-form-item label="备注" prop="remarks">
          <el-input v-model="form.remarks" type="textarea" placeholder="请输入内容" maxlength="200" show-word-limit rows="5" />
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
import { listArchives, getArchives, delArchives, addArchives, updateArchives, createCode, useBillCode } from '@/api/conf/archives'

export default {
  name: 'Archives',
  dicts: ['SECRET_LEVEL'],
  data() {
    return {
      pickerOptions: {
        disabledDate: (time) => {
          const tempTime = 3600 * 1000 * 24
          return time.getTime() > new Date() - tempTime
        }
      },
      // 档案编号
      archivesCodeDisabled: false,
      // 档案名称
      archivesNameDisabled: false,
      // 档案年份
      archivesYearDisabled: false,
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
      // 档案管理表格数据
      archivesList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        archivesName: undefined,
        archivesYear: undefined,
        archivesCode: undefined,
        archivesClassified: undefined
      },
      // 查询编号参数
      queryCodeParams: {
        flowCode: undefined,
        contractTypeCode: undefined
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        id: [
          { required: true, message: '主键不能为空', trigger: 'blur' }
        ],
        archivesName: [
          { required: true, message: '档案名称不能为空', trigger: 'blur' }
        ],
        archivesYear: [
          { required: true, message: '档案年份不能为空', trigger: 'blur' }
        ],
        archivesCode: [
          { required: true, message: '档案编号不能为空', trigger: 'blur' }
        ],
        archivesClassified: [
          { required: true, message: '档案密级不能为空', trigger: 'change' }
        ],
        delFlag: [
          { required: true, message: '0 未删除 1 已删除不能为空', trigger: 'blur' }
        ],
        tenantId: [
          { required: true, message: '租户id不能为空', trigger: 'blur' }
        ]
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    /** 查询档案管理列表 */
    getList() {
      this.loading = true
      listArchives(this.queryParams).then(response => {
        this.archivesList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.form = {
        id: undefined,
        archivesName: undefined,
        archivesYear: undefined,
        archivesCode: undefined,
        archivesClassified: undefined,
        archivesStorageLocation: undefined,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        delFlag: undefined,
        remarks: undefined,
        tenantId: undefined
      }
      this.resetForm('form')
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm('queryForm')
      this.handleQuery()
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加档案管理'
      this.createCode.show = true
      this.archivesCodeDisabled = false
      this.archivesNameDisabled = false
      this.archivesYearDisabled = false
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true
      this.reset()
      const id = row.id || this.ids
      this.createCode.show = false
      this.archivesCodeDisabled = true
      this.archivesNameDisabled = true
      this.archivesYearDisabled = true
      getArchives(id).then(response => {
        this.loading = false
        this.form = response.data
        this.open = true
        this.title = '修改档案管理'
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs['form'].validate(valid => {
        if (valid) {
          this.buttonLoading = true
          if (this.form.id != null) {
            updateArchives(this.form).then(response => {
              this.$modal.msgSuccess('修改成功')
              this.open = false
              this.getList()
            }).finally(() => {
              this.buttonLoading = false
            })
          } else {
            addArchives(this.form).then(response => {
              this.$modal.msgSuccess('新增成功')
              this.open = false
              this.getList()
              const code = 'ARCHIVE_RULE'
              useBillCode(code).then(response => {
                //console.log(response)
              })
            }).finally(() => {
              this.buttonLoading = false
            })
          }
        }
      })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids
      const archivesCode = row.archivesCode
      this.$modal.confirm('是否确认删除档案管理编号为"' + archivesCode + '"的数据项？').then(() => {
        this.loading = true
        return delArchives(ids)
      }).then(() => {
        this.loading = false
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).finally(() => {
        this.loading = false
      })
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('demo/archives/export', {
        ...this.queryParams
      }, `archives_${new Date().getTime()}.xlsx`)
    },
    /** 生成档案编号 */
    createCode() {
      const code = 'ARCHIVE_RULE'
      this.queryCodeParams.flowCode = '2'
      this.queryCodeParams.contractTypeCode = '1'
      createCode(code, this.queryCodeParams).then(response => {
        const name = response.data
        this.form.archivesCode = name
      })
    }
  }
}
</script>
