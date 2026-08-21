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

import java.util.Collection;
import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.bo.ContractPointLogBo;
import com.ruoyi.contract.domain.vo.ContractPointLogVo;

/**
 * 合同节点日志Service接口
 *
 * @author zhaoxinms
 * @date 2023-10-10
 */
public interface IContractPointLogService {

    /**
     * 查询合同节点日志
     */
    ContractPointLogVo queryById(Long id);

    /**
     * 查询合同节点日志列表
     */
    TableDataInfo<ContractPointLogVo> queryPageList(ContractPointLogBo bo, PageQuery pageQuery);

    /**
     * 查询合同节点日志列表
     */
    List<ContractPointLogVo> queryList(ContractPointLogBo bo);

    /**
     * 修改合同节点日志
     */
    Boolean insertByBo(ContractPointLogBo bo);

    /**
     * 修改合同节点日志
     */
    Boolean updateByBo(ContractPointLogBo bo);

    /**
     * 校验并批量删除合同节点日志信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 根据合同id获取合同关键节点信息
     * 
     * @param bo
     * @return
     */
    List<ContractPointLogVo> queryListByContractId(ContractPointLogBo bo);
}
