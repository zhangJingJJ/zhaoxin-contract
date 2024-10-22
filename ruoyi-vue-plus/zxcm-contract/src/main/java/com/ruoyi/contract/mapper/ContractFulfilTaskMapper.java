package com.ruoyi.contract.mapper;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.annotation.DataColumn;
import com.ruoyi.common.annotation.DataPermission;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.common.enums.permissionType.DataPermissionResource;
import com.ruoyi.contract.domain.ContractFulfilTask;
import com.ruoyi.contract.domain.vo.ContractFulfilTaskVo;

/**
 * 履约任务Mapper接口
 *
 * @author fanhuibin 
 * @date 2022-08-09
 */
public interface ContractFulfilTaskMapper
    extends BaseMapperPlus<ContractFulfilTaskMapper, ContractFulfilTask, ContractFulfilTaskVo> {
 
    public Page<ContractFulfilTaskVo> getListJoinContract(Page<ContractFulfilTask> page,
        @Param(Constants.WRAPPER) QueryWrapper<ContractFulfilTask> queryWrapper);
    
    @DataPermission(value = {@DataColumn(key = "userId", value = "task.assignee_user_id")},
        resource = DataPermissionResource.planPermission)
    public Page<ContractFulfilTaskVo> getListJoinContractWithTaskPermission(Page<ContractFulfilTask> page,
        @Param(Constants.WRAPPER) QueryWrapper<ContractFulfilTask> queryWrapper);
    
    @DataPermission(value = {@DataColumn(key = "userId", value = "contract.contract_charge_id")},
        resource = DataPermissionResource.planPermission)
    public Page<ContractFulfilTaskVo> getListJoinContractWithContractPermission(Page<ContractFulfilTask> page,
        @Param(Constants.WRAPPER) QueryWrapper<ContractFulfilTask> queryWrapper);

    @Select("SELECT TASK.ID, TASK.NAME, DRAFT.CONTRACT_NAME, DRAFT.ID AS CONTRACT_ID, DRAFT.CONTRACT_CODE, DRAFT.CONTRACT_STATUS from CONTRACT_FULFIL_TASK TASK LEFT JOIN CONTRACT_DRAFT DRAFT on TASK.CONTRACT_ID = DRAFT.ID  "
        + "${ew.customSqlSegment}")
    public Page<ContractFulfilTaskVo> getPageJoinContract(Page<ContractFulfilTask> page, @Param("ew") Wrapper wrapper);
}
 