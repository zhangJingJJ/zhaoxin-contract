<template>
  <el-row :gutter="10" class="dataBoard">
    <el-col
      v-for="(item, i) in menuList"
      :key="i"
      :span="6"
      class="dataBoard-item"
    >
      <el-card shadow="never">
        <div
          class="dataBoard-body"
          style="cursor: pointer"
          @click="toPage(item)"
        >
          <i
            :class="
              item.icon + ' dataBoard-body-item dataBoard-body-item' + (i + 1)
            "
          />
          <div class="text">
            <p class="num">{{ item.num }}</p>
            <p class="name">{{ item.fullName }}</p>
          </div>
        </div>
      </el-card>
    </el-col>
  </el-row>
</template>
<script>
export default {
  data() {
    return {
      menuList: []
    }
  },
  created() {},
  methods: {
    toPage(item) {
      // console.log(item)

      this.$router.push({ path: item.to, query: { filter: item.filter }})
    },
    initData(data) {
      this.menuList.push({
        fullName: '审批中的合同',
        num: data.auditCount,
        icon: 'icon-ym icon-ym-flowTodo',
        to: '/contract/contractAudit'

      })
      this.menuList.push({
        fullName: '履行中的合同',
        num: data.fulfilCount,
        icon: 'icon-ym icon-ym-flowMonitor',
        to: '/contract/contractTask',
        filter: '已生效'
      })

      this.menuList.push({
        fullName: '完结的合同',
        num: data.doneCount,
        icon: 'icon-ym icon-ym-flowDone',
        to: '/contract/contractTask',
        filter: '已结束'
      })
      this.menuList.push({
        fullName: '到期提醒',
        num: data.remindCount,
        icon: 'icon-ym icon-ym-generator-time',
        to: '/contract/contractRemind'
      })
    }
  }
}
</script>
<style lang="scss" scoped>
.dataBoard {
  height: 100%;
  overflow: hidden;
  .dataBoard-item {
    height: 100%;
  }
  ::v-deep .el-card {
    width: 100%;
    height: 100%;
    .el-card__body {
      padding: 0;
      height: 100%;
    }
  }
  .dataBoard-body {
    padding-left: 30px;
    height: 100%;
    display: flex;
    align-items: center;
    .dataBoard-body-item {
      width: 66px;
      height: 66px;
      margin-right: 16px;
      border-radius: 50%;
      text-align: center;
      line-height: 66px;
      font-size: 36px;
      flex-shrink: 0;
      &.dataBoard-body-item1 {
        background: #f2ebfb;
        color: #7b1ae1;
      }
      &.dataBoard-body-item2 {
        background: #edf8fe;
        color: #4ab8ff;
      }
      &.dataBoard-body-item4 {
        background: #fff7e4;
        color: #ff8b58;
      }
      &.dataBoard-body-item3 {
        background: #f0f5ff;
        color: #20a0ff;
      }
      &.dataBoard-body-item5 {
        background: #edf8fe;
        color: #4ab8ff;
      }
    }
    .text {
      display: inline-block;
      height: 56px;
      .num {
        font-size: 20px;
        line-height: 36px;
        margin: 0;
      }
      .name {
        font-size: 14px;
        color: #666;
        margin: 0;
      }
    }
  }
}
</style>
