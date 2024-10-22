package com.ruoyi.contract.service;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.ContractAuditForm;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.bo.ContractReviewBo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.model.ContractUseSealModel;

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
     * 根据审批id查询对应的用印列表
     * 
     * @param id
     * @return
     */
    List<ContractUseSealModel> queryUseSealByAuditId(String id);

    /**
     * 发起合同用印申请
     * 
     * @param form
     */
    void applyStamp(ContractAuditForm form, String applyUserId, String applyUserName);

    /**
     * 上传双章合同
     * 
     * @param bo
     */
    void uploadSealContract(ContractReviewBo bo);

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
     * 变更双章文件
     * @param 文件组
     * @param 合同id
     */
    void changeSealContract(String fileGroups, String contractDraftId);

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
     * 发起文件新修订版本
     * @param auditId 审核表id
     * @param fromVersion 来源版本
     * @param taskId 任务id
     * @throws IOException
     */
    void createAuditVersion(String auditId, String fromVersion, String taskId) throws IOException;

    /**
     * 获取合同合成数据
     * @param contractId 合同id
     * @return 需要合成的数据
     */
    List<Map> getContractMergeData(String contractId);

    /**
     * 存量合同作废
     * @param draft 合同id
     */
    void cancelStockContract(ContractDraftBo draft);

    /**
     * 查询我的待上传双章的合同
     */
    TableDataInfo<ContractDraftVo> queryUploadSealPageList(ContractDraftBo bo, PageQuery pageQuery);

    /**
     * 在修订环节创建一个修订版本的文件
     * @param contractId
     * @throws IOException
     */
    void createApplyUserVersion(String contractId) throws IOException;

}
