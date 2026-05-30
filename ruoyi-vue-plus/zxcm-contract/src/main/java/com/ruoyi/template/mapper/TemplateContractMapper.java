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
 * @author zhaoxinms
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
