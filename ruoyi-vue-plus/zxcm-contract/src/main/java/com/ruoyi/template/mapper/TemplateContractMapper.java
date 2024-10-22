package com.ruoyi.template.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.template.domain.TemplateContract;
import com.ruoyi.template.domain.vo.TemplateContractVo;
import com.ruoyi.template.domain.vo.TemplateStatSortVo;

/**
 * 草稿箱Mapper接口
 *
 * @author xiaolei
 * @date 2022-08-14
 */
public interface TemplateContractMapper
    extends BaseMapperPlus<TemplateContractMapper, TemplateContract, TemplateContractVo> {

    List<TemplateContract> selectLinkTemplateName(@Param("parentId") String parentId);

    @Select("SELECT B.ID, B.TEMPLATE_NAME as NAME, TEMP.TOTAL AS VALUE FROM "
        + " (SELECT CONTRACT_TEMPLATE_ID, count(CONTRACT_TEMPLATE_ID) as TOTAL from contract_draft "
        + "${ew.customSqlSegment}" + " GROUP BY CONTRACT_TEMPLATE_ID order by TOTAL DESC) TEMP"
        + " LEFT JOIN TEMPLATE_CONTRACT B ON TEMP.CONTRACT_TEMPLATE_ID = b.ID where b.DEL_FLAG = '0'")
    Page<TemplateStatSortVo> pageTemplateSort(Page<TemplateContract> page,
        @Param(Constants.WRAPPER) QueryWrapper<TemplateContract> queryWrapper);
}
