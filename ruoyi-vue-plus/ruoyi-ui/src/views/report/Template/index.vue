<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form
          ref="queryForm"
          :model="queryParams"
          size="small"
          :inline="true"
          label-width="68px"
        >
          <!--          <el-col :span="6">-->
          <!--            <el-form-item label="合同名" prop="contractName">-->
          <!--              <el-input-->
          <!--                v-model="queryParams.contractName"-->
          <!--                placeholder="请输入合同名"-->
          <!--                maxlength="40"-->
          <!--              />-->
          <!--            </el-form-item>-->
          <!--          </el-col>-->
          <!--          <el-col :span="6">-->
          <!--            <el-form-item label="创建时间" prop="createTimeRange">-->
          <!--              <el-date-picker-->
          <!--                v-model="queryParams.createTimeRange"-->
          <!--                type="daterange"-->
          <!--                range-separator="至"-->
          <!--                start-placeholder="开始日期"-->
          <!--                end-placeholder="结束日期"-->
          <!--                value-format="timestamp"-->
          <!--                :default-time="['00:00:00', '23:59:59']"-->
          <!--              >-->
          <!--              </el-date-picker>-->
          <!--            </el-form-item>-->
          <!--          </el-col>-->
          <el-col :span="6">
            <el-form-item label="合同类型" prop="contractTypeArray">
              <el-cascader
                v-model="queryParams.contractTypeArray"
                :options="contractTypeOptions"
                :props="{
                  children: 'children',
                  value: 'id',
                  label: 'name',
                  checkStrictly: false,
                }"
                placeholder="请选择合同类型"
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
        <div v-for="(item,index) in arrList" :key="index" class="report-tpl-list">
          <div class="serial">{{ index+1 }}</div>
          <div style="flex: 1;margin-left: 10px;">

            <span class="title">{{ item.name }}</span>
            <el-progress
              define-back-color="#eee"
              :text-inside="true"
              :stroke-width="16"
              :percentage="item.value"
              :format="format"
            />
          </div>
        </div>
        <!--          warning-->
        <!--          exception-->
      </div>
    </div>
  </div>
</template>
<script>
import { getContractType } from '@/api/conf/contractType'
import { getTemplateList } from '@/api/report'
export default {
  name: 'ReportTemplate',
  data() {
    return {
      // 合同类型
      contractTypeOptions: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        contractType: undefined
      },
      arrList: [],
      status: {
        1: 'warning',
        2: 'exception',
        3: 'success'
      }
    }
  },
  mounted() {
    this.getContractType()
    this.getList()
  },
  methods: {
    /** 查询合同类型 */
    getContractType() {
      getContractType().then((response) => {
        this.contractTypeOptions = response.data
      })
    },
    // 表单重置
    resetCoordinationForm() {
      this.coordinationForm = {
        initRemark: '',
        contractCollaboratorsArray: []
      }
      this.resetForm('coordinationForm')
    },
    refresh() {
      this.showApplyForm = false
      this.handleQuery()
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.queryParams.contractType = JSON.stringify(
        this.queryParams.contractTypeArray
      )
      this.getList()
    },
    async getList() {
      const res = await getTemplateList({ contractType: this.queryParams.contractType })
      //console.log(111, res)
      this.arrList = res.rows.map(item => {
        item.value = Number(item.value)
        return item
      })
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm('queryForm')
      this.queryParams.contractType = undefined
      this.queryParams.contractTypeArray = undefined
      this.handleQuery()
    },
    format(percentage) {
      return `${percentage}次`
    }
  }
}
</script>
<style lang="scss" scoped>
::v-deep {
  .el-progress-bar__outer {
  }

  .el-progress-bar__inner, .el-progress-bar__outer {
    border-radius: 0;
  }
}

.report-tpl-list {
  display: flex;
  align-items: center;
  padding: 10px;
  .title{
    color: #999;
    font-size: 14px;
  }
  .serial {
    border-radius: 100px;
    background: #0a84ff;
    height: 38px;
    width: 38px;
    display: flex;
    justify-content: center;
    align-items: center;
    color: #FFFFFF;
    overflow: hidden;
  }
}
.report-tpl-list:nth-child(1){
  .serial {
    background: #67c23a;

  }
  ::v-deep{
    .el-progress-bar__inner{
      background:#67c23a;
    }
  }
}
.report-tpl-list:nth-child(2){
  .serial {
    background: #e6a23c ;

  }
  ::v-deep{
    .el-progress-bar__inner{
      background:#e6a23c;
    }
  }
}
.report-tpl-list:nth-child(3){
  .serial {
    background: #f56c6c;

  }
  ::v-deep{
    .el-progress-bar__inner{
      background:#f56c6c;
    }
  }
}
</style>
