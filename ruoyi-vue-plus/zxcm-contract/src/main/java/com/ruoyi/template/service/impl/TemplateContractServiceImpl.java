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

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.JsonUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.domain.ConfFile;
import com.ruoyi.conf.mapper.ConfFileMapper;
import com.ruoyi.conf.service.IConfBillRuleService;
import com.ruoyi.conf.service.IConfFileService;
import com.ruoyi.conf.util.JsonUtil;
import com.ruoyi.form.domain.bo.FormBo;
import com.ruoyi.form.domain.vo.FormVo;
import com.ruoyi.form.service.IFormService;
import com.ruoyi.framework.event.DataDeleteEvent;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.template.domain.TemplateContract;
import com.ruoyi.template.domain.TemplateElement;
import com.ruoyi.template.domain.bo.TemplateAttachmentBo;
import com.ruoyi.template.domain.bo.TemplateContractBo;
import com.ruoyi.template.domain.bo.TemplateJsonBo;
import com.ruoyi.template.domain.bo.TemplateLinkRelationBo;
import com.ruoyi.template.domain.bo.TemplateScopeBo;
import com.ruoyi.template.domain.vo.TemplateAttachmentVo;
import com.ruoyi.template.domain.vo.TemplateContractVo;
import com.ruoyi.template.domain.vo.TemplateScopeVo;
import com.ruoyi.template.enums.TemplateEnums;
import com.ruoyi.template.mapper.TemplateContractMapper;
import com.ruoyi.template.mapper.TemplateElementMapper;
import com.ruoyi.template.service.ITemplateContractService;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import lombok.RequiredArgsConstructor;

/**
 * 合同模板Service业务层处理
 *
 * @author zhaoxinms
 * @date 2022-08-14
 */
@RequiredArgsConstructor
@Service
public class TemplateContractServiceImpl implements ITemplateContractService {

    private final TemplateContractMapper baseMapper;

    // 关联模板
    @Autowired
    private TemplateLinkRelationServiceImpl templateLinkRelationService;
    // 模板适用范围
    @Autowired
    private TemplateScopeServiceImpl templateScopeService;
    @Autowired
    private IFormService formService;

    @Autowired
    private ISysUserService sysUserService;

    @Autowired
    private ConfFileMapper confFileMapper;
    @Autowired
    private IConfFileService confFileService;
    @Autowired
    private TemplateElementMapper templateElementMapper;
    /**
     * 合同编号生成的规则编号
     */
    public static final String CODE = "TEMPLATE_RULE";
    private final IConfBillRuleService confBillRuleService;

    /**
     * 查询合同模板
     */
    @Override
    public TemplateContractVo queryById(String id) {
        TemplateContractVo result = baseMapper.selectVoById(id);
        List<FormVo> formVoList = formService.queryList(new FormBo());

        Map<Long, FormVo> formVoMap = new HashMap<Long, FormVo>();
        CollectionUtil.toMap(formVoList, formVoMap, item -> item.getId());
        // 合同类型
        if (StringUtils.isNotEmpty(result.getContractType())) {
            result.setContractTypeName(formVoMap.get(Long.parseLong(result.getContractType())).getName());
            result.setContractTypeArray(getParentId(formVoMap, result.getContractType()));
        }

        if (StringUtils.isNotBlank(result.getFileGroup())) {
            List<TemplateAttachmentVo> templateAttachmentVoList =
                JsonUtil.getJsonToList(result.getFileGroup(), TemplateAttachmentVo.class);
            result.setAttachmentsArray(templateAttachmentVoList);
        }
        // 关联模板
        if (TemplateEnums.LinkTemplateTypeEnums.no.getIndex().equals(result.getLinkTemplateType())) {
            List<TemplateContract> linkTemplateList = baseMapper.selectLinkTemplateName(id);
            if (CollectionUtil.isNotEmpty(linkTemplateList)) {
                result.setLinkTemplateArray(BeanUtil.copyToList(linkTemplateList, TemplateContractVo.class));
                result.setLinkTemplateTypeName(StringUtils.joinWith(",", linkTemplateList.stream()
                    .map(TemplateContract::getTemplateName).distinct().collect(Collectors.toList()).toArray()));

            }
        }
        // 适用范围
        List<TemplateScopeVo> templateScopeVoList = templateScopeService.selectScopeList(id);
        if (CollectionUtil.isNotEmpty(templateScopeVoList)) {
            List<TemplateScopeVo> scopeUserList = templateScopeVoList.stream()
                .filter(x -> x.getScopeType().equals(TemplateEnums.TemplateScopeTypeEnums.user.getIndex()))
                .collect(Collectors.toList());
            if (CollectionUtil.isNotEmpty(scopeUserList)) {
                result.setScopeUserArray(scopeUserList);
            }
            List<TemplateScopeVo> scopeDeptList = templateScopeVoList.stream()
                .filter(x -> x.getScopeType().equals(TemplateEnums.TemplateScopeTypeEnums.dept.getIndex()))
                .collect(Collectors.toList());
            if (CollectionUtil.isNotEmpty(scopeDeptList)) {
                result.setScopeDeptArray(scopeDeptList);
            }
        }

        return result;
    }

