package com.ruoyi.contract.service;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.ContractAuditForm;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;

/**
 * 合同审批单Service接口
 *
 * @author fanhuibin
 * @date 2022-08-29
 */
public interface IContractAuditService {

    /**
     * 审批通过
     * 
     * @return
     */
    void complete(Long contractId);

    /**
     * 审批驳回
     * 
     * @return
     */
    void reject(Long contractId);

    /**
     * 审批撤回
     * 
     * @return
     */
    void cancel(Long contractId);

    /**
     * 查询我的审批中的合同
     */
    TableDataInfo<ContractDraftVo> queryPageList(ContractDraftBo bo, PageQuery pageQuery);

    /**
     * 退回到草稿箱
     * 
     * @param valueOf
     */
    void backToDraft(Long valueOf);

    /**
     * 关闭合同
     * 
     * @param contractId
     */
    void closeContract(Long contractId);
    
    /**
     * 续约设置
     * @param contractId
     */
    void applySign(ContractDraft contractDraft);

    /**
     * 合同作废
     * 
     * @param draft
     */
    void cancelContract(ContractDraftBo draft);

    /**
     * 保存合同审批单
     * @param form
     * @return 保存结果
     */
    boolean saveForm(ContractAuditForm form);

    /**
     * 发起合同审批
     * @param contractId 合同id
     */
    void beginAudit(String contractId);

    /**
     * 存量合同作废
     * @param draft 合同id
     */
    void cancelStockContract(ContractDraftBo draft);

}
