<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <div class="Jcommon-search-box">
        <div style="margin-bottom: 15px; margin-left: 12px">
          设置协同审批人员
        </div>
        <div
          style="
            margin-left: 20px;
            font-size: 12px;
            color: #666;
            margin-bottom: 30px;
          "
        >
          <div style="font-size: 14px; line-height: 18px">
            <b>配置说明：</b>
          </div>
          <div style="line-height: 16px">
            1、合同草拟人可以在发起协同后可自定义选择协同人员。
          </div>
          <div style="line-height: 16px">
            2、当配置了协同人员并且发起协同后，系统会默认添加法务和财务专员进入协同。
          </div>
          <div style="line-height: 16px">
            3、当配置了协同人员并且法务和财务人员都完成协同后，系统添加法务科长进入协同。
          </div>
          <div style="line-height: 16px">
            4、当所有人员完成协同后，协同自动完成。
          </div>
        </div>
        <el-form
          ref="form2"
          :model="form2"
          size="small"
          :inline="true"
          label-width="80px"
        >
          <el-row v-show="showSearch" :gutter="16">
            <el-col :span="6">
              <el-form-item label="法务专员" prop="user1" label-width="85px">
                <org-select
                  ref="userSelect"
                  v-model="form2.user1"
                  button-type="button"
                  title="选择人"
                  type="user"
                  class="mb-10"
                />
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="财务专员" prop="user2">
                <org-select
                  ref="userSelect"
                  v-model="form2.user2"
                  button-type="button"
                  title="选择人"
                  type="user"
                  class="mb-10"
                />
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="法务科长" prop="user3">
                <org-select
                  ref="userSelect"
                  v-model="form2.user3"
                  button-type="button"
                  title="选择人"
                  type="user"
                  class="mb-10"
                />
              </el-form-item>
            </el-col>
          </el-row>
          <div style="margin-left:20px;">
            <el-form-item>
              <el-button
                type="primary"
                size="small"
                @click="onSave"
              >保存</el-button>
              <!--              <el-button  size="small" @click="resetQuery">重置</el-button>-->
            </el-form-item>
          </div>
        </el-form>
      </div>
      <!-- <div class="Jcommon-layout-main Jflex-main">
        <div class="Jcommon-head">
          <el-row :gutter="10" class="mb8" style="width:100%;">
            <el-col :span="1.5">
              <el-button
                type="primary"
                plain
                icon="el-icon-plus"
                size="small"
                @click="handleAdd"
                v-hasPermi="['conf:archives:add']"
              >新增</el-button>
            </el-col>
          </el-row>
        </div>

        <JTable v-loading="loading" :hasC="false" :hasNO="true" :data="collList" @selection-change="handleSelectionChange">
          <el-table-column label="主键" align="center" prop="id" v-if="false"/>
          <el-table-column label="发起人"  prop="startUserName" />
          <el-table-column label="一级"  prop="sectorUserNames" />
          <el-table-column label="二级"  prop="ministerUserNames" />
          <el-table-column label="操作" width="150" align="center" class-name="small-padding fixed-width">
            <template slot-scope="scope">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
                v-hasPermi="['conf:archives:edit']"
              >修改</el-button>
              <el-button
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDelete(scope.row)"
                v-hasPermi="['conf:archives:remove']"
              >删除</el-button>
            </template>
          </el-table-column>
        </JTable>

        <pagination
          v-show="total>0"
          :total="total"
          :page.sync="queryParams.pageNum"
          :limit.sync="queryParams.pageSize"
          @pagination="getList"
        />
      </div> -->
    </div>
    <!-- 添加或修改档案对话框 -->
    <el-dialog
      :title="title"
      :visible.sync="open"
      width="600px"
      append-to-body
      :close-on-click-modal="false"
    >
      <el-form ref="form" :model="form" label-width="150px">
        <!--        <el-form-item label="发起人" prop="user1">-->
        <!--          <el-cascader-->
        <!--            collapse-tags-->
        <!--            v-model="form.user1"-->
        <!--            :options="deptPersonOptions"-->
        <!--            :props="defaultProps"-->
        <!--            :filterable="true"-->
        <!--            :show-all-levels="false"-->
        <!--            style="width: 100%"-->
        <!--            ref="cascaderItem"-->
        <!--            placeholder="请选择接收人"-->
        <!--          ></el-cascader>-->
        <!--        </el-form-item>-->
        <el-form-item label="发起人" prop="user1">
          <org-select
            ref="userSelect"
            v-model="form.user1"
            button-type="button"
            :multiple="false"
            title="选择人"
            type="user"
            class="mb-10"
          />
        </el-form-item>
        <el-form-item label="一级" prop="user2">
          <org-select
            ref="userSelect"
            v-model="form.user2"
            button-type="button"
            title="选择人"
            type="user"
            class="mb-10"
          />
        </el-form-item>
        <el-form-item label="二级" prop="user3">
          <org-select
            ref="userSelect"
            v-model="form.user3"
            button-type="button"
            title="选择人"
            type="user"
            class="mb-10"
          />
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
  </div>
</template>

<script>
import { createCode } from '@/api/conf/archives'
import {
  collabChecker,
  DeleteCollabParter,
  GetListCollabParter,
  GetOneCollabChecker,
  GetOneCollabParter,
  PostCollabParter,
  PutCollabChecker,
  PutCollabParter
} from '@/api/contract/collab'
import orgSelect from '@/components/OrgSelect'
import { deptTreeSelect } from '@/api/conf/seal'
export default {
  name: 'Archives',
  dicts: ['SECRET_LEVEL', 'archive_save'],
  components: { orgSelect },
  data() {
    return {
      deptPersonOptions: undefined,
      defaultProps: {
        value: 'id',
        label: 'name',
        disabled: 'disabled'
      },
      pickerOptions: {
        disabledDate: (time) => {
          const tempTime = 3600 * 1000 * 24
          return time.getTime() > new Date() - tempTime
        }
      },
      // 按钮loading
      buttonLoading: false,
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      collList: [],
      //
      form2: {
        searchValue: null,
        createBy: null,
        createTime: null,
        updateBy: 'string',
        updateTime: 'string',
        params: {},
        id: 0,
        fwClerkIds: 'string',
        fwClerkNames: 'string',
        cwClerkIds: 'string',
        cwClerkNames: 'string',
        fwSectorIds: 'string',
        fwSectorNames: 'string',
        user1: [],
        user2: [],
        user3: []
      },
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10
      },
      // 查询编号参数
      queryCodeParams: {
        flowCode: undefined,
        contractTypeCode: undefined
      },
      // 表单参数
      form: {
        id: undefined,
        startUserId: '',
        startUserName: '',
        sectorUserIds: '',
        sectorUserNames: '',
        ministerUserIds: '',
        ministerUserNames: '',
        user1: [],
        user2: [],
        user3: []
      }
      // // 表单校验
      // rules2: {
      //   user1: [
      //     { required: true, message: "不能为空", trigger: 'blur' }
      //   ],
      //   user2: [
      //     { required: true, message: "不能为空", trigger: 'blur' }
      //   ],
      //   user3: [
      //     { required: true, message: "不能为空", trigger: 'blur'}
      //   ],
      // },
      // rules: {
      //   user1: [
      //     { required: true, message: "不能为空", trigger:'blur' }
      //   ],
      //   user2: [
      //     { required: true, message: "不能为空", trigger: 'blur' }
      //   ],
      //   user3: [
      //     { required: true, message: "不能为空", trigger: 'blur'}
      //   ],
      // }
    }
  },
  created() {
    // this.getList();
    this.getTreeselect()
    this.collabChecker()
  },
  methods: {
    async onSave() {
      const datas = {
        id: this.form2.id,
        fwClerkIds: '',
        fwClerkNames: '',
        cwClerkIds: '',
        cwClerkNames: '',
        fwSectorIds: '',
        fwSectorNames: ''
      }
      this.$refs['form2'].validate((valid) => {
        if (valid) {
          this.buttonLoading = true
          const fwClerkIds = []
          const fwClerkNames = []
          this.form2.user1.map((item) => {
            fwClerkIds.push(item.id)
            fwClerkNames.push(item.name)
          })
          datas.fwClerkIds = fwClerkIds.join(',')
          datas.fwClerkNames = fwClerkNames.join(',')

          const cwClerkIds = []
          const cwClerkNames = []
          this.form2.user2.map((item) => {
            cwClerkIds.push(item.id)
            cwClerkNames.push(item.name)
          })
          datas.cwClerkIds = cwClerkIds.join(',')
          datas.cwClerkNames = cwClerkNames.join(',')

          const fwSectorIds = []
          const fwSectorNames = []
          this.form2.user3.map((item) => {
            fwSectorIds.push(item.id)
            fwSectorNames.push(item.name)
          })
          datas.fwSectorIds = fwSectorIds.join(',')
          datas.fwSectorNames = fwSectorNames.join(',')
          PutCollabChecker(datas)
            .then((response) => {
              this.$modal.msgSuccess('操作成功')
              // this.open = false;
              // this.getList();
            })
            .finally(() => {
              this.buttonLoading = false
            })
        }
      })
    },
    async collabChecker() {
      const { data } = await GetOneCollabChecker()

      const fwClerkIds = data.fwClerkIds.split(',')
      const fwClerkNames = data.fwClerkNames.split(',')
      this.form2.user1 = fwClerkIds.map((item, index) => {
        return { id: item, name: fwClerkNames[index] }
      })

      const cwClerkIds = data.cwClerkIds.split(',')
      const cwClerkNames = data.cwClerkNames.split(',')
      this.form2.user2 = cwClerkIds.map((item, index) => {
        return { id: item, name: cwClerkNames[index] }
      })
      const fwSectorIds = data.fwSectorIds.split(',')
      const fwSectorNames = data.fwSectorNames.split(',')
      this.form2.user3 = fwSectorIds.map((item, index) => {
        return { id: item, name: fwSectorNames[index] }
      })
      this.form2.id = data.id

      // console.log(data)
    },
    /** 查询部门下拉树结构 */
    getTreeselect() {
      deptTreeSelect().then((response) => {
        this.deptPersonOptions = response.data
      })
    },
    getList() {
      this.loading = true
      GetListCollabParter(this.queryParams).then((response) => {
        this.collList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.form = {
        id: undefined,
        startUserId: '',
        startUserName: '',
        sectorUserIds: '',
        sectorUserNames: '',
        ministerUserIds: '',
        ministerUserNames: '',
        user1: [],
        user2: [],
        user3: []
      }
      this.resetForm('form')
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm('queryForm')
      this.handleQuery()
    },

    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true
      this.reset()
      const id = row.id || this.ids

      GetOneCollabParter(id).then((response) => {
        this.loading = false
        this.form = { ...this.form, ...response.data }
        this.form.user1 = [
          { id: response.data.startUserId, name: response.data.startUserName }
        ]
        const sectorUserNames = response.data.sectorUserNames.split(',')
        const sectorUserIds = response.data.sectorUserIds.split(',')
        this.form.user2 = sectorUserIds.map((item, index) => {
          return { id: item, name: sectorUserNames[index] }
        })
        const ministerUserNames = response.data.ministerUserNames.split(',')
        const ministerUserIds = response.data.ministerUserIds.split(',')
        this.form.user3 = ministerUserIds.map((item, index) => {
          return { id: item, name: ministerUserNames[index] }
        })

        this.open = true
        this.title = '修改'
      })
    },
    /** 提交按钮 */
    submitForm() {
      const datas = {
        id: this.form.id,
        startUserId: '',
        startUserName: '',
        sectorUserIds: '',
        sectorUserNames: '',
        ministerUserIds: '',
        ministerUserNames: ''
      }

      this.$refs['form'].validate((valid) => {
        if (valid) {
          this.buttonLoading = true
          this.user1 = this.form.user1.map((item) => {
            datas.startUserId = item.id
            datas.startUserName = item.name
          })
          const sectorUserIds = []
          const sectorUserNames = []
          this.form.user2.map((item) => {
            sectorUserIds.push(item.id)
            sectorUserNames.push(item.name)
          })
          datas.sectorUserIds = sectorUserIds.join(',')
          datas.sectorUserNames = sectorUserNames.join(',')

          const ministerUserIds = []
          const ministerUserNames = []
          this.form.user3.map((item) => {
            ministerUserIds.push(item.id)
            ministerUserNames.push(item.name)
          })
          datas.ministerUserIds = ministerUserIds.join(',')
          datas.ministerUserNames = ministerUserNames.join(',')

          if (this.form.id != null) {
            PutCollabParter(datas)
              .then((response) => {
                this.$modal.msgSuccess('修改成功')
                this.open = false
                this.getList()
              })
              .finally(() => {
                this.buttonLoading = false
              })
          } else {
            PostCollabParter(datas)
              .then((response) => {
                this.$modal.msgSuccess('新增成功')
                this.open = false
                this.getList()
                // let code = "ARCHIVE_RULE";
                // useBillCode(code).then(response => {
                //   console.log(response);
                // });
              })
              .finally(() => {
                this.buttonLoading = false
              })
          }
        }
      })
    }
  }
}
</script>
