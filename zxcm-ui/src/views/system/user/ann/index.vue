<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form
          v-show="showSearch"
          ref="queryForm"
          :model="queryParams"
          size="small"
          :inline="true"
          label-width="68px"
        >
          <el-col :span="6">
            <el-form-item label="标题" prop="title">
              <el-input
                v-model="queryParams.title"
                placeholder="请输入标题"
                clearable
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
        <div class="Jcommon-head">
          <el-row :gutter="10" class="mb8" style="width: 100%">
            <el-col :span="1.5">
              <el-button
                type="primary"
                plain
                icon="el-icon-check"
                size="mini"
                @click="readAll"
                >全部标为已读</el-button
              >
            </el-col>
            <right-toolbar
              :show-search.sync="showSearch"
              @queryTable="getList"
            />
          </el-row>
        </div>

        <JTable
          v-loading="loading"
          :has-c="false"
          :has-n-o="true"
          :data="simpleList"
        >
          <!--
          <el-table-column
            label="标题"
            align="center"
            prop="title"
            width="180"
          />-->
          <el-table-column label="消息内容" align="left" prop="msgContent" >
            <template slot-scope="scope">
              <span v-if="scope.row.readFlag == '0' && !scope.row.openPage" class="text-primary"
                >{{ scope.row.msgContent }}</span
              >
              <span v-if="scope.row.readFlag == '0' && scope.row.openPage" class="text-primary" style="cursor: pointer;" @click="toPage(scope.row)"
                >{{ scope.row.msgContent }}</span
              >
              <span v-if="scope.row.readFlag == '1'" class="text-grey"
                >{{ scope.row.msgContent }}</span
              >
            </template>
          </el-table-column>
          <el-table-column
            label="发布时间"
            align="center"
            prop="sendTime"
            width="180"
          />
          <el-table-column
            label="阅读状态"
            align="center"
            prop="readFlag"
            width="180"
          >
            <template slot-scope="scope">
              <span v-if="scope.row.readFlag == '0'" class="text-primary"
                >未读</span
              >
              <span v-if="scope.row.readFlag == '1'" class="text-success"
                >已读</span
              >
            </template>
          </el-table-column>
          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
            width="180"
            v-if="false"
          >
            <template slot-scope="scope">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-s-promotion"
                
                v-if="scope.row.openPage"
                
                >去办理</el-button
              >
              <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                :disabled="scope.row.readFlag == '1'"
                @click="read(scope.row)"
                >标为已读</el-button
              >
              <!--
              <el-button
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDelete(scope.row)"
                >删除</el-button
              >-->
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
  </div>
</template>

<script>
import {
  listAnn,
  updateAnn,
  updateAllAnn,
  delAnn,
} from "@/api/notify/myAnnounce";

export default {
  name: "Ann",
  data() {
    return {
      // 按钮loading
      buttonLoading: false,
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
      // 停车场表格数据
      simpleList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        name: undefined,
        tenantId: undefined,
      },
      // 表单参数
      form: {},
    };
  },

  created() {
    this.getList();

    //监听刷新列条事件
    this.$EventBus.$on("listUpdate", (data) => {
      this.getList();
    });
  },
  beforeDestroy(){
    //移除监听事件
    this.$EventBus.$off("listUpdate")
  },
  methods: {
    getList() {
      this.loading = true;
      listAnn(this.queryParams).then((response) => {
        this.simpleList = response.rows;
        this.total = response.total;
        this.loading = false;
        this.$store.dispatch("getAnn");
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    toPage(row) {
      updateAnn({ anntId: row.anntId })
        .then(() => {
          this.loading = true;
          this.$store.dispatch("getAnn");
        })
        .finally(() => {
          this.loading = false;
          this.$router.push({path: row.openPage, query: {busId:row.busId}});
        });
    },
    read(row) {
      updateAnn({ anntId: row.anntId })
        .then(() => {
          this.loading = true;
          this.getList();
          this.$modal.msgSuccess("操作成功");
          this.$store.dispatch("getAnn");
        })
        .finally(() => {
          this.loading = false;
        });
    },
    readAll() {
      this.$modal
        .confirm("是否要将所有消息标为已读？")
        .then(() => {
          this.loading = true;
          return updateAllAnn();
        })
        .then(() => {
          this.loading = false;
          this.getList();
          this.$modal.msgSuccess("操作成功");
          this.$store.dispatch("getAnn");
        })
        .finally(() => {
          this.loading = false;
        });
    },
    // 表单重置
    reset() {
      this.form = {
        id: undefined,
        name: undefined,
        delFlag: undefined,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        tenantId: undefined,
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
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal
        .confirm("是否确认删除该数据项？")
        .then(() => {
          this.loading = true;
          return delAnn(ids);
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
  },
};
</script>
