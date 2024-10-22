<template>
  <div style="height: 100%">
    <div class="sidebar-logo-link">
      <img :src="logo" class="sidebar-logo" />
      <h1 class="sidebar-title">{{ companyName }}{{ subTitle }}</h1>
    </div>
    <div style="height: calc(100vh - 65px); display: flex">
      <div style="flex: 9">
        <iframe
          id="oldFile"
          style="border: 0; padding: 0; margin: 0"
          :src="src1 + param1"
          width="100%"
          height="100%"
        />
      </div>
      <div style="flex: 9">
        <iframe
          id="newFile"
          style="border: 0"
          :src="src2 + param2"
          width="100%"
          height="100%"
        />
      </div>
    </div>
  </div>
</template>
<script>
import request from "@/utils/request";
import { mapGetters } from "vuex";
export default {
  data() {
    return {
      src1: "",
      param1: "",
      src2: "",
      param2: "",
      subTitle: " • 合同比对工具",
      logo: window.location.origin + "/logo.png",
      compareResult: {},
      active: -1,
      baseUrl: process.env.VUE_APP_BASE_API,
    };
  },
  computed: {
    copyright() {
      return this.$store.state.settings.copyright;
    },
    companyName() {
      return this.$store.state.settings.companyName;
    },
    systemName() {
      return this.$store.state.settings.systemName;
    },
    ...mapGetters(["userInfo"]),
  },
  mounted() {
    this.$nextTick(() => {
      this.init();
    });
  },
  methods: {
    getQueryVariable(variable) {
      var query = window.location.search.substring(1);
      var vars = query.split("&");
      for (var i = 0; i < vars.length; i++) {
        var pair = vars[i].split("=");
        if (pair[0] == variable) {
          return pair[1];
        }
      }
      return false;
    },
    init() {
      let oldFileId = this.getQueryVariable("oldFileId");
      let newFileId = this.getQueryVariable("newFileId");
      let that = this;
      that.loading = true;
      request({
        url: "/compare/reviewCompare",
        method: "post",
        data: { oldFileId: oldFileId, newFileId: newFileId },
        timeout: 3 * 60 * 1000,
      }).then((res) => {
        this.loading = false;
        var url1 =
          this.baseUrl +
          "/common/temp/resource?resource=" +
          encodeURIComponent(res.data.destOld) +
          "&tenantId=" +
          this.userInfo.tenantId;
        var url2 =
          this.baseUrl +
          "/common/temp/resource?resource=" +
          encodeURIComponent(res.data.destNew) +
          "&tenantId=" +
          this.userInfo.tenantId;
        this.src1 =
          "/pdfViewer/web/viewer.html?file=" + encodeURIComponent(url1);
        this.src2 =
          "pdfViewer/web/viewer.html?file=" + encodeURIComponent(url2);
      });
    },
    // 禁用鼠标右击、F12 来禁止打印和打开调试工具
    prohibit() {
      document.oncontextmenu = function (ev) {
        return false; // 屏蔽右键菜单
      };
      document.onkeydown = function (e) {
        if (
          e.ctrlKey &&
          (e.keyCode === 65 ||
            e.keyCode === 67 ||
            e.keyCode === 73 ||
            e.keyCode === 74 ||
            e.keyCode === 80 ||
            e.keyCode === 83 ||
            e.keyCode === 85 ||
            e.keyCode === 86 ||
            e.keyCode === 117)
        ) {
          return false;
        }
        if (e.keyCode === 18 || e.keyCode === 123) {
          return false;
        }
      };
    },
  },
};
</script>
<style lang="scss" scoped>
.sidebar-logo-link {
  width: 100%;
  box-shadow: inset 0 -1px 0 0 #ccc;
  & .sidebar-logo {
    width: 40px;
    height: 40px;
    vertical-align: middle;
    margin-right: 12px;
    margin-left: 12px;
  }

  & .sidebar-title {
    display: inline-block;
    margin: 0;
    font-weight: 600;
    line-height: 60px;
    font-size: 18px;
    font-family: Avenir, Helvetica Neue, Arial, Helvetica, sans-serif;
    vertical-align: middle;
  }
}

.result-head {
  padding-bottom: 10px;

  .result-title {
    font-size: 14px;
    font-weight: 600;
  }
}

.result-card {
  border: 1px solid #ccc;
  border-radius: 4px;
  margin-bottom: 20px;
  cursor: pointer;
  &.is-active {
    border-color: #1890ff;
  }

  .result-card-title {
    font-size: 12px;
    border-radius: 4px;
    text-align: left;
    height: 30px;
    line-height: 30px;
    padding-left: 10px;
    background: inherit;
    background-color: rgba(249, 249, 249, 1);
    box-sizing: border-box;
  }
  .result-card-body {
    padding: 15px 15px 0 15px;
    font-size: 12px;
    line-height: 20px;
    .result-item {
      margin-bottom: 15px;
      span {
        cursor: pointer;
      }
      .result-old {
        color: #409eff;
      }
      .result-new {
        color: #fcb138;
      }
    }
  }
}
</style>
