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

package com.ruoyi.workflow.engine.mapper;

import java.util.List;
import java.util.Map;

import org.activiti.engine.runtime.ProcessInstance;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import com.ruoyi.workflow.engine.entity.TaskQuery;

@Repository
public interface TaskMapper {

	@Select("SELECT DISTINCT\r\n" +
			"	RES.*,\r\n" +
			"	RES.PROC_INST_ID_ as processInstanceId,\r\n" +
			"	P.KEY_ AS ProcessDefinitionKey,\r\n" +
			"	P.ID_ AS ProcessDefinitionId,\r\n" +
			"	P.NAME_ AS ProcessDefinitionName,\r\n" +
			"	P.VERSION_ AS ProcessDefinitionVersion,\r\n" +
			"	P.DEPLOYMENT_ID_ AS DeploymentId " +
			" FROM\r\n" +
			"	ACT_RU_EXECUTION RES\r\n" +
			"	INNER JOIN ACT_RE_PROCDEF P ON RES.PROC_DEF_ID_ = P.ID_\r\n" +
			"	INNER JOIN ACT_RU_VARIABLE A0 ON RES.PROC_INST_ID_ = A0.PROC_INST_ID_\r\n" +
			"	LEFT OUTER JOIN ACT_RU_VARIABLE A_OR0 ON RES.PROC_INST_ID_ = A_OR0.PROC_INST_ID_ \r\n" +
			"WHERE\r\n" +
			"	RES.PARENT_ID_ IS NULL \r\n" +
			"	AND A0.EXECUTION_ID_ = A0.PROC_INST_ID_ \r\n" +
			"	AND A0.NAME_ = 'INSTANCE_TITLE' \r\n" +
			"	AND A0.TYPE_ = 'string' \r\n" +
			"	AND A0.TEXT_ = #{searchKey} \r\n" +
			"	OR (\r\n" +
			"		( A_OR0.EXECUTION_ID_ = A_OR0.PROC_INST_ID_ AND A_OR0.NAME_ = 'CONTRACT_CODE' AND A_OR0.TYPE_ = 'string' AND A_OR0.TEXT_ = #{searchKey} ) \r\n" +
			"	) \r\n" +
			"ORDER BY\r\n" +
			"	RES.ID_ ASC \r\n" +
			"	LIMIT #{limit} OFFSET #{offset}")
	List<Map> findInstanceByContractCodeOrName(@Param("searchKey")String searchKey, @Param("limit")long limit ,@Param("offset")long offset);

	@Select("SELECT\r\n" +
			"	RES.* ,\r\n" +
			"	RES.PROC_INST_ID_ AS processInstanceId\r\n" +
			"FROM\r\n" +
			"	ACT_HI_VARINST RES \r\n" +
			"WHERE\r\n" +
			"	RES.NAME_ = 'INSTANCE_TITLE' \r\n" +
			"	AND RES.VAR_TYPE_ = 'string' \r\n" +
			"	AND RES.TEXT_ = #{searchKey} \r\n" +
			"	OR ( RES.NAME_ = 'CONTRACT_CODE' AND RES.VAR_TYPE_ = 'string' AND RES.TEXT_ = #{searchKey}  ) \r\n" +
			"ORDER BY\r\n" +
			"	RES.ID_ ASC \r\n" +
			"	LIMIT #{limit} OFFSET #{offset}")
	List<Map> findHisInstanceByContractCodeOrName(@Param("searchKey")String searchKey, @Param("limit")long limit ,@Param("offset")long offset);

