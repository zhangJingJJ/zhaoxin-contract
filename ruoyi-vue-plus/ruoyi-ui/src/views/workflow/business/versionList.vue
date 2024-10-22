<template>
  <el-dialog
    title="修订版本选择"
    :visible.sync="dialogVisible"
    :width="width"
    append-to-body
    destroy-on-close
    class="Jdialog Jdialog_center"
  >
    <div>
      <el-table v-loading="loading" :data="fileGroups">
        <el-table-column property="contractName" width="220" label="合同名">
          <template slot-scope="scope">
            {{ contract.contractName }}
          </template>
        </el-table-column>
        <el-table-column property="fileGroupsVersionName" width="180" label="版本号" />
        <el-table-column label="发布时间" prop="createTime" width="150" />
        <el-table-column label="发布人" prop="createByName" width="150" />
        <el-table-column label="操作">
          <template slot-scope="scope">
            <el-button
              type="text"
              size="mini"
              :disabled="scope.row.versionShow === '1'"
              @click="changeVersion(scope.row)"
            >发起修订</el-button>
            <!-- <el-button
              type="text"
              size="mini"
              @click="changeVersion(scope.row)"
              :disabled="scope.row.versionShow === '1'"
              >修订</el-button
            > -->
          </template>
        </el-table-column>
      </el-table>
    </div>
    <div slot="footer" class="dialog-footer">
      <el-button @click="dialogVisible = false">关 闭</el-button>
    </div>
    <fileDialog ref="fileDialog" />
  </el-dialog>
</template>

<script>
import { contractFilesList } from '@/api/contract/contractDraft'
import fileDialog from '@/views/components/BizDialog/DocDialog/draftFiles.vue'
export default {
  components: { fileDialog },
  props: {
    width: {
      type: String,
      default: '900px'
    }
  },
  data() {
    return {
      // 加载状态
      loading: false,
      // 遮罩层
      dialogVisible: false,
      fileGroups: [],
      contract: {}
    }
  },
  methods: {
    show(contractInfo) {
      this.contract = contractInfo
      this.contractFilesList()
    },
    showDownload(row) {
      this.$refs.fileDialog.show(row)
    },
    contractFilesList() {
      contractFilesList(this.contract.id).then((res) => {
        this.fileGroups = res.data
        this.dialogVisible = true
      })
    },
    changeVersion(data) {
      // console.log('============',data);
      this.dialogVisible = false
      this.$emit('changeVersion', data)
    }
  }
}
</script>
<style lang="scss" scoped></style>
