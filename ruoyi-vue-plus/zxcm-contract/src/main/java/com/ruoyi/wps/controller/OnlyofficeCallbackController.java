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

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.file.FileUtils;
import com.ruoyi.conf.domain.ConfFile;
import com.ruoyi.conf.service.IConfFileService;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.onlyoffice.callbacks.CallbackHandler;
import com.ruoyi.onlyoffice.dto.Track;
import com.ruoyi.wps.service.JwtManager;

import cn.hutool.core.util.ObjectUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Validated
@Api(value = "onlyoffice回调统一处理", tags = {"onlyoffice回调统一处理"})
@RestController
@RequestMapping("/onlyofficeCallback")
public class OnlyofficeCallbackController {

    @Autowired
    private IConfFileService confFileService;
    @Value("${ruoyi.profile}")
    private String profile;// 上传地址
    @Autowired
    private ContractDraftMapper contractDraftMapper;
    @Autowired
    private JwtManager jwtManager;
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private CallbackHandler callbackHandler;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;

    @ApiOperation("文档保存入口")
    @RequestMapping(value = "/save", method = RequestMethod.POST)
    @ResponseBody
    public String save(HttpServletRequest request, @RequestBody Track body,
        @RequestParam("contractId") String contractId, @RequestParam("fileId") String fileId,
        @RequestParam("loginToken") String loginToken) {

        // 验证token
        LoginUser user = LoginHelper.getLoginUserByToken(loginToken);
        LoginHelper.login(user);
        if (user == null) {
            throw new ServiceException("token验证失败");
        }

        try {
            String bodyString = objectMapper.writeValueAsString(body); // write the request body to the object mapper as
                                                                       // a string
            String header = request.getHeader("Authorization");

            if (bodyString.isEmpty()) { // if the request body is empty, an error occurs
                throw new RuntimeException("{\"error\":1,\"message\":\"Request payload is empty\"}");
            }

            org.json.simple.JSONObject bodyCheck = jwtManager.parseBody(bodyString, header); // parse the request body
            body = objectMapper.readValue(bodyCheck.toJSONString(), Track.class); // read the request body
        } catch (Exception e) {
            log.error("解析 OnlyOffice 回调请求体失败", e);
            return e.getMessage();
        }
        int error = callbackHandler.handle(body, fileId, contractId);
        return "{\"error\":" + error + "}";
    }

    @ApiOperation("文件下载")
    @GetMapping("/download/{fileId}")
    public void download(HttpServletRequest request, @ApiParam("文件id") @PathVariable Long fileId,
        HttpServletResponse response, @RequestParam("contractId") String contractId,
        @RequestParam("loginToken") String loginToken) throws IOException {

        // 验证token
        LoginUser user = LoginHelper.getLoginUserByToken(loginToken);
        LoginHelper.login(user);
        if (user == null) {
            throw new ServiceException("token验证失败");
        }

        ConfFile confFile = confFileService.getById(fileId);
        if (ObjectUtil.isNull(confFile)) {
            throw new ServiceException("文件数据不存在!");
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

    @ApiOperation("拉取文件")
    @GetMapping("/temp/resource")
    public void tempShow(String resource, String tenantId, HttpServletRequest request, HttpServletResponse response)
        throws Exception {
        if (!resource.startsWith(Constants.RESOURCE_PREFIX + "/temp")) {
            throw new ServiceException("获取文件失败，权限不足");
        }

        try {
            if (!FileUtils.checkAllowDownload(resource)) {
                throw new Exception(StringUtils.format("资源文件({})非法，不允许下载。 ", resource));
            }
            // 本地资源路径
            String localPath = RuoYiConfig.getProfile(tenantId);
            // 数据库资源地址
            String downloadPath = localPath + StringUtils.substringAfter(resource, Constants.RESOURCE_PREFIX);
            // 下载名称
            String downloadName = StringUtils.substringAfterLast(downloadPath, "/");
            response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
            FileUtils.setAttachmentResponseHeader(response, downloadName);
            FileUtils.writeBytes(downloadPath, response.getOutputStream());
        } catch (Exception e) {
            //
        }
    }
}
