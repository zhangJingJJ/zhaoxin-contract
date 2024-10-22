<template>
  <div style="width: 800px;height: 100vh;display: flex;flex-direction: column;border-left:1px solid #eee;">
    <div style="height: 55px;background: #fff;display: flex;align-items: center;justify-content: space-between;padding:12px;border-bottom: 1px solid #eee;">
      <div>
        <span style="margin-right: 5px;">协同管理</span>
      </div>
      <SelectUsers v-model="arrSelectUsers" :exclude="excludeUser" />
    </div>
    <div style="display: flex;flex:1;">
      <!-- :list=""  @load=""-->
      <TeamworkTopic style="flex:1;background: #fff;" @tab-change="onTopicTab" @change="onTeamworkTopic" />
      <TeamworkChat ref="chat" :disabled.sync="isDisabledSend" :chat-lists="chatLists" :my-id="1" style="flex:1;border-left: 1px solid #eee;" @send="onTeamworkChatSend">
        <span slot="gg">{{ msg.createBy == this.userInfo.userName?'@审查人':'@发起人' }}</span>
      </TeamworkChat>
    </div>
  </div>
</template>
<script>
import SelectUsers from './SelectUsers'
import TeamworkChat from './Chat'
import TeamworkTopic from './Topic'
import { collabUsers, msgSend, msgLists } from '@/api/WordEditor'
import { mapGetters } from 'vuex'
export default {
  name: 'Teamwork',
  components: { SelectUsers, TeamworkChat, TeamworkTopic },
  inject: ['contractId', 'curFile'],
  computed: {
    ...mapGetters(['userInfo'])
  },
  data() {
    return {
      isDisabledSend: false,
      excludeUser: [],
      arrSelectUsers: [],
      chatLists: [],
      msg: {}
    }
  },
  mounted() {
    // this.userInfo.userId
    this.excludeUser = [this.userInfo.userId]
    this.getSelectUsers()
  },
  methods: {
    onTopicTab(id) {
      this.isDisabledSend = true
      // if(id==1){
      //   this.isDisabledSend = true
      // }else{
      //   this.isDisabledSend = false
      // }
      if (this.$refs.chat) {
        this.$refs.chat.clear()
      }
    },
    async getMsgLists() {
      this.$refs.chat.clear()
      this.chatLists = [
        { type: 'MsgTopic',
          //  1提醒 2求助  0没有意见 1有意见 2完成审查 3重新审
          title: `[${this.msg.createUserName}]发起${this.msg.type == 1 ? '提醒' : '求助'}`,
          desc: this.msg.remarks,
          quote: this.msg.content, dateTime: this.msg.createTime }
      ]
      const res = await msgLists({ infoId: this.msg.id })
      const rows = res.rows.map(item => {
        const msg = {}
        msg.type = 'MsgSystem'
        if (item.status == 1) { // 系统消息
          msg.type = this.userInfo.userId == item.checkUserId ? 'ChatRight' : 'ChatLeft'
        } else if (item.status == 0) {
          // remarks
          item.remark = `${item.checkUserName}没有意见`
        } else if (item.status == 2) {
          // remarks
          item.remark = `${item.checkUserName}完成审查`
        } else if (item.status == 3) {
          // remarks
          item.remark = `${item.checkUserName}重新审`
        }
        msg.content = item.remark
        msg.userAvatar = item.checkUserName
        msg.userName = item.checkUserName
        msg.dateTime = item.createTime
        msg.userId = item.checkUserId
        return msg
      })
      this.chatLists = [...this.chatLists, ...rows]
    },
    async onTeamworkTopic(row) {
      // console.log(row.status == 1?true:false)
      // this.isDisabledSend = row.status == 1?true:false
      if (row.status == 0) {
        this.isDisabledSend = false
      }
      if (row.buttonType == 0) {
        this.isDisabledSend = true
      }
      this.$refs.chat.clear()
      if (row) {
        this.msg = row
        this.getMsgLists()
      }
    },
    async onTeamworkChatSend(data) {
      if (!this.msg.id) {
        this.$message.error('请选审查数据源！')
        return
      }
      if (!data.content) {
        this.$message.error('发送内容不能为空！')
        return
      }
      await msgSend({ infoId: this.msg.id, status: 1, remark: data.content })
      this.getMsgLists()
      // this.$refs.chat.pushMsg()
    },
    async getSelectUsers() {
      const res = await collabUsers(this.contractId)
      this.arrSelectUsers = res.rows
    }
  }
}
</script>
<style lang="scss">

textarea:focus-visible {
  outline:none
}
/*div::-webkit-scrollbar{*/

/*  background-color: transparent;*/
/*}*/
/*div::-webkit-scrollbar-thumb {*/
/*  width: 4px;*/
/*  height: 4px;*/
/*  background-color: #eee;*/
/*}*/

</style>
