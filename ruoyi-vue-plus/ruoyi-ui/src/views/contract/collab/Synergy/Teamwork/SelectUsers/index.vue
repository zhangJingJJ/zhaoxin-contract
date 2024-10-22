<template>
  <div>
    <div style="display: flex;">
      <el-avatar v-for="(item,index) in value" :key="index" :size="38" style="margin: 0 2px;">{{ item.name }}</el-avatar>
      <el-button type="primary" plain round style="width: 38px;height: 38px;font-size: 26px;padding: 0px;margin-left: 5px;border-style: dashed;" icon="el-icon-plus" @click="onSelect" />
    </div>
    <!--    <div style="display: flex;align-items: center;">-->
    <!--      <el-select class="el-select-radius" ref="select" multiple v-model="value" value-key="id" @focus="onSelect">-->
    <!--        <el-option :value="item" :label="item.name" v-for="(item,index) in options" :key="index"> </el-option>-->
    <!--&lt;!&ndash;        <div slot="prefix" style="border: 1px solid #eee;border-radius: 100px;height: 40px;width: 40px;color: #0a84ff;font-size: 20px">+</div>&ndash;&gt;-->
    <!--      </el-select>-->
    <!--&lt;!&ndash;      <div style="border: 1px solid #eee;border-radius: 100px;height: 40px;width: 40px;color: #0a84ff;font-size: 20px">+</div>&ndash;&gt;-->

    <!--    </div>-->
    <ModalUsers ref="ModalUsers" :tree-data="treeData" @change="onModalUsers" />
  </div>
</template>
<script>
import ModalUsers from '../ModalUsers'
import { collabPutUser, getUserOrgALl } from '../../../../../../api/WordEditor'
export default {
  name: 'SelectUsers',
  components: { ModalUsers },
  inject: ['contractId'],
  props: {
    exclude: {
      type: [Array],
      default: () => []
    },
    value: {
      type: [Array],
      default: () => []
    },
    datas: {
      type: Array,
      default: () => []
    }
  },
  data() {
    return {
      treeData: [],
      options: [
        {
          'id': '1629646797666590721',
          'name': '赵六1',
          'parentId': 'dept1629646060672851969'
        },
        {
          'id': '1629646797666590722',
          'name': '王五',
          'parentId': 'dept1629646060672851969'
        }
      ],
      selected: ['离散', '张奎', '李网格', '未知']
    }
  },

  watch: {
    value(v) {
      this.options = this.value
    }
  },
  methods: {

    async  onSelect() {
      this.$refs.ModalUsers.open(this.options)
      // this.$refs.select.blur()exclude
      // {userIds:this.exclude.join(',')}
      const { data } = await getUserOrgALl('userSelect')
      this.treeData = []
      this.treeData = data
    },
    async onModalUsers(items) {
      if (!items) return
      const res = await collabPutUser({ contractId: this.contractId, contractCollaborators: items })
      this.$emit('input', items)
      window.localStorage.setItem('yz', '修改参与人')
      this.options = items
    }

  }
}
</script>
<style lang="scss">
//.el-select-radius {
//  .el-input__prefix{
//    right: 0 !important;
//  }
//  .el-select__tags{
//    //display: flex;
//
//  }
//  .el-input__inner{border: none}
//  .el-input__suffix {
//    display: none;
//  }
//  .el-tag {
//    height: 40px;
//    width: 40px;
//    overflow: hidden;
//    display: inline-block;
//    border: 1px dashed;
//    border-radius: 100px;
//    display: flex;
//    align-items: center;
//    position: relative;
//  }
//  .el-tag__close{
//    position: absolute;
//    right: 10px;
//    top:-12px;
//  }
//
//}
</style>
