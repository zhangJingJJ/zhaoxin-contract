package com.ruoyi.template.service;

import java.util.Collection;
import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.template.domain.bo.TemplateScopeBo;
import com.ruoyi.template.domain.vo.TemplateScopeVo;

/**
 * 合同模板使用范围Service接口
 *
 * @author xiaolei
 * @date 2022-08-18
 */
public interface ITemplateScopeService {

    /**
     * 查询合同模板使用范围
     */
    TemplateScopeVo queryById(String id);

    /**
     * 查询合同模板使用范围列表
     */
    TableDataInfo<TemplateScopeVo> queryPageList(TemplateScopeBo bo, PageQuery pageQuery);

    /**
     * 查询合同模板使用范围列表
     */
    List<TemplateScopeVo> queryList(TemplateScopeBo bo);

    /**
     * 修改合同模板使用范围
     */
    Boolean insertByBo(TemplateScopeBo bo);

    /**
     * 删除模板使用范围
     * 
     * @param templateId 模板id
     * @return
     */
    int deleteByTemplateId(String templateId);

    /**
     * 修改合同模板使用范围
     */
    Boolean updateByBo(TemplateScopeBo bo);

    /**
     * 校验并批量删除合同模板使用范围信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
}
