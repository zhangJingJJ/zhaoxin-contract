<template>
  <div class="zn-clause-editor" style="display: flex;width: 900px;margin:  auto;border: 1px solid #eeee;">
    <div style="flex: 1;">
      <div style="padding: 10px;border-bottom: 1px solid #eeeeee;background: #f9f9f9;line-height: 1.5;">编辑条款</div>

      <el-input
        style="font-size: 14px!important;border: none;line-height: 1.8"
        :spellcheck="false"
        :autosize="{ minRows: 8, maxRows: 100 }"
        type="textarea"
        placeholder="请输入内容"
        :value="textarea"
        @input="onValue"
      />
    </div>

    <div style="flex: 1;border-left: 1px solid #eeeeee;">
      <div style="padding: 10px;border-bottom: 1px solid #eeeeee;background: #f9f9f9;line-height: 1.5;">预览效果</div>
      <div :spellcheck="false" style="padding: 10px;line-height: 1.8;text-align: justify;" v-html="toHtml(textarea)" />
    </div>
  </div>
</template>

<script>
// 这里可以导入其他文件（比如：组件，工具 js，第三方插件 js，json 文件，图片文件等等）
// 例如：import  《组件名称》  from '《组件路径》 ';

export default {
  // import 引入的组件需要注入到对象中才能使用
  components: {},
  props: {
    value: {
      type: String,
      default: ''
    }
  },
  data() {
    // 这里存放数据
    return { textarea: undefined }
  },
  // 计算属性 类似于 data 概念
  computed: {
  },
  // 监控 data 中的数据变化
  watch: {
    value: {
      immediate: true,
      handler(newValue, oldValue) {
        if (newValue !== oldValue) {
          this.textarea = newValue
        }
      }
    }
  },
  // 生命周期 - 创建完成（可以访问当前this 实例）
  created() {
  },
  // 生命周期 - 挂载完成（可以访问 DOM 元素）
  mounted() {
  },
  beforeCreate() {
  },
  beforeMount() {
  }, // 生命周期 - 挂载之前
  beforeUpdate() {
  }, // 生命周期 - 更新之前
  updated() {
  }, // 生命周期 - 更新之后
  beforeDestroy() {
  }, // 生命周期 - 销毁之前
  destroyed() {
  }, // 生命周期 - 销毁完成
  activated() {
  },
  // 方法集合
  methods: {
    // this.$emit('input',textarea)
    onValue(v) {
      this.$emit('input', v)
    },
    toHtml(str = '') {
      if (!str) return ''
      let res = str.replace(/[\r\n]/g, '<br/>');
      res = res.replace(/(\[(_)+\])/g, (e) => {
        let name = Math.random().toString(36).slice(-8)
        return `<input type="text" name="${name}" value="" autocomplete="off" style="width: ${e.length * 8}px;border:none;border-bottom: 1px solid #d43f3a;background: transparent;display: inline-block;"  >`
      })
      return res
    }
  } // 如果页面有 keep-alive 缓存功能,这个函数会触发
}
</script>

<style lang="scss" scoped>
.zn-clause-editor ::v-deep{
  .el-textarea__inner:focus,textarea {
    border: none;
    line-height: 1.8;
    text-align: justify;
  }
  input:focus-visible,input:focus {border: none; border-bottom: 1px solid red;}
  input{
    border: none;
    border-bottom: 1px solid red;
  }
  input,select,option,textarea  {
    outline:none;
  }
}

</style>
