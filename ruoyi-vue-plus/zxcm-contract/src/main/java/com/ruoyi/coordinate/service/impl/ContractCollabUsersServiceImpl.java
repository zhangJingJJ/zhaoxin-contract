package com.ruoyi.coordinate.service.impl;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.coordinate.domain.ContractCollabUsers;
import com.ruoyi.coordinate.domain.bo.ContractCollabSearchBo;
import com.ruoyi.coordinate.domain.vo.ContractCollabUsersVo;
import com.ruoyi.coordinate.mapper.ContractCollabUsersMapper;
import com.ruoyi.coordinate.service.IContractCollabUsersService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ContractCollabUsersServiceImpl implements IContractCollabUsersService {

    private final ContractCollabUsersMapper baseMapper;

    public TableDataInfo<ContractCollabUsersVo> pageContractCollabUsers(PageQuery pageQuery,
        ContractCollabSearchBo bo) {
        QueryWrapper<ContractCollabUsers> queryWrapper = Wrappers.query();
        queryWrapper.like(StringUtils.isNotBlank(bo.getContractName()), "d.CONTRACT_NAME", bo.getContractName());
        queryWrapper.eq(StringUtils.isNotBlank(bo.getCoordinationStatus()), "d.COORDINATION_STATUS",
            bo.getCoordinationStatus());
        queryWrapper.like(StringUtils.isNotBlank(bo.getPartnerNames()), "d.PARTNER_NAMES", bo.getPartnerNames());
        if (StringUtils.equals("2", bo.getType())) {
            queryWrapper.eq("u.USER_ID", LoginHelper.getUserId().toString());
            queryWrapper.ne("u.CREATE_USER_ID", LoginHelper.getUserId().toString());
        } else {
            queryWrapper.eq("u.USER_ID", LoginHelper.getUserId().toString());
        }
        if (bo.getCreateTimeRange() != null && bo.getCreateTimeRange().size() == 2) {
            queryWrapper.between("u.CREATE_TIME", new Date(bo.getCreateTimeRange().get(0)),
                new Date(bo.getCreateTimeRange().get(1)));
        }
        queryWrapper.in("d.CONTRACT_STATUS", ContractEnums.ContractStatusEnums.draft.getIndex(),
            ContractEnums.ContractStatusEnums.audit.getIndex(), ContractEnums.ContractStatusEnums.signing.getIndex(),
            ContractEnums.ContractStatusEnums.signed, ContractEnums.ContractStatusEnums.fulfil);
        queryWrapper.eq(StringUtils.isNotEmpty(bo.getCheckedStatus()), "u.checked", bo.getCheckedStatus());
        queryWrapper.eq("u.del_flag", "0");
        queryWrapper.orderByDesc("u.id");
        Page<ContractCollabUsersVo> page = baseMapper.pageContractCollabUsers(pageQuery.build(), queryWrapper);
        return TableDataInfo.build(page);
    }
    
    @Override
    public int getMyTodoCount() {
        QueryWrapper<ContractCollabUsers> queryWrapper = Wrappers.query();
        queryWrapper.eq("u.USER_ID", LoginHelper.getUserId().toString());
        queryWrapper.eq("d.COORDINATION_STATUS", "1");
        queryWrapper.in("d.CONTRACT_STATUS", ContractEnums.ContractStatusEnums.draft.getIndex(),
            ContractEnums.ContractStatusEnums.audit.getIndex(), ContractEnums.ContractStatusEnums.signing.getIndex(),
            ContractEnums.ContractStatusEnums.signed, ContractEnums.ContractStatusEnums.fulfil);
        queryWrapper.eq("u.checked", "0"); //协同中
        int todoCount = baseMapper.countCollab(queryWrapper);
        return todoCount;
    }

    public ContractCollabUsersVo selectByLoginUser(String contractId) {
        LambdaQueryWrapper<ContractCollabUsers> lwq = Wrappers.lambdaQuery();
        lwq.eq(ContractCollabUsers::getContractId, contractId);
        lwq.eq(ContractCollabUsers::getUserId, LoginHelper.getUserId().toString());
        List<ContractCollabUsersVo> list = baseMapper.selectVoList(lwq);

        if (list == null || list.size() == 0) {
            return null;
        }
        return list.get(0);
    }
}
