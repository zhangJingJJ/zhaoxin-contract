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

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.alibaba.druid.util.StringUtils;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.conf.service.IConfBillRuleService;
import com.ruoyi.template.domain.TemplateContract;
import com.ruoyi.template.domain.bo.TemplateContractBo;
import com.ruoyi.template.domain.vo.TemplateContractVo;
import com.ruoyi.template.enums.TemplateEnums;
import com.ruoyi.template.mapper.TemplateContractMapper;
import com.ruoyi.template.service.ITemplateAuditService;

import lombok.RequiredArgsConstructor;

/**
 * 合同模板审批
 */
@RequiredArgsConstructor
@Service
public class TemplateAuditServiceImpl implements ITemplateAuditService {
    @Autowired
    private TemplateContractMapper templateContractMapper;
    private final IConfBillRuleService confBillRuleService;
    /**
     * 编号生成的规则编号，参见conf_bill_rule
     */
    public static final String CODE = "TEMPLATE_RULE";

    @Override
    @Transactional
    public boolean beginAudit(TemplateContract template) {
        TemplateContract realTemplate = templateContractMapper.selectById(template.getId());
        realTemplate.setInstanceDefKey("templateAudit");
        realTemplate.setDraftStatus(TemplateEnums.TemplateDraftStatusEnums.audit.getIndex());

        // 验证模板正文不能为空
        if (realTemplate.getMainFileId() == null) {
            throw new ServiceException("模板正文不能为空，请完善模板信息");
        }

        // 没有编号的需要生成编号
        if (StringUtils.isEmpty(template.getTemplateCode())) {
            Map<String, String> map = new HashMap<String, String>();
            String code = confBillRuleService.getBillNumber(CODE, map, false);
            realTemplate.setTemplateCode(code);
        }

        templateContractMapper.updateById(realTemplate);

        // 清除已使用的编号缓存
        confBillRuleService.useBillNumber(CODE);
        // TemplateFlowEvent event = new TemplateFlowEvent(this, realTemplate, AuditFlowEvent.TYPE_START);
        // applicationEventPublisher.publishEvent(event);
        return true;
    }

    @Override
    @Transactional
    public void complete(Long templateId) {
        TemplateContract realTemplate = templateContractMapper.selectById(templateId);

        // 将该合同模板下的其他模板设置为禁用状态
        LambdaUpdateWrapper<TemplateContract> update = new LambdaUpdateWrapper<TemplateContract>();
        update.set(TemplateContract::getVersionShow, TemplateEnums.TemplateVersionShowEnums.no.getIndex());
        update.eq(TemplateContract::getTemplateCode, realTemplate.getTemplateCode());
        this.templateContractMapper.update(null, update);

        // 当前模板设置为启用版本
        realTemplate.setVersionShow(TemplateEnums.TemplateVersionShowEnums.yes.getIndex());
        realTemplate.setDraftStatus(TemplateEnums.TemplateDraftStatusEnums.auditSuccess.getIndex());
        realTemplate.setPublishTime(new Date());

        // 修改状态为已发布
        realTemplate.setPublished("1");
        realTemplate.setStatus(TemplateEnums.TemplateContractStatusEnums.publish.getIndex());
        templateContractMapper.updateById(realTemplate);
    }

    @Override
    @Transactional
    public void reject(Long templateId) {
        TemplateContract realTemplate = templateContractMapper.selectById(templateId);
        realTemplate.setDraftStatus(TemplateEnums.TemplateDraftStatusEnums.auditFail.getIndex());
        templateContractMapper.updateById(realTemplate);

    }

    @Override
    @Transactional
    public void cancel(Long templateId) {
        TemplateContract realTemplate = templateContractMapper.selectById(templateId);
        realTemplate.setDraftStatus(TemplateEnums.TemplateDraftStatusEnums.create.getIndex());
        templateContractMapper.updateById(realTemplate);
    }

    @Override
    public TableDataInfo<TemplateContractVo> queryPageList(TemplateContractBo bo, PageQuery pageQuery) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    @Transactional
    public void backToDraft(Long valueOf) {
        // TODO Auto-generated method stub

    }

}
