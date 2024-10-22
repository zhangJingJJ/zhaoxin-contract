package com.ruoyi.coordinate.service;

import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.model.ContractCollaborators;
import com.ruoyi.coordinate.domain.bo.ContractCollabBo;

public interface IContractCollabService {

    /**
     * 插入协同人
     * @param bo
     * @return
     */
    boolean insertByBo(ContractCollabBo bo);

    /**
     * 更新协同人
     * @param bo
     * @return
     */
    String updateUserByBo(ContractCollabBo bo);

    /**
     * 结束合同的协同，全部结束
     * @param bo
     * @return
     */
    boolean quitByBo(ContractCollabBo bo);

    /**
     * 通过合同id查询协同人
     * @param contractId
     * @return
     */
    List<ContractCollaborators> getUsers(String contractId);

    /**
     * 退出协同
     * @param bo
     */
    void exitByBo(ContractCollabBo bo);

    /**
     * 查询协同中的数据
     * @param bo
     * @param pageQuery
     * @return
     */
    TableDataInfo<ContractDraftVo> queryCollabingList(ContractDraftBo bo, PageQuery pageQuery);
    
    /**
     * 审核通过
     * @param bo
     * @return
     */
    boolean pass(ContractCollabBo bo);

    /**
     * 推送消息提醒
     * @param bo
     * @return
     */
    void notifyCbMessage(String contractId, String userId);

    /**
     * 获取登陆人的审核状态
     * 
     * @param contractId
     * @return
     */
    boolean getCheckStatus(String contractId);
}
