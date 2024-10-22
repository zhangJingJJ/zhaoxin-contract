<template>
  <div style="position: relative">
    <div style="position: absolute; top: -55px; right: 20px">
      <el-button
        v-if="!readonly"
        size="mini"
        :disabled="showBox > 2"
        icon="el-icon-plus"
        type="primary"
        @click="addBD"
      >添加丙、丁方</el-button>
    </div>
    <p v-if="errMsg" style="color: red">{{ errMsg }}</p>
    <el-row :gutter="16" style="margin-bottom: 0px">
      <el-col
        v-for="(items, index) in arrList"
        :key="index"
        :span="12"
        style="margin-bottom: 10px"
      >
        <div v-if="index <= 2" class="pbox">
          <div class="pbox-title">
            <span>{{ signType[index] }}</span>
            <el-button
              v-if="!readonly"
              style="margin-left: 10px"
              size="mini"
              icon="el-icon-edit"
              type="primary"
              plain
              @click="onAddSigns(index)"
            >添加</el-button>
          </div>
          <el-card
            v-for="(card, cardIndex) in items"
            :key="cardIndex"
            style="margin: 0 15px 15px 10px"
            class="box-card"
            shadow="hover"
          >
            <div slot="header" style="padding-bottom: 5px" class="clearfix">
              <span>{{
                card.tab == "he"
                  ? card.contractCounterpartName
                  : card.signingSubjectName
              }}
                — </span><span style="color: #0a84ff">{{ tabName[card.tab] }}</span>
              <el-button
                v-if="!readonly"
                style="float: right; padding: 3px 0; color: #d43f3a"
                icon="el-icon-delete"
                type="text"
                @click="onRemove(card)"
              />

              <el-button
                v-if="readonly && card.tab == 'he'"
                slot="reference"
                type="primary"
                style="float: right; padding: 0 0"
                class="el-icon-info"
                circle
                @click="showPartnerInfo(card)"
              />
            </div>
            <!-- {{JSON.stringify(card.contacts)}} -->
            <el-descriptions v-if="card.contacts.length>0" class="margin-top" title="" :column="2">
              
              <el-descriptions-item label="联系人姓名">{{
                card.contacts[0].name
              }}</el-descriptions-item>
              <el-descriptions-item label="联系人手机号">{{
                card.contacts[0].tel
              }}</el-descriptions-item>
              <el-descriptions-item label="邮箱">{{
                card.contacts[0].email
              }}</el-descriptions-item>
            </el-descriptions>
          </el-card>
        </div>
      </el-col>
    </el-row>
    <el-row v-if="showBox > 2" :gutter="16" style="margin-bottom: 16px">
      <el-col
        v-for="(items, index) in arrList"
        :key="index"
        :span="12"
        style="margin-bottom: 10px"
      >
        <div v-if="index > 2" class="pbox">
          <div class="pbox-title">
            <span>{{ signType[index] }}</span>
            <el-button
              style="margin-left: 10px"
              size="mini"
              icon="el-icon-edit"
              type="primary"
              plain
              @click="onAddSigns(index)"
            >添加</el-button>
          </div>
          <el-card
            v-for="(card, cardIndex) in items"
            :key="cardIndex"
            style="margin: 0 15px 15px 10px"
            class="box-card"
            shadow="hover"
          >
            <div slot="header" style="padding-bottom: 5px" class="clearfix">
              <span>{{
                card.tab == "he"
                  ? card.contractCounterpartName
                  : card.signingSubjectName
              }}
                — </span><span style="color: #0a84ff">{{ tabName[card.tab] }}</span>
              <el-button
                v-if="!readonly"
                style="float: right; padding: 3px 0; color: #d43f3a"
                icon="el-icon-delete"
                type="text"
                @click="onRemove(card)"
              />
              <el-button
                v-if="readonly && card.tab == 'he'"
                slot="reference"
                type="primary"
                style="float: right; padding: 0 0"
                class="el-icon-info"
                circle
                @click="showPartnerInfo(card)"
              />
            </div>
            <el-descriptions v-if="card.contacts.length>0" class="margin-top" title="" :column="2">
              <el-descriptions-item label="联系人姓名">{{
                card.contacts[0].name
              }}</el-descriptions-item>
              <el-descriptions-item label="联系人手机号">{{
                card.contacts[0].tel
              }}</el-descriptions-item>
              <el-descriptions-item label="邮箱">{{
                card.contacts[0].email
              }}</el-descriptions-item>
            </el-descriptions>
          </el-card>
        </div>
      </el-col>
    </el-row>
    <ZnSelectModal
      ref="ZnSelectModal"
      @change="onZnSelectModal"
    />
    <partnerInfo ref="partnerInfo" />
  </div>
