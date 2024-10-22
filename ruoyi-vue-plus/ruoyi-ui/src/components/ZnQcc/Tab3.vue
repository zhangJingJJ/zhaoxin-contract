<template>
  <div v-loading="loading" style="padding:10px 10px;">

    <el-table :data="form.sxrJsonObject" border stripe size="mini">
      <el-table-column label="序号" type="index" width="50" />
      <el-table-column label="立案日期" prop="regdate">
        <template slot-scope="scope">
          {{ parseTime(scope.row.regdate, "{y}-{m}-{d}") }}
        </template>
      </el-table-column>
      <el-table-column label="案号" prop="casecode" />
      <el-table-column label="执行依据文号" prop="gistid" />
      <el-table-column label="执行法院" prop="courtname" />
      <el-table-column label="失信行为" prop="disrupttypename" />
      <el-table-column label="履行情况" prop="performance" />
      <el-table-column label="发布日期" prop="publishdate">
        <template slot-scope="scope">
          {{ parseTime(scope.row.publishdate, "{y}-{m}-{d}") }}
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>
<script>

export default {
  name: 'ZnQccTab3',
  props: ['keyword', 'form'],
  data() {
    return {
      loading: false
    }
  }

}
</script>
