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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.service.IConfBillRuleService;
import com.ruoyi.form.domain.bo.FormBo;
import com.ruoyi.form.domain.vo.FormVo;
import com.ruoyi.form.service.IFormService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.template.domain.TemplateClause;
import com.ruoyi.template.domain.bo.TemplateClauseBo;
import com.ruoyi.template.domain.vo.TemplateClauseContractVo;
import com.ruoyi.template.domain.vo.TemplateClauseInfo;
import com.ruoyi.template.domain.vo.TemplateClauseTypeVo;
import com.ruoyi.template.domain.vo.TemplateClauseVo;
import com.ruoyi.template.mapper.TemplateClauseMapper;
import com.ruoyi.template.service.ITemplateClauseService;
import com.ruoyi.template.service.ITemplateClauseTypeService;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import lombok.RequiredArgsConstructor;

/**
 * 模板条款库Service业务层处理
 *
 * @author zhaoxinms
 * @date 2022-08-08
 */
@RequiredArgsConstructor
@Service
public class TemplateClauseServiceImpl implements ITemplateClauseService {

    private final TemplateClauseMapper baseMapper;
    @Autowired
    private ITemplateClauseTypeService templateClauseTypeService;
    @Autowired
    private IFormService formService;
    private final IConfBillRuleService iConfBillRuleService;

    @Autowired
    private ISysUserService sysUserService;

