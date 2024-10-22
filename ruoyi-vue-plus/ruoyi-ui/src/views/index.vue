<template>
  <div>
    <div class="dashboard-editor-container">
      <el-row
        v-loading="loading"
        style="
          margin-bottom: 10px;
          border-radius: 4px;
          height: 140px;
          margin-left: -5px;
          margin-right: -5px;
        "
      >
        <dataList ref="contractCount" />
      </el-row>
      <el-row
        :gutter="10"
        style="
          margin-bottom: 10px;
          border-radius: 4px;
          height: 140px;
          margin-left: -5px;
          margin-right: -5px;
        "
      >
        <el-col :span="18">
          <div>
            <el-card shadow="never" class="portal-eChart-box">
              <div slot="header" class="portal-common-title">
                <span>待办任务</span>
              </div>
              <div
                class="eChart-box-body scroll-custom"
                style="
                  height: calc(100vh - 320px);
                  overflow-y: auto;
                  overflow-x: hidden;
                "
              >
                <div>
                  <div style="padding-left: 10px">
                    <el-tabs v-model="activeName">
                      <!--
                      <el-tab-pane v-if="checkPermi(['contract:draftCoordination:query'])" label="我的合同">
                        <span slot="label">
                          我的合同
                        </span>
                        <myContract class="indexTabItem"/>
                      </el-tab-pane>
                      -->
                      <el-tab-pane
                        v-if="checkPermi(['contract:workflow:query'])"
                        label="待审批"
                        name="audit"
                      >
                        <span slot="label">
                          待审批
                          <el-badge
                            v-if="todoCount.auditCount > 0"
                            :value="todoCount.auditCountShow"
                            class="item"
                          />
                        </span>
                        <todo
                          v-if="activeName == 'audit'"
                          class="indexTabItem"
                          @updateCount="updateCount"
                        />
                      </el-tab-pane>
                      <el-tab-pane
                        v-if="checkPermi(['contract:draftCoordination:query'])"
                        label="协同任务"
                        name="coordination"
                      >
                        <span slot="label">
                          待协同
                          <el-badge
                            v-if="todoCount.coordinationCount > 0"
                            :value="todoCount.coordinationCountShow"
                            class="item"
                          />
                        </span>
                        <coordinationList
                          v-if="activeName == 'coordination'"
                          class="indexTabItem"
                          @updateCount="updateCount"
                        />
                      </el-tab-pane>
                      <el-tab-pane label="待归档" name="uploadSeal">
                        <span slot="label">
                          待归档
                          <el-badge
                            v-if="todoCount.uploadSealCount > 0"
                            :value="todoCount.uploadSealCountShow"
                            class="item"
                          />
                        </span>
                        <uploadSealList
                          v-if="activeName == 'uploadSeal'"
                          class="indexTabItem"
                          @updateCount="updateCount"
                        />
                      </el-tab-pane>
                      <el-tab-pane label="即将到期" name="remind">
                        <span slot="label">
                          即将到期
                          <el-badge
                            v-if="todoCount.remindCount > 0"
                            :value="todoCount.remindCountShow"
                            class="item"
                          />
                        </span>
                        <remindList
                          v-if="activeName == 'remind'"
                          class="indexTabItem"
                          @updateCount="updateCount"
                        />
                      </el-tab-pane>
                      <el-tab-pane
                        :disabled="!checkPermi(['contract:seal:list'])"
                        label="待用印"
                        name="seal"
                      >
                        <span slot="label">
                          待用印
                          <el-badge
                            v-if="todoCount.sealCount > 0"
                            :value="todoCount.sealCountShow"
                            class="item"
                          />
                        </span>
                        <seal
                          v-if="activeName == 'seal'"
                          class="indexTabItem"
                          @updateCount="updateCount"
                        />
                      </el-tab-pane>
                      <el-tab-pane
                        :disabled="!checkPermi(['contract:review:list'])"
                        label="待复核"
                        name="review"
                      >
                        <span slot="label">
                          待复核
                          <el-badge
                            v-if="todoCount.reviewCount > 0"
                            :value="todoCount.reviewCountShow"
                            class="item"
                          />
                        </span>
                        <reviewList
                          v-if="activeName == 'review'"
                          class="indexTabItem"
                          @updateCount="updateCount"
                        />
                      </el-tab-pane>
                      <el-tab-pane
                        v-if="checkPermi(['contract:fulfilTask:edit'])"
                        label="履约任务"
                        name="task"
                      >
                        <span slot="label">
                          履约任务
                          <el-badge
                            v-if="todoCount.taskCount > 0"
                            :value="todoCount.taskCountShow"
                            class="item"
                          />
                        </span>
                        <taskList
                          v-if="activeName == 'task'"
                          class="indexTabItem"
                          @updateCount="updateCount"
                        />
                      </el-tab-pane>
                      <el-tab-pane
                        :disabled="!checkPermi(['contract:borrow:check'])"
                        label="借阅审批"
                        name="borrow"
                      >
                        <span slot="label">
                          借阅审批
                          <el-badge
                            v-if="todoCount.borrowCount > 0"
                            :value="todoCount.borrowCountShow"
                            class="item"
                          />
                        </span>
                        <borrowList
                          v-if="activeName == 'borrow'"
                          class="indexTabItem"
                          @updateCount="updateCount"
                        />
                      </el-tab-pane>
                    </el-tabs>
                  </div>
                </div>
              </div>
            </el-card>
          </div>
        </el-col>
        <el-col v-loading="loading" :span="6">
          <functionList ref="functionList" />
        </el-col>
      </el-row>
    </div>
    <!-- <archives-dialog ref="triggerArchivesDialog" />
    <director-dialog ref="triggerDirectorDialog" />
    <doc-dialog ref="triggerDocDialog" />
    <task-dialog ref="triggerTaskDialog" />
    <contractInfo-dialog v-if="showContractInfo" ref="triggerContractDialog" /> -->
  </div>
