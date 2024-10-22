package com.ruoyi.wps.model;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ProviderRequestAttribute {
    public static final String KEY = "weboffice_provider_request_attribute";
    private String appId;
    private String webofficeToken;
    private String requestId;
}
