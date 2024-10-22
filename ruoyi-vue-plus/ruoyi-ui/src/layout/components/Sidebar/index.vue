<template>
  <div
    :class="{ 'has-logo': showLogo }"
    :style="{
      backgroundColor:
        settings.sideTheme === 'theme-dark'
          ? variables.menuBackground
          : variables.menuLightBackground,
    }"
  >
    <logo v-if="showLogo" :collapse="isCollapse" />
    <el-scrollbar :class="settings.sideTheme" wrap-class="scrollbar-wrapper">
      <el-menu
        :default-active="activeMenu"
        :collapse="isCollapse"
        :background-color="
          settings.sideTheme === 'theme-dark'
            ? variables.menuBackground
            : variables.menuLightBackground
        "
        :text-color="
          settings.sideTheme === 'theme-dark'
            ? variables.menuColor
            : variables.menuLightColor
        "
        :unique-opened="true"
        :active-text-color="settings.theme"
        :collapse-transition="false"
        mode="vertical"
      >
        <sidebar-item
          v-for="(route, index) in sidebarRouters"
          :key="route.path + index"
          :item="route"
          :base-path="route.path"
        />
      </el-menu>
    </el-scrollbar>
  </div>
</template>

<script>
import { mapGetters, mapState } from "vuex";
import Logo from "./Logo";
import SidebarItem from "./SidebarItem";
import variables from "@/assets/styles/variables.scss";
import request from "@/utils/request";
import store from "@/store";

