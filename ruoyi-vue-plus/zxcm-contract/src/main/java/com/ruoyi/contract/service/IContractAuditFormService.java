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
import com.ruoyi.contract.domain.bo.ContractAuditFormBo;
import com.ruoyi.contract.domain.vo.ContractAuditFormVo;

/**
 * 合同审批单Service接口
 *
 * @author zhaoxinms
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
