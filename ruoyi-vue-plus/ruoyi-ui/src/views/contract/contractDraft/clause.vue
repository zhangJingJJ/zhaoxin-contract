<template>
  <div>
    <h3 v-show="info.clause.length>0">条款信息</h3>
    <div v-show="info.clause.length>0" style="margin: 10px">
      <ZnClause
        ref="ZnClause"
        v-model="info.clause"
        :readonly="readonly"
      />
    </div>
  </div>
</template>
<script>
import ZnClause from '@/components/ZnClause/ZnClause.vue'
import { tempalteCluases } from '@/api/contract/wordEditor.js'
export default {
  name: 'ClauseEdit',
  components: { ZnClause },
  data() {
    return {
      info: {
        clause: [],
        formJson: {},
        base: {},
        sign: { sf: {}, cfs: [] },
        file: { needAttachs: [], otherAttachs: [] }
      },
      readonly: false
    }
  },
  mounted() {},
  methods: {
    async getClause(templateId) {
      if (this.info.clause.length == 0) {
        const data = tempalteCluases(templateId).then((response) => {
          this.info.clause = response.data
        })
      }
      return this.info.clause
    },
    getValue() {
      return this.info.clause
    },
    setValue(clause) {
      this.info.clause = clause
    },
    setReadonly(readonly) {
      this.readonly = readonly
    }
  }
}
</script>

<style lang="scss" scoped>
h3 {
  background-color: rgba(249, 249, 249, 1);
  color: #409eff;
  font-size: 14px;
  font-weight: 700;
  height: 40px;
  line-height: 40px;
  padding-left: 10px;
}
</style>
