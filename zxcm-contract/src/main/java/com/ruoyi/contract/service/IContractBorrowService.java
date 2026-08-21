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
import com.ruoyi.contract.domain.bo.ContractBorrowBo;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.vo.ContractBorrowVo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;

/**
 * 合同借阅记录Service接口
 *
 * @author zhaoxinms
 * @date 2022-08-21
 */
public interface IContractBorrowService {

    /**
     * 查询合同借阅记录
     */
    ContractBorrowVo queryById(Long id);

    /**
     * 查询合同借阅记录列表
     */
    TableDataInfo<ContractBorrowVo> queryPageList(ContractBorrowBo bo, PageQuery pageQuery);

    /**
     * 查询合同借阅记录列表
     */
    List<ContractBorrowVo> queryList(ContractBorrowBo bo);

    /**
     * 修改合同借阅记录
     */
    Boolean insertByBo(ContractBorrowBo bo);

    /**
     * 修改合同借阅记录
     */
    Boolean updateByBo(ContractBorrowBo bo);

    /**
     * 校验并批量删除合同借阅记录信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 分页查询-借阅信息
     * 
     * @param bo
     * @param pageQuery
     * @return
     */
    TableDataInfo<ContractBorrowVo> pageBorrow(ContractBorrowBo bo, PageQuery pageQuery);
    
    /**
     * 查询借阅历史
     * @param bo
     * @return
     */
    List<ContractBorrowVo> queryExportList(ContractBorrowBo bo);

    /**
     * 提前归还合同
     * 
     * @param id
     * @return
     */
    Boolean preBack(Long id);

    /**
     * 审批申请
     * 
     * @param bo
     * @return
     */
    Boolean check(ContractBorrowBo bo);

    /**
     * 增加已经借阅的考虑
     * 
     * @param info
     */
    void handleBorrowed(TableDataInfo<ContractDraftVo> info);

    /**
     * 系统自动归还借阅的合同
     */
    void returnContract();

    /**
     * 借阅合同列表
     * 
     * @param pageQuery
     * @return
     */
    TableDataInfo<ContractDraftVo> pageContractWidthArchives(ContractDraftBo bo, PageQuery pageQuery);

    Boolean batchBack(Long[] ids);

}
