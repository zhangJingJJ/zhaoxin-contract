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
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.ruoyi.report.domain.vo.NameCountInfo;

public interface ReportMapper {

    @Select("<script>" + "<if test=\"@com.ruoyi.common.helper.DataBaseHelper@isMySql()\">"
        + "SELECT IFNULL(SUM(a.AMOUNT), 0) " + "</if>"
        + "<if test=\"@com.ruoyi.common.helper.DataBaseHelper@isOracle()\">" + "SELECT NVL(SUM(a.AMOUNT), 0) " + "</if>"
        + "FROM CONTRACT_DRAFT a ${ew.customSqlSegment}</script>")
    public long getContractTotalMoney(@Param("ew") Wrapper wrapper);

    @Select("SELECT count(1) FROM CONTRACT_DRAFT a ${ew.customSqlSegment}")
    public long getContractNum(@Param("ew") Wrapper wrapper);

    @Select("<script>" + "<if test=\"@com.ruoyi.common.helper.DataBaseHelper@isOracle()\">"
        + "SELECT to_char(a.effective_time,'yyyymm') as month, COUNT(1) as num FROM CONTRACT_DRAFT a ${ew.customSqlSegment} GROUP BY to_char(effective_time,'yyyymm')"
        + "</if>" + "<if test=\"@com.ruoyi.common.helper.DataBaseHelper@isMySql()\">"
        + "SELECT  MONTH(a.effective_time) AS MONTH, COUNT(1) as NUM  FROM CONTRACT_DRAFT a ${ew.customSqlSegment} GROUP BY MONTH(a.effective_time)"
        + "</if>" + "</script>")
    public List<Map<String, Object>> getNumByMonth(@Param("ew") Wrapper wrapper);

    @Select("<script>" + "<if test=\"@com.ruoyi.common.helper.DataBaseHelper@isOracle()\">"
        + "SELECT to_char(a.effective_time,'yyyymm') as month,NVL(SUM(a.AMOUNT), 0) as money FROM CONTRACT_DRAFT a ${ew.customSqlSegment} GROUP BY to_char(effective_time,'yyyymm')"
        + "</if>" + "<if test=\"@com.ruoyi.common.helper.DataBaseHelper@isMySql()\">"
        + "SELECT  MONTH(a.effective_time) AS MONTH,IFNULL(SUM(a.AMOUNT), 0) as MONEY  FROM CONTRACT_DRAFT a ${ew.customSqlSegment} GROUP BY MONTH(a.effective_time)"
        + "</if>" + "</script>")
    public List<Map<String, Object>> getMoneyByMonth(@Param("ew") Wrapper wrapper);

    @Select("<script>" + "<if test=\"@com.ruoyi.common.helper.DataBaseHelper@isOracle()\">"
        + "SELECT to_char(d.effective_time,'yyyymm') as month,NVL(SUM(t.AMOUNT), 0) as money FROM "
        + "CONTRACT_FULFIL_TASK t " + "LEFT JOIN CONTRACT_DRAFT d on d.ID = t.CONTRACT_ID "
        + "${ew.customSqlSegment} GROUP BY to_char(d.effective_time,'yyyymm')" + "</if>"
        + "<if test=\"@com.ruoyi.common.helper.DataBaseHelper@isMySql()\">"
        + "SELECT  MONTH(d.effective_time) AS MONTH,IFNULL(SUM(t.AMOUNT), 0) as MONEY FROM " + "CONTRACT_FULFIL_TASK t "
        + "LEFT JOIN CONTRACT_DRAFT d on d.ID = t.CONTRACT_ID "
        + "${ew.customSqlSegment} GROUP BY MONTH(d.effective_time)" + "</if>" + "</script>")
    public List<Map<String, Object>> getFulfilMoneyByMonth(@Param("ew") Wrapper wrapper);

    @Select("SELECT count(1) FROM contract_draft a ${ew.customSqlSegment}")
    public long getAuditContractNum(@Param("ew") Wrapper wrapper);

    @Select("select IFNULL(SUM(TIMESTAMPDIFF(MINUTE,CONTRACT_APPROVE_APPLY_TIME,CONTRACT_APPROVE_PASS_TIME)),0) "
        + "from contract_draft ${ew.customSqlSegment}")
    public long getContractAuditDuration(@Param("ew") Wrapper wrapper);

    @Select("SELECT  MONTH(a.CONTRACT_APPROVE_PASS_TIME) AS MONTH, COUNT(1) as NUM  FROM CONTRACT_DRAFT a ${ew.customSqlSegment} GROUP BY MONTH(a.CONTRACT_APPROVE_PASS_TIME)")
    public List<Map<String, Object>> getAuditPassContractNumByMonth(@Param("ew") Wrapper wrapper);

    @Select("SELECT  MONTH(a.CONTRACT_APPROVE_APPLY_TIME) AS MONTH, COUNT(1) as NUM  FROM CONTRACT_DRAFT a ${ew.customSqlSegment} GROUP BY MONTH(a.CONTRACT_APPROVE_APPLY_TIME)")
    public List<Map<String, Object>> getAuditProgressContractNumByMonth(@Param("ew") Wrapper wrapper);

    @Select("select b.name name,IFNULL(c.value,0) value from (SELECT " + "CONTRACT_APPROVE_STATUS as status, "
        + "	CASE " + "WHEN a.CONTRACT_APPROVE_STATUS = 2 THEN " + "	'审核通过' "
        + "WHEN a.CONTRACT_APPROVE_STATUS = 3 THEN " + "	'审核拒绝' " + "ELSE " + "	'' " + "END AS NAME, "
        + " count(1) AS " + "VALUE " + "FROM " + " contract_draft a  " + "${ew.customSqlSegment} " + "GROUP BY "
        + "	a.CONTRACT_APPROVE_STATUS) as c " + "right join  "
        + "(select '2' status,'审核通过' name union all select '3' status,'审核拒绝' name) as b " + "on c.status = b.status")
    public List<NameCountInfo> getContractCountByStatus(@Param("ew") QueryWrapper lqw);

}
