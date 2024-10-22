<template>
  <div class="zn-chat-desc">{{ value.content }}</div>
</template>
<script>
export default {
  name: 'TypeSystem',
  props: {
    value: {
      type: Object,
      default: {
        text: '',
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
.zn-chat-desc {
  color: #333;
  text-align: center;
  margin-top: 10px;
  font-size: 12px;
  background: #eee;
  width: 200px;
  margin: 10px auto;
  padding: 5px;
  border-radius: 8px;
}
</style>
