<template>
  <el-card shadow="never">
    <div style="padding: 10px;">
      <el-statistic class="statistic-vertical" :formatter="formatter" group-separator="," :precision="2" :value="1218" :title="title" />
      <div style="display: flex;align-items: center;">
        <el-statistic class="statistic-level" group-separator="," :precision="2" :value.number="yoy" title="同比">
          <template slot="suffix">
            <i class="el-icon-top" style="color: #ff4949" />
          </template>
        </el-statistic>
        <el-statistic class="statistic-level" group-separator="," :precision="2" :value.number="ratio" title="环比">
          <template slot="suffix">
            <i class="el-icon-bottom" style="color: #ff4949" />
          </template>

        </el-statistic>

      </div>
      <el-statistic class="statistic-level" group-separator="," :precision="2" :value.number="preValue" :title="preTitle" />

    </div>
  </el-card>
</template>
<script>
export default {
  props: {
    title: {
      type: String,
      default: ''
    },
    total: {
      type: Number | String,
      default: 0
    },
    preTitle: {
      type: String,
      default: '履约合同数'
    },
    preValue: {
      type: Number | String,
      default: 0
    },
    yoy: {
      type: Number | String,
      default: 0
    },
    ratio: {
      type: Number | String,
      default: 0
    }
  },
  data() {
    return {

    }
  },
  methods: {
    formatter(v) {
      return '%'
    }
  }
}

</script>
<style lang="scss" scoped>
::v-deep{
  .statistic-vertical {
    display: flex;flex-direction: column;align-items: flex-start;
    .title{
      font-size: 14px;
    }
    .number{
      font-family: "Arial Negreta", "Arial Normal", Arial, sans-serif;
      font-weight: 700;
      font-style: normal;
      font-size: 32px;
      margin: 16px 0;

    }
  }
  .statistic-level {
    display: flex;
    align-items: center;
    margin-bottom: 5px;
    .head {
      margin: 0;
      margin-right:10px ;

    }
    .number,.title{
      font-size: 14px;
      margin: 0;
    }
  }
}
</style>
