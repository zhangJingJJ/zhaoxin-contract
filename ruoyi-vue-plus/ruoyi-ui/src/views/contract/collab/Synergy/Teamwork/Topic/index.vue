<template>
  <div style="display: flex;flex-direction: column;height: 100%;overflow: hidden;">
    <div style="position: relative;">
      <el-tabs v-model="queryParams.status" style="overflow: hidden;height: 40px;" @tab-click="getQuery">
        <el-tab-pane label="未审查 " name="0" />
        <el-tab-pane label="已审查 " name="1" />
      </el-tabs>
      <el-select v-model="queryParams.userType" size="mini" style="width: 100px;position: absolute;right: 10px;top: 5px;" @change="getQuery">
        <el-option value="" label="全部" />
        <el-option label="仅我创建" value="1" />
        <el-option label="仅我审查" value="2" />
      </el-select>
    </div>
    <div v-infinite-scroll="onScrollLoad" style="overflow: auto;padding: 10px 0;height: calc(100vh - 160px)">
      <div v-if="queryParams.status==0 && contract.coordinationStatus==1" style="text-align: center;padding: 11px 10px 16px 10px;">
        <el-button icon="el-icon-position" size="small" style="width: 300px;" type="primary" plain @click="fnsemd(contract.role)">发起{{ contract.role==2?'求助':'风险提醒' }}</el-button>
      </div>
      <el-radio-group v-model="selected" class="zn-radio-list" value-key="id" size="small">

        <el-radio v-for="(item,index) in arrList" :key="index" :label="item" border @change="onRadio(item)">
          <div style="display:flex;justify-content: space-between">
            <el-tag v-if="item.type==1" type="danger" size="small" effect="dark">提醒</el-tag>
            <el-tag v-else type="warning" size="small" effect="dark">求助</el-tag>
            <div style=" cursor: pointer;color: #1890ff;" @click="showModalTopic(item)"><i class="el-icon-s-order" style="font-size: 20px" /> </div>
          </div>
          <div style="margin: 8px 0;" class="text">{{ item.remarks }} </div>
          <div class="content-box">
            <ul>
              <li style="padding: 5px 0;"> <span>协同人：{{ item.checkersName }}</span></li>
              <li style="padding: 5px 0;padding-bottom: 0">
                <span>发起人：{{ item.createUserName }} </span>
                <span style="margin-left: 20px;">发起时间：{{ item.timeFormat }}</span>
              </li>
            </ul>

            <!--            <el-button v-if="item.buttonType==1 && contract.coordinationStatus==1 && queryParams.status==0" @click="onDialogueSend('msgAuditYes',{infoId:item.id,status:'0',remark:'我没意见'},item,index)" class="btn" size="mini" type="primary">完成</el-button>-->
            <!--            <el-button v-if="item.buttonType==2 && contract.coordinationStatus==1 && queryParams.status==0" @click="onChuiban({id:item.id,checkers:item.checkers})" class="btn" size="mini" >催办</el-button>-->
            <el-button v-if="item.buttonType==2 && contract.coordinationStatus==1 && queryParams.status==0" class="btn" size="mini" type="primary" @click="onDialogueSend('msgAuditOver',{infoId:item.id},item,index)">完成</el-button>
            <el-button v-if="item.buttonType==3 && contract.coordinationStatus==1 && queryParams.status==0" class="btn" size="mini" type="primary" @click="onDialogueSend('msgAuditReset',{infoId:item.id},item,index)">重新审批</el-button>
          </div>
        </el-radio>
      </el-radio-group>

    </div>
    <ModalReminder ref="ModalReminder" @change="onModalTopic" />
    <ModalTopic ref="ModalTopic" />
  </div>
