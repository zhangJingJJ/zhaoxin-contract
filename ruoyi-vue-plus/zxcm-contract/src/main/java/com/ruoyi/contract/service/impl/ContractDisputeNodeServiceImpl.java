package com.ruoyi.contract.service.impl;

import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.contract.domain.ContractAuditForm;
import com.ruoyi.contract.domain.ContractDisputeNode;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.bo.ContractDisputeNodeBo;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.vo.ContractAuditFormVo;
import com.ruoyi.contract.domain.vo.ContractDisputeNodeVo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.mapper.ContractAuditFormMapper;
import com.ruoyi.contract.mapper.ContractDisputeNodeMapper;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.service.IContractDisputeNodeService;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

/**
 * 纠纷节点登记Service业务层处理
 *
 * @author xiaolei
 * @date 2022-08-19
 */
@RequiredArgsConstructor
@Service
public class ContractDisputeNodeServiceImpl implements IContractDisputeNodeService {

    private final ContractDisputeNodeMapper baseMapper;

    @Autowired
    private ContractDraftMapper contractDraftMapper;

    @Autowired
    private ContractAuditFormMapper contractAuditFormMapper;

    /**
     * 查询纠纷节点登记
     */
    @Override
    public ContractDisputeNodeVo queryById(Long id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询纠纷节点登记列表
     */
    @Override
    public TableDataInfo<ContractDisputeNodeVo> queryPageList(ContractDisputeNodeBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ContractDisputeNode> lqw = buildQueryWrapper(bo);
        Page<ContractDisputeNodeVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询纠纷节点登记列表
     */
    @Override
    public List<ContractDisputeNodeVo> queryList(ContractDisputeNodeBo bo) {
        LambdaQueryWrapper<ContractDisputeNode> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ContractDisputeNode> buildQueryWrapper(ContractDisputeNodeBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ContractDisputeNode> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getName()), ContractDisputeNode::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getContractDraftId()), ContractDisputeNode::getContractDraftId,
            bo.getContractDraftId());
        lqw.orderByDesc(ContractDisputeNode::getUpdateTime);
        return lqw;
    }

    /**
     * 新增纠纷节点登记
     */
    @Override
    public Boolean insertByBo(ContractDisputeNodeBo bo) {
        ContractDisputeNode add = BeanUtil.toBean(bo, ContractDisputeNode.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(Long.valueOf(add.getId()));
        }
        return flag;
    }

    /**
     * 修改纠纷节点登记
     */
    @Override
    public Boolean updateByBo(ContractDisputeNodeBo bo) {
        ContractDisputeNode update = BeanUtil.toBean(bo, ContractDisputeNode.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ContractDisputeNode entity) {
        // TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除纠纷节点登记
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    @Override
    @Transactional
    public Boolean updateContractDispute(ContractDraftBo bo) {
        ContractDraft update = contractDraftMapper.selectById(bo.getId());
        update.setContractDisputeStatus("1");
        update.setContractDisputesReason(bo.getContractDisputesReason());
        update.setDisputesRegisterTime(new Date());
        update.setDisputesRegistrantId(LoginHelper.getUserId().toString());
        update.setDisputeRegistrantName(LoginHelper.getUsername());
        return contractDraftMapper.updateById(update) > 0;
    }

    @Override
    @Transactional
    public Boolean deleteContractDispute(String id) {
        ContractDraft draft = this.contractDraftMapper.selectById(id);
        draft.setId(id);
        draft.setContractDisputeStatus("0");
        draft.setDisputesRegisterTime(null);
        draft.setDisputesRegistrantId(null);
        draft.setDisputeRegistrantName(null);
        draft.setContractDisputesReason(null);
        // 删除节点列表
        LambdaQueryWrapper<ContractDisputeNode> lqw = Wrappers.lambdaQuery();
        lqw.eq(ContractDisputeNode::getContractDraftId, id);
        this.baseMapper.delete(lqw);
        return contractDraftMapper.updateById(draft) > 0;
    }

    @Override
    public TableDataInfo<ContractDraftVo> queryForDisputeList(ContractDraftBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ContractDraft> lqw = Wrappers.lambdaQuery();
        List<String> status = Arrays.asList("6", "7", "8");
        lqw.in(ContractDraft::getContractStatus, status);
        lqw.like(StringUtils.isNotBlank(bo.getContractName()), ContractDraft::getContractName, bo.getContractName());
        lqw.like(StringUtils.isNotBlank(bo.getContractCode()), ContractDraft::getContractCode, bo.getContractCode());
        lqw.eq(StringUtils.isNotBlank(bo.getContractDisputeStatus()), ContractDraft::getContractDisputeStatus,
            bo.getContractDisputeStatus());
        Page<ContractDraftVo> result = contractDraftMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public ContractDraftVo getContractDraft(String id) {
        ContractDraftVo vo = contractDraftMapper.selectVoById(id);

        LambdaQueryWrapper<ContractAuditForm> lqw = Wrappers.lambdaQuery();
        lqw.eq(ContractAuditForm::getContractId, id);
        List<ContractAuditFormVo> list = contractAuditFormMapper.selectVoList(lqw);
        if (list != null && list.size() > 0) {
            ContractAuditFormVo formVo = list.get(0);
            vo.setPartnerNames(formVo.getPartnerNames());
        }
        return vo;
    }
}
