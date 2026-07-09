package com.ruoyi.sync.service;

import java.util.List;

import com.alibaba.fastjson.JSONObject;
import com.dingtalk.api.response.OapiV2UserListResponse.ListUserResponse;
import com.ruoyi.sync.domain.DingInfo;
import com.ruoyi.sync.domain.DingTalkDeptModel;
import com.ruoyi.sync.domain.SyncUser;

public interface SynThirdDingTalkService {

    /**
     * 获取钉钉的配置信息
     * @return
     */
    DingInfo getDingTalkConfig();
    
    /**
     * 更新根部门
     * @param model
     */
    void updateRootDept(DingTalkDeptModel model);
    
    /**
     * 同步创建部门
     * @param model
     */
    void createDept(DingTalkDeptModel model);
    
    /**
     * 同步更新部门
     * @param model
     */
    void updateDept(DingTalkDeptModel model);

    /**
     * 删除部门信息
     * @param thirdObjId
     */
    void deleteDept(String thirdObjId);

    /**
     * 删除用户信息
     * @param thirdObjId
     */
    void deleteUser(String thirdObjId);

    /**
     * 新建或者更新
     * @param dingUserModel
     */
    void createOrUpdateUser(ListUserResponse dingUserModel, List<SyncUser> allDept);

    /**
     * 同步钉钉用户和部门入口
     * @param accessToken
     */
    void syncDingDeptAndUser(JSONObject accessToken);

}
