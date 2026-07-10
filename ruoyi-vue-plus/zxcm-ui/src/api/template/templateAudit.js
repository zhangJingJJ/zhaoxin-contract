import request from "@/utils/request";

export function beginAudit(data) {
    return request({
      url: "/template/templateAudit",
      method: "post",
      data: data,
    });
  }


