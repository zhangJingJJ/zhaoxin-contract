package com.ruoyi.contract.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.contract.domain.ContractCertificateNotes;
import com.ruoyi.contract.domain.vo.ContractCertificateNotesVo;

/**
 * 资质申请记录Mapper接口
 *
 * @author xiaolei
 * @date 2023-07-26
 */
public interface ContractCertificateNotesMapper
    extends BaseMapperPlus<ContractCertificateNotesMapper, ContractCertificateNotes, ContractCertificateNotesVo> {

    @Select("select a.*,d.CHANGE_TYPE as changeType,d.id as changeId,contract.contract_type_name as contractTypeName,contract.partners as partners,contract.id as contractDraftId,contract.CONTRACT_NAME as contract_name,contract.CONTRACT_CODE as contract_code,b.NICK_NAME as applicant_name, e.SIGNING_SUBJECT_NAME as signingSubjectName "
        + ", contract.partner_names as partnerNames "
        + "from CONTRACT_CERTIFICATE_NOTES a left join CONTRACT_DRAFT contract on a.CONTRACT_DRAFT_ID = contract.ID "
        + "LEFT JOIN SYS_USER b ON a.CERTIFICATE_APPLICANT_ID = b.USER_ID "
        + "LEFT JOIN CONF_SIGNING_SUBJECT e ON a.SIGNING_SUBJECT_ID = e.ID "
        + "LEFT JOIN CONTRACT_CERTIFICATE c on a.CONTRACT_CERTIFICATE_ID = c.id "
        + "LEFT JOIN CONTRACT_CHANGE_FORM d on c.AUDIT_ID = d.id " + "${ew.customSqlSegment}")
    Page<ContractCertificateNotesVo> getListJoinContract(Page<ContractCertificateNotes> build,
        @Param(Constants.WRAPPER) QueryWrapper<ContractCertificateNotes> lqw);

    @Select("select a.*,contract.CONTRACT_NAME as contract_name,contract.CONTRACT_CODE as contract_code,b.NICK_NAME as applicant_name, e.SIGNING_SUBJECT_NAME as signingSubjectName "
        + "from CONTRACT_CERTIFICATE_NOTES a left join CONTRACT_DRAFT contract on a.CONTRACT_DRAFT_ID = contract.ID "
        + "LEFT JOIN CONF_SIGNING_SUBJECT e ON a.SIGNING_SUBJECT_ID = e.ID "
        + "LEFT JOIN SYS_USER b ON a.CERTIFICATE_APPLICANT_ID = b.USER_ID " + "${ew.customSqlSegment}")
    List<ContractCertificateNotesVo>
        getCertificateNotesListJoinContract(@Param(Constants.WRAPPER) QueryWrapper<ContractCertificateNotes> lqw);

    @Select("select a.*,d.CHANGE_TYPE as changeType,d.id as changeId,contract.contract_type_name as contractTypeName,contract.partners as partners,contract.id as contractDraftId,contract.CONTRACT_NAME as contract_name,contract.CONTRACT_CODE as contract_code,b.NICK_NAME as applicant_name "
        + ", contract.partner_names as partnerNames "
        + "from CONTRACT_CERTIFICATE_NOTES a left join CONTRACT_DRAFT contract on a.CONTRACT_DRAFT_ID = contract.ID "
        + "LEFT JOIN SYS_USER b ON a.CERTIFICATE_APPLICANT_ID = b.USER_ID "
        + "LEFT JOIN CONTRACT_CERTIFICATE c on a.CONTRACT_CERTIFICATE_ID = c.id "
        + "LEFT JOIN CONTRACT_CHANGE_FORM d on c.AUDIT_ID = d.id " + "${ew.customSqlSegment}")
    List<ContractCertificateNotesVo>
        getListJoinContractForExport(@Param(Constants.WRAPPER) QueryWrapper<ContractCertificateNotes> lqw);

}
