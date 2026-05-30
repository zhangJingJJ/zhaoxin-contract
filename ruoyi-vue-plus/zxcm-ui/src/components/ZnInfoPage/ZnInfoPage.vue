<template>
  <div class="zn-info-page">
    <transition name="el-fade-in">
      <div v-if="visible" class="Jpreview-main">
        <div class="zn-info-page-header" :style="{borderBottom:tabs.length?'':'1px solid #eee'}">
          <div class="zn-info-page-header-title" style="min-height: 32px;display: flex;flex-direction: column;justify-content: center;">
            <slot name="title">
              <div>{{ title }}</div>
              <div v-if="subTitle" style="color: #999;">{{ subTitle }}</div>
            </slot>
          </div>
          <div class="btns" style="display: flex;align-items: center;">
            <slot name="action" />
            <el-button size="small" style="margin-left: 10px;" @click="goBack()">返回</el-button>
          </div>
        </div>
        <div v-if="tabs.length">
          <el-tabs v-model="tabsActive" @tab-click="onTab">
            <el-tab-pane v-for="(item,index) in tabs" :key="index" :label="item.name" :disabled="item.disabled" :name="item.key" />
          </el-tabs>
        </div>
        <div class="body" style="overflow: auto;height: 100%">
          <slot />
        </div>
      </div>
    </transition>
  </div>
</template>
<script>
export default {
  name: 'ZnInfoPage',
  components: { },
  props: {
    title: {
      type: String,
      default: ''
    },
    subTitle: {
      type: String,
      default: ''
    },
    active: {
      type: String || Number,
      default: '1'
    },
    tabs: {
      type: Array,
      default: () => [
        { key: '1', name: '合同信息' },
        { key: '2', name: '履约计划' },
        { key: '3', name: '合同正文' }
      ]
    },
    visible: {
      type: Boolean,
      default: false
    }
  },
  data() {
    return {
      tabsActive: ''
    }
  },
  watch: {
    active(newValue, oldValue) {
      this.tabsActive = newValue
    }
  },
  mounted() {
    if (this.tabs.length) {
      this.tabsActive = this.tabs[0].key
    }
  },
  methods: {
    onTab({ index }) {
      this.$emit('tab-click', { index, ...this.tabs[index] })
    },
    goBack() {
      this.$emit('close')
      // this.visible=false
    }
  }
}
</script>

<style lang="scss" scoped>
$class-prefix: "zn-info-page";
.#{$class-prefix} {
  &-header{
    padding:10px;
    display: flex;
    align-items: center;

  }
}
::v-deep  {
  .el-tabs__nav-wrap::after {
    height: 1px;
    background-color:#eee;
  }
  .el-tabs__nav-wrap {
    padding: 0 10px;
  }
  .el-tabs__header {
    margin-bottom: 0!important;
  }
}
</style>
