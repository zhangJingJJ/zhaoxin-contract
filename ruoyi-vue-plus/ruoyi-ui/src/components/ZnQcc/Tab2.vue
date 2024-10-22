<template>
  <div v-loading="loading" style="padding: 10px 10px">
    <el-table :data="form.bzxrJsonObject" border stripe size="mini">
      <el-table-column label="序号" type="index" width="50" />
      <el-table-column label="立案日期" prop="caseCreateTime">
        <template slot-scope="scope">
          {{ parseTime(scope.row.caseCreateTime, "{y}-{m}-{d}") }}
        </template>
      </el-table-column>
      <el-table-column label="案号" prop="caseCode" />
      <el-table-column label="执行金额" prop="execMoney" />
      <el-table-column label="执行法院" prop="execCourtName" />
    </el-table>
  </div>
</template>
<script>
export default {
  name: 'ZnQccTab2',
  props: ['keyword', 'form'],
  data() {
    return {
      loading: false,
      arrList: []
    }
  }
}
</script>
