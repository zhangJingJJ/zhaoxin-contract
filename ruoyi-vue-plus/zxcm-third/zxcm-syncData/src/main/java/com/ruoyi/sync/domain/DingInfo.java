package com.ruoyi.sync.domain;

import lombok.Data;

@Data
public class DingInfo {
	 /**
     * 钉钉同步公司-部门-用户的应用AppKey
     */
    private String dingSynAppKey;

    /**
     * 钉钉同步公司-部门-用户的应用AppSecret
     */
    private String dingSynAppSecret;
}
