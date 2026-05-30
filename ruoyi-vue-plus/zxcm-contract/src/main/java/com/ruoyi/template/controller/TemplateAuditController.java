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

package com.ruoyi.template.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.util.JsonUtil;
import com.ruoyi.form.domain.vo.FormVo;
import com.ruoyi.form.service.IFormService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.template.domain.TemplateContract;
import com.ruoyi.template.domain.bo.TemplateContractBo;
import com.ruoyi.template.domain.vo.TemplateAttachmentVo;
import com.ruoyi.template.domain.vo.TemplateContractVo;
import com.ruoyi.template.domain.vo.TemplateScopeVo;
import com.ruoyi.template.enums.TemplateEnums;
import com.ruoyi.template.mapper.TemplateContractMapper;
import com.ruoyi.template.service.ITemplateAuditService;
import com.ruoyi.template.service.impl.TemplateScopeServiceImpl;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

/**
 * 草稿箱Controller
 *
 */
@Validated
@Api(value = "合同模板审批", tags = {"合同模板审批"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/template/templateAudit")
public class TemplateAuditController extends BaseController {

    private final ITemplateAuditService iTemplateAuditService;
    private final ISysUserService userService;
    private final TemplateContractMapper templateContractMapper;
    private final TemplateScopeServiceImpl templateScopeService;
    private final IFormService formService;

    /**
     * 重新编辑
     */
    @ApiOperation("重新编辑")
    @SaCheckPermission("template:templateAudit:add")
    @Log(title = "重新编辑", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/backToDraft")
    public R<Void> backToDraft(@RequestBody TemplateContract template) {
        iTemplateAuditService.backToDraft(Long.valueOf(template.getId()));
        return R.ok();
    }

    /**
     * 发起审批
     */
    @ApiOperation("提交模板审批单")
    @SaCheckPermission("template:templateAudit:add")
    @Log(title = "提交模板审批单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TemplateContractBo bo) {
        TemplateContract form = BeanUtil.toBean(bo, TemplateContract.class);
        return toAjax(iTemplateAuditService.beginAudit(form) ? 1 : 0);
    }

    /**
     * 查询合同审批单明细
     * 
     * @return
     */
    @ApiOperation("查询合同明细")
    @GetMapping("/template")
    // @VLicense
    public R<Map<String, Object>> templateDetail(String instanceId) {
        LambdaQueryWrapper<TemplateContract> lqw = Wrappers.lambdaQuery();
        lqw.eq(TemplateContract::getInstanceId, instanceId);
        TemplateContract template = templateContractMapper.selectOne(lqw);
        TemplateContractVo templateVo = BeanUtil.toBean(template, TemplateContractVo.class);

        // 获取分类名
        FormVo form = formService.queryById(Long.valueOf(template.getContractType()));

        // 获取applyUser
        SysUser applyUser = userService.selectUserByUserName(templateVo.getCreateBy());
        if (StringUtils.isNotBlank(template.getFileGroup())) {
            List<TemplateAttachmentVo> templateAttachmentVoList =
                JsonUtil.getJsonToList(templateVo.getFileGroup(), TemplateAttachmentVo.class);
            templateVo.setAttachmentsArray(templateAttachmentVoList);
        }
        // 关联模板
        if (TemplateEnums.LinkTemplateTypeEnums.no.getIndex().equals(templateVo.getLinkTemplateType())) {
            List<TemplateContract> linkTemplateList = templateContractMapper.selectLinkTemplateName(template.getId());
            if (CollectionUtil.isNotEmpty(linkTemplateList)) {
                templateVo.setLinkTemplateArray(BeanUtil.copyToList(linkTemplateList, TemplateContractVo.class));
                templateVo.setLinkTemplateTypeName(StringUtils.joinWith(",", linkTemplateList.stream()
                    .map(TemplateContract::getTemplateName).distinct().collect(Collectors.toList()).toArray()));

            }
        }
        // 适用范围
        List<TemplateScopeVo> templateScopeVoList = templateScopeService.selectScopeList(template.getId());
        if (CollectionUtil.isNotEmpty(templateScopeVoList)) {
            List<TemplateScopeVo> scopeUserList = templateScopeVoList.stream()
                .filter(x -> x.getScopeType().equals(TemplateEnums.TemplateScopeTypeEnums.user.getIndex()))
                .collect(Collectors.toList());
            if (CollectionUtil.isNotEmpty(scopeUserList)) {
                templateVo.setScopeUserArray(scopeUserList);
            }
            List<TemplateScopeVo> scopeDeptList = templateScopeVoList.stream()
                .filter(x -> x.getScopeType().equals(TemplateEnums.TemplateScopeTypeEnums.dept.getIndex()))
                .collect(Collectors.toList());
            if (CollectionUtil.isNotEmpty(scopeDeptList)) {
                templateVo.setScopeDeptArray(scopeDeptList);
            }
        }

        Map<String, Object> result = new HashMap<String, Object>();
        result.put("contractType", form != null ? form.getName() : "");
        result.put("template", templateVo);
        result.put("applyUser", applyUser != null ? applyUser.getNickName() : "");
        return R.ok(result);
    }
}
