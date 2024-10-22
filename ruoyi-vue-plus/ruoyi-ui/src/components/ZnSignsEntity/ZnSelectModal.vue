<template>
  <ZnModal
    ref="znSignsEntityModal"
    padding="10px"
    footer
    title="添加签约方"
    width="1200px"
    @ok="onOk"
  >
    <div style="margin-bottom:20px;">
      <h3 style="margin-top:0">请选择签约方类型：</h3>

      <el-radio v-model="tabsActive" label="my" border @input="selectMy">我方签约主体</el-radio>
      <el-radio v-model="tabsActive" label="he" border @input="selectHe">合作方</el-radio>

    </div>
    <div style="border:1px solid #ccc; padding:15px;">
      <h4 v-show="tabsActive == 'my'" style="margin-top:0">选择我方主体</h4>
      <component
        :is="'ZnTab2'"
        v-show="tabsActive == 'my'"
        ref="znTabTable2"
        v-model="selectTable"
        @getData="getData"
      />
      <Info
        v-show="tabsActive == 'my'"
        :select="select"
        :contacts-list="contactsList"
        :bank-list="bankList"
        @selectTable="selectInfoTable"
        @changeContact="changeContact"
      />
      <h4 v-show="tabsActive == 'he'" style="margin-top:0">选择合作方</h4>
      <component
        :is="'ZnTab1'"
        v-show="tabsActive == 'he'"
        ref="znTabTable1"
        v-model="selectTable"
        @getData="getData"
      />

      <Info
        v-show="tabsActive == 'he'"
        :select="select"
        :contacts-list="contactsList"
        :bank-list="bankList"
        @selectTable="selectInfoTable"
        @changeContact="changeContact"
      />
    </div>
  </ZnModal>
</template>
<script>
import { mapGetters } from 'vuex'
import ZnTab1 from './ZnTab1'
import ZnTab2 from './ZnTab2'
import Info from './Info.vue'
export default {
  name: 'ZnSelectModal',
  components: { ZnTab1, ZnTab2, Info },
  props: {
    bodyPadding: {
      type: String,
      default: '30px 20px'
    }
  },
  data() {
    return {
      comps: { he: ZnTab1, my: ZnTab2 },
      tabs: [
        { key: 'my', name: '我方签约主体' },
        { key: 'he', name: '合作方' }
      ],
      signType: 1,
      selectTable: {},
      tabsActive: 'my',
      dialogVisible: false,
      select: {},
      contactsList: [],
      bankList: [],
      selectRef: ''
    }
  },
  computed: {
    ...mapGetters(['userInfo'])
  },
  methods: {
    selectMy() {
      this.$refs.znTabTable2.cancelSelect()
      this.$refs.znTabTable1.cancelSelect()
      this.select = {}
      this.contactsList = []
      this.bankList = []
      this.selectRef = ''
    },
    selectHe() {
      this.$refs.znTabTable2.cancelSelect()
      this.$refs.znTabTable1.cancelSelect()
      this.select = {}
      this.contactsList = []
      this.bankList = []
      this.selectRef = ''
    },
    selectInfoTable(flag, table) {
      this.$refs[this.selectRef].setTableVal(flag, table)
    },
    getData(flag, select, contactsList, bankList) {
      if (flag == 'znTab1') {
        (this.tabsActive = 'he'), (this.selectRef = 'znTabTable1')
        this.$refs.znTabTable2.cancelSelect()
      }
      if (flag == 'znTab2') {
        (this.tabsActive = 'my'), (this.selectRef = 'znTabTable2')
        this.$refs.znTabTable1.cancelSelect()
      }
      this.select = select
      this.contactsList = contactsList
      this.bankList = bankList
    },
    onOk() {
      if (this.selectRef == '') {
        // 发送提醒
        this.$message.warning('请选择一个签约方')
        return
      }
      const data = {
        signType: this.signType,
        tab: this.tabsActive,
        row: this.$refs[this.selectRef].getSelect()
      }
      this.$emit('change', data)
      this.$refs.znSignsEntityModal.close()
    },
    open(flag) {
      this.signType = flag
      this.tabsActive = 'my'
      this.$refs.znSignsEntityModal.open()
      this.select = {}
      this.contactsList = []
      this.bankList = []
      this.selectRef = ''
    },
    changeContact(data) {
      this.contactsList = data
      this.select.table2 = data[0]
    }
  }
}
</script>
<style lang="scss">
:root {
  --znModalPadding: 30px 20px;
}
.znModal {
  .el-dialog__body {
    padding: var(--znModalPadding);
    //max-height: 70vh;
    overflow: hidden;
    overflow-y: auto;
  }
  .el-dialog__footer {
    border-top: 1px solid #eeeeee;
    padding: 10px;
    text-align: center;
  }
}
</style>
