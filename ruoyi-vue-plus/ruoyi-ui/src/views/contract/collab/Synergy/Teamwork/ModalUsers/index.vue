<template>
  <el-dialog
    :close-on-click-modal="false"
    class="zn-el-dialog"
    :title="title"
    :visible.sync="visible"
    :append-to-body="true"
    width="900px"
  >
    <div v-loading="!treeData.length" style="height: 400px;">

      <div style="display: flex;height: 100%">
        <div style="padding: 10px;border-right: 1px solid #eee;overflow: auto;flex:1;">
          <el-form>
            <el-form-item style="margin: 0;">
              <el-input
                v-model="filterText"
                size="small"
                :validate-event="false"
                placeholder="输入关键字进行过滤"
              >
                <i slot="prefix" class="el-input__icon el-icon-search" />
              </el-input>

            </el-form-item>
            <el-form-item>
              <el-tree
                ref="orgTrees"
                :render-after-expand="false"
                :default-checked-keys="checkedKeys"
                :data="treeData"
                :props="treeProps"
                default-expand-all
                highlight-current
                :expand-on-click-node="false"
                check-on-click-node
                class="Jcommon-el-tree"
                node-key="id"
                show-checkbox
                :filter-node-method="filterNode"
                @check-change="etreeChange"
              >
                <span slot-scope="{ node, data }" class="custom-tree-node">
                  <i :class="data.icon" />
                  <span class="text">{{ node.label }}</span>
                </span>
              </el-tree>

            </el-form-item>
          </el-form>
        </div>
        <div style="flex: 1;padding: 10px;">
          <div>
            <span>已选（{{ this.selected.length }}人）</span>
            <el-button type="text" @click="eRemoveAll">清空列表</el-button>
          </div>
          <div v-if="errMsg" style="color:red;background: #f9f9f9;padding: 2px;font-size:12px;">提示：{{ errMsg }}</div>
          <ul>
            <li v-for="(item,index) in selected" :key="index" style="display: flex;justify-content: space-between;align-items: center;padding: 0;">
              <span>{{ item.name }}</span>
              <el-button type="text" icon="el-icon-delete" @click="eRemove(item,index)" />
            </li>
          </ul>
        </div>
      </div>

    </div>
    <div style="border-top: 1px solid #eee;text-align: center;padding: 10px;">
      <el-button size="small" @click="visible = false">取 消</el-button>
      <el-button size="small" type="primary" @click="eOk">确定</el-button>
    </div>
  </el-dialog>
</template>

<script>
export default {
  name: 'ModalUsers',
  props: {
    limit: {
      type: Number,
      default: 0 // 可选择表示数量无限制
    },
    mode: {
      type: String,
      default: 'user' // dept
    },
    title: {
      type: String,
      default: '选择用户'
    },
    treeData: {
      type: Array,
      default: () => []
    },
    treeProps: {
      type: Object,
      default: () => {
        return { value: 'id', label: 'name', children: 'children' }
      }
    }
  },
  data() {
    return {
      checkedKeys: [],
      isCheck: false,
      visible: false,
      loading: true,
      filterText: '',
      errMsg: '',
      selected: []
    }
  },
  watch: {
    filterText(val) {
      this.$refs.orgTrees.filter(val)
    },
    treeData() {
      this.$nextTick(() => {
        const ids = this.selected.map(item => item.id)
        this.$refs.orgTrees.setCheckedKeys(ids)
      })
    }
  },
  methods: {
    filterNode(value, data) {
      if (!value) return true
      console.log(data)
      return data.name.indexOf(value) !== -1
    },
    etreeChange(data) {
      this.$nextTick(() => {
        this.errMsg = ''
        let nodes = this.$refs.orgTrees.getCheckedNodes()
        if (this.limit > 0) {
          if (nodes.length > this.limit) {
            this.errMsg = `最多只能选择${this.limit}数据局`
          }
          nodes = nodes.slice(0, 1)
          // console.log()
          this.$refs.orgTrees.setCheckedNodes([])
          this.$refs.orgTrees.setCheckedNodes(nodes)
        }
        let list = []
        if (this.mode) list = nodes.filter(o => o.type == this.mode)
        this.selected = list
      })
    },
    eRemove(item, index) {
      this.selected.splice(index, 1)
      this.$refs.orgTrees.setCheckedNodes([...this.selected])
    },

    eRemoveAll() {
      this.$refs.orgTrees.setCheckedKeys([], false)
      this.selected = []
    },
    async open(data = []) {
      this.visible = true
      this.selected = data

      // console.log(data)
    },
    eOk() {
      this.$emit('change', this.selected)
      this.visible = false
    },
    close(done) {
      done()
    }
  }
}
</script>
<style>
.el-dialog:not(.is-fullscreen) {
  margin-top: 16vh !important;
}
.zn-el-dialog .el-dialog__body {
  padding: 0px!important;
}
.el-dialog__header {
  padding: 10px!important;
  border-bottom: 1px solid #eee;
}
.el-dialog__headerbtn {
  top:13px
}
</style>
<style lang="scss" scoped>
.zn-chat-topic-quote {
  padding: 10px;
  background: #f9f9f9;
  text-align: justify;
}

</style>
