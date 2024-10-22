<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form size="small" @submit.native.prevent>
          <el-col :span="6">
            <el-form-item label="关键词">
              <el-input
                v-model="keyword"
                placeholder="请输入关键词查询"
                clearable
                @keyup.enter.native="search()"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item>
              <el-button
                size="small"
                type="primary"
                icon="el-icon-search"
                @click="search()"
              >
                查询</el-button>
              <el-button
                size="small"
                icon="el-icon-refresh-right"
                @click="reset()"
              >重置
              </el-button>
            </el-form-item>
          </el-col>
        </el-form>
        <div class="Jcommon-search-box-right">
          <!-- <el-button @click="addFolder()" size="small">新建文件夹</el-button> -->
          <el-button size="small" @click="delAll()">清空文件</el-button>
          <el-button
            type="primary"
            size="small"
            icon="el-icon-upload2"
            @click="uploadFile()"
          >上传文件
          </el-button>
        </div>
      </el-row>
      <div class="Jcommon-layout-main Jflex-main">
        <div class="Jcommon-head">
          <el-breadcrumb>
            <el-breadcrumb-item v-if="levelList.length > 1">
              <a
                @click="
                  jump(levelList[levelList.length - 2], levelList.length - 2)
                "
              >返回上一级</a>
            </el-breadcrumb-item>
            <el-breadcrumb-item v-for="(item, i) in levelList" :key="i">
              <span v-if="i + 1 >= levelList.length">{{ item.fullName }}</span>
              <a v-else @click="jump(item, i)">{{ item.fullName }}</a>
            </el-breadcrumb-item>
          </el-breadcrumb>

        </div>
        <el-alert
          style="margin-bottom: 10px"
          title="完成合同导入后可以点击“清空文件”，方便后续继续操作"
          type="success"
        />
        <JTable
          v-loading="listLoading"
          :data="list"
          empty-text="该文件夹为空"
          size="mini"
        >
          <el-table-column prop="fullName" label="文件名">
            <template slot-scope="scope">
              <span v-if="scope.row.type">
                <i
                  :class="
                    'icon-ym ' +
                      toFileExt(scope.row.fileExtension) +
                      ' i-default'
                  "
                />
                {{ scope.row.fullName }}
              </span>
              <span
                v-else
                class="cursor-pointer"
                @click="openFolder(scope.row)"
              >
                <i class="icon-ym icon-ym-extend-folder text-warning" />
                {{ scope.row.fullName }}
              </span>
            </template>
          </el-table-column>

          <el-table-column prop="fileSize" label="大小" width="90">
            <template slot-scope="scope">{{
              toFileSize(scope.row.fileSize)
            }}</template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建日期" width="140" />
          <el-table-column label="操作" fixed="right" width="100" align="reght">
            <template slot-scope="scope">
              <el-button
                size="mini"
                type="text"
                :disabled="!scope.row.type"
                @click="handleDownload(scope.row)"
              >下载</el-button>

              <el-button
                size="mini"
                type="text"
                @click.native="handleDel(scope.$index, scope.row.id)"
              >删除</el-button>
              <!-- <el-button
                size="mini"
                type="text"
                @click.native="getFolder(scope.row.id)"
                >重命名
              </el-button>
              <el-button
                size="mini"
                type="text"
                @click.native="moveTo(scope.row.id, scope.row.parentId)"
              >
                移动到
              </el-button> -->
            </template>
          </el-table-column>
        </JTable>
      </div>

      <folderTree
        v-if="folderTreeVisible"
        ref="folderTree"
        @refresh="initData"
      />
      <fileUploader
        ref="fileUploader"
        :parent-id="parentId"
        @fileSuccess="fileSuccess"
      />
    </div>
  </div>
</template>

<script>
import {
  AllList,
  Create,
  Delete,
  Download,
  DocumentInfo,
  Update,
  DeleteAll
} from '@/api/conf/document'
import folderTree from './FolderTree'
import FileUploader from './fileUploader'

