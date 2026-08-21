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

package com.ruoyi.report.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.ruoyi.report.domain.vo.ContractParnterStatVo;

public interface PartnerMapper {

    @Select("select tmp.PARTNER_NAMES, tmp.TYPE, SUM(tmp.AMOUNT) AS TOTAL, SUM(tmp.PAYMENT_MONEY) as REAL_TOTAL from (SELECT t.AMOUNT, t.PAYMENT_MONEY, t.PAYMENT_TIME, t.TYPE, d.PARTNER_NAMES from contract_fulfil_task t LEFT JOIN contract_draft d "
        + "on t.CONTRACT_ID = d.ID ${ew.customSqlSegment}) tmp GROUP BY tmp.PARTNER_NAMES, tmp.TYPE")
    List<ContractParnterStatVo> listContractByParnter(@Param("ew") Wrapper wrapper);
}
