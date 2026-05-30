<template>
  <el-dialog
    class="zn-el-dialog"
    title="选择项目"
    :visible.sync="visible"
    width="1000px"
  >
    <div style="padding:10px;min-height: 400px;">
      <div style="font-size:14px;color:#000;margin-bottom:10px;">当前已选</div>
      <div style="border:1px solid #eee;height:70px;border-radius: 4px;background: #f9f9f9;overflow: auto" />
      <project />

    </div>
    <div style="border-top: 1px solid #eee;text-align: center;padding: 10px;">
      <el-button size="small" @click="visible = false">取 消</el-button>
      <el-button size="small" type="primary" @click="onOK">确定</el-button>
    </div>

  </el-dialog>
</template>

<script>
import project from './project/index.vue'
export default {
  name: 'ZnSelectItemsListModal',
  components: { project },
  data() {
    return {
      datas: { type: 'topic',
        title: '大河坎开始打',
        desc: '三大航空黑色柳丁哈萨克等哈手打',
        quote: '稍等哈力度偶的哦速度阿萨老大奶萨，多喝水快点哈看的华师大,如果 visible 属性绑定的变量位于 Vuex 的 store 内，那么 .sync 不会正常工作。此时需要去除 .sync 修饰符，同时监听 Dialog 的 open 和 close 事件，在事件回调中执行 Vuex 中对应的 mutation 更新 visible 属性绑定的变量的值', dateTime: '2023-09-07 16:11:22' },
      visible: false
    }
  },
  methods: {
    open() {
      this.visible = true
      // await request({
      //   url: '/conf/treeSelect/userSelect' ,
      //   method: 'get',
      // });
    },
    onOK() {
      this.visible = false
      this.$emit('change', [{ value: '212', label: 1233 }])
    },
    close(done) {
      done()
    }
  }
}
</script>
<style>
.el-dialog:not(.is-fullscreen) {
  margin-top: 16vh !important;
}
.zn-el-dialog .el-dialog__body {
  padding: 0px!important;
}
.el-dialog__header {
  padding: 10px!important;
  border-bottom: 1px solid #eee;
}
.el-dialog__headerbtn {
  top:13px
}
</style>
<style lang="scss" scoped>
.zn-chat-topic-quote {
  padding: 10px;
  background: #f9f9f9;
  text-align: justify;
}

</style>
