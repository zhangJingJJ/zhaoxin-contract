package com.ruoyi.conf.service.impl;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.domain.ConfFulfilTemplate;
import com.ruoyi.conf.domain.bo.ConfFulfilTemplateBo;
import com.ruoyi.conf.domain.vo.ConfFulfilTemplateVo;
import com.ruoyi.conf.mapper.ConfFulfilTemplateMapper;
import com.ruoyi.conf.service.IConfFulfilTemplateService;
import com.ruoyi.system.service.ISysUserService;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

/**
 * 履约范例配置Service业务层处理
 *
 * @author fanhuibin
 * @date 2022-07-25
 */
@RequiredArgsConstructor
@Service
public class ConfFulfilTemplateServiceImpl implements IConfFulfilTemplateService {

    private final ConfFulfilTemplateMapper baseMapper;
    private final ISysUserService sysUserService;

    /**
     * 查询履约范例配置
     */
    @Override
    public ConfFulfilTemplateVo queryById(Long id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询履约范例配置列表
     */
    @Override
    public TableDataInfo<ConfFulfilTemplateVo> queryPageList(ConfFulfilTemplateBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ConfFulfilTemplate> lqw = buildQueryWrapper(bo);
        Page<ConfFulfilTemplateVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        // 遍历填入用户姓名
        for (ConfFulfilTemplateVo template : result.getRecords()) {
            template.setUpdateUser(sysUserService.getNameByLoginName(template.getUpdateBy()));
        }

        return TableDataInfo.build(result);
    }

    /**
     * 查询履约范例配置列表
     */
    @Override
    public List<ConfFulfilTemplateVo> queryList(ConfFulfilTemplateBo bo) {
        LambdaQueryWrapper<ConfFulfilTemplate> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ConfFulfilTemplate> buildQueryWrapper(ConfFulfilTemplateBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ConfFulfilTemplate> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getName()), ConfFulfilTemplate::getName, bo.getName());
        lqw.eq(bo.getContractTypeId() != null, ConfFulfilTemplate::getContractTypeId, bo.getContractTypeId());
        lqw.eq(StringUtils.isNotBlank(bo.getRemarks()), ConfFulfilTemplate::getRemarks, bo.getRemarks());
        lqw.eq(StringUtils.isNotBlank(bo.getJson()), ConfFulfilTemplate::getJson, bo.getJson());
        lqw.orderByDesc(ConfFulfilTemplate::getUpdateTime);
        return lqw;
    }

    /**
     * 新增履约范例配置
     */
    @Override
    public Boolean insertByBo(ConfFulfilTemplateBo bo) {
        ConfFulfilTemplate add = BeanUtil.toBean(bo, ConfFulfilTemplate.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改履约范例配置
     */
    @Override
    public Boolean updateByBo(ConfFulfilTemplateBo bo) {
        ConfFulfilTemplate update = BeanUtil.toBean(bo, ConfFulfilTemplate.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ConfFulfilTemplate entity) {
        // TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除履约范例配置
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
