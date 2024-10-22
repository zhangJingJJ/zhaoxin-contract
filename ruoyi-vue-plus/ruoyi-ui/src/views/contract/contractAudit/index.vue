<template>
  <div class="Jcommon-layout" style="flex-direction: column">
    <el-tabs
      v-show="tabsShow"
      v-model="activeName"
      style="padding-left: 15px; padding-right: 15px; background-color: white"
    >
      <el-tab-pane label="合同审签跟踪" name="auditList" />
      <el-tab-pane label="变更单审签跟踪" name="changeList" >
         <span slot="label"> 变更单审签跟踪
          <el-badge v-if="changeCount>0" :value="changeCount" class="item" />
        </span>
      </el-tab-pane>
    </el-tabs>
    <auditList v-show="activeName == 'auditList'" ref="auditList" @hideTab="hideTab" @showTab="showTab" />
    <changeList v-show="activeName == 'changeList'" ref="changeList" @hideTab="hideTab" @showTab="showTab" @setCount="setChangeCount"/>
  </div>
</template>

<script>
import auditList from './auditList.vue'
import changeList from './changeList.vue'
export default {
  components: { auditList, changeList },
  data() {
    return {
      activeName: 'auditList',
      tabsShow: true,
      changeCount: 0,
    }
  },
  created() {

  },
  methods: {
    hideTab() {
      this.tabsShow = false
    },
    showTab() {
      this.tabsShow = true
    },
    setChangeCount(count){
      this.changeCount = count
    }
  }
}
</script>
