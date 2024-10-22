<template>
  <div>
    <el-cascader
      v-bind="$attrs"
      :value="value"
      :options="cascaderOptions"
      :props="cascaderProps"
      :filterable="true"
      :show-all-levels="true"
      style="width: 100%"
      placeholder="请选择..."
      v-on="$listeners"
    />
  </div>
</template>
<script>
import { getTreeSelectDept } from '@/api/report/index'

export default {
  name: 'ComSelectDept',
  props: ['value'],
  data() {
    return {
      cascaderValue: [],
      cascaderProps: {
        value: 'id',
        label: 'name',
        children: 'children',
        disabled: 'disabled'
      },
      cascaderOptions: []
    }
  },
  mounted() {
    this.getTreeselect()
  },
  methods: {
    getValue(pop = false) {
      if (!pop) return this.value || []
      return this.value.length ? this.value[this.value.length - 1] : undefined
    },
    /** 查询部门下拉树结构 */
    getTreeselect() {
      getTreeSelectDept({onlyDept:'true'}).then(({ data }) => {
        this.cascaderOptions = data
      })
    }
  }
}
</script>
