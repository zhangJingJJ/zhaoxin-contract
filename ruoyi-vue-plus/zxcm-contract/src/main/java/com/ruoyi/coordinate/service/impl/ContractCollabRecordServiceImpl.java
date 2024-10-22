package com.ruoyi.coordinate.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.coordinate.domain.ContractCollabRecord;
import com.ruoyi.coordinate.domain.vo.ContractCollabRecordVo;
import com.ruoyi.coordinate.mapper.ContractCollabRecordMapper;
import com.ruoyi.coordinate.service.IContractCollabRecordService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ContractCollabRecordServiceImpl implements IContractCollabRecordService {

    private final ContractCollabRecordMapper contractCollabRecordMapper;

    @Override
    public List<ContractCollabRecordVo> listByBo(String contractId) {
        LambdaQueryWrapper<ContractCollabRecord> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(ContractCollabRecord::getContractId, contractId);
        wrapper.orderByAsc(ContractCollabRecord::getCreateTime);
        return contractCollabRecordMapper.selectVoList(wrapper);
    }
}
