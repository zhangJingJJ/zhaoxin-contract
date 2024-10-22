<template>
  <el-dialog
    title=""
    :visible.sync="dialogVisible"
    :width="width"
    append-to-body
    destroy-on-close
    class="Jdialog Jdialog_center"
  >
    <div slot="title" class="task-header">
      <div>
        <div>
          <span class="task-title">合同相关信息</span>
        </div>
      </div>
      <div style="padding-right: 35px">
        <el-button
          type="primary"
          size="mini"
          icon="el-icon-check"
          @click="createContact"
        >创建合同</el-button>
      </div>
    </div>
    <el-row style="margin-top: 20px" :gutter="30">
      <el-col :span="8">
        <el-form
          :model="form"
          :rules="rules"
          label-position="left"
          label-width="80px"
          style="margin: 0 38px"
        >
          <el-form-item label="合同名称" prop="contactName">
            <el-input
              v-model="form.contactName"
              placeholder="请输入合同名称"
              maxlength="40"
              show-word-limit
            />
          </el-form-item>
          <el-form-item label="合同类型" prop="contractTypeArray">
            <el-cascader
              v-model="form.contractTypeArray"
              style="width: 100%"
              :options="contractType"
              clearable
            />
          </el-form-item>
          <el-form-item label="关联合同" prop="contactConnect">
            <el-input
              v-model="form.contactConnect"
              placeholder="可输入合同名称进行模糊搜索"
              maxlength="40"
              show-word-limit
            />
          </el-form-item>
          <el-form-item label="文件上传" prop="uploadFile">
            <FileUploadContract
              v-model="form.uploadFile"
              upload-module="task"
              :limit="1"
              :file-size="70"
              :file-type="fileType"
              style="width: 100%"
              @input="fileUploadSuccess($event)"
            />
          </el-form-item>
        </el-form>
      </el-col>
      <el-col :span="16">
        <el-tabs v-model="activeName" @tab-click="handleClick">
          <el-tab-pane-ext label="模板库" name="first">
            <template #content>
              <el-row :gutter="12">
                <el-col
                  v-for="(temp, index) in templateList"
                  :key="index"
                  :span="8"
                  style="margin-bottom: 12px"
                >
                  <el-card shadow="hover" :body-style="{ padding: '0px' }">
                    <div class="template-number">{{ temp.templateNumber }}</div>
                    <div class="template-title">{{ temp.templateTitle }}</div>
                    <div class="template-info">
                      <span>模板文件数：{{ temp.fileNum }}</span>
                      <el-link
                        :underline="false"
                        type="primary"
                      ><i class="el-icon-view" /> 预览模板</el-link>
                    </div>
                    <div class="template-info bg">
                      <span>创建人：{{ temp.createUser }}</span>
                      <span
                        class="template-time"
                      >发布时间：{{ temp.timestamp }}</span>
                    </div>
                  </el-card>
                </el-col>
              </el-row>
              <div style="text-align: right">
                <el-pagination small layout="prev, pager, next" :total="50" />
              </div>
            </template>
          </el-tab-pane-ext>
          <el-tab-pane-ext label="常用模板" name="second">
            <template #content>
              <el-row :gutter="12">
                <el-col
                  v-for="(temp, index) in templateList"
                  :key="index"
                  :span="8"
                  style="margin-bottom: 12px"
                >
                  <el-card shadow="hover" :body-style="{ padding: '0px' }">
                    <div class="template-number">{{ temp.templateNumber }}</div>
                    <div class="template-title">{{ temp.templateTitle }}</div>
                    <div class="template-info">
                      <span>模板文件数：{{ temp.fileNum }}</span>
                      <el-link
                        :underline="false"
                        type="primary"
                      ><i class="el-icon-view" /> 预览模板</el-link>
                    </div>
                    <div class="template-info bg">
                      <span>创建人：{{ temp.createUser }}</span>
                      <span
                        class="template-time"
                      >发布时间：{{ temp.timestamp }}</span>
                    </div>
                  </el-card>
                </el-col>
              </el-row>
              <div style="text-align: right">
                <el-pagination small layout="prev, pager, next" :total="50" />
              </div>
            </template>
          </el-tab-pane-ext>
        </el-tabs>
      </el-col>
    </el-row>

    <div slot="footer" class="dialog-footer">
      <!-- <el-button type="primary" @click="handleSubmit">确 定</el-button>
      <el-button @click="dialogVisible = false">取 消</el-button> -->
    </div>
  </el-dialog>
