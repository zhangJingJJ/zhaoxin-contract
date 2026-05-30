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

package com.ruoyi.contract.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.contract.domain.ContractDraftFiles;
import com.ruoyi.contract.domain.vo.ContractDraftFilesVo;

/**
 * 合同文件Mapper接口
 *
 * @author zhaoxinms
 * @date 2022-08-17
 */
public interface ContractDraftFilesMapper
    extends BaseMapperPlus<ContractDraftFilesMapper, ContractDraftFiles, ContractDraftFilesVo> {

    /**
     * 查询双章文档
     * 
     * @param wrapper
     * @return
     */
    @Select("SELECT f.CONTRACT_DRAFT_ID, f.FILE_GROUPS_JSON "
        + "from CONTRACT_DRAFT_FILES f INNER JOIN CONTRACT_DRAFT draft on f.CONTRACT_DRAFT_ID = DRAFT.ID  " + ""
        + "${ew.customSqlSegment}")
    public List<ContractDraftFilesVo> listFiles(@Param("ew") Wrapper wrapper);

    /**
     * 查询文档
     * 
     * @param wrapper
     * @return
     */
    @Select("SELECT f.*, u.nick_name as createByName "
        + "from CONTRACT_DRAFT_FILES f LEFT JOIN SYS_USER u on f.create_by = u.user_name  " + ""
        + "${ew.customSqlSegment}")
    public List<ContractDraftFilesVo> listFilesWithUser(@Param("ew") Wrapper wrapper);

    /**
     * 查询文档
     * 
     * @param wrapper
     * @return
     */
    @Select("SELECT * " + "from CONTRACT_DRAFT_FILES   " + "" + "${ew.customSqlSegment}")
    @InterceptorIgnore(tenantLine = "true")
    public ContractDraftFilesVo findInAllTenant(@Param("ew") Wrapper wrapper);
}
