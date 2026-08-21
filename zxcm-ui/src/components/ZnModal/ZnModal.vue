<template>
  <div>
    <el-dialog
      v-if="visible"
      ref="elDialog"
      v-bind="$attrs"
      :visible.sync="visible"
      :append-to-body="true"
      :modal-append-to-body="true"
      :close-on-click-modal="false"
      class="znModal"
      :style="{'--znModalPadding':bodyPadding,'--znModalHeght':height}"
      v-on="$listeners"
    >
      <slot slot="title" name="header">
        <div style="padding: 14px 12px;">{{ $attrs.title }}</div>
      </slot>
      <slot />
      <slot v-if="footer" slot="footer" name="footer" class="dialog-footer" v-bind="$scopedSlots">
        <el-button @click="onClose">取 消</el-button>
        <el-button type="primary" @click="onOk">确 定</el-button>
      </slot>
      <!--      <div v-if="!footer" style="margin-bottom: 10px;"></div>-->
    </el-dialog>
  </div>

</template>
<script>
export default {
  name: 'ZnModal',
  props: {
    footer: {
      type: Boolean,
      default: true
    },
    bodyStyle: {
      type: Object,
      default: () => { return {} }
    },
    height: {
      type: String,
      default: '80vh'
    },
    bodyHeght: {
      type: String,
      default: '70vh'
    },
    bodyPadding: {
      type: String,
      default: '16px 20px'
    }
  },
  data() {
    return {
      visible: false
    }
  },
  methods: {
    open() {
      this.visible = true
      return new Promise((resolve, reject) => {
        this.$nextTick(() => resolve(true))
      })
    },
    close() {
      this.visible = false
      this.$emit('close')
    },
    onClose() {
      this.$emit('close')
      this.visible = false
    },
    onOk() {
      this.$emit('ok')
    }
  }
}
</script>
<style lang="scss">
:root{
  --znModalPadding: 16px 20px;
  --znModalHeght:80vh;
}
.znModal {
.el-dialog {
  display: flex;
  flex-direction: column;
  height: var(--znModalHeght);
  position: relative;
  min-height:var(--znModalHeght);

}
  .is-fullscreen {
    height: 100vh;
  }
  .el-dialog__header {
    padding: 0!important;
  }
  .el-dialog:not(.is-fullscreen) {
    margin-top: 10vh!important;
  }
  .el-dialog__body {
    padding: var(--znModalPadding);
    //max-height: 70vh;
    flex:1;
    overflow: hidden;
    overflow-y: auto;
  }
  .el-dialog__footer {
    border-top: 1px solid #eeeeee;
    padding: 10px;
    text-align: center;
  }
}
</style>
