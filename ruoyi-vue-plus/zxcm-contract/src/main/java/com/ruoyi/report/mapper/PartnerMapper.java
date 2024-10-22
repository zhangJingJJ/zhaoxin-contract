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
