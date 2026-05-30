<template>
  <el-dialog
    title="移动到"
    :close-on-click-modal="false"
    :visible.sync="visible"
    class="JNPF-dialog JNPF-dialog_center JNPF-dialog-tree"
    lock-scroll
    width="450px"
  >
    <el-tree
      ref="treeBox"
      :data="treeData"
      :props="defaultProps"
      default-expand-all
      highlight-current
      :expand-on-click-node="false"
      class="JNPF-common-el-tree"
      node-key="id"
      @node-click="handleNodeClick"
    >
      <span slot-scope="{ node, data }" class="custom-tree-node">
        <i :class="data.icon" />
        <span class="text">{{ node.label }}</span>
      </span>
    </el-tree>
    <span slot="footer" class="dialog-footer">
      <el-button size="small" @click="visible = false">取消</el-button>
      <el-button type="primary" size="small" @click="dataFormSubmit()">确认</el-button>
    </span>
  </el-dialog>
</template>

<script>
import { FolderTree, MoveTo } from '@/api/conf/document'
export default {
  data() {
    return {
      visible: false,
      id: '',
      toId: '',
      defaultProps: {
        children: 'children',
        label: 'fullName'
      },
      treeData: []
    }
  },
  methods: {
    init(id, parentId) {
      if (!id) return
      this.id = id
      this.toId = parentId != '0' ? parentId : '-1'
      this.visible = true
      this.$nextTick(() => {
        FolderTree(id).then(res => {
          this.treeData = res.data.list
          this.$nextTick(() => {
            this.$refs.treeBox.setCurrentKey(this.toId)
          })
        })
      })
    },
    handleNodeClick(data) {
      if (this.toId == data.id) return
      this.toId = data.id
    },
    dataFormSubmit() {
      const toId = this.toId == '-1' ? '0' : this.toId
      MoveTo(this.id, toId).then((res) => {
        this.$message({
          message: res.msg,
          type: 'success',
          duration: 1500,
          onClose: () => {
            this.visible = false
            this.$emit('refresh')
          }
        })
      })
    }
  }
}
</script>
