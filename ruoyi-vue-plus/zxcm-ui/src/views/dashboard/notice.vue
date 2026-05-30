<template>
  <div class="notice_right">
    <div class="notice_title">
      <div class="title_left">
        <span>帮助中心</span>
      </div>
      <!-- <div class="title_right">
              <el-button icon="el-icon-setting" circle></el-button>
            </div> -->
    </div>
    <div class="no_right_message">
      <ul>
        <li v-for="(item, index) in messageList" :key="index">
          <p>{{ item.title }}</p>
        </li>
      </ul>
    </div>
  </div>
</template>
<script>
export default {
  data() {
    return {
      messageList: [
        { title: '合同管理系统PC端使用手册', listDate: '2020-09-19' },
        {
          title: '合同管理系统移动端使用手册',
          listDate: '2020-09-18'
        },
        {
          title: '系统用印流程说明',
          listDate: '2020-09-17'
        },
        { title: '合同管理系统正式上线说明', listDate: '2020-09-16' },
        {
          title: '合同常用模板的下载',
          listDate: '2020-09-15'
        }
      ]
    }
  },
  created() {
    this.getMessageList()
  },
  methods: {
    getMessageList() {
      //   this.$http
      //     .get("/api/message/list")
      //     .then(res => {
      //       console.log       (res);
      //       this.messageList = res.data.data;
      //     })
      //     .catch
      //     }
    }
  }
}
</script>
