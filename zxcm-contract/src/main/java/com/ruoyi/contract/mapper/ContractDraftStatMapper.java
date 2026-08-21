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

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.ruoyi.common.annotation.DataColumn;
import com.ruoyi.common.annotation.DataPermission;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.common.enums.permissionType.DataPermissionResource;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.report.domain.vo.ContractInoutMonthAmountVo;
import com.ruoyi.report.domain.vo.ContractInoutMonthVo;
import com.ruoyi.report.domain.vo.ContractInoutTypeCashVo;
import com.ruoyi.report.domain.vo.ContractInoutTypeVo;
import com.ruoyi.report.domain.vo.ContractParnterStatVo;
import com.ruoyi.report.domain.vo.ContractYsAmoutTypeVo;
import com.ruoyi.report.domain.vo.NameAndTypeCountInfo;
import com.ruoyi.report.domain.vo.NameCountInfo;
import com.ruoyi.report.domain.vo.NameMonthInfo;
import com.ruoyi.report.domain.vo.NameMonthVInfo;
import com.ruoyi.report.domain.vo.NameMonthtInfo;
import com.ruoyi.report.domain.vo.NameTotalInfo;

public interface ContractDraftStatMapper extends BaseMapperPlus<ContractDraftMapper, ContractDraft, ContractDraftVo> {

    @Select("select INOUTTYPE, count(INOUTTYPE) as TOTAL from contract_draft ${ew.customSqlSegment} GROUP BY INOUTTYPE")
    List<ContractInoutTypeVo> statConCountByInouttype(@Param("ew") Wrapper wrapper);

    @Select("select CONTRACT_TYPE as NAME, INOUTTYPE, count(CONTRACT_TYPE) as VALUE from contract_draft ${ew.customSqlSegment} GROUP BY CONTRACT_TYPE, INOUTTYPE")
    List<NameAndTypeCountInfo> statConCountByType(@Param("ew") Wrapper wrapper);

    @Select("select CONTRACT_TYPE_NAME as NAME, count(CONTRACT_TYPE) as VALUE from contract_draft ${ew.customSqlSegment} GROUP BY CONTRACT_TYPE_NAME")
    List<NameAndTypeCountInfo> statConCountByTypeFw(@Param("ew") Wrapper wrapper);

    @Select("<script>" + "<if test=\"@com.ruoyi.common.helper.DataBaseHelper@isOracle()\">"
        + "select to_char(d.EFFECTIVE_TIME,'yyyymm') AS MON, INOUTTYPE, COUNT(INOUTTYPE) TOTAL, SUM(AMOUNT) AMOUNT from contract_draft d ${ew.customSqlSegment} GROUP BY to_char(d.EFFECTIVE_TIME,'yyyymm'), INOUTTYPE"
        + "</if>" + "<if test=\"@com.ruoyi.common.helper.DataBaseHelper@isMySql()\">"
        + "select DATE_FORMAT(d.EFFECTIVE_TIME,'%Y%m') AS MON, INOUTTYPE, COUNT(INOUTTYPE) TOTAL, SUM(AMOUNT) AMOUNT from contract_draft d ${ew.customSqlSegment} GROUP BY DATE_FORMAT(d.EFFECTIVE_TIME,'%Y%m'), INOUTTYPE"
        + "</if>" + "</script>")
    List<ContractInoutMonthVo> statConCountByMonth(@Param("ew") Wrapper wrapper);

    @Select("select CONTRACT_STATUS as NAME, count(CONTRACT_STATUS) AS VALUE, INOUTTYPE from contract_draft ${ew.customSqlSegment} group by CONTRACT_STATUS, INOUTTYPE")
    List<NameAndTypeCountInfo> statContractCountByStatus(@Param("ew") Wrapper wrapper);

    @Select("select DRAFTER_DEPART_NAME as NAME, count(DRAFTER_DEPART_NAME) AS VALUE from contract_draft ${ew.customSqlSegment} group by DRAFTER_DEPART_NAME")
    List<NameCountInfo> statContractCountByDepart(@Param("ew") Wrapper wrapper);

    @Select("select CONTRACT_STATUS as NAME, count(CONTRACT_STATUS) AS VALUE from contract_draft ${ew.customSqlSegment} group by CONTRACT_STATUS")
    @DataPermission(value = {@DataColumn(key = "userId", value = "drafter_id")},
        resource = DataPermissionResource.dashboardPermission)
    List<NameCountInfo> statContractCountByAllStatus(@Param("ew") Wrapper wrapper);

