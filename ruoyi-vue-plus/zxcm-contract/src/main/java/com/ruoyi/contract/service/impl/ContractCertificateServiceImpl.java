package com.ruoyi.contract.service.impl;

import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.validation.constraints.NotNull;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.contract.domain.ContractCertificate;
import com.ruoyi.contract.domain.ContractCertificateNotes;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.ContractSeal;
import com.ruoyi.contract.domain.bo.ContractCertificateBo;
import com.ruoyi.contract.domain.vo.ContractCertificateNotesVo;
import com.ruoyi.contract.domain.vo.ContractCertificateVo;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.mapper.ContractCertificateMapper;
import com.ruoyi.contract.mapper.ContractCertificateNotesMapper;
import com.ruoyi.contract.mapper.ContractChangeFormMapper;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.service.IContractCertificateService;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

/**
 * 合同资质申请Service业务层处理
 *
 * @author xiaolei
 * @date 2023-07-26
 */
@RequiredArgsConstructor
@Service
public class ContractCertificateServiceImpl implements IContractCertificateService {

    private final ContractCertificateMapper baseMapper;

    private final ContractCertificateNotesMapper contractCertificateNotesMapper;

    private final ContractDraftMapper contractDraftMapper;

    private final ContractChangeFormMapper contractChangeFormMapper;

    /**
     * 查询合同资质申请
     */
    @Override
    public ContractCertificateVo queryById(String ID) {
        return baseMapper.selectVoById(ID);
    }

    /**
     * 查询合同资质申请列表
     */
    @Override
    public TableDataInfo<ContractCertificateVo> queryPageList(ContractCertificateBo bo, PageQuery pageQuery) {

        QueryWrapper<ContractCertificate> lqw = Wrappers.query();
        lqw.eq(StringUtils.isNotEmpty(bo.getContractName()), "contract.contract_name", bo.getContractName());
        lqw.eq(StringUtils.isNotEmpty(bo.getChangeCode()), "seal.CHANGE_CODE", bo.getChangeCode());
        lqw.eq("a.take_effect_status", ContractSeal.TAKE_EFFECT_STATUS_Y);
        lqw.eq("a.apply_type", bo.getApplyType());
        lqw.eq("a.del_flag", "0");
        lqw.eq("notes.CERTIFICATE_SIGN_STATUS", ContractEnums.StampStatusEnums.signing.getIndex());
        lqw.eq(StringUtils.isNotEmpty(bo.getCertificateApplicantName()), "b.nick_name",
            bo.getCertificateApplicantName());
        if (bo.getContractApprovePassTime() != null && bo.getContractApprovePassTime().length == 2) {
            lqw.between("contract.contract_approve_pass_time", bo.getContractApprovePassTime()[0],
                bo.getContractApprovePassTime()[1]);
        }
        lqw.orderByDesc("a.create_time");

        Page<ContractCertificateVo> result = baseMapper.getListJoinContract(pageQuery.build(), lqw);

        return TableDataInfo.build(result);
    }

