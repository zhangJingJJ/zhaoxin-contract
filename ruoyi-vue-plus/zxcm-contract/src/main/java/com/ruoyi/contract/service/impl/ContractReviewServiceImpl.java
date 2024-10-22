package com.ruoyi.contract.service.impl;

import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.contract.domain.ContractAuditForm;
import com.ruoyi.contract.domain.ContractChangeForm;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.ContractFulfilTask;
import com.ruoyi.contract.domain.ContractReview;
import com.ruoyi.contract.domain.bo.ContractReviewBo;
import com.ruoyi.contract.domain.vo.ContractReviewVo;
import com.ruoyi.contract.enums.AuditApplyTypeEnums;
import com.ruoyi.contract.enums.ChangeEnums;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.mapper.ContractAuditFormMapper;
import com.ruoyi.contract.mapper.ContractChangeFormMapper;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.mapper.ContractReviewMapper;
import com.ruoyi.contract.service.IContractChangeFormService;
import com.ruoyi.contract.service.IContractFulfilTaskService;
import com.ruoyi.contract.service.IContractReviewService;
import com.ruoyi.event.ChangeStatusChangeEvent;
import com.ruoyi.event.ContractEvent;
import com.ruoyi.event.ContractEventEnum;
import com.ruoyi.notify.util.PushNotifyUtil;
import com.ruoyi.system.mapper.SysUserMapper;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

/**
 * 合同复核Service业务层处理
 *
 * @author xiaolei
 * @date 2022-10-05
 */
@RequiredArgsConstructor
@Service
public class ContractReviewServiceImpl implements IContractReviewService {

    private final ContractReviewMapper baseMapper;
    private final ContractDraftMapper contractDraftMapper;
    @Autowired
    private PushNotifyUtil pushNotifyUtil;
    @Autowired
    private SysUserMapper sysUserMapper;
    private final ContractChangeFormMapper contractChangeFormMapper;
    private final IContractChangeFormService contractChangeFormService;
    private final IContractFulfilTaskService contractFulfilTaskService;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    private final ContractAuditFormMapper contractAuditFormMapper;

