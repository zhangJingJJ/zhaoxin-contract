<template>
  <transition name="el-zoom-in-center">
    <div class="Jpreview-main flow-form-main nohead">
      <div class="btns">
        <el-button @click="goBack()">返 回</el-button>
      </div>
      <el-tabs v-model="activeTab" class="Jel_tabs" style="padding: 0 10px">
        <el-tab-pane label="变更单信息">
          <changeView ref="changeView" />
        </el-tab-pane>
        <el-tab-pane-ext
          label="用印记录"
          name="sealLog"
          :disabled="sealList.length == 0"
        >
          <template #content>
            <el-collapse v-model="activeSeal">
              <el-collapse-item
                v-for="(item, index) of sealList"
                :key="index"
                title=""
                :name="index"
              >
                <template slot="title">
                  <el-col :span="21">
                    <span>申请时间:{{
                      parseTime(item.createTime, "{y}-{m}-{d} {h}:{i}:{s}")
                    }}</span>
                  </el-col>
                  <el-col :span="3">
                    <el-tag
                      v-if="item.sealSignStatus == '1'"
                    ><i class="el-icon-s-claim" />待签署</el-tag>
                    <el-tag
                      v-if="item.sealSignStatus == '2'"
                      type="success"
                    ><i class="el-icon-circle-check" />已签署</el-tag>
                    <el-tag
                      v-if="item.sealSignStatus == '3'"
                      type="danger"
                    ><i class="el-icon-circle-close" />已拒绝</el-tag>
                  </el-col>
                </template>
                <el-table
                  :data="item.sealDetailList"
                  border
                  style="width: 100%"
                >
                  <el-table-column
                    label="我方主体"
                    align="center"
                    prop="signingSubjectName"
                    width="200px"
                  />
                  <el-table-column label="印章信息">
                    <template slot-scope="scope">
                      <el-table border :data="scope.row.sealList">
                        <el-table-column
                          label="印章类型"
                          align="center"
                          prop="sealType"
                          width="100px"
                        >
                          <template slot-scope="scope">
                            <dict-tag
                              :options="dict.type.SEAL_TYPE"
                              :value="scope.row.sealType"
                            />
                          </template>
                        </el-table-column>
                        <!-- <el-table-column
                          label="印章名称"
                          align="center"
                          prop="sealName"
                        /> -->
                        <el-table-column
                          label="盖章部门"
                          align="center"
                          prop="custodyDepartmentName"
                        />
                        <el-table-column
                          label="盖章人"
                          align="center"
                          prop="stampedByName"
                        />
                        <el-table-column
                          label="签署状态"
                          align="center"
                          prop="sealSignStatus"
                          width="100px"
                        >
                          <template slot-scope="scope">
                            <dict-tag
                              :options="dict.type.CONTRACT_SEAL_STATUS"
                              :value="scope.row.sealSignStatus"
                            />
                          </template>
                        </el-table-column>
                        <el-table-column
                          label="用印登记时间"
                          align="center"
                          prop="sealUseTime"
                          width="180"
                        >
                          <template slot-scope="scope">
                            <span>{{
                              parseTime(
                                scope.row.sealUseTime,
                                "{y}-{m}-{d} {h}:{i}:{s}"
                              )
                            }}</span>
                          </template>
                        </el-table-column>
                      </el-table>
                    </template>
                  </el-table-column>
                </el-table>
              </el-collapse-item>
            </el-collapse>
          </template>
        </el-tab-pane-ext>
      </el-tabs>
    </div>
  </transition>
</template>
<script>
import {
  getContractInfo,
  getChangeForm
} from '@/api/contract/changeForm'
import { mapGetters } from 'vuex'
import changeView from './view'
export default {
  components: { changeView },
  dicts: [
    'CONTRACT_SEAL_STATUS', 'SEAL_TYPE'
  ],
  data() {
    return {
      activeTab: 0,
      activeName: 'form',
      pageLoading: false,
      activeSeal: [0],
      sealList: [],
      contractInfo: {
        auditForm: {}
      },
      // 履约类型树选项
      contractType: [],
      instanceId: undefined,
      // 表单参数
      form: {
        contractId: undefined,
        contractTypeId: undefined,
        currency: 'CNY',
        applyUserId: undefined,
        applyDept: undefined,
        applyUserName: undefined,
        applyDeptName: undefined,
        amount: undefined,
        stampTypeArray: [],
        selectedTask: [],
        stampFlag: '0',
        stopTaskFlag: '0',
        changeType: '1'
      }

    }
  },
  computed: {
    ...mapGetters(['userInfo'])
  },
  mounted() {
  },
  methods: {
    init(contractId, changeId) {
      this.pageLoading = true
      this.form.contractId = contractId
      this.form.stampFlag = '0'
      this.form.stopTaskFlag = '0'
      this.form.changeType = '1'
      getContractInfo(contractId).then((response) => {
        response.data.fileGroupJson = JSON.parse(response.data.fileGroup)
        response.data.contractTypeArray = JSON.parse(
          response.data.contractType
        )
        this.contractInfo = response.data
        this.form.contractTypeId = this.contractInfo.form.id
        this.form.inouttype = this.contractInfo.inouttype
        this.pageLoading = false
        this.$refs.changeView.setContractInfo(this.contractInfo)
      })

      getChangeForm(changeId).then((response) => {
        this.form.amount = response.data.amount
        this.form.currency = response.data.currency
        this.form.endTime = response.data.endTime
        this.form.changeReason = response.data.changeReason
        this.form.changeCode = response.data.changeCode
        this.form.changeType = response.data.changeType
        this.form.uploadFileArray = JSON.parse(response.data.uploadFile)
        this.form.stampTypeArray = JSON.parse(response.data.stampType)
        this.form.stampFlag = response.data.stampFlag
        this.form.changeStatus = response.data.changeStatus
        this.form.applyUserName = response.data.applyUserName
        this.form.applyDeptName = response.data.applyDeptName
        this.instanceId = response.data.instanceId
        this.sealList = response.data.sealDetail
        this.form.tax = response.data.tax
        this.form.taxAmount = response.data.taxAmount
        this.form.invoiceType = response.data.invoiceType
        this.form.excludeTaxAmount = response.data.excludeTaxAmount
        this.$refs.changeView.initForm(this.form, this.instanceId, response.data.form, response.data.extData, false)
      })
    },
    goBack() {
      this.$emit('close')
    },
    getTaskStatus(status) {
      if (status == '0') {
        return '预创建'
      } else if (status == '1') {
        return '未完成'
      } else if (status == '2') {
        return '已完成'
      } else if (status == '3') {
        return '已关闭'
      } else if (status == '4') {
        return '已挂起'
      }
    }
  }
}
</script>
