<template>
  <div>
    <fm-generate-form ref="generateForm" :data="jsonData" :print-read="printRead" />
    <!-- <fm-making-form
      ref="makingForm"
      clearable
      upload
      preview
      generate-code
      generate-json
      :global-config="globalConfig"
      style="height: 700px;"
    >
    </fm-making-form> -->
  </div>
</template>
<script>
export default {
  data() {
    return {
      printRead: false,
      globalConfig: {
        // 可以将表单预设的样式放入到设计器中
        styleSheets: '.a .el-form-item__label{color: red;}'
      },
      jsonData: {
        list: [],
        config: {
          ui: 'element',
          customClass: ''
        }
      },
      row: {},
      // 表单数据
      value: {},
      // 表单生成规则
      rule: [],
      // 组件参数配置
      option: {
        form: {
          labelPosition: 'top'
        },
        row: {
          gutter: 20
        },
        submitBtn: {
          show: false
        }
      }
    }
  },
  methods: {
    init(row) {
      this.row = row
      this.jsonData = row.formArray
      this.$nextTick(() => {
        this.$refs.generateForm.refresh()
      })
    },
    setDisabled(isDisabled) {
      this.printRead = isDisabled
    },
    setData(data) {
      this.$refs.generateForm.setData(data)
    },
    // 获取到用户填写的数据
    getData() {
      this.$refs.generateForm.getData()
    },
    // 返回数据设置
    getForm() {
      const resultForm = Object.assign(this.row, { formArray: {}})
      return resultForm
    },
    // 验证表单
    isValidate(method) {
      this.$refs.generateForm.getData(validate).then((data) => {
        method(true)
      })
    }
  }
}
</script>
