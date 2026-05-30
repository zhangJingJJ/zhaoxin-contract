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

package com.ruoyi.conf.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.annotation.DataColumn;
import com.ruoyi.common.annotation.DataPermission;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.common.enums.permissionType.DataPermissionResource;
import com.ruoyi.conf.domain.TContractCounterpart;
import com.ruoyi.conf.domain.vo.TContractCounterpartVo;

/**
 * 相对方Mapper接口
 *
 * @author zhaoxinms
 * @date 2022-07-18
 */
public interface TContractCounterpartMapper
    extends BaseMapperPlus<TContractCounterpartMapper, TContractCounterpart, TContractCounterpartVo> {

    @Select("select a.*,b.NICK_NAME as headName "
        + "from  CONF_CONTRACT_COUNTERPART a left join SYS_USER b on a.CONTRACT_COUNTERPART_HEAD = b.USER_ID "
        + "${ew.customSqlSegment}")
    List<TContractCounterpartVo> getListJoinSysUser(@Param(Constants.WRAPPER) QueryWrapper<TContractCounterpart> lqw);

    @DataPermission(value = {@DataColumn(key = "userId", value = "a.contract_counterpart_head")},
        resource = DataPermissionResource.partnerPermission)
    @Select("select a.*,b.NICK_NAME as headName "
        + "from  CONF_CONTRACT_COUNTERPART a left join SYS_USER b on a.CONTRACT_COUNTERPART_HEAD = b.USER_ID "
        + "${ew.customSqlSegment}")
    List<TContractCounterpartVo>
        getListJoinSysUserWithPermission(@Param(Constants.WRAPPER) QueryWrapper<TContractCounterpart> lqw);

    @DataPermission(value = {@DataColumn(key = "userId", value = "contract_counterpart_head")},
        resource = DataPermissionResource.partnerPermission)
    @Select("SELECT * FROM conf_contract_counterpart ${ew.customSqlSegment}")
    List<TContractCounterpart>
        selectPartnerByPermission(@Param(Constants.WRAPPER) Wrapper<TContractCounterpart> queryWrapper);

    @DataPermission(value = {@DataColumn(key = "userId", value = "contract_counterpart_head")},
        resource = DataPermissionResource.partnerPermission)
    @Select("SELECT * FROM conf_contract_counterpart ${ew.customSqlSegment}")
    Page<TContractCounterpartVo> selectPagePartnerByPermission(Page<TContractCounterpart> page,
        @Param(Constants.WRAPPER) Wrapper<TContractCounterpart> queryWrapper);
}
