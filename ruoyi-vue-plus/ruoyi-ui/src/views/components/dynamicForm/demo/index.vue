<template>
  <el-form ref="form" :model="form" label-width="80px" :disabled="disabled">
    <el-form-item label="活动名称">
      <el-input v-model="form.name" />
    </el-form-item>
    <el-form-item label="活动区域">
      <el-select v-model="form.region" placeholder="请选择活动区域">
        <el-option label="区域一" value="shanghai" />
        <el-option label="区域二" value="beijing" />
      </el-select>
    </el-form-item>
  </el-form>
</template>

<script>
export default {
  data() {
    return {
      disabled: false,
      form: {
        name: '',
        region: ''
      }
    }
  },
  methods: {
    isValidate() {
      this.$refs['form'].validate((valid) => {
        if (valid) {
          return true
        } else {
          return false
        }
      })
    },
    getData() {
      return this.form
    },
    setDisabled() {
      this.disabled = true
    }
  }
}
</script>
