<template>
  <div class="zn-clause-content" @change="handleChange" v-html="content" />
</template>
<script>

import debounce from 'lodash.debounce'

export default {
  name: 'ZnClauseContent',
  props: {
    readonly: {
      type: Boolean,
      default: true
    },
    value: {
      type: String,
      default: ''
    }
  },
  data() {
    return {
      content: ''
    }
  },
  watch: {
    value: {
      handler(v) {
        this.$nextTick(() => {
          if (v !== this.$el.innerHTML) {
            this.content = this.getContent(this.value)
          }
        })
      },
      immediate: true
    }
  },
  methods: {
    setValue() {
      this.content = this.getContent(this.value)
    },
    getValue(v) {
      return this.content
    },
    getContent(html) {
      if (html && this.readonly) {
        // autocomplete="off"
        html = html.replace(/value="(.*?)"/g, 'value="$1" readonly')
      }
      return html
    },
    handleChange() {
      // 对value属性的改变，不会改变浏览器已渲染的 value ，需要通过JS 获取 或设置才会变化
      // 先加载静态内容，在动态刷新，而动态刷新不影响文档的静态内容
      const inputs = this.$el.querySelectorAll(`input`)
      if (inputs.length) {
        for (let i = 0; i < inputs.length; i++) {
          inputs[i].setAttribute('value', inputs[i].value)
        }
      }
      this.$emit('input', this.$el.innerHTML)
    }
    // handleSearch: debounce(
    //   function(value = '') {
    //
    //
    //       // 对value属性的改变，不会改变浏览器已渲染的 value ，需要通过JS 获取 或设置才会变化
    //       // 先加载静态内容，在动态刷新，而动态刷新不影响文档的静态内容
    //       const inputs =  this.$el.querySelectorAll(`input`)
    //       if(inputs.length){
    //         for (let i=0;i<inputs.length;i++){
    //           inputs[i].setAttribute('value',inputs[i].value)
    //         }
    //       }
    //       this.$emit('input',this.$el.innerHTML)
    //
    //   },
    //   350,
    //   { maxWait: 1000 }
    // ),

  }
}
</script>
<style lang="scss" scoped>
.zn-clause-content {
::v-deep{
  input {
    border:none;
    border-bottom: 1px solid #d43f3a;
    background: transparent;
    display: inline-block;
  }
  input:focus-visible{
    border-bottom-color: #0a84ff;
  }
  input:focus-visible {
    outline: unset;
  }
  input[readonly]{
    //border-bottom-color: #eee!important;
    //color: #0a84ff;
  }
}
}

</style>
