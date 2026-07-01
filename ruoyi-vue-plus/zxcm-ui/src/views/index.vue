<template>
  <div class="home-v2 scroll-custom">
    <!-- ============ Hero 区 ============ -->
    <div class="home-v2-hero">
      <!-- 左：问候卡 -->
      <div class="v2-hero-greeting">
        <div class="v2-hero-greeting__inner">
          <img :src="avatar" class="v2-hero-avatar">
          <div class="v2-hero-info">
            <h2 class="v2-hero-title">
              <span class="v2-hero-greet">{{ greetingText }}，</span>
              <span class="v2-hero-name">{{ nickname || name }}</span>
              <span class="v2-hero-wave">👋</span>
            </h2>
            <div v-if="deptName || roleName" class="v2-hero-meta">
              <span v-if="deptName">{{ deptName }}</span>
              <span v-if="deptName && roleName" class="v2-hero-meta__dot">·</span>
              <span v-if="roleName">{{ roleName }}</span>
            </div>
            <p class="v2-hero-quote">
              <span class="v2-hero-quote__mark">"</span>智合同，新未来。<span class="v2-hero-quote__mark">"</span>
            </p>
          </div>
        </div>
        <div class="v2-hero-date">
          <div class="v2-hero-date__main">{{ todayText }}</div>
        </div>
      </div>

      <!-- 右：快捷统计卡 + 平台 Banner -->
      <div class="v2-hero-right">
        <div class="v2-hero-shortcuts">
          <div class="v2-shortcut-card is-pending" @click="goAudit">
            <div class="v2-shortcut-icon"><i class="el-icon-bell" /></div>
            <div class="v2-shortcut-text">
              <div class="v2-shortcut-label">待审批</div>
              <div class="v2-shortcut-num">
                {{ showNumOf(pendingCount) }}<span class="v2-shortcut-unit">项</span>
              </div>
            </div>
          </div>
          <div class="v2-shortcut-card is-draft" @click="goDraft">
            <div class="v2-shortcut-icon"><i class="el-icon-document" /></div>
            <div class="v2-shortcut-text">
              <div class="v2-shortcut-label">草拟中</div>
              <div class="v2-shortcut-num">
                {{ showNumOf(draftCount) }}<span class="v2-shortcut-unit">项</span>
              </div>
            </div>
          </div>
        </div>
        <div class="v2-hero-platform">
          <div class="v2-platform__deco">
            <span class="v2-platform__glow v2-platform__glow--1" />
            <span class="v2-platform__glow v2-platform__glow--2" />
          </div>
          <div class="v2-platform__inner">
            <div class="v2-platform__head">
              <span class="v2-platform__title">{{ systemName || '肇新合同管理平台' }}</span>
              <span class="v2-platform__edition">开源版</span>
            </div>
            <div class="v2-platform__desc">企业合同全生命周期数字化管理 · 从起草到归档一站式闭环</div>
            <div class="v2-platform__tags">
              <span class="v2-platform__tag"><span class="v2-platform__tag-dot v2-platform__tag-dot--blue" />在线文档编辑</span>
              <span class="v2-platform__tag"><span class="v2-platform__tag-dot v2-platform__tag-dot--cyan" />模板管理</span>
              <span class="v2-platform__tag"><span class="v2-platform__tag-dot v2-platform__tag-dot--purple" />流程审批</span>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- ============ 数据概览 ============ -->
    <div v-loading="loading" class="home-v2-stat">
      <div
        v-for="(item, i) in statList"
        :key="i"
        class="v2-stat-card"
        :class="'is-' + item.theme"
        @click="toPage(item)"
      >
        <div class="v2-stat-card__icon"><i :class="item.icon" /></div>
        <div class="v2-stat-card__body">
          <div class="v2-stat-card__value">{{ item.num || 0 }}</div>
          <div class="v2-stat-card__label">{{ item.fullName }}</div>
        </div>
      </div>
    </div>

    <!-- ============ 主体：任务中心 + 常用功能 ============ -->
    <div class="home-v2-main">
      <div class="v2-section v2-task-section">
        <div class="v2-section-header">
          <span class="v2-section-title">任务中心</span>
        </div>
        <el-tabs v-model="activeName" class="v2-task-tabs">
          <el-tab-pane
            v-if="checkPermi(['contract:workflow:query'])"
            name="audit"
          >
            <span slot="label">
              待审批
              <el-badge v-if="todoCount.auditCount > 0" :value="todoCount.auditCountShow" class="item" />
            </span>
            <todo v-if="activeName == 'audit'" class="indexTabItem" @updateCount="updateCount" />
          </el-tab-pane>
          <el-tab-pane name="myContract">
            <span slot="label">
              我的合同
            </span>
            <myContract v-if="activeName == 'myContract'" class="indexTabItem" />
          </el-tab-pane>
        </el-tabs>
      </div>

      <div class="v2-section v2-quick-section">
        <functionList ref="functionList" />
      </div>
    </div>
  </div>