    @Select(" <script>SELECT\n" +
            "\t*\n" +
            "FROM\n" +
            "\t(\n" +
            "\t\tSELECT\n" +
            "\t\t\tA.*\n" +
            "\t\tFROM\n" +
            "\t\t\t(\n" +
            "\t\t\t\tSELECT DISTINCT\n" +
            "\t\t\t\t\tRES.*\n" +
            "\t\t\t\tFROM\n" +
            "\t\t\t\t\tACT_RU_TASK RES\n" +
            "\t\t\t\tLEFT JOIN ACT_RU_IDENTITYLINK I ON I.TASK_ID_ = RES.ID_\n" +
            " LEFT JOIN ACT_RE_PROCDEF p ON RES.PROC_DEF_ID_ = p.ID_\r\n" +
            " LEFT JOIN act_designer d ON p.KEY_ = d.EN_CODE"+
            "<if test='customSql != null'> INNER JOIN (${customSql}) custom on custom.instance_id = res.PROC_INST_ID_ </if>" + 
            "\t\t\t\tWHERE\n" +
            " RES.TENANT_ID_ = #{tenantId} AND "+
            "\t\t\t\t\tRES.SUSPENSION_STATE_ = 1\n" +
            " <if test = 'category != null'> and d.CATEGORY = #{category} </if>" +
            "<foreach collection=\"flowCategory\" item=\"item\" index=\"index\" open=\"AND d.category in (\" close=\")\" separator=\",\">\r\n" +
            " #{item}\r\n" +
            "</foreach>\r\n" +
            "\t\t\t\tAND (\n" +
            "\t\t\t\t\tRES.ASSIGNEE_ = #{userId}\n" +
            "\t\t\t\t\tOR (\n" +
            "\t\t\t\t\t\tRES.ASSIGNEE_ IS NULL\n" +
            "\t\t\t\t\t\tAND (\n" +
            "\t\t\t\t\t\t\tI.USER_ID_ = #{userId}\n" +
            "\t\t\t\t\t\t\tOR I.GROUP_ID_ IN (\n" +
            "\t\t\t\t\t\t\t\tSELECT\n" +
            "\t\t\t\t\t\t\t\t\tG.GROUP_ID_\n" +
            "\t\t\t\t\t\t\t\tFROM\n" +
            "\t\t\t\t\t\t\t\t\tACT_ID_MEMBERSHIP G\n" +
            "\t\t\t\t\t\t\t\tWHERE\n" +
            "\t\t\t\t\t\t\t\t\tG.USER_ID_ = #{userId}\n" +
            "\t\t\t\t\t\t\t)\n" +
            "\t\t\t\t\t\t)\n" +
            "\t\t\t\t\t)\n" +
            "\t\t\t\t)\n" +
            "\t\t\t\tORDER BY\n" +
            "\t\t\t\t\tRES.CREATE_TIME_ DESC\n" +
            "\t\t\t) A\n" +
            "\t) A\n" +
            "WHERE\n" +
            "\t1 = 1 <if test='taskId != null'> AND ID_ = #{taskId} </if>"
            + "<if test='taskName != null'> AND NAME_ = #{taskName} </if>"
            + "<if test='taskNameLike != null'> AND NAME_ like #{taskNameLike} </if>"
            + "<if test='taskNameNotLike != null'> AND NAME_ not like #{taskNameNotLike} </if>"
            + "<if test='instanceId != null'> AND PROC_INST_ID_ = #{instanceId} </if> \n" +
            "<if test=\"businessInstanceId!=null and businessInstanceId.size()>0\">\r\n" +
            "<foreach collection=\"businessInstanceId\" item=\"item\" index=\"index\" open=\"AND PROC_INST_ID_ in (\" close=\")\" separator=\",\">\r\n" +
            " #{item}\r\n" +
            "</foreach>\r\n" +
            "</if>" +
            "<if test=\"contractCodeInstanceId!=null and contractCodeInstanceId.size()>0\">\r\n" +
            "<foreach collection=\"contractCodeInstanceId\" item=\"item\" index=\"index\" open=\"AND PROC_INST_ID_ in (\" close=\")\" separator=\",\">\r\n" +
            " #{item}\r\n" +
            "</foreach>\r\n" +
            "</if>" +
            "<foreach collection=\"excludeInstanceId\" item=\"item\" index=\"index\" open=\"AND PROC_INST_ID_ not in (\" close=\")\" separator=\",\">\r\n" +
            " #{item}\r\n" +
            "</foreach>\r\n" +
    		"</script> ")
    List<Map> findTodoList(TaskQuery taskQuery);

