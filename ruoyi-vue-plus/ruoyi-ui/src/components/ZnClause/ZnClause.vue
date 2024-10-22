<template>
  <div class="zn-clause">
    <p v-if="errMsg" style="color: red">{{ errMsg }}</p>

    <el-table :data="arrList" border style="width: 100%">
      <el-table-column :width="50" label="序号" align="center" type="index" />

      <el-table-column prop="clauseTypeName" label="条款类型" width="280" />
      <el-table-column prop="date" label="条款名" width="280">
        <template slot-scope="scope">
          <div v-if="readonly">
            {{ scope.row.select.clauseName }}
          </div>
          <el-select
            v-else
            v-model="scope.row.select"
            size="mini"
            value-key="id"
            @change="onTbale"
          >
            <el-option
              v-for="(item, index) in scope.row.selectOptions"
              :key="index"
              :value="{ ...item }"
              :label="item.clauseName"
            />
          </el-select>
        </template>
      </el-table-column>
      <el-table-column label="条款内容">
        <template slot-scope="scope">
          <el-input
            v-if="scope.row.clauseTypeCode.indexOf('DIY') > -1"
            v-model="scope.row.select.clauseContent"
            type="textarea"
            autosize
            :rows="4"
            @input="onTbale"
          />

          <ZnClauseContent
            v-else
            v-model="scope.row.select.clauseContent"
            :readonly="readonly"
          />
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>
<script>
import ZnClauseContent from './ZnClauseContent.vue'
export default {
  name: 'ZnClause',
  components: { ZnClauseContent },
  props: {
    value: {
      type: Array,
      default: []
    },
    readonly: {
      type: Boolean,
      default: false
    }
  },
  data() {
    return {
      errMsg: '',
      tableData: [
        {
          id: '',
          type: '租赁标的、租赁用途、配套设施',
          select: {},
          selectOption: [
            { id: '1', label: '条款名称', content: '<input>1111</input>' },
            { id: '2', label: '条款名称', content: '<input>1111</input>' },
            {
              id: '3',
              label: '条款名称',
              content:
                '111111111111<input style="border:none;border-bottom: 1px solid #eee;background: transparent;">1111</input>'
            }
          ]
        }
      ]
    }
  },
  // watch:{
  //   value:{
  //     immediate:true,
  //     handler(v){
  //
  //     }
  //   }
  // },
  computed: {
    arrList: {
      get() {
        let arr = []
        arr = this.value.map((item) => {
          if (!item.select) {
            item.select = {}
            if (item.selectOptions && item.selectOptions.length) {
              item.select = item.selectOptions[0]
            }
          }

          if (item.selectOptions.length) {
            item.selectOptions = item.selectOptions.map((opt) => {
              opt.clauseContent = this.isDiy(item)
                ? opt.clauseContent
                : this.toHtml(opt.clauseContent)
              return opt
            })
          }
          return item
        })
        return arr
      },
      set(v) {
        this.$emit('input', v)
      }
    }
  },
  mounted() {
    // let str='<div>dahskhskdhkda____</div>'
    // str = str.replace(/(_+)/g,(e)=>{
    //   return `<input style="width: ${e.length * 20}px" value="">`
    // })
  },
  methods: {
    isDiy(item) {
      return item.clauseTypeCode.indexOf('DIY') > -1
    },
    getValue() {
      this.errMsg = ''
      for (let i = 0; this.arrList.length > i; i++) {
        if (
          this.isDiy(this.arrList[i]) &&
          !this.arrList[i].select.clauseContent
        ) {
          this.errMsg = `第${i + 1}条款没有填写完整!`
          break
        }
        if (
          this.arrList[i].select &&
          this.arrList[i].select.clauseContent &&
          !this.isDiy(this.arrList[i])
        ) {
          const res =
            this.arrList[i].select.clauseContent.match(/value="(.*?)"/g)
          if (res.includes('value=""')) {
            this.errMsg = `第${i + 1}条款没有填写完整!`
            break
          }
        }
      }

      if (this.errMsg) {
        if (this.errMsg) this.$message.error(this.errMsg)
        return null
      }
      return this.arrList
    },
    toHtml(str = '') {
      if (!str) return ''
      let res = str.replace(/[\r\n]/g, '<br/>')
      res = res.replace(/(\[(_)+\])/g, (e) => {
        const name = Math.random().toString(36).slice(-8)
        return `<input type="text" name="${name}" value="" autocomplete="off" style="width: ${
          e.length * 8
        }px;border:none;border-bottom: 1px solid #d43f3a;background: transparent;display: inline-block;"  >`
      })
      return res
    },
    onTbale() {
      // this.$emit('input',this.value)
      // this.$emit('change',this.value)
    }
  }
}
</script>
<style lang="scss" scoped>
.zn-clause::v-deep {
  table td .el-textarea__inner {
    border: none !important;
    padding: 5px 0 !important;
  }
}
</style>
