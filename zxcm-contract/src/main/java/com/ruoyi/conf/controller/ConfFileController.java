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

package com.ruoyi.conf.controller;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.file.FileUtils;
import com.ruoyi.conf.domain.ConfFile;
import com.ruoyi.conf.domain.vo.ConfFileVo;
import com.ruoyi.conf.service.IConfFileService;
import com.ruoyi.event.ContractEvent;
import com.ruoyi.event.ContractEventEnum;
import com.ruoyi.util.ZipDownloadUtil;

import cn.dev33.satoken.temp.SaTempUtil;
import cn.hutool.core.util.ObjectUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 文件上传 控制层
 *
 */
@Slf4j
@Validated
@Api(value = "文件管理", tags = {"文件管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/conf/file")
public class ConfFileController extends BaseController {

    private final IConfFileService iConfFileService;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    private static final String[] OFFICE_EXTENSIONS = {".doc", ".docx", ".xls", ".xlsx", ".ppt", ".pptx"};

    // 判断文件是否为Office文件的方法
    public static boolean isOfficeFile(String extension) {
        // 检查扩展名是否为Office文件类型
        for (String officeExt : OFFICE_EXTENSIONS) {
            if (officeExt.equals(extension)) {
                return true; // 如果匹配，返回true
            }
        }
        return false; // 否则返回false
    }

    @ApiOperation("文件上传")
    @ApiImplicitParams({@ApiImplicitParam(name = "file", value = "文件", paramType = "query", dataTypeClass = File.class,
        required = true)})
    @Log(title = "文件上传", businessType = BusinessType.INSERT)
    @PostMapping("/upload/{module}")
    public R<Map<String, Object>> upload(@RequestPart("file") MultipartFile file,
        @PathVariable("module") String module) {
        if (ObjectUtil.isNull(file)) {
            throw new ServiceException("上传文件不能为空");
        }

        try {
            ConfFile confFile = iConfFileService.upload(file, module);
            Map<String, Object> map = new HashMap<>(2);
            map.put("url", confFile.getUrl());
            map.put("fileName", confFile.getOriginalName());
            map.put("fileId", confFile.getId());

            return R.ok(map);
        } catch (Exception e) {
            log.error("文件上传失败", e);
        }
        return R.fail();
    }

    @ApiOperation("文件下载")
    @Log(title = "文件下载", businessType = BusinessType.DOWNLOAD)
    @RequestMapping(value="/download/{fileId}" ,method = {RequestMethod.POST, RequestMethod.GET})
    public void download(@ApiParam("文件id") @PathVariable Long fileId, HttpServletResponse response) throws IOException {
        ConfFile confFile = iConfFileService.getById(fileId);
        if (ObjectUtil.isNull(confFile)) {
            throw new ServiceException("文件数据不存在!");
        }

        // 如果是office文档，并且是合同模块，提示错误。这种类型的文档请走zipDownload方法
        if (StringUtils.isNotEmpty(confFile.getModule()) && confFile.getModule().equals("contract")) {
            if (isOfficeFile(confFile.getFileSuffix())) {
                throw new ServiceException("没有权限访问该文件");
            }
        }

        // 本地资源路径
        String localPath = RuoYiConfig.getProfile();
        // 数据库资源地址
        String downloadPath = localPath + StringUtils.substringAfter(confFile.getUrl(), Constants.RESOURCE_PREFIX);
        // 下载名称
        String downloadName = StringUtils.substringAfterLast(downloadPath, "/");
        response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
        FileUtils.setAttachmentResponseHeader(response, downloadName);
        FileUtils.writeBytes(downloadPath, response.getOutputStream());
    }

    @ApiOperation("合同文件打包下载")
    @Log(title = "合同文件打包下载", businessType = BusinessType.DOWNLOAD)
    @PostMapping("/downloadZip")
    public void downloadZip(@RequestBody List<Long> files, @RequestParam("contractId") String id,
        @RequestParam("contractName") String name,
        // @RequestParam("scene") String scene,
        HttpServletResponse response) throws IOException {

        List<ConfFileVo> downloadFiles = this.iConfFileService.listByIds(files);
        String zipFile = RuoYiConfig.getTempPath();
        String path = ZipDownloadUtil.batchDownload(zipFile, downloadFiles);

        ContractEvent logEvent = new ContractEvent(this, id, ContractEventEnum.download);
        applicationEventPublisher.publishEvent(logEvent);

        // 下载名称
        response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
        FileUtils.setAttachmentResponseHeader(response, "合同文件.zip");
        FileUtils.writeBytes(path, response.getOutputStream());
    }
}
