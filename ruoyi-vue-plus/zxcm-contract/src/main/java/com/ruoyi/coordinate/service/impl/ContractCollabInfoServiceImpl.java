package com.ruoyi.coordinate.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.coordinate.domain.ContractCollabCheckInfo;
import com.ruoyi.coordinate.domain.ContractCollabInfo;
import com.ruoyi.coordinate.domain.bo.ContractCollabInfoBo;
import com.ruoyi.coordinate.domain.bo.ContractCollabInfoSearchBo;
import com.ruoyi.coordinate.domain.vo.ContractCollabInfoVo;
import com.ruoyi.coordinate.mapper.ContractCollabCheckInfoMapper;
import com.ruoyi.coordinate.mapper.ContractCollabInfoMapper;
import com.ruoyi.coordinate.service.IContractCollabInfoService;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ContractCollabInfoServiceImpl implements IContractCollabInfoService {

    private final ContractCollabInfoMapper contractCollabInfoMapper;

    private final ContractCollabCheckInfoMapper contractCollabCheckInfoMapper;

    @Override
    public boolean insertByBo(ContractCollabInfoBo bo) {
        ContractCollabInfo add = BeanUtil.toBean(bo, ContractCollabInfo.class);
        add.setCreateUserName(LoginHelper.getLoginUser().getNickName());
        return contractCollabInfoMapper.insert(add) > 0;
    }

    @Override
    public List<ContractCollabInfoVo> listByBo(ContractCollabInfoSearchBo bo) {
        LambdaQueryWrapper<ContractCollabInfo> wrapper = Wrappers.lambdaQuery();

        wrapper.eq(StringUtils.isNotBlank(bo.getContractId()), ContractCollabInfo::getContractId, bo.getContractId());
        wrapper.eq(StringUtils.isNotBlank(bo.getFileId()), ContractCollabInfo::getFileId, bo.getFileId());
        wrapper.eq(StringUtils.isNotBlank(bo.getStatus()), ContractCollabInfo::getStatus,
            Integer.parseInt(bo.getStatus()));
        if (StringUtils.equals("1", bo.getUserType())) {
            wrapper.eq(ContractCollabInfo::getCreateBy, LoginHelper.getLoginUser().getUsername());
        } else if (StringUtils.equals("2", bo.getUserType())) {
            wrapper.like(ContractCollabInfo::getCheckers, LoginHelper.getLoginUser().getUserId() + "");
        }
        wrapper.orderByDesc(ContractCollabInfo::getCreateTime);
        return contractCollabInfoMapper.selectVoList(wrapper);
    }

    @Override
    public void completeByBo(ContractCollabInfoBo bo) {
        ContractCollabInfo info = new ContractCollabInfo();
        info.setId(bo.getId());
        info.setStatus(1);// 完成审查
        contractCollabInfoMapper.updateById(info);

        //
        ContractCollabCheckInfo checkInfo = new ContractCollabCheckInfo();
        checkInfo.setInfoId(bo.getId());
        checkInfo.setStatus(2);
        checkInfo.setCheckUserId(LoginHelper.getLoginUser().getUserId().toString());
        checkInfo.setCheckUserName(LoginHelper.getLoginUser().getNickName());
        contractCollabCheckInfoMapper.insert(checkInfo);

    }

    @Override
    public void resetByBo(ContractCollabInfoBo bo) {
        ContractCollabInfo info = new ContractCollabInfo();
        info.setId(bo.getId());
        info.setStatus(0);// 重新审查
        contractCollabInfoMapper.updateById(info);

        ContractCollabCheckInfo checkInfo = new ContractCollabCheckInfo();
        checkInfo.setInfoId(bo.getId());
        checkInfo.setStatus(3);
        checkInfo.setCheckUserId(LoginHelper.getLoginUser().getUserId().toString());
        checkInfo.setCheckUserName(LoginHelper.getLoginUser().getNickName());
        contractCollabCheckInfoMapper.insert(checkInfo);
    }

    @Override
    public ContractCollabInfoVo get(Long id) {
        ContractCollabInfoVo vo = contractCollabInfoMapper.selectVoById(id);
        return vo;
    }
}
