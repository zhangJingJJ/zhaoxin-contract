<template>
  <div>
    <div class="notice_right" style="margin-bottom: 10px">
      <div class="notice_title">
        <div class="title_left">
          <span>常用功能</span>
        </div>
        <div class="title_right">
          <el-button
            icon="el-icon-setting"
            circle
            @click="showAllList"
          />
        </div>
      </div>
      <div style="margin: 0 20px 20px 20px">
        <el-row>
          <el-col v-for="(item, index) in functionList" :key="index" :span="12">
            <div class="function">{{ item.title }}</div>
          </el-col>
        </el-row>
      </div>
    </div>

    <el-dialog
      title="常用功能"
      :visible.sync="dialogVisible"
      width="50%"
      :close-on-click-modal="false"
    >
      <div>
        <h3>已添加：</h3>
        <div class="itemContainer">
          <div v-for="(item, index) in selectedList" :key="index" class="item">
            <el-button size="small" @click="deleteFunction(item)">{{ item.title }}</el-button>
            <i
              class="el-icon-minus deleteIcon"
              @click="deleteFunction(item)"
            />
          </div>
        </div>
        <h3>全部功能：</h3>
        <div class="itemContainer">
          <div v-for="(item, index) in allList" :key="index" class="item">
            <el-button size="small" :disabled="!canAdd(item)" @click="addFunction(item)">{{
              item.title
            }}</el-button>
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
        <el-button
          type="primary"
          @click="submitChange"
        >确 定</el-button>
      </span>
    </el-dialog>
  </div>
</template>
<script>
export default {
  components: {},
  props: {},
  data: function() {
    return {
      dialogVisible: false,
      allList: [
        { key: '1', title: '消息1', to: '' },
        { key: '2', title: '合作方管理', to: '' },
        { key: '3', title: '合作方管理', to: '' },
        { key: '4', title: '合作方管理', to: '' },
        { key: '5', title: '合作方管理', to: '' },
        { key: '6', title: '合作方管理', to: '' },
        { key: '7', title: '合作方管理', to: '' },
        { key: '8', title: '合作方管理', to: '' },
        { key: '9', title: '合作方管理', to: '' }
      ],
      functionList: [],
      selectedList: []
    }
  },
  computed: {},
  watch: {},
  created() {},
  mounted() {
    this.setFunctionList()
  },
  methods: {
    setFunctionList(list) {
      this.functionList = [
        { key: '1', title: '消息1', to: '' },
        { key: '2', title: '合作方管理', to: '' },
        { key: '3', title: '合作方管理', to: '' }
      ]
    },
    showAllList() {
      this.dialogVisible = true
      this.selectedList = Object.assign([], this.functionList)
      // console.log(this.selectedList);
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
      this.functionList = this.selectedList
      this.dialogVisible = false
    }
  }
}
</script>
<style lang="scss" scoped>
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