    @Override
    @Transactional
    public Boolean publish(String id) {
        LambdaQueryWrapper<TemplateContract> lqw = Wrappers.lambdaQuery();
        lqw.eq(TemplateContract::getId, id);
        TemplateContract dbModel = baseMapper.selectById(id);

        // 没有编号的需要生成编号
        if (StringUtils.isEmpty(dbModel.getTemplateCode())) {
            Map<String, String> map = new HashMap<String, String>();
            String code = confBillRuleService.getBillNumber(CODE, map, false);
            dbModel.setTemplateCode(code);
        }

        // 将该合同模板下的其他模板设置为禁用状态
        LambdaUpdateWrapper<TemplateContract> update = new LambdaUpdateWrapper<TemplateContract>();
        update.set(TemplateContract::getVersionShow, TemplateEnums.TemplateVersionShowEnums.no.getIndex());
        update.eq(TemplateContract::getTemplateCode, dbModel.getTemplateCode());
        this.baseMapper.update(null, update);

        // 当前模板设置为启用版本
        dbModel.setVersionShow(TemplateEnums.TemplateVersionShowEnums.yes.getIndex());
        dbModel.setDraftStatus(TemplateEnums.TemplateDraftStatusEnums.auditSuccess.getIndex());
        dbModel.setPublishTime(new Date());

        // 修改状态为已发布
        dbModel.setPublished("1");
        dbModel.setStatus(TemplateEnums.TemplateContractStatusEnums.publish.getIndex());
        this.baseMapper.updateById(dbModel);

        if (TemplateEnums.LinkTemplateTypeEnums.no.getIndex().equals(dbModel.getLinkTemplateType())) {
            List<TemplateContractVo> linkTemplateList = getUsedLikeTemplateList(id);
            if (CollectionUtil.isNotEmpty(linkTemplateList)) {
                linkTemplateList.stream().forEach(link -> {
                    if (!TemplateEnums.TemplateContractStatusEnums.publish.getIndex().equals(link.getStatus())) {
                        throw new ServiceException("发布失败：当前模板依赖的关联模板未发布");

                    }
                });
            }
        }
        return realPublish(id);
    }

    private Boolean realPublish(String id) {
        LambdaUpdateWrapper<TemplateContract> lqw = Wrappers.lambdaUpdate();
        lqw.eq(TemplateContract::getId, id);
        TemplateContract upModel = new TemplateContract();
        upModel.setPublished("1");
        upModel.setStatus(TemplateEnums.TemplateContractStatusEnums.publish.getIndex());
        return baseMapper.update(upModel, lqw) > 0 ? Boolean.TRUE : Boolean.FALSE;
    }

    @Override
    public Boolean stop(String id) {
        LambdaQueryWrapper<TemplateContract> lqw = Wrappers.lambdaQuery();
        lqw.eq(TemplateContract::getId, id);
        TemplateContractVo dbModel = baseMapper.selectVoById(id);
        if (TemplateEnums.LinkTemplateTypeEnums.yes.getIndex().equals(dbModel.getLinkTemplateType())) {
            List<TemplateContractVo> noLinkTemplateList = getBeUsedNoLikeTemplateList(id);
            if (CollectionUtil.isNotEmpty(noLinkTemplateList)) {
                noLinkTemplateList.stream().forEach(noLink -> {
                    if (TemplateEnums.TemplateContractStatusEnums.publish.getIndex().equals(noLink.getStatus())) {
                        realStop(noLink.getId());
                    }
                });
            }
        }

        return realStop(id);
    }

    private Boolean realStop(String id) {
        LambdaUpdateWrapper<TemplateContract> luw = Wrappers.lambdaUpdate();
        luw.eq(TemplateContract::getId, id);
        TemplateContract upModel = new TemplateContract();
        upModel.setPublished("1");
        upModel.setStatus(TemplateEnums.TemplateContractStatusEnums.stop.getIndex());
        return baseMapper.update(upModel, luw) > 0 ? Boolean.TRUE : Boolean.FALSE;
    }

