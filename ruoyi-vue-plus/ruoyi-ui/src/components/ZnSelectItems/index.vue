<template>
  <div>
    <el-select ref="elSelects" :value="showVal" placeholder="请选择" @focus="onFocusSelect">
      <el-option
        v-for="item in options"
        :key="item.clauseCode"
        :label="item.clauseName"
        :value="item.clauseCode"
      />
    </el-select>
    <ListModal ref="ListModal" @change="onChangeListModal" />
  </div>
</template>
<script>
import ListModal from './ListModal.vue'

export default {
  name: 'ZnSelectItems',
  components: { ListModal },
  props: {
    value: {
      type: String | Number | null | Array | Object,
      default: ''
    }
  },
  data() {
    return {
      options: []
    }
  },
  computed: {
    showVal() {
      return this.value
    }
  },
  methods: {
    onChangeListModal(data) {
      this.options = [data]
      const ids = data.map(item => item.value)
      this.$nextTick(() => {
        this.$emit('input', ids)
      })
    },
    onFocusSelect() {
      this.$refs.ListModal.open()
      this.$refs.elSelects.blur()
    }
  }

}
</script>
