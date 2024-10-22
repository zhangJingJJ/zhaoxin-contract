package com.ruoyi.template.service;

import java.util.Collection;
import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.template.domain.bo.TemplateClauseBo;
import com.ruoyi.template.domain.vo.TemplateClauseContractVo;
import com.ruoyi.template.domain.vo.TemplateClauseVo;

/**
 * 模板条款库Service接口
 *
 * @author xiaolei
 * @date 2022-08-08
 */
public interface ITemplateClauseService {

    /**
     * 查询模板条款库详情
     */
    TemplateClauseVo queryById(String id);

    /**
     * 查询模板条款库列表
     */
    TableDataInfo<TemplateClauseVo> queryPageList(TemplateClauseBo bo, PageQuery pageQuery);

    /**
     * 查询模板条款库列表
     */
    List<TemplateClauseVo> queryList(TemplateClauseBo bo);

    /**
     * 查询模板条款库列表
     */
    List<TemplateClauseContractVo> queryListForContract(TemplateClauseBo bo);

    /**
     * 查询模板条款库列表
     */
    List<TemplateClauseContractVo> queryListForContract(List<String> clauseCodes);

    /**
     * 查询模板条款库列表
     */
    List<TemplateClauseVo> queryList(List<String> clauseCodes);

    /**
     * 修改模板条款库
     */
    Boolean insertByBo(TemplateClauseBo bo);

    /**
     * 修改模板条款库
     */
    Boolean updateByBo(TemplateClauseBo bo);

    /**
     * 校验并批量删除模板条款库信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
}
