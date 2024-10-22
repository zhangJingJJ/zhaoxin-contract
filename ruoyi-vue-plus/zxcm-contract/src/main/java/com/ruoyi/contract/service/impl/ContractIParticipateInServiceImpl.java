package com.ruoyi.contract.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.service.ITContractCounterpartService;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.ContractReview;
import com.ruoyi.contract.domain.ContractSaelNotes;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.bo.ContractReviewBo;
import com.ruoyi.contract.domain.bo.ContractSaelNotesBo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.domain.vo.ContractReviewVo;
import com.ruoyi.contract.domain.vo.ContractSaelNotesVo;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.mapper.ContractReviewMapper;
import com.ruoyi.contract.mapper.ContractSaelNotesMapper;
import com.ruoyi.contract.service.IContractIParticipateInService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ContractIParticipateInServiceImpl implements IContractIParticipateInService {

    private final ContractDraftMapper draftMapper;
    private final ITContractCounterpartService iTContractCounterpartService;
    private final ContractSaelNotesMapper contractSaelNotesMapper;
    private final ContractReviewMapper cContractReviewMapper;

    /**
     * 查询我创建的合同
     */
    @Override
    public TableDataInfo<ContractDraftVo> queryPageList(ContractDraftBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ContractDraft> lqw = buildQueryWrapper(bo);

        List<String> status = new ArrayList<String>();
        status.add(ContractEnums.ContractStatusEnums.audit.getIndex());
        status.add(ContractEnums.ContractStatusEnums.signed.getIndex());
        status.add(ContractEnums.ContractStatusEnums.signing.getIndex());

        lqw.in(ContractDraft::getContractStatus, status);

        // 拟稿人为当前登录人
        lqw.eq(ContractDraft::getDrafterId, LoginHelper.getLoginUser().getUserId());
        Page<ContractDraftVo> result = draftMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    private LambdaQueryWrapper<ContractDraft> buildQueryWrapper(ContractDraftBo bo) {

        LambdaQueryWrapper<ContractDraft> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getContractName()), ContractDraft::getContractName, bo.getContractName());
        lqw.like(StringUtils.isNotBlank(bo.getContractCode()), ContractDraft::getContractCode, bo.getContractCode());
        lqw.eq(StringUtils.isNotBlank(bo.getContractType()), ContractDraft::getContractType, bo.getContractType());
        lqw.eq(StringUtils.isNotBlank(bo.getContractCollaborators()), ContractDraft::getContractCollaborators,
            bo.getContractCollaborators());
        if (bo.getCreateTimeRange() != null && bo.getCreateTimeRange().size() == 2) {
            lqw.between(ContractDraft::getCreateTime, new Date(bo.getCreateTimeRange().get(0)),
                new Date(bo.getCreateTimeRange().get(1)));
        }

        lqw.orderByDesc(ContractDraft::getUpdateTime);
        return lqw;
    }

    // /**
    // * 查询我协同的列表
    // */
    // @Override
    // public TableDataInfo<ContractDraftCoordinationVo> queryPageCoordinationList(ContractDraftCoordinationBo bo,
    // PageQuery pageQuery) {
    // QueryWrapper<ContractDraftCoordination> lqw = Wrappers.query();
    //
    // lqw.eq("a.USER_ID", LoginHelper.getLoginUser().getUserId()); //当前用户是协同人
    // lqw.like(StringUtils.isNotBlank(bo.getContractName()), "b.CONTRACT_NAME", bo.getContractName());
    //
    // if (bo.getInviteTimeRange() != null && bo.getInviteTimeRange().size() == 2) {
    // lqw.between("a.invite_time", new Date(bo.getInviteTimeRange().get(0)),
    // new Date(bo.getInviteTimeRange().get(1)));
    // }
    // List<String> contractStatus = new ArrayList<String>();
    // contractStatus.add(ContractEnums.ContractStatusEnums.audit.getIndex());
    // contractStatus.add(ContractEnums.ContractStatusEnums.signing.getIndex());
    // contractStatus.add(ContractEnums.ContractStatusEnums.signed.getIndex());
    // contractStatus.add(ContractEnums.ContractStatusEnums.fulfil.getIndex());
    // contractStatus.add(ContractEnums.ContractStatusEnums.done.getIndex());
    // contractStatus.add(ContractEnums.ContractStatusEnums.suspend.getIndex());
    // lqw.in("b.contract_status", contractStatus);
    //
    // Page<ContractDraftCoordinationVo> result =
    // contractDraftCoordinationMapper.getContractDraftCoordinationByUser(pageQuery.build(), lqw);
    //
    // for (ContractDraftCoordinationVo vo : result.getRecords()) {
    // List<String> partners = JsonUtils.parseArray(vo.getPartners(), String.class);
    // StringBuffer partnerNames = new StringBuffer();
    // for (String l : partners) {
    // if(StringUtils.isNotBlank(l)) {
    // TContractCounterpartVo contractCounterpartVo = iTContractCounterpartService.queryById(l);
    // partnerNames.append(contractCounterpartVo.getContractCounterpartName());
    // partnerNames.append("、");
    // }
    // }
    // if(StringUtils.isNotBlank(partnerNames)) {
    // vo.setPartnerNames(partnerNames.substring(0, partnerNames.length() - 1));
    // }
    // }
    // return TableDataInfo.build(result);
    // }

    /**
     * 查询我用印的列表
     */
    @Override
    public TableDataInfo<ContractSaelNotesVo> queryPageSealList(ContractSaelNotesBo bo, PageQuery pageQuery) {
        QueryWrapper<ContractSaelNotes> lqw = Wrappers.query();
        lqw.like(StringUtils.isNotEmpty(bo.getContractName()), "contract.contract_name", bo.getContractName());
        lqw.eq("a.seal_stamped_id", LoginHelper.getUserId());// 盖章人为登录人
        lqw.eq("a.del_flag", "0");
        if (bo.getCreateTimeRange() != null && bo.getCreateTimeRange().size() == 2) {
            lqw.between("a.create_time", new Date(bo.getCreateTimeRange().get(0)),
                new Date(bo.getCreateTimeRange().get(1)));
        }
        // lqw.orderByDesc("a.create_time");
        lqw.orderByDesc("a.SEAL_USE_TIME");

        Page<ContractSaelNotesVo> result = contractSaelNotesMapper.getIParticipateInSealList(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询我复核的列表
     */
    @Override
    public TableDataInfo<ContractReviewVo> queryPageReviewList(ContractReviewBo bo, PageQuery pageQuery) {
        QueryWrapper<ContractReview> lqw = Wrappers.query();
        lqw.like(StringUtils.isNotEmpty(bo.getContractName()), "contract.contract_name", bo.getContractName());
        lqw.eq(StringUtils.isNotEmpty(bo.getContractCode()), "contract.contract_code", bo.getContractCode());
        lqw.eq("a.reviewer_id", LoginHelper.getUserId());// 复核人为当前登录人
        if (bo.getUploadSealTimeRange() != null && bo.getUploadSealTimeRange().size() == 2) {
            lqw.between("a.upload_seal_time", new Date(bo.getUploadSealTimeRange().get(0)),
                new Date(bo.getUploadSealTimeRange().get(1)));
        }
        lqw.eq("a.del_flag", "0");
        lqw.orderByDesc("a.UPLOAD_SEAL_TIME");

        Page<ContractReviewVo> result = cContractReviewMapper.getIParticipateInReviewList(pageQuery.build(), lqw);

        return TableDataInfo.build(result);
    }

}
