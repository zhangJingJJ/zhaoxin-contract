<template>
  <div>
    <div class="flex-center" style="margin-bottom: 20px">
      <div style="color: #000">{{ formProps.contractCounterpartName }}</div>
      <div class="flex-center">
        综合评分：<span style="font-size: 24px; color: #0a84ff">{{
          score
        }}</span>
      </div>
    </div>
    <el-form
      ref="elForm"
      :model="formProps"
      :rules="rules"
      label-width="110px"
      label-position="right"
      size="small"
    >
      <el-form-item label="履约能力" prop="quality">
        <el-rate v-model="formProps.quality" :texts="showText" show-text />
        <!-- <el-input
          border="0"
          style="width: 200px"
          placeholder="请输入评分，0-5分"
          v-model="formProps.quality"
          :readonly="readonly"
        ></el-input> -->
      </el-form-item>
      <el-form-item label="响应速率" prop="speed">
        <el-rate v-model="formProps.speed" :texts="showText" show-text />
        <!-- <el-input
          border="0"
          style="width: 200px"
          placeholder="请输入评分，0-5分"
          @keyup.native="UpNumber"
          @keydown.native="UpNumber"
          v-model="formProps.speed"
          :readonly="readonly"
        ></el-input> -->
      </el-form-item>

      <el-form-item label="服务评价" prop="service">
        <el-rate v-model="formProps.service" :texts="showText" show-text />
        <!-- <el-input
          border="0"
          style="width: 200px"
          placeholder="请输入评分，0-5分"
          v-model="formProps.service"
          :readonly="readonly"
        ></el-input> -->
      </el-form-item>

      <el-form-item label="备注" prop="remark">
        <el-input
          v-model="formProps.remark"
          type="textarea"
          :rows="5"
          border="0"
          placeholder="请输入..."
          style="width:400px"
          :readonly="readonly"
          maxlength="200"
        />
      </el-form-item>
    </el-form>
    <div>
      <div>说明</div>
      <ul style="color: #999; line-height: 1.8">
        <li>
          1、本评定采用5分制，响应速率权重比10%、服务评价权重比20%、履约能力权重比70%。
        </li>
        <li>
          2、总分在4-5分（含4分）的为优秀，总分为3-4分（含3分）的为合格。低于3分的为不合格。
        </li>
      </ul>
    </div>
  </div>
</template>

<script>
export default {
  props: ['readonly'],
  data() {
    return {
      formProps: {
        contractCounterpartName: undefined,
        speed: undefined,
        service: undefined,
        quality: undefined,
        remark: undefined
      },
      showText: ['极差', '较差', '合格', '满意', '优秀'],
      contract: {},
      contractId: '',
      rules: {
        speed: [
          { required: true, message: '必填', trigger: 'change' },
          {
            type: 'number',
            min: 0,
            max: 5,
            message: '输入值只能是 0~5 分',
            trigger: 'change',
            transform: (value) => Number(value)
          }
        ],
        service: [
          { required: true, message: '必填', trigger: 'change' },
          {
            type: 'number',
            min: 0,
            max: 5,
            message: '输入值只能是 0~5 分',
            trigger: 'change',
            transform: (value) => Number(value)
          }
        ],
        quality: [
          { required: true, message: '必填', trigger: 'change' },
          {
            type: 'number',
            min: 0,
            max: 5,
            message: '输入值只能是 0~5 分',
            trigger: 'change',
            transform: (value) => Number(value)
          }
        ]
      }
    }
  },
  computed: {
    score() {
      let total = 0.0
      if (
        this.formProps.quality >= 0 &&
        this.formProps.quality <= 5 &&
        this.formProps.speed >= 0 &&
        this.formProps.speed <= 5 &&
        this.formProps.service >= 0 &&
        this.formProps.service <= 5
      ) {
        // 供应商供货速度权重比10%、服务质量权重比20%、产品质量权重比70%
        total =
          Number(this.formProps.quality) * (70 / 100) +
          Number(this.formProps.service) * (20 / 100) +
          Number(this.formProps.speed) * (10 / 100)
      }
      total = parseFloat(total.toFixed(2))
      this.formProps.total = total
      return total
    }
  },
  methods: {
    setValue(data) {
      this.formProps = { ...this.formProps, ...data }
      this.$nextTick(() => this.$refs.elForm.clearValidate())
    },
    // 只可输入数字
    UpNumber(e) {
      e.target.value = e.target.value.replace(/[^\d]/g, '')
    },
    async getValue() {
      let valid = await this.$refs.elForm.validate() // 单个元素校验使用 validateField(props)
      if (this.formProps.quality == 0 || this.formProps.service == 0 || this.formProps.speed == 0) {
        valid = false
        this.$message.error('请先完成评价再确认')
      }
      return new Promise((resolve, reject) => {
        if (!valid) reject(false)
        resolve(this.formProps)
      })
    }
  }
}
</script>

<style lang="scss" scoped>
.flex-center {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 18px;
}
</style>
