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

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.contract.domain.ContractPointLog;
import com.ruoyi.contract.domain.vo.ContractPointLogVo;

/**
 * 合同节点日志Mapper接口
 *
 * @author zhaoxinms
 * @date 2023-10-10
 */
public interface ContractPointLogMapper
    extends BaseMapperPlus<ContractPointLogMapper, ContractPointLog, ContractPointLogVo> {

    @Select("select a.*,b.nick_name as createByName,c.CONTRACT_NAME as contractName,c.CONTRACT_CODE as contractCode "
        + "from contract_point_log a " + "left join SYS_USER b on a.create_by_id = b.USER_ID "
        + "left join contract_draft c on a.contract_id = c.id " + "${ew.customSqlSegment}")
    Page<ContractPointLogVo> getPageListJoinTables(Page<Object> build,
        @Param(Constants.WRAPPER) QueryWrapper<ContractPointLog> lqw);

    @Select("select a.*,b.nick_name as createByName,c.CONTRACT_NAME as contractName,c.CONTRACT_CODE as contractCode "
        + "from contract_point_log a " + "left join SYS_USER b on a.create_by_id = b.USER_ID "
        + "left join contract_draft c on a.contract_id = c.id " + "${ew.customSqlSegment}")
    List<ContractPointLogVo> getListJoinTables(@Param(Constants.WRAPPER) QueryWrapper<ContractPointLog> lqw);

}