export default {
  name: 'ExtendDocument',
  components: { folderTree, FileUploader },
  data() {
    return {
      folderTreeVisible: false,
      detailVisible: false,
      activeTab: 'allPanel',
      keyword: '',
      parentId: '0',
      listLoading: true,
      list: [],
      levelList: [
        {
          id: '0',
          fullName: '全部文档'
        }
      ],
      activeFile: {
        fileId: '',
        name: '',
        url: '',
        fileVersionId: ''
      }
    }
  },
  watch: {
    activeTab(val) {
      if (val === 'allPanel') {
        this.levelList = [
          {
            id: '0',
            fullName: '全部文档'
          }
        ]
        this.parentId = '0'
      }
      this.reset()
    }
  },
  created() {
    this.initData()
  },
  methods: {
    reset() {
      this.list = []
      this.keyword = ''
      this.initData()
    },
    initData() {
      this.listLoading = true
      let data = { keyword: this.keyword }
      if (this.activeTab === 'allPanel') {
        data = { ...data, parentId: this.parentId }
        AllList(data).then((res) => {
          this.list = res.data
          this.listLoading = false
        })
      }
    },
    search() {
      this.initData()
    },
    // 下载文档
    handleDownload(row) {
      this.download(
        '/conf/document/Download/' + row.id,
        {},
        row.fullName
      )
    },
    handleDel(index, id) {
      this.$confirm('您确定删除文件吗, 是否继续?', '提示', {
        type: 'warning'
      })
        .then(() => {
          Delete(id).then((res) => {
            this.list.splice(index, 1)
            this.$message({
              type: 'success',
              message: res.msg
            })
          })
        })
        .catch(() => {})
    },
    delAll() {
      this.$confirm('您确定清空文件吗, 是否继续?', '提示', {
        type: 'warning'
      })
        .then(() => {
          DeleteAll().then((res) => {
            this.$message({
              type: 'success',
              message: res.msg
            })
            this.search()
          })
        })
        .catch(() => {})
    },
    moveTo(id, parentId) {
      this.folderTreeVisible = true
      this.$nextTick(() => {
        this.$refs.folderTree.init(id, parentId)
      })
    },
    getFolder(id) {
      DocumentInfo(id).then((res) => {
        this.addFolder(res.data)
      })
    },
    // 新建文件夹
    addFolder(info) {
      let inputValue = ''
      if (info) {
        inputValue = info.fullName
      }
      const title = info
        ? info.type
          ? '重命名文件'
          : '重命名文件夹'
        : '新建文件夹'
      this.$prompt('', title, {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        inputPlaceholder: '输入名称',
        inputErrorMessage: '请正确输入文件夹名称',
        inputValue: inputValue,
        // inputPattern: /^[\u4e00-\u9fa5_a-zA-Z0-9]+$/,
        closeOnClickModal: false
      })
        .then(({ value }) => {
          const data = {
            type: info && info.type ? info.type : '0',
            parentId: this.parentId,
            fullName: value
          }
          if (info && info.id) {
            Object.assign(data, { id: info.id })
            Update(data).then((res) => {
              this.$message({
                type: 'success',
                message: res.msg
              })
              this.initData()
            })
          } else {
            Create(data).then((res) => {
              this.$message({
                type: 'success',
                message: res.msg
              })
              this.initData()
            })
          }
        })
        .catch(() => {})
    },
    uploadFile() {
      this.$refs.fileUploader && this.$refs.fileUploader.openUploader()
    },
    fileSuccess() {
      this.reset()
    },

    // 打开文件夹
    openFolder(item) {
      this.parentId = item.id
      this.levelList.push(item)
      this.reset()
    },
    jump(item, i) {
      this.parentId = item.id
      this.reset()
      this.levelList = this.levelList.slice(0, i + 1)
    },
    toFileExt(ext) {
      if (ext) ext = ext.replace('.', '')
      if (ext == 'doc' || ext == 'docx') {
        return 'icon-ym-file-word'
      }
      if (ext == 'xls' || ext == 'xlsx') {
        return 'icon-ym-file-excel'
      }
      if (ext == 'ppt' || ext == 'pptx') {
        return 'icon-ym-file-ppt'
      }
      if (ext == 'rar' || ext == 'zip') {
        return 'icon-ym-file-zip'
      }
      if (ext == 'txt' || ext == 'log') {
        return 'icon-ym-file-text'
      }
      if (ext == 'html' || ext == 'cs' || ext == 'xml') {
        return 'icon-ym-file-code'
      }
      if (
        ext == 'gif' ||
        ext == 'jpg' ||
        ext == 'jpeg' ||
        ext == 'bmp' ||
        ext == 'png'
      ) {
        return 'icon-ym-file-image1'
      }
      if (ext == 'pdf') {
        return 'icon-ym-file-pdf'
      }
      if (ext == 'mp3') {
        return 'icon-ym-file-audio'
      }
      if (ext == 'mp4') {
        return 'icon-ym-file-movie'
      }
      return 'icon-ym-file-blank'
    },
    toFileSize(size) {
      if (size == null || size == '') {
        return ''
      }
      if (size < 1024.00) { return this.toDecimal(size) + ' 字节' } else if (size >= 1024.00 && size < 1048576) { return this.toDecimal(size / 1024.00) + ' KB' } else if (size >= 1048576 && size < 1073741824) { return this.toDecimal(size / 1024.00 / 1024.00) + ' MB' } else if (size >= 1073741824) { return this.toDecimal(size / 1024.00 / 1024.00 / 1024.00) + ' GB' }
    },
    toDecimal(num) {
      if (num == null) {
        num = '0'
      }
      num = num.toString().replace(/\$|\,/g, '')
      if (isNaN(num)) { num = '0' }
      var sign = (num == (num = Math.abs(num)))
      num = Math.floor(num * 100 + 0.50000000001)
      var cents = num % 100
      num = Math.floor(num / 100).toString()
      if (cents < 10) { cents = '0' + cents }
      for (var i = 0; i < Math.floor((num.length - (1 + i)) / 3); i++) {
        num = num.substring(0, num.length - (4 * i + 3)) + '' +
        num.substring(num.length - (4 * i + 3))
      }
      return (((sign) ? '' : '-') + num + '.' + cents)
    }
  }
}
</script>
<style lang="scss" scoped>
.Document-container {
  position: relative;
  .Jcommon-search-box {
    margin-bottom: 0;
    padding-left: 0;
  }
  .Jcommon-head {
    padding: 14px 0 10px;
  }
  >>> .el-tabs__item {
    text-align: left !important;
    width: 160px;
    .icon-ym {
      font-size: 14px;
      margin-right: 8px;
    }
  }
  >>> .el-tabs__content {
    height: 100%;
    .el-tab-pane {
      height: 100%;
      overflow: hidden;
    }
  }
  .main {
    height: 100%;
    .icon-ym {
      font-size: 14px;
    }
    .cursor-pointer {
      cursor: pointer;
    }
  }
}
</style>
