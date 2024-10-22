package com.ruoyi.report.service;

import java.util.List;

import com.alibaba.fastjson.JSONObject;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.form.domain.vo.FormVo;
import com.ruoyi.report.domain.bo.StatContractParnerBo;
import com.ruoyi.report.domain.vo.ContractBotStatVo;
import com.ruoyi.report.domain.vo.ContractMidStatVo;
import com.ruoyi.report.domain.vo.ContractTopStatVo;
import com.ruoyi.report.domain.vo.StatContractDraftVo;
import com.ruoyi.report.domain.vo.StatContractPartnerVo;

public interface IContractStatService {
    /**
     * 统计一段时间内的收支合同数量，是否履约
     * 
     * @param dates
     * @return
     */
    void getContractInoutStat(ContractTopStatVo vo, List<Long> dates, boolean isLx);

    /**
     * 统计一段时间内的预期收支合同金额
     * 
     * @param dates
     * @return
     */
    void getPreContractInoutCash(ContractTopStatVo vo, List<Long> dates);

    /**
     * 统计一段时间内的实际收支合同金额
     * 
     * @param vo
     * @param dates
     */
    void getRealContractInoutCash(ContractTopStatVo vo, List<Long> dates);

    /**
     * 根据分类统计一段时间内的合同数量
     * 
     * @param midStatVo
     * @param forms
     * @param dates
     */
    void getContractCountByType(ContractMidStatVo midStatVo, List<FormVo> forms, List<Long> dates, ContractDraftBo bo);

    void getContractCountByType(ContractMidStatVo midStatVo, List<FormVo> forms, List<Long> dates, ContractDraftBo bo,
        Integer dateRoleType);

    void getContractCountByTypeForFw(ContractMidStatVo midStatVo, List<FormVo> forms, List<Long> dates,
        ContractDraftBo bo, Integer dateRoleType);

    /**
     * 根据分类统计一段时间内的合同金额，应收
     * 
     * @param midStatVo
     * @param forms
     * @param dates
     */
    void getContractAmountByType(ContractMidStatVo midStatVo, List<FormVo> forms, List<Long> dates, ContractDraftBo bo);

    void getContractAmountByType(ContractMidStatVo midStatVo, List<FormVo> forms, List<Long> dates, ContractDraftBo bo,
        Integer dateRoleType);

    void getContractAmountByTypeV2(ContractMidStatVo midStatVo, List<FormVo> forms, List<Long> dates,
        ContractDraftBo bo, Integer dateRoleType);

    void getContractAmountByTypeV2ForFW(ContractMidStatVo midStatVo, List<FormVo> forms, List<Long> dates,
        ContractDraftBo bo, Integer dateRoleType);

    void getContractAmountByTypeForOutV2(ContractMidStatVo midStatVo, List<FormVo> forms, List<Long> dates,
        ContractDraftBo bo, Integer dateRoleType);

    void getContractAmountByTypeForOutV2ForFw(ContractMidStatVo midStatVo, List<FormVo> forms, List<Long> dates,
        ContractDraftBo bo, Integer dateRoleType);

    /**
     *
     * 根据分类统计一段时间内的合同金额，已收或者已付
     * 
     * @param midStatVo
     * @param forms
     * @param dates
     */
    void getRealContractAmountByType(ContractMidStatVo midStatVo, List<FormVo> forms, List<Long> dates,
        ContractDraftBo bo);

    void getRealContractAmountByType(ContractMidStatVo midStatVo, List<FormVo> forms, List<Long> dates,
        ContractDraftBo bo, Integer dateRoleType);

    void getContractCountByMonth(ContractBotStatVo botStatVo, List<String> months, List<Long> dates);

    void getContractYsAmountByMonth(ContractBotStatVo botStatVo, List<String> months, List<Long> dates);

    void getContractRealInAmountByMonth(ContractBotStatVo botStatVo, List<String> months, List<Long> dates);

    void getContractRealOutAmountByMonth(ContractBotStatVo botStatVo, List<String> months, List<Long> dates);

    /**
     * 合同总额，从合同表中统计
     * 
     * @param botStatVo
     * @param months
     * @param dates
     */
    void getContractAmountByMonth(ContractBotStatVo botStatVo, List<String> months, List<Long> dates);

    /**
     * 履约中几种合同状态统计
     * 
     * @param botStatVo
     * @param dates
     */
    void getContractCountByStatus(ContractMidStatVo botStatVo, List<Long> dates);

    void getContractCountByAllStatus(ContractMidStatVo botStatVo, List<Long> dates, Integer dataRoleType);

    void getContractCountByAllStatusForFw(ContractMidStatVo botStatVo, List<Long> dates, Integer dataRoleType);

    void getContractCountByDepart(ContractMidStatVo botStatVo, List<Long> dates, Integer dateRoleType);

    void getContractCountByDepartForFw(ContractMidStatVo botStatVo, List<Long> dates, Integer dateRoleType);

    /**
     * 查询合同列表-收入及支出
     * 
     * @param bo
     * @param pageQuery
     * @return
     */
    TableDataInfo<StatContractDraftVo> pageContractDraft(ContractDraftBo bo, PageQuery pageQuery);

    /**
     * 相对供应商
     * 
     * @param vo
     * @param bo
     */
    void listContractByParnter(StatContractPartnerVo vo, StatContractParnerBo bo);

    /**
     * 获得合同签定统计
     * 
     * @return
     */
    JSONObject getStat1();

    JSONObject getStat2(Integer type, List<Long> dates);

    JSONObject getStat3(Integer type, List<Long> dates);

}
