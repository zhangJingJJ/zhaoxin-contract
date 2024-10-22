package com.ruoyi.template.service;

import java.util.Collection;
import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.template.domain.bo.TemplateLinkRelationBo;
import com.ruoyi.template.domain.vo.TemplateLinkRelationVo;

/**
 * 模板关联Service接口
 *
 * @author xiaolei
 * @date 2022-08-18
 */
public interface ITemplateLinkRelationService {

    /**
     * 查询模板关联
     */
    TemplateLinkRelationVo queryById(String id);

    /**
     * 查询模板关联列表
     */
    TableDataInfo<TemplateLinkRelationVo> queryPageList(TemplateLinkRelationBo bo, PageQuery pageQuery);

    /**
     * 查询模板关联列表
     */
    List<TemplateLinkRelationVo> queryList(TemplateLinkRelationBo bo);

    /**
     * 修改模板关联
     */
    Boolean insertByBo(TemplateLinkRelationBo bo);

    /**
     * 通过id删除关联模板
     */
    int deleteByTemplateId(String templateId);

    /**
     * 修改模板关联
     */
    Boolean updateByBo(TemplateLinkRelationBo bo);

    /**
     * 校验并批量删除模板关联信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
}
