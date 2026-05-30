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
import java.util.List;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.domain.ConfDocument;
import com.ruoyi.conf.mapper.ConfDocumentMapper;
import com.ruoyi.conf.service.IDocumentService;

import cn.hutool.core.io.FileUtil;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ConfDocumentServiceImpl implements IDocumentService {
    private final ConfDocumentMapper baseMapper;

    @Override
    public List<ConfDocument> getFolderList() {
        QueryWrapper<ConfDocument> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ConfDocument::getType, 0).eq(ConfDocument::getEnabledMark, 1)
            .orderByAsc(ConfDocument::getCreateTime);
        return this.baseMapper.selectList(queryWrapper);
    }

    @Override
    public List<ConfDocument> getAllList(String parentId) {
        QueryWrapper<ConfDocument> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ConfDocument::getEnabledMark, 1).eq(ConfDocument::getParentId, parentId)
            .orderByAsc(ConfDocument::getCreateTime);
        return this.baseMapper.selectList(queryWrapper);
    }

    @Override
    public ConfDocument getInfo(String id) {
        QueryWrapper<ConfDocument> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ConfDocument::getId, id);
        return this.baseMapper.selectOne(queryWrapper);
    }

    @Override
    public void create(ConfDocument entity) {
        entity.setEnabledMark("1");
        this.baseMapper.insert(entity);
    }

    @Override
    public boolean update(String id, ConfDocument entity) {
        entity.setId(id);
        return this.baseMapper.updateById(entity) > 0 ? true : false;
    }

    @Override
    public boolean moveTo(String id, String toId) {
        ConfDocument entity = this.getInfo(id);
        if (entity != null) {
            entity.setParentId(toId);
            this.baseMapper.updateById(entity);
            return true;
        }
        return false;
    }

    @Override
    public boolean isExistByFullName(String fullName, String id, String parentId) {
        QueryWrapper<ConfDocument> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ConfDocument::getFullName, fullName).eq(ConfDocument::getEnabledMark, 1);
        queryWrapper.lambda().eq(ConfDocument::getParentId, parentId);
        if (!StringUtils.isEmpty(id)) {
            queryWrapper.lambda().ne(ConfDocument::getId, id);
        }
        return this.baseMapper.selectCount(queryWrapper) > 0 ? true : false;
    }

    @Override
    public void delete(ConfDocument entity) {
        this.baseMapper.deleteById(entity);
        FileUtil.del(RuoYiConfig.getContractStockPath() + File.separator + entity.getFilePath());
    }

    @Override
    public void deleteAll() {
        QueryWrapper<ConfDocument> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ConfDocument::getEnabledMark, 1);
        List<ConfDocument> allDocuments = this.baseMapper.selectList(queryWrapper);

        for (ConfDocument d : allDocuments) {
            FileUtil.del(RuoYiConfig.getContractStockPath() + File.separator + d.getFilePath());
        }
        this.baseMapper.delete(queryWrapper);
    }
}
