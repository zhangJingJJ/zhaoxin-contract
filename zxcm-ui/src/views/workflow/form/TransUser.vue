<template>
  <el-dialog
    title="转办审批"
    :visible.sync="transmitVisible"
    width="500px"
    :close-on-click-modal="false"
    append-to-body
    destroy-on-close
  >
    <el-form ref="transmitData" :model="transmitForm" status-icon>
      <el-form-item label-width="80px" label="转办人" prop="approvers">
        <org-select
          ref="userSelect"
          v-model="transmitForm.approvers"
          placeholder="请选择转办人"
          button-type="input"
          title="转办人"
          type="user"
          class="mb-10"
          :selectNum="1"
        />
      </el-form-item>
      <el-form-item align="center">
        <el-button type="primary" size="small" @click="transmitSubmit()"
          >提交</el-button
        >
        <el-button size="small" @click="transmitVisible = false"
          >取消</el-button
        >
      </el-form-item>
    </el-form>
  </el-dialog>
</template>
<script>
import request from "@/utils/request";
import OrgSelect from "@/components/OrgSelect";
import OrgTransfer from "@/components/OrgTransfer";
export default {
  components: {
    OrgSelect,
    OrgTransfer,
  },
  data() {
    return {
      transmitVisible: false,
      transmitForm: {
        message: null,
        userId: null,
        userName: null,
        approvers: null,
      },
      processInstanceId: null,
      taskId: null,
      taskConfig: null,
    };
  },
  methods: {
    // 打开转发窗口
    init(processInstanceId, taskId, taskConfig) {
      this.transmitForm = {};
      this.processInstanceId = processInstanceId;
      this.taskId = taskId;
      this.taskConfig = taskConfig;
      this.transmitVisible = true;
    },
    // 提交转发
    transmitSubmit() {
      if (
        this.transmitForm.approvers &&
        this.transmitForm.approvers.length == 1
      ) {
        if (
          this.transmitForm.approvers[0].id ==
          this.$store.state.user.userInfo.userId
        ) {
          this.$message({
            showClose: true,
            message: "不能转办给自己",
            type: "error",
          });
          return;
        }
        request({
          url: "/activiti/process/delegate",
          method: "post",
          params: {
            taskId: this.taskId,
            instanceId: this.processInstanceId,
            delegateToUser: this.transmitForm.approvers[0].extData,
          },
        }).then(() => {
          //通知刷新待办
          this.$EventBus.$emit("updateTipCount");
          this.$message({
            showClose: true,
            message: "操作成功",
            type: "success",
          });
          // 事件
          this.$emit("backSuccess");
          this.transmitVisible = false;
        });
      } else {
        this.$message.error("请选择一个转办人");
      }
    },
    transmitPeople() {},
  },
};
</script>
