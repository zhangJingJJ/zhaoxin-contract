package com.ruoyi.contract.service.impl;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.contract.domain.ContractSaelNotes;
import com.ruoyi.contract.domain.bo.ContractSaelNotesBo;
import com.ruoyi.contract.domain.vo.ContractSaelNotesVo;
import com.ruoyi.contract.mapper.ContractSaelNotesMapper;
import com.ruoyi.contract.service.IContractSaelNotesService;
import com.ruoyi.framework.event.DataDeleteEvent;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

/**
 * 合同用印记录Service业务层处理
 *
 * @author 风轻云淡
 * @date 2022-09-07
 */
@RequiredArgsConstructor
@Service
public class ContractSaelNotesServiceImpl implements IContractSaelNotesService {

    private final ContractSaelNotesMapper baseMapper;

    /**
     * 查询合同用印记录
     */
    @Override
    public ContractSaelNotesVo queryById(String id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询合同用印记录列表
     */
    @Override
    public TableDataInfo<ContractSaelNotesVo> queryPageList(ContractSaelNotesBo bo, PageQuery pageQuery) {

        QueryWrapper<ContractSaelNotes> lqw = Wrappers.query();
        lqw.like(StringUtils.isNotEmpty(bo.getContractName()), "contract.contract_name", bo.getContractName());
        lqw.like(StringUtils.isNotEmpty(bo.getContractCode()), "contract.contract_code", bo.getContractCode());
        lqw.eq("a.del_flag", "0");
        lqw.orderByDesc("a.seal_use_time");

        Page<ContractSaelNotesVo> result = baseMapper.getListJoinContract(pageQuery.build(), lqw);

        return TableDataInfo.build(result);
    }

    /**
     * 查询合同用印记录列表
     */
    @Override
    public List<ContractSaelNotesVo> queryList(ContractSaelNotesBo bo) {

        QueryWrapper<ContractSaelNotes> lqw = Wrappers.query();
        lqw.like(StringUtils.isNotEmpty(bo.getContractName()), "contract.contract_name", bo.getContractName());
        lqw.like(StringUtils.isNotEmpty(bo.getContractCode()), "contract.contract_code", bo.getContractCode());
        lqw.eq("a.del_flag", "0");
        lqw.orderByDesc("a.contract_seal_id");

        return baseMapper.getListJoinContractForExport(lqw);
    }

    private LambdaQueryWrapper<ContractSaelNotes> buildQueryWrapper(ContractSaelNotesBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ContractSaelNotes> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getContractDraftId()), ContractSaelNotes::getContractDraftId,
            bo.getContractDraftId());
        lqw.eq(StringUtils.isNotBlank(bo.getContractSealId()), ContractSaelNotes::getContractSealId,
            bo.getContractSealId());
        lqw.eq(StringUtils.isNotBlank(bo.getConfSealId()), ContractSaelNotes::getConfSealId, bo.getConfSealId());
        lqw.eq(bo.getSealUseTime() != null, ContractSaelNotes::getSealUseTime, bo.getSealUseTime());
        lqw.eq(StringUtils.isNotBlank(bo.getSealSignStatus()), ContractSaelNotes::getSealSignStatus,
            bo.getSealSignStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getSealSignRefuseReason()), ContractSaelNotes::getSealSignRefuseReason,
            bo.getSealSignRefuseReason());
        lqw.like(StringUtils.isNotBlank(bo.getSigningSubjectName()), ContractSaelNotes::getSigningSubjectName,
            bo.getSigningSubjectName());
        lqw.eq(StringUtils.isNotBlank(bo.getSigningSubjectId()), ContractSaelNotes::getSigningSubjectId,
            bo.getSigningSubjectId());
        lqw.like(StringUtils.isNotBlank(bo.getSealApplicantName()), ContractSaelNotes::getSealApplicantName,
            bo.getSealApplicantName());
        lqw.eq(StringUtils.isNotBlank(bo.getSealApplicantId()), ContractSaelNotes::getSealApplicantId,
            bo.getSealApplicantId());
        lqw.eq(StringUtils.isNotBlank(bo.getRemarks()), ContractSaelNotes::getRemarks, bo.getRemarks());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ContractSaelNotes::getTenantId, bo.getTenantId());
        lqw.orderByDesc(ContractSaelNotes::getUpdateTime);
        return lqw;
    }

    /**
     * 新增合同用印记录
     */
    @Override
    public Boolean insertByBo(ContractSaelNotesBo bo) {
        ContractSaelNotes add = BeanUtil.toBean(bo, ContractSaelNotes.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改合同用印记录
     */
    @Override
    public Boolean updateByBo(ContractSaelNotesBo bo) {
        ContractSaelNotes update = BeanUtil.toBean(bo, ContractSaelNotes.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ContractSaelNotes entity) {}

    /**
     * 批量删除合同用印记录
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    @EventListener
    public void deleteDataListener(DataDeleteEvent event) {
        if (event.getTable().equals(DataDeleteEvent.TABLE_SEAL)) {
            LambdaQueryWrapper<ContractSaelNotes> lqw = Wrappers.lambdaQuery();
            lqw.eq(ContractSaelNotes::getConfSealId, event.getId());
            long count = this.baseMapper.selectCount(lqw);
            if (count > 0) {
                throw new ServiceException("删除失败！该印章已经被使用");
            }
        }
    }
}