</template>

<script>
import myContract from "./dashboard/myContract";
import todo from "./dashboard/todo";
import request from "@/utils/request";
import { checkPermi } from "@/utils/permission";
import functionList from "./dashboard/function.vue";
export default {
  components: {
    todo,
    functionList,
    myContract,
  },
  data() {
    return {
      loading: false,
      activeName: "audit",
      contractCount: {},
      statList: [],
      todoCount: {
        auditCount: undefined,
        auditCountShow: undefined,
      },
    };
  },
  watch: {
    showNum(newVal, oldVal) {
      if (newVal) {
        this.updateShowNum();
      }
    },
  },
  computed: {
    showNum() {
      return this.$store.state.user.showNum;
    },
    avatar() {
      return this.$store.getters.avatar;
    },
    name() {
      return this.$store.getters.name;
    },
    nickname() {
      return this.$store.getters.nickname;
    },
    systemName() {
      return this.$store.state.settings.systemName;
    },
    deptName() {
      const userInfo = this.$store.state.user.userInfo || {};
      return (userInfo.dept && userInfo.dept.deptName) || userInfo.deptName || "";
    },
    roleName() {
      const userInfo = this.$store.state.user.userInfo || {};
      if (userInfo.roles && userInfo.roles.length > 0) {
        return userInfo.roles.map((r) => r.roleName).join("、");
      }
      return "";
    },
    greetingText() {
      const h = new Date().getHours();
      if (h < 6) return "凌晨好";
      if (h < 9) return "早上好";
      if (h < 12) return "上午好";
      if (h < 14) return "中午好";
      if (h < 18) return "下午好";
      return "晚上好";
    },
    todayText() {
      const d = new Date();
      const week = ["星期日", "星期一", "星期二", "星期三", "星期四", "星期五", "星期六"];
      return `${d.getFullYear()}年${d.getMonth() + 1}月${d.getDate()}日 ${week[d.getDay()]}`;
    },
    pendingCount() {
      return this.todoCount.auditCount || 0;
    },
    draftCount() {
      return this.contractCount.draftCount || 0;
    },
  },
  created() {
    this.getList();
    this.updateShowNum();
    // 无审批权限时默认显示"我的合同"
    if (!checkPermi(["contract:workflow:query"])) {
      this.activeName = "myContract";
    }
    if (this.$store.state.user.userInfo.passwordChange == "1") {
      this.$confirm("您当前密码是系统初始化密码，请及时修改密码?", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      })
        .then(() => {
          this.$router.push("/user/profile");
        })
        .catch(() => {});
    }
  },
  methods: {
    updateShowNum() {
      let showNum = this.$store.state.user.showNum;
      this.todoCount.auditCount = showNum.myAuditCount;
      this.todoCount.auditCountShow = this.getShowNum(showNum.myAuditCount);
    },
    getShowNum(num) {
      if (num >= 9) {
        return "9+";
      } else {
        return "" + num;
      }
    },
    showNumOf(num) {
      const n = Number(num) || 0;
      return n > 99 ? "99+" : n;
    },
    checkPermi,
    goAudit() {
      this.activeName = "audit";
      this.$router.push({ path: "/contract/contractAudit" }).catch(() => {});
    },
    goDraft() {
      this.$router.push({ path: "/contract/contractDraft" }).catch(() => {});
    },
    toPage(item) {
      if (!item.to) return;
      this.$router.push({ path: item.to, query: { filter: item.filter } }).catch(() => {});
    },
    getList() {
      this.loading = true;
      request({
        url: "/contract/dashboard/contractCount",
        method: "get",
      }).then((res) => {
        this.loading = false;
        this.contractCount = res.data;
        this.buildStatList(res.data);
      });
    },
    buildStatList(data) {
      this.statList = [
        {
          fullName: "草拟中",
          num: data.draftCount,
          icon: "el-icon-edit-outline",
          theme: "draft",
          to: "/contract/contractDraft",
        },
        {
          fullName: "审批中",
          num: data.auditCount,
          icon: "el-icon-s-claim",
          theme: "audit",
          to: "/contract/contractAudit",
        },
        {
          fullName: "履行中",
          num: data.fulfilCount,
          icon: "el-icon-s-cooperation",
          theme: "fulfil",
        },
        {
          fullName: "已完结",
          num: data.doneCount,
          icon: "el-icon-s-finance",
          theme: "done",
        },
      ];
    },
    updateCount(type, count) {},
  },
};
</script>

