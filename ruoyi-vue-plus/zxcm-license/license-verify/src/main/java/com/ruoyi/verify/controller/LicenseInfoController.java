package com.ruoyi.verify.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.core.ex.CommonException;
import com.ruoyi.core.model.LicenseExtraParam;
import com.ruoyi.core.model.LicenseResult;
import com.ruoyi.core.model.LicenseVerifyManager;
import com.ruoyi.core.result.ResponseResult;
import com.ruoyi.core.service.AServerInfos;
import com.ruoyi.verify.config.LicenseVerifyProperties;

/**
 * <p>服务器硬件信息获取API</p>
 *
 * @author appleyk
 * @version V.0.2.1
 * @blob https://blog.csdn.net/appleyk
 * @date created on 10:30 下午 2020/8/21
 */
@CrossOrigin
@RestController
@RequestMapping("/license")
public class LicenseInfoController {
    @Autowired
    private LicenseVerifyProperties properties;

    @RequestMapping(value = "/licenseInfo")
    public ResponseResult licenseInfo() throws CommonException {
    	LicenseVerifyManager licenseVerifyManager = new LicenseVerifyManager();
    	 LicenseResult verifyResult = licenseVerifyManager.verify(properties.getVerifyParam());
         if(!verifyResult.getResult()){
             throw  new CommonException(verifyResult.getMessage());
         }
         return ResponseResult.ok(verifyResult.getContent());
    }
}
