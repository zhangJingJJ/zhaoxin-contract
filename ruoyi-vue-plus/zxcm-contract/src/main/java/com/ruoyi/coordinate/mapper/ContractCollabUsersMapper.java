package com.ruoyi.coordinate.mapper;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.coordinate.domain.ContractCollabUsers;
import com.ruoyi.coordinate.domain.vo.ContractCollabUsersVo;

public interface ContractCollabUsersMapper
    extends BaseMapperPlus<ContractCollabUsersMapper, ContractCollabUsers, ContractCollabUsersVo> {

    @Select("SELECT u.CONTRACT_ID, d.CONTRACT_NAME, d.COORDINATION_STATUS, d.PARTNER_NAMES,d.CONTRACT_TYPE,d.CONTRACT_TYPE_NAME,d.CONTRACT_CODE,d.CONTRACT_STATUS, u.BY_USER_ID, u.BY_USER_NAME, d.CONTRACT_COLLABORATORS_NAME, u.CREATE_USER_ID, u.CREATE_USER_NAME,u.CREATE_TIME,u.USER_ID,u.USER_NAME,u.DEL_FLAG,u.checked from contract_collab_users u LEFT JOIN contract_draft d on d.ID = u.CONTRACT_ID "
        + "${ew.customSqlSegment}")
    Page<ContractCollabUsersVo> pageContractCollabUsers(Page<ContractCollabUsers> page,
        @Param(Constants.WRAPPER) QueryWrapper<ContractCollabUsers> queryWrapper);
    
    @Select("SELECT count(1) from contract_collab_users u LEFT JOIN contract_draft d on d.ID = u.CONTRACT_ID "
        + "${ew.customSqlSegment}")
    int countCollab(@Param(Constants.WRAPPER) QueryWrapper<ContractCollabUsers> queryWrapper);
}
