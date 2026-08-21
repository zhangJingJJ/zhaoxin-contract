<template>
  <preview v-if="previewShow" ref="processPreview" :conf="designerImg" />
</template>
<script>
import preview from "@/components/workflow/Process/preview.vue";
import request from "@/utils/request";
export default {
  components: {
    preview,
  },
  data() {
    return {
        previewShow: false,
        designerImg: {}
    };
  },
  created() {},
  methods: {
    getFlowView(instanceDefKey) {
      // 查询流程图
      request({
        url: `/activiti/process/designer/flowShow/` + instanceDefKey,
        method: "get",
      }).then((res) => {
        
        this.designerImg = res.data.model.processData;
        //console.log(this.designerImg);
        this.previewShow = false;
        this.$nextTick(() => {
            this.previewShow = true;
        });
      });
    },
  },
};
</script>