export default {
  components: { SidebarItem, Logo },
  computed: {
    ...mapState(["settings"]),
    ...mapGetters(["userInfo"]),
    ...mapGetters(["sidebarRouters", "sidebar"]),
    activeMenu() {
      const route = this.$route;
      const { meta, path } = route;
      // if set path, the sidebar will highlight the path you set
      if (meta.activeMenu) {
        return meta.activeMenu;
      }
      return path;
    },
    showLogo() {
      return this.$store.state.settings.sidebarLogo;
    },
    variables() {
      return variables;
    },
    isCollapse() {
      return !this.sidebar.opened;
    },
  },
  data() {
    return {
      tipCount: {},
      reconnectAttempts: 0, // 重试次数
      maxReconnectAttempts: 3, // 最大重试次数
    };
  },
  mounted() {
    this.getTipCount();

    //在发起合同、合同审批（完成、转办等各种情况）、用印完成、上传双章、协同完成、档案审核、资质审核、修订完成、复核完成、编辑续约状态、续约完成通知重新查询待办
    this.$EventBus.$on("updateTipCount", (data) => {
      this.getTipCount();
    });

    //连接websocket
    this.webSocketConn();
  },
  beforeDestroy(){
    //移除监听事件
    this.$EventBus.$off("updateTipCount")
  },
  methods: {
    getTipCount(isWebSocket = false) {
      //查询待办数量，并更新菜单。
      request({
        url: "/contract/dashboard/todoCount",
        method: "get",
      })
        .then((response) => {
          //根据菜单id更新
          if (isWebSocket) {
            this.notifyTipCountChange(response.data);
          }
          this.tipCount = response.data;
          store.commit("SET_SHOWNUM", response.data);
          this.updateMenuNum();
        })
        .catch(function () {});
    },
    notifyTipCountChange(newTipCount) {
      // 比较新旧tipCount对象，检查是否有变化
      let hasChanges = this.compareTipCounts(this.tipCount, newTipCount);

      // 如果有变化，更新tipCount并提醒用户
      if (hasChanges) {
        this.$message({
          message: '您收到了新的待办任务',
          type: 'warning'
        });
        //通知刷新待办
        this.$EventBus.$emit("updateTipCount");
      }
    },
    // 比较两个tipCount对象，返回是否有变化
    compareTipCounts(oldTipCount, newTipCount) {
      let hasChanges = false;
      for (let key in newTipCount) {
        //新待办大于旧待办
        if (newTipCount[key] > oldTipCount[key]) {
          hasChanges = true;
          this.$EventBus.$emit("listUpdate");
          break;
        }
      }
      return hasChanges;
    },
    webSocketConn() {
      // 获取当前网页的地址
      let that = this;
      var currentUrl = window.location.href;

      // 提取协议、主机名和端口（如果有）
      var protocol = window.location.protocol === "https:" ? "wss://" : "ws://";
      var hostname = window.location.hostname;
      var port = window.location.port ? ":" + window.location.port : "";

      // 构造 WebSocket 地址
      var websocketUrl =
        protocol +
        hostname +
        port +
        process.env.VUE_APP_BASE_API +
        "/websocket/message/" +
        this.userInfo.userId;
      var websocket = new WebSocket(websocketUrl);

      // 心跳检测
      const heartCheck = {
        timeout: 30000, // 30秒发送一次心跳
        timeoutObj: null,
        start: function () {
          heartCheck.timeoutObj = setTimeout(function () {
            // 如果30秒内没有收到服务器的心跳，则主动发送一个心跳
            websocket.send("ping");
            // 重新设定超时
            heartCheck.start();
          }, heartCheck.timeout);
        },
        stop: function () {
          if (heartCheck.timeoutObj) {
            clearTimeout(heartCheck.timeoutObj);
          }
        },
        reset: function () {
          // 服务器收到心跳后重置超时
          heartCheck.stop();
          heartCheck.start();
        },
      };

      websocket.onopen = function () {
        //console.log("WebSocket connection opened.");
        // 重置重试次数
        that.reconnectAttempts = 0;
        // 开始心跳检测
        heartCheck.start();
      };

      websocket.onmessage = function (event) {
        //console.log(event);
        // 收到消息，重置心跳检测
        heartCheck.reset();
        //收到消息更新任务数量
        that.getTipCount(true);
        //更新顶部的待阅读任务
        that.$store.dispatch("getAnn");
      };

      websocket.onclose = function () {
        // 停止心跳检测
        heartCheck.stop();
      };

      websocket.onerror = function (error) {
        //console.log("WebSocket error: " + error);
        // 错误处理，可以选择重连
        websocket.close(); // 关闭当前连接
         // 尝试重新连接
        if (that.reconnectAttempts < that.maxReconnectAttempts) {
          setTimeout(() => {
            that.webSocketConn();
          }, 5000); // 5秒后尝试重新连接
          that.reconnectAttempts = that.reconnectAttempts+1;
        } else {
          //超出重试次数，不尝试
          console.log("WebSocket connection closed. Stopped attempting to reconnect after " + that.maxReconnectAttempts + " attempts.");
        }
      };
    },
    updateMenuNum() {
      this.sidebarRouters.forEach((item) => {
        var total = 0; //菜单下所有子菜单的待办数量之和

        if (item.children) {
          item.children.forEach((citem) => {
            if (citem.meta) {
              citem.meta.showNum = undefined;
              citem.meta.isTop = false;
              //我修订的合同
              if (citem.path === "revise") {
                citem.meta.showNum = this.tipCount.myEditCount;
                total = total + this.tipCount.myEditCount;
              }
              //双章提醒
              if (citem.path === "contractAudit") {
                citem.meta.showNum = this.tipCount.uploadSealCount;
                total = total + this.tipCount.uploadSealCount;
              }
              //到期提醒
              if (citem.path === "contractRemind") {
                citem.meta.showNum = this.tipCount.remindCount;
                total = total + this.tipCount.remindCount;
              }
              //协同提醒
              if (citem.path === "draftCoordination") {
                citem.meta.showNum = this.tipCount.coorCount;
                citem.meta.isTop = true;
                total = total + this.tipCount.coorCount;
              }
              //用印提醒
              if (citem.path === "seal" && item.path == "/auditFlow") {
                citem.meta.showNum = this.tipCount.sealCount;
                total = total + this.tipCount.sealCount;
              }
              //复核提醒
              if (citem.path === "review") {
                citem.meta.showNum = this.tipCount.toReviewCount;
                total = total + this.tipCount.toReviewCount;
              }
              //待我审批提醒
              if (citem.path === "contractAuditForm") {
                citem.meta.showNum = this.tipCount.myAuditCount;
                total = total + this.tipCount.myAuditCount;
              }
              //资质借阅审批
              if (citem.path === "qualificationApplyNotes") {
                citem.meta.showNum = this.tipCount.qualificationAuditCount;
                total = total + this.tipCount.qualificationAuditCount;
              }
              //合同借阅审批
              if (citem.path === "borrowManage") {
                citem.meta.showNum = this.tipCount.borrowAuditCount;
                total = total + this.tipCount.borrowAuditCount;
              }

              //待办任务
              if (citem.path === "fulfilTask") {
                citem.meta.showNum = this.tipCount.todoTaskCount;
                total = total + this.tipCount.todoTaskCount;
              }

              if (citem.meta.showNum || citem.meta.showNum === 0) {
                if (citem.meta.showNum > 9) {
                  citem.meta.showNum = "9+";
                } else {
                  citem.meta.showNum = "" + citem.meta.showNum;
                }
              }
            }
          });
        }

        if (item.meta && total >= 0) {
          if (total > 9) {
            total = "9+";
          }

          //更新菜单的待办数量
          item.meta.showNum = "" + total;
          item.meta.isTop = true;
        }
      });
    },
  },
};
</script>
