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

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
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
import org.springframework.web.multipart.MultipartFile;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.file.FileUtils;
import com.ruoyi.conf.domain.ConfFile;
import com.ruoyi.conf.service.IConfFileService;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.wps.domain.FileInfoModel;
import com.ruoyi.wps.domain.FileModel;

import cn.hutool.core.util.ObjectUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Validated
@Api(value = "WPS中回调统一处理", tags = {"WPS中回调统一处理"})
@RestController
@RequestMapping("/wpsCallback")
public class WpsCallbackController {

    @Autowired
    private IConfFileService confFileService;
    @Value("${ruoyi.profile}")
    private String profile;// 上传地址
    @Value("${wps.downloadurl}")
    private String downloadurl;
    @Autowired
    private ContractDraftMapper contractDraftMapper;

    /**
     * 回调信息-获取文件的基本信息
     *
     * @param fileId
     * @param businessType
     * @return
     */
    @RequestMapping(value = "/v1/3rd/file/info", method = RequestMethod.GET)
    @ResponseBody
    public Object fileInfo(HttpServletRequest request, @RequestParam("_w_fileid") String fileId,
        @RequestParam("_w_business_type") String businessType, @RequestParam("_w_file_role") String fileRole,
        @RequestParam("_w_contract_id") String contractId) {
        FileInfoModel model = new FileInfoModel();
        // 打开文件
        String filePath = "";
        String download = downloadurl;
        ConfFile confFile = confFileService.getById(Long.valueOf(fileId));
        filePath = profile + confFile.getFileName();
        model.getFile().setName(confFile.getOriginalName());
        model.getFile().setCreator(confFile.getCreateBy());
        model.getFile().setModifier(confFile.getUpdateBy());
        download += "/wpsCallback/file/download/" + fileId;
        File file = new File(filePath);
        model.getFile().setId(fileId);
        model.getFile().setSize(file.length());
        model.getFile().setDownload_url(download);

        ContractDraft draft = contractDraftMapper.selectById(contractId);
        String permission = "";
        if (draft == null) {
            permission = "read";
        } else if (draft.getContractStatus().equals(ContractEnums.ContractStatusEnums.draft.getIndex())) {
            permission = "write";
        } else {
            permission = "read";
        }

        String token = request.getHeader("x-wps-weboffice-token");
        LoginUser user = LoginHelper.getLoginUserByToken(token);
        model.getUser().setId("" + user.getUserId());
        model.getUser().setName(user.getNickName());
        model.getUser().setPermission(permission);// "read",需要类型判断？？
        return model;
    }

    @RequestMapping(value = "/v1/3rd/user/info", method = RequestMethod.POST)
    @ResponseBody
    public Object userInfo(@RequestBody String body, HttpServletRequest request,
        @RequestParam("_w_fileid") String fileId, @RequestParam("_w_business_type") String businessType,
        @RequestParam("_w_file_role") String fileRole, @RequestParam("_w_contract_id") String contractId) {
        JSONObject jsonObject = new JSONObject();
        JSONArray jsonArray = new JSONArray();

        // 查询合同的协同人和所有人，统一添加为协同人
        ContractDraft draft = contractDraftMapper.selectById(contractId);
        String allUsers = draft.getContractCollaborators();
        // List<ContractCollaborators> userList = JsonUtils.jsonToList(allUsers, ContractCollaborators.class);
        // String permission = "";
        // if (draft.getContractStatus().equals(ContractEnums.ContractStatusEnums.draft.getIndex())) {
        // permission = "write";
        // } else {
        // permission = "read";
        // }
        //
        // if(userList.size() > 0 ) {
        // for(ContractCollaborators s : userList) {
        // JSONObject user = new JSONObject();
        // user.put("id", s.getId());
        // user.put("name", s.getName());
        // user.put("permission", permission);
        // jsonArray.add(user);
        // }
        // }
        jsonObject.put("users", jsonArray);
        return jsonObject.toString();
    }

    @RequestMapping(value = "/v1/3rd/file/online", method = RequestMethod.POST)
    @ResponseBody
    public void online() {

    }

    @RequestMapping(value = "/v1/3rd/file/save", method = RequestMethod.POST)
    @ResponseBody
    public Object save(HttpServletRequest request, @RequestParam("file") MultipartFile file,
        @RequestParam("_w_fileid") String fileid, @RequestParam("_w_contract_id") String contractId) {
        String token = request.getHeader("x-wps-weboffice-token");
        LoginUser user = LoginHelper.getLoginUserByToken(token);
        if (user == null) {
            throw new ServiceException("token验证失败");
        }
        FileModel filemodel = new FileModel();
        if (!file.isEmpty()) {
            // 验证合同状态是草拟状态
            ContractDraft draft = contractDraftMapper.selectById(contractId);
            if (!draft.getContractStatus().equals(ContractEnums.ContractStatusEnums.draft.getIndex())) {
                throw new ServiceException("该文档不允许修改");
            }

            ConfFile confFile = confFileService.getById(Long.valueOf(fileid));
            if (ObjectUtil.isNull(confFile)) {
                throw new ServiceException("文件数据不存在!");
            }
            // 本地资源路径
            String localPath = RuoYiConfig.getProfile();
            // 数据库资源地址
            String downloadPath = localPath + StringUtils.substringAfter(confFile.getUrl(), Constants.RESOURCE_PREFIX);

            try {
                BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(new File(downloadPath)));
                out.write(file.getBytes());
                out.flush();
                out.close();
            } catch (FileNotFoundException e) {
                log.error("WPS 回调保存时未找到目标文件", e);
            } catch (IOException e) {
                log.error("WPS 回调保存时写入文件失败", e);
            }
            File f = new File(downloadPath);

            filemodel.setName(confFile.getOriginalName());
            filemodel.setSize(f.length());
            filemodel.setVersion(1);
            filemodel.setId(fileid);
            filemodel.setDownload_url(downloadurl + "/wpsCallback/file/download/" + fileid);
        }

        Map<String, Object> map = new HashMap<String, Object>();
        map.put("file", filemodel);
        return map;
    }

    @GetMapping("/file/download/{fileId}")
    public void download(HttpServletRequest request, @ApiParam("文件id") @PathVariable Long fileId,
        HttpServletResponse response) throws IOException {
        String token = request.getHeader("x-wps-weboffice-token");
        LoginUser user = LoginHelper.getLoginUserByToken(token);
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

    @RequestMapping(value = "/onnotify", method = RequestMethod.POST)
    @ResponseBody
    public Object onnotify(@RequestParam("_w_fileid") String fileId,
        @RequestParam("_w_business_type") String businessType, @RequestParam("_w_file_role") String fileRole) {
        return null;
    }
}