</template>

<script>
export default {
  props: {
    width: {
      type: String,
      default: '1300px'
    }
  },
  data() {
    return {
      // 加载状态
      loading: false,
      // 遮罩层
      dialogVisible: false,
      // 文件类型：jpg,jpeg,png,pdf
      fileType: ['jpg', 'jpeg', 'png', 'pdf'],
      // 总条数
      total: 0,
      // 合同类型
      contractType: [],
      // 活动tab key
      activeName: 'first',
      // 模板列表
      templateList: [],
      // 表单参数
      form: {},
      rules: {
        contactName: [
          { required: true, message: '合同名称不能为空', trigger: 'blur' }
        ],
        contractTypeArray: [
          { required: true, message: '合同类型不能为空', trigger: 'blur' }
        ],
        uploadFile: {
          required: true,
          message: '文件不能为空',
          trigger: 'blur'
        }
      }
    }
  },
  methods: {
    show(row) {
      this.dialogVisible = true
      this.form = {
        contactName: '',
        contractTypeArray: [],
        contactConnect: '',
        uploadFile: []
      }
      this.getList()
    },
    /** 查询合同模板列表 */
    getList() {
      this.loading = true
      this.templateList = [
        {
          templateNumber: '1321321',
          createUser: '魏继浩',
          timestamp: '2018-04-12',
          templateTitle: '模板1',
          fileNum: 1,
          fileUrl: ''
        },
        {
          templateNumber: '1321321',
          createUser: '魏继浩',
          timestamp: '2018-04-12',
          templateTitle: '模板2',
          fileNum: 1,
          fileUrl: ''
        },
        {
          templateNumber: '1321321',
          createUser: '魏继浩',
          timestamp: '2018-04-12',
          templateTitle: '模板3',
          fileNum: 1,
          fileUrl: ''
        },
        {
          templateNumber: '1321321',
          createUser: '魏继浩',
          timestamp: '2018-04-12',
          templateTitle: '模板4',
          fileNum: 1,
          fileUrl: ''
        }
      ]
      this.total = 3
      this.loading = false
    },
    handleClick(tab, event) {
      // this.activeName = tab;
      // console.log(tab, event);
    },

    downloadFile(fileId, fileName) {
      var url = '/conf/file' + '/download/' + fileId
      this.download(url, {}, fileName)
    },
    handleSubmit() {},
    createContact() {},
    fileUploadSuccess(list) {}
  }
}
</script>
<style lang="scss" scoped>
::v-deep .custom-label {
  font-size: 14px !important;
  color: #909399 !important;
}

::v-deep .custom-content {
  font-size: 16px !important;
  color: #303133 !important;
  font-weight: bold !important;
}

::v-deep .el-input-group__append,
.el-input-group__prepend {
  background-color: #1890ff;
  color: #fff;
}

.task-header {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.task-title {
  display: inline-block;
  margin-right: 15px;
  font-size: 20px;
  font-weight: bold;
}

.template-number {
  padding: 10px;
  color: #909399;
}

.template-title {
  padding: 10px;
  font-size: 16px;
  line-height: 1.5;
}

.template-info {
  padding: 10px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  font-size: 12px;

  &.bg {
    background: #ebeef5;
  }

  .template-time {
    color: #909399;
  }
}
</style>