</template>

<script>
import archivesDialog from "./components/BizDialog/ArchivesDialog/inedx.vue";
import directorDialog from "./components/BizDialog/DirectorDialog/index.vue";
import docDialog from "./components/BizDialog/DocDialog/index.vue";
import taskDialog from "./components/BizDialog/TaskDialog/index.vue";
import contractInfoDialog from "./components/BizDialog/ContractInfoDialog/index.vue";
import dataList from "./dashboard/dataList";
import taskList from "./dashboard/task";
import borrowList from "./dashboard/borrow";
import coordinationList from "./dashboard/coordination";
import myContract from "./dashboard/myContract";
import seal from "./dashboard/seal";
import reviewList from "./dashboard/review";
import todo from "./dashboard/todo";
import request from "@/utils/request";
import { checkPermi } from "@/utils/permission"; // 权限判断函数
import functionList from "./dashboard/function.vue";
import remindList from "./dashboard/remindList.vue";
import uploadSealList from "./dashboard/uploadSealList.vue";
export default {
  components: {
    archivesDialog,
    directorDialog,
    docDialog,
    taskDialog,
    contractInfoDialog,
    dataList,
    taskList,
    borrowList,
    coordinationList,
    seal,
    reviewList,
    todo,
    functionList,
    myContract,
    uploadSealList,
    remindList,
  },
  data() {
    return {
      loading: false,
      search: "",
      contactList: [],
      activeName: "audit",
      contractCount: {},
      showContractInfo: false,
      todoCount: {
        taskCount: undefined,
        borrowCount: undefined,
        coordinationCount: undefined,
        auditCount: undefined,
        sealCount: undefined,
        reviewCount: undefined,
        uploadSealCount: undefined,
        remindCount: undefined,
        taskCountShow: undefined,
        borrowCountShow: undefined,
        coordinationCountShow: undefined,
        auditCountShow: undefined,
        sealCountShow: undefined,
        reviewCountShow: undefined,
        uploadSealCountShow: undefined,
        remindCountShow: undefined,
      },
    };
  },
  watch: {
    showNum(newVal, oldVal) {
      if (newVal) {
        this.updateShowNum();
      }
    },
  },
  computed: {
    showNum() {
      return this.$store.state.user.showNum;
    },
  },
  created() {
    this.getList();
    this.updateShowNum();
    //密码验证，密码需修改的给出提示
    if (this.$store.state.user.userInfo.passwordChange == "1") {
      this.$confirm("您当前密码是系统初始化密码，请及时修改密码?", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      })
        .then(() => {
          this.$router.push("/user/profile");
        })
        .catch(() => {});
    }
  },
  methods: {
    updateShowNum() {
      let showNum = this.$store.state.user.showNum;
      this.todoCount.borrowCount = showNum.borrowAuditCount;
      this.todoCount.coordinationCount = showNum.coorCount;
      this.todoCount.taskCount = showNum.todoTaskCount;
      this.todoCount.auditCount = showNum.myAuditCount;
      this.todoCount.sealCount = showNum.sealCount;
      this.todoCount.reviewCount = showNum.toReviewCount;
      this.todoCount.uploadSealCount = showNum.uploadSealCount;
      this.todoCount.remindCount = showNum.remindCount;
      this.todoCount.borrowCountShow = this.getShowNum(showNum.borrowAuditCount);
      this.todoCount.coordinationCountShow = this.getShowNum(showNum.coorCount);
      this.todoCount.taskCountShow = this.getShowNum(showNum.todoTaskCount);
      this.todoCount.auditCountShow = this.getShowNum(showNum.myAuditCount);
      this.todoCount.sealCountShow = this.getShowNum(showNum.sealCount);
      this.todoCount.reviewCountShow = this.getShowNum(showNum.toReviewCount);
      this.todoCount.uploadSealCountShow = this.getShowNum(showNum.uploadSealCount);
      this.todoCount.remindCountShow = this.getShowNum(showNum.remindCount);
    },
    //如果一个数字大于9 显示 9+,返回显示当前数字的函数
    getShowNum(num) {
      if(num>=9) {
        return "9+";
      } else {
        return ""+num;
      }
    },
    checkPermi,
    /** 查询合同列表 */
    getList() {
      this.loading = true;
      request({
        url: "/contract/dashboard/contractCount",
        method: "get",
      }).then((res) => {
        this.loading = false;
        this.contractCount = res.data;
        this.$nextTick(() => {
          this.$refs.contractCount.initData(this.contractCount);
          //   this.$refs.pieChart.initChart({
          //     draftCount: data.draftCount,
          //     auditCount: data.auditCount,
          //     signingCount: data.signingCount,
          //     signedCount: data.signedCount,
          //     fulfilCount: data.fulfilCount,
          //     suspendCount: data.suspendCount,
          //     doneCount: data.doneCount,
          //   });
        });
      });
    },
    updateCount(type, count) {
      //this.todoCount[type] = count
    },
  },
};
</script>