    /**
     * 查询模板条款库
     */
    @Override
    public TemplateClauseVo queryById(String id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询模板条款库列表
     */
    @Override
    public TableDataInfo<TemplateClauseVo> queryPageList(TemplateClauseBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TemplateClause> lqw = buildQueryWrapper(bo);
        Page<TemplateClauseVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        convertEntityForList(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询模板条款库列表
     */
    @Override
    public List<TemplateClauseVo> queryList(TemplateClauseBo bo) {
        LambdaQueryWrapper<TemplateClause> lqw = buildQueryWrapper(bo);
        List<TemplateClauseVo> list = baseMapper.selectVoList(lqw);
        convertEntityForList(list);
        return list;
    }

    /**
     * 通过条款编号查询
     */
    public List<TemplateClauseVo> queryList(List<String> clauseCodes) {
        LambdaQueryWrapper<TemplateClause> lqw = Wrappers.lambdaQuery();
        lqw.in(true, TemplateClause::getClauseCode, clauseCodes);
        lqw.orderByAsc(TemplateClause::getUpdateTime);
        List<TemplateClauseVo> list = baseMapper.selectVoList(lqw);
        convertEntityForList(list);
        return list;
    }

    @Override
    public List<TemplateClauseContractVo> queryListForContract(TemplateClauseBo bo) {
        List<TemplateClauseVo> list = queryList(bo);
        List<TemplateClauseContractVo> vos = new ArrayList<>();
        for (TemplateClauseVo vo : list) {
            TemplateClauseContractVo tccVo = getTemplateClauseContractVo(vos, vo.getClaustTypeId());
            if (tccVo == null) {
                tccVo = new TemplateClauseContractVo();
                tccVo.setClaustTypeId(vo.getClaustTypeId());
                tccVo.setClaustTypeName(vo.getClaustTypeName());
                vos.add(tccVo);
            }
            TemplateClauseInfo info = new TemplateClauseInfo(vo.getId(), vo.getClauseName(), vo.getClauseCode(),
                vo.getClauseContent(), vo.getRemarks());
            tccVo.getClauseInfoList().add(info);
        }
        return vos;
    }

    /**
     * 通过条款编号组查询
     */
    public List<TemplateClauseContractVo> queryListForContract(List<String> clauseCodes) {
        List<TemplateClauseVo> list = queryList(clauseCodes);
        List<TemplateClauseContractVo> vos = new ArrayList<>();
        for (TemplateClauseVo vo : list) {
            TemplateClauseContractVo tccVo = new TemplateClauseContractVo();
            tccVo.setClaustTypeId(vo.getClaustTypeId());
            tccVo.setClaustTypeName(vo.getClaustTypeName());
            tccVo.setClaustTypeCode(vo.getClaustTypeCode());
            vos.add(tccVo);

            // 将下划线转换为input标签，并且根据下划线的个数决定input的长度
            vo.setClauseContent(this.changeUnderlineToHTML(vo.getClauseContent()));
            TemplateClauseInfo info = new TemplateClauseInfo(vo.getId(), vo.getClauseName(), vo.getClauseCode(),
                vo.getClauseContent(), vo.getRemarks());
            tccVo.getClauseInfoList().add(info);
        }
        return vos;
    }

    private TemplateClauseContractVo getTemplateClauseContractVo(List<TemplateClauseContractVo> vos,
        String claustTypeId) {
        for (TemplateClauseContractVo vo : vos) {
            if (org.apache.commons.lang.StringUtils.equals(vo.getClaustTypeId(), claustTypeId)) {
                return vo;
            }
        }
        return null;
    }

    private String changeUnderlineToHTML(String content) {
        StringBuilder newContent = new StringBuilder();
        String preContent = "";
        int underlineNum = 0;
        for (int i = 0; i < content.length(); i++) {
            String s = content.substring(i, i + 1);
            if (s.equals("_")) {
                // 如果是下划线，下划线总数+1;
                underlineNum += 1;

                // 判断下一个字符
                // 1.如果没有下一个字母了，根据unlineNum生成input
                if (i + 1 == content.length()) {
                    int totalWidth = underlineNum * 10;
                    newContent.append("<input style='width:" + totalWidth + "px'/>");
                } else {
                    String nextChar = content.substring(i + 1, i + 2);

                    if (nextChar.equals("_")) {
                        // 1.如果是下划线，什么都不做
                    } else {
                        // 2.如果不是下划线，生成input,并清空underlineNum
                        int totalWidth = underlineNum * 10;
                        newContent.append("<input style='width:" + totalWidth + "px'/>");
                        underlineNum = 0;
                    }
                }

            } else {
                newContent.append(s);
            }
        }

        return newContent.toString();
    }

    private LambdaQueryWrapper<TemplateClause> buildQueryWrapper(TemplateClauseBo bo) {
        LambdaQueryWrapper<TemplateClause> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getClauseName()), TemplateClause::getClauseName, bo.getClauseName());
        lqw.eq(StringUtils.isNotBlank(bo.getClauseCode()), TemplateClause::getClauseCode, bo.getClauseCode());
        if (StringUtils.isNotBlank(bo.getContractType())) {
            String[] args = StringUtils.split(bo.getContractType(), ",");
            if (args.length == 1) {
                lqw.like(StringUtils.isNotBlank(bo.getContractType()), TemplateClause::getContractType,
                    bo.getContractType());
            } else {
                lqw.and(wrapper -> {
                    for (int i = 0; i < args.length; i++) {
                        String arg = args[i];
                        wrapper.or().like(true, TemplateClause::getContractType, arg);
                    }
                });
            }
        }
        lqw.eq(StringUtils.isNotBlank(bo.getClaustTypeId()), TemplateClause::getClaustTypeId, bo.getClaustTypeId());
        lqw.orderByDesc(TemplateClause::getUpdateTime);
        return lqw;
    }

    /**
     * 新增模板条款库
     */
    @Override
    public Boolean insertByBo(TemplateClauseBo bo) {
        TemplateClause add = BeanUtil.toBean(bo, TemplateClause.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            // 清除已使用的编号缓存
            iConfBillRuleService.useBillNumber("TEMPLATE_TERM_CODE_RULE");
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改模板条款库
     */
    @Override
    public Boolean updateByBo(TemplateClauseBo bo) {
        TemplateClause update = BeanUtil.toBean(bo, TemplateClause.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 列表字段转换
     */
    private void convertEntityForList(List<TemplateClauseVo> templateClauseVoList) {
        List<TemplateClauseTypeVo> templateClauseTypeVoList = templateClauseTypeService.getAllClauseType();
        Map<String, TemplateClauseTypeVo> templateClauseTypeVoMap =
            templateClauseTypeVoList.stream().collect(Collectors.toMap(TemplateClauseTypeVo::getId, vo -> vo));

        List<FormVo> formVoList = formService.queryList(new FormBo());
        Map<Long, String> formVoMap = CollectionUtil.fieldValueAsMap(formVoList, "id", "name");

        Map<String, SysUser> sysUserMap = new HashMap<>();
        SysUser sysUser = null;
        for (TemplateClauseVo vo : templateClauseVoList) {
            if (StringUtils.isNotEmpty(vo.getClaustTypeId())) {
                TemplateClauseTypeVo typeVo = templateClauseTypeVoMap.get(vo.getClaustTypeId());
                if (typeVo != null) {
                    vo.setClaustTypeName(typeVo.getClauseTypeName());
                    vo.setClaustTypeCode(typeVo.getClauseTypeCode());
                }
            }
            if (StringUtils.isNotEmpty(vo.getContractType())) {
                List<String> contractTypeNameArray = new ArrayList<String>();
                JSONArray itemArray = JSONUtil.parseArray(vo.getContractType());
                for (Object item : itemArray) {
                    if (item != null) {
                        JSONArray itemList = (JSONArray)item;
                        if (CollectionUtil.isNotEmpty(itemList)) {
                            List<String> itemArr = new ArrayList<String>();
                            for (Object obj : itemList) {
                                itemArr.add(formVoMap.get(Long.parseLong((String)obj)));
                            }
                            contractTypeNameArray.add(String.join("/", itemArr));
                        }
                    }
                }
                //
                if (CollectionUtil.isNotEmpty(contractTypeNameArray)) {
                    vo.setContractTypeNameArray(String.join(",", contractTypeNameArray));
                }
            }
            if (sysUserMap.containsKey(vo.getCreateBy())) {
                sysUser = sysUserMap.get(vo.getCreateBy());
            } else {
                sysUser = sysUserService.selectUserByUserName(vo.getCreateBy());
            }
            vo.setCreateByName(sysUser.getNickName());
        }

    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TemplateClause entity) {
        // TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除模板条款库
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