    @Select(" <script>SELECT\n" +
            "\tCOUNT(*) AS COUNT_\n" +
            "FROM\n" +
            "\t(\n" +
            "\t\tSELECT\n" +
            "\t\t\tA.*\n" +
            "\t\tFROM\n" +
            "\t\t\t(\n" +
            "\t\t\t\tSELECT DISTINCT\n" +
            "\t\t\t\t\tRES.*\n" +
            "\t\t\t\tFROM\n" +
            "\t\t\t\t\tACT_RU_TASK RES\n" +
            "\t\t\t\tLEFT JOIN ACT_RU_IDENTITYLINK I ON I.TASK_ID_ = RES.ID_\n" +
            " LEFT JOIN ACT_RE_PROCDEF p ON RES.PROC_DEF_ID_ = p.ID_\r\n" +
            " LEFT JOIN act_designer d ON p.KEY_ = d.EN_CODE"+
            "<if test='customSql != null'> INNER JOIN (${customSql}) custom on custom.instance_id = res.PROC_INST_ID_ </if>" + 
            "\t\t\t\tWHERE\n" +
            " RES.TENANT_ID_ = #{tenantId} AND "+
            "\t\t\t\t\tRES.SUSPENSION_STATE_ = 1\n" +
            " <if test = 'category != null'> and d.CATEGORY = #{category} </if>" +
            "<foreach collection=\"flowCategory\" item=\"item\" index=\"index\" open=\"AND d.category in (\" close=\")\" separator=\",\">\r\n" +
            " #{item}\r\n" +
            "</foreach>\r\n" +
            "\t\t\t\tAND (\n" +
            "\t\t\t\t\tRES.ASSIGNEE_ = #{userId}\n" +
            "\t\t\t\t\tOR (\n" +
            "\t\t\t\t\t\tRES.ASSIGNEE_ IS NULL\n" +
            "\t\t\t\t\t\tAND (\n" +
            "\t\t\t\t\t\t\tI.USER_ID_ = #{userId}\n" +
            "\t\t\t\t\t\t\tOR I.GROUP_ID_ IN (\n" +
            "\t\t\t\t\t\t\t\tSELECT\n" +
            "\t\t\t\t\t\t\t\t\tG.GROUP_ID_\n" +
            "\t\t\t\t\t\t\t\tFROM\n" +
            "\t\t\t\t\t\t\t\t\tACT_ID_MEMBERSHIP G\n" +
            "\t\t\t\t\t\t\t\tWHERE\n" +
            "\t\t\t\t\t\t\t\t\tG.USER_ID_ = #{userId}\n" +
            "\t\t\t\t\t\t\t)\n" +
            "\t\t\t\t\t\t)\n" +
            "\t\t\t\t\t)\n" +
            "\t\t\t\t)\n" +
            "\t\t\t\tORDER BY\n" +
            "\t\t\t\t\tRES.CREATE_TIME_ DESC\n" +
            "\t\t\t) A\n" +
            "\t) A\n" +
            "WHERE\n" +
            "\t1 = 1 <if test='taskId != null'> AND ID_ = #{taskId} </if>"
            + "<if test='taskName != null'> AND NAME_ = #{taskName} </if>"
            + "<if test='taskNameLike != null'> AND NAME_ like #{taskNameLike} </if>"
            + "<if test='taskNameNotLike != null'> AND NAME_ not like #{taskNameNotLike} </if>"
            + "<if test='instanceId != null'> AND PROC_INST_ID_ = #{instanceId} </if> \n" +
            "<if test=\"businessInstanceId!=null and businessInstanceId.size()>0\">\r\n" +
            "<foreach collection=\"businessInstanceId\" item=\"item\" index=\"index\" open=\"AND PROC_INST_ID_ in (\" close=\")\" separator=\",\">\r\n" +
            " #{item}\r\n" +
            "</foreach>\r\n" +
            "</if>" +
            "<if test=\"contractCodeInstanceId!=null and contractCodeInstanceId.size()>0\">\r\n" +
            "<foreach collection=\"contractCodeInstanceId\" item=\"item\" index=\"index\" open=\"AND PROC_INST_ID_ in (\" close=\")\" separator=\",\">\r\n" +
            " #{item}\r\n" +
            "</foreach>\r\n" +
            "</if>" +
            "<foreach collection=\"excludeInstanceId\" item=\"item\" index=\"index\" open=\"AND PROC_INST_ID_ not in (\" close=\")\" separator=\",\">\r\n" +
            " #{item}\r\n" +
            "</foreach>\r\n" +
    		" </script> ")
    Integer findTodoCount(TaskQuery taskQuery);

