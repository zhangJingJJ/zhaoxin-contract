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

package com.ruoyi.workflow.engine.mapper;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.contract.domain.vo.ContractDraftVo;

@Repository
public interface MyAuditContractMapper {

    /**
     * 查询我审核的合同
     * 
     * @param page
     * @param wrapper
     * @return
     */
    @Select("SELECT a.* "
        + " from CONTRACT_DRAFT a inner join  CONTRACT_AUDIT_FORM b on a.audit_id = b.id "
        + " inner join  ( SELECT DISTINCT PROC_INST_ID_ FROM ACT_HI_TASKINST WHERE ASSIGNEE_ = #{username} )"
        + " c on c.PROC_INST_ID_ = b.instance_id"
        + " ${ew.customSqlSegment}")
    public Page<ContractDraftVo> pageMyAuditContract(Page<ContractDraftVo> page, @Param("ew") Wrapper wrapper, @Param("username") String username);
}
