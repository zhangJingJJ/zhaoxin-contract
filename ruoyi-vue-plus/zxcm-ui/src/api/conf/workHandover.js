import request from '@/utils/request'

// 
export function pageUsers(query) {
  return request({
    url: '/conf/handover/userList',
    method: 'get',
    params: query
  })
}

export function pageContracts(query) {
  return request({
    url: '/conf/handover/contractList' ,
    method: 'get',
    params: query
  })
}

export function pageTasks(query) {
  return request({
    url: '/conf/handover/taskList',
    method: 'get',
    params: query
  })
}

export function page(query) {
  return request({
    url: '/conf/handover/page',
    method: 'get',
    params: query
  })
}
export function save(data) {
  return request({
    url: '/conf/handover',
    method: 'post',
    data: data
  })
}