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

package com.ruoyi.contract.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.contract.domain.ContractBorrow;
import com.ruoyi.contract.domain.vo.ContractBorrowVo;

/**
 * 合同借阅记录Mapper接口
 *
 * @author zhaoxinms
 * @date 2022-08-21
 */
public interface ContractBorrowMapper extends BaseMapperPlus<ContractBorrowMapper, ContractBorrow, ContractBorrowVo> {

    /**
     * 根据档案查询数据
     * 
     * @param page
     * @param wrapper
     * @return
     */
    @Select("SELECT CONTRACT.ID as CONTRACT_DRAFT_ID, CONTRACT.CONTRACT_CODE, CONTRACT.CONTRACT_NAME, CONTRACT_ARCHIVES_ID, BORROW.ID, BORROW.BACK_PRE_TIME,BORROW.BORROW_TIME,BORROW.BORROW_USER_ID, BORROW.BORROW_USER_NAME, BORROW.STATUS, BORROW.REFUSE_REASON, BORROW.BORROW_TYPE, BORROW.BACK_TIME from CONTRACT_BORROW borrow INNER JOIN CONTRACT_DRAFT contract on BORROW.CONTRACT_DRAFT_ID = CONTRACT.id "
        + "${ew.customSqlSegment}")
    public Page<ContractBorrowVo> pageBorrow(Page<ContractBorrowVo> page, @Param("ew") Wrapper wrapper);
    /**
     * 借阅历史
     * @param wrapper
     * @return
     */
    @Select("SELECT CONTRACT.ID as CONTRACT_DRAFT_ID, CONTRACT.CONTRACT_CODE, CONTRACT.CONTRACT_NAME, CONTRACT_ARCHIVES_ID, BORROW.ID, BORROW.BACK_PRE_TIME,BORROW.BORROW_TIME,BORROW.BORROW_USER_ID, BORROW.BORROW_USER_NAME, BORROW.STATUS, BORROW.REFUSE_REASON, BORROW.BORROW_TYPE, BORROW.BACK_TIME from CONTRACT_BORROW borrow INNER JOIN CONTRACT_DRAFT contract on BORROW.CONTRACT_DRAFT_ID = CONTRACT.id "
            + "${ew.customSqlSegment}")
	public List<ContractBorrowVo> queryExportList(@Param("ew") Wrapper wrapper);

}