    @Select("select CONTRACT_STATUS as NAME, count(CONTRACT_STATUS) AS VALUE from contract_draft ${ew.customSqlSegment} group by CONTRACT_STATUS")
    List<NameCountInfo> statContractCountByAllStatusForCaiWu(@Param("ew") Wrapper wrapper);

    @Select("select ID, PARTNERS from CONTRACT_DRAFT ${ew.customSqlSegment}")
    List<ContractDraftVo> listParts(@Param("ew") Wrapper wrapper);

    // /**
    // * 获得还有0天就到期的合同
    // *
    // * @return
    // */
    // @Select("SELECT ID,CONTRACT_NAME,CONTRACT_CODE,CONTRACT_TYPE,END_TIME from CONTRACT_DRAFT where
    // (TRUNC(CONTRACT_DRAFT.END_TIME)-TRUNC(SYSDATE))<=0")
    // List<ContractDraft> getTip0Data();
    //
    // /**
    // * 获得还有30天就到期的合同
    // *
    // * @return
    // */
    // @Select("SELECT ID,CONTRACT_NAME,CONTRACT_CODE,CONTRACT_TYPE,END_TIME from CONTRACT_DRAFT where
    // (TRUNC(CONTRACT_DRAFT.END_TIME)-TRUNC(SYSDATE))=30")
    // List<ContractDraft> getTip30Data();
    //
    // /**
    // * 获得还有90天就到期的合同
    // *
    // * @return
    // */
    // @Select("SELECT ID,CONTRACT_NAME,CONTRACT_CODE,CONTRACT_TYPE,END_TIME from CONTRACT_DRAFT where
    // (TRUNC(CONTRACT_DRAFT.END_TIME)-TRUNC(SYSDATE))=90")
    // List<ContractDraft> getTip90Data();

    /**
     * 1-1
     * 
     * @param wrapper
     * @return
     */
    @Select("select d.CONTRACT_TYPE_NAME as NAME, count(d.CONTRACT_TYPE) as VALUE from contract_draft d INNER JOIN CONTRACT_FULFIL_TASK t on t.CONTRACT_ID = d.ID  ${ew.customSqlSegment} GROUP BY d.CONTRACT_TYPE_NAME")
    List<NameCountInfo> statContractParamV11(@Param("ew") Wrapper wrapper);

    /**
     * 1-2
     * 
     * @param wrapper
     * @return
     */
    @Select("select d.CONTRACT_TYPE_NAME contract_type,sum(t.AMOUNT) TOTAL from contract_fulfil_task t inner JOIN contract_draft d on t.CONTRACT_ID = d.ID   ${ew.customSqlSegment}  group by d.CONTRACT_TYPE_NAME")
    List<NameTotalInfo> statContractParamV12(@Param("ew") Wrapper wrapper);

    /**
     * 1-3
     * 
     * @param wrapper
     * @return
     */
    @Select("select d.CONTRACT_TYPE_NAME as NAME, count(d.CONTRACT_TYPE) as VALUE from contract_draft d INNER JOIN CONTRACT_FULFIL_TASK t on t.CONTRACT_ID = d.ID  ${ew.customSqlSegment}  GROUP BY d.CONTRACT_TYPE_NAME")
    List<NameCountInfo> statContractParamV13(@Param("ew") Wrapper wrapper);

    /**
     * 1-4
     * 
     * @param wrapper
     * @return
     */
    @Select("select d.CONTRACT_TYPE_NAME contract_type,sum(t.AMOUNT) TOTAL from contract_fulfil_task t inner JOIN contract_draft d on t.CONTRACT_ID = d.ID   ${ew.customSqlSegment} group by d.CONTRACT_TYPE_NAME")
    List<NameTotalInfo> statContractParamV14(@Param("ew") Wrapper wrapper);

    /**
     * 1-5
     * 
     * @param wrapper
     * @return
     */
    @Select("select to_char(d.CREATE_TIME, 'MM' ) AS month , count(d.ID) as VALUE from contract_draft d INNER JOIN CONTRACT_FULFIL_TASK t on t.CONTRACT_ID = d.ID ${ew.customSqlSegment} GROUP BY to_char(d.CREATE_TIME, 'MM' )")
    List<NameMonthVInfo> statContractParamV15(@Param("ew") Wrapper wrapper);

