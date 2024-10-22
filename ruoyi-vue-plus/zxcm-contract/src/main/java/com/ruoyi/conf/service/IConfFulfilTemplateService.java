package com.ruoyi.conf.service;

import java.util.Collection;
import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.conf.domain.bo.ConfFulfilTemplateBo;
import com.ruoyi.conf.domain.vo.ConfFulfilTemplateVo;

/**
 * 履约范例配置Service接口
 *
 * @author fanhuibin
 * @date 2022-07-25
 */
public interface IConfFulfilTemplateService {

    /**
     * 查询履约范例配置
     */
    ConfFulfilTemplateVo queryById(Long id);

    /**
     * 查询履约范例配置列表
     */
    TableDataInfo<ConfFulfilTemplateVo> queryPageList(ConfFulfilTemplateBo bo, PageQuery pageQuery);

    /**
     * 查询履约范例配置列表
     */
    List<ConfFulfilTemplateVo> queryList(ConfFulfilTemplateBo bo);

    /**
     * 修改履约范例配置
     */
    Boolean insertByBo(ConfFulfilTemplateBo bo);

    /**
     * 修改履约范例配置
     */
    Boolean updateByBo(ConfFulfilTemplateBo bo);

    /**
     * 校验并批量删除履约范例配置信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
