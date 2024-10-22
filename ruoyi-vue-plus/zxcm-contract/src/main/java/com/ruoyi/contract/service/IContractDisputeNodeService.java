package com.ruoyi.contract.service;

import java.util.Collection;
import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.bo.ContractDisputeNodeBo;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.vo.ContractDisputeNodeVo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;

/**
 * 纠纷节点登记Service接口
 *
 * @author xiaolei
 * @date 2022-08-19
 */
public interface IContractDisputeNodeService {

    /**
     * 查询纠纷节点登记
     */
    ContractDisputeNodeVo queryById(Long id);

    /**
     * 查询纠纷节点登记列表
     */
    TableDataInfo<ContractDisputeNodeVo> queryPageList(ContractDisputeNodeBo bo, PageQuery pageQuery);

    /**
     * 查询纠纷节点登记列表
     */
    List<ContractDisputeNodeVo> queryList(ContractDisputeNodeBo bo);

    /**
     * 修改纠纷节点登记
     */
    Boolean insertByBo(ContractDisputeNodeBo bo);

    /**
     * 修改纠纷节点登记
     */
    Boolean updateByBo(ContractDisputeNodeBo bo);

    /**
     * 校验并批量删除纠纷节点登记信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 登记合同纠纷
     * 
     * @param bo
     * @return
     */
    Boolean updateContractDispute(ContractDraftBo bo);

    /**
     * 撤销合同纠纷
     * 
     * @param id
     * @return
     */
    Boolean deleteContractDispute(String id);

    /**
     * 获取已签署（复核通过）、已生效、中止、已结束的合同，未合同纠纷显示列表
     * 
     * @return
     */
    TableDataInfo<ContractDraftVo> queryForDisputeList(ContractDraftBo bo, PageQuery pageQuery);

    /**
     * 查询合同
     */
    ContractDraftVo getContractDraft(String id);
}