    /**
     * 1-6
     * 
     * @param wrapper
     * @return
     */
    @Select("select to_char(d.CREATE_TIME, 'MM' ) AS month , count(d.ID) as VALUE from contract_draft d INNER JOIN CONTRACT_FULFIL_TASK t on t.CONTRACT_ID = d.ID  ${ew.customSqlSegment} GROUP BY to_char(d.CREATE_TIME, 'MM' )")
    List<NameMonthVInfo> statContractParamV16(@Param("ew") Wrapper wrapper);

    /**
     * 1-7
     * 
     * @param wrapper
     * @return
     */
    @Select("select to_char(d.CREATE_TIME, 'MM' ) as month,sum(t.AMOUNT) TOTAL from contract_fulfil_task t inner JOIN contract_draft d on t.CONTRACT_ID = d.ID   ${ew.customSqlSegment} group by to_char(d.CREATE_TIME, 'MM' )")
    List<NameMonthInfo> statContractParamV17(@Param("ew") Wrapper wrapper);

    /**
     * 1-8
     * 
     * @param wrapper
     * @return
     */
    @Select("select to_char(d.CREATE_TIME, 'MM' ) as month,sum(t.AMOUNT) TOTAL from contract_fulfil_task t inner JOIN contract_draft d on t.CONTRACT_ID = d.ID   ${ew.customSqlSegment} group by to_char(d.CREATE_TIME, 'MM' )")
    List<NameMonthInfo> statContractParamV18(@Param("ew") Wrapper wrapper);

    /**
     * 2-1
     * 
     * @param wrapper
     * @return
     */
    @Select("select d.CONTRACT_TYPE_NAME as NAME, count(d.CONTRACT_TYPE) as VALUE from contract_draft d INNER JOIN CONTRACT_FULFIL_TASK t on t.CONTRACT_ID = d.ID ${ew.customSqlSegment}  GROUP BY d.CONTRACT_TYPE_NAME")
    List<NameCountInfo> statContractParamV21(@Param("ew") Wrapper wrapper);

    /**
     * 2-2
     * 
     * @param wrapper
     * @return
     */
    @Select("select d.CONTRACT_TYPE_NAME contract_type,sum(t.AMOUNT) TOTAL from contract_fulfil_task t inner JOIN contract_draft d on t.CONTRACT_ID = d.ID   and t.type='node' ${ew.customSqlSegment} group by d.CONTRACT_TYPE_NAME")
    List<NameTotalInfo> statContractParamV22(@Param("ew") Wrapper wrapper);

    /**
     * 2-3
     * 
     * @param wrapper
     * @return
     */
    @Select("select d.CONTRACT_TYPE_NAME contract_type,sum(t.AMOUNT) TOTAL from contract_fulfil_task t inner JOIN contract_draft d on t.CONTRACT_ID = d.ID  and   t.IN_OUT_CASH=1 and t.type='node' ${ew.customSqlSegment}  group by d.CONTRACT_TYPE_NAME")
    List<NameTotalInfo> statContractParamV23(@Param("ew") Wrapper wrapper);

    /**
     * 2-4
     * 
     * @param wrapper
     * @return
     */
    @Select("select d.CONTRACT_TYPE_NAME as NAME,to_char(d.CREATE_TIME, 'MM' ) as month,sum(t.AMOUNT) TOTAL from contract_fulfil_task t inner JOIN contract_draft d on t.CONTRACT_ID = d.ID  and  t.IN_OUT_CASH=1 and t.type='node' ${ew.customSqlSegment}  group by d.CONTRACT_TYPE_NAME,to_char(d.CREATE_TIME, 'MM' )")
    List<NameMonthtInfo> statContractParamV24(@Param("ew") Wrapper wrapper);

    /**
     * 2-5
     * 
     * @param wrapper
     * @return
     */
    @Select("select d.CONTRACT_STATUS as NAME, count(d.CONTRACT_STATUS) AS VALUE from contract_draft d inner JOIN contract_fulfil_task t on t.CONTRACT_ID = d.ID and t.IN_OUT_CASH=1 ${ew.customSqlSegment} group by d.CONTRACT_STATUS")
    List<NameCountInfo> statContractParamV25(@Param("ew") Wrapper wrapper);

    /**
     * 3-1
     * 
     * @param wrapper
     * @return
     */
    @Select("select d.CONTRACT_TYPE_NAME as NAME, count(d.CONTRACT_TYPE) as VALUE from contract_draft d INNER JOIN CONTRACT_FULFIL_TASK t on t.CONTRACT_ID = d.ID  ${ew.customSqlSegment} GROUP BY d.CONTRACT_TYPE_NAME")
    List<NameCountInfo> statContractParamV31(@Param("ew") Wrapper wrapper);

