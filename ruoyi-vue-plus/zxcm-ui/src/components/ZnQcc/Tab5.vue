<template>
  <div v-loading="loading" style="padding: 10px 10px">
    <el-table :data="form.dyJsonObject" border stripe size="mini">
      <el-table-column label="序号" type="index" width="50" />
      <el-table-column label="登记日期" prop="baseInfo.regDate" />
      <el-table-column
        label="登记编号"
        prop="baseInfo.regNum"
      />
      <el-table-column label="抵押物名称" prop="regNum">
        <template slot-scope="scope">
          {{ getGoodNames(scope.row) }}
        </template>
      </el-table-column>
      <el-table-column
        label="被担保债权种类"
        prop="baseInfo.type"
      />
      <el-table-column
        label="被担保债权数额"
        prop="baseInfo.amount"
      />
      <el-table-column label="抵押权人" prop="peopleName">
        <template slot-scope="scope">
          {{ getPeopleNames(scope.row) }}
        </template>
      </el-table-column>
      <el-table-column
        label="登记机关"
        prop="baseInfo.regDepartment"
      />
    </el-table>
  </div>
</template>
<script>
export default {
  name: 'ZnQccTab5',
  props: ['keyword', 'form'],
  data() {
    return {
      loading: false
    }
  },
  methods: {
    getPeopleNames(row) {
      const names = []
      row.peopleInfo.forEach((item) => {
        names.push(item.peopleName)
      })
      return names.join(',')
    },
    getGoodNames(row) {
      const names = []
      row.pawnInfoList.forEach((item) => {
        names.push(item.pawnName)
      })
      return names.join(',')
    }
  }
}
</script>
