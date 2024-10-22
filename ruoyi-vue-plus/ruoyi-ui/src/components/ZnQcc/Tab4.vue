<template>
  <div v-loading="loading" style="padding:10px 10px;">

    <el-table :data="form.wfxxJsonObject" border stripe size="mini">
      <el-table-column label="序号" type="index" width="50" />
      <el-table-column label="公布日期" prop="putDate">
        <template slot-scope="scope">
          {{ parseTime(scope.row.putDate, "{y}-{m}-{d}") }}
        </template>
      </el-table-column>
      <el-table-column label="行政处罚内容" prop="putReason" />
      <el-table-column label="决定机关" prop="putDepartment" />
    </el-table>
  </div>
</template>
<script>
export default {
  name: 'ZnQccTab4',
  props: ['keyword', 'form'],
  data() {
    return {
      loading: false
    }
  }
}
</script>
