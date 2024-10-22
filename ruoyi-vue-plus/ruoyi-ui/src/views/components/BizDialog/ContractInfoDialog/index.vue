<template>
  <div>
    <el-drawer
      v-if="loaded"
      v-loading="loading"
      title=""
      class="custom-drawer"
      :visible.sync="drawerVisible"
      :size="width"
      append-to-body
      destroy-on-close
    >
      <div slot="title" class="task-header">
        <div>
          <div>
            <span
              class="task-title"
            >{{ contractDetail.draft.contractName }}
            <el-tag
                type="warn"
                style="margin-left: 20px"
              >{{contractDetail.statusShow}}</el-tag>
              <el-tag
                v-if="contractDetail.draft.contractStock == '1'"
                style="margin-left: 20px"
              >存量合同</el-tag>
            </span>
          </div>
        </div>
        <div style="padding-right: 35px">
          <div class="task-title-right">{{ contractDetail.contractType }}</div>
          <div class="task-title-right">
            {{ contractDetail.draft.contractCode }}
          </div>
        </div>
      </div>
      <el-descriptions
        title=""
        direction="vertical"
        :colon="false"
        label-class-name="custom-label"
        content-class-name="custom-content"
      >
        <el-descriptions-item label="我方主体">{{
          contractDetail.form.subjectNames
        }}</el-descriptions-item>
        <el-descriptions-item label="合作方">{{
          contractDetail.form.partnerNames
        }}</el-descriptions-item>
        <el-descriptions-item label="合同负责人">
          {{ contractDetail.draft.contractChargeName }}
        </el-descriptions-item>
      </el-descriptions>
      <el-tabs v-model="activeName" type="border-card" @tab-click="handleClick">
        <el-tab-pane-ext label="合同信息" name="first">
          <span slot="label"><i class="el-icon-document" /> 合同信息</span>
          <template #content>
            <el-descriptions
              title="基础信息"
              direction="vertical"
              :colon="false"
              label-class-name="custom-label"
              content-class-name="custom-content"
            >
              <el-descriptions-item label="我方主体">
                {{ contractDetail.form.subjectNames }}
              </el-descriptions-item>
              <el-descriptions-item label="合作方">
                {{ contractDetail.form.partnerNames }}
              </el-descriptions-item>
              <el-descriptions-item label="关联合同">
                <el-link
                  :underline="false"
                  type="primary"
                  @click="showRelatedContract"
                >{{ contractDetail.form.relatedContractName }}</el-link>
              </el-descriptions-item>
              <el-descriptions-item label="收支类型">
                {{
                  selectDictLabel(
                    dict.type.CONTRACT_IN_OUT_CASH,
                    contractDetail.draft.inouttype
                  )
                }}
              </el-descriptions-item>
              <el-descriptions-item label="合同金额（含税）">
                {{ moneyFormat(contractDetail.draft.amount) }}({{
                  contractDetail.currencyName
                }})
              </el-descriptions-item>
              <el-descriptions-item label="税率">
                {{ moneyFormat(contractDetail.draft.tax) }}%
              </el-descriptions-item>
              <el-descriptions-item label="开票类型">
                <dict-tag
                  :options="dict.type.INVOICE_TYPE"
                  :value="contractDetail.draft.invoiceType"
                />
              </el-descriptions-item>
              <el-descriptions-item label="所属项目">
                {{
                  contractDetail.project
                    ? contractDetail.project.projectName
                    : "无"
                }}
              </el-descriptions-item>
              <el-descriptions-item label="项目编号">
                {{
                  contractDetail.project
                    ? contractDetail.draft.projectCode
                    : "无"
                }}
              </el-descriptions-item>
              <!--
              <el-descriptions-item label="项目经理">
                {{
                  contractDetail.project
                    ? contractDetail.draft.projectManager
                    : "无"
                }}
              </el-descriptions-item> -->
              <el-descriptions-item label="生效时间">
                {{
                  parseTime(contractDetail.draft.effectiveTime, "{y}-{m}-{d}")
                }}
              </el-descriptions-item>
              <el-descriptions-item label="截止时间">
                <span v-if="contractDetail.draft.endTimeType == 'open'">无固定期限</span>
                {{ parseTime(contractDetail.draft.endTime, "{y}-{m}-{d}") }}
              </el-descriptions-item>
              <el-descriptions-item label="合同负责人">
                {{ contractDetail.draft.contractChargeName }}
              </el-descriptions-item>
              <el-descriptions-item label="合同发起人">
                {{ contractDetail.applyUser }}
              </el-descriptions-item>

              <el-descriptions-item label="印章类型">
                {{ contractDetail.stamps }}
              </el-descriptions-item>
              <el-descriptions-item label="合同摘要">
                <el-tooltip
                  :content="contractDetail.form.remarks"
                  placement="top"
                  effect="light"
                >
                  <span class="largeText3">
                    {{ contractDetail.form.remarks }}
                  </span>
                </el-tooltip>
              </el-descriptions-item>
              <!--
              <el-descriptions-item label="是否为公司模板">
                <dict-tag
                  :options="dict.type.sys_yes_no"
                  :value="contractDetail.draft.isTemplate"
                />
              </el-descriptions-item>-->
              <el-descriptions-item label="账期">
                {{ contractDetail.draft.moneyPeriod }}
              </el-descriptions-item>
              <el-descriptions-item v-if="contractDetail.draft.contractStatus == '2'" label="作废原因">
                {{ contractDetail.draft.contractCancelRemark }}
              </el-descriptions-item>
              <el-descriptions-item label="续约状态">
                <dict-tag
                  :options="dict.type.RENEWED_STATUS"
                  :value="contractDetail.draft.renewedStatus"
                />
                <span v-if="!contractDetail.draft.renewedStatus">未设置</span>
              </el-descriptions-item>
              <!-- 
              <el-descriptions-item label="是否自动续签">
                <dict-tag
                  :options="dict.type.sys_yes_no"
                  :value="contractDetail.draft.renewal"
                />
              </el-descriptions-item>
              <el-descriptions-item label="续签条款">
                {{ contractDetail.draft.renewalText }}
              </el-descriptions-item> -->
            </el-descriptions>
            <el-descriptions
              v-show="showExt"
              v-if="contractDetail.draft.contractStock == '0'"
              title="扩展信息"
              direction="vertical"
              :colon="false"
              label-class-name="custom-label"
              content-class-name="custom-content"
            />
            <dynamic-form
              v-show="showExt"
              v-if="contractDetail.draft.contractStock == '0'"
              ref="dynamicForm"
            />

            <el-descriptions
              title="合同文件"
              direction="vertical"
              :colon="false"
              label-class-name="custom-label"
              content-class-name="custom-content"
              :column="2"
            >
              <el-descriptions-item label="正文(需要用印)">
                <div v-for="(item, index) of contractFiles" :key="index">
                  <el-row v-if="item.type == '0'" style="padding-right: 10px">
                    <el-col :span="3">
                      <el-button type="danger" size="mini">F</el-button>
                    </el-col>
                    <el-col :span="21">
                      <el-link
                        :underline="false"
                        type="primary"
                        @click="editDoc(item.uid)"
                      >{{ item.name }}</el-link>
                    </el-col>
                  </el-row>
                </div>
              </el-descriptions-item>
              <el-descriptions-item label="附件(需要用印)">
                <div v-for="(item, index) of contractFiles" :key="index">
                  <el-row
                    v-if="item.type == '1'"
                    style="padding-right: 10px; padding-bottom: 5px"
                  >
                    <el-col :span="3">
                      <el-button type="danger" size="mini">F</el-button>
                    </el-col>
                    <el-col :span="21">
                      <el-link
                        :underline="false"
                        type="primary"
                        @click="editDoc(item.uid)"
                      >{{ item.name }}</el-link>
                    </el-col>
                  </el-row>
                </div>
              </el-descriptions-item>
              <!-- <el-descriptions-item label="附件(无需要用印)">
                <template>
                  <el-row
                    v-for="(item, index) of auditFiles"
                    :key="index"
                    style="padding-right: 10px; padding-bottom: 5px"
                  >
                    <el-col :span="3">
                      <el-button type="danger" size="mini">F</el-button>
                    </el-col>
                    <el-col :span="21">
                      <el-link
                        :underline="false"
                        type="primary"
                        @click="editDoc(item.uid)"
                        >{{ item.name }}</el-link
                      >
                    </el-col>
                  </el-row>
                </template>
              </el-descriptions-item> -->
            </el-descriptions>
            <!-- <el-descriptions
              title="合同任务"
              direction="vertical"
              :colon="false"
              label-class-name="custom-label"
              content-class-name="custom-content"
            >
            </el-descriptions>
            <el-table
              :data="taskData"
              style="width: 100%; margin-bottom: 20px"
              row-key="taskId"
              border
              default-expand-all
              :tree-props="{
                children: 'children',
                hasChildren: 'hasChildren',
              }"
            >
              <el-table-column prop="label" label="名称" width="250">
                <template slot-scope="scope">
                  <i
                    class="el-icon-s-order text-primary"
                    v-if="scope.row.type == 'task'"
                  />{{ scope.row.label }}
                </template>
              </el-table-column>
              <el-table-column
                prop="deadline"
                label="截止时间"
                align="center"
                width="120"
              >
                <template slot-scope="scope">
                  {{ parseTime(scope.row.deadline, "{y}-{m}-{d}") }}
                </template>
              </el-table-column>
              <el-table-column
                label="金额"
                align="right"
                prop="inOutCash"
                width="200"
              >
                <template slot-scope="scope">
                  <span v-if="scope.row.type == 'task'">
                    <el-tag type="success" v-if="scope.row.taskType == 1"
                      >收</el-tag
                    >
                    <el-tag type="danger" v-else-if="scope.row.taskType == 2"
                      >支</el-tag
                    >
                    <el-tag v-else>非收支</el-tag>
                  </span>
                  {{ moneyFormat(scope.row.amount) }}
                </template>
              </el-table-column>
              <el-table-column label="执行状态" align="center" width="200">
                <template slot-scope="scope">
                  <el-tag :type="getTaskStatusColor(scope.row.status)">
                    {{ getTaskStatus(scope.row.status) }}
                  </el-tag>
                </template>
              </el-table-column>
              <el-table-column
                prop="doneTime"
                align="center"
                label="完成时间"
                width="180"
              >
                <template slot-scope="scope">
                  {{ parseTime(scope.row.doneTime) }}
                </template>
              </el-table-column>
            </el-table> -->
            <el-descriptions
              v-if="contractDetail.draft.contractStock == '0'"
              title="审批流转记录"
              direction="vertical"
              :colon="false"
              label-class-name="custom-label"
              content-class-name="custom-content"
            />
            <el-button
              v-if="contractDetail.draft.contractStock == '0'"
              icon="el-icon-printer"
              size="mini"
              type="text"
              @click="handlePrint(form)"
            >打印</el-button>
            <recordList
              v-if="contractDetail.draft.contractStock == '0'"
              :list="historyList"
            />
          </template>
        </el-tab-pane-ext>
        <!--
      <el-tab-pane-ext label="协同记录" name="third" :disabled="contractDetail.coordinationStatus=='0'">
        <span slot="label"><i class="el-icon-share"></i> 协同记录</span>
        <template v-slot:content> </template>
      </el-tab-pane-ext>
      -->
        <el-tab-pane-ext label="审批记录" name="four" :disabled="!auditShow">
          <span
            slot="label"
          ><i class="el-icon-document-checked" /> 审批记录</span>
          <template #content>
            <JTable :data="contractDetail.auditForms" style="width: 100%">
              <el-table-column
                label="审批编号"
                align="center"
                prop="auditCode"
              />
              <el-table-column
                label="状态"
                align="center"
                prop="auditStatus"
                width="80"
              >
                <template slot-scope="scope">
                  <el-tag
                    v-if="scope.row.auditStatus == '1'"
                  ><i class="el-icon-s-claim" />审批中</el-tag>
                  <el-tag
                    v-if="scope.row.auditStatus == '2'"
                    type="success"
                  ><i class="el-icon-circle-check" />通过</el-tag>
                  <el-tag
                    v-if="scope.row.auditStatus == '3'"
                    type="danger"
                  ><i class="el-icon-circle-close" />不通过</el-tag>
                  <el-tag
                    v-if="scope.row.auditStatus == '4'"
                    type="danger"
                  ><i class="el-icon-circle-close" />撤销</el-tag>
                </template>
              </el-table-column>
              <el-table-column
                label="申请时间"
                align="center"
                prop="time"
                width="180"
              >
                <template slot-scope="scope">
                  {{ parseTime(scope.row.createTime) }}
                </template>
              </el-table-column>
              <el-table-column
                label="操作"
                align="center"
                prop="time"
                width="140"
              >
                <template slot-scope="scope">
                  <el-button
                    icon="el-icon-search"
                    size="mini"
                    type="text"
                    @click="showAuditDetail(scope.row)"
                  >查看</el-button>
                  <el-button
                    icon="el-icon-printer"
                    size="mini"
                    type="text"
                    @click="handlePrint(scope.row)"
                  >打印</el-button>
                </template>
              </el-table-column>
            </JTable>
          </template>
        </el-tab-pane-ext>
        <el-tab-pane-ext label="变更记录" name="five" :disabled="!changeShow">
          <span slot="label"><i class="el-icon-refresh" /> 变更记录</span>
          <template #content>
            <JTable :data="contractDetail.changeForms" style="width: 100%">
              <el-table-column
                label="变更单编号"
                align="center"
                prop="changeCode"
              />
              <el-table-column
                label="变更类型"
                align="center"
                prop="taskName"
                width="100"
              >
                <template slot-scope="scope">
                  <dict-tag
                    :options="dict.type.CONTRACT_CHANGE_TYPE"
                    :value="scope.row.changeType"
                  />
                </template>
              </el-table-column>
              <el-table-column
                label="状态"
                align="center"
                prop="changeStatus"
                width="80"
              >
                <template slot-scope="scope">
                  <el-tag
                    v-if="scope.row.changeStatus == '0'"
                    type="info"
                  >拟定中</el-tag>
                  <el-tag
                    v-if="scope.row.changeStatus == '2'"
                    type="warning"
                  >已作废</el-tag>
                  <el-tag v-if="scope.row.changeStatus == '3'">审批中</el-tag>
                  <el-tag v-if="scope.row.changeStatus == '4'">待签署</el-tag>
                  <el-tag v-if="scope.row.changeStatus == '5'">已签署</el-tag>
                  <el-tag
                    v-if="scope.row.changeStatus == '8'"
                    type="success"
                  >已结束</el-tag>
                </template>
              </el-table-column>
              <el-table-column
                label="申请时间"
                align="center"
                prop="time"
                width="150"
              >
                <template slot-scope="scope">
                  {{ parseTime(scope.row.createTime) }}
                </template>
              </el-table-column>
              <el-table-column
                label="操作"
                align="center"
                prop="time"
                width="230"
              >
                <template slot-scope="scope">
                  <el-button
                    icon="el-icon-info"
                    size="mini"
                    type="text"
                    @click="showDetail(scope.row)"
                  >审批记录</el-button>
                  <el-button
                    icon="el-icon-s-check"
                    size="mini"
                    type="text"
                    @click="showSeal(scope.row)"
                  >用印记录</el-button>
                  <el-button
                    icon="el-icon-printer"
                    size="mini"
                    type="text"
                    @click="handleChangePrint(scope.row)"
                  >打印</el-button>
                </template>
              </el-table-column>
            </JTable>
          </template>
        </el-tab-pane-ext>
        <el-tab-pane-ext label="用印记录" name="six" :disabled="!stampShow">
          <span slot="label"><i class="el-icon-coordinate" /> 用印记录</span>
          <template #content>
            <el-collapse v-model="activeSeal">
              <el-collapse-item
                v-for="(item, index) of contractDetail.sealList"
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
                    label="公司名称"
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
                          prop="sealStampedName"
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
        <el-tab-pane-ext
          label="交接记录"
          name="seven"
          :disabled="!handoverShow"
        >
          <span slot="label"><i class="el-icon-sort" /> 交接记录</span>
          <template #content>
            <el-table
              v-loading="loading"
              :has-c="false"
              :has-n-o="false"
              :data="workList"
            >
              <el-table-column
                label="移交人"
                align="center"
                prop="fromUserName"
              />
              <el-table-column
                label="移交人部门"
                align="center"
                prop="fromUserDepart"
              />
              <el-table-column
                label="移交身份"
                align="center"
                prop="handoverRole"
              />
              <el-table-column
                label="任务名称"
                align="center"
                prop="taskName"
              />
              <el-table-column
                label="接收人"
                align="center"
                prop="toUserName"
              />
              <el-table-column label="原因" align="center" prop="reason" />
              <el-table-column
                label="移交时间"
                align="center"
                prop="createTime"
              />
            </el-table>
          </template>
        </el-tab-pane-ext>
        <el-tab-pane-ext label="档案记录" name="eight" :disabled="!archiveShow">
          <span slot="label"><i class="el-icon-collection" /> 档案记录</span>
          <template #content>
            <el-descriptions
              title="档案信息"
              direction="vertical"
              :colon="false"
              label-class-name="custom-label"
              content-class-name="custom-content"
            >
              <el-descriptions-item label="所属档案">
                {{ contractDetail.archive.archivesName }}
              </el-descriptions-item>
              <el-descriptions-item label="档案年份">
                {{ parseTime(contractDetail.archive.archivesYear, "{y}") }}
              </el-descriptions-item>
              <el-descriptions-item label="归档时间">
                {{ contractDetail.draft.contractArchivesTime }}
              </el-descriptions-item>
            </el-descriptions>
            <el-tabs
              v-model="archiveActiveName"
              style="
                padding-left: 15px;
                padding-right: 15px;
                background-color: white;
              "
            >
              <el-tab-pane label="文件归档" name="first" />
              <el-tab-pane label="履行凭证" name="second" />
            </el-tabs>
            <div
              v-if="archiveActiveName == 'first'"
              class="Jcommon-layout-main Jflex-main"
            >
              <JTable
                v-loading="loading"
                :has-c="false"
                :has-n-o="false"
                :data="contractDetail.archiveContractFiles"
              >
                <el-table-column
                  label="文件类型"
                  align="center"
                  prop="contractArchiveType"
                >
                  <template slot-scope="scope">
                    <dict-tag
                      :options="dict.type.CONTRACT_FILE_TYPE"
                      :value="scope.row.contractArchiveType"
                    />
                  </template>
                </el-table-column>
                <el-table-column
                  label="文件名称"
                  align="center"
                  prop="fileName"
                >
                  <template slot-scope="scope">
                    <el-link
                      :underline="false"
                      type="primary"
                      @click="editDoc(scope.row.fileId)"
                    >{{ scope.row.fileName }}</el-link>
                  </template>
                </el-table-column>
                <el-table-column
                  label="文件归档时间"
                  align="center"
                  prop="archiveTime"
                />
                <el-table-column label="是否归档" align="center" prop="status">
                  <template slot-scope="scope">
                    <dict-tag
                      :options="dict.type.CONTRACT_FILING_STATUS"
                      :value="scope.row.status"
                    />
                  </template>
                </el-table-column>
              </JTable>
            </div>
            <div
              v-if="archiveActiveName == 'second'"
              class="Jcommon-layout-main Jflex-main"
            >
              <JTable
                v-loading="loading"
                :has-c="false"
                :has-n-o="false"
                :data="contractDetail.archiveTaskFiles"
              >
                <el-table-column
                  label="文件类型"
                  align="center"
                  prop="contractArchiveType"
                >
                  <template slot-scope="scope">
                    <dict-tag
                      :options="dict.type.JOB_LEAVE_MESSAGE_FILE_TYPE"
                      :value="scope.row.contractArchiveType"
                    />
                  </template>
                </el-table-column>
                <el-table-column
                  label="文件名称"
                  align="center"
                  prop="fileName"
                >
                  <template slot-scope="scope">
                    <el-link
                      :underline="false"
                      type="primary"
                      @click="editDoc(scope.row.fileId)"
                    >{{ scope.row.fileName }}</el-link>
                  </template>
                </el-table-column>
                <el-table-column
                  label="文件归档时间"
                  align="center"
                  prop="archiveTime"
                />
                <el-table-column label="是否归档" align="center" prop="status">
                  <template slot-scope="scope">
                    <dict-tag
                      :options="dict.type.CONTRACT_FILING_STATUS"
                      :value="scope.row.status"
                    />
                  </template>
                </el-table-column>
              </JTable>
            </div>
          </template>
        </el-tab-pane-ext>
      </el-tabs>
    </el-drawer>
    <detail-form
      v-if="showDetailForm"
      ref="detailForm"
      @close="showDetailForm = false"
    />
    <auditDialog ref="auditDialog" />
    <auditPrint ref="Print" />
    <changePrint ref="changePrint" />
  </div>
