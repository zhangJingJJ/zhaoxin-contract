<template>
  <div class="template-editor">
    <div class="header">
      <div>
        <el-tag style="margin-right: 10px">格式</el-tag>
        <span>当前文本：{{ curFile.name }}【正文】</span>
      </div>
      <div>
        <el-button
          size="small"
          style="border-color: #46a6ff; color: #46a6ff; font-size: 13px"
          :loading="!pluginLoaded"
          @click="onSave"
        >
          <i class="el-icon-document" style="font-size: 14px" />
          保存</el-button>
        <el-button style="font-size: 13px" size="small" @click="onClose">
          <i class="el-icon-circle-close" style="font-size: 14px" />
          关闭</el-button>
      </div>
    </div>
    <div class="body">
      <OnlyOffice
        ref="onlyoffice"
        style="flex: 1"
        @pluginLoaded="pluginLoadedFunction"
      />
      <Fields ref="fields" />
    </div>
  </div>
</template>
<script>
import OnlyOffice from '../onlyoffice.vue'
import Fields from './Fields'
import { getTemplateDrafts } from '@/api/template/templateDrafts'
export default {
  components: { OnlyOffice, Fields },
  provide() {
    return {
      onlyoffice: () => {
        return this.$refs.onlyoffice
      }
    }
  },
  data() {
    return {
      curFile: {},
      pluginLoaded: false
    }
  },

  async mounted() {
    // 加载模板文件
    const { data } = await getTemplateDrafts(this.$route.query.id)
    this.curFile = {
      id: data.mainFileId,
      name: data.mainFileName
    }
    this.$refs.onlyoffice.loadDoc(data.mainFileId, 'TMPL_MAIN', '', 'true')
  },
  methods: {
    pluginLoadedFunction() {
      this.pluginLoaded = true
      this.$refs.fields.setPluginLoaded(true)
    },
    async onSave() {
      if (this.$refs.onlyoffice) {
        this.$refs.onlyoffice.forceSave()
        // 延迟1.5秒执行
        setTimeout(async() => {
          this.$message.success('保存成功！')
        }, 1500)
      }
    },
    async onClose() {
      window.open('about:blank', '_self')
      window.close()
    }
  }
}
</script>
<style lang="scss">
.template-editor {
  display: flex;
  height: 100vh;
  width: 100vw;
  flex-direction: column;
  .header {
    height: 60px;
    display: flex;
    align-items: center;
    justify-content: space-between;
    padding: 16px;
    border-bottom: 1px solid #eee;
  }
  .body {
    background: #f9f9f9;
    flex: 1;
    width: 100vw;
    display: flex;
    overflow: hidden;
  }
}
.dropdown-selected {
  background-color: #e8f4ff !important;
  color: #46a6ff !important;
}
</style>
