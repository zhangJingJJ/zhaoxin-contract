package com.ruoyi.wps.service.impl;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.domain.ConfFile;
import com.ruoyi.conf.service.IConfFileService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.wps.model.FileInfo;
import com.ruoyi.wps.model.FileUploadSinglePhase.Request;
import com.ruoyi.wps.service.SinglePhaseFileStorageService;

import cn.hutool.core.util.ObjectUtil;

@Service
public class WpsUploadFileService implements SinglePhaseFileStorageService{
	@Autowired
	private IConfFileService confFileService;
	@Autowired
	private ISysUserService sysUserService;

	@Override
	public FileInfo uploadFile(Request request) {
		
    	FileInfo info = new FileInfo();
    	if (!request.getFile().isEmpty()) {
        	
        	ConfFile confFile = confFileService.getById(Long.valueOf(request.getFileId()));
    		if (ObjectUtil.isNull(confFile)) {
    			throw new ServiceException("文件数据不存在!");
    		}
    		// 本地资源路径
    		String localPath = RuoYiConfig.getProfile();
    		// 数据库资源地址
    		String downloadPath = localPath + StringUtils.substringAfter(confFile.getUrl(), Constants.RESOURCE_PREFIX);
    		
            try {
                BufferedOutputStream out = new BufferedOutputStream(
                        new FileOutputStream(new File(downloadPath)));
                out.write(request.getFile().getBytes());
                out.flush();
                out.close();
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }
            File f = new File(downloadPath);
            info.setName(confFile.getOriginalName());
            info.setSize(f.length());
            info.setVersion(1);
            info.setId(request.getFileId());
            
            Instant instant = confFile.getCreateTime().toInstant();
            ZoneId zoneId = ZoneId.systemDefault();
            LocalDateTime localDateTime = instant.atZone(zoneId).toLocalDateTime();
            
            SysUser user = sysUserService.selectUserByUserName(confFile.getCreateBy());
            
    		info.setCreateTime(localDateTime);
    		info.setCreatorId(user.getUserId().toString());
    		info.setModifierId(user.getUserId().toString());
    		info.setModifyTime(localDateTime);
        }

        return info;
	}

}
