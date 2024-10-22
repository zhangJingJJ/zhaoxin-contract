package com.ruoyi.wps.service.impl;

import java.io.File;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.conf.domain.ConfFile;
import com.ruoyi.conf.service.IConfFileService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.wps.model.DownloadInfo;
import com.ruoyi.wps.model.FileInfo;
import com.ruoyi.wps.model.UserPermission;
import com.ruoyi.wps.service.PreviewService;

import cn.dev33.satoken.stp.StpUtil;
@Service
public class PreviewServiceImpl implements PreviewService{
	@Autowired
	private IConfFileService confFileService;
	@Value("${wps.downloadurl}")
	private String downloadurl;
	@Autowired
	private ISysUserService sysUserService;

	@Override
	public FileInfo fetchFileInfo(String fileId) {

		ConfFile confFile = confFileService.getById(Long.valueOf(fileId));
		String filePath = RuoYiConfig.getProfile() + confFile.getFileName();
		File file = new File(filePath);
		
		FileInfo info = new FileInfo();
		info.setName(confFile.getOriginalName());
		info.setSize(file.length());
		info.setVersion(1);
		info.setId(fileId);
		
		
		Instant instant = confFile.getCreateTime().toInstant();
        ZoneId zoneId = ZoneId.systemDefault();
        LocalDateTime localDateTime = instant.atZone(zoneId).toLocalDateTime();
        
        //通过用户name获取用户信息
        SysUser user = sysUserService.selectUserByUserName(confFile.getCreateBy());
        
		info.setCreateTime(localDateTime);
		info.setCreatorId(user.getUserId().toString());
		info.setModifierId(user.getUserId().toString());
		info.setModifyTime(localDateTime);
		return info;
	}

	@Override
	public DownloadInfo fetchDownloadInfo(String fileId) {
		// TODO Auto-generated method stub
		String download = downloadurl;
		download += "/wps-v3/file/download/" + fileId + "?token="+StpUtil.getTokenValue();
		DownloadInfo info = new DownloadInfo();
		info.setUrl(download);
		return info;
	}

	@Override
	public UserPermission fetchUserPermission(String fileId) {
		UserPermission p = new UserPermission();
		p.setUserId(LoginHelper.getLoginUser().getUserId().toString());
		p.setRead(true);
		p.setCopy(true);
		p.setDownload(false);
		p.setHistory(false);
		p.setPrint(true);
		p.setRename(false);
		p.setSaveAs(false);
		p.setUpdate(true);
		return p;
	}
}
