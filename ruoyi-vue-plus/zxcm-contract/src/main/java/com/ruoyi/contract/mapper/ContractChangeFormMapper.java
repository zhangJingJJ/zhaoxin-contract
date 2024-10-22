package com.ruoyi.contract.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.annotation.DataColumn;
import com.ruoyi.common.annotation.DataPermission;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.common.enums.permissionType.DataPermissionResource;
import com.ruoyi.contract.domain.ContractChangeForm;
import com.ruoyi.contract.domain.vo.ContractChangeFormVo;

/**
 * 合同审批单Mapper接口
 *
 * @author xiaolei
 * @date 2022-09-16
 */
public interface ContractChangeFormMapper
    extends BaseMapperPlus<ContractChangeFormMapper, ContractChangeForm, ContractChangeFormVo> {
    @Select("SELECT a.*, b.CONTRACT_CHARGE_ID as contractChangeId, b.contract_charge_name  from CONTRACT_CHANGE_FORM a INNER JOIN CONTRACT_DRAFT b on a.CONTRACT_ID = b.id "
        + "${ew.customSqlSegment}")
    @DataPermission(value = {@DataColumn(key = "userId", value = "b.contract_charge_id")},
        resource = DataPermissionResource.contractPermission)
    public Page<ContractChangeFormVo> pageChangeFormWithContract(Page<ContractChangeFormVo> page,
        @Param("ew") Wrapper wrapper);

    @InterceptorIgnore(tenantLine = "true")
    @Select("SELECT * from contract_change_form " + "${ew.customSqlSegment}")
    public List<ContractChangeFormVo> selectInAllTenant(@Param("ew") Wrapper wrapper);
}