    /**
     * 查询合同复核
     */
    @Override
    public ContractReviewVo queryById(String id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询合同复核列表
     */
    @Override
    public TableDataInfo<ContractReviewVo> queryPageList(ContractReviewBo bo, PageQuery pageQuery) {

        QueryWrapper<ContractReview> lqw = Wrappers.query();
        lqw.eq(StringUtils.isNotEmpty(bo.getContractName()), "contract.contract_name", bo.getContractName());
        lqw.eq(StringUtils.isNotEmpty(bo.getContractCode()), "contract.contract_code", bo.getContractCode());
        lqw.eq("a.take_effect_status", ContractReview.TAKE_EFFECT_STATUS_Y);
        lqw.eq(StringUtils.isNotEmpty(bo.getChangeCode()), "form.CHANGE_CODE", bo.getChangeCode());

        if (ContractReview.APPLY_TYPE_CONTRACT.equals(bo.getApplyType())) {
            lqw.eq("a.apply_type", ContractReview.APPLY_TYPE_CONTRACT);
        } else if (ContractReview.APPLY_TYPE_CHANGE.equals(bo.getApplyType())) {
            lqw.eq("a.apply_type", ContractReview.APPLY_TYPE_CHANGE);
        }
        if (StringUtils.isNotEmpty(bo.getSearchKey())) {
            lqw.and(queryWrapper -> queryWrapper.like("contract.contract_code", bo.getSearchKey()).or()
                .like("contract.contract_name", bo.getSearchKey()));
        }

        lqw.eq("a.del_flag", "0");
        lqw.orderByDesc("a.create_time");

        Page<ContractReviewVo> result = baseMapper.getListJoinContract(pageQuery.build(), lqw);

        return TableDataInfo.build(result);
    }

    /**
     * 查询合同复核列表
     */
    @Override
    public List<ContractReviewVo> queryList(ContractReviewBo bo) {
        LambdaQueryWrapper<ContractReview> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ContractReview> buildQueryWrapper(ContractReviewBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ContractReview> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getContractDraftId()), ContractReview::getContractDraftId,
            bo.getContractDraftId());
        lqw.eq(bo.getApplyReviewTime() != null, ContractReview::getApplyReviewTime, bo.getApplyReviewTime());
        lqw.eq(StringUtils.isNotBlank(bo.getApplyType()), ContractReview::getApplyType, bo.getApplyType());
        lqw.eq(StringUtils.isNotBlank(bo.getTakeEffectStatus()), ContractReview::getTakeEffectStatus,
            bo.getTakeEffectStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getReviewApplicant()), ContractReview::getReviewApplicant,
            bo.getReviewApplicant());
        lqw.eq(StringUtils.isNotBlank(bo.getReviewSignStatus()), ContractReview::getReviewSignStatus,
            bo.getReviewSignStatus());
        lqw.eq(bo.getUploadSealTime() != null, ContractReview::getUploadSealTime, bo.getUploadSealTime());
        lqw.eq(StringUtils.isNotBlank(bo.getReviewerId()), ContractReview::getReviewerId, bo.getReviewerId());
        lqw.eq(bo.getReviewTime() != null, ContractReview::getReviewTime, bo.getReviewTime());
        lqw.eq(bo.getContractEffectiveTime() != null, ContractReview::getContractEffectiveTime,
            bo.getContractEffectiveTime());
        lqw.eq(bo.getContractEndTime() != null, ContractReview::getContractEndTime, bo.getContractEndTime());
        lqw.eq(StringUtils.isNotBlank(bo.getContractChargeId()), ContractReview::getContractChargeId,
            bo.getContractChargeId());
        lqw.eq(StringUtils.isNotBlank(bo.getFileGroupsId()), ContractReview::getFileGroupsId, bo.getFileGroupsId());
        lqw.eq(StringUtils.isNotBlank(bo.getRemarks()), ContractReview::getRemarks, bo.getRemarks());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ContractReview::getTenantId, bo.getTenantId());
        lqw.orderByDesc(ContractReview::getUpdateTime);
        return lqw;
    }

    /**
     * 新增合同复核
     */
    @Override
    public Boolean insertByBo(ContractReviewBo bo) {
        ContractReview add = BeanUtil.toBean(bo, ContractReview.class);
        /*
         * TODO 1、将文件组信息存储到文件表中，表示该组文件为上传的双章合同 2、拿到回传的文件组id 3、验证该合同的状态是否可进入到复核操作
         * 4、将合同生效时间、结束时间、合同负责人、初始复核状态、文件组id、上传双章合同的时间等存储到复核表中
         */

        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改合同复核
     */
    @Override
    public Boolean updateByBo(ContractReviewBo bo) {
        ContractReview update = BeanUtil.toBean(bo, ContractReview.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ContractReview entity) {
        // TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除合同复核
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    /**
     * 复核通过
     */
    @Override
    @Transactional
    public boolean reviewPass(ContractReviewBo bo) {

        ContractReview contractReview = baseMapper.selectById(bo.getId());

        if (contractReview == null) {
            throw new ServiceException("未找到对应的复核单");
        }

        if (StringUtils.isBlank(contractReview.getContractDraftId())) {
            throw new ServiceException("复核单中缺少对应的合同信息");
        }
        if (StringUtils.isBlank(contractReview.getAuditId())) {
            throw new ServiceException("复核单中缺少对应的审批单信息");
        }

        ContractDraft contractDraft = contractDraftMapper.selectById(contractReview.getContractDraftId());
        String oldChargeId = "" + contractDraft.getContractChargeId();
        String oldChargeName = contractDraft.getContractChargeName();

        String newChargeId = oldChargeId;
        String newUserName = oldChargeName;
        if (StringUtils.isNotEmpty(contractReview.getContractChargeId())) {
            newChargeId = contractReview.getContractChargeId();
            newUserName = sysUserMapper.selectById(newChargeId).getNickName();
        }

        ContractEventEnum contractEventEnum = null;
        if (ContractReview.APPLY_TYPE_CONTRACT.equals(contractReview.getApplyType())) {
            contractEventEnum = ContractEventEnum.reviewPass;
            ContractDraft contract = contractDraftMapper.selectById(contractReview.getContractDraftId());

            if (!contract.getContractStatus().equals(ContractEnums.ContractStatusEnums.signed.getIndex())) {
                throw new ServiceException("当前变更单不处于已签署的状态");
            }

            if (!contract.getContractReviewStatus().equals(ContractEnums.ReviewStatusEnums.doing.getIndex())) {
                throw new ServiceException("当前变更单不处于复核中的状态");
            }
            SysUser user = this.sysUserMapper.selectById(newChargeId);

            // 将合同的复核状态更改为“复核通过”，并维护此状态下应填充的数据
            contractDraft.setId(contractReview.getContractDraftId());
            contractDraft.setContractReviewStatus(ContractEnums.ReviewStatusEnums.success.getIndex());
            contractDraft.setContractChargeId(newChargeId);
            contractDraft.setContractChargeName(newUserName);
            contractDraft.setEffectiveTime(contractReview.getContractEffectiveTime());
            contractDraft.setEndTime(contractReview.getContractEndTime());
            contractDraft.setContractStatus(ContractEnums.ContractStatusEnums.fulfil.getIndex());
            contractDraft.setSealFilesId(Long.valueOf(contractReview.getFileGroupsId()));

            contractDraftMapper.updateById(contractDraft);

            // 复核通过后，清空审批表的审批环节和审批人信息
            ContractAuditForm form = this.contractAuditFormMapper.selectById(contract.getAuditId());
            form.setCurrentTask("");
            form.setCurrentAssignee("");
            this.contractAuditFormMapper.updateById(form);

            // 将合同下的任务修改为undo
            List<ContractFulfilTask> tasks =
                contractFulfilTaskService.getTaskByContract(Long.valueOf(contractDraft.getId()));
            for (ContractFulfilTask task : tasks) {
                if (task.getTaskStatus().equals(ContractFulfilTaskServiceImpl.STATUS_PRE)) {
                    contractFulfilTaskService.statusToUndo(task);
                }
            }

        } else if (ContractReview.APPLY_TYPE_CHANGE.equals(contractReview.getApplyType())) {
            contractEventEnum = ContractEventEnum.changeReviewPass;
            ContractChangeForm contract = contractChangeFormMapper.selectById(contractReview.getAuditId());

            if (!contract.getChangeStatus().equals(ContractEnums.ContractStatusEnums.signed.getIndex())) {
                throw new ServiceException("当前变更单不处于已签署的状态");
            }

            if (!contract.getChangeReviewStatus().equals(ContractEnums.ReviewStatusEnums.doing.getIndex())) {
                throw new ServiceException("当前变更单不处于复核中的状态");
            }

            // 变更单复核通过，将复核状态更改为“复核通过”，变更单状态更改为“履行中”
            ContractChangeForm contractChangeForm = new ContractChangeForm();
            contractChangeForm.setId(Long.valueOf(contractReview.getAuditId()));
            contractChangeForm.setChangeReviewStatus(ContractEnums.ReviewStatusEnums.success.getIndex());
            contractChangeForm.setChangeStatus(ChangeEnums.ChangeStatusEnums.done.getIndex());
            contractChangeForm.setCurrentTask("");
            contractChangeForm.setCurrentAssignee("");
            contractChangeFormService.contractChangeSuccess(contract, contractReview);
            contractChangeFormMapper.updateById(contractChangeForm);

            ChangeStatusChangeEvent event = new ChangeStatusChangeEvent(this, contract.getContractId().toString(),
                contract.getId().toString(), ChangeStatusChangeEvent.ACTION_REVIEW_SUCCESS);
            applicationEventPublisher.publishEvent(event);
        }

        // 复核通过后更改复核表的信息
        ContractReview update = new ContractReview();
        update.setId(contractReview.getId());
        update.setReviewSignStatus(ContractEnums.ReviewStatusEnums.success.getIndex());
        update.setReviewerId(LoginHelper.getUserId().toString());
        update.setReviewTime(new Date());
        update.setTakeEffectStatus(ContractReview.TAKE_EFFECT_STATUS_N);

        baseMapper.updateById(update);

        ContractEvent logEvent = new ContractEvent(this, contractReview.getContractDraftId(), contractEventEnum);
        applicationEventPublisher.publishEvent(logEvent);

        sendPassNotify(contractReview, contractDraft, oldChargeId, oldChargeName, newChargeId, newUserName);
        return true;
    }

    private void sendPassNotify(ContractReview contractReview, ContractDraft contractDraft, String oldChargeId,
        String oldChargeName, String newChargeId, String newUserName) {
        if (contractReview.getApplyType().equals(AuditApplyTypeEnums.audit.getIndex())) {
            // 合同复核 通过提醒
            Map<String, String> messageMap = new HashMap<String, String>();
            messageMap.put("contractName", contractDraft.getContractName());
            pushNotifyUtil.sendMessage("CONTRACT_RE_AUDIT_PASS", messageMap, "" + oldChargeId);

            // 合同负责人变更提醒
            if (!oldChargeId.equals(newChargeId)) {
                // 合同新的负责人和原负责人不相同，通知新负责人合同审批通过
                pushNotifyUtil.sendMessage("CONTRACT_RE_AUDIT_PASS", messageMap, "" + newChargeId);

                Map<String, String> map = new HashMap<String, String>();
                map.put("contractName", contractDraft.getContractName());
                map.put("user1", oldChargeName);
                map.put("user2", newUserName);
                pushNotifyUtil.sendMessage("CONTRACT_DIRECTOR_CHANGE", map, "" + oldChargeId);
                pushNotifyUtil.sendMessage("CONTRACT_DIRECTOR_CHANGE", map, "" + newChargeId);
            }
        } else {
            // 变更单复核 发送消息提醒
            Map<String, String> messageMap = new HashMap<String, String>();
            messageMap.put("contractName", contractDraft.getContractName());
            messageMap.put("date", DateUtils.dateTimeNow("yyyy-MM-dd HH:mm"));
            pushNotifyUtil.sendMessage("CONTRACT_CHANGE_RE_AUDIT_PASS", messageMap, "" + oldChargeId);

            // 合同负责人变更提醒
            if (!oldChargeId.equals(newChargeId)) {
                // 合同新的负责人和原负责人不相同，通知新负责人合同审批通过
                pushNotifyUtil.sendMessage("CONTRACT_RE_AUDIT_PASS", messageMap, "" + newChargeId);

                Map<String, String> map = new HashMap<String, String>();
                map.put("contractName", contractDraft.getContractName());
                map.put("user1", oldChargeName);
                map.put("user2", newUserName);
                pushNotifyUtil.sendMessage("CONTRACT_DIRECTOR_CHANGE", map, "" + oldChargeId);
                pushNotifyUtil.sendMessage("CONTRACT_DIRECTOR_CHANGE", map, "" + newChargeId);
            }
        }
    }

    /**
     * 复核不通过
     */
    @Override
    @Transactional
    public boolean reviewRefuse(ContractReviewBo bo) {
        ContractReview contractReview = baseMapper.selectById(bo.getId());

        ContractDraft contract = contractDraftMapper.selectById(contractReview.getContractDraftId());

        ContractReview update = new ContractReview();
        update.setId(bo.getId());
        update.setReviewSignStatus(ContractEnums.ReviewStatusEnums.fail.getIndex());
        update.setReviewerId(LoginHelper.getUserId().toString());
        update.setReviewTime(new Date());
        update.setTakeEffectStatus(ContractReview.TAKE_EFFECT_STATUS_N);

        // 将复核申请主记录状态变更为“复核不通过”
        baseMapper.updateById(update);

        ContractDraft contractDraft = contractDraftMapper.selectById(contractReview.getContractDraftId());
        ContractEventEnum contractEventEnum = null;
        if (ContractReview.APPLY_TYPE_CONTRACT.equals(bo.getApplyType())) {
            contractEventEnum = ContractEventEnum.reviewReject;
            if (!contract.getContractStatus().equals(ContractEnums.ContractStatusEnums.signed.getIndex())) {
                throw new ServiceException("当前合同不处于已签署的状态");
            }

            if (!contract.getContractReviewStatus().equals(ContractEnums.ReviewStatusEnums.doing.getIndex())) {
                throw new ServiceException("当前合同不处于复核中的状态");
            }

            // 将合同的复核状态更改为“复核不通过”
            contractDraft.setId(contractReview.getContractDraftId());
            contractDraft.setContractReviewStatus(ContractEnums.ReviewStatusEnums.fail.getIndex());
            contractDraftMapper.updateById(contractDraft);

            // 复核失败后，更新审批表的审批环节和审批人信息
            ContractAuditForm form = this.contractAuditFormMapper.selectById(contract.getAuditId());
            form.setCurrentTask("上传双章合同");
            form.setCurrentAssignee("草拟人");
            this.contractAuditFormMapper.updateById(form);
        } else if (ContractReview.APPLY_TYPE_CHANGE.equals(bo.getApplyType())) {
            contractEventEnum = ContractEventEnum.changeReviewReject;
            ContractChangeForm change = contractChangeFormMapper.selectById(contractReview.getAuditId());

            if (!change.getChangeStatus().equals(ContractEnums.ContractStatusEnums.signed.getIndex())) {
                throw new ServiceException("当前变更单不处于已签署的状态");
            }

            if (!change.getChangeReviewStatus().equals(ContractEnums.ReviewStatusEnums.doing.getIndex())) {
                throw new ServiceException("当前变更单不处于复核中的状态");
            }

            // 变更单复核不通过，将复核状态更改为“复核不通过”
            ContractChangeForm contractChangeForm = new ContractChangeForm();
            contractChangeForm.setId(Long.valueOf(contractReview.getAuditId()));
            contractChangeForm.setChangeReviewStatus(ContractEnums.ReviewStatusEnums.fail.getIndex());
            contractChangeForm.setCurrentTask("上传双章合同");
            contractChangeForm.setCurrentAssignee("草拟人");
            contractChangeFormMapper.updateById(contractChangeForm);
        }
        ContractEvent logEvent = new ContractEvent(this, contractReview.getContractDraftId(), contractEventEnum);
        applicationEventPublisher.publishEvent(logEvent);
        sendFailNotify(contractReview, contractDraft);
        return true;
    }

    private void sendFailNotify(ContractReview contractReview, ContractDraft contractDraft) {
        // 合同复核不通过的消息
        if (contractReview.getApplyType().equals(AuditApplyTypeEnums.audit.getIndex())) {
            Map<String, String> messageMap = new HashMap<String, String>();
            messageMap.put("contractName", contractDraft.getContractName());
            pushNotifyUtil.sendMessage("CONTRACT_RE_AUDIT_NO_PASS", messageMap,
                "" + contractDraft.getContractChargeId());
        } else {
            Map<String, String> messageMap = new HashMap<String, String>();
            messageMap.put("contractName", contractDraft.getContractName());
            messageMap.put("date", DateUtils.dateTimeNow("yyyy-MM-dd HH:mm"));
            pushNotifyUtil.sendMessage("CONTRACT_CHANGE_RE_AUDIT_NO_PASS", messageMap,
                "" + contractDraft.getContractChargeId());
        }
    }

    /**
     * 变更单负责人
     */
    @Override
    public boolean contractCharge(ContractReviewBo bo) {
        ContractReview update = new ContractReview();
        update.setId(bo.getId());
        update.setContractChargeId(bo.getContractChargeId());

        return baseMapper.updateById(update) > 0;
    }
    
    /**
     * 查询待复核的数量
     */
    @Override
    public Long getToReviewCount() {
        LambdaQueryWrapper<ContractReview> lqw = new LambdaQueryWrapper<ContractReview>();
        lqw.eq(ContractReview::getTakeEffectStatus, ContractReview.TAKE_EFFECT_STATUS_Y);
        lqw.eq(ContractReview::getDelFlag, "0");
        Long toReviewCount = baseMapper.selectCount(lqw);
        return toReviewCount;
    }
    
}
