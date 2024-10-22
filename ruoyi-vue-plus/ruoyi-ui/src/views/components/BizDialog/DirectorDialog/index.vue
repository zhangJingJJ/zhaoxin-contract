<template>
  <el-dialog
    title="变更合同负责人"
    :visible.sync="dialogVisible"
    :width="width"
    append-to-body
    destroy-on-close
  >
    <el-form :model="form" :rules="rules" label-position="left" label-width="120px">
      <el-form-item label="合同负责人" prop="directorArray">
        <el-cascader
          ref="cascaderItem"
          v-model="form.directorArray"
          :options="deptPersonOptions"
          :props="defaultProps"
          :filterable="true"
          :show-all-levels="true"
          style="width:100%"
          placeholder="请选择合同负责人"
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
import { deptTreeSelect } from '@/api/conf/seal'
export default {
  props: {
    width: {
      type: String,
      default: '600px'
    }
  },
  data() {
    return {
      // 加载状态
      loading: false,
      // 遮罩层
      dialogVisible: false,
      // 负责人列表
      options: [],
      defaultProps: {
        value: 'id',
        label: 'name',
        disabled: 'disabled'
      },
      // 部门树
      deptPersonOptions: undefined,
      // 总条数
      total: 0,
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
    show() {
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
    handleSelectDirector() {}
  }
}
</script>
<style lang="scss" scoped>
</style>
