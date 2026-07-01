<template>
  <div>
    <el-card shadow="never" class="portal-eChart-box v2-quick-card">
      <div slot="header" class="portal-common-title">
        <span>常用功能</span>
        <div
          class="title_right"
          style="position: absolute; top: 10px; right: 15px"
        >
          <el-button
            icon="el-icon-setting"
            circle
            size="mini"
            @click="showAllList"
          />
        </div>
      </div>
      <div
        class="eChart-box-body scroll-custom"
        style="
          height: calc(100vh - 430px);
          min-height: 320px;
          overflow-y: auto;
          overflow-x: hidden;
        "
      >
        <div class="v2-quick-list">
          <div
            v-for="(item, index) in functionList"
            :key="index"
            v-hasPermi="[item.permission]"
            class="v2-quick-item"
            @click="toPage(item)"
          >
            <span class="v2-quick-dot" :style="{ background: getColor(index) }" />
            <span class="v2-quick-text">{{ item.title }}</span>
            <i class="el-icon-arrow-right v2-quick-arrow" />
          </div>
        </div>
      </div>
    </el-card>

    <el-dialog
      title="常用功能"
      :visible.sync="dialogVisible"
      width="50%"
      :close-on-click-modal="false"
    >
      <div>
        <h3>已添加：</h3>
        <div class="itemContainer">
          <div
            v-for="(item, index) in selectedList"
            :key="index"
            v-hasPermi="[item.permission]"
            class="item"
          >
            <el-button size="small" @click="deleteFunction(item)">{{
              item.title
            }}</el-button>
            <i
              class="el-icon-minus deleteIcon"
              @click="deleteFunction(item)"
            />
          </div>
        </div>
        <h3>全部功能：</h3>
        <div class="itemContainer">
          <div
            v-for="(item, index) in allList"
            :key="index"
            v-hasPermi="[item.permission]"
            class="item"
          >
            <el-button
              size="small"
              :disabled="!canAdd(item)"
              @click="addFunction(item)"
            >{{ item.title }}</el-button>
            <i
              v-show="canAdd(item)"
              class="el-icon-plus addIcon"
              @click="addFunction(item)"
            />
          </div>
        </div>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="submitChange">确 定</el-button>
      </span>
    </el-dialog>
  </div>
