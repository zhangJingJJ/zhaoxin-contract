import request from "@/utils/request";

export function getSealList({ contractId }) {
  return request({
    url: `/contract/contractDetail/sealList`,
    method: "get",
    params: { contractId },
  });
}