</template>
<script>
import ModalReminder from './ModalReminder'
import ModalTopic from './ModalTopic'
import { collabInfo, PostCollabNotify } from '@/api/WordEditor'
import { mapGetters } from 'vuex'
import { msgSend, msgAuditOver, msgAuditReset } from '@/api/WordEditor'
import dayjs from 'dayjs'
import Template from '@/views/notify/template/index.vue'
export default {
  name: 'TeamworkTopic',
  components: { Template, ModalReminder, ModalTopic },
  computed: {
    ...mapGetters(['userInfo'])
  },
  inject: ['contractId', 'curFile', 'contract'],
  data() {
    return {
      activeName: 'first',
      valueKey: 'id',
      selected: '',
      arrList: [],
      queryParams: {
        userType: '',
        status: '0',
        contractId: undefined,
        fileId: undefined
      }
    }
  },
  watch: {
    'curFile.id': {
      immediate: true,
      handler(newV, oldV) {
        if (this.curFile.id) this.getQuery()
      }
    }
  },
  mounted() {
  },
  methods: {
    onChuiban(row) {
      this.$confirm('您确定要发起催办吗？').then(async() => {
        await PostCollabNotify({ id: row.id })
        this.$message.success('操作完成')
      }).finally(() => {})
    },
    onScrollLoad() {

    },
    onRadio(row, init = false) {
      this.selected = row
      this.$emit('change', row)
      try {
        console.log(row.position)
        if (row && row.position) {
          // this.yozo().selectBookmark(row.position)
        }
      } catch (e) {
        // console.log(11111,e)
      }
    },
    async onDialogueSend(type, { infoId, status, remark }, row, index) {
      const res = await this.$confirm('您确定执行该操作吗？', '操作提示')

      if (!res) return
      const typeFn = {
        msgAuditOver: ({ infoId }) => msgAuditOver(infoId),
        msgAuditReset: ({ infoId }) => msgAuditReset(infoId),
        msgAuditYes: (data) => msgSend(data)
      }
      await typeFn[type]({ infoId, status, remark })
      if (type !== 'msgAuditYes') {
        this.selected = ''
        this.arrList.splice(index, 1)
        index = index > 0 ? index - 1 : 0
      }
      this.onRadio(this.arrList[index] || null)
      this.$message.success('操作成功')
      // this.getQuery()
    },
    onModalTopic(name) {
      // if(name) this.yozo().addBookmark(name)
      this.getQuery()
    },
    async getQuery() {
      this.selected = ''
      this.$emit('tab-change', this.queryParams.status)
      this.queryParams.fileId = this.curFile.id
      this.queryParams.contractId = this.contractId
      let { rows } = await collabInfo(this.queryParams)
      rows = rows.map((item, index) => {
        if (!item.checkers) return item
        const checkers = JSON.parse(item.checkers)
        const names = checkers.map(item2 => item2.name)
        item.checkersName = names.join('、')
        if (index == 0 && !this.selected) this.onRadio(item, true)
        item.timeFormat = dayjs(item.createTime).format('YYYY-MM-DD')
        return item
      })
      this.arrList = rows
    },
    showModalTopic(row) {
      this.$refs.ModalTopic.open({
        type: 'MsgTopic',
        //  1提醒 2求助  0没有意见 1有意见 2完成审查 3重新审
        title: `[${row.createUserName}]发起${row.type == 1 ? '提醒' : '求助'}`,
        desc: row.remarks,
        quote: row.content, dateTime: row.createTime })
    },
    fnsemd(role) {
      const data = {
        type: role,
        fileId: this.curFile.id,
        contractId: this.contractId
        // content : this.yozo().getSelectContent() ||'',
      }
      data.position = data.content ? `COLLA${new Date().getTime()}` : ''
      this.$refs.ModalReminder.open(data)
    },
    handleClick() {

    }
  }

}
</script>
<style lang="scss">
.text{
  line-height: 1.7;
  overflow: hidden;
  white-space: nowrap;
  text-overflow:ellipsis;
  display: inline-block;
  word-wrap: break-word;
  white-space: break-spaces;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp:2;
  font-size: 14px;
  -webkit-box-orient: vertical;
}
.el-tabs__nav-wrap::after{
  height: 1px!important;
}
.el-tabs__nav-wrap {
  padding: 0 10px;
}
body,dl,dd,p,h1,h2,h3,h4,h5,h6{margin:0;}
ol,ul{margin:0;padding:0;list-style:none;}
a{text-decoration:none;}
img{border:none;}
.zn-radio-list {
  width: 100%;
.btn{
  padding: 2px 15px;height: 28px;

}
  .content-box {
    color: #999;font-size: 12px;display: flex;justify-content: space-between;align-items: flex-end;
  }
}

.zn-radio-list .el-radio {
  height: 100%;
  width: 100%;
  margin:5px 0px!important;
  border: none;
  border-left: 4px solid transparent;
  padding: 0;
}
.zn-radio-list .is-checked{
  border-left: 4px solid #1890ff;
  background: rgba(236, 245, 255, 1)
}
.zn-radio-list .el-radio__input{
  display: none;
}
.zn-radio-list .el-radio__label {
  display: flex;
  flex-direction: column;
  padding: 10px;
}
</style>
