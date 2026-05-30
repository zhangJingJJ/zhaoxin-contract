<template>
  <div class="Jcommon-layout-main Jflex-main" style="min-height:300px;display:flex;">
    <JTable :data="list" style="width:100%">
      <el-table-column v-if="false" label="活动ID" align="center" prop="activityId" width="60" />
      <el-table-column label="任务名称" align="center" prop="taskName" width="140" />
      <!-- <el-table-column label="办理人账号" align="center" prop="userId" width="90" /> -->
      <el-table-column label="办理人" align="center" prop="userName" width="120" />
      <el-table-column label="备注" align="center" prop="fullMsg" />
      <el-table-column label="处理时间" align="center" prop="time" width="170">
        <template slot-scope="scope">
          {{ parseTime(scope.row.time) }}
        </template>
      </el-table-column>
    </JTable>
    <div style="min-height:50px;" />
  </div>
</template>

<script>
export default {
  name: 'RecordList',
  props: {
    list: { type: Array, default: [] },
    endTime: { type: Number, default: 0 }
  }
}
</script>
