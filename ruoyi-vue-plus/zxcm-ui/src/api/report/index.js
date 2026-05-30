import request from "@/utils/request";

export function getTreeSelectDept(query) {
  return request({
    url: "/conf/treeSelect/deptSelect",
    method: "get",
    params: query,
  });
}

// 获取路由
export const getTemplateList = ({ contractType = undefined }) => {
  return request({
    url: "/stat/template/list",
    method: "get",
    params: { contractType },
  });
};
// 合同签订统计-TOP部分
export const getContractTop = () => {
  return request({
    url: "/stat/contract/top",
    method: "get",
  });
};
// 合同收款统计-TOP第1个图
export const getContractInTop1 = (query) => {
  return request({
    url: "/stat/contractIn/top1",
    method: "get",
    params: query,
  });
};
// 合同收款统计-TOP第2个图
export const getContractInTop2 = (query) => {
  return request({
    url: "/stat/contractIn/top2",
    method: "get",
    params: query,
  });
};
// 合同收款统计-TOP第3个图
export const getContractInTop3 = (query) => {
  return request({
    url: "/stat/contractIn/top3",
    method: "get",
    params: query,
  });
};
// 合同收款统计-合同履约情况
export const getContractInMid2 = (query = {}) => {
  return request({
    url: "/stat/contractIn/mid2",
    method: "get",
    params: query,
  });
};
// 合同收款统计-收入合同列表合同明细
export const getContractInBot = (query = {}) => {
  return request({
    url: "/stat/contractIn/bot",
    method: "get",
    params: query,
  });
};
// 合同付款统计-支出合同列表合同明细
export const getContractOutBot = (query = {}) => {
  return request({
    url: "/stat/contractOut/bot",
    method: "get",
    params: query,
  });
};
//合同收款统计-合同收款月度统计
export const getContractInMid1 = (query = {}) => {
  return request({
    url: "/stat/contractIn/mid1",
    method: "get",
    params: query,
  });
};
// 合同付款统计- 合同付款月度统计
export const getContractOutInMid1 = (query = {}) => {
  return request({
    url: "/stat/contractOut/mid1",
    method: "get",
    params: query,
  });
};
export const getContractMid = (query = {}) => {
  return request({
    url: "/stat/contract/mid",
    method: "get",
    params: query,
  });
};
export const getContractBot = (query = {}) => {
  return request({
    url: "/stat/contract/bot",
    method: "get",
    params: query,
  });
};

// 合同付款统计-TOP第1个图
export const getContractOutTop1 = (query = {}) => {
  return request({
    url: "/stat/contractOut/top1",
    method: "get",
    params: query,
  });
};
// 合同付款统计-TOP第1个图
export const getContractOutTop2 = (query = {}) => {
  return request({
    url: "/stat/contractOut/top2",
    method: "get",
    params: query,
  });
};
// 合同付款统计-TOP第1个图
export const getContractOutTop3 = (query = {}) => {
  return request({
    url: "/stat/contractOut/top3",
    method: "get",
    params: query,
  });
};
// 合同付款统计-合同履约情况
export const getContractOutMid2 = (query = {}) => {
  return request({
    url: "/stat/contractOut/mid2",
    method: "get",
    params: query,
  });
};

// 合同情况报表-收款类
export const getContractIncome = (query = {}) => {
  return request({
    url: "/stat/contractInfo/income",
    method: "get",
    params: query,
  });
};

//供应商合同金额统计

export const getContractPartner = (query = {}) => {
  return request({
    url: "/stat/contractPartner/partner",
    method: "get",
    params: query,
  });
};
// 合同情况报表-收款类
export const getContractPayment = (query = {}) => {
  return request({
    url: "/stat/contractInfo/payment",
    method: "get",
    params: query,
  });
};

// 纠纷统计-顶部接口
export const getDisputeCaseNum = (query = {}) => {
  return request({
    url: "/contract/disputeReport/caseNum",
    method: "get",
    params: query,
  });
};
// 纠纷统计-纠纷类型分布
export const getDisputeType = (query = {}) => {
  return request({
    url: "/contract/disputeReport/disputeType",
    method: "get",
    params: query,
  });
};
// 纠纷统计-案件类型分布
export const getDisputeCaseType = (query = {}) => {
  return request({
    url: "/contract/disputeReport/caseType",
    method: "get",
    params: query,
  });
};
// 纠纷统计-我方地位分布
export const getContractRole = (query = {}) => {
  return request({
    url: "/contract/disputeReport/role",
    method: "get",
    params: query,
  });
};
// 纠纷统计-仲裁机构分布
export const getDisputeArbitralAuthority = (query = {}) => {
  return request({
    url: "/contract/disputeReport/arbitralAuthority",
    method: "get",
    params: query,
  });
};
// 纠纷统计-纠纷金额分析
export const getDisputeMonthMoney = (query = {}) => {
  return request({
    url: "/contract/disputeReport/monthMoney",
    method: "get",
    params: query,
  });
};
// 纠纷统计-案件阶段分布
export const getDisputeStage = (query = {}) => {
  return request({
    url: "/contract/disputeReport/stage",
    method: "get",
    params: query,
  });
};

// 租赁报表-不要分页
export const GetRentGoods = (query = {}) => {
  return request({
    url: "/stat/rentGoods/list",
    method: "get",
    params: query,
  });
};

// 审批动作情况
export const getContractAuditAction = (query = {}) => {
  return request({
    url: "/contract/auditReport/auditAction",
    method: "get",
    params: query,
  });
};
