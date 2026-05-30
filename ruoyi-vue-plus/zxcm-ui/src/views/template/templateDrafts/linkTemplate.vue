<template>
  <div class="upload-file">
    <el-button type="text" @click="showDiglog">+请选择关联模板</el-button>
    <!-- 文件列表 -->
    <transition-group
      class="upload-file-list el-upload-list el-upload-list--text"
      tag="ul"
    >
      <li
        v-for="(temp, index) in selectTemplates"
        :key="temp.id"
        class="el-upload-list__item ele-upload-list__item-content"
      >
        <span class="el-icon-document"> {{ temp.templateName }} </span>
        <div class="ele-upload-list__item-content-action">
          <el-link
            :underline="false"
            size="min"
            type="danger"
            @click="handleDelete(index)"
          >删除</el-link>
        </div>
      </li>
    </transition-group>

    <el-dialog
      :title="title"
      :visible.sync="open"
      width="1000px"
      append-to-body
      :close-on-click-modal="false"
      class="Jdialog Jdialog_center"
    >
      <div class="Jcommon-layout-center">
        <el-row class="Jcommon-search-box" :gutter="16">
          <el-form
            ref="queryForm"
            :model="queryParams"
            size="small"
            :inline="true"
            label-width="68px"
          >
            <el-col :span="6">
              <el-form-item label="模板名称" prop="templateName">
                <el-input
                  v-model="queryParams.templateName"
                  placeholder="请输入模板名称"
                  clearable
                  @keyup.enter.native="handleQuery"
                />
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item
                label="适用合同类型"
                prop="contractTypeArray"
                label-width="160"
              >
                <el-cascader
                  v-model="queryParams.contractTypeArray"
                  :options="contractTypeDropDownData"
                  :props="{
                    children: 'children',
                    label: 'name',
                    value: 'id',
                    checkStrictly: false,
                  }"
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
                >搜索</el-button>
                <el-button
                  icon="el-icon-refresh"
                  size="mini"
                  @click="resetQuery"
                >重置</el-button>
              </el-form-item>
            </el-col>
          </el-form>
        </el-row>
        <div class="Jcommon-layout-main Jflex-main">
          <JTable
            ref="dataTable"
            v-loading="loading"
            :has-c="true"
            :has-no="true"
            :data="templateDraftsList"
            @selection-change="handleSelectionChange"
          >
            <el-table-column
              label="模板名称"
              align="center"
              prop="templateName"
            />
            <el-table-column label="适用合同类型" align="center">
              <template slot-scope="scope">
                {{ parseType(scope.row.contractType) }}
              </template>
            </el-table-column>
            <!-- <el-table-column
              label="操作"
              align="center"
              class-name="small-padding fixed-width"
            >
              <template slot-scope="scope">
                <el-button size="mini" type="text">查看 </el-button>
              </template>
            </el-table-column> -->
          </JTable>
        </div>
      </div>
      <div slot="footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listAllTemplateDrafts } from '@/api/template/templateDrafts'
import { getContractType } from '@/api/conf/contractType'

export default {
  name: 'LinkTemplate',
  props: {
    value: {
      type: Array,
      default: () => []
      // required: true,
    }
  },
  data() {
    return {
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 选中数组
      selectTemplates: [],
      tempSelectedTemplates: [],
      templateDraftsList: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 查询参数
      queryParams: {
        templateName: undefined,
        templateCode: undefined,
        contractType: undefined,
        contractTypeArray: []
      },
      // 合同类型下拉框数据
      contractTypeDropDownData: []
    }
  },
  watch: {
    value: {
      handler: function(val) {
        if (val) {
          this.selectTemplates = val
        } else {
          this.selectTemplates = []
          return []
        }
      },
      deep: true,
      immediate: true
    }
  },
  created() {
    this.getList()
    this.getContractTypeDropDownData()
  },
  methods: {
    showDiglog() {
      this.open = true
      this.title = '选择关联模板'

      this.$nextTick(() => {
        this.$refs.dataTable.$refs.JTable.clearSelection()
        this.selectTemplates.forEach((row) => {
          this.templateDraftsList.forEach((draft) => {
            if (row.id == draft.id) {
              this.$refs.dataTable.$refs.JTable.toggleRowSelection(draft, true)
            }
          })
        })
      })

      // this.$refs.dataTable.$refs.JTable.to
      // 回显
      // if(this.value != null && this.value.length>0){
      //   let checkIdArr = this.value.map(item=>{
      //     return item.id;
      //   });
      //   if(this.templateDraftsList !=null && this.templateDraftsList.length>0){
      //     this.templateDraftsList.forEach(item=>{
      //       //if(checkIdArr.concat(item.id)){
      //         this.$refs.dataTable.toggleRowSelection(item,true);
      //       //}
      //     })
      //   }
      // }
    },
    parseChildren(type, data) {
      for (var i = 0; i < data.length; i++) {
        if (data[i].id == type) {
          return data[i].name
        }

        if (data.children) {
          var result = this.parseChildren(type, data.children)
          if (result != '') {
            return result
          }
        }
      }
      return ''
    },
    parseType(type) {
      for (var i = 0; i < this.contractTypeDropDownData.length; i++) {
        if (this.contractTypeDropDownData[i].id == type) {
          return this.contractTypeDropDownData[i].name
        }

        if (this.contractTypeDropDownData[i].children) {
          var result = this.parseChildren(
            type,
            this.contractTypeDropDownData[i].children
          )
          if (result != '') {
            return result
          }
        }
      }
      return ''
    },
    // 删除关联合同
    handleDelete(index) {
      this.selectTemplates.splice(index, 1)
      this.$emit('input', this.selectTemplates)
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm('queryForm')
      this.queryParams.contractType = undefined
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.tempSelectedTemplates = []
      selection.forEach((item) => {
        const obj = {}
        obj.id = item.id
        obj.templateName = item.templateName
        this.tempSelectedTemplates.push(obj)
      })
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 查询草稿箱列表 */
    getList() {
      this.loading = true
      if (
        this.queryParams.contractTypeArray != null &&
        this.queryParams.contractTypeArray.length > 0
      ) {
        this.queryParams.contractType =
          this.queryParams.contractTypeArray[
            this.queryParams.contractTypeArray.length - 1
          ]
      }
      listAllTemplateDrafts(this.queryParams).then((response) => {
        this.templateDraftsList = response.data
        this.loading = false
      })
    },
    // 合同类型下拉框
    async getContractTypeDropDownData() {
      await getContractType().then((response) => {
        this.contractTypeDropDownData = response.data
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
    },
    /** 提交按钮 */
    submitForm() {
      this.selectTemplates = this.tempSelectedTemplates
      this.$emit('input', this.selectTemplates)
      this.open = false
    }
  }
}
</script>

<style scoped lang="scss">
.upload-file-uploader {
  margin-bottom: 5px;
}
.upload-file-list .el-upload-list__item {
  border: 1px solid #e4e7ed;
  line-height: 2;
  margin-bottom: 10px;
  position: relative;
}
.upload-file-list .ele-upload-list__item-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  color: inherit;
}
.ele-upload-list__item-content-action .el-link {
  margin-right: 10px;
}
</style>
