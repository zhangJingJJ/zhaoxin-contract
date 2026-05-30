<template>
  <div class="dashboard-editor-container">
    <el-row :gutter="10" class="notice">
      <el-col :span="17">
        <div class="todo">
          <div class="todo_title">
            <div class="title_left">
              <span>待办任务</span>
            </div>
            <div class="title_right">
              <el-button icon="el-icon-setting" circle />
            </div>
          </div>
          <ul class="todo_items">
            <li>
              <span>我发起的合同</span>
              <div class="nums">5</div>
            </li>
            <li>
              <span>待审批</span>
              <div class="nums">5</div>
            </li>
            <li>
              <span>待盖章</span>
              <div class="nums">5</div>
            </li>
            <li>
              <span>待复核</span>
              <div class="nums">5</div>
            </li>
            <li>
              <span>待付款</span>
              <div class="nums">5</div>
            </li>
            <li>
              <span>待收款</span>
              <div class="nums">5</div>
            </li>
            <li>
              <span>履约中的合同</span>
              <div class="nums">5</div>
            </li>
            <li>
              <span>已完结的合同</span>
              <div class="nums">5</div>
            </li>

          </ul>
        </div>
        <div class="notice_left">
          <!-- <div class="notice_title">
            <div class="title_left">
              <span>流程中心</span>
            </div>
            <div class="title_right">查看更多 ></div>
          </div> -->
          <div class="notice_left_body">
            <el-tabs v-model="activeName" @tab-click="handleClick">
              <el-tab-pane label="我的合同" name="first">
                
                <span slot="label">
                  <i class="el-icon-document" /> &nbsp;我的合同
                  <el-badge :value="12" class="item" />
                </span>
                <div class="contractCard">
                  <el-card
                    v-for="o in 4"
                    :key="o"
                    class="box-card"
                    style="margin-bottom: 20px"
                    shadow="hover"
                  >
                    <div class="item">
                      <div class="contractName">
                        合同名 {{ "列表内容 " + o }}
                      </div>
                      <div style="font-size: 14px">
                        <span
                          class="contractType"
                        >发起时间：2023-01-01 23:11:11</span>
                      </div>
                    </div>
                    <div class="contratType">
                      <div>建筑类合同</div>
                      <div />
                    </div>
                    <div class="item" style="font-size: 14px">
                      <div class="status">
                        <div class="statusItem">
                          <div class="activeText">审批中</div>
                          <div
                            class="successColor"
                          />
                        </div>
                        <div class="statusItem">
                          <div class="activeText">未签署</div>
                          <div
                            class="activeColor"
                          />
                        </div>

                        <div class="statusItem">
                          <div class="grayText">未归档</div>
                          <div
                            class="grayColor"
                          />
                        </div>
                      </div>
                      <div style="text-align: right">
                        <div>
                          <span class="childColor"> 当前环节：汇总 </span>
                        </div>
                        <div style="margin-top: 10px">
                          <span class="childColor"> 当前处理人：李四</span>
                        </div>
                      </div>
                    </div>
                    <div class="item" />
                  </el-card>
                </div>
              </el-tab-pane>
              <el-tab-pane label="待办事项" name="second">待办事项</el-tab-pane>
              <el-tab-pane label="已办事项" name="third">已办事项</el-tab-pane>
            </el-tabs>
          </div>
        </div>
      </el-col>
      <el-col :span="7">
        <functionList ref="functionList" />
        <noticeList ref="noticeList" />
      </el-col>
    </el-row>
  </div>
</template>

<script>
import functionList from './function.vue'
import noticeList from './notice.vue'

export default {
  components: { functionList, noticeList },
  data() {
    return {
      activeName: 'second'

    }
  },
  methods: {}
}
</script>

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
      flex:1;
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
  padding: 18px 0;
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
        color: rgba(52,52,52,1);
      }
      .grayText {
        color: rgb(156,156,156)
      }
      .activeColor {
        background-color: #409eff;
        height: 4px;
        margin-top: 5px;
        border-radius: 2px;
      }
      .grayColor {
        background-color: rgb(238,238,238);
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
