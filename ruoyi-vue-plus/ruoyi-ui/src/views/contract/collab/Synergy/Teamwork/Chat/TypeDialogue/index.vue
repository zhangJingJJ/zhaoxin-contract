<template>
  <div class="dialogue" :class="mode=='left'?'dialogue-left':'dialogue-right'">
    <el-avatar v-if="mode=='left'"> {{ value.userName }}</el-avatar>
    <div class="dialogue-content">
      {{ value.content }}
    </div>
    <el-avatar v-if="mode=='right'"> {{ value.userName }}</el-avatar>
  </div>
</template>
<script>
export default {
  name: 'TypeDialogue',
  props: {
    mode: {
      type: String,
      default: 'right'
    },
    value: {
      type: Object,
      default: {
        content: '',
        userName: ''
      }
    }
  },
  data() {
    return {

    }
  }
}
</script>
<style lang="scss" scoped>
$class-prefix: "dialogue";
.#{$class-prefix} {
  display: flex;
  padding: 10px;
  &-content {
    padding: 10px;
    background: #fff;
    border-radius: 8px;
    border: 1px solid #eee;
    max-width: 85%;
  }
}

.#{$class-prefix}-left {
  .dialogue-content {
    background: #1890ff;
    margin-left: 10px;
    color: #fff;
  }
}
.#{$class-prefix}-right {
  justify-content: flex-end;
  .dialogue-content {
    margin-right: 10px;
  }
}

</style>
