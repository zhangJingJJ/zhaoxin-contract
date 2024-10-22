package com.ruoyi.contract.mapper;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.contract.domain.ContractReview;
import com.ruoyi.contract.domain.vo.ContractReviewVo;

/**
 * 合同复核Mapper接口
 *
 * @author xiaolei
 * @date 2022-10-05
 */
public interface ContractReviewMapper extends BaseMapperPlus<ContractReviewMapper, ContractReview, ContractReviewVo> {

    @Select("SELECT a.*,e.PROJECT_NAME as projectName,d.nick_name as contractChargeName,c.PARTNER_NAMES as partnerNames,contract.CONTRACT_NAME as contract_name,contract.CONTRACT_CODE as contract_code,b.nick_name as review_applicant_name,files.FILE_GROUPS_JSON as fileJson,contract.end_time_type as endTimeType, "
        + "form.CHANGE_CODE changeCode, form.CHANGE_TYPE changeType " + "FROM CONTRACT_REVIEW A "
        + "LEFT JOIN CONTRACT_DRAFT contract ON A .CONTRACT_DRAFT_ID = contract.id "
        + "LEFT JOIN CONTRACT_DRAFT_FILES files ON files.id = A.FILE_GROUPS_ID "
        + "LEFT JOIN SYS_USER b ON A .REVIEW_APPLICANT = b.USER_ID "
        + "LEFT JOIN CONTRACT_AUDIT_FORM c ON contract.AUDIT_ID = c.id "
        + "LEFT JOIN CONTRACT_CHANGE_FORM form on form.ID = A.AUDIT_ID "
        + "LEFT JOIN SYS_USER d ON A.CONTRACT_CHARGE_ID = d.USER_ID "
        + "LEFT JOIN CONF_PROJECT e ON c.PROJECT_ID = e.id " + "${ew.customSqlSegment}")
    Page<ContractReviewVo> getListJoinContract(Page<ContractReview> build,
        @Param(Constants.WRAPPER) QueryWrapper<ContractReview> lqw);
    
    @Select("SELECT a.*,d.nick_name as contractChargeName,c.CHANGE_TYPE as changeType,c.id as changeId,contract.contract_type_name as contractTypeName,contract.partners as partners,contract.id as contractDraftId,contract.CONTRACT_NAME as contract_name,contract.CONTRACT_CODE as contract_code,b.nick_name as review_applicant_name "
        + "FROM CONTRACT_REVIEW A " + "LEFT JOIN CONTRACT_DRAFT contract ON A .CONTRACT_DRAFT_ID = contract.id "
        + "LEFT JOIN SYS_USER b ON A .REVIEW_APPLICANT = b.USER_ID "
        
        + "LEFT JOIN CONTRACT_CHANGE_FORM c on a.AUDIT_ID = c.id "
        + "LEFT JOIN SYS_USER d ON A .CONTRACT_CHARGE_ID = d.USER_ID " + "${ew.customSqlSegment}")
    Page<ContractReviewVo> getIParticipateInReviewList(Page<ContractReview> build,
        @Param(Constants.WRAPPER) QueryWrapper<ContractReview> lqw);

}
