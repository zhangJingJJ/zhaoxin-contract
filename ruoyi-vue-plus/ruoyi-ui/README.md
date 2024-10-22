## 开发

```bash
# 克隆项目
git clone https://gitee.com/y_project/RuoYi-Vue

# 进入项目目录
cd ruoyi-ui

# 安装依赖
npm install

# 建议不要直接使用 cnpm 安装依赖，会有各种诡异的 bug。可以通过如下操作解决 npm 下载速度慢的问题
npm install --registry=https://registry.npm.taobao.org

# 启动服务
npm run dev
```

浏览器访问 http://localhost:80

## 发布

```bash
# 构建测试环境
npm run build:stage

# 构建生产环境
npm run build:prod
```

## 前端的消息功能 
更新待办任务
this.$EventBus.$emit("updateTipCount");
this.$EventBus.$on("updateTipCount", (data) => {
    //do something
});
beforeDestroy(){
    //移除监听事件
    this.$EventBus.$off("updateTipCount")
}

更新协同列表
const refreshChannel = new BroadcastChannel('refresh-channel')
refreshChannel.postMessage('collateUpdate')

更新审批列表数据
this.$EventBus.$emit("listUpdate");
this.$EventBus.$on("listUpdate", (data) => {
    //do something
});
beforeDestroy(){
    //移除监听事件
    this.$EventBus.$off("listUpdate")
}

点击面包屑刷新页面
this.$EventBus.$emit("reloadPage");
this.$EventBus.$on("reloadPage", (data) => {
    //do something
});
beforeDestroy(){
    //移除监听事件
    this.$EventBus.$off("reloadPage")
}

