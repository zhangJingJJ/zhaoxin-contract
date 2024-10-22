package com.ruoyi.contract.service;

import java.util.Collection;
import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.bo.ContractAuditFormBo;
import com.ruoyi.contract.domain.vo.ContractAuditFormVo;

/**
 * 合同审批单Service接口
 *
 * @author fanhuibin
 * @date 2022-08-29
 */
public interface IContractAuditFormService {

    /**
     * 查询合同审批单
     */
    ContractAuditFormVo queryById(Long id);

    /**
     * 查询合同审批单列表
     */
    TableDataInfo<ContractAuditFormVo> queryPageList(ContractAuditFormBo bo, PageQuery pageQuery);

    /**
     * 查询合同审批单列表
     */
    List<ContractAuditFormVo> queryList(ContractAuditFormBo bo);

    /**
     * 修改合同审批单
     */
    Boolean updateByBo(ContractAuditFormBo bo);

    /**
     * 校验并批量删除合同审批单信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

}