    @Select(" <script>SELECT\n" +
            "\t*\n" +
            "FROM\n" +
            "\t(\n" +
            "\t\tSELECT\n" +
            "\t\t\tA.*\n" +
            "\t\tFROM\n" +
            "\t\t\t(\n" +
            "\t\t\t\tSELECT DISTINCT\n" +
            "\t\t\t\t\tRES.*\n" +
            "\t\t\t\tFROM\n" +
            "\t\t\t\t\tACT_HI_TASKINST RES\n" +
            " LEFT JOIN ACT_RE_PROCDEF p ON RES.PROC_DEF_ID_ = p.ID_\r\n" +
            " LEFT JOIN act_designer d ON p.KEY_ = d.EN_CODE"+
            "<if test='customSql != null'> INNER JOIN (${customSql}) custom on custom.instance_id = res.PROC_INST_ID_ </if>" + 
            "\t\t\t\tWHERE\n" +
            " RES.TENANT_ID_ = #{tenantId} AND "+
            "\t\t\t\t\tRES.ASSIGNEE_ = #{userId}\n" +
            " <if test = 'category != null'> and d.CATEGORY = #{category} </if>" +
            "<foreach collection=\"flowCategory\" item=\"item\" index=\"index\" open=\"AND d.category in (\" close=\")\" separator=\",\">\r\n" +
            " #{item}\r\n" +
            "</foreach>\r\n" +
            "\t\t\t\tAND RES.END_TIME_ IS NOT NULL\n" +
            "\t\t\t\tORDER BY\n" +
            "\t\t\t\t\tRES.END_TIME_ DESC\n" +
            "\t\t\t) A\n" +
            "\t\tWHERE\n" +
            "\t\t\t1 = 1\n" +
            "\t) A\n" +
            "WHERE\n" +
            "\t1 = 1 <if test='taskId != null'> AND ID_ = #{taskId} </if>"
            + "<if test='taskName != null'> AND NAME_ = #{taskName} </if>"
            + "<if test='taskNameLike != null'> AND NAME_ like #{taskNameLike} </if>"
            + "<if test='taskNameNotLike != null'> AND NAME_ not like #{taskNameNotLike} </if>"
            + "<if test='instanceId != null'> AND PROC_INST_ID_ = #{instanceId} </if> \n" +
            "<if test=\"businessInstanceId!=null and businessInstanceId.size()>0\">\r\n" +
            "<foreach collection=\"businessInstanceId\" item=\"item\" index=\"index\" open=\"AND PROC_INST_ID_ in (\" close=\")\" separator=\",\">\r\n" +
            " #{item}\r\n" +
            "</foreach>\r\n" +
            "</if>" +
            "<if test=\"contractCodeInstanceId!=null and contractCodeInstanceId.size()>0\">\r\n" +
            "<foreach collection=\"contractCodeInstanceId\" item=\"item\" index=\"index\" open=\"AND PROC_INST_ID_ in (\" close=\")\" separator=\",\">\r\n" +
            " #{item}\r\n" +
            "</foreach>\r\n" +
            "</if>" +
            "<foreach collection=\"excludeInstanceId\" item=\"item\" index=\"index\" open=\"AND PROC_INST_ID_ not in (\" close=\")\" separator=\",\">\r\n" +
            " #{item}\r\n" +
            "</foreach>\r\n" +
            "</script> ")
    List<Map> findDoneList(TaskQuery taskQuery);

