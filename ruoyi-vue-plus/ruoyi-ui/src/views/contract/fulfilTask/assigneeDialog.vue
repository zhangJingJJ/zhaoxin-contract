<template>
  <el-dialog
    title="任务移交"
    :visible.sync="dialogVisible"
    :width="width"
    append-to-body
    destroy-on-close
    class="Jdialog Jdialog_center"
  >
    <el-form
      ref="form"
      :model="form"
      :rules="rules"
      label-position="left"
      label-width="120px"
    >
      <el-form-item label="接收人" prop="directorArray">
        <el-cascader
          ref="cascaderItem"
          v-model="form.directorArray"
          :options="deptPersonOptions"
          :props="defaultProps"
          :filterable="true"
          :show-all-levels="true"
          style="width: 100%"
          placeholder="请选择接收人"
          @change="handleChange"
        />
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button type="primary" @click="handleSelectDirector">确 定</el-button>
      <el-button @click="dialogVisible = false">取 消</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { changeAssignee } from '@/api/contract/fulfilTask'
import { deptTreeSelect } from '@/api/conf/seal'
export default {
  name: 'DirectorDialog',
  props: {
    width: {
      type: String,
      default: '500px'
    }
  },
  data() {
    return {
      // 加载状态
      loading: false,
      // 遮罩层
      dialogVisible: false,
      taskObj: {},
      // 负责人列表
      options: [],
      defaultProps: {
        value: 'id',
        label: 'name',
        disabled: 'disabled'
      },
      // 部门树
      deptPersonOptions: undefined,
      // 表单
      form: {},
      rules: {
        directorArray: [
          { required: true, message: '请选择合同负责人', trigger: 'change' }
        ]
      }
    }
  },
  methods: {
    show(taskObj) {
      this.taskObj = taskObj
      this.getTreeselect()
      this.dialogVisible = true
    },
    /** 查询部门下拉树结构 */
    getTreeselect() {
      deptTreeSelect().then((response) => {
        this.deptPersonOptions = response.data
      })
    },
    handleChange(value) {
      this.form.directorArray = value
    },
    handleSelectDirector() {
      const data = {
        taskId: this.taskObj.id,
        taskExecuter: this.form.directorArray
      }
      this.$refs['form'].validate((valid) => {
        if (valid) {
          changeAssignee(data).then((response) => {
            this.$modal.msgSuccess('任务移交成功')
            this.dialogVisible = false
            this.$EventBus.$emit("updateTipCount");
            this.$emit('refresh')
          })
        }
      })
    }
  }
}
</script>
<style lang="scss" scoped></style>
