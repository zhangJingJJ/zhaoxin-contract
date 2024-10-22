package com.ruoyi.contract.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.contract.domain.ContractFulfilTaskMessage;
import com.ruoyi.contract.domain.vo.ContractFulfilTaskMessageVo;

/**
 * 履约任务消息Mapper接口
 *
 * @author fanhuibin
 * @date 2022-08-18
 */
public interface ContractFulfilTaskMessageMapper
    extends BaseMapperPlus<ContractFulfilTaskMessageMapper, ContractFulfilTaskMessage, ContractFulfilTaskMessageVo> {

    /**
     * 根据合同ID查询履约中的 文件
     * 
     * @param wrapper
     * @return
     */
    @Select("SELECT MESSAGE.ID,MESSAGE.FILE_ID,MESSAGE.FILE_NAME,MESSAGE.FILE_TYPE,task.CONTRACT_ID, message.CREATE_BY from CONTRACT_FULFIL_TASK_MESSAGE message LEFT JOIN CONTRACT_FULFIL_TASK task on MESSAGE.TASK_ID = TASK.ID "
        + "${ew.customSqlSegment}")
    public List<ContractFulfilTaskMessageVo> listByContract(@Param("ew") Wrapper wrapper);
}
