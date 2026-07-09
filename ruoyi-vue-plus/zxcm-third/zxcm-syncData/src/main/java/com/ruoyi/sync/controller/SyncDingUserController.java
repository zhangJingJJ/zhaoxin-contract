package com.ruoyi.sync.controller;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSONObject;
import com.dingtalk.api.response.OapiV2DepartmentGetResponse;
import com.dingtalk.api.response.OapiV2DepartmentListsubResponse;
import com.dingtalk.api.response.OapiV2UserListResponse;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.redis.RedisUtils;
import com.ruoyi.sync.domain.DingInfo;
import com.ruoyi.sync.domain.DingTalkDeptModel;
import com.ruoyi.sync.domain.SyncUser;
import com.ruoyi.sync.service.ISyncUserService;
import com.ruoyi.sync.service.SynThirdDingTalkService;
import com.ruoyi.sync.util.JsonUtil;
import com.ruoyi.sync.util.SynDingTalkUtil;
import com.ruoyi.sync.util.SynThirdConsts;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 同步钉钉
 *
 * @author fanhuibin
 * @date 2024-04-17
 */
@Validated
@Api(value = "微信、钉钉用户同步控制器", tags = {"微信、钉钉用户同步管理"})
@RequiredArgsConstructor
@Slf4j
@RestController
@RequestMapping("/syncData/user")
public class SyncDingUserController extends BaseController {

    private final ISyncUserService iSyncUserService;
    private final SynThirdDingTalkService synThirdDingTalkService;
    @Autowired
    @Qualifier("scheduledExecutorService")
    private Executor executor;

    /**
     * 钉钉所有组织信息(包含公司和部门)同步到本系统
     * @return 
     * @return ignore
     */
    @SaCheckPermission("system:user:import")
    @GetMapping("/synDingDeptToSys")
    @Transactional
    public R<Object> synAllOrganizeDingToSys() {
        // 设置redis的key
        String synDing = "";
        LoginUser user = LoginHelper.getLoginUser();
        synDing = user.getTenantId() + "_" + user.getUserId() + "_synAllOrganizeDingToSys";
        // 如果redis中存在key说明同步正在进行
        if (RedisUtils.hasKey(synDing)) {
            throw new ServiceException("用户正在同步中");
        }

        // 异步执行
        String finalSynDing = synDing;
        String tenantId = user.getTenantId();
        Long loginUserId = user.getUserId();
        RedisUtils.setCacheObject(finalSynDing, true, Duration.ofMinutes(15));
        try {
            DingInfo config = synThirdDingTalkService.getDingTalkConfig();

            // 获取Token值
            JSONObject tokenObject =
                SynDingTalkUtil.getAccessToken(config.getDingSynAppKey(), config.getDingSynAppSecret());
            if (!tokenObject.getBoolean("code")) {
                throw new ServiceException("获取钉钉的access_token失败");
            }
            executor.execute(() -> {
                try {
                    LoginHelper.setIsNoLogin();
                    LoginHelper.setCurrentTenantId(tenantId);
                    log.info("开始同步钉钉组织和用户，tenantId={}，userId={}", tenantId, loginUserId);
                    synThirdDingTalkService.syncDingDeptAndUser(tokenObject);
                    log.info("钉钉组织和用户同步完成，tenantId={}，userId={}", tenantId, loginUserId);
                } catch (Exception e) {
                    log.error("{}，钉钉所有组织信息同步到本系统失败", finalSynDing, e);
                } finally {
                    RedisUtils.deleteObject(finalSynDing);
                    LoginHelper.setIsNoLogin(false);
                    LoginHelper.setCurrentTenantId(null);
                }
            });
        } catch (RuntimeException e) {
            RedisUtils.deleteObject(finalSynDing);
            throw e;
        }
        return R.ok("正在进行同步,请稍等");
    }

//    /**
//     * 钉钉所有用户信息同步到本系统
//     * @return ignore
//     */
//    @GetMapping("/synDingUserToSys")
//    @Transactional
//    public R<Object> synAllUserDingToSys() {
//        // 设置redis的key
//        String synDing = "";
//        LoginUser user = LoginHelper.getLoginUser();
//        synDing = user.getTenantId() + "_" + user.getUserId() + "_synAllUserDingToSys";
//        // 如果redis中存在key说明同步正在进行
//        if (RedisUtils.hasKey(synDing)) {
//            throw new ServiceException("用户正在同步中");
//        }
//        // 获取已同步的部门信息
//        List<SyncUser> synThirdOrgList = iSyncUserService.getList(SynThirdConsts.THIRD_TYPE_DING, SynThirdConsts.DATA_TYPE_ORG);
//        List<String> dingDeptIdList = new ArrayList<>();
//        if (synThirdOrgList != null && synThirdOrgList.size() > 0) {
//            dingDeptIdList = synThirdOrgList.stream().map(SyncUser::getThirdObjId).distinct().collect(Collectors.toList());
//        } else {
//            throw new ServiceException("请先从钉钉同步部门到本地");
//        }
//
//        // 获取Token值
//        DingInfo config = synThirdDingTalkService.getDingTalkConfig();
//
//        // 获取Token值
//        JSONObject tokenObject = SynDingTalkUtil.getAccessToken(config.getDingSynAppKey(), config.getDingSynAppSecret());
//        if (!tokenObject.getBoolean("code")) {
//            throw new ServiceException("获取钉钉的access_token失败");
//        }
//        
//        // 异步执行
//        List<String> finalDingDeptIdList = dingDeptIdList;
//        String finalSynDing = synDing;
//        executor.execute(() -> {
//            String userId = user.getUserId().toString();
//            try {
//                RedisUtils.setCacheObject(finalSynDing, true, Duration.ofMinutes(15));
//                List<OapiV2UserListResponse.ListUserResponse> dingUserList = new ArrayList<>();
//                String access_token = tokenObject.getString("access_token");
//
//                // 获取钉钉的用户列表
//                JSONObject retMsg = SynDingTalkUtil.getUserDingList(finalDingDeptIdList, access_token);
//                dingUserList = (List<OapiV2UserListResponse.ListUserResponse>) retMsg.get("userlist");
//
//                // 获取同步表用户信息
//                List<SyncUser> synThirdInfoList = iSyncUserService.syncThirdInfoByType(SynThirdConsts.THIRD_TYPE_DING, SynThirdConsts.DATA_TYPE_USER);
//
//                // 根据同步表、钉钉数据进行比较，判断不存的执行删除
//                for (SyncUser synThirdInfoEntity : synThirdInfoList) {
//                    // 线上不包含中间表的这条记录
//                    if (dingUserList.stream().filter(t -> t.getUserid().equals(synThirdInfoEntity.getThirdObjId())).count() == 0) {
//                        // 执行删除此条中间表记录
//                        synThirdDingTalkService.deleteUser(synThirdInfoEntity.getThirdObjId());
//                    }
//                }
//                // 根据同步表、进行比较，决定执行创建、还是更新
//                for (OapiV2UserListResponse.ListUserResponse dingUserModel : dingUserList) {
//                    if (synThirdInfoList.stream().filter(t -> t.getThirdObjId().equals(dingUserModel.getUserid())).count() == 0) {
//                        // 执行创建功能
//                        synThirdDingTalkService.createUser(dingUserModel);
//                    } else {
//                        // 执行更新功能
//                        synThirdDingTalkService.updateUser(dingUserModel);
//                    }
//                }
//            } catch (Exception e) {
//                e.printStackTrace();
//            } finally {
//                RedisUtils.deleteObject(finalSynDing);
//            }
//        });
//        return R.ok("正在进行同步,请稍等");
//    }
}
