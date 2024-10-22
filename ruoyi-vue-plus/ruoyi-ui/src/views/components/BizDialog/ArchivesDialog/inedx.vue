<template>
  <el-dialog
    title="选择档案"
    :visible.sync="dialogVisible"
    :width="width"
    append-to-body
    destroy-on-close
    class="Jdialog Jdialog_center"
  >
    <el-form ref="queryForm" :inline="true" :model="queryParams">
      <el-form-item label="档案编号" prop="archivesCode" v-if="false">
        <el-input
          v-model="queryParams.archivesCode"
          placeholder="请输入档案编号"
          clearable
          maxlength="40"
          show-word-limit
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="档案名称" prop="archivesName">
        <el-input
          v-model="queryParams.archivesName"
          placeholder="请输入档案名称"
          clearable
          maxlength="50"
          show-word-limit
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="存放地点" prop="archivesStorageLocation">
        <el-input
          v-model="form.archivesStorageLocation"
          placeholder="请输入存放地点"
          clearable
          maxlength="50"
          show-word-limit
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleQuery">查询</el-button>
        <el-button type="info" plain @click="resetQuery">重置</el-button>
        <el-button type="primary" @click="handleAdd">新增档案</el-button>
      </el-form-item>
    </el-form>
    <el-table
      v-loading="loading"
      :data="archivesList"
      @selection-change="handleSelectionChange"
    >
      <el-table-column v-if="false" label="主键" align="center" prop="id" />
      <el-table-column type="selection" width="50" align="center" />
      <el-table-column
        property="archivesCode"
        label="档案编号"
        v-if="false"
      />
      <el-table-column
        property="archivesName"
        label="档案名称"
      />
      <el-table-column
        property="archivesYear"
        label="档案年份"
      />
      <el-table-column
        label="档案密级"
        align="center"
        prop="archivesClassified"
      >
        <template slot-scope="scope">
          <dict-tag
            :options="dict.type.SECRET_LEVEL"
            :value="scope.row.archivesClassified"
          />
        </template>
      </el-table-column>
      <el-table-column
        property="archivesStorageLocation"
        label="存放地点"
      />
    </el-table>
    <pagination
      v-show="total > 0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />
    <div slot="footer" class="dialog-footer">
      <el-button type="primary" @click="handleSelectArchives">确 定</el-button>
      <el-button @click="dialogVisible = false">取 消</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { listArchives } from '@/api/conf/archives'
export default {
  dicts: ['SECRET_LEVEL'],
  props: {
    width: {
      type: String,
      default: '1200px'
    }
  },
  data() {
    return {
      // 加载状态
      loading: false,
      // 遮罩层
      dialogVisible: false,
      // 档案表格数据
      archivesList: [],
      // 总条数
      total: 0,
      // 选中数组
      ids: [],
      // 表单
      form: {},
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        archivesCode: '123',
        archivesName: undefined,
        archivesStorageLocation: undefined
      }
    }
  },
  methods: {
    show() {
      this.getList()
      this.dialogVisible = true
    },
    getList() {
      this.loading = true
      listArchives(this.queryParams).then((response) => {
        this.archivesList = response.rows
        this.total = response.total
        this.loading = false
      })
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
    // 新增档案
    handleAdd() {},
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
    },
    // 选择归档档案
    handleSelectArchives() {}
  }
}
</script>
<style lang="scss" scoped>
</style>
