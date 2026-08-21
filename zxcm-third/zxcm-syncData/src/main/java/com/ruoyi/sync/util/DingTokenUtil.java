package com.ruoyi.sync.util;

import java.time.Duration;

import com.alibaba.fastjson.JSONObject;
import com.ruoyi.common.utils.redis.RedisUtils;

public class DingTokenUtil {

    /**
     * 获取钉钉accessToken
     * @param appId 应用ID
     * @param appSecret 应用密钥
     * @return accessToken
     */
    public String getAccessToken(String appId, String appSecret) {
        // 从Redis中获取accessToken
        String accessToken = RedisUtils.getCacheObject("accessToken:" + appId);
        if (accessToken == null ) {
            // 同步锁，防止多线程同时刷新token
            synchronized (this) {
                // 再次检查是否在等待期间已被其他线程更新
                if (RedisUtils.getCacheObject("accessToken:" + appId) == null ) {
                    accessToken = refreshToken(appId, appSecret);
                    // 将新的accessToken设置到Redis，并设置过期时间
                    RedisUtils.setCacheObject("accessToken:" + appId, accessToken, Duration.ofMinutes(60-5));
                }
            }
        }
        return accessToken;
    }


    /**
     * 刷新accessToken
     * 
     * @param appId 应用ID
     * @param appSecret 应用密钥
     * @return 新的accessToken
     */
    private String refreshToken(String appId, String appSecret) {
        JSONObject tokenResult = SynDingTalkUtil.getAccessToken(appId, appSecret);
        String accessToken = tokenResult.getString("access_token");
        return accessToken;
    }
}
