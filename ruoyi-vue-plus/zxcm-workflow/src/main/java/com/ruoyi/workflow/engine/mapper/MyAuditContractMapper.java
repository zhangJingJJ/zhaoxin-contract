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
