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

package com.ruoyi.wps.controller;

import java.io.IOException;

import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.file.FileUtils;
import com.ruoyi.template.domain.vo.TemplateAttachmentVo;
import com.ruoyi.template.domain.vo.TemplateClauseVo;
import com.ruoyi.template.domain.vo.TemplateContractVo;
import com.ruoyi.template.service.ITemplateAttachmentService;
import com.ruoyi.template.service.ITemplateContractService;
import com.ruoyi.wps.enums.WpsBusinessType;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

@Validated
@Api(value = "WPS中模板相关控制器", tags = {"模板中的WPS相关操作"})
@RestController
@RequestMapping("/wpsCallback/template")
public class WpsTemplateController {

    @Autowired
    private ITemplateContractService templateContractService;

    @Autowired
    private ITemplateAttachmentService templateAttachmentService;

    @ApiOperation("批量关联表单获取")
    @SaCheckPermission("wps:template:batchRelaGet")
    @GetMapping("/batchRelaGet")
    public TableDataInfo<TemplateClauseVo> batchRelaGet() {
        return null;
    }

    @ApiOperation("批量关联表单保存")
    @SaCheckPermission("wps:template:batchRelaSave")
    @GetMapping("/batchRelaSave")
    public TableDataInfo<TemplateClauseVo> batchRelaSave() {
        return null;
    }

    @ApiOperation("wps读取文件")
    @Log(title = "wps读取文件", businessType = BusinessType.DOWNLOAD)
    @GetMapping("/download/{businessType}/{fileId}")
    public void download(@ApiParam("文件id") @PathVariable Long fileId,
        @ApiParam("业务类型") @PathVariable String businessType, HttpServletResponse response) throws IOException {

        // 本地资源路径
        String localPath = RuoYiConfig.getProfile();

        String filePath = "";
        if (WpsBusinessType.TMPL_MAIN.name().equals(businessType)) {// 模板主文件
            TemplateContractVo vo = templateContractService.queryById(fileId.toString());
            filePath = vo.getMainFilePath();
        } else if (WpsBusinessType.TMPL_ATTACH.name().equals(businessType)) {
            TemplateAttachmentVo vo = templateAttachmentService.queryById(fileId.toString());
            filePath = vo.getAttachmentFilePath();
        }

        // 数据库资源地址
        String downloadPath = localPath + StringUtils.substringAfter(filePath, Constants.RESOURCE_PREFIX);
        // 下载文件名
        String downloadName = StringUtils.substringAfterLast(downloadPath, "/");
        FileUtils.setAttachmentResponseHeader(response, downloadName);

        response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
        FileUtils.writeBytes(downloadPath, response.getOutputStream());
    }
}
