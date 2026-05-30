import request from '@/utils/request'

// 查询用户数据管辖功能列表
export function listUserManage(query) {
  return request({
    url: '/system/userManage/list',
    method: 'get',
    params: query
  })
}

// 查询用户数据管辖功能详细
export function getUserManage(id) {
  return request({
    url: '/system/userManage/' + id,
    method: 'get'
  })
}

// 新增用户数据管辖功能
export function addUserManage(data) {
  return request({
    url: '/system/userManage',
    method: 'post',
    data: data
  })
}

// 修改用户数据管辖功能
export function updateUserManage(data) {
  return request({
    url: '/system/userManage',
    method: 'put',
    data: data
  })
}

// 删除用户数据管辖功能
export function delUserManage(id) {
  return request({
    url: '/system/userManage/' + id,
    method: 'delete'
  })
}

// 查询部门下人拉树结构
export function deptTreeSelect() {
  return request({
    url: "/conf/treeSelect/userSelect",
    method: "get",
  });
}