    @Select(" <script>SELECT\n" +
            "\tCOUNT(*) AS COUNT_\n" +
            "FROM\n" +
            "\t(\n" +
            "\t\tSELECT\n" +
            "\t\t\tA.*\n" +
            "\t\tFROM\n" +
            "\t\t\t(\n" +
            "\t\t\t\tSELECT DISTINCT\n" +
            "\t\t\t\t\tRES.*\n" +
            "\t\t\t\tFROM\n" +
            "\t\t\t\t\tACT_HI_TASKINST RES\n" +
            " LEFT JOIN ACT_RE_PROCDEF p ON RES.PROC_DEF_ID_ = p.ID_\r\n" +
            " LEFT JOIN act_designer d ON p.KEY_ = d.EN_CODE"+
            "<if test='customSql != null'> INNER JOIN (${customSql}) custom on custom.instance_id = res.PROC_INST_ID_ </if>" + 
            "\t\t\t\tWHERE\n" +
            " RES.TENANT_ID_ = #{tenantId} AND "+
            "\t\t\t\t\tRES.ASSIGNEE_ = #{userId}\n" +
            "\t\t\t\tAND RES.END_TIME_ IS NOT NULL\n" +
            "<foreach collection=\"flowCategory\" item=\"item\" index=\"index\" open=\"AND d.category in (\" close=\")\" separator=\",\">\r\n" +
            " #{item}\r\n" +
            "</foreach>\r\n" +
            "\t\t\t\tORDER BY\n" +
            "\t\t\t\t\tRES.END_TIME_ DESC\n" +
            "\t\t\t) A\n" +
            "\t\tWHERE\n" +
            "\t\t\t1 = 1\n" +
            "\t) A\n" +
            "WHERE\n" +
            "\t1 = 1 <if test='taskId != null'> AND ID_ = #{taskId} </if>"
            + "<if test='taskName != null'> AND NAME_ = #{taskName} </if>"
            + "<if test='taskNameLike != null'> AND NAME_ like #{taskNameLike} </if>"
            + "<if test='taskNameNotLike != null'> AND NAME_ not like #{taskNameNotLike} </if>"
            + "<if test='instanceId != null'> AND PROC_INST_ID_ = #{instanceId} </if> \n" +
            "<if test=\"businessInstanceId!=null and businessInstanceId.size()>0\">\r\n" +
            "<foreach collection=\"businessInstanceId\" item=\"item\" index=\"index\" open=\"AND PROC_INST_ID_ in (\" close=\")\" separator=\",\">\r\n" +
            " #{item}\r\n" +
            "</foreach>\r\n" +
            "</if>" +
            "<if test=\"contractCodeInstanceId!=null and contractCodeInstanceId.size()>0\">\r\n" +
            "<foreach collection=\"contractCodeInstanceId\" item=\"item\" index=\"index\" open=\"AND PROC_INST_ID_ in (\" close=\")\" separator=\",\">\r\n" +
            " #{item}\r\n" +
            "</foreach>\r\n" +
            "</if>" +
            "<foreach collection=\"excludeInstanceId\" item=\"item\" index=\"index\" open=\"AND PROC_INST_ID_ not in (\" close=\")\" separator=\",\">\r\n" +
            " #{item}\r\n" +
            "</foreach>\r\n" +
    		" </script> ")
    Integer findDoneCount(TaskQuery taskQuery);
}
