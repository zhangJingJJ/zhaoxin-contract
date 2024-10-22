<template>
  <el-dialog
    title="变更双章文件"
    :visible.sync="sealContractOpen"
    width="600px"
    append-to-body
    :close-on-click-modal="false"
    class="Jdialog Jdialog_center"
  >
    <el-form
      ref="sealContractForm"
      :model="sealContractForm"
      label-width="100px"
    >
      <el-form-item label="双章合同文件" prop="fileGroupsId">
        <FileUploadContract
          upload-module="contract"
          :limit="20"
          :file-size="70"
          :file-type="fileType"
          :show-files="false"
          style="width: 100%"
          @uploadSuccess="fileUploadSuccess($event)"
        />
      </el-form-item>
      <el-form-item label="" prop="">
        <el-table :data="changeSeal.selectedFiles" :show-header="false">
          <el-table-column prop="name" label="文件名" width="200" />
          <el-table-column label="文件类型" width="70">
            <template slot-scope="scope">
              <el-tag v-if="scope.row.type == 0" size="mini">正文</el-tag>
              <el-tag
                v-if="scope.row.type == 1"
                size="mini"
                type="success"
              >附件</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="操作" width="122.5">
            <template slot-scope="scope">
              <el-button
                :disabled="scope.row.type == 0"
                size="mini"
                type="text"
                @click="changeMainFile(scope.row)"
              >设为正文</el-button>
              <el-button
                size="mini"
                type="text"
                @click="deleteSelectedFile(scope)"
              >删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button
        :loading="buttonLoading"
        type="primary"
        @click="submitForm"
      >确 定</el-button>
      <el-button @click="cancel">取 消</el-button>
    </div>
  </el-dialog>
</template>
<script>
import { changeSealContract } from '@/api/contract/contractAudit'
export default {
  data() {
    return {
      buttonLoading: false,
      sealContractOpen: false,
      sealContractForm: {},
      changeSeal: {
        selectedFiles: [],
        openId: undefined
      },
      // 文件类型
      fileType: ['pdf']
    }
  },
  methods: {
    showDialog(row) {
      this.sealContractOpen = true
      this.changeSeal = {
        selectedFiles: [],
        openId: row.id
      }
    },
    cancel() {
      this.sealContractOpen = false
      this.reset()
    },
    changeMainFile(data) {
      this.$confirm('确认要修改合同主文件吗?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(() => {
          // 遍历文件
          for (let i = 0; i < this.changeSeal.selectedFiles.length; i++) {
            if (this.changeSeal.selectedFiles[i].uid === data.uid) {
              this.changeSeal.selectedFiles[i].type = '0'
            } else {
              this.changeSeal.selectedFiles[i].type = '1'
            }
          }
        })
        .catch(() => {})
    },
    deleteSelectedFile(scope) {
      this.$confirm('确认要删除 ' + scope.row.name + '?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.changeSeal.selectedFiles.splice(scope.$index, 1)
      })
    },
    // 文件上传回调
    fileUploadSuccess(file) {
      const data = {
        uid: file.uid,
        name: file.name,
        form: 'upload',
        type: 1 // 0正文，1附件
      }

      if (this.changeSeal.selectedFiles.length == 0) {
        data.type = 0
      }

      this.changeSeal.selectedFiles.push(data)
    },
    /** 提交按钮 */
    submitForm(row) {
      if (this.changeSeal.selectedFiles.length == 0) {
        this.$message({
          message: '请上传双章文件',
          type: 'warning'
        })
        return
      }
      this.sealContractForm.fileGroupsId = JSON.stringify(
        this.changeSeal.selectedFiles
      )
      this.$refs['sealContractForm'].validate((valid) => {
        if (valid) {
          this.buttonLoading = true
          this.sealContractForm.fileGroups = JSON.stringify(
            this.changeSeal.selectedFiles
          )
          this.sealContractForm.contractDraftId = this.changeSeal.openId
          changeSealContract(this.sealContractForm)
            .then((response) => {
              this.$EventBus.$emit("updateTipCount");
              this.$modal.msgSuccess('提交成功')
              this.sealContractOpen = false
              this.getList()
            })
            .finally(() => {
              this.buttonLoading = false
            })
        }
      })
    }
  }
}
</script>
