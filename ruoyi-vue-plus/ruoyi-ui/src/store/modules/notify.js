import { listAnn } from "@/api/notify/myAnnounce";

const notify = {
  state: {
    notifyTotal: 0,
  },

  mutations: {
    SET_NOTIFY: (state, notifyTotal) => {
      state.notifyTotal = notifyTotal;
    },
  },

  actions: {
    // 查询我的未读消息
    getAnn({ commit, state }) {
      return new Promise((resolve, reject) => {
        listAnn({ readFlag: "0" })
          .then((response) => {
            commit("SET_NOTIFY", response.total);
          })
          .catch((error) => {
            reject(error);
          });
      });
    },
  },
};

export default notify;
