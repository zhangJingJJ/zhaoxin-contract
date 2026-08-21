<template>
  <div
    v-loading="loading"
    class="transfer__body"
    :element-loading-text="'加载中'"
    :style="{ height }"
  >
    <div class="transfer-pane">
      <div class="transfer-pane__tools">
        <el-input v-model="filterText" placeholder="输入关键词进行搜索" />
      </div>
      <div class="transfer-pane__body">
        <el-tree
          ref="treeBox"
          v-loading="loading"
          :data="treeData"
          :props="props"
          highlight-current
          :expand-on-click-node="false"
          check-on-click-node
          class="Jcommon-el-tree"
          node-key="key"
          default-expand-all
          :filter-node-method="filterNode"
          @node-click="handleNodeClick"
        >
          <span slot-scope="{ node, data }" class="custom-tree-node">
            <i :class="data.icon" />
            <span class="text">{{ node.label }}</span>
          </span>
        </el-tree>
      </div>
    </div>
    <div class="transfer-pane">
      <div class="transfer-pane__tools">
        <span>已选</span>
        <el-button type="text" @click="removeAll">清空列表</el-button>
      </div>
      <div class="transfer-pane__body shadow right-pane">
        <template>
          <div
            v-for="(item, index) in selectedTextData"
            :key="index"
            class="selected-item"
          >
            <span>{{ item.name }}</span>
            <i class="el-icon-delete" @click="removeData(item, index)" />
          </div>
        </template>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Transfer',
  props: {
    height: {
      type: String,
      default: '380px'
    },
    loading: {
      type: Boolean,
      default: false
    },
    treeData: {
      type: Array,
      default: () => []
    },
    value: {
      type: Array,
      default: () => []
    },
    props: {
      type: Object,
      default: () => {
        return { value: 'id', label: 'name', children: 'children' }
      }
    },
    selectNum: {
      type: Number,
      default: undefined,
    },
    type: {
      type: String,
      default: ''
    }
  },
  data() {
    return {
      selectedData: [],
      selectedTextData: [],
      filterText: ''
    }
  },
  watch: {
    filterText(val) {
      this.$refs.treeBox.filter(val)
    },
    value(val) {
      this.initHandle()
    }
  },
  methods: {
    initHandle() {
      if (this.value.length) {
        const selectKey = this.value.map((item) => item.id)
        this.$nextTick((_) => {
          const listData = this.treeToArray(this.treeData)
          listData.forEach((item) => {
            if (selectKey.includes(item.id) &&
                !this.selectedTextData.some((o) => o.id === item.id)) {
              this.selectedTextData.push(item)
            }
          })
          this.selectedTextData = this.selectedTextData.filter(
            (o) => o.type == this.type
          )
          this.selectedData = this.selectedTextData.map((o) => o.id)
        })
      } else {
        this.selectedTextData = []
        this.selectedData = []
      }
    },
    treeToArray(tree) {
      const result = []

      function traverse(node) {
        // 将当前节点添加到结果数组中
        result.push(node)
        // 如果当前节点有children，递归遍历每一个子节点
        if (node.children && node.children.length > 0) {
          node.children.forEach((child) => traverse(child))
        }
      }

      // 判断tree是不是数组
      if (!Array.isArray(tree)) {
        traverse(tree)
      } else {
        tree.forEach((node) => traverse(node))
      }
      return result
    },
    filterNode(value, data) {
      if (!value) return true
      return data.name.indexOf(value) !== -1
    },
    handleNodeClick(data) {
      if (this.type) {
        // 判断
        const boo = this.selectedTextData.some((o) => o.id === data.id)
        if (boo) return
        const item = JSON.parse(JSON.stringify(data))
        this.selectedTextData.push(item)
        this.selectedTextData = this.selectedTextData.filter(
          (o) => o.type == this.type
        )
        this.selectedData = this.selectedTextData.map((o) => o.id)
      } else {
        const boo = this.selectedTextData.some((o) => o.id === data.id)
        if (boo) return
        const item = JSON.parse(JSON.stringify(data))
        this.selectedTextData.push(item)
        this.selectedData = this.selectedTextData.map((o) => o.id)
      }
      this.selectedData = this.selectedTextData.map((o) => o.id)
      this.$emit('input', this.selectedTextData)
      this.$emit('getValue', this.selectedTextData, this.selectedTextData)
    },
    removeData(item, index) {
      this.selectedTextData.splice(index, 1)
      this.selectedData = this.selectedTextData.map((o) => o.id)
      this.$emit('input', this.selectedTextData)
      this.$emit('getValue', this.selectedTextData, this.selectedTextData)
    },
    removeAll() {
      this.selectedData = []
      this.selectedTextData = []
      this.$emit('input', this.selectedTextData)
      this.$emit('getValue', this.selectedTextData, this.selectedTextData)
    }
  }
}
</script>
<style lang="scss" scoped>
.transfer__body {
  line-height: 32px;
  display: flex;
  justify-content: space-around;
  padding-top: 10px;
  .transfer-pane {
    width: 360px;
  }
  .transfer-pane__tools {
    margin-bottom: 8px;
    height: 32px;
    display: flex;
    justify-content: space-between;
    align-items: center;
  }

  .transfer-pane__body {
    position: relative;
    width: 100%;
    height: calc(100% - 40px);
    overflow: auto;
    overflow-x: hidden;
    font-size: 14px;
    border: 1px solid #dcdfe6;
  }

  .right-pane {
    box-sizing: border-box;
    overflow: auto;
    border: 1px solid #dcdfe6;

    .selected-item {
      padding: 0px 12px;
      display: flex;
      justify-content: space-between;
      align-items: center;

      &:hover {
        background-color: #f5f7fa;
      }

      span {
        max-width: 90%;
        white-space: nowrap;
        overflow: hidden;
        text-overflow: ellipsis;
      }

      i:hover {
        color: #f56c6c;
        cursor: pointer;
      }
    }
  }
}
</style>
