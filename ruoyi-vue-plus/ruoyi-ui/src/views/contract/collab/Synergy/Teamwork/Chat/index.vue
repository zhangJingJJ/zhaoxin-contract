<template>
  <div class="zn-chat">
    <!--    <div style="padding: 2px 10px 0px;-->
    <!--    height: 40px;-->
    <!--    overflow: hidden;-->
    <!--    position: relative;-->
    <!--    cursor: pointer;-->
    <!--    border-bottom: 1px solid #dfe4ed;">-->
    <!--      <div style="font-size: 12px;">李四提问了共卡卡</div>-->
    <!--      <div style="color: #999;font-size: 12px;">三大航空黑色柳丁哈萨克等哈手打，三大萨克等哈手打...</div>-->
    <!--      <div style="position: absolute;right: 5px;top: 24%;font-size: 10px;">-->
    <!--         <i class="el-icon-arrow-right" style="font-size: 20px;"></i>-->
    <!--      </div>-->
    <!--     <div style="padding: 10px;background: #f9f9f9;font-size: 12px;margin-top: 10px;">-->
    <!--       稍等哈力度偶的哦速度阿萨老大奶萨，多喝水快点哈看的华师大-->
    <!--       稍等哈力度偶的哦速度阿萨老大奶萨，多喝水快点哈看的华师大-->
    <!--       稍等哈力度偶的哦速度阿萨老大奶萨，多喝水快点哈看的华师大-->
    <!--     </div>-->
    <!--      <div style="font-size: 10px;border-top: 1px dashed #eee;text-align: center;padding: 2px;color: #1890ff;position: absolute;-->
    <!--    bottom: 0px;-->
    <!--    width: 100%;-->
    <!--    left: 0;">-->

    <!--&lt;!&ndash;        <i class="el-icon-arrow-down"></i> 查看更多&ndash;&gt;-->
    <!--        <i class="el-icon-arrow-up"></i> 收起-->
    <!--      </div>-->
    <!--      <div style="font-size: 10px;width: 70px;background: #eee;margin:4px auto;text-align: center;border-top-right-radius: 50px;border-top-left-radius: 50px;-->
    <!--    color: #1890ff;"> <i class="el-icon-arrow-down"></i> 展开 </div>-->

    <!--    </div>-->
    <div ref="chatList" class="zn-chat-List">
      <template v-for="(item,index) in arrList">
        <div v-if="isTime(arrList,index)" class="zn-chat-time">{{ item.dateTime }}</div>
        <TypeDialogue v-if="item.type=='ChatRight'" :value="item" mode="right" />
        <TypeDialogue v-if="item.type=='ChatLeft'" :value="item" mode="left" />
        <TypeSystem v-if="item.type=='MsgSystem'" :value="item" />
        <TypeTopic v-if="item.type=='MsgTopic'" :value="item" />
      </template>
    </div>
    <div class="zn-chat-reviewer">
      <slot name="gg" />
    </div>
    <div class="zn-chat-content">
      <textarea v-model="formModel.content" :disabled="disabled" placeholder="请输入内容" />
      <el-button :disabled="!formModel.content || disabled" class="send" type="primary" size="small" style="" @click="fnSend">发送</el-button>
    </div>
  </div>
</template>
<script>
import dayjs from 'dayjs'
import TypeDialogue from './TypeDialogue'
import TypeSystem from './TypeSystem'
import TypeTopic from './TypeTopic'
export default {
  name: 'TeamworkChat',
  components: { TypeDialogue, TypeSystem, TypeTopic },
  props: {
    disabled: {
      type: Boolean,
      default: false
    },
    chatLists: {
      type: Array,
      default: () => []
    },

    isSend: {
      type: Boolean,
      default: false
    },
    myId: {
      // 根据此ID判断显示聊天对话
      type: String | Number,
      default: ''
    },
    timeInterval: {
      type: Number,
      default: 5 // 相差5分钟插入一次时间
    }
    // value:{
    //   type:[], // {type:话题,对话,系统,时间,userName,userAvatar,content,dateTime,}
    //   default: []
    // },
  },
  data() {
    return {
      arrList: [
        // {type:'MsgTopic',
        //   title:'大河坎开始打',
        //   desc:'三大航空黑色柳丁哈萨克等哈手打',
        //   quote:'稍等哈力度偶的哦速度阿萨老大奶萨，多喝水快点哈看的华师大',dateTime:'2023-09-07 16:11:22'},
        // {type:'MsgSystem',content:'李四对该审查点没有意见',dateTime:'2023-09-08 16:11:22'},
        // {type:'ChatLeft',content:'河科大等会上课好客山东',userId:1,userName:'黑色短裤',userAvatar:'',dateTime:'2023-09-08 17:11:22'},
        // {type:'ChatRight',content:'合同原文：根据《中华人民共和国劳动法》、《中华人民共 和国劳动合同法》和有关法律、法规',userId:2,userName:'大河坎',userAvatar:'',dateTime:'2023-09-08 17:11:22'},
        //
      ],
      formModel: {
        content: '',
        reviewer: []
      }
    }
  },
  watch: {
    chatLists(v) {
      this.arrList = v
      this.$nextTick(() => { this.$refs.chatList.scrollTop = this.$refs.chatList.scrollHeight })
    }
  },
  methods: {
    clear() {
      this.formModel.content = ''
      this.arrList = []
      // this.$emit('update:disabled',false)
    },

    showModalTopic() {
      this.$refs.ModalTopic.open()
    },
    isTime(list, index) {
      if (index == 0) return true
      const date1 = dayjs(list[index].dateTime)
      const diff = date1.diff(list[index - 1].dateTime, 'minute', false)
      if (diff > this.timeInterval) return true
      return false
    },
    isMy(item) {
      return item.userId == this.myId
    },
    pushMsg(msg = { type: 'dialogue', content: '合同原文：根据《中华人民共和国劳动法》、《中华人民共 和国劳动合同法》和有关法律、法规', userId: 2, userName: '大河坎', userAvatar: '', dateTime: '2023-09-08 17:11:22' }) {
      this.arrList.push(msg)
      this.$nextTick(() => { this.$refs.chatList.scrollTop = this.$refs.chatList.scrollHeight })
    },
    fnSend() {
      this.$emit('send', this.formModel)
      Object.assign(this.formModel, {
        content: '',
        reviewer: []
      })
    }
  }
}
</script>
<style lang="scss">
.zn-chat {
  display: flex;
  flex-direction: column;

  .zn-chat-List {
    background: #f8f8f8;
    overflow-y: auto;
    height: calc(100vh - 360px);
    border-bottom: 1px solid #eee;

    .zn-chat-time {
      color: #333;
      text-align: center;
      margin-top: 10px;
      font-size: 12px;
    }

  }

  .zn-chat-reviewer {
    height: 45px;
    border-bottom: 1px solid #eee;
    display: flex;
    align-items: center;
    padding: 10px;
    justify-content: space-between;

  }

  .zn-chat-content {
    height: 200px;
    position: relative;

    textarea {
      height: 200px;
      width: 100%;
      border: none;
      padding: 10px;
      resize: none;
    }

    .send {
      position: absolute;
      right: 8px;
      bottom: 8px;
    }
  }
}

//*::-webkit-scrollbar {
//  width: 5px;
//}
//
//*::-webkit-scrollbar-thumb {
//  background: #999; // 滑块颜色
//  border-radius: 5px; // 滑块圆角
//}

</style>
