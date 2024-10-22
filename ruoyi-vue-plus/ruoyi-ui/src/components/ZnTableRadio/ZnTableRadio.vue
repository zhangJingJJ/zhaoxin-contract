<template>
  <div>
    <el-table
      ref="singleTable"
      v-bind="$attrs"
      border
      size="mini"
      highlight-current-row
      v-on="$listeners"
      @row-click="onRows"
    >
      <el-table-column width="35">
        <template slot-scope="scope">
          <el-radio v-model="radioRow" :label="scope.row">
            <span style="display: none">是否选中</span>
          </el-radio>
        </template>
      </el-table-column>
      <slot />
    </el-table>
    <div v-show="isShowPage" style="display: flex;justify-content: end;align-items: center;padding: 10px 0;">
      <el-pagination
        v-if="query.total"
        :current-page="query.page"
        :page-sizes="pageSizes"
        :page-size="query.pageSize"
        layout="total, sizes, prev, pager, next, jumper"
        :total="query.total"
        @size-change="onPageChange($event,'size')"
        @current-change="onPageChange($event,'current')"
      />
    </div>
  </div>

</template>

<script>
export default {
  props: {
    isShowPage: {
      default: true
    },
    pageSizes: {
      type: Array,
      default() {
        return [15, 50, 100, 200]
      }
    },
    query: {
      type: Object,
      default() {
        return {
          page: 1,
          pageSize: 2,
          total: 0
        }
      }
    },
    value: {
      type: Object,
      default() {
        return {

        }
      }
    }
  },
  data() {
    return {
      pageSize: 10,
      radioRow: {}
    }
  },
  watch: {
    value: {
      immediate: true,
      handler(v) {
        this.setSelect(v)
      }
    }
  },
  mounted() {
    // if(this.query.pageSize){
    //   this.pageSize =this.query.pageSize
    // }
    // console.log(this.$options.data())
  },
  methods: {
    onPageChange(size, type) {
      let qs = { ...this.query }
      qs = type == 'size' ? { ...qs, pageNum: 1, pageSize: size } : { ...qs, pageNum: size }
      this.$emit('update:query', qs)
      this.$emit('changePage', qs)
    },
    setSelect(row) {
      this.radioRow = row
    },
    // onRadio(row) {
    //   this.radioRow = row
    //   this.$emit('input',row)
    //   this.$emit('radio-select',row)
    // },
    onRows(row, c, e) {
      if (e.target.tagName === 'INPUT') return
      this.radioRow = row
      this.$emit('input', row)
      this.$emit('radio-select', row)
    },
    getSelectRow() {
      return this.radioRow
    }
  }
}
</script>