</template>

<script>
import request from '@/utils/request'
import recordList from '@/views/workflow/form/RecordList'
import dynamicForm from '@/views/components/dynamicForm'
import { getTaskJson } from '@/api/contract/fulfilTask'
import detailForm from '@/views/contract/changeForm/detailDialog.vue'
import auditDialog from '@/views/workflow/form/AuditDialog.vue'
import auditPrint from '@/views/printTemplate/auditPrint.vue'
import changePrint from '@/views/printTemplate/changePrint.vue'
import { format, formatTotalDateSub } from '@/utils/activiti/myUtil.js'
export default {
  dicts: [
    'SEAL_TYPE',
    'CONTRACT_SEAL_STATUS',
    'CONTRACT_CHANGE_TYPE',
    'SEAL_TYPE',
    'CONTRACT_FILE_TYPE',
    'CONTRACT_FILING_STATUS',
    'JOB_LEAVE_MESSAGE_FILE_TYPE',
    'CONTRACT_IN_OUT_CASH',
    'sys_yes_no',
    'CERTIFICATE_TYPE',
    'INVOICE_TYPE',
    'RENEWED_STATUS'
  ],
  components: {
    dynamicForm,
    detailForm,
    auditDialog,
    auditPrint,
    changePrint,
    recordList
  },
  props: {
    width: {
      type: String,
      default: '60%'
    }
  },
  data() {
    return {
      // 加载状态
      loading: false,
      loaded: false,
      showDetailForm: false,
      // 遮罩层
      drawerVisible: false,
      // 活动tab key
      activeName: 'first',
      archiveActiveName: 'first',
      coordinationShow: false,
      auditShow: false,
      changeShow: false,
      stampShow: false,
      handoverShow: false, // 交接记录
      archiveShow: false,
      taskShow: false,
      contractDetail: {},
      contractFiles: [],
      auditFiles: [],
      auditList: [],
      activeAudit: ['0'],
      activeSeal: [0],
      taskData: [],
      workList: [],
      historyList: [],
      form: {},
      showExt: false, // 是否显示扩展字段
      historyQueryParams: {
        pageNum: 1,
        pageSize: 999,
        processInstanceId: null,
        activityName: null,
        assignee: null
      }
    }
  },
  methods: {
    show(contractId) {
      this.loading = true
      this.activeName = 'first'
      this.archiveActiveName = 'first'
      this.coordinationShow= false
      this.auditShow= false
      this.changeShow= false
      this.stampShow= false
      this.handoverShow= false // 交接记录
      this.archiveShow= false
      this.taskShow= false
      const that = this
      request({
        url: '/contract/contractDetail',
        method: 'get',
        params: { contractId: contractId }
      })
        .then((res) => {
          this.drawerVisible = true
          this.auditShow = true
          this.auditFiles = JSON.parse(res.data.form.uploadFile)
          this.form = res.data.form
          this.contractFiles = JSON.parse(res.data.files.fileGroupsJson)
          this.contractDetail = res.data
          if (
            this.contractDetail.auditForms.length > 0 &&
            res.data.draft.contractStock == '0'
          ) {
            this.auditShow = true
          } else {
            this.auditShow = false
          }
          if (this.contractDetail.changeForms.length > 0) {
            this.changeShow = true
          }
          if (this.contractDetail.sealList.length > 0) {
            //console.log("----");
            this.stampShow = true
          }
          if (this.contractDetail.draft.contractArchivesId) {
            this.archiveShow = true
          }
          if (this.contractDetail.handoverResult.rows.length > 0) {
            this.workList = this.contractDetail.handoverResult.rows
            this.handoverShow = true
          }

          this.loading = false
          this.loaded = true
          // 初始化动态表
          this.$nextTick(() => {
            if (that.$refs.dynamicForm) {
              that.$refs.dynamicForm.init(res.data.dynamicForm)
              that.$refs.dynamicForm.setData(JSON.parse(res.data.draft.extData))
              that.$refs.dynamicForm.setDisabled(true)
            }

            if (res.data.dynamicForm.jsonArray.length > 0) {
              this.showExt = true
            }
          })
          this.searchTask(res.data.draft.id)
          if (res.data.draft.contractStock == '0') {
            this.searchHis(res.data.form.instanceId)
          }
        })
        .catch(function() {
          that.loading = false
          that.drawerVisible = false
        })
    },
    searchHis(instanceId) {
      // 查询历史记录
      this.historyQueryParams.processInstanceId = instanceId
      request({
        url: '/activiti/process/listHistory',
        method: 'post',
        data: this.historyQueryParams
      })
        .then((response) => {
          this.historyList = response.rows
          this.historyList.forEach((row) => {
            row.startTime = format(row.startTime, 'yyyy-MM-dd HH:mm:ss')
            row.endTime = format(row.endTime, 'yyyy-MM-dd HH:mm:ss')
            row.durationInMillis = formatTotalDateSub(
              row.durationInMillis / 1000
            )
          })
          this.recordShow = true
        })
        .then(() => {})
    },
    showRelatedContract() {
      if (this.contractDetail.form.relatedContractId) {
        this.$nextTick(() => {
          this.show(this.contractDetail.form.relatedContractId)
        })
      }
    },
    handleClick(tab, event) {},
    editDoc(file) {
      const pathInfo = this.$router.resolve({
        path: '/fileView',
        query: { id: this.contractDetail.draft.id, file: file }
      })
      window.open(pathInfo.href, '_document')
    },
    // 显示合同变更单
    showDetail(row) {
      const data = {
        processDefinitionKey: '',
        instanceId: row.instanceId,
        contractId: row.contractId,
        taskId: '',
        taskDefKey: '',
        flowType: 'change'
      }
      this.$nextTick(() => {
        this.formVisible = true
        this.$nextTick(() => {
          this.$refs.auditDialog.init(data)
        })
      })
    },
    showSeal(row) {
      this.showDetailForm = true
      this.$nextTick(() => {
        this.$refs.detailForm.init(this.contractDetail.draft.id, row.id)
      })
    },
    searchTask(id) {
      //   getTaskJson(id).then((response) => {
      //     this.taskData = response.data;
      //   });
    },
    getTaskStatusColor(status) {
      if (status == '0') {
        return 'primary'
      } else if (status == '1') {
        return 'primary'
      } else if (status == '2') {
        return 'success'
      } else if (status == '3') {
        return 'info'
      } else if (status == '4') {
        return 'warning'
      }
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
    },
    showAuditDetail(row) {
      const data = {
        processDefinitionKey: '',
        instanceId: row.instanceId,
        contractId: row.contractId,
        taskId: '',
        taskDefKey: '',
        flowType: 'audit'
      }
      this.$nextTick(() => {
        this.formVisible = true
        this.$nextTick(() => {
          this.$refs.auditDialog.init(data)
        })
      })
    },
    handlePrint(row) {
      this.$nextTick(() => {
        this.$refs.Print.print(row.id)
      })
    },
    handleChangePrint(row) {
      this.$nextTick(() => {
        this.$refs.changePrint.print(row.id)
      })
    }
  }
}
</script>
<style lang="scss" scoped>
::v-deep .el-drawer__header {
  padding-bottom: 20px;
  border-bottom: 1px solid #ebeef5;
}
::v-deep .el-drawer__body {
  padding: 0 20px;
}
::v-deep .el-tabs--border-card {
  height: calc(100% - 75px);
  overflow-y: scroll;
}

::v-deep .el-descriptions__header {
  padding: 10px;
  justify-content: center;
  background-color: #f2f6fc;
}
::v-deep .custom-label {
  font-size: 14px !important;
  color: #909399 !important;
}

::v-deep .custom-content {
  font-size: 16px !important;
  color: #303133 !important;
  font-weight: bold !important;
}
::v-deep .el-button--mini {
  padding: 7px;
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
.task-title-right {
  font-size: 14px;
  color: #909399;
}
</style>