    /**
     * 3-2
     * 
     * @param wrapper
     * @return
     */
    @Select("select d.CONTRACT_TYPE_NAME contract_type,sum(t.AMOUNT) TOTAL from contract_fulfil_task t inner JOIN contract_draft d on t.CONTRACT_ID = d.ID   and t.type='node' ${ew.customSqlSegment} group by d.CONTRACT_TYPE_NAME")
    List<NameTotalInfo> statContractParamV32(@Param("ew") Wrapper wrapper);

    /**
     * 3-3
     * 
     * @param wrapper
     * @return
     */
    @Select("select d.CONTRACT_TYPE_NAME contract_type,sum(t.AMOUNT) TOTAL from contract_fulfil_task t inner JOIN contract_draft d on t.CONTRACT_ID = d.ID  and   t.IN_OUT_CASH=2 and t.type='node' ${ew.customSqlSegment} group by d.CONTRACT_TYPE_NAME")
    List<NameTotalInfo> statContractParamV33(@Param("ew") Wrapper wrapper);

    /**
     * 3-4
     * 
     * @param wrapper
     * @return
     */
    @Select("select d.CONTRACT_TYPE_NAME as NAME,to_char(d.CREATE_TIME, 'MM' ) as month,sum(t.AMOUNT) TOTAL from contract_fulfil_task t inner JOIN contract_draft d on t.CONTRACT_ID = d.ID  and   t.IN_OUT_CASH=2 and t.type='node' ${ew.customSqlSegment} group by d.CONTRACT_TYPE_NAME,to_char(d.CREATE_TIME, 'MM' )")
    List<NameMonthtInfo> statContractParamV34(@Param("ew") Wrapper wrapper);

    /**
     * 3-5
     * 
     * @param wrapper
     * @return
     */
    @Select("select d.CONTRACT_STATUS as NAME, count(d.CONTRACT_STATUS) AS VALUE from contract_draft d inner JOIN contract_fulfil_task t on t.CONTRACT_ID = d.ID and t.IN_OUT_CASH=2 ${ew.customSqlSegment} group by d.CONTRACT_STATUS")
    List<NameCountInfo> statContractParamV35(@Param("ew") Wrapper wrapper);

    /**
     * 4-1
     * 
     * @param wrapper
     * @return
     */
    @Select("select c.type name,count(1) value from CONTRACT_DISPUTE c ${ew.customSqlSegment} GROUP BY c.TYPE")
    List<NameCountInfo> statContractParamV41(@Param("ew") Wrapper wrapper);

    /**
     * 4-2
     * 
     * @param wrapper
     * @return
     */
    @Select("select c.type name,count(1) value from CONTRACT_CASE c ${ew.customSqlSegment} GROUP BY c.TYPE")
    List<NameCountInfo> statContractParamV42(@Param("ew") Wrapper wrapper);

    /**
     * 4-3
     * 
     * @param wrapper
     * @return
     */
    @Select("select c.ROLE name,count(1) value from CONTRACT_CASE c ${ew.customSqlSegment} GROUP BY c.role")
    List<NameCountInfo> statContractParamV43(@Param("ew") Wrapper wrapper);

    // /**
    // * 4-4
    // *
    // * @param wrapper
    // * @return
    // */
    // @Select("select to_char(c.CREATE_TIME, 'MM' ) month,sum(c.AMOUNT) TOTAL from CONTRACT_CASE c
    // ${ew.customSqlSegment} GROUP BY to_char(c.CREATE_TIME, 'MM' )")
    // List<NameMonthInfo> statContractParamV44(@Param("ew") Wrapper wrapper);

    /**
     * 4-5
     * 
     * @param wrapper
     * @return
     */
    @Select("select c.ARBITRAL_AUTHORITY name,count(1)value  from CONTRACT_CASE c ${ew.customSqlSegment} group by c.ARBITRAL_AUTHORITY")
    List<NameCountInfo> statContractParamV45(@Param("ew") Wrapper wrapper);

    /**
     * 4-6
     * 
     * @param wrapper
     * @return
     */
    @Select("select n.STAGE name,count(1)value from CONTRACT_CASE c inner join CONTRACT_CASE_NODE n on c.CURRENT_STAGE=n.ID ${ew.customSqlSegment} GROUP BY n.STAGE")
    List<NameCountInfo> statContractParamV46(@Param("ew") Wrapper wrapper);

