package com.ruoyi.conf.service.impl;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.domain.CounterpartEvaluate;
import com.ruoyi.conf.domain.TContractCounterpart;
import com.ruoyi.conf.domain.bo.CounterpartEvaluateBo;
import com.ruoyi.conf.domain.vo.CounterpartEvaluateVo;
import com.ruoyi.conf.domain.vo.TContractCounterpartVo;
import com.ruoyi.conf.mapper.CounterpartEvaluateMapper;
import com.ruoyi.conf.mapper.TContractCounterpartMapper;
import com.ruoyi.conf.service.ICounterpartEvaluateService;
import com.ruoyi.conf.service.ITContractCounterpartService;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.event.ContractEvent;
import com.ruoyi.event.ContractEventEnum;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;

@Service
public class CounterpartEvaluateServiceImpl implements ICounterpartEvaluateService {

    @Autowired
    private ContractDraftMapper contractDraftMapper;

    @Autowired
    private CounterpartEvaluateMapper baseMapper;

    @Autowired
    private ITContractCounterpartService contractCounterpartService;
    @Autowired
    private TContractCounterpartMapper tContractCounterpartMapper;

    @Override
    public List<CounterpartEvaluateVo> queryList(CounterpartEvaluateBo bo) {
        LambdaQueryWrapper<CounterpartEvaluate> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    @Override
    public TableDataInfo<CounterpartEvaluateVo> queryPageList(CounterpartEvaluateBo bo, PageQuery pageQuery) {
        // LambdaQueryWrapper<CounterpartEvaluate> lqw = buildQueryWrapper(bo);
        if (bo.getCreateTimeRange() != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String startTime = sdf.format(new Date(Long.parseLong(String.valueOf(bo.getCreateTimeRange().get(0)))));
            String endTime = sdf.format(new Date(Long.parseLong(String.valueOf(bo.getCreateTimeRange().get(1)))));
            bo.setStartTime(startTime);
            bo.setEndTime(endTime);
        }

        Page<CounterpartEvaluateVo> result = baseMapper.selectAllPage(pageQuery.build(), bo);
        if (result != null && result.getSize() > 0) {
            result.getRecords().stream().forEach(k -> {
                k.setNum(baseMapper.countNum(k.getContractCounterpartId()));
            });
        }
        return TableDataInfo.build(result);
    }

    private LambdaQueryWrapper<CounterpartEvaluate> buildQueryWrapper(CounterpartEvaluateBo bo) {
        LambdaQueryWrapper<CounterpartEvaluate> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getContractCounterpartName()),
            CounterpartEvaluate::getContractCounterpartName, bo.getContractCounterpartName());
        lqw.eq(bo.getYear() != null, CounterpartEvaluate::getYear, bo.getYear());
        lqw.eq(StringUtils.isNotBlank(bo.getBusinessStatus()), CounterpartEvaluate::getBusinessStatus,
            bo.getBusinessStatus());
        if (StringUtils.equals("0", bo.getTotalRange())) {
            lqw.lt(CounterpartEvaluate::getTotal, 3);
        } else if (StringUtils.equals("1", bo.getTotalRange())) {
            lqw.ge(CounterpartEvaluate::getTotal, 3).lt(CounterpartEvaluate::getTotal, 4);
        } else if (StringUtils.equals("2", bo.getTotalRange())) {
            lqw.ge(CounterpartEvaluate::getTotal, 4);
        }
        if (bo.getCreateTimeRange() != null && bo.getCreateTimeRange().size() == 2) {
            lqw.between(CounterpartEvaluate::getCreateTime, new Date(bo.getCreateTimeRange().get(0)),
                new Date(bo.getCreateTimeRange().get(1)));
        }
        lqw.eq(bo.getStatus() != null, CounterpartEvaluate::getStatus, bo.getStatus());
        lqw.orderByDesc(CounterpartEvaluate::getCreateTime);
        return lqw;
    }

    @Transactional(rollbackFor = Exception.class)
    public Boolean updateByBo(CounterpartEvaluateBo bo) {
        CounterpartEvaluate update = BeanUtil.toBean(bo, CounterpartEvaluate.class);

        update.setStatus(1);
        update.setEvalTime(new Date());
        update.setEvalUserId(LoginHelper.getUserId() + "");
        update.setEvalUserName(LoginHelper.getLoginUser().getNickName());
        int result = baseMapper.updateById(update);

        CounterpartEvaluate newObj = this.baseMapper.selectById(update.getId());
        // 同步更新相对方的平均分
        String avg = this.baseMapper.getAvg(newObj.getContractCounterpartId().toString());
        TContractCounterpart part = tContractCounterpartMapper.selectById(newObj.getContractCounterpartId());
        part.setAverageScore(avg);
        this.tContractCounterpartMapper.updateById(part);

        return result > 0;
    }

    @EventListener
    public void saveEvaluateData(ContractEvent event) {
        if (event.getContractEventType().getIndex().equals(ContractEventEnum.reviewPass.getIndex())) {
            ContractDraft draft = contractDraftMapper.selectById(event.getContractId());
            String partners = draft.getPartners();
            JSONArray array = JSONUtil.parseArray(partners);
            for (int i = 0; i < array.size(); i++) {
                String partnerId = array.getStr(i);
                TContractCounterpartVo partner = contractCounterpartService.queryById(partnerId);

                CounterpartEvaluate ce = new CounterpartEvaluate();
                ce.setContractId(draft.getId());
                ce.setContractCounterpartId(partner.getId());
                ce.setContractCounterpartName(partner.getContractCounterpartName());
                ce.setStatus(0);
                this.baseMapper.insert(ce);
            }
        }
    }
}
