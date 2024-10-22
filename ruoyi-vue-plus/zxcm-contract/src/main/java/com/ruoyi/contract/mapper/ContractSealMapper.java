package com.ruoyi.contract.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.annotation.DataColumn;
import com.ruoyi.common.annotation.DataPermission;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.common.enums.permissionType.DataPermissionResource;
import com.ruoyi.contract.domain.ContractSeal;
import com.ruoyi.contract.domain.vo.ContractSealVo;

/**
 * 用印管理Mapper接口
 *
 * @author 风轻云淡
 * @date 2022-09-07
 */
public interface ContractSealMapper extends BaseMapperPlus<ContractSealMapper, ContractSeal, ContractSealVo> {

    @Select("SELECT DISTINCT a.*,contract.contract_name as contract_name,contract.contract_approve_pass_time as contract_approve_pass_time,contract.contract_code as contract_code,b.nick_name as seal_applicant_name "
        + ", contract.partner_names as partnerNames"
        + ", changeForm.CHANGE_TYPE as changeType, changeForm.CHANGE_CODE as changeCode "
        + "FROM CONTRACT_SEAL_NOTES notes LEFT JOIN "
        + "CONTRACT_SEAL a ON notes.CONTRACT_SEAL_ID = a.ID LEFT JOIN CONTRACT_DRAFT contract ON a.CONTRACT_DRAFT_ID = contract.ID "
        + "LEFT JOIN CONTRACT_CHANGE_FORM changeForm on changeForm.id = a.AUDIT_ID "
        + "LEFT JOIN SYS_USER b ON a.SEAL_APPLICANT = b.USER_ID " + "${ew.customSqlSegment}")
    @DataPermission(value = {@DataColumn(key = "userId", value = "notes.seal_stamped_id")},
        resource = DataPermissionResource.stampPermission)
    public Page<ContractSealVo> getListJoinContract(Page<ContractSeal> page,
        @Param(Constants.WRAPPER) QueryWrapper<ContractSeal> queryWrapper);

    @Select("SELECT a.*,contract.contract_name as contract_name,contract.contract_approve_pass_time as contract_approve_pass_time,contract.contract_code as contract_code,b.nick_name as seal_applicant_name "
        + "FROM CONTRACT_SEAL a LEFT JOIN CONTRACT_DRAFT contract ON a.CONTRACT_DRAFT_ID = contract.ID "
        + "LEFT JOIN SYS_USER b ON a.SEAL_APPLICANT = b.USER_ID " + "${ew.customSqlSegment}")
    public List<ContractSealVo> getListByContractId(@Param(Constants.WRAPPER) QueryWrapper<ContractSeal> queryWrapper);

    @Select("SELECT DISTINCT a.*,contract.contract_name as contract_name,changeForm.audit_time as contract_approve_pass_time,contract.contract_code as contract_code,b.nick_name as seal_applicant_name "
        + ", contract.partner_names as partnerNames"
        + ", changeForm.CHANGE_TYPE as changeType, changeForm.CHANGE_CODE as changeCode "
        + "FROM CONTRACT_SEAL_NOTES notes LEFT JOIN "
        + "CONTRACT_SEAL a ON notes.CONTRACT_SEAL_ID = a.ID LEFT JOIN CONTRACT_DRAFT contract ON a.CONTRACT_DRAFT_ID = contract.ID "
        + "LEFT JOIN CONTRACT_CHANGE_FORM changeForm on changeForm.id = a.AUDIT_ID "
        + "LEFT JOIN SYS_USER b ON a.SEAL_APPLICANT = b.USER_ID " + "${ew.customSqlSegment}")
    @DataPermission(value = {@DataColumn(key = "userId", value = "notes.seal_stamped_id")},
        resource = DataPermissionResource.stampPermission)
    public Page<ContractSealVo> getListJoinChange(Page<ContractSeal> page,
        @Param(Constants.WRAPPER) QueryWrapper<ContractSeal> queryWrapper);

    
    @Select("SELECT DISTINCT count(1) "
        + "FROM CONTRACT_SEAL_NOTES notes LEFT JOIN "
        + "CONTRACT_SEAL a ON notes.CONTRACT_SEAL_ID = a.ID LEFT JOIN CONTRACT_DRAFT contract ON a.CONTRACT_DRAFT_ID = contract.ID "
        + "LEFT JOIN CONTRACT_CHANGE_FORM changeForm on changeForm.id = a.AUDIT_ID "
        + "LEFT JOIN SYS_USER b ON a.SEAL_APPLICANT = b.USER_ID " + "${ew.customSqlSegment}")
    public int todoCount(@Param(Constants.WRAPPER) QueryWrapper<ContractSeal> queryWrapper);
}