    @Override
    public Boolean rePublish(String id) {
        LambdaQueryWrapper<TemplateContract> lqw = Wrappers.lambdaQuery();
        lqw.eq(TemplateContract::getId, id);
        TemplateContractVo dbModel = baseMapper.selectVoById(id);
        if (TemplateEnums.LinkTemplateTypeEnums.no.getIndex().equals(dbModel.getLinkTemplateType())) {
            List<TemplateContractVo> linkTemplateList = getUsedLikeTemplateList(id);
            if (CollectionUtil.isNotEmpty(linkTemplateList)) {
                linkTemplateList.stream().forEach(link -> {
                    if (!TemplateEnums.TemplateContractStatusEnums.publish.getIndex().equals(link.getStatus())) {
                        throw new ServiceException("当前非关联模板存在未发布的关联模板");
                    }
                });
            }
        }
        return realRePublish(id);
    }

    private Boolean realRePublish(String id) {
        LambdaUpdateWrapper<TemplateContract> lqw = Wrappers.lambdaUpdate();
        lqw.eq(TemplateContract::getId, id);
        TemplateContract upModel = new TemplateContract();
        upModel.setPublished("1");
        upModel.setStatus(TemplateEnums.TemplateContractStatusEnums.publish.getIndex());
        return baseMapper.update(upModel, lqw) > 0 ? Boolean.TRUE : Boolean.FALSE;
    }

    // 合同类型处理
    List<String> getParentId(Map<Long, FormVo> formVoMap, String childId) {
        List<String> list = new ArrayList<String>();
        while (true) {
            if (formVoMap.containsKey(Long.parseLong(childId)) && !"0".equals(childId)) {
                list.add(0, childId);
                childId = formVoMap.get(Long.parseLong(childId)).getParentId() + "";
            } else {
                break;
            }
        }
        return list;
    }

    /**
     * 查询合同模板列表
     */
    @Override
    public TableDataInfo<TemplateContractVo> queryPageList(TemplateContractBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TemplateContract> lqw = buildQueryWrapper(bo);
        Page<TemplateContractVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        if (result != null && CollectionUtil.isNotEmpty(result.getRecords())) {

            List<FormVo> formVoList = formService.queryList(new FormBo());
            Map<Long, String> formVoMap = CollectionUtil.fieldValueAsMap(formVoList, "id", "name");
            Map<String, SysUser> sysUserMap = new HashMap<String, SysUser>();
            SysUser sysUser = null;
            for (TemplateContractVo vo : result.getRecords()) {
                if (TemplateEnums.LinkTemplateTypeEnums.no.getIndex().toString().equals(vo.getLinkTemplateType())) {
                    List<TemplateContract> linkTemplateList = baseMapper.selectLinkTemplateName(vo.getId());
                    if (CollectionUtil.isNotEmpty(linkTemplateList)) {
                        vo.setLinkTemplateTypeName(StringUtils.joinWith(",", linkTemplateList.stream()
                            .map(TemplateContract::getTemplateName).distinct().collect(Collectors.toList()).toArray()));
                    }
                }
                if (StringUtils.isNotEmpty(vo.getContractType())) {
                    vo.setContractTypeName(formVoMap.get(Long.parseLong(vo.getContractType())));
                }
                if (sysUserMap.containsKey(vo.getCreateBy())) {
                    sysUser = sysUserMap.get(vo.getCreateBy());
                } else {
                    sysUser = sysUserService.selectUserByUserName(vo.getCreateBy());
                }
                if (sysUser != null) {
                    vo.setCreateNickName(sysUser.getNickName());
                }
            }
        }

        return TableDataInfo.build(result);
    }

    /**
     * 查询合同模板列表
     */
    @Override
    public List<TemplateContractVo> queryList(TemplateContractBo bo) {
        LambdaQueryWrapper<TemplateContract> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    @Override
    public List<TemplateContractVo> getUsedLikeTemplateList(String id) {
        // 查询当前非关联模板引用的关联模板集合
        LambdaQueryWrapper<TemplateContract> lqw = Wrappers.lambdaQuery(TemplateContract.class);
        // lqw.eq(TemplateContract::getStatus,TemplateEnums.TemplateContractStatusEnums.publish.getIndex());
        lqw.eq(TemplateContract::getLinkTemplateType, TemplateEnums.LinkTemplateTypeEnums.yes.getIndex());
        lqw.exists(" SELECT " + "  1 " + " FROM " + "  TEMPLATE_LINK_RELATION " + " WHERE "
            + "  TEMPLATE_LINK_RELATION.DEL_FLAG = 0 " + " AND TEMPLATE_LINK_RELATION.CHILD_ID = TEMPLATE_CONTRACT. ID "
            + " AND TEMPLATE_LINK_RELATION.PARENT_ID = " + id);
        return baseMapper.selectVoList(lqw);
    }

    @Override
    public List<TemplateContractVo> getBeUsedNoLikeTemplateList(String id) {
        // 查询当前关联模板被那些非关联模板引用
        LambdaQueryWrapper<TemplateContract> lqw = Wrappers.lambdaQuery(TemplateContract.class);
        // lqw.eq(TemplateContract::getStatus,TemplateEnums.TemplateContractStatusEnums.publish.getIndex());
        lqw.eq(TemplateContract::getLinkTemplateType, TemplateEnums.LinkTemplateTypeEnums.no.getIndex());
        lqw.exists(" SELECT " + "  1 " + " FROM " + "  TEMPLATE_LINK_RELATION " + " WHERE "
            + "  TEMPLATE_LINK_RELATION.DEL_FLAG = 0 " + " AND TEMPLATE_LINK_RELATION.CHILD_ID =  " + id
            + " AND TEMPLATE_LINK_RELATION.PARENT_ID = TEMPLATE_CONTRACT. ID");
        return baseMapper.selectVoList(lqw);
    }

    /**
     * 查询合同模板列表
     */
    @Override
    public List<TemplateContractVo> getLoginerCanUseTemplate(TemplateContractBo bo) {
        List<TemplateContractVo> result;
        Long[] depts = LoginHelper.getLoginUser().getDeptIds();
        String deptIdSql = "(" + StringUtils.join(depts, ",") + ")";

        LambdaQueryWrapper<TemplateContract> lqw = Wrappers.lambdaQuery();
        lqw.eq(TemplateContract::getStatus, TemplateEnums.TemplateContractStatusEnums.publish.getIndex());
        lqw.eq(TemplateContract::getContractType, bo.getContractType());
        lqw.eq(TemplateContract::getVersionShow, TemplateEnums.TemplateVersionShowEnums.yes.getIndex()); // 必须是可见版本
        lqw.exists("SELECT " + " 1 " + "FROM " + "  TEMPLATE_SCOPE " + "WHERE " + "  TEMPLATE_SCOPE.DEL_FLAG = 0 "
            + "AND TEMPLATE_SCOPE.TEMPLATE_ID = TEMPLATE_CONTRACT. ID " + "AND ( " + "  TEMPLATE_SCOPE.USER_ID =  "
            + LoginHelper.getUserId() + "  OR TEMPLATE_SCOPE.DEPT_ID in  " + deptIdSql + ")");
        result = baseMapper.selectVoList(lqw);
        if (CollectionUtil.isNotEmpty(result)) {
            for (TemplateContractVo vo : result) {
                // 附件
                TemplateAttachmentBo templateAttachmentBo = new TemplateAttachmentBo();
                templateAttachmentBo.setTemplateId(vo.getId());

                if (StringUtils.isNotBlank(vo.getFileGroup())) {
                    List<TemplateAttachmentVo> templateAttachmentVoList =
                        JsonUtil.getJsonToList(vo.getFileGroup(), TemplateAttachmentVo.class);
                    vo.setAttachmentsArray(templateAttachmentVoList);
                } else {
                    vo.setAttachmentsArray(new ArrayList<>());
                }

                // 关联模板
                if (TemplateEnums.LinkTemplateTypeEnums.no.getIndex().equals(vo.getLinkTemplateType())) {
                    List<TemplateContract> linkTemplateList = baseMapper.selectLinkTemplateName(vo.getId());
                    List<TemplateContractVo> linkVos =
                        JsonUtil.getJsonToList(linkTemplateList, TemplateContractVo.class);
                    for (TemplateContractVo linkVo : linkVos) {
                        TemplateAttachmentVo att = new TemplateAttachmentVo();
                        att.setAttachmentFileName(linkVo.getMainFileName());
                        att.setAttachmentFilePath(linkVo.getMainFilePath());
                        vo.getAttachmentsArray().add(att);

                        // 查询关联模板的文件
                        TemplateAttachmentBo linkAttachmentBo = new TemplateAttachmentBo();
                        linkAttachmentBo.setTemplateId(linkVo.getId());

                        // List<TemplateAttachmentVo> linkAttach =
                        // templateAttachmentService.queryList(linkAttachmentBo);
                        // if (CollectionUtil.isNotEmpty(linkAttach)) {
                        // linkVo.setAttachmentsArray(linkAttach);
                        // vo.getAttachmentsArray().addAll(linkAttach);
                        // }
                        if (StringUtils.isNotBlank(linkVo.getFileGroup())) {
                            List<TemplateAttachmentVo> linkAttach =
                                JsonUtil.getJsonToList(linkVo.getFileGroup(), TemplateAttachmentVo.class);
                            vo.getAttachmentsArray().addAll(linkAttach);
                        }
                    }

                    if (CollectionUtil.isNotEmpty(linkTemplateList)) {
                        vo.setLinkTemplateArray(BeanUtil.copyToList(linkTemplateList, TemplateContractVo.class));
                        vo.setLinkTemplateTypeName(StringUtils.joinWith(",", linkTemplateList.stream()
                            .map(TemplateContract::getTemplateName).distinct().collect(Collectors.toList()).toArray()));
                    }
                }
            }
        }
        return result;
    }

    private LambdaQueryWrapper<TemplateContract> buildQueryWrapper(TemplateContractBo bo) {
        LambdaQueryWrapper<TemplateContract> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getTemplateName()), TemplateContract::getTemplateName, bo.getTemplateName());
        lqw.eq(StringUtils.isNotBlank(bo.getTemplateCode()), TemplateContract::getTemplateCode, bo.getTemplateCode());
        lqw.eq(StringUtils.isNotBlank(bo.getContractType()), TemplateContract::getContractType, bo.getContractType());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), TemplateContract::getStatus, bo.getStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getVersionShow()), TemplateContract::getVersionShow, bo.getVersionShow());

        lqw.exists(StringUtils.isNotBlank(bo.getCreateBy()),
            "  SELECT " + "  1 " + " FROM " + "  sys_user " + " WHERE "
                + "  TEMPLATE_CONTRACT.CREATE_BY = SYS_USER.user_name "
                + " AND TEMPLATE_CONTRACT.TENANT_ID = SYS_USER.TENANT_ID " + " AND SYS_USER.DEL_FLAG = 0 "
                + " AND SYS_USER.NICK_NAME LIKE '%" + bo.getCreateBy() + "%' ");

        // lqw.like(StringUtils.isNotBlank(bo.getCreateBy()),
        // TemplateContract::getCreateBy, bo.getCreateBy());

        lqw.eq(StringUtils.isNotBlank(bo.getLinkTemplateType()), TemplateContract::getLinkTemplateType,
            bo.getLinkTemplateType());

        lqw.between(StringUtils.isNotBlank(bo.getBeginCreateTime()) && StringUtils.isNotBlank(bo.getEndCreateTime()),
            TemplateContract::getCreateTime,
            StringUtils.isNotBlank(bo.getBeginCreateTime()) ? DateUtils.parseDate(bo.getBeginCreateTime()) : null,
            StringUtils.isNotBlank(bo.getEndCreateTime()) ? DateUtils.parseDate(bo.getEndCreateTime()) : null);

        lqw.exists(StringUtils.isNotBlank(bo.getLinkTemplateName()),
            "SELECT " + " 1 " + "FROM " + " TEMPLATE_LINK_RELATION "
                + "LEFT JOIN TEMPLATE_CONTRACT childTab ON TEMPLATE_LINK_RELATION.CHILD_ID = CHILDTAB. ID "
                + "AND childTab.DEL_FLAG = '0' " + "WHERE " + " TEMPLATE_LINK_RELATION.DEL_FLAG = '0' "
                + "AND TEMPLATE_LINK_RELATION.PARENT_ID = TEMPLATE_CONTRACT. ID " + "and childTab.TEMPLATE_NAME like '%"
                + bo.getLinkTemplateName() + "%' ");
        lqw.orderByDesc(TemplateContract::getUpdateTime);
        return lqw;
    }

    /**
     * 新增合同模板
     */
    @Override
    @Transactional
    public Boolean insertByBo(TemplateContractBo bo) {
        TemplateContract add = BeanUtil.toBean(bo, TemplateContract.class);
        add.setCreateDeptId("");
        add.setStatus("0");
        add.setPublished("0");
        add.setDraftStatus(TemplateEnums.TemplateDraftStatusEnums.create.getIndex());
        add.setVersionShow(TemplateEnums.TemplateVersionShowEnums.no.getIndex());
        validEntityBeforeSave(add);
        // 自定义表单JSON
        FormVo formVo = this.formService.queryById(Long.valueOf(bo.getContractType()));
        if (formVo != null) {
            add.setJson(formVo.getJson());
        }

        ConfFile file = confFileService.getById(Long.valueOf(bo.getMainFileId()));

        add.setMainFileId(file.getId());
        add.setMainFilePath(file.getFileName());
        if (CollectionUtil.isNotEmpty(bo.getAttachmentsArray())) {
            add.setFileGroup(JsonUtils.toJsonString(bo.getAttachmentsArray()));
        }

        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
            if (TemplateEnums.LinkTemplateTypeEnums.no.getIndex().toString().equals(add.getLinkTemplateType())
                && CollectionUtil.isNotEmpty(bo.getLinkTemplateArray())) {
                for (TemplateContractVo item : bo.getLinkTemplateArray()) {
                    TemplateLinkRelationBo linkRelationBo = new TemplateLinkRelationBo();
                    linkRelationBo.setParentId(add.getId());
                    linkRelationBo.setChildId(item.getId());
                    templateLinkRelationService.insertByBo(linkRelationBo);
                }
            }
            if (CollectionUtil.isNotEmpty(bo.getScopeUserArray())) {
                for (TemplateScopeBo item : bo.getScopeUserArray()) {
                    TemplateScopeBo scopeBo = new TemplateScopeBo();
                    scopeBo.setTemplateId(add.getId());
                    scopeBo.setScopeType(TemplateEnums.TemplateScopeTypeEnums.user.getIndex());
                    scopeBo.setUserId(item.getUserId());
                    templateScopeService.insertByBo(scopeBo);
                }
            }

            if (CollectionUtil.isNotEmpty(bo.getScopeDeptArray())) {
                for (TemplateScopeBo item : bo.getScopeDeptArray()) {
                    TemplateScopeBo scopeBo = new TemplateScopeBo();
                    scopeBo.setTemplateId(add.getId());
                    scopeBo.setScopeType(TemplateEnums.TemplateScopeTypeEnums.dept.getIndex());
                    scopeBo.setDeptId(item.getDeptId());
                    templateScopeService.insertByBo(scopeBo);
                }
            }
        }
        return flag;
    }

    /**
     * 修改合同模板
     */
    @Override
    @Transactional
    public Boolean updateByBo(TemplateContractBo bo) {
        TemplateContract update = BeanUtil.toBean(bo, TemplateContract.class);
        validEntityBeforeSave(update);
        if (StringUtils.isEmpty(bo.getVersion())) {
            bo.setVersion("");
        }

        ConfFile file = confFileService.getById(Long.valueOf(bo.getMainFileId()));

        update.setMainFileId(file.getId());
        update.setMainFilePath(file.getFileName());

        String fileGroup = uploadAttachFile(bo);
        update.setFileGroup(fileGroup);

        boolean flag = baseMapper.updateById(update) > 0;
        if (flag) {
            templateLinkRelationService.deleteByTemplateId(update.getId());
            templateScopeService.deleteByTemplateId(update.getId());

            if (TemplateEnums.LinkTemplateTypeEnums.no.getIndex().toString().equals(update.getLinkTemplateType())
                && CollectionUtil.isNotEmpty(bo.getLinkTemplateArray())) {
                for (TemplateContractVo item : bo.getLinkTemplateArray()) {
                    TemplateLinkRelationBo linkRelationBo = new TemplateLinkRelationBo();
                    linkRelationBo.setParentId(update.getId());
                    linkRelationBo.setChildId(item.getId());
                    templateLinkRelationService.insertByBo(linkRelationBo);
                }
            }
            if (CollectionUtil.isNotEmpty(bo.getScopeUserArray())) {
                for (TemplateScopeBo item : bo.getScopeUserArray()) {
                    TemplateScopeBo scopeBo = new TemplateScopeBo();
                    scopeBo.setTemplateId(update.getId());
                    scopeBo.setScopeType(TemplateEnums.TemplateScopeTypeEnums.user.getIndex());
                    scopeBo.setUserId(item.getUserId());
                    templateScopeService.insertByBo(scopeBo);
                }
            }

            if (CollectionUtil.isNotEmpty(bo.getScopeDeptArray())) {
                for (TemplateScopeBo item : bo.getScopeDeptArray()) {
                    TemplateScopeBo scopeBo = new TemplateScopeBo();
                    scopeBo.setTemplateId(update.getId());
                    scopeBo.setScopeType(TemplateEnums.TemplateScopeTypeEnums.dept.getIndex());
                    scopeBo.setDeptId(item.getDeptId());
                    templateScopeService.insertByBo(scopeBo);
                }
            }
        }
        return flag;
    }

    // private ConfFile uploadMainFile(TemplateContractBo bo) {
    //
    // // 如果bo查询的版本号 ，版本号不为空或者1.0，则需要复制一下这个文件
    // if (StringUtils.isEmpty(bo.getVersion())) {
    // if (StringUtils.isBlank(bo.getMainFileId()) || !NumberUtil.isInteger(bo.getMainFileId())) {
    // ConfFile
    //
    // ConfFile confFile1 = new ConfFile();
    // confFile1.setModule("template");
    // String suffix1 = StringUtils.substringAfterLast(bo.getMainFileName(), ".");
    // confFile1.setFileSuffix(suffix1);
    // confFile1.setFileName(bo.getMainFilePath());
    // confFile1.setOriginalName(bo.getMainFileName());
    // confFile1.setUrl(bo.getMainFilePath());
    // confFileMapper.insert(confFile1);
    // return confFile1;
    // }
    // return null;
    // } else {
    // if (StringUtils.isBlank(bo.getMainFileId()) || !NumberUtil.isInteger(bo.getMainFileId())) {
    // String localPath = RuoYiConfig.getProfile();
    // String mainFilePath = localPath
    // + StringUtils.substringAfter(bo.getMainFilePath(), Constants.RESOURCE_PREFIX);
    // ConfFile newFile;
    // try {
    // newFile = confFileService.copyFile(new File(mainFilePath), bo.getMainFileName(), "template");
    // return newFile;
    // } catch (IOException e) {
    // // TODO Auto-generated catch block
    // e.printStackTrace();
    // }
    // }
    // return null;
    // }
    // }

    private String uploadAttachFile(TemplateContractBo bo) {
        if (CollectionUtil.isNotEmpty(bo.getAttachmentsArray())) {

            return JsonUtil.getObjectToString(bo.getAttachmentsArray());
        }
        return null;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TemplateContract entity) {
        // TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除合同模板
     */
    @Override
    @Transactional
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务上的校验,判断是否需要校验
        }

        boolean result = baseMapper.deleteBatchIds(ids) > 0;
        if (result) {
            ids.stream().forEach(x -> {
                templateLinkRelationService.deleteByTemplateId(x);
                templateScopeService.deleteByTemplateId(x);
            });
        }
        return result;

    }

    @Override
    public TemplateContractVo queryFilesById(@NotNull(message = "主键不能为空") String id) {
        TemplateContractVo vo = baseMapper.selectVoById(id);
        // 附件
        if (StringUtils.isNotBlank(vo.getFileGroup())) {
            List<TemplateAttachmentVo> templateAttachmentVoList =
                JsonUtil.getJsonToList(vo.getFileGroup(), TemplateAttachmentVo.class);
            vo.setAttachmentsArray(templateAttachmentVoList);
        } else {
            vo.setAttachmentsArray(new ArrayList<>());
        }

        // 关联模板
        if (TemplateEnums.LinkTemplateTypeEnums.no.getIndex().equals(vo.getLinkTemplateType())) {
            List<TemplateContract> linkTemplateList = baseMapper.selectLinkTemplateName(vo.getId());
            List<TemplateContractVo> linkVos = JsonUtil.getJsonToList(linkTemplateList, TemplateContractVo.class);
            for (TemplateContractVo linkVo : linkVos) {
                TemplateAttachmentVo att = new TemplateAttachmentVo();
                att.setAttachmentFileName(linkVo.getMainFileName());
                att.setAttachmentFilePath(linkVo.getMainFilePath());
                vo.getAttachmentsArray().add(att);

                // 查询关联模板的文件
                if (StringUtils.isNotBlank(linkVo.getFileGroup())) {
                    List<TemplateAttachmentVo> linkAttach =
                        JsonUtil.getJsonToList(linkVo.getFileGroup(), TemplateAttachmentVo.class);
                    vo.getAttachmentsArray().addAll(linkAttach);
                }

            }

            if (CollectionUtil.isNotEmpty(linkTemplateList)) {
                vo.setLinkTemplateArray(BeanUtil.copyToList(linkTemplateList, TemplateContractVo.class));
                vo.setLinkTemplateTypeName(StringUtils.joinWith(",", linkTemplateList.stream()
                    .map(TemplateContract::getTemplateName).distinct().collect(Collectors.toList()).toArray()));
            }
        }
        return vo;
    }

    /**
     * 当删除合同类型的时候判断是否已经被使用
     * @param event 删除事件
     */
    @EventListener
    public void deleteContractTypeListener(DataDeleteEvent event) {
        if (event.getTable().equals(DataDeleteEvent.TABLE_CONTRACT_TYPE)) {
            TemplateContractBo bo = new TemplateContractBo();
            bo.setContractType(event.getId());
            LambdaQueryWrapper<TemplateContract> lqw = this.buildQueryWrapper(bo);
            long count = this.baseMapper.selectCount(lqw);
            if (count > 0) {
                throw new ServiceException("删除失败！该合同类型已被使用");
            }
        }
    }

    @Override
    public Boolean updateTemplateJson(TemplateJsonBo bo) {
        TemplateContract update = BeanUtil.toBean(bo, TemplateContract.class);
        boolean flag = baseMapper.updateById(update) > 0;
        return flag;
    }

    @Override
    public List<TemplateContract> getTemplateByCode(String templateCode) {
        if (StringUtils.isEmpty(templateCode)) {
            throw new ServiceException("模板编号不能为空");
        }
        LambdaQueryWrapper<TemplateContract> query = new LambdaQueryWrapper<TemplateContract>();
        query.eq(TemplateContract::getTemplateCode, templateCode);
        return this.baseMapper.selectList(query);
    }

    @Override
    public List<TemplateContract> getPublishedByCode(String templateCode) {
        if (StringUtils.isEmpty(templateCode)) {
            throw new ServiceException("模板编号不能为空");
        }
        LambdaQueryWrapper<TemplateContract> query = new LambdaQueryWrapper<TemplateContract>();
        query.eq(TemplateContract::getTemplateCode, templateCode);
        query.eq(TemplateContract::getPublished, "1");
        return this.baseMapper.selectList(query);
    }

    @Override
    @Transactional
    public void addNewVersion(String templateId, String newVersion) {
        BigDecimal nvb = new BigDecimal(newVersion);
        TemplateContractVo template = this.queryById(templateId);
        // 查询当前模板的所有版本
        List<TemplateContract> templates = this.getTemplateByCode(template.getTemplateCode());

        // 第一个版本号不能重复，第二个新版本号必须是最大的
        for (TemplateContract t : templates) {
            BigDecimal old = new BigDecimal(t.getVersion());

            if (old.compareTo(nvb) > 0) {
                throw new ServiceException("新版本号小于历史版本，创建失败");
            }

            if (old.compareTo(nvb) == 0) {
                throw new ServiceException("当前版本号已经存在，创建失败");
            }
        }

        TemplateContractBo newTemplate = BeanUtil.toBean(template, TemplateContractBo.class);
        // 复制模板正文
        String localPath = RuoYiConfig.getProfile();
        String mainFilePath =
            localPath + StringUtils.substringAfter(template.getMainFilePath(), Constants.RESOURCE_PREFIX);
        try {
            ConfFile file = confFileService.copyFile(new File(mainFilePath), template.getMainFileName(), "template");
            newTemplate.setMainFileId("" + file.getId());
            newTemplate.setMainFilePath(file.getFileName());
        } catch (IOException e) {
            throw new ServiceException("创建新版本失败");
        }

        newTemplate.setId("");
        newTemplate.setVersion(newVersion);
        newTemplate.setCreateTime(null);
        newTemplate.setCreateBy(null);
        this.insertByBo(newTemplate);

        // 复制旧模板的模板元素绑定信息
        LambdaQueryWrapper<TemplateElement> elementsQuery = new LambdaQueryWrapper<TemplateElement>();
        elementsQuery.eq(TemplateElement::getTemplateId, templateId);
        List<TemplateElement> elements = this.templateElementMapper.selectList(elementsQuery);
        for (TemplateElement element : elements) {
            element.setId(null);
            element.setTemplateId(newTemplate.getId());
            // element.setFileId(newTemplate.getMainFileId());
            // element.setDocId();
            element.setCreateBy(null);
            element.setCreateTime(null);
            element.setUpdateBy(null);
            element.setUpdateTime(null);
            this.templateElementMapper.insert(element);
        }
    }

    @Override
    public void changeVersion(String templateId) {
        TemplateContract template = this.baseMapper.selectById(templateId);

        // 将该合同模板下的其他模板设置为禁用状态
        LambdaUpdateWrapper<TemplateContract> update = new LambdaUpdateWrapper<TemplateContract>();
        update.set(TemplateContract::getVersionShow, TemplateEnums.TemplateVersionShowEnums.no.getIndex());
        update.eq(TemplateContract::getTemplateCode, template.getTemplateCode());
        this.baseMapper.update(null, update);

        // 当前模板设置为启用版本
        template.setVersionShow(TemplateEnums.TemplateVersionShowEnums.yes.getIndex());
        this.baseMapper.updateById(template);
    }
}
