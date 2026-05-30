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

package com.ruoyi.conf.service.impl;

import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.file.FileUploadUtils;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.conf.domain.ConfFile;
import com.ruoyi.conf.domain.bo.ConfFileBo;
import com.ruoyi.conf.domain.vo.ConfFileVo;
import com.ruoyi.conf.mapper.ConfFileMapper;
import com.ruoyi.conf.service.IConfFileService;
import com.ruoyi.conf.util.JsonUtil;
import com.ruoyi.framework.config.ServerConfig;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import lombok.RequiredArgsConstructor;

/**
 * 文件上传 服务层实现
 *
 */
@RequiredArgsConstructor
@Service
public class ConfFileServiceImpl implements IConfFileService {

    private final ConfFileMapper baseMapper;
    @Autowired
    private ServerConfig serverConfig;

    @Override
    public TableDataInfo<ConfFileVo> queryPageList(ConfFileBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ConfFile> lqw = buildQueryWrapper(bo);
        Page<ConfFileVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<ConfFileVo> listByIds(Collection<Long> fileIds) {
        LambdaQueryWrapper<ConfFile> lqw = Wrappers.lambdaQuery();
        lqw.in(ConfFile::getId, fileIds);
        List<ConfFile> list = baseMapper.selectList(lqw);
        List<ConfFileVo> result = JsonUtil.getJsonToList(list, ConfFileVo.class);
        return result;
    }

    private LambdaQueryWrapper<ConfFile> buildQueryWrapper(ConfFileBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ConfFile> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getFileName()), ConfFile::getFileName, bo.getFileName());
        lqw.like(StringUtils.isNotBlank(bo.getOriginalName()), ConfFile::getOriginalName, bo.getOriginalName());
        lqw.eq(StringUtils.isNotBlank(bo.getFileSuffix()), ConfFile::getFileSuffix, bo.getFileSuffix());
        lqw.eq(StringUtils.isNotBlank(bo.getUrl()), ConfFile::getUrl, bo.getUrl());
        lqw.between(params.get("beginCreateTime") != null && params.get("endCreateTime") != null,
            ConfFile::getCreateTime, params.get("beginCreateTime"), params.get("endCreateTime"));
        lqw.eq(StringUtils.isNotBlank(bo.getCreateBy()), ConfFile::getCreateBy, bo.getCreateBy());
        return lqw;
    }

    @Override
    public ConfFile getById(Long fileId) {
        return baseMapper.selectById(fileId);
    }

    @Override
    public ConfFile upload(MultipartFile file, String module) throws IOException {
        String originalfileName = file.getOriginalFilename();
        String suffix =
            StringUtils.substring(originalfileName, originalfileName.lastIndexOf("."), originalfileName.length());
        // 上传文件路径
        String filePath = RuoYiConfig.getUploadPath() + File.separator + module;
        // 上传并返回新文件名称
        String fileName = FileUploadUtils.upload(filePath, file);
        String url = serverConfig.getUrl() + fileName;
        ConfFile confFile = new ConfFile();
        confFile.setUrl(url);
        confFile.setFileSuffix(suffix);
        confFile.setOriginalName(file.getOriginalFilename());
        confFile.setFileName(fileName);
        confFile.setModule(module);
        this.baseMapper.insert(confFile);
        return confFile;
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // 做一些业务上的校验,判断是否需要校验
        }
        List<ConfFile> list = baseMapper.selectBatchIds(ids);
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    @Override
    public ConfFile copyFile(File file, String fileName, String module) throws IOException {
        String suffix = StringUtils.substring(fileName, fileName.lastIndexOf("."), fileName.length());
        // 上传文件路径
        String filePath = RuoYiConfig.getUploadPath() + File.separator + module;
        String uuid = DateUtils.datePath() + "/" + IdUtils.fastUUID();
        File dest = FileUploadUtils.getAbsoluteFile(filePath, uuid + suffix);

        String saveFile = FileUploadUtils.getPathFileName(filePath, uuid + suffix);
        FileUtil.copy(file.getAbsolutePath(), dest.getAbsolutePath(), true);

        String url = serverConfig.getUrl() + saveFile;
        ConfFile confFile = new ConfFile();
        confFile.setUrl(url);
        confFile.setFileSuffix(suffix);
        confFile.setOriginalName(fileName);
        confFile.setFileName(saveFile);

        confFile.setModule(module);
        this.baseMapper.insert(confFile);
        return confFile;
    }

    @Override
    public ConfFile changeKey(Long fileId) {
        String key = IdUtil.getSnowflake().nextIdStr();
        ConfFile confFile = this.baseMapper.selectById(fileId);
        confFile.setOnlyofficeKey(key);
        this.baseMapper.updateById(confFile);
        return confFile;
    }

    @Override
    public String getFilePath(Long fileId) {
        ConfFile confFile = this.getById(fileId);
        if (ObjectUtil.isNull(confFile)) {
            throw new ServiceException("文件数据不存在!");
        }
        // 本地资源路径
        String localPath = RuoYiConfig.getProfile();
        // 数据库资源地址
        String downloadPath = localPath + StringUtils.substringAfter(confFile.getUrl(), Constants.RESOURCE_PREFIX);
        return downloadPath;
    }

    @Override
    public String getFilePathInAllTenant(Long fileId) {
        ConfFile confFile = this.baseMapper.selectByIdInAllTenant(fileId.toString());
        if (ObjectUtil.isNull(confFile)) {
            throw new ServiceException("文件数据不存在!");
        }
        // 本地资源路径
        String localPath = RuoYiConfig.getProfile();
        // 数据库资源地址
        String downloadPath = localPath + StringUtils.substringAfter(confFile.getUrl(), Constants.RESOURCE_PREFIX);
        return downloadPath;
    }

    @Override
    public ConfFile copyFileInStock(File file, String fileName, String module) throws IOException {
        String suffix = StringUtils.substring(fileName, fileName.lastIndexOf("."), fileName.length());
        // 上传文件路径
        String filePath = RuoYiConfig.getUploadPath() + File.separator + module;
        String uuid = DateUtils.datePath() + "/" + IdUtils.fastUUID();
        File dest = FileUploadUtils.getAbsoluteFile(filePath, uuid + suffix);

        String saveFile = FileUploadUtils.getPathFileName(filePath, uuid + suffix);
        FileUtil.copy(file.getAbsolutePath(), dest.getAbsolutePath(), true);

        String url = serverConfig.getUrl() + saveFile;
        ConfFile confFile = new ConfFile();
        confFile.setUrl(url);
        confFile.setFileSuffix(suffix);
        confFile.setOriginalName(fileName);
        confFile.setFileName(saveFile);
        String confFileId = IdUtil.getSnowflake().nextIdStr();
        confFile.setModule(module);
        confFile.setId(Long.valueOf(confFileId));
        return confFile;
    }
}
