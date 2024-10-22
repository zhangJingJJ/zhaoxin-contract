package com.ruoyi.coordinate.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.coordinate.domain.ContractCollabCheckInfo;
import com.ruoyi.coordinate.domain.bo.ContractCollabCheckInfoBo;
import com.ruoyi.coordinate.domain.vo.ContractCollabCheckInfoVo;
import com.ruoyi.coordinate.mapper.ContractCollabCheckInfoMapper;
import com.ruoyi.coordinate.service.IContractCollabCheckInfoService;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ContractCollabCheckInfoServiceImpl implements IContractCollabCheckInfoService {

    private final ContractCollabCheckInfoMapper contractCollabCheckInfoMapper;

    @Override
    public boolean insertByBo(ContractCollabCheckInfoBo bo) {
        ContractCollabCheckInfo checkInfo = BeanUtil.toBean(bo, ContractCollabCheckInfo.class);
        checkInfo.setCheckUserId(LoginHelper.getLoginUser().getUserId().toString());
        checkInfo.setCheckUserName(LoginHelper.getLoginUser().getNickName());
        return contractCollabCheckInfoMapper.insert(checkInfo) > 0;
    }

    @Override
    public List<ContractCollabCheckInfoVo> listByBo(String infoId) {
        LambdaQueryWrapper<ContractCollabCheckInfo> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(StringUtils.isNotBlank(infoId), ContractCollabCheckInfo::getInfoId, Long.valueOf(infoId));
        wrapper.orderByAsc(ContractCollabCheckInfo::getCreateTime);
        return contractCollabCheckInfoMapper.selectVoList(wrapper);
    }
}
