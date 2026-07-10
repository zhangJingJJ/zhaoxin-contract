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

package com.ruoyi.contract.service;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.ContractAuditForm;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.bo.ContractSealUploadBo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;

/**
 * 合同审批单Service接口
 *
 * @author zhaoxinms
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

    /**
     * 发起用印（盖章）。
     * 兼容旧流程保留，新流程审批通过后直接上传双章合同。
     *
     * @param contractId 合同id
     */
    @Deprecated
    void applyStamp(String contractId);

    /**
     * 上传双章合同。
     * 审批通过后上传带双章的正式合同文件，自动完成用印与复核，合同直接进入“履行中”状态。
     *
     * @param bo 双章合同信息
     */
    void uploadSealContract(ContractSealUploadBo bo);

}
