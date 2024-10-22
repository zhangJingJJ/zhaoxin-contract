package com.ruoyi.core.controller;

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
public class HardWareInfoController {

    /**
     * <p>获取服务器硬件信息</p>
     * @param osName 操作系统类型，如果为空则自动判断
     */
    @RequestMapping(value = "/getServerInfos",produces = {MediaType.APPLICATION_JSON_UTF8_VALUE})
    public ResponseResult getServerInfos(@RequestParam(value = "osName",required = false) String osName) {
        return ResponseResult.ok(AServerInfos.getServer(osName).getServerInfos());
    }
}
