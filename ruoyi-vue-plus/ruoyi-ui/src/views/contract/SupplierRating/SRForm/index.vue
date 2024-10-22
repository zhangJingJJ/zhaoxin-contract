<template>
  <zn-modal ref="ZnModal" width="650px" title="供应商评价" @ok="onOk">
    <FormData ref="FormData" v-loading="loading" />
  </zn-modal>
</template>
<script>
import { putEvaluate } from '@/api/contract/supplier'

export default {
  components: {
    FormData: () => import('./FormData.vue')
  },
  props: {
    width: {
      type: String,
      default: '800px'
    }
  },
  data() {
    return {
      loading: false,
      dialogVisible: false
    }
  },
  methods: {
    open(row) {
      this.dialogVisible = true
      this.$refs.ZnModal.open()
      this.$nextTick(() => {
        this.$refs.FormData.setValue({ ...row })
      })
    },
    async onOk() {
      try {
        this.loading = true
        const data = await this.$refs.FormData.getValue()
        if (data) {
          await putEvaluate({ ...data })
          this.$message.success('评价成功！')
          this.$emit('refresh', true)
          this.$refs.ZnModal.close()
        }
      } finally {
        this.loading = false
      }
    }
  }
}
</script>
<style lang="scss" scoped></style>
