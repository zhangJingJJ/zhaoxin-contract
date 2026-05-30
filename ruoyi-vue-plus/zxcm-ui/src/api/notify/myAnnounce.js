import request from "@/utils/request";

// 查询我的系统消息列表
export function listAnn(query) {
  return request({
    url: "/notify/myAnnounce/getMyAnnouncementSend",
    method: "get",
    params: query,
  });
}

// 标识为已读
export function updateAnn(data) {
  return request({
    url: "/notify/myAnnounce/editByAnntIdAndUserId",
    method: "put",
    data: data,
  });
}

// 标识为全部已读
export function updateAllAnn(data) {
  return request({
    url: "/notify/myAnnounce/readAll",
    method: "put",
    data: data,
  });
}

// 删除系统消息
export function delAnn(id) {
  return request({
    url: "/notify/myAnnounce/" + id,
    method: "delete",
  });
}
