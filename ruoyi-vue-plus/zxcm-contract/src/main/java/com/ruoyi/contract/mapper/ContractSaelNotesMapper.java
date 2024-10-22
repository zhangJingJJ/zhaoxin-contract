package com.ruoyi.contract.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.contract.domain.ContractSaelNotes;
import com.ruoyi.contract.domain.vo.ContractSaelNotesVo;
import com.ruoyi.contract.model.ContractUseSealNotesModel;

/**
 * 合同用印记录Mapper接口
 *
 * @author 风轻云淡
 * @date 2022-09-07
 */
public interface ContractSaelNotesMapper
    extends BaseMapperPlus<ContractSaelNotesMapper, ContractSaelNotes, ContractSaelNotesVo> {

    @Select("select a.*,d.CHANGE_TYPE as changeType,d.id as changeId,contract.contract_type_name as contractTypeName,contract.partners as partners,contract.id as contractDraftId,contract.CONTRACT_NAME as contract_name,contract.CONTRACT_CODE as contract_code,b.NICK_NAME as applicant_name,e.seal_type as sealTypeName,f.NICK_NAME as sealStampedName "
        + ", contract.partner_names as partnerNames "
        + "from CONTRACT_SEAL_NOTES a left join CONTRACT_DRAFT contract on a.CONTRACT_DRAFT_ID = contract.ID "
        + "LEFT JOIN SYS_USER b ON a.SEAL_APPLICANT_ID = b.USER_ID "
        + "LEFT JOIN CONTRACT_SEAL c on a.CONTRACT_SEAL_ID = c.id " + "LEFT JOIN CONF_SEAL e on a.CONF_SEAL_ID = e.id "
        + "LEFT JOIN SYS_USER f ON a.SEAL_STAMPED_ID = f.USER_ID "
        + "LEFT JOIN CONTRACT_CHANGE_FORM d on c.AUDIT_ID = d.id " + "${ew.customSqlSegment}")
    Page<ContractSaelNotesVo> getListJoinContract(Page<ContractSaelNotes> build,
        @Param(Constants.WRAPPER) QueryWrapper<ContractSaelNotes> lqw);

    @Select("select a.*,contract.CONTRACT_NAME as contract_name,contract.CONTRACT_CODE as contract_code,b.NICK_NAME as applicant_name,"
        + "c.stamped_by_name as stamped_by_name,c.custody_department_name as custody_department_name ,c.seal_status as seal_status,c.seal_type as seal_type,c.seal_name as seal_name,d.NICK_NAME as sealStampedName  "
        + "from CONTRACT_SEAL_NOTES a left join CONTRACT_DRAFT contract on a.CONTRACT_DRAFT_ID = contract.ID "
        + "LEFT JOIN SYS_USER b ON a.SEAL_APPLICANT_ID = b.USER_ID "
        + "LEFT JOIN SYS_USER d ON a.SEAL_STAMPED_ID = d.USER_ID " + "LEFT JOIN CONF_SEAL c on a.conf_seal_id = c.id "
        + "${ew.customSqlSegment}")
    List<ContractUseSealNotesModel>
        getSealNotesListJoinContract(@Param(Constants.WRAPPER) QueryWrapper<ContractSaelNotes> lqw);

    @Select("select distinct a.seal_sign_status , a.apply_type, a.SEAL_USE_TIME, a.create_time ,d.CHANGE_TYPE as changeType,d.id as changeId,contract.contract_type_name as contractTypeName,contract.partners as partners,contract.id as contractDraftId,contract.CONTRACT_NAME as contract_name,contract.CONTRACT_CODE as contract_code,b.NICK_NAME as applicant_name "
        + ",contract.PARTNER_NAMES as partnerNames, contract.SUBJECT_NAMES as subjectNames "
        + "from CONTRACT_SEAL_NOTES a left join CONTRACT_DRAFT contract on a.CONTRACT_DRAFT_ID = contract.ID "
        + "LEFT JOIN SYS_USER b ON a.SEAL_APPLICANT_ID = b.USER_ID "
        + "LEFT JOIN CONTRACT_SEAL c on a.CONTRACT_SEAL_ID = c.id "
        + "LEFT JOIN CONTRACT_CHANGE_FORM d on c.AUDIT_ID = d.id " + "${ew.customSqlSegment}")
    Page<ContractSaelNotesVo> getIParticipateInSealList(Page<ContractSaelNotes> build,
        @Param(Constants.WRAPPER) QueryWrapper<ContractSaelNotes> lqw);

    @Select("select a.*,d.CHANGE_TYPE as changeType,d.id as changeId,contract.contract_type_name as contractTypeName,contract.partners as partners,contract.id as contractDraftId,contract.CONTRACT_NAME as contract_name,contract.CONTRACT_CODE as contract_code,b.NICK_NAME as applicant_name,e.seal_type as sealTypeName,f.NICK_NAME as sealStampedName  "
        + ", contract.partner_names as partnerNames "
        + "from CONTRACT_SEAL_NOTES a left join CONTRACT_DRAFT contract on a.CONTRACT_DRAFT_ID = contract.ID "
        + "LEFT JOIN SYS_USER b ON a.SEAL_APPLICANT_ID = b.USER_ID "
        + "LEFT JOIN CONTRACT_SEAL c on a.CONTRACT_SEAL_ID = c.id " + "LEFT JOIN CONF_SEAL e on a.CONF_SEAL_ID = e.id "
        + "LEFT JOIN SYS_USER f ON a.SEAL_STAMPED_ID = f.USER_ID "
        + "LEFT JOIN CONTRACT_CHANGE_FORM d on c.AUDIT_ID = d.id " + "${ew.customSqlSegment}")
    List<ContractSaelNotesVo>
        getListJoinContractForExport(@Param(Constants.WRAPPER) QueryWrapper<ContractSaelNotes> lqw);

}