<style scoped lang="scss">
$v2-primary: #4361ee;
$v2-text-1: #1f2a44;
$v2-text-2: #606266;
$v2-text-3: #909399;
$v2-card: #ffffff;
$v2-radius: 16px;
$v2-shadow: 0 2px 8px rgba(20, 40, 80, 0.05);

.home-v2 {
  margin: -10px;
  min-height: calc(100vh - 50px);
  box-sizing: border-box;
  padding: 16px 20px 20px;
  background: #f5f7fb;
  color: $v2-text-1;

  * {
    box-sizing: border-box;
  }
}

.v2-section {
  background: $v2-card;
  border-radius: $v2-radius;
  box-shadow: $v2-shadow;
  padding: 16px 20px;
  overflow: hidden;
  min-width: 0;
}

.v2-section-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 12px;

  .v2-section-title {
    font-size: 16px;
    font-weight: 600;
    color: $v2-text-1;
    display: flex;
    align-items: center;
    gap: 8px;

    &::before {
      content: "";
      display: inline-block;
      width: 3px;
      height: 15px;
      background: $v2-primary;
      border-radius: 2px;
    }
  }
}

.home-v2-hero {
  display: grid;
  grid-template-columns: minmax(0, 1.2fr) minmax(0, 1fr);
  gap: 16px;
  margin-bottom: 16px;
}

.v2-hero-greeting {
  position: relative;
  border-radius: $v2-radius;
  overflow: hidden;
  background: #f7f9fe;
  box-shadow: $v2-shadow;
  min-height: 180px;

  &::before {
    content: "";
    position: absolute;
    top: 0; left: 0; right: 0; bottom: 0;
    background: linear-gradient(90deg, rgba(255,255,255,0.92) 0%, rgba(255,255,255,0.55) 42%, rgba(255,255,255,0) 64%);
    pointer-events: none;
  }

  .v2-hero-greeting__inner {
    position: relative;
    z-index: 1;
    display: flex;
    align-items: center;
    gap: 18px;
    padding: 22px 28px 50px;
  }

  .v2-hero-avatar {
    width: 84px; height: 84px;
    border-radius: 50%;
    object-fit: cover;
    background: #fff;
    box-shadow: 0 2px 8px rgba(0,0,0,0.08);
    border: 2px solid #fff;
    flex-shrink: 0;
  }

  .v2-hero-info { flex: 1; min-width: 0; }

  .v2-hero-title {
    display: flex; align-items: center; gap: 8px;
    margin: 0 0 8px; line-height: 1.3; font-size: 24px; font-weight: 700;
  }

  .v2-hero-greet { color: $v2-text-1; font-weight: 600; }
  .v2-hero-name { color: $v2-primary; font-weight: 700; }

  .v2-hero-wave {
    font-size: 20px; display: inline-block; transform-origin: 70% 70%;
    animation: v2HeroWave 2.4s ease-in-out infinite;
  }

  .v2-hero-meta {
    display: inline-flex; align-items: center; gap: 8px;
    font-size: 13px; font-weight: 500; color: $v2-text-2;
    margin: 0 0 10px; padding: 3px 12px;
    background: rgba(67,97,238,0.08); border-radius: 12px;

    .v2-hero-meta__dot { color: rgba(67,97,238,0.4); font-weight: 700; }
  }

  .v2-hero-quote {
    font-size: 13px; color: $v2-text-3; line-height: 1.6; margin: 0; font-style: italic;
    .v2-hero-quote__mark { color: rgba(67,97,238,0.5); font-size: 16px; font-weight: 700; margin: 0 2px; }
  }

  .v2-hero-date {
    position: absolute; left: 28px; bottom: 16px; z-index: 2;
    .v2-hero-date__main { font-size: 13px; font-weight: 600; color: $v2-text-1; }
  }
}

@keyframes v2HeroWave {
  0%, 60%, 100% { transform: rotate(0); }
  10% { transform: rotate(14deg); }
  20% { transform: rotate(-8deg); }
  30% { transform: rotate(14deg); }
  40% { transform: rotate(-4deg); }
  50% { transform: rotate(10deg); }
}

.v2-hero-right { display: flex; flex-direction: column; gap: 12px; }

.v2-hero-shortcuts { display: grid; grid-template-columns: 1fr 1fr; gap: 12px; }

.v2-shortcut-card {
  background: $v2-card; border-radius: $v2-radius; box-shadow: $v2-shadow;
  padding: 14px 16px; display: flex; align-items: center; gap: 12px;
  cursor: pointer; transition: all 0.2s;

  &:hover { transform: translateY(-2px); box-shadow: 0 6px 16px rgba(20,40,80,0.1); }

  .v2-shortcut-icon {
    width: 44px; height: 44px; border-radius: 12px;
    display: flex; align-items: center; justify-content: center;
    color: #fff; font-size: 22px; flex-shrink: 0;
  }

  &.is-pending .v2-shortcut-icon { background: linear-gradient(135deg, #8a5cf6 0%, #6c47db 100%); }
  &.is-draft .v2-shortcut-icon { background: linear-gradient(135deg, #36b6d4 0%, #2e9ab8 100%); }

  .v2-shortcut-text { flex: 1; min-width: 0; }
  .v2-shortcut-label { font-size: 13px; color: $v2-text-2; line-height: 1.2; }
  .v2-shortcut-num { font-size: 26px; font-weight: 700; color: $v2-text-1; line-height: 1.3; }
  .v2-shortcut-unit { font-size: 13px; font-weight: 400; color: $v2-text-3; margin-left: 4px; }
}

.v2-hero-platform {
  position: relative; flex: 1; border-radius: $v2-radius; overflow: hidden;
  background: linear-gradient(120deg, #1f2a55 0%, #2746c4 100%);
  box-shadow: $v2-shadow; min-height: 96px;

  .v2-platform__deco {
    position: absolute; top: 0; left: 0; right: 0; bottom: 0; overflow: hidden; pointer-events: none;
    .v2-platform__glow {
      position: absolute; border-radius: 50%; filter: blur(28px); opacity: 0.7;
      &--1 { width: 160px; height: 160px; left: -40px; top: -50px; background: radial-gradient(circle, rgba(67,130,255,0.55), transparent 70%); }
      &--2 { width: 120px; height: 120px; right: 10%; bottom: -40px; background: radial-gradient(circle, rgba(140,90,255,0.45), transparent 70%); }
    }
  }

  .v2-platform__inner { position: relative; z-index: 1; padding: 16px 24px; }
  .v2-platform__head { display: flex; align-items: center; gap: 10px; margin-bottom: 6px; }
  .v2-platform__title { font-size: 18px; font-weight: 700; color: #fff; letter-spacing: 0.5px; }
  .v2-platform__edition { font-size: 10px; font-weight: 500; color: #a8b8e8; padding: 2px 8px; border: 1px solid rgba(168,184,232,0.3); border-radius: 8px; background: rgba(255,255,255,0.04); }
  .v2-platform__desc { font-size: 12px; color: #b8c4ee; line-height: 1.5; margin-bottom: 10px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }
  .v2-platform__tags { display: flex; align-items: center; gap: 8px; flex-wrap: wrap; }
  .v2-platform__tag { display: inline-flex; align-items: center; gap: 5px; font-size: 11px; font-weight: 500; color: #d3ddff; padding: 3px 9px; background: rgba(255,255,255,0.06); border: 1px solid rgba(255,255,255,0.1); border-radius: 10px; }
  .v2-platform__tag-dot { width: 5px; height: 5px; border-radius: 50%; flex-shrink: 0;
    &--blue { background: #4d7eff; }
    &--cyan { background: #36d4e0; }
    &--purple { background: #a78bfa; }
  }
}

.home-v2-stat {
  display: grid; grid-template-columns: repeat(4, 1fr); gap: 16px; margin-bottom: 16px;
}

.v2-stat-card {
  background: $v2-card; border-radius: $v2-radius; box-shadow: $v2-shadow;
  padding: 20px 24px; display: flex; align-items: center; gap: 18px;
  cursor: pointer; transition: all 0.25s;

  &:hover { transform: translateY(-2px); box-shadow: 0 6px 16px rgba(20,40,80,0.1); }

  .v2-stat-card__icon {
    width: 56px; height: 56px; border-radius: 14px;
    display: flex; align-items: center; justify-content: center; font-size: 28px; flex-shrink: 0;
  }

  &.is-draft .v2-stat-card__icon { background: #edf8fe; color: #36b6d4; }
  &.is-audit .v2-stat-card__icon { background: #f0f5ff; color: #4361ee; }
  &.is-fulfil .v2-stat-card__icon { background: #e7f5f0; color: #059669; }
  &.is-done .v2-stat-card__icon { background: #fff7e4; color: #ff8b58; }

  .v2-stat-card__body { min-width: 0; }
  .v2-stat-card__value { font-size: 28px; font-weight: 700; color: $v2-text-1; line-height: 1.2; }
  .v2-stat-card__label { font-size: 14px; color: $v2-text-3; margin-top: 4px; }
}

.home-v2-main {
  display: grid; grid-template-columns: minmax(0, 1fr) 320px; gap: 16px; align-items: start;
}

.v2-task-section {
  ::v-deep .v2-task-tabs {
    .el-tabs__header { margin-bottom: 10px; }
    .el-badge__content { border: none; }
  }
}

.indexTabItem {
  display: flex; height: calc(100vh - 430px); min-height: 320px;
  flex-direction: column; padding-bottom: 10px;
}

.v2-quick-section {
  padding: 0;
  ::v-deep .el-card { box-shadow: none !important; border: none; .el-card__body { padding: 0; } }
}

@media screen and (max-width: 1200px) {
  .home-v2-hero { grid-template-columns: 1fr; }
  .home-v2-stat { grid-template-columns: repeat(2, 1fr); }
  .home-v2-main { grid-template-columns: 1fr; }
}
</style>
