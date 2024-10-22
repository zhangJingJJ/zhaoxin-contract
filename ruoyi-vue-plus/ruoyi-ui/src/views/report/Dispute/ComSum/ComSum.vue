<template>
  <div style="padding: 16px;background: #fff;box-sizing: border-box;">
    <div style="height: 180px;justify-content: center;display: flex;flex-direction: column;align-items: center;border:1px solid #0a84ff;border-radius: 10px;">
      <div
        style="font-family: 'Arial Negreta', 'Arial Normal', 'Arial', sans-serif;
    font-weight: 700;
    font-style: normal;
    font-size: 36px;margin-bottom: 5px;"
      >{{ value }}%</div>
      <div>{{ label }}</div>
    </div>
  </div>
</template>
<script>
export default {
  props: ['value', 'label'],
  data() {
    return {}
  }
}
</script>
