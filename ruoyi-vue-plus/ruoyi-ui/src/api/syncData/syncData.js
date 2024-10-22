import request from "@/utils/request";

// 查询参数列表
export function syncDingUser(query) {
  return request({
    url: "/syncData/user/synDingDeptToSys",
    method: "get",
    params: query,
  });
}

