<template>
<el-dialog title="文档比对"
    :visible.sync="dialogVisible1"
    width="100%" append-to-body fullscreen>
  <iframe :src="src" frameborder="0" width="100%" style="height:calc(100vh - 60px)"></iframe>
</el-dialog>
</template>

<script>
export default {
  data() {
    return {
      // 确保属性名与模板中使用的一致
      dialogVisible1: false,
      src: '' // 用于存储iframe的src属性值
    };
  },
  methods: {
    openDialog(toUrl) {
      this.dialogVisible1 = true; // 打开弹窗
      this.src = toUrl; // 设置iframe的src属性
    }
  }
}
</script>
<style scoped>
::v-deep .el-dialog__body {
  padding: 0;
}
</style>