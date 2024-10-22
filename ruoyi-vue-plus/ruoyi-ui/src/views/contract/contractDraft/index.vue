<template>
  <div class="Jcommon-layout">
    <div class="Jcommon-layout-center">
      <el-row class="Jcommon-search-box" :gutter="16">
        <el-form
          v-show="showSearch"
          ref="queryForm"
          :model="queryParams"
          size="small"
          :inline="true"
          label-width="68px"
        >
          <el-col :span="6">
            <el-form-item label="合同名" prop="contractName">
              <el-input
                v-model="queryParams.contractName"
                placeholder="请输入合同名"
                maxlength="40"
                @keyup.enter.native="handleQuery"
                clearable
                size="small"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="创建时间" prop="createTimeRange">
              <el-date-picker
                v-model="queryParams.createTimeRange"
                type="daterange"
                range-separator="至"
                start-placeholder="开始日期"
                end-placeholder="结束日期"
                value-format="timestamp"
                :default-time="['00:00:00', '23:59:59']"
                @change="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合同类型" prop="contractTypeArray">
              <el-cascader
                v-model="queryParams.contractTypeArray"
                :options="contractTypeOptions"
                :props="{
                  children: 'children',
                  value: 'id',
                  label: 'name',
                  checkStrictly: false,
                }"
                placeholder="请选择合同类型"
                @change="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item>
              <el-button
                type="primary"
                icon="el-icon-search"
                size="mini"
                @click="handleQuery"
              >搜索</el-button>
              <el-button
                icon="el-icon-refresh"
                size="mini"
                @click="resetQuery"
              >重置</el-button>
            </el-form-item>
          </el-col>
        </el-form>
      </el-row>
      <div class="Jcommon-layout-main Jflex-main">
        <div class="Jcommon-head">
          <el-row :gutter="10" class="mb8" style="width: 100%">
            <el-col :span="1.5">
              <el-button
                v-hasPermi="['contract:contractDraft:add']"
                type="primary"
                plain
                icon="el-icon-plus"
                size="mini"
                @click="handleAdd"
              >创建合同</el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button
                v-hasPermi="['contract:contractDraft:add']"
                type="primary"
                plain
                icon="el-icon-plus"
                size="mini"
                @click="handleBatchAdd"
              >合并创建合同</el-button>
            </el-col>
            <right-toolbar
              :show-search.sync="showSearch"
              @queryTable="getList"
            />
          </el-row>
        </div>

        <JTable
          v-loading="loading"
          :has-c="false"
          :has-n-o="true"
          :data="contractDraftList"
          @selection-change="handleSelectionChange"
        >
          <el-table-column v-if="false" label="主键" align="center" prop="id" />
          <el-table-column
            label="合同名称"
            align="center"
            prop="contractName"
            width="180"
          />
          <el-table-column
            label="合同编号"
            align="center"
            prop="contractCode"
            width="180"
          >
            <template slot-scope="scope">
              <span v-if="!scope.row.contractCode" style="color:#ccc">合同审批通过后生成</span>
              <span v-if="scope.row.contractCode">{{ scope.row.contractCode }}</span>
            </template>
          </el-table-column>
          <el-table-column
            label="合同类型"
            align="center"
            prop="contractTypeName"
            width="120"
          />
          <el-table-column
            label="创建时间"
            align="center"
            prop="createTime"
            width="120"
          >
            <template slot-scope="scope">
              <span>{{ parseTime(scope.row.createTime, "{y}-{m}-{d}") }}</span>
            </template>
          </el-table-column>
          <el-table-column
            label="协同人"
            align="center"
            prop="contractCollaboratorsName"
          />
          <el-table-column
            label="协同状态"
            align="center"
            prop="coordinationStatus"
          >
            <template slot-scope="scope">
              <dict-tag
                :options="dict.type.CONTRACT_REVIEW_STATUS"
                :value="scope.row.coordinationStatus"
              />
            </template>
          </el-table-column>
          <el-table-column
            label="当前版本"
            align="center"
            prop="fileGroupsVersionName"
          />
          <el-table-column label="草拟人" align="center" prop="drafterName" />
          <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
            fixed="right"
            width="300"
          >
            <template slot-scope="scope">
              <el-button
                :disabled="scope.row.coordinationStatus == '1'"
                v-hasPermi="['contract:contractDraft:edit']"
                size="mini"
                type="text"
                icon="el-icon-document-checked"
                @click="showApply(scope.row)"
              >发起审批</el-button>
              <el-button
                v-hasPermi="['contract:contractDraft:edit']"
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="editDoc(scope.row)"
              >编辑文本</el-button>
              <el-button
                v-show="scope.row.coordinationStatus == '0'"
                v-hasPermi="['contract:contractDraft:edit']"
                size="mini"
                type="text"
                icon="el-icon-share"
                @click="handleCollaborators(scope.row)"
              >发起协同</el-button>
              <el-button
                v-if="scope.row.coordinationStatus == '1'"
                v-hasPermi="['contract:contractDraft:edit']"
                size="mini"
                type="text"
                icon="el-icon-share"
                @click="intoCollab(scope.row)"
              >进入协同</el-button>
              <el-button
                v-if="scope.row.coordinationStatus == '2'"
                v-hasPermi="['contract:contractDraft:edit']"
                size="mini"
                type="text"
                icon="el-icon-share"
                @click="intoCollab(scope.row)"
              >查看协同</el-button>

              <!-- <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="editDoc(scope.row)"
                v-hasPermi="['contract:contractDraft:edit']"
                v-show="scope.row.coordinationStatus != '0'"
                >编辑文本</el-button
              > -->
              <!-- <el-button
                size="mini"
                type="text"
                icon="el-icon-user-solid"
                @click="handleCollaborators(scope.row)"
                v-hasPermi="['contract:contractDraft:edit']"
                v-show="scope.row.coordinationStatus != '0'"
                >管理协同</el-button
              > -->
              <!-- <el-button
                size="mini"
                type="text"
                icon="el-icon-lock"
                @click="handleLockOrUnlock(scope.row)"
                v-hasPermi="['contract:contractDraft:edit']"
                v-show="scope.row.coordinationStatus == '1'"
                >锁定协同</el-button
              > -->
              <!-- <el-button
                size="mini"
                type="text"
                icon="el-icon-unlock"
                @click="handleLockOrUnlock(scope.row)"
                v-hasPermi="['contract:contractDraft:edit']"
                v-show="scope.row.coordinationStatus == '2'"
                >解锁协同</el-button
              > -->
 
              <el-dropdown
                size="mini"
                @command="(command) => handleCommand(command, scope.row)"
              >
                <span class="el-dropdown-link">
                  <i class="el-icon-d-arrow-right el-icon--right" />更多
                </span>
                <el-dropdown-menu slot="dropdown">
                  <el-dropdown-item
                    v-show="scope.row.coordinationStatus != '0'&& scope.row.batch == '0'"
                    command="handleUpdateFile"
                    icon="el-icon-document-checked"
                  >创建新版本
                  </el-dropdown-item>
                  <el-dropdown-item
                    v-show="scope.row.coordinationStatus == '0' && scope.row.batch == '0'"
                    command="handleUpdate"
                    icon="el-icon-document-checked"
                  >文件管理</el-dropdown-item>
                  <el-dropdown-item
                    command="handleDownload"
                    icon="el-icon-download"
                  >下载文件</el-dropdown-item>
                  <el-dropdown-item
                    command="handleDelete"
                    icon="el-icon-delete"
                  >删除</el-dropdown-item>
                </el-dropdown-menu>
              </el-dropdown>
            </template>
          </el-table-column>
        </JTable>

        <pagination
          v-show="total > 0"
          :total="total"
          :page.sync="queryParams.pageNum"
          :limit.sync="queryParams.pageSize"
          @pagination="getList"
        />
      </div>
    </div>

    <zn-modal
      ref="ZnModalSynergy"
      :title="title"
      width="600px"
      height="60vh"
      :close-on-click-modal="false"
    >
      <el-form
        ref="coordinationForm"
        :model="coordinationForm"
        label-width="120px"
      >

        <el-form-item label="选择协同人" prop="contractCollaboratorsArray">
          <org-select
            ref="userSelect"
            v-model="coordinationForm.contractCollaboratorsArray"
            button-type="button"
            title="选择协同人"
            type="user"
            class="mb-10"
            @change="collaboratorsChange"
          />
        </el-form-item>

        <el-form-item label="发起协同描述" prop="initRemark">
          <el-input
            v-model="coordinationForm.initRemark"
            type="textarea"
            :rows="8"
            :minlength="3"
            placeholder="请填发起协同描述"
            :maxlength="500"
            show-word-limit
          />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button
          :loading="buttonLoading"
          type="primary"
          @click="submitCoordinationForm('coordinationForm')"
        >确 定</el-button>
        <el-button @click="coordinationFormCancel">取 消</el-button>
      </div>
    </zn-modal>
    <apply-form
      v-if="showApplyForm"
      ref="applyForm"
      @close="showApplyForm = false"
      @refresh="refresh"
    />
    <doc-dialog ref="triggerDocDialog" />
    <new-version ref="newVersion" @reload="getList()" />
    <createContract ref="createContract" @applyAudit="applyAudit" />
    <batchCreateContract ref="batchCreateContract" @applyAudit="applyAudit"/>
  </div>
</template>

<script>
import { getContractTypeEnable } from '@/api/conf/contractType'
import orgSelect from '@/components/OrgSelect'
import applyForm from './apply.vue'
import docDialog from '../../components/BizDialog/DocDialog/index.vue'
import newVersion from './newVersion.vue'
import createContract from './createContract.vue'
import batchCreateContract from './batchCreateContract.vue'
import {
  listContractDraft,
  delContractDraft
} from '@/api/contract/contractDraft'
import { synergySend } from '@/api/contract/collab'
export default {
  dicts: ['CONTRACT_REVIEW_STATUS'],
  components: { orgSelect, applyForm, docDialog, newVersion, createContract, batchCreateContract },
  data() {
    return {
      contractCollaboratorsArray: [],
      // 合同类型
      contractTypeOptions: [],
      contractType: [],
      templateListLoading: false,
      templateList: [],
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
      // 合同草拟表格数据
      contractDraftList: [],
      // 弹出层标题
      title: '',
      showApplyForm: false,
      // 是否显示协同弹出层
      collaboratorsOpen: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        contractName: undefined,
        contractType: undefined,
        contractTypeArray: undefined,
        contractCollaborators: undefined,
        createTimeRange: []
      },

      coordinationForm: {},
      refreshChannel: undefined,
    }
  },
  created() {
    this.getList()
    this.getContractType()

    // 监听更新事件
    this.refreshChannel = new BroadcastChannel('refresh-channel')
    this.refreshChannel.onmessage = (event) => {
      if (event.data === 'collateUpdate') {
        this.getList()
        this.$EventBus.$emit("updateTipCount");
      } 
    }
    this.$EventBus.$on("reloadPage", (data) => {
      this.showApplyForm = false;
      this.getList();
    });

    //如果有openId,打开审批单
    if (this.$route.query.openId) {
      this.showApplyForm = true
      this.$nextTick(() => {
        this.$refs.applyForm.init(this.$route.query.openId)
      })
    }

  },
  beforeDestroy(){
    //移除监听事件
    this.$EventBus.$off("reloadPage")
    // 关闭通道以取消绑定
    this.refreshChannel.close();
  },
  methods: {
    // 显示合同审批申请框
    showApply(row) {
      this.showApplyForm = true
      this.$nextTick(() => {
        this.$refs.applyForm.init(row.id)
      })
    },
    // 发起合同之后，打开审批页面
    applyAudit(row) {
      this.getList();
      this.showApply(row);
    },
    // 更多操作
    handleCommand(command, row) {
      switch (command) {
        case 'handleCheck':
          this.showApply(row)
          break
        case 'handleDownload':
          this.handleDownload(row)
          break
        case 'handleDelete':
          this.handleDelete(row)
          break
        case 'handleUpdateFile':
          this.handleUpdateFile(row)
          break
        case 'handleUpdate':
          this.handleUpdate(row)
          break
        default:
          break
      }
    },
    editDoc(row) {
      const pathInfo = this.$router.resolve({ path: '/contractFileEdit', query: { id: row.id }})
      window.open(pathInfo.href, '_document')
    },
    intoCollab(row) {
      const pathInfo = this.$router.resolve({
        path: '/WordEditor/Synergy',
        query: { id: row.id }
      })
      window.open(pathInfo.href, '_document')
    },

    handleDownload(row) {
      this.$refs.triggerDocDialog.show(row.id, row.contractName)
    },

    /** 查询合同类型 */
    getContractType() {
      getContractTypeEnable().then((response) => {
        this.contractTypeOptions = response.data
      })
    },
    /** 查询合同草拟列表 */
    getList() {
      this.loading = true
      listContractDraft(this.queryParams).then((response) => {
        this.contractDraftList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    // coordinationFormCancel() {
    //   this.collaboratorsOpen = false
    // },

    // 表单重置
    resetCoordinationForm() {
      this.coordinationForm = {
        contractCollaboratorsArray: undefined
      }
      this.resetForm('coordinationForm')
    },
    refresh() {
      this.showApplyForm = false
      this.handleQuery()
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.queryParams.contractType = JSON.stringify(
        this.queryParams.contractTypeArray
      )
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm('queryForm')
      this.queryParams.contractType = undefined
      this.queryParams.contractTypeArray = undefined
      this.handleQuery()
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map((item) => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleBatchAdd(){
       this.$refs.batchCreateContract.add()
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.$refs.createContract.add()
    },
    coordinationFormCancel() {
      this.$refs.ZnModalSynergy.close()
      // this.collaboratorsOpen = false;
    },
    async handleCollaborators(row) {
      this.loading = true
      try {
        const res = await synergySend({
          contractId: row.id,
          initRemark: '',
          contractCollaborators: []
        })
        this.$modal.msgSuccess('操作成功！')
        this.getList()
        this.loading = false
        this.intoCollab(row)
      } catch (e) {
        this.loading = false
      }
      return
      // let contractCollaboratorsArray = [];
      // const  collaborators = await defaultCollaborators(row.id)
      // if(collaborators){
      //   contractCollaboratorsArray = collaborators.data.map(item=>{
      //     return { ...item,disabled:true }
      //   })
      // }
      // this.resetCoordinationForm();
      // const id = row.id;

      // getContractDraft(id).then(({ data }) => {
      //   if (data.contractCollaborators) {
      //     contractCollaboratorsArray = JSON.parse('[{"id":"1705758893224476674","parentId":"dept1705758723095117826","name":"testuser002"}]');
      //   }

      //   this.loading = false;

      //   Object.assign(this.coordinationForm, {
      //     id,
      //     contractCollaboratorsArray,
      //   });

      //   this.buttonLoading = false;
      //   this.$refs.ZnModalSynergy.open();
      //   // this.collaboratorsOpen = true;
      //   this.title = "添加协同人";
      // });
    },
    collaboratorsChange(value) {},
    async submitCoordinationForm(formName) {
      try {
        const valid = await this.$refs[formName].validate()
        if (!valid) {
          this.buttonLoading = false
          return
        }
        const {
          id: contractId,
          initRemark,
          contractCollaboratorsArray: contractCollaborators
        } = this.coordinationForm
        // console.log(contractId, initRemark, contractCollaborators);
        const res = await synergySend({
          contractId,
          initRemark,
          contractCollaborators
        })
        // console.log(res);
        this.$modal.msgSuccess('添加协同人成功')
        this.collaboratorsOpen = false
        this.getList()
        this.buttonLoading = false
        this.$refs.ZnModalSynergy.close()
      } catch (e) {
        this.buttonLoading = false
      }
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.$refs.createContract.updateContract(row)
    },
    /** 上传新版本 */
    handleUpdateFile(row) {
      this.$refs.newVersion.showDialog(row.id)
    },

    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids
      const contractName = row.contractName
      this.$modal
        .confirm('是否确认删除合同合同名称为"' + contractName + '"的数据项？')
        .then(() => {
          this.loading = true
          return delContractDraft(ids)
        })
        .then(() => {
          this.loading = false
          this.getList()
          this.$modal.msgSuccess('删除成功')
        })
        .finally(() => {
          this.loading = false
        })
    }
    // /** 锁定/解锁协同 */
    // handleLockOrUnlock(row) {
    //   let text = row.coordinationStatus == "1" ? "锁定" : "解锁";
    //   let status = row.coordinationStatus == "1" ? "2" : "1";
    //   this.$modal
    //     .confirm(
    //       '是否确认"' + text + '"名称为"' + row.contractName + '"的合同？'
    //     )
    //     .then(() => {
    //       this.loading = true;
    //       return changeCoordinationStatus(row.id, status);
    //     })
    //     .then(() => {
    //       this.loading = false;
    //       this.getList();
    //       this.$modal.msgSuccess(text + "成功");
    //     })
    //     .finally(() => {
    //       this.loading = false;
    //     });
    // },

  }
}
</script>
<style lang="scss" scoped>
.form-header-custom {
  display: flex;
  justify-content: space-between;
  align-items: center;
  border-bottom: 1px solid #dcdfe6;
  .form-header-title {
    display: inline-block;
    padding: 10px 0;
    font-size: 16px;
    font-weight: 600;
  }
}

.template-number {
  padding: 10px;
  color: #909399;
}

.template-title {
  padding: 10px;
  font-size: 16px;
  line-height: 1.5;
  //设置只显示一行，超过一行显示...
  white-space: nowrap;
  text-overflow: ellipsis;
  overflow: hidden;
}

.template-info {
  padding: 10px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  font-size: 12px;

  &.bg {
    background: #ebeef5;
  }

  .template-time {
    color: #909399;
  }
}
</style>