    @Select("select * from CONTRACT_DRAFT where id= #{id}")
    @InterceptorIgnore(tenantLine = "true")
    ContractDraft selectInfo(@Param("id") String id);

    @Select("select CONTRACT_TYPE,INOUTTYPE as IN_OUT_CASH, SUM(AMOUNT) AS TOTAL from CONTRACT_DRAFT "
        + "${ew.customSqlSegment}" + " GROUP BY CONTRACT_TYPE, IN_OUT_CASH")
    public List<ContractInoutTypeCashVo> listContractInoutcashType(@Param("ew") Wrapper wrapper);

    @Select("select SUM(tmp.AMOUNT) as PAYMENT_TOTAL, SUM(tmp.AMOUNT) as INCOME_TOTAL, tmp.IN_OUT_CASH, tmp.CONTRACT_TYPE from (select t.AMOUNT, t.IN_OUT_CASH, d.CONTRACT_TYPE from contract_fulfil_task t left join contract_draft d "
        + "on t.CONTRACT_ID = d.ID ${ew.customSqlSegment}) tmp group by tmp.CONTRACT_TYPE, tmp.IN_OUT_CASH")
    public List<ContractYsAmoutTypeVo> listContractOutRealType(@Param("ew") Wrapper wrapper);

    @Select("<script>" + "<if test=\"@com.ruoyi.common.helper.DataBaseHelper@isOracle()\">"
        + "select SUM(tmp.AMOUNT) as TOTAL, MON from (select t.AMOUNT, t.IN_OUT_CASH, to_char(t.DONE_TIME,'yyyymm') as MON from contract_fulfil_task t left join contract_draft d on t.CONTRACT_ID = d.ID ${ew.customSqlSegment}) tmp group by tmp.MON "
        + "</if>" + "<if test=\"@com.ruoyi.common.helper.DataBaseHelper@isMySql()\">"
        + "select SUM(tmp.AMOUNT) as TOTAL, MON from (select t.AMOUNT, t.IN_OUT_CASH, DATE_FORMAT(t.DONE_TIME,'%Y%m') as MON from contract_fulfil_task t left join contract_draft d on t.CONTRACT_ID = d.ID ${ew.customSqlSegment}) tmp group by tmp.MON"
        + "</if>" + "</script>")
    public List<ContractInoutMonthAmountVo> listContractOutRealMonth(@Param("ew") Wrapper wrapper);

    @Select("<script>" + "<if test=\"@com.ruoyi.common.helper.DataBaseHelper@isOracle()\">"
        + "select tmp.MON, tmp.IN_OUT_CASH as INOUTTYPE, SUM(tmp.AMOUNT) AS TOTAL from (SELECT t.AMOUNT, t.IN_OUT_CASH,to_char(t.DEADLINE,'yyyymm') as MON from contract_fulfil_task t LEFT JOIN contract_draft d on t.CONTRACT_ID = d.ID "
        + " ${ew.customSqlSegment}) tmp GROUP BY tmp.MON, tmp.IN_OUT_CASH " + "</if>"
        + "<if test=\"@com.ruoyi.common.helper.DataBaseHelper@isMySql()\">"
        + "select tmp.MON, tmp.IN_OUT_CASH as INOUTTYPE, SUM(tmp.AMOUNT) AS TOTAL from (SELECT t.AMOUNT, t.IN_OUT_CASH,DATE_FORMAT(t.DEADLINE,'%Y%m') as MON from contract_fulfil_task t LEFT JOIN contract_draft d on t.CONTRACT_ID = d.ID "
        + " ${ew.customSqlSegment}) tmp GROUP BY tmp.MON, tmp.IN_OUT_CASH " + "</if>" + "</script>")
    public List<ContractInoutMonthAmountVo> listContractInoutYsMonth(@Param("ew") Wrapper wrapper);

    @Select("select tmp.PARTNER_NAMES, tmp.TYPE, SUM(tmp.AMOUNT) AS TOTAL, SUM(tmp.AMOUNT) as REAL_TOTAL from (SELECT t.AMOUNT, t.DONE_TIME, t.TYPE, d.PARTNER_NAMES from contract_fulfil_task t LEFT JOIN contract_draft d "
        + "on t.CONTRACT_ID = d.ID ${ew.customSqlSegment}) tmp GROUP BY tmp.PARTNER_NAMES, tmp.TYPE")
    List<ContractParnterStatVo> listContractByParnter(@Param("ew") Wrapper wrapper);
}
