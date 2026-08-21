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

package com.ruoyi.template.service.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.template.domain.ContractDraftDetailClause;
import com.ruoyi.template.domain.TemplateElement;
import com.ruoyi.template.domain.bo.TemplateElementBo;
import com.ruoyi.template.domain.vo.TemplateClauseContractVo;
import com.ruoyi.template.domain.vo.TemplateClauseInfo;
import com.ruoyi.template.domain.vo.TemplateElementVo;
import com.ruoyi.template.mapper.TemplateElementMapper;
import com.ruoyi.template.service.ITemplateClauseService;
import com.ruoyi.template.service.ITemplateElementService;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.IdUtil;
import lombok.RequiredArgsConstructor;

/**
 * 模板合同要素Service业务层处理
 *
 * @author zhaoxinms
 * @date 2022-08-18
 */
@RequiredArgsConstructor
@Service
public class TemplateElementServiceImpl implements ITemplateElementService {

    private final TemplateElementMapper baseMapper;

    @Autowired
    private final ITemplateClauseService templateCluaseService;

    /**
     * 查询模板合同要素
     */
    @Override
    public TemplateElementVo queryById(String id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询模板合同要素列表
     */
    @Override
    public TableDataInfo<TemplateElementVo> queryPageList(TemplateElementBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TemplateElement> lqw = buildQueryWrapper(bo);
        Page<TemplateElementVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 通过模板id获取模板中使用到的条款
     * 
     * @return
     */
    @Override
    public List<ContractDraftDetailClause> getCluaseByTemplate(String templateId) {
        List<ContractDraftDetailClause> clauses = new ArrayList<>();
        // 只获取模版中涉及到的
        TemplateElementBo teBo = new TemplateElementBo();
        teBo.setTemplateId(templateId);
        teBo.setElementType("1"); // 条款
        List<TemplateElementVo> elementVos = this.queryList(teBo);
        if (elementVos != null && elementVos.size() > 0) {
            List<String> codes = elementVos.stream().map(TemplateElementVo::getObjectCode).collect(Collectors.toList());
            List<TemplateClauseContractVo> list = this.templateCluaseService.queryListForContract(codes);
            for (TemplateClauseContractVo clauseContractVo : list) {
                ContractDraftDetailClause clause = new ContractDraftDetailClause();
                clause.setId(clauseContractVo.getClaustTypeId());
                clause.setClauseTypeName(clauseContractVo.getClaustTypeName());
                List<TemplateClauseInfo> infos = clauseContractVo.getClauseInfoList();
                clause.setSelectOptions(infos);
                clause.setClauseTypeCode(clauseContractVo.getClaustTypeCode());
                clauses.add(clause);
            }
        }
        // 添加自定义条款（非条款库）
        for (TemplateElementVo vo : elementVos) {
            if (vo.getObjectType().equals("0")) {
                ContractDraftDetailClause clause = new ContractDraftDetailClause();
                clause.setId(IdUtil.randomUUID());
                clause.setClauseTypeName("自定义");
                List<TemplateClauseInfo> infos = new ArrayList<TemplateClauseInfo>();
                TemplateClauseInfo info = new TemplateClauseInfo();
                info.setClauseCode(vo.getObjectCode());
                info.setClauseContent(this.changeWordContentToClauseContent(vo.getContent()));
                info.setClauseName(vo.getObjectName());
                info.setId(IdUtil.randomUUID());
                infos.add(info);

                clause.setSelectOptions(infos);
                clause.setClauseTypeCode("custom");
                clauses.add(clause);
            }
        }

        return clauses;
    }

    private String changeWordContentToClauseContent(String content) {
        // 将空格替换为input
        StringBuilder newContent = new StringBuilder();
        int konggeNum = 0;
        for (int i = 0; i < content.length(); i++) {
            char c = content.charAt(i);
            if (c == ' ' || c == ' ') {
                // 如果是下划线，下划线总数+1;
                konggeNum += 1;

                // 判断下一个字符
                // 1.如果没有下一个字母了，根据unlineNum生成input
                if (i + 1 == content.length()) {
                    int totalWidth = konggeNum * 10;
                    newContent.append("<input style='width:" + totalWidth + "px'/>");
                } else {
                    char nextChar = content.charAt(i + 1);

                    if (nextChar == ' ' || nextChar == ' ') {
                        // 1.如果是下划线，什么都不做
                    } else {
                        // 2.如果不是下划线，生成input,并清空konggeNum
                        int totalWidth = konggeNum * 10;
                        newContent.append("<input style='width:" + totalWidth + "px'/>");
                        konggeNum = 0;
                    }
                }

            } else {
                newContent.append(c);
            }
        }

        return newContent.toString();
    }

    /**
     * 查询模板合同要素列表
     */
    @Override
    public List<TemplateElementVo> queryList(TemplateElementBo bo) {
        LambdaQueryWrapper<TemplateElement> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<TemplateElement> buildQueryWrapper(TemplateElementBo bo) {
        LambdaQueryWrapper<TemplateElement> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getTemplateId()), TemplateElement::getTemplateId, bo.getTemplateId());
        lqw.eq(StringUtils.isNotBlank(bo.getElementName()), TemplateElement::getElementName, bo.getElementName());
        lqw.eq(StringUtils.isNotBlank(bo.getElementType()), TemplateElement::getElementType, bo.getElementType());
        // lqw.orderByDesc(TemplateElement::getUpdateTime);
        lqw.orderByAsc(TemplateElement::getCreateTime);
        return lqw;
    }

    /**
     * 新增模板合同要素
     */
    @Override
    public Boolean insertByBo(TemplateElementBo bo) {
        TemplateElement add = BeanUtil.toBean(bo, TemplateElement.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改模板合同要素
     */
    @Override
    public Boolean updateByBo(TemplateElementBo bo) {
        TemplateElement update = BeanUtil.toBean(bo, TemplateElement.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TemplateElement entity) {
        // TODO 做一些数据校验,如唯一约束
        if (StringUtils.isBlank(entity.getId())) { // 新增
            TemplateElementBo bo = new TemplateElementBo();
            bo.setTemplateId(entity.getTemplateId());
            bo.setElementName(entity.getElementName());
            LambdaQueryWrapper<TemplateElement> lqw = buildQueryWrapper(bo);
            List<TemplateElementVo> list = baseMapper.selectVoList(lqw);
            if (list.size() > 0) {
                throw new ServiceException("模板元素名称已存在");
            }
        }
    }

    /**
     * 批量删除模板合同要素
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
