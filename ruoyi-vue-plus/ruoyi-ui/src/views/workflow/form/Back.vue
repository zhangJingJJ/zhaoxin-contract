<template>
  <el-dialog
    title="审批驳回"
    :visible.sync="visible"
    width="600px"
    destroy-on-close
    append-to-body
  >
    <el-form
      ref="formData"
      v-loading="loading"
      :rules="rules"
      :model="formData"
      status-icon
    >
      <el-form-item label="驳回意见" prop="comment" label-width="120px">
        <el-input
          v-model="formData.comment"
          type="textarea"
          maxlength="300"
          placeholder="请输入审批意见"
          :autosize="{ minRows: 4 }"
          show-word-limit
        />
      </el-form-item>
      <el-form-item
        label="驳回到"
        prop="targetActivityId"
        label-width="120px"
        v-if="!taskConfig.rejectNodeName"
      >
        <el-select
          v-model="formData.targetActivityId"
          placeholder="请选择"
          style="width: 300px"
        >
          <el-option
            v-for="item in options"
            :key="item.id"
            :value="item.id"
            :label="item.name"
          >
            <span style="float: left; font-size: 12px; margin-top: -6px">{{
              item.name
            }}</span>
            <span
              style="
                float: left;
                display: block;
                position: absolute;
                margin-top: 8px;
                margin-bottom: 8px;
                color: green;
                font-size: 10px;
              "
              >{{ getTaskDoneUser(item.id) }}</span
            >
          </el-option>
        </el-select>
      </el-form-item>
      <el-form-item
        v-if="taskConfig.rejectConfig == 'custome'"
        label="驳回设置"
        prop="rejectConfig"
        label-width="120px"
      >
        <el-select
          v-model="formData.rejectConfig"
          placeholder="请选择"
          style="width: 300px"
        >
          <el-option
            v-for="item in rejectOptions"
            :key="item.id"
            :value="item.id"
            :label="item.name"
          >
          </el-option>
        </el-select>
      </el-form-item>
      <el-form-item align="center">
        <el-button type="primary" size="mini" @click="submitForm('formData')"
          >提交</el-button
        >
        <el-button size="mini" @click="visible = false">取消</el-button>
      </el-form-item>
    </el-form>
  </el-dialog>
</template>
<script>
import request from "@/utils/request";

export default {
  props: {
    task: Object,
  },

  data() {
    return {
      visible: false, // 弹出窗口，true弹出
      loading: false,
      formData: {
        targetActivityId: null,
        comment: null,
        rejectConfig: null,
      },
      taskId: "",
      processInstanceId: "",
      taskDone: undefined,
      rejectOptions: [
        { id: "reAudit", name: "驳回后，重新审批" },
        { id: "back", name: "驳回后，直接提交给我" },
      ],
      rules: {
        targetActivityId: [
          { required: true, message: "请选择驳回目标", trigger: "change" },
        ],
        comment: [
          { required: true, message: "请输入驳回意见", trigger: "change" },
        ],
        rejectConfig: [
          { required: true, message: "请选择驳回设置", trigger: "change" },
        ],
      },
      options: [], // 驳回目标选项
      taskConfig: {},
    };
  },

  methods: {
    async show(processInstanceId, taskId, taskConfig) {
      this.options = [];
      this.taskId = taskId;
      this.processInstanceId = processInstanceId;
      this.taskConfig = taskConfig;
      if (taskConfig.rejectConfig && taskConfig.rejectConfig !== "custome") {
        this.formData.rejectConfig = taskConfig.rejectConfig;
      }
      const { data } = await request({
        url: "/activiti/process/backTasks",
        method: "get",
        params: {
          processInstanceId: processInstanceId,
          taskId: taskId,
        },
      });
      this.visible = true;
      //   if (data.length > 0) {
      //     this.formData.targetActivityId = data[0].id;
      //   }
      this.options = data.flowNode;
      this.taskDone = data.taskDone;
    },
    getTaskDoneUser(flowNodeId) {
      // 获取指定flowNodeId对应的人名数组
      const userNames = this.taskDone[flowNodeId];

      // 如果没有找到对应的人名，返回空字符串
      if (!userNames) {
        return "";
      }

      // 转换为字符串，并用逗号分隔，如果超过三个人名，则截取前三个并加上“等x人”
      return userNames.length > 3
        ? userNames.slice(0, 3).join("、 ") + `, 等${userNames.length - 3}人`
        : userNames.join("、 ");
    },
    // 提交表单数据
    submitForm(formName) {
      this.$refs[formName].validate(async (valid) => {
        if (valid) {
          // 校验通过，提交表单数据
          this.loading = true;
          try {
            //如果是taskConfig指定的回退节点
            let params = {};
            if (this.taskConfig.rejectNodeName) {
              params = {
                processInstanceId: this.processInstanceId,
                taskId: this.taskId,
                toTaskId: "",
                toTaskName: this.taskConfig.rejectNodeName,
                comment: this.formData.comment,
                rejectConfig: this.formData.rejectConfig,
              };
            } else {
              //如果是自己选的回退节点
              params = {
                processInstanceId: this.processInstanceId,
                taskId: this.taskId,
                toTaskId: this.formData.targetActivityId,
                toTaskName: this.options.find(
                  (item) => item.id == this.formData.targetActivityId
                ).name,
                comment: this.formData.comment,
                rejectConfig: this.formData.rejectConfig,
              };
            }

            request({
              url: "/activiti/process/jumpTo",
              method: "post",
              data: params,
            })
              .then((response) => {
                if (response.code == 200) {
                  if (response.data) {
                    // api.deleteByNodeIds(response.data)
                  }
                  //通知刷新待办
                  this.$EventBus.$emit("updateTipCount");
                  this.$message.success("提交成功");
                  // 将表单清空
                  this.$refs["formData"].resetFields();
                  // 关闭窗口
                  this.visible = false;
                  // 事件
                  this.$emit("backSuccess");
                }
                this.loading = false;
              })
              .catch((error) => {
                this.loading = false;
              });
          } catch (e) {
            //console.log(e);
            this.loading = false;
          }
        }
      });
    },
  },
};
</script>
