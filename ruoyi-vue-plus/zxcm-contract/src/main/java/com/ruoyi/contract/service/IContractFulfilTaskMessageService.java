package com.ruoyi.contract.service;

import java.util.Collection;
import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.bo.ContractFulfilTaskMessageBo;
import com.ruoyi.contract.domain.vo.ContractFulfilTaskMessageVo;

/**
 * 履约任务消息Service接口
 *
 * @author fanhuibin
 * @date 2022-08-18
 */
public interface IContractFulfilTaskMessageService {

    /**
     * 查询履约任务消息
     */
    ContractFulfilTaskMessageVo queryById(Long id);

    /**
     * 查询履约任务消息列表
     */
    TableDataInfo<ContractFulfilTaskMessageVo> queryPageList(ContractFulfilTaskMessageBo bo, PageQuery pageQuery);

    /**
     * 查询履约任务消息列表
     */
    List<ContractFulfilTaskMessageVo> queryList(ContractFulfilTaskMessageBo bo);

    /**
     * 查询是否上传了附件
     */
    boolean hasAttachment(Long taskId);

    /**
     * 修改履约任务消息
     */
    Boolean insertByBo(ContractFulfilTaskMessageBo bo);

    /**
     * 修改履约任务消息
     */
    Boolean updateByBo(ContractFulfilTaskMessageBo bo);

    /**
     * 校验并批量删除履约任务消息信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
