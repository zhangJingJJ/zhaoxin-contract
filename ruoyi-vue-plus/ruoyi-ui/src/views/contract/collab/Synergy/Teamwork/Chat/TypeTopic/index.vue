<template>
  <div class="zn-chat-topic">
    <div class="zn-chat-topic-title">{{ value.title }}</div>
    <div class="zn-chat-topic-desc">{{ value.desc }}</div>
    <div class="zn-chat-topic-quote">{{ value.quote||'无引用文本' }}</div>
  </div>
</template>
<script>
export default {
  name: 'TypeTopic',
  props: {
    value: {
      type: Object,
      default: {}
    }
  }
}
</script>
<style lang="scss" scoped>
.zn-chat-topic {
  width: 90%;
  margin: 10px auto;
  border: 1px solid #eee;
  background: #fff;

  &-title {
    border-bottom: 1px solid #eee;
    padding: 8px 10px;
    font-weight: 700;
    font-size: 12px;
  }

  &-desc {
    padding: 10px 10px 0 10px;
    font-size: 12px;
  }

  &-quote {
    padding: 10px;
    font-size: 12px;
    background: #f9f9f9;
    width: 95%;
    margin: 10px auto;
  }
}
</style>
