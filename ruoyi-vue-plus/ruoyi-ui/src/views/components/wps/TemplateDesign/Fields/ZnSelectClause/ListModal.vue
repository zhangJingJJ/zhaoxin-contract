<template>
  <el-dialog
    class="zn-el-dialog"
    title="选择条款"
    :visible.sync="visible"
    :append-to-body="true"
    width="1000px"
  >
    <div style="padding:10px;min-height: 400px;">
      <project v-if="visible" ref="project" />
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
      selected: undefined,
      datas: {},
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
      //console.log(1111, this.$refs.project.getSelectData())
      this.$emit('change', [this.$refs.project.getSelectData()])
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
