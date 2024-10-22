<template>
  <div v-loading="loading" style="padding:0 10px 10px 10px ;">
    <div style="font-size: 16px;padding: 10px 0;">工商信息</div>
    <el-descriptions class="margin-top" :column="3" :label-style="{width:'120px'}" size="mini" border>
      <el-descriptions-item>
        <template slot="label">公司名</template>
        {{ form.name }}
      </el-descriptions-item>
      <el-descriptions-item>
        <template slot="label" />

      </el-descriptions-item>
      <el-descriptions-item>
        <template slot="label" />

      </el-descriptions-item>
      <el-descriptions-item>
        <template slot="label">统一社会信用代码</template>
        {{ form.creditCode }}
      </el-descriptions-item>
      <el-descriptions-item>
        <template slot="label">经营状态</template>
        {{ form.regStatus }}
      </el-descriptions-item>
      <el-descriptions-item>
        <template slot="label">成立日期</template>
        {{ parseTime(form.estiblishTime, "{y}-{m}-{d}") }}
      </el-descriptions-item>
      <el-descriptions-item>
        <template slot="label">法定代表人</template>
        {{ form.legalPersonName }}
      </el-descriptions-item>

      <el-descriptions-item>
        <template slot="label">注册资本</template>
        {{ form.regCapital }}
      </el-descriptions-item>
      <el-descriptions-item>
        <template slot="label">实缴资本</template>
        {{ form.actualCapital }}
      </el-descriptions-item>
      <!--      <el-descriptions-item>-->
      <!--        <template slot="label">纳税人识别号</template>-->
      <!--        {{form.actualCapital}}-->
      <!--      </el-descriptions-item>-->
      <el-descriptions-item>
        <template slot="label">组织机构代码</template>
        {{ form.orgNumber }}
      </el-descriptions-item>

      <el-descriptions-item>
        <template slot="label">营业期限</template>
        {{ parseTime(form.fromTime, "{y}-{m}-{d}") }} - {{ parseTime(form.toTime, "{y}-{m}-{d}") }}{{ form.toTime?"":"无固定期限" }}
      </el-descriptions-item>
      <!--      <el-descriptions-item>-->
      <!--        <template slot="label">纳税人资质</template>-->
      <!--        {{form.fromTime}}-->
      <!--      </el-descriptions-item>-->
      <el-descriptions-item>
        <template slot="label">核准日期</template>
        {{ form.approvedTime }}
      </el-descriptions-item>

      <el-descriptions-item>
        <template slot="label">企业类型</template>
        {{ form.companyOrgType }}
      </el-descriptions-item>
      <el-descriptions-item :span="24">
        <template slot="label">注册地址</template>
        {{ form.regLocation }}
      </el-descriptions-item>
      <el-descriptions-item :span="24">
        <template slot="label">经营范围</template>
        {{ form.businessScope }}
      </el-descriptions-item>
    </el-descriptions>

    <div style="font-size: 16px;padding: 10px 0;">主要人员</div>
    <el-table border :data="form.zyrylist" stripe size="mini">
      <el-table-column label="序号" width="50" type="index" prop="index" />
      <el-table-column label="主要人员姓名" prop="name" />
      <el-table-column label="主要人员职位" prop="typeJoin" />
    </el-table>
    <div style="font-size: 16px;padding: 10px 0;">股东信息</div>
    <el-table border :data="form.gdlist" stripe size="mini">
      <el-table-column label="序号" type="index" width="50" />
      <el-table-column label="股东（发起人）" prop="name" />
      <el-table-column label="持股比例" prop="percent">
        <template slot-scope="scope">
          {{ scope.row.capital[0].percent }}
        </template>
      </el-table-column>
      <el-table-column label="认缴出资额" prop="amomon">
        <template slot-scope="scope">
          {{ scope.row.capital[0].amomon }}
        </template>
      </el-table-column>
      <el-table-column label="认缴出资日期" prop="time">
        <template slot-scope="scope">
          {{ scope.row.capital[0].time }}
        </template>
      </el-table-column>
    </el-table>
    <div style="font-size: 16px;padding: 10px 0;">经营异常</div>
    <el-table border :data="form.errlist" stripe size="mini">
      <el-table-column label="序号" type="index" width="50" />
      <el-table-column label="经营异常列入原因" prop="putReason" />
      <el-table-column label="列入日期" prop="putDate" />
      <el-table-column label="移出原因" prop="removeReason" />
      <el-table-column label="移出时间" prop="removeDate" />
    </el-table>
  </div>
</template>
<script>

import Template from '@/views/notify/template/index.vue'

export default {
  name: 'ZnQccTab1',
  components: { Template },
  props: ['keyword', 'form'],
  data() {
    return {
      loading: false
    }
  },
  async mounted() {

  }
}
</script>
