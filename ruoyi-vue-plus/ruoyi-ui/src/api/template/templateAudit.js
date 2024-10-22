import request from "@/utils/request";


// backToDraft
export function backToDraft(data) {
  return request({
    url: "/template/templateAudit/backToDraft",
    method: "post",
    data: data,
  });
}

export function beginAudit(data) {
    return request({
      url: "/template/templateAudit",
      method: "post",
      data: data,
    });
  }


