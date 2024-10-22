package com.ruoyi.contract.service.impl;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.contract.domain.ContractCertificateNotes;
import com.ruoyi.contract.domain.bo.ContractCertificateNotesBo;
import com.ruoyi.contract.domain.vo.ContractCertificateNotesVo;
import com.ruoyi.contract.mapper.ContractCertificateNotesMapper;
import com.ruoyi.contract.service.IContractCertificateNotesService;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

/**
 * 资质申请记录Service业务层处理
 *
 * @author xiaolei
 * @date 2023-07-26
 */
@RequiredArgsConstructor
@Service
public class ContractCertificateNotesServiceImpl implements IContractCertificateNotesService {

    private final ContractCertificateNotesMapper baseMapper;

    /**
     * 查询资质申请记录
     */
    @Override
    public ContractCertificateNotesVo queryById(String ID) {
        return baseMapper.selectVoById(ID);
    }

    /**
     * 查询资质申请记录列表
     */
    @Override
    public TableDataInfo<ContractCertificateNotesVo> queryPageList(ContractCertificateNotesBo bo, PageQuery pageQuery) {

        QueryWrapper<ContractCertificateNotes> lqw = Wrappers.query();
        lqw.like(StringUtils.isNotEmpty(bo.getContractName()), "contract.contract_name", bo.getContractName());
        lqw.like(StringUtils.isNotEmpty(bo.getContractCode()), "contract.contract_code", bo.getContractCode());
        lqw.eq("a.del_flag", "0");
        lqw.orderByDesc("a.certificate_use_time");

        Page<ContractCertificateNotesVo> result = baseMapper.getListJoinContract(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询资质申请记录列表
     */
    @Override
    public List<ContractCertificateNotesVo> queryList(ContractCertificateNotesBo bo) {

        QueryWrapper<ContractCertificateNotes> lqw = Wrappers.query();
        lqw.like(StringUtils.isNotEmpty(bo.getContractName()), "contract.contract_name", bo.getContractName());
        lqw.like(StringUtils.isNotEmpty(bo.getContractCode()), "contract.contract_code", bo.getContractCode());
        lqw.eq("a.del_flag", "0");
        lqw.orderByDesc("a.contract_certificate_id");

        return baseMapper.getListJoinContractForExport(lqw);
    }

    private LambdaQueryWrapper<ContractCertificateNotes> buildQueryWrapper(ContractCertificateNotesBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ContractCertificateNotes> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getContractDraftId()), ContractCertificateNotes::getContractDraftId,
            bo.getContractDraftId());
        lqw.eq(StringUtils.isNotBlank(bo.getContractCertificateId()),
            ContractCertificateNotes::getContractCertificateId, bo.getContractCertificateId());
        lqw.eq(StringUtils.isNotBlank(bo.getCertificateType()), ContractCertificateNotes::getCertificateType,
            bo.getCertificateType());
        lqw.eq(bo.getCertificateUseTime() != null, ContractCertificateNotes::getCertificateUseTime,
            bo.getCertificateUseTime());
        lqw.eq(StringUtils.isNotBlank(bo.getCertificateSignStatus()),
            ContractCertificateNotes::getCertificateSignStatus, bo.getCertificateSignStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getCertificateSignRefuseReason()),
            ContractCertificateNotes::getCertificateSignRefuseReason, bo.getCertificateSignRefuseReason());
        lqw.like(StringUtils.isNotBlank(bo.getSigningSubjectName()), ContractCertificateNotes::getSigningSubjectName,
            bo.getSigningSubjectName());
        lqw.eq(StringUtils.isNotBlank(bo.getSigningSubjectId()), ContractCertificateNotes::getSigningSubjectId,
            bo.getSigningSubjectId());
        lqw.like(StringUtils.isNotBlank(bo.getCertificateApplicantName()),
            ContractCertificateNotes::getCertificateApplicantName, bo.getCertificateApplicantName());
        lqw.eq(StringUtils.isNotBlank(bo.getCertificateApplicantId()),
            ContractCertificateNotes::getCertificateApplicantId, bo.getCertificateApplicantId());
        lqw.eq(StringUtils.isNotBlank(bo.getCreateBy()), ContractCertificateNotes::getCreateBy, bo.getCreateBy());
        lqw.eq(bo.getCreateTime() != null, ContractCertificateNotes::getCreateTime, bo.getCreateTime());
        lqw.eq(StringUtils.isNotBlank(bo.getUpdateBy()), ContractCertificateNotes::getUpdateBy, bo.getUpdateBy());
        lqw.eq(bo.getUpdateTime() != null, ContractCertificateNotes::getUpdateTime, bo.getUpdateTime());
        lqw.eq(StringUtils.isNotBlank(bo.getSealStampedId()), ContractCertificateNotes::getSealStampedId,
            bo.getSealStampedId());
        lqw.eq(StringUtils.isNotBlank(bo.getApplyType()), ContractCertificateNotes::getApplyType, bo.getApplyType());
        lqw.orderByDesc(ContractCertificateNotes::getUpdateTime);
        return lqw;
    }

    /**
     * 新增资质申请记录
     */
    @Override
    public Boolean insertByBo(ContractCertificateNotesBo bo) {
        ContractCertificateNotes add = BeanUtil.toBean(bo, ContractCertificateNotes.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setID(add.getId());
        }
        return flag;
    }

    /**
     * 修改资质申请记录
     */
    @Override
    public Boolean updateByBo(ContractCertificateNotesBo bo) {
        ContractCertificateNotes update = BeanUtil.toBean(bo, ContractCertificateNotes.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ContractCertificateNotes entity) {
        // TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除资质申请记录
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
