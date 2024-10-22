package com.ruoyi.template.service;

import java.util.Collection;
import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.template.domain.bo.TemplateAttachmentBo;
import com.ruoyi.template.domain.vo.TemplateAttachmentVo;

/**
 * 模板附件Service接口
 *
 * @author xiaolei
 * @date 2022-08-18
 */
public interface ITemplateAttachmentService {

    /**
     * 查询模板附件
     */
    TemplateAttachmentVo queryById(String id);

    /**
     * 查询模板附件列表
     */
    TableDataInfo<TemplateAttachmentVo> queryPageList(TemplateAttachmentBo bo, PageQuery pageQuery);

    /**
     * 查询模板附件列表
     */
    List<TemplateAttachmentVo> queryList(TemplateAttachmentBo bo);

    /**
     * 修改模板附件
     */
    Boolean insertByBo(TemplateAttachmentBo bo);

    /**
     * 通过id删除模板附件
     */
    int deleteByTemplateId(String templateId);

    /**
     * 修改模板附件
     */
    Boolean updateByBo(TemplateAttachmentBo bo);

    /**
     * 校验并批量删除模板附件信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
}
