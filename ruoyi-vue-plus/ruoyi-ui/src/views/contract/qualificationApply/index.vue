<template>
  <div class="Jcommon-layout" style="flex-direction: column">
    <el-tabs
      v-model="activeName"
      style="padding-left: 15px; padding-right: 15px; background-color: white"
    >
      <el-tab-pane label="资质申请列表" name="borrowList"/>
      <el-tab-pane label="资质申请记录" name="historyList" />
    </el-tabs>
    <borrowList v-if="activeName == 'borrowList'" ref="borrowList"/>
    <historyList v-if="activeName == 'historyList'" ref="historyList" />
  </div>
</template>

<script>
import borrowList from './borrowList.vue'
import historyList from './historyList.vue'
export default {
  components: { borrowList, historyList },
  data() {
    return {
      activeName: 'borrowList',
      sealCount: 0,
      changeCount: 0
    }
  },
  created() {},
  methods: {
  }
}
</script>