<style scoped lang="scss">
.quick {
  padding: 10px 0;
  .quick_text {
    margin-top: 8px;
    font-size: 12px;
    text-align: center;
    font-weight: bold;
  }
  .quick_img {
    text-align: center;
    background: rgb(255, 240, 240);
    border-radius: 50%;
    width: 48px;
    height: 48px;
    line-height: 48px;
    margin: auto;
  }
}
.indexTabItem {
  display: flex;
  height: calc(100vh - 400px);
  flex-direction: column;
  padding-bottom: 10px;
}
</style>
<style lang="scss">
.todo {
  background: #fff;
  margin-bottom: 10px;
  border-radius: 4px;
  .todo_title {
    display: flex;
    justify-content: space-between;
    align-items: center;
    height: 60px;
    padding: 0 25px;
    .title_left {
      display: flex;
      align-items: center;
      span {
        font-size: 16px;
        font-weight: bold;
        color: #333;
      }
    }
    .title_right {
      font-size: 12px;
      color: #999;
      line-height: 30px;
    }
  }

  .todo_items {
    display: flex;
    justify-content: space-around;
    margin: 0;
    padding: 10px 20px;
    padding-bottom: 20px;

    li {
      flex: 1;
      display: flex;
      flex-direction: column;
      text-align: center;
      color: #999;
      font-size: 14px;
      font-style: normal;
      font-weight: 400;
      line-height: 20px;
      text-align: left;
      span {
        font-size: 14px;
        font-style: normal;
        font-weight: 400;
        line-height: 20px;
      }
      .nums {
        font-size: 26px !important;
        padding-top: 13px;
        padding-bottom: 9px;
        color: #333;
        font-weight: 600;
        text-align: left;
        &:hover {
          color: #1890ff !important;
        }

        span {
          font-size: 26px !important;
          padding-top: 13px;
          padding-bottom: 9px;
          color: #1890ff !important;
          font-weight: 600;
        }
      }
    }
  }
}

