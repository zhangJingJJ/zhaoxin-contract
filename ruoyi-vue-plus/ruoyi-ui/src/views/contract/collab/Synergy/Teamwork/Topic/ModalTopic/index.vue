<template>
  <el-dialog
    :title="info.title"
    :visible.sync="visible"
    width="500px"
  >
    <div style="height: 400px;padding: 16px 0;overflow: auto;">
      <div class="zn-chat-topic">
        <div class="zn-chat-topic-desc" style="margin-bottom: 10px;">{{ info.desc }}</div>
        <div class="zn-chat-topic-quote" style="border-radius: 5px;">{{ info.quote||'暂无引用文本' }}</div>
      </div>
    </div>

  </el-dialog>
</template>

<script>
export default {
  name: 'ModalTopic',
  data() {
    return {
      info: {
        type: '',
        title: '',
        desc: '',
        quote: '',
        dateTime: ''
      },
      visible: false
    }
  },
  methods: { open(data) {
    this.info = { ...data }
    this.visible = true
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
.el-dialog__body {
  padding: 10px 20px!important;
}
</style>
<style lang="scss" scoped>
.zn-chat-topic-quote {
  padding: 10px;
  background: #f9f9f9;
  text-align: justify;
}

</style>
