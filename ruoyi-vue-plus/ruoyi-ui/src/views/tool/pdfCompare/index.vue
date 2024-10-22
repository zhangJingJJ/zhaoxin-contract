<template>
  <div style="height: 100%">
    <div class="sidebar-logo-link">
      <img :src="logo" class="sidebar-logo" />
      <h1 class="sidebar-title">{{ companyName }}{{ subTitle }}</h1>
      <div style="position: absolute; top: 15px; right: 20px">
        <el-button
          slot="reference"
          size="mini "
          style="font-size: 13px; margin-right: 10px"
          @click="prev"
        >
          上一处</el-button
        >
        <el-button
          slot="reference"
          size="mini"
          style="font-size: 13px; margin-right: 10px"
          @click="next"
        >
          下一处</el-button
        >
      </div>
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
      <div style="flex: 6; height: 100%; overflow-y: auto">
        <el-card
          shadow="never"
          class="portal-eChart-box"
          v-if="compareResult.compareResult"
        >
          <div slot="header" class="portal-common-title">
            <span>比对结果</span>
          </div>
          <div class="result-head">
            <div class="result-title">
              总共<span style="color: red; font-size: 16px">
                {{ compareResult.compareResult.groups.length }} </span
              >处差异
            </div>
          </div>
          <div class="eChart-box-body scroll-custom">
            <div
              class="result-card"
              :class="{ 'is-active': groupindex == active }"
              v-for="(i, groupindex) in compareResult.compareResult.groups"
              :key="groupindex"
              @click="allToPage(i, groupindex)"
            >
              <div class="result-card-title">
                {{ groupindex + 1 }}、{{ getTitle(i) }}
              </div>
              <div class="result-card-body">
                <div
                  class="result-item"
                  v-for="(result, index) in i.results"
                  :key="index"
                >
                  <template v-if="result.diff.operation == 'DELETE'">
                    <span >
                      <span class="result-old">标准文档</span>【第{{
                        result.oldPosition.page + 1
                      }}页】：{{ result.diff.text }}
                    </span>
                  </template>
                  <template v-if="result.diff.operation == 'INSERT'">
                    <span
                    >
                      <span class="result-new">比对文档</span>
                      【第{{ result.newPosition.page + 1 }}页】：{{
                        result.diff.text
                      }}
                    </span>
                  </template>
                </div>
              </div>
            </div>
          </div>
        </el-card>
      </div>
    </div>
  </div>
</template>
<script>

export default {
  components: {  },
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
  },
  mounted() {
    this.$nextTick(() => {
      this.init();
    });
  },
  methods: {
    getTitle(item) {
      if (item.results.length > 1) {
        return "修改";
      } else {
        if (item.results[0].diff.operation == "DELETE") {
          return "删除";
        } else {
          return "新增";
        }
      }
    },
    prev() {
      if (this.active >= 1) {
        this.active = this.active - 1;
      }
      //页面数据刷新后再执行
      this.$nextTick(() => {
        //将包含 is-active的css样式的div滚动到顶部
        document.querySelector(".is-active").scrollIntoView();
        //触发is-active下的样式clickItem触发点击事件 
        document.querySelector(".is-active").click();
      });
    },
    next() {
      if (this.active < this.compareResult.compareResult.groups.length - 1) {
        this.active = this.active + 1;
      }
      //页面数据刷新后再执行
      this.$nextTick(() => {
        //将包含 is-active的css样式的div滚动到顶部
        document.querySelector(".is-active").scrollIntoView();
        //触发is-active下的样式clickItem触发点击事件
        document.querySelector(".is-active").click();
      });
    },
    allToPage(item, index) {
      //console.log(item);
      this.oldToPage(item.results[0], index);
      this.newToPage(item.results[0], index);
    },
    oldToPage(item, index) {
      this.active = index;
      var iframe = document.getElementById("oldFile");
      // 访问 iframe 的内容窗口
      var iframeContentWindow = iframe.contentWindow;

      // 确保 iframe 已经加载完成
      if (iframeContentWindow.PDFViewerApplication) {
        iframeContentWindow.PDFViewerApplication.page =
          item.oldPosition.page + 1; // pdf.js 是从第一页开始计数的

        //判断是否有页面高度参数，有的话跳转到指定位置
        if (item.oldPosition.pageHeight && item.oldPosition.y) {
          let pageY = item.oldPosition.pageHeight - item.oldPosition.y + 100;
          var pdfViewer = iframeContentWindow.PDFViewerApplication.pdfViewer;
          pdfViewer.currentPageNumber = item.oldPosition.page + 1;

          pdfViewer.onePageRendered.then(function () {
            // console.log('旧文档跳转',{
            //   pageNumber: item.oldPosition.page + 1,
            //   destArray: [null, { name: "XYZ" }, 0, pageY, 0.75], // 使用null以滚动到页面顶部
            // });
            pdfViewer.scrollPageIntoView({
              pageNumber: item.oldPosition.page + 1,
              destArray: [null, { name: "XYZ" }, 0, pageY, 0.75], // 使用null以滚动到页面顶部
            });
          });
        }
      } else {
        console.error("PDF.js is not loaded yet.");
      }
    },
    newToPage(item, index) {
      this.active = index;
      var iframe = document.getElementById("newFile");
      // 访问 iframe 的内容窗口
      var iframeContentWindow = iframe.contentWindow;

      // 确保 iframe 已经加载完成
      if (iframeContentWindow.PDFViewerApplication) {
        iframeContentWindow.PDFViewerApplication.page =
          item.newPosition.page + 1; // pdf.js 是从第一页开始计数的

        if (item.oldPosition.pageHeight && item.oldPosition.y) {
          let pageY = item.newPosition.pageHeight - item.newPosition.y + 100;
          var pdfViewer = iframeContentWindow.PDFViewerApplication.pdfViewer;
          pdfViewer.currentPageNumber = item.newPosition.page + 1;
          pdfViewer.onePageRendered.then(function () {
            // console.log('新文档跳转',{
            //   pageNumber: item.newPosition.page + 1,
            //   destArray: [null, { name: "XYZ" }, 0, pageY, 0.75], // 使用null以滚动到页面顶部
            // });
            pdfViewer.scrollPageIntoView({
              pageNumber: item.newPosition.page + 1,
              destArray: [null, { name: "XYZ" }, 0, pageY, 0.75], // 使用null以滚动到页面顶部
            });
          });
        }
      } else {
        console.error("PDF.js is not loaded yet.");
      }
    },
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
      let id = this.getQueryVariable("id");
      let cr = window.sessionStorage.getItem(id);
      if (!cr) {
        this.$message.error("查询比对结果失败，请重新比对");
        return;
      }
      this.compareResult = JSON.parse(cr);
      this.src1 =
        "/pdfViewer/web/viewer.html?file=" +
        encodeURIComponent(this.compareResult.destOld);
      this.src2 =
        "pdfViewer/web/viewer.html?file=" +
        encodeURIComponent(this.compareResult.destNew);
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
  cursor:pointer;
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
