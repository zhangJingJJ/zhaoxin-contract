package com.ruoyi.report.service.impl;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.report.service.ITemplateSortService;
import com.ruoyi.template.domain.TemplateContract;
import com.ruoyi.template.domain.vo.TemplateStatSortVo;
import com.ruoyi.template.mapper.TemplateContractMapper;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class TemplateSortServiceImpl implements ITemplateSortService {

    @Autowired
    private TemplateContractMapper baseMapper;

    public Page<TemplateStatSortVo> pageTemplateSort(PageQuery pageQuery, String contractType) {
        QueryWrapper<TemplateContract> queryWrapper = Wrappers.query();
        queryWrapper.like(StringUtils.isNotBlank(contractType), "CONTRACT_TYPE", contractType);
        queryWrapper.isNotNull("CONTRACT_TEMPLATE_ID");
        queryWrapper.eq("DEL_FLAG", "0");

        Page<TemplateStatSortVo> page = baseMapper.pageTemplateSort(pageQuery.build(), queryWrapper);
        return page;
    }
}
