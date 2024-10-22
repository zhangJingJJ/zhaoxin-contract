<template>
  <div>

    <ZnSignsEntity
      ref="ZnSignsEntity"
      v-model="info.sign"
      :readonly="readonly"
    />
  </div>
</template>
<script>
import ZnSignsEntity from '@/components/ZnSignsEntity/ZnSignsEntity.vue'
export default {
  name: 'ContractDraftEdit',
  components: { ZnSignsEntity },
  data() {
    return {
      info: {
        clauses: [],
        formJson: {},
        showCount: 2,
        base: {},
        sign: { sfs: [], cfs: [] }
      },
      readonly: false
    }
  },
  methods: {
    getValue() {
      this.$refs.ZnSignsEntity.getValue()
      return this.info.sign
    },
    getValueNoCheck() {
      return this.info.sign
    },
    setValue(sign) {
      this.info.sign = sign
    },
    setReadonly(readonly) {
      this.readonly = readonly
    }
  }
}
</script>

<style scoped>
/* .box {
  display: flex; align-items: center; justify-content: space-between;
  margin-left: -8px;
  margin-right: -8px;
}
.box-item {

  display: flex;
  align-items: center;
  width: 49%;

  border-left: 1px solid rgb(153, 153, 153);
  border-right: 1px solid rgb(153, 153, 153);
  border-top: 1px solid rgb(153, 153, 153);
} */
.box-item {
  padding: 10px;
}

.el-row {
  display: flex;
  justify-content: space-between;
}
.el-col-12 {
  width: 49%;
  border-left: 1px solid rgb(153, 153, 153);
  border-right: 1px solid rgb(153, 153, 153);
  border-top: 1px solid rgb(153, 153, 153);
}

.border-bottom {
  border-bottom: 1px solid rgb(153, 153, 153);
}
</style>