.function {
  background-color: rgb(244, 248, 254);
  margin: 10px 10px 0 10px;
  text-align: center;
  padding: 10px 0;
  cursor: pointer;
}

.notice {
  padding-bottom: 20px;
  .notice_title {
    display: flex;
    justify-content: space-between;
    align-items: center;
    height: 60px;
    padding: 0 25px;
    .title_left {
      display: flex;
      align-items: center;
      span {
        font-size: 16px;
        font-weight: bold;
        color: #333;
      }
    }
    .title_right {
      font-size: 12px;
      color: #999;
      line-height: 30px;
    }
  }
  .notice_left {
    background: #fff;
    border-radius: 4px;
    overflow: hidden;

    .notice_left_body {
      min-height: 600px;
      padding: 10px 20px 20px 20px;
      border-top: 1px solid #f2f2f5;
    }
  }

  .notice_right {
    background: #fff;
    border-radius: 4px;
    overflow: hidden;
    .no_right_message {
      min-height: 400px;
      padding: 10px 20px 20px 20px;
      border-top: 1px solid #f2f2f5;
      ul {
        padding: 0;
        margin: 0;
        li {
          display: flex;
          justify-content: space-between;
          font-size: 14px;
          color: #303133;
          padding: 10px 0;
          cursor: pointer;
          p {
            margin: 0;
            white-space: nowrap;
            overflow: hidden;
            text-overflow: ellipsis;
          }
          .time {
            width: 80px;
            display: inline-block;
            text-align: right;
            color: #999999;
          }
        }
      }
    }
  }
}

.componey {
  font-size: 14px;
  text-align: center;
  color: #999;
  padding-bottom: 10px;
}

.dashboard-editor-container {
  background-color: #ebeef5;
  position: relative;
  width: 100%;
  overflow: hidden;

  .github-corner {
    position: absolute;
    top: 0px;
    border: 0;
    right: 0;
  }

  .chart-wrapper {
    background: #fff;
    padding: 16px 16px 0;
    margin-bottom: 20px;
  }
}
.dateSelect {
  position: absolute;
  right: 67px;
  top: 38px;
  z-index: 100;
  .el-date-editor {
    width: 160px;
  }
}

.contractCard {
  .item {
    display: flex;
    flex-flow: row nowrap;
    justify-content: space-between;
  }
  .contractName {
    font-weight: 700;
    cursor: pointer;
  }
  .contractType {
    margin: 10px 0;
    display: flex;
    flex-flow: row nowrap;
    justify-content: space-between;
    font-size: 14px;
    color: rgb(128, 128, 128);
  }
  .childColor {
    color: rgb(161, 161, 161);
  }
  .status {
    display: flex;
    flex-flow: row;
    margin-top: 20px;
    .statusItem {
      width: 100px;
      margin-right: 10px;

      .activeText {
        color: rgba(52, 52, 52, 1);
      }
      .grayText {
        color: rgb(156, 156, 156);
      }
      .activeColor {
        background-color: #409eff;
        height: 4px;
        margin-top: 5px;
        border-radius: 2px;
      }
      .grayColor {
        background-color: rgb(238, 238, 238);
        height: 4px;
        margin-top: 5px;
        border-radius: 2px;
      }
      .successColor {
        background-color: #67c23a;
        height: 4px;
        margin-top: 5px;
        border-radius: 2px;
      }
    }
  }
}

@media (max-width: 1024px) {
  .chart-wrapper {
    padding: 8px;
  }
}
</style>
