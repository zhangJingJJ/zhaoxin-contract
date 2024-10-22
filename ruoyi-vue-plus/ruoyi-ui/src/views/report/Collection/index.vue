<!--签定-->
<template>
  <div class="dashboard-editor-container">
    <el-row :gutter="5" style="margin-bottom: 5px;">
      <el-col :span="8">
        <R1C1 />
      </el-col>
      <el-col :span="8">
        <R1C2 />
      </el-col>
      <el-col :span="8">
        <R1C3 />
      </el-col>

    </el-row>
    <el-row :gutter="5" style="margin-bottom: 5px;">
      <el-col :span="16">
        <R2C1 />
      </el-col>
      <el-col :span="8">
        <R2C2 />
      </el-col>
    </el-row>
    <ContractList />
  </div>
</template>
<script>

import R1C1 from './R1C1'
import R1C2 from './R1C2'
import R1C3 from './R1C3'
import R2C1 from './R2C1'
import R2C2 from './R2C2'
import ContractList from './ContractList.vue'
export default {
  components: { R2C1, R2C2, R1C1, R1C2, R1C3, ContractList }
}
</script>

