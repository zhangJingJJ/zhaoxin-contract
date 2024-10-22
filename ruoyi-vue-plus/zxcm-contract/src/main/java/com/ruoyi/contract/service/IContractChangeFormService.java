package com.ruoyi.contract.service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.ContractChangeForm;
import com.ruoyi.contract.domain.ContractReview;
import com.ruoyi.contract.domain.bo.ContractChangeFormBo;
import com.ruoyi.contract.domain.vo.ContractChangeFormVo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.model.ContractUseSealModel;
import com.ruoyi.form.domain.Form;
import com.ruoyi.form.domain.vo.FormVo;

/**
 * 合同审批单Service接口
 *
 * @author xiaolei
 * @date 2022-09-16
 */
public interface IContractChangeFormService {

    /**
     * 查询合同审批单
     */
    ContractChangeFormVo queryById(Long id);

    /**
     * 查询合同审批单列表
     */
    TableDataInfo<ContractChangeFormVo> queryPageList(ContractChangeFormBo bo, PageQuery pageQuery);

    /**
     * 查询合同审批单列表
     */
    List<ContractChangeFormVo> queryList(ContractChangeFormBo bo);

    /**
     * 修改合同审批单
     */
    Boolean insertByBo(ContractChangeFormBo bo);

    /**
     * 修改合同审批单
     */
    Boolean updateByBo(ContractChangeFormBo bo);

    /**
     * 校验并批量删除合同审批单信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 查询合同明细
     */
    ContractDraftVo queryContractById(String id);

    /**
     * 变更审核成功
     * @param changeId 变更id
     */
    void auditSuccess(Long changeId);

    /**
     * 变更审核失败
     * @param changeId 变更单id
     */
    void auditFail(Long changeId);

    /**
     * 变更单撤销
     * @param changeId 变更单id
     */
    void auditCancel(Long changeId);

    /**
     * 合同变更成功 1.无需盖章的审批成功后 2.需要盖章的复核通过后
     * 
     * @param form
     */
    void contractChangeSuccess(ContractChangeForm form, ContractReview review);

    /**
     * 合同变更失败的方法 1.审批失败 2.盖章失败
     * 
     * @param form
     */
    void contractChangeFail(ContractChangeForm form);

    /**
     * 根据变更审批id查询对应的用印列表
     * 
     * @param id
     * @return
     */
    List<ContractUseSealModel> queryUseSealByAuditId(String id);

    /**
     * 发起用印申请
     * @param form 审核单信息
     * @param applyUserId 发起人id
     * @param applyUserName 发起人名
     */
    void applyStamp(ContractChangeForm form, String applyUserId, String applyUserName);

    /**
     * 查询合同审批单
     */
    Map<String, Object> queryByInstanceId(Long instanceId);

    /**
     * 撤销审批
     * 
     * @param changeId
     */
    void cancel(Long changeId);

    /**
     * 变更单作废
     * @param form
     */
    void contractChangeCancel(ContractChangeForm form);

    /**
     * 移动端查看变更单
     * 
     * @param changeId
     * @return
     */
    Map<String, Object> getMobileDetail(Long changeId);

    /**
     * 查询合同变更审批单列表
     */
    List<ContractChangeFormVo> queryListInAllTenant(ContractChangeFormBo bo);

    /**
     * 封装动态表单
     * @param form
     * @return
     */
    FormVo getFormDetail(Form form);
}