</template>
<script>
import ZnSelectModal from './ZnSelectModal.vue'
import { getContractCounterpart } from '@/api/conf/contractCounterpart'
import partnerInfo from './partnerInfo.vue'

export default {
  name: 'ZnSignsEntity',
  components: { ZnSelectModal, partnerInfo },
  props: {
    value: {
      type: Object,
      default: {
        sfs: [],
        cfs: []
      }
    },
    readonly: {
      type: Boolean,
      default: false
    }
  },
  data() {
    return {
      showBox: 2,
      partnerShow: {},
      partnerLoading: false,
      errMsg: '',
      tabName: { my: '我方主体', he: '合作方' },
      signType: {
        1: '甲方',
        2: '乙方',
        3: '丙方',
        4: '丁方'
      }
    }
  },
  computed: {
    arrList() {
      const obj = {}
      for (let i = 0; i < 4; i++) {
        obj[i + 1] = []
      }
      if (this.value.cfs && this.value.cfs.length) {
        this.value.cfs.forEach((item) => {
          const { signType } = item
          if (!obj[signType]) obj[signType] = []
          item.tab = 'he'
          const bankJson = JSON.parse(item.bankJson)
          const contacts = JSON.parse(item.contacts)
          obj[signType].push({ ...item, bankJson, contacts })
        })
      }
      if (this.value.sfs && this.value.sfs.length) {
        this.value.sfs.forEach((item) => {
          const { signType } = item
          if (!obj[signType]) obj[signType] = []
          item.tab = 'my'
          const bankJson = JSON.parse(item.bankJson)
          const contacts = JSON.parse(item.contacts)
          obj[signType].push({ ...item, bankJson, contacts })
        })
      }
      if (obj[3].length > 0) {
        this.showBox = 4
      }
      return obj
    }
  },
  mounted() {
    // let str='<div>dahskhskdhkda____</div>'
    // str = str.replace(/(\_+)/g,(e)=>{
    //   return `<input style="width: ${e.length * 20}px" value="">`
    // })
    this.errMsg = ''
  },
  methods: {
    addBD() {
      this.showBox = 4
    },
    showPartnerInfo(card) {
      this.$refs.partnerInfo.setData(card)
    },
    checkRule(obj = {}) {
      this.errMsg = ''
      const res = { he: 0, my: 0 }
      const list = []
      for (const index in obj) list.push(...obj[index])
      list.forEach((item) => {
        res[item.tab] += 1
      })
      if (res.he > 0 && res.my > 0) return true
      this.errMsg = '我方或合作方都必须至少有一条数据。'
      if (this.errMsg) this.$message.error(this.errMsg)
      return false
    },
    getValue() {
      if (this.checkRule(this.arrList)) return this.arrList
      return undefined
    },
    onRemove(item) {
      const val = { ...this.value }
      if (item.tab == 'he' && val.cfs) {
        const dIndex = val.cfs.findIndex((cfs) => {
          return cfs.id == item.id
        })
        val.cfs.splice(dIndex, 1)
      } else {
        const dIndex = val.sfs.findIndex((sfs) => {
          return sfs.id == item.id
        })
        val.sfs.splice(dIndex, 1)
      }
      this.$emit('input', val)
    },
    onZnSelectModal(data) {
      const val = { ...this.value }
      const { signType, tab, row } = data
      if (tab == 'my') {
        val.sfs.push({
          ...row.table1,
          signType,
          bankJson: JSON.stringify(row.table3 ? [row.table3] : []),
          contacts: JSON.stringify(row.table2 ? [row.table2] : [{}])
        })
      } else {
        if (!val.cfs) val.cfs = []
        val.cfs.push({
          ...row.table1,
          signType,
          bankJson: JSON.stringify(row.table3 ? [row.table3] : []),
          contacts: JSON.stringify(row.table2 ? [row.table2] : [{}])
        })
      }
      this.$emit('input', val)
    },
    onAddSigns(type) {
      this.$refs.ZnSelectModal.open(type)
    },
    loadPartner(card) {
      this.partnerLoading = true
      getContractCounterpart(card.id).then((response) => {
        this.partnerLoading = false
        this.partnerShow = response.data
      })
    }
  }
}
</script>
<style scoped>
.pbox {
  border-left: 1px solid rgb(153, 153, 153);
  border-right: 1px solid rgb(153, 153, 153);
  border-top: 1px solid rgb(153, 153, 153);
  border-bottom: 1px solid rgb(153, 153, 153);
  min-height: 90px;
}
.pbox-title {
  padding: 10px;
}
</style>