</template>
<script>
import { changeUserConfig } from '@/api/system/user'
import { mapGetters } from 'vuex'
export default {
  computed: {
    ...mapGetters(['config'])
  },
  components: {},
  props: {},
  data: function() {
    return {
      dialogVisible: false,
      allList: [
        {
          key: 'draft',
          title: '合同创建',
          to: '/contract/contractDraft',
          permission: 'contract:contractDraft:list'
        },
        {
          key: 'audit',
          title: '合同审签跟踪',
          to: '/contract/contractAudit',
          permission: 'contract:contractDraft:list'
        },
        {
          key: 'auditManage',
          title: '审批管理',
          to: '/auditFlow/contractAuditForm',
          permission: 'contract:contractAuditForm:list'
        },
        {
          key: 'partner',
          title: '合作方管理',
          to: '/partner/contractCounterpart',
          permission: 'conf:contractCounterpart:list'
        },
        {
          key: 'user',
          title: '用户管理',
          to: '/deptUser/user',
          permission: 'system:user:list'
        },
        {
          key: 'dept',
          title: '部门管理',
          to: '/deptUser/dept',
          permission: 'system:dept:list'
        }
      ],
      defaultList: [
        { key: 'draft', title: '合同创建', to: '/contract/contractDraft' },
        { key: 'audit', title: '合同审签跟踪', to: '/contract/contractAudit' },
        { key: 'auditManage', title: '审批管理', to: '/auditFlow/contractAuditForm' },
        {
          key: 'partner',
          title: '合作方管理',
          to: '/partner/contractCounterpart',
          permission: 'conf:contractCounterpart:list'
        }
      ],
      functionList: [],
      selectedList: [],
      colorList: [
        '#5470c6',
        '#91cc75',
        '#fac858',
        '#73c0de',
        '#3ba272',
        '#fc8452',
        '#9a60b4',
        '#ea7ccc'
      ]
    }
  },
  watch: {},
  created() {},
  mounted() {
    this.setFunctionList()
  },

  methods: {
    toPage(item) {
      this.$router.push({ path: item.to })
    },
    setFunctionList() {
      let list = []
      if (this.config && this.config.functionList) {
        list = this.config.functionList
      } else {
        list = this.defaultList
      }

      const keyList = list.map((obj, index) => {
        return obj.key
      })

      this.allList.forEach((res) => {
        if (keyList.indexOf(res.key) !== -1) {
          this.functionList.push(res)
        }
      })
      // console.log(this.functionList);
      return this.functionList
    },
    getColor(index) {
      return this.colorList[index % this.colorList.length]
    },
    showAllList() {
      this.dialogVisible = true
      this.selectedList = Object.assign([], this.functionList)
    },
    addFunction(data) {
      this.selectedList.push(data)
    },
    deleteFunction(data) {
      this.selectedList.splice(this.selectedList.indexOf(data), 1)
    },
    canAdd(data) {
      const keyList = this.selectedList.map((obj, index) => {
        return obj.key
      })

      return keyList.indexOf(data.key) === -1
    },
    submitChange() {
      if (!this.config) {
        this.config = {}
      }
      this.config.functionList = this.selectedList
      const string = JSON.stringify(this.config)

      changeUserConfig(this.config).then((res) => {
        this.functionList = this.selectedList
        this.dialogVisible = false
        this.$message.success('修改成功')
      })
    }
  }
}
</script>
<style lang="scss" scoped>
.v2-quick-card {
  ::v-deep .portal-common-title {
    span {
      font-size: 16px;
      font-weight: 600;
      color: #1f2a44;
      padding-left: 10px;
      border-left: 3px solid #4361ee;
    }
  }
}

.v2-quick-list {
  padding: 4px 16px 16px;
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.v2-quick-item {
  display: flex;
  align-items: center;
  height: 46px;
  padding: 0 14px;
  background: #f7f8fc;
  border-radius: 10px;
  cursor: pointer;
  transition: all 0.2s;

  .v2-quick-dot {
    width: 8px;
    height: 8px;
    border-radius: 50%;
    margin-right: 12px;
    flex-shrink: 0;
  }

  .v2-quick-text {
    flex: 1;
    font-size: 14px;
    color: #303133;
    overflow: hidden;
    text-overflow: ellipsis;
    white-space: nowrap;
  }

  .v2-quick-arrow {
    color: #c0c4cc;
    font-size: 13px;
    transition: transform 0.2s, color 0.2s;
  }

  &:hover {
    background: #eef1fb;
    transform: translateX(2px);

    .v2-quick-text {
      color: #4361ee;
    }

    .v2-quick-arrow {
      color: #4361ee;
      transform: translateX(2px);
    }
  }
}

.itemContainer {
  display: flex;
  flex-direction: row;
  flex-wrap: wrap;

  .item {
    margin-right: 15px;
    width: auto;
    margin-bottom: 15px;

    .deleteIcon {
      background-color: rgb(255, 73, 73);
      color: white;
      border-radius: 14px;
      font-weight: 600;
      font-size: 8px;
      width: 14px;
      height: 14px;
      line-height: 14px;
      text-align: center;
      position: relative;
      top: -14px;
      left: -7px;
    }
    .addIcon {
      background-color: rgb(20, 114, 255);
      color: white;
      border-radius: 14px;
      font-size: 8px;
      font-weight: 600;
      width: 14px;
      height: 14px;
      line-height: 14px;
      text-align: center;
      position: relative;
      top: -14px;
      left: -7px;
    }
  }
}
</style>
