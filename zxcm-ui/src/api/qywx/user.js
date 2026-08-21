import request from "@/utils/request";

export function oauthAdminUrl(query) {
  return request({
    url: "/qywx/login/oauthUrl",
    method: "get",
    params: query,
  });
}

export function oauthAdminLogin(query) {
  return request({
    url: "/qywx/login/oauthLogin",
    method: "get",
    params: query,
  });
}

export function qywxUrl(query) {
  return request({
    url: "/qywx/login/qywxUrl",
    method: "get",
    params: query,
  });
}
