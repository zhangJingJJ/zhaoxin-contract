/*
 * Copyright (c) 2021-2026 山西肇新科技有限公司 (Shanxi Zhaoxin Technology Co., Ltd.)
 * 合同管理系统 / Contract Management System
 * 官网 / Website: http://zhaoxinms.com
 *
 * 我们立志打造国内最好的合同系统。
 * We are committed to building the best contract management system in China.
 *
 * 本项目基于 RuoYi-Vue-Plus (MIT License) 二次开发。
 * Built upon RuoYi-Vue-Plus. Licensed under the MIT License.
 * See the LICENSE file in the project root for full license text.
 */

package com.ruoyi.util;

import static org.apache.commons.codec.binary.Base64.encodeBase64String;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import com.ruoyi.common.utils.StringUtils;

import lombok.extern.java.Log;

@Log
public class WpsUtil {

    // doc文档
    public static final List<String> wArray =
        Arrays.asList(StringUtils.split("doc,dot,wps,wpt,docx,dotx,docm,dotm,rtf", ","));
    // excel文档
    public static final List<String> sArray =
        Arrays.asList(StringUtils.split("xls,xlt,et,xlsx,xltx,csv,xlsm,xltm", ","));
    // ppt文档
    public static final List<String> pArray =
        Arrays.asList(StringUtils.split("ppt,pptx,pptm,ppsx,ppsm,pps,potx,potm,dpt,dps", ","));
    // pdf 文档
    public static final List<String> fArray = Arrays.asList(StringUtils.split("pdf", ","));

    /**
     * 根据后缀获取类型
     * 
     * @param type
     * @return
     */
    public static String getShortType(String type) {
        String t = StringUtils.lowerCase(type);
        if (wArray.contains(t)) {
            return "w";
        } else if (sArray.contains(t)) {
            return "s";
        } else if (pArray.contains(t)) {
            return "p";
        } else if (fArray.contains(t)) {
            return "f";
        }
        return "";
    }

    /**
     * 获取文件后缀
     * 
     * @param fileName 文件名
     * @return
     */
    public static String getSuffix(String fileName) {
        return StringUtils.substringAfterLast(fileName, ".");
    }

    /**
     * 获取url参数
     * 
     * @param params 参数
     * @return
     */
    public static String getUrlParam(Map<String, String> params) {
        StringBuilder builder = new StringBuilder();
        for (Map.Entry<String, String> entry : params.entrySet()) {
            if (builder.length() > 0) {
                builder.append('&');
            }
            try {
                builder.append(URLEncoder.encode(entry.getKey(), "utf-8")).append('=')
                    .append(URLEncoder.encode(entry.getValue(), "utf-8"));
            } catch (UnsupportedEncodingException e) {
                log.log(Level.INFO, "URL转化出错", e);
                throw new RuntimeException(e);
            }
        }
        return builder.toString();
    }

    /**
     * 生成签名
     * 
     * @param params 签名参数
     * @param appSecret 密钥
     * @return
     */
    public static String getSignature(Map<String, String> params, String appSecret) {
        List<String> keys = new ArrayList<>();
        for (Map.Entry<String, String> entry : params.entrySet()) {
            keys.add(entry.getKey());
        }

        // 将所有参数按key的升序排序
        Collections.sort(keys, new Comparator<String>() {
            public int compare(String o1, String o2) {
                return o1.compareTo(o2);
            }
        });

        // 构造签名的源字符串
        StringBuilder contents = new StringBuilder("");
        for (String key : keys) {
            if (key == "_w_signature") {
                continue;
            }
            contents.append(key + "=").append(params.get(key));
        }
        contents.append("_w_secretkey=").append(appSecret);

        // 进行hmac sha1 签名
        byte[] bytes = hmacSha1(appSecret.getBytes(), contents.toString().getBytes());
        // 字符串经过Base64编码
        String sign = encodeBase64String(bytes);
        try {
            sign = URLEncoder.encode(sign, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            log.log(Level.SEVERE, "签名 URL 编码失败", e);
        }
        return sign;
    }

    public static byte[] hmacSha1(byte[] key, byte[] data) {
        try {
            SecretKeySpec signingKey = new SecretKeySpec(key, "HmacSHA1");
            Mac mac = Mac.getInstance(signingKey.getAlgorithm());
            mac.init(signingKey);
            return mac.doFinal(data);
        } catch (NoSuchAlgorithmException e) {
            log.log(Level.SEVERE, "HmacSHA1 算法不可用", e);
        } catch (InvalidKeyException e) {
            log.log(Level.SEVERE, "HmacSHA1 密钥无效", e);
        }
        return null;
    }
}
