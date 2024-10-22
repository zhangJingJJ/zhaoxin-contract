package com.ruoyi.wps.service;

import java.util.List;

import com.ruoyi.wps.model.UserInfo;

public interface UserService {
    List<UserInfo> fetchUsers(List<String> userIds);
}
