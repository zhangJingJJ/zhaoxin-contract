import request from "@/utils/request";

// 获取岗位列表（分页）
export const getPositionList = (data) => {
  return request({
    url: "/sys/position",
    method: "GET",
    params: data,
  });
};

// 获取岗位下拉列表（公司+部门+岗位）
export const getPositionSelector = () => {
  return request({
    url: "/sys/position/Selector",
    method: "GET",
  });
};

// 新建岗位
export const createPosition = (data) => {
  return request({
    url: "/sys/position",
    method: "POST",
    data,
  });
};

// 修改岗位
export const updatePosition = (data) => {
  return request({
    url: `/sys/position/${data.id}`,
    method: "PUT",
    data,
  });
};

// 获取岗位信息
export const getPositionInfo = (id) => {
  return request({
    url: `/sys/position/${id}`,
    method: "GET",
  });
};

// 删除岗位
export const delPosition = (id) => {
  return request({
    url: `/sys/position/${id}`,
    method: "DELETE",
  });
};

// 更新岗位状态
export const updatePositionState = (id) => {
  return request({
    url: `/sys/position/${id}/Actions/State`,
    method: "PUT",
  });
};

// 获取全部岗位管理信息列表
export const getPositionListAll = () => {
  return request({
    url: "/sys/position/All",
    method: "GET",
  });
};

// 获取岗位/角色成员列表
export const getUserRelationList = (objectId) => {
  return request({
    url: `/sys/position/UserRelation/${objectId}`,
    method: "GET",
  });
};

// 添加/更新岗位或角色成员
export const createUserRelation = (data) => {
  return request({
    url: `/sys/position/UserRelation/${data.objectId}`,
    method: "POST",
    data,
  });
}; 