    /**
     * 查询合同资质申请列表
     */
    @Override
    public List<ContractCertificateVo> queryList(ContractCertificateBo bo) {
        LambdaQueryWrapper<ContractCertificate> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ContractCertificate> buildQueryWrapper(ContractCertificateBo bo) {
        LambdaQueryWrapper<ContractCertificate> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getContractDraftId()), ContractCertificate::getContractDraftId,
            bo.getContractDraftId());
        lqw.eq(bo.getApplyCertificateTime() != null, ContractCertificate::getApplyCertificateTime,
            bo.getApplyCertificateTime());
        lqw.eq(StringUtils.isNotBlank(bo.getApplyType()), ContractCertificate::getApplyType, bo.getApplyType());
        lqw.eq(StringUtils.isNotBlank(bo.getTakeEffectStatus()), ContractCertificate::getTakeEffectStatus,
            bo.getTakeEffectStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getCertificateApplicant()), ContractCertificate::getCertificateApplicant,
            bo.getCertificateApplicant());
        lqw.eq(StringUtils.isNotBlank(bo.getCertificateSignStatus()), ContractCertificate::getCertificateSignStatus,
            bo.getCertificateSignStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getCreateBy()), ContractCertificate::getCreateBy, bo.getCreateBy());
        lqw.eq(bo.getCreateTime() != null, ContractCertificate::getCreateTime, bo.getCreateTime());
        lqw.eq(StringUtils.isNotBlank(bo.getUpdateBy()), ContractCertificate::getUpdateBy, bo.getUpdateBy());
        lqw.eq(bo.getUpdateTime() != null, ContractCertificate::getUpdateTime, bo.getUpdateTime());
        lqw.eq(StringUtils.isNotBlank(bo.getDelFlag()), ContractCertificate::getDelFlag, bo.getDelFlag());
        lqw.eq(StringUtils.isNotBlank(bo.getAuditId()), ContractCertificate::getAuditId, bo.getAuditId());
        lqw.orderByDesc(ContractCertificate::getUpdateTime);
        return lqw;
    }

    /**
     * 新增合同资质申请
     */
    @Override
    public Boolean insertByBo(ContractCertificateBo bo) {
        ContractCertificate add = BeanUtil.toBean(bo, ContractCertificate.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改合同资质申请
     */
    @Override
    public Boolean updateByBo(ContractCertificateBo bo) {
        ContractCertificate update = BeanUtil.toBean(bo, ContractCertificate.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ContractCertificate entity) {
        // TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除合同资质申请
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    /**
     * 根据资质申请id查询用印详情
     * 
     * @param id
     * @return
     */
    @Override
    public Map<String, List<ContractCertificateNotesVo>>
        queryUseCertificateById(@NotNull(message = "主键不能为空") String id) {

        QueryWrapper<ContractCertificateNotes> lqwMy = Wrappers.query();
        lqwMy.eq("a.contract_certificate_id", id);
        lqwMy.eq("a.del_flag", "0");

        List<ContractCertificateNotesVo> resultMy =
            contractCertificateNotesMapper.getCertificateNotesListJoinContract(lqwMy);

        Map<String, List<ContractCertificateNotesVo>> map = new HashMap<String, List<ContractCertificateNotesVo>>();
        map.put("my", resultMy);

        return map;
    }

    /**
     * 资质申请-确认签署
     */
    @Override
    @Transactional
    public Boolean certificateRegisterPass(ContractCertificateBo bo) {

        ContractCertificate contractCertificate = baseMapper.selectById(bo.getId());

        ContractDraft contract = contractDraftMapper.selectById(contractCertificate.getContractDraftId());

        // if(ContractSeal.APPLY_TYPE_CONTRACT.equals(contractCertificate.getApplyType())) {
        // if (!contract.getContractStatus().equals(ContractEnums.ContractStatusEnums.signing.getIndex())) {
        // throw new ServiceException("当前合同不处于待签署的状态");
        // }
        //
        // if (!contract.getContractStampedStatus().equals(ContractEnums.StampStatusEnums.signing.getIndex())) {
        // throw new ServiceException("当前合同不处于盖章中的状态");
        // }
        // }

        ContractCertificateNotes contractCertificateNotes = new ContractCertificateNotes();
        contractCertificateNotes.setCertificateSignStatus(ContractEnums.StampStatusEnums.pass.getIndex());
        contractCertificateNotes.setCertificateUseTime(new Date());

        LambdaQueryWrapper<ContractCertificateNotes> lqw = Wrappers.lambdaQuery();
        lqw.eq(ContractCertificateNotes::getContractCertificateId, bo.getId());

        contractCertificateNotesMapper.update(contractCertificateNotes, lqw);

        LambdaQueryWrapper<ContractCertificateNotes> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(ContractCertificateNotes::getContractCertificateId, bo.getId());

        List<ContractCertificateNotesVo> list = contractCertificateNotesMapper.selectVoList(wrapper);

        // 通过资质申请查找到对应的用印申请信息，用于判断是否完成流程，决定是否更新合同和审批表数据 start
        // LambdaQueryWrapper<ContractSeal> qw = Wrappers.lambdaQuery();
        // qw.eq(ContractSeal::getAuditId,contractCertificate.getAuditId());
        // qw.eq(ContractSeal::getTakeEffectStatus, ContractSeal.TAKE_EFFECT_STATUS_Y);
        //
        // ContractSeal contractSeal = contractSealMapper.selectOne(qw);
        //
        // LambdaQueryWrapper<ContractSaelNotes> queryWrapper = Wrappers.lambdaQuery();
        // queryWrapper.eq(ContractSaelNotes::getContractSealId, contractSeal.getId());
        //
        // List<ContractSaelNotes> ccf = contractSaelNotesMapper.selectList(queryWrapper);
        // 通过资质申请查找到对应的用印申请信息，用于判断是否完成流程，觉得是否更新合同和审批表数据 end

        // 该用印&资质申请中，所有用印记录都已“确认签署”
        Boolean allPass = true;
        for (ContractCertificateNotesVo vo : list) {
            if (!ContractEnums.StampStatusEnums.pass.getIndex().equals(vo.getCertificateSignStatus())) {
                allPass = false;
                break;
            }
        }

        // for(ContractSaelNotes contractSaelNotes:ccf) {
        // if(!ContractEnums.StampStatusEnums.pass.getIndex().equals(contractSaelNotes.getSealSignStatus())) {
        // allPass = false;
        // break;
        // }
        // }

        if (allPass) {
            ContractCertificate update = new ContractCertificate();
            update.setId(bo.getId());
            update.setCertificateSignStatus(ContractEnums.StampStatusEnums.pass.getIndex());
            update.setTakeEffectStatus(ContractSeal.TAKE_EFFECT_STATUS_N);
            // 将资质申请主记录状态变更为“签署完成”
            baseMapper.updateById(update);

            // if(ContractSeal.APPLY_TYPE_CONTRACT.equals(contractCertificate.getApplyType())) {
            // //将合同的印章状态更改为“签署完成”
            // ContractDraft contractDraft =
            // this.contractDraftMapper.selectById(contractCertificate.getContractDraftId());
            // contractDraft.setId(contractCertificate.getContractDraftId());
            // contractDraft.setContractStampedStatus(ContractEnums.StampStatusEnums.pass.getIndex());
            // contractDraft.setContractStampedTime(new Date());
            // contractDraftMapper.updateById(contractDraft);
            // } else if(ContractSeal.APPLY_TYPE_CHANGE.equals(contractCertificate.getApplyType())) {
            // if(StringUtils.isBlank(contractCertificate.getAuditId())) {
            // throw new ServiceException("找不到对应的审批单");
            // }
            // ContractChangeForm contractChangeForm = new ContractChangeForm();
            // contractChangeForm.setId(Long.valueOf(contractCertificate.getAuditId()));
            // contractChangeForm.setChangeStampStatus(ContractEnums.StampStatusEnums.pass.getIndex());
            // contractChangeFormMapper.updateById(contractChangeForm);
            // }

        }

        return true;
    }

    /**
     * 资质申请-拒绝签署
     * 
     * @param bo
     * @return
     */
    @Override
    @Transactional
    public Boolean certificateRegisterRefuse(ContractCertificateBo bo) {

        ContractCertificate contractCertificate = baseMapper.selectById(bo.getId());

        ContractDraft contract = contractDraftMapper.selectById(contractCertificate.getContractDraftId());

        // 资质申请审批不影响合同流程状态的变化
        // if(ContractSeal.APPLY_TYPE_CONTRACT.equals(contractCertificate.getApplyType())) {
        // if (!contract.getContractStatus().equals(ContractEnums.ContractStatusEnums.signing.getIndex())) {
        // throw new ServiceException("当前合同不处于待签署的状态");
        // }
        //
        // if (!contract.getContractStampedStatus().equals(ContractEnums.StampStatusEnums.signing.getIndex())) {
        // throw new ServiceException("当前合同不处于盖章中的状态");
        // }
        // }

        ContractCertificate update = new ContractCertificate();
        update.setId(bo.getId());
        update.setCertificateSignStatus(ContractEnums.StampStatusEnums.refuse.getIndex());
        update.setTakeEffectStatus(ContractSeal.TAKE_EFFECT_STATUS_N);

        ContractCertificateNotes contractCertificateNotes = new ContractCertificateNotes();
        contractCertificateNotes.setCertificateSignStatus(ContractEnums.StampStatusEnums.refuse.getIndex());
        contractCertificateNotes.setCertificateUseTime(new Date());
        contractCertificateNotes.setCertificateSignRefuseReason(bo.getSealSignRefuseReason());

        LambdaQueryWrapper<ContractCertificateNotes> lqw = Wrappers.lambdaQuery();
        lqw.eq(ContractCertificateNotes::getContractCertificateId, bo.getId());

        contractCertificateNotesMapper.update(contractCertificateNotes, lqw);

        LambdaQueryWrapper<ContractCertificateNotes> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(ContractCertificateNotes::getContractCertificateId, bo.getId());

        // 将资质申请主记录状态变更为“拒绝签署”
        baseMapper.updateById(update);

        // if(ContractSeal.APPLY_TYPE_CONTRACT.equals(contractCertificate.getApplyType())) {
        // //将合同的资质申请状态更改为“拒绝签署”
        // ContractDraft contractDraft = this.contractDraftMapper.selectById(contractCertificate.getContractDraftId());
        // contractDraft.setId(contractCertificate.getContractDraftId());
        // contractDraft.setContractStampedStatus(ContractEnums.StampStatusEnums.refuse.getIndex());
        // contractDraftMapper.updateById(contractDraft);
        // } else if(ContractSeal.APPLY_TYPE_CHANGE.equals(contractCertificate.getApplyType())) {
        // if(StringUtils.isBlank(contractCertificate.getAuditId())) {
        // throw new ServiceException("找不到对应的审批单");
        // }
        // ContractChangeForm contractChangeForm = new ContractChangeForm();
        // contractChangeForm.setId(Long.valueOf(contractCertificate.getAuditId()));
        // contractChangeForm.setChangeStampStatus(ContractEnums.StampStatusEnums.refuse.getIndex());
        // contractChangeFormMapper.updateById(contractChangeForm);
        // }

        return true;
    }
}
