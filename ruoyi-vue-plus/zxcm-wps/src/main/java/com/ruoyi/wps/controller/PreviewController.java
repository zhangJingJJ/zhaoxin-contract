package com.ruoyi.wps.controller;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.file.FileUtils;
import com.ruoyi.conf.domain.ConfFile;
import com.ruoyi.conf.service.IConfFileService;
import com.ruoyi.wps.model.DownloadInfo;
import com.ruoyi.wps.model.FileInfo;
import com.ruoyi.wps.model.ProviderResponseEntity;
import com.ruoyi.wps.model.UserPermission;
import com.ruoyi.wps.service.PreviewService;

import cn.hutool.core.util.ObjectUtil;
import io.swagger.annotations.ApiParam;

@RestController
@RequestMapping("wps-v3")
public class PreviewController extends ProviderBaseController {

    @Autowired
    private PreviewService previewService;
    @Autowired
    private IConfFileService confFileService;

    @RequestMapping(value = "/v3/3rd/files/{file_id}", method = {RequestMethod.GET})
    @ProviderJsonApi
    public ProviderResponseEntity<FileInfo> fetchFile(@PathVariable("file_id") final String fileId, HttpServletRequest request) {
    	String token = request.getHeader("X-Weboffice-Token");
		LoginUser user = LoginHelper.getLoginUserByToken(token);
		LoginHelper.login(user);
        return ProviderResponseEntity.ok(this.previewService.fetchFileInfo(fileId));
    }

    @RequestMapping(value = "/v3/3rd/files/{file_id}/download", method = {RequestMethod.GET})
    @ProviderJsonApi
    public ProviderResponseEntity<DownloadInfo> fetchDownloadInfo(@PathVariable("file_id") final String fileId, HttpServletRequest request) {
    	String token = request.getHeader("X-Weboffice-Token");
		LoginUser user = LoginHelper.getLoginUserByToken(token);
		LoginHelper.login(user);
        return ProviderResponseEntity.ok(this.previewService.fetchDownloadInfo(fileId));
    }

    @RequestMapping(value = "/v3/3rd/files/{file_id}/permission", method = {RequestMethod.GET})
    @ProviderJsonApi
    public ProviderResponseEntity<UserPermission> fetchUserPermission(@PathVariable("file_id") final String fileId, HttpServletRequest request) {
    	String token = request.getHeader("X-Weboffice-Token");
		LoginUser user = LoginHelper.getLoginUserByToken(token);
		LoginHelper.login(user);
        return ProviderResponseEntity.ok(this.previewService.fetchUserPermission(fileId));
    }
    
	@GetMapping("/file/download/{fileId}")
	public void download(HttpServletRequest request, @ApiParam("文件id") @PathVariable Long fileId, @RequestParam("token") String token,  HttpServletResponse response) throws IOException {
		LoginUser user = LoginHelper.getLoginUserByToken(token);
		LoginHelper.login(user);
		if(user == null) {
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
}
