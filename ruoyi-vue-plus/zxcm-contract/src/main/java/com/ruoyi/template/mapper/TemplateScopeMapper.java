package com.ruoyi.template.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.template.domain.TemplateScope;
import com.ruoyi.template.domain.vo.TemplateScopeVo;

/**
 * 合同模板使用范围Mapper接口
 *
 * @author xiaolei
 * @date 2022-08-18
 */
public interface TemplateScopeMapper extends BaseMapperPlus<TemplateScopeMapper, TemplateScope, TemplateScopeVo> {
    List<TemplateScope> selectScopeList(@Param("templateId") String templateId);

}
