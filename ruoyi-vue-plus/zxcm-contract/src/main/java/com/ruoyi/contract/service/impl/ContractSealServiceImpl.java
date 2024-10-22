package com.ruoyi.contract.service.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.alibaba.fastjson.JSONArray;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.google.gson.Gson;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.JsonUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.domain.vo.TSigningSubjectVo;
import com.ruoyi.conf.service.ITSigningSubjectService;
import com.ruoyi.contract.domain.ContractAuditForm;
import com.ruoyi.contract.domain.ContractChangeForm;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.ContractSaelNotes;
import com.ruoyi.contract.domain.ContractSeal;
import com.ruoyi.contract.domain.bo.ContractSealBo;
import com.ruoyi.contract.domain.vo.ContractSaelNotesVo;
import com.ruoyi.contract.domain.vo.ContractSealVo;
import com.ruoyi.contract.enums.AuditApplyTypeEnums;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.mapper.ContractAuditFormMapper;
import com.ruoyi.contract.mapper.ContractChangeFormMapper;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.mapper.ContractSaelNotesMapper;
import com.ruoyi.contract.mapper.ContractSealMapper;
import com.ruoyi.contract.model.ContractDetailSealModel;
import com.ruoyi.contract.model.ContractDetailSealNotesModel;
import com.ruoyi.contract.model.ContractUseSealNotesModel;
import com.ruoyi.contract.service.IContractDraftService;
import com.ruoyi.contract.service.IContractSealService;
import com.ruoyi.event.ChangeSealHeadEvent;
import com.ruoyi.event.ChangeStatusChangeEvent;
import com.ruoyi.event.ContractEvent;
import com.ruoyi.event.ContractEventEnum;
import com.ruoyi.notify.util.PushNotifyUtil;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

/**
 * 用印管理Service业务层处理
 *
 * @author 风轻云淡
 * @date 2022-09-07
 */
@RequiredArgsConstructor
@Service
public class ContractSealServiceImpl implements IContractSealService {
    private final ContractSealMapper baseMapper;
    private final ContractSaelNotesMapper contractSaelNotesMapper;
    private final ContractDraftMapper contractDraftMapper;
    private final ContractChangeFormMapper contractChangeFormMapper;
    private final ITSigningSubjectService iTSigningSubjectService;
    @Autowired
    private PushNotifyUtil pushNotifyUtil;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    @Autowired
    private ContractAuditFormMapper contractAuditFormMapper;
    @Autowired
    private IContractDraftService contractDraftService;

    /**
     * 查询用印管理
     */
    @Override
    public ContractSealVo queryById(String id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询用印管理列表
     */
    @Override
    public TableDataInfo<ContractSealVo> queryPageList(ContractSealBo bo, PageQuery pageQuery) {

        QueryWrapper<ContractSeal> lqw = Wrappers.query();
        lqw.eq(StringUtils.isNotEmpty(bo.getContractName()), "contract.contract_name", bo.getContractName());
        lqw.eq(StringUtils.isNotEmpty(bo.getChangeCode()), "seal.CHANGE_CODE", bo.getChangeCode());
        lqw.eq("a.take_effect_status", ContractSeal.TAKE_EFFECT_STATUS_Y);
        lqw.eq(StringUtils.isNotEmpty(bo.getApplyType()), "a.apply_type", bo.getApplyType());
        lqw.eq("a.del_flag", "0");
        lqw.eq(StringUtils.isNotEmpty(bo.getSealApplicantName()), "b.nick_name", bo.getSealApplicantName());
        if (bo.getContractApprovePassTime() != null && bo.getContractApprovePassTime().length == 2) {
            lqw.between("contract.contract_approve_pass_time", bo.getContractApprovePassTime()[0],
                bo.getContractApprovePassTime()[1]);
        }
        // lqw.eq("notes.SEAL_STAMPED_ID", LoginHelper.getUserId()); 走数据权限
        lqw.eq("notes.SEAL_SIGN_STATUS", ContractEnums.StampStatusEnums.signing.getIndex());
        if (StringUtils.isNotEmpty(bo.getSearchKey())) {
            lqw.and(queryWrapper -> queryWrapper.like("contract.contract_code", bo.getSearchKey()).or()
                .like("contract.contract_name", bo.getSearchKey()));
        }

        lqw.orderByDesc("a.create_time");

        Page<ContractSealVo> result = baseMapper.getListJoinContract(pageQuery.build(), lqw);

        return TableDataInfo.build(result);
    }

    /**
     * 查询变更用印列表
     */
    @Override
    public TableDataInfo<ContractSealVo> queryChangePageList(ContractSealBo bo, PageQuery pageQuery) {

        QueryWrapper<ContractSeal> lqw = Wrappers.query();
        lqw.eq(StringUtils.isNotEmpty(bo.getContractName()), "contract.contract_name", bo.getContractName());
        lqw.eq(StringUtils.isNotEmpty(bo.getChangeCode()), "seal.CHANGE_CODE", bo.getChangeCode());
        lqw.eq("a.take_effect_status", ContractSeal.TAKE_EFFECT_STATUS_Y);
        lqw.eq("a.apply_type", bo.getApplyType());
        lqw.eq("a.del_flag", "0");
        lqw.eq(StringUtils.isNotEmpty(bo.getSealApplicantName()), "b.nick_name", bo.getSealApplicantName());
        if (bo.getContractApprovePassTime() != null && bo.getContractApprovePassTime().length == 2) {
            lqw.between("changeForm.audit_time", bo.getContractApprovePassTime()[0],
                bo.getContractApprovePassTime()[1]);
        }
        // lqw.eq("notes.SEAL_STAMPED_ID", LoginHelper.getUserId()); 走数据权限
        lqw.eq("notes.SEAL_SIGN_STATUS", ContractEnums.StampStatusEnums.signing.getIndex());
        lqw.orderByDesc("a.create_time");

        Page<ContractSealVo> result = baseMapper.getListJoinChange(pageQuery.build(), lqw);

        return TableDataInfo.build(result);
    }
    
    /**
     * 查询待我用印的数量
     * @return
     */
    @Override
    public int getMytodoCount() {
        QueryWrapper<ContractSeal> lqw = Wrappers.query();
        lqw.eq("a.take_effect_status", ContractSeal.TAKE_EFFECT_STATUS_Y);
        lqw.eq("a.del_flag", "0");
        lqw.eq("notes.SEAL_SIGN_STATUS", ContractEnums.StampStatusEnums.signing.getIndex());
        lqw.eq("notes.SEAL_STAMPED_ID", LoginHelper.getLoginUser().getUserId());
        int todoCount = baseMapper.todoCount(lqw);
        return todoCount;
    }

    /**
     * 查询用印管理列表
     */
    @Override
    public List<ContractSealVo> queryList(ContractSealBo bo) {
        LambdaQueryWrapper<ContractSeal> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ContractSeal> buildQueryWrapper(ContractSealBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ContractSeal> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getSealApplicant()), ContractSeal::getSealApplicant, bo.getSealApplicant());
        lqw.eq(bo.getCreateTime() != null, ContractSeal::getCreateTime, bo.getCreateTime());
        lqw.orderByDesc(ContractSeal::getUpdateTime);
        return lqw;
    }

    /**
     * 新增用印管理
     */
    @Override
    public Boolean insertByBo(ContractSealBo bo) {
        ContractSeal add = BeanUtil.toBean(bo, ContractSeal.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;

        sendSealNotify(add);

        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    private void sendSealNotify(ContractSeal bo) {
        if (bo.getApplyType().equals(AuditApplyTypeEnums.audit.getIndex())) {
            // 发出合同到达用印通知
            List<String> userIds = JsonUtils.parseArray(bo.getSealStampedIds(), String.class);
            ContractDraft draft = contractDraftMapper.selectById(bo.getContractDraftId());
            for (String id : userIds) {
                Map<String, String> messageMap = new HashMap<String, String>();
                messageMap.put("contractName", draft.getContractName());
                messageMap.put("objId", bo.getId());
                pushNotifyUtil.sendMessage("CONTRACT_BEING_SEAL", messageMap, "" + id);
                pushNotifyUtil.sendMessage("CONTRACT_BEING_SEAL_SMS", messageMap, "" + id);
            }
        } else {
            // 变更单到达用印通知
            List<String> userIds = JsonUtils.parseArray(bo.getSealStampedIds(), String.class);
            ContractDraft draft = contractDraftMapper.selectById(bo.getContractDraftId());
            for (String id : userIds) {
                Map<String, String> messageMap = new HashMap<String, String>();
                messageMap.put("contractName", draft.getContractName());
                messageMap.put("objId", bo.getId());
                pushNotifyUtil.sendMessage("CONTRACT_CHANGE_BEING_SEAL", messageMap, "" + id);
                pushNotifyUtil.sendMessage("CONTRACT_CHANGE_BEING_SEAL_SMS", messageMap, "" + id);
            }
        }
    }

    /**
     * 修改用印管理
     */
    @Override
    public Boolean updateByBo(ContractSealBo bo) {
        ContractSeal update = BeanUtil.toBean(bo, ContractSeal.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 修改印章管理员时，同步监听修改信息，对签署中的用印登记信息进行盖章人更新
     * 
     * @param event
     */
    @EventListener
    public void ChangeSealHead(ChangeSealHeadEvent event) {
        if (event.getType().equals(ChangeSealHeadEvent.HEAD_CHANGE)) {

            LambdaQueryWrapper<ContractSaelNotes> lqw = Wrappers.lambdaQuery();
            lqw.eq(ContractSaelNotes::getSealStampedId, event.getOldSealHead());
            lqw.eq(ContractSaelNotes::getConfSealId, event.getForm().getId());
            lqw.eq(ContractSaelNotes::getSealSignStatus, ContractEnums.StampStatusEnums.signing.getIndex());// 签署中

            // 查出需要变更的用印登记数据
            List<ContractSaelNotes> list = contractSaelNotesMapper.selectList(lqw);
            List<String> contractSealIds = new ArrayList<>();
            for (ContractSaelNotes contractSaelNotes : list) {
                contractSaelNotes.setSealStampedId(event.getForm().getStampedById());
                contractSaelNotesMapper.updateById(contractSaelNotes);
                contractSealIds.add(contractSaelNotes.getContractSealId());
            }
            // Set<String> hashSet = new HashSet<>(contractSealIds);

            List<String> newContractSealIds = new ArrayList<String>(contractSealIds);

            // for (int i = 0; i < contractSealIds.size(); i++) {
            // if(contractSealIds.get(i).equals(event.getOldSealHead())) {
            // newContractSealIds.get(i).replace(event.getOldSealHead(), event.getForm().getStampedById());
            // }
            // }
            // 先查询出需要更改的用印详情数据
            // 根据用印详情数据中对应的用印主数据查询出来主数据
            // 将主数据中的盖章人ids查询出，用原盖章人遍历ids，若找到第一个，则对ids进行替换操作
            for (int i = 0; i < contractSealIds.size(); i++) {
                ContractSealVo vo = this.queryById(contractSealIds.get(i));
                Gson gson = new Gson();
                List<String> idList = gson.fromJson(vo.getSealStampedIds(), List.class);
                List<String> newIdList = new ArrayList<String>(idList);
                for (int j = 0; j < idList.size(); j++) {
                    if (idList.get(j).equals(event.getOldSealHead())) {
                        // newIdList.get(i).replace(event.getOldSealHead(), event.getForm().getStampedById());
                        newIdList.set(j, event.getForm().getStampedById());
                        // ContractSealVo sealVo = this.queryById(vo.getId());
                        ContractSealBo bo = new ContractSealBo();
                        bo.setId(vo.getId());
                        bo.setSealStampedIds(JSONArray.toJSONString(newIdList));
                        this.updateByBo(bo);
                        break;
                    }
                }
            }
        }
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ContractSeal entity) {
        // TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除用印管理
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    /**
     * 用印登记-确认签署
     * @throws IllegalAccessException 
     */
    @Override
    @Transactional
    public Boolean sealRegisterPass(ContractSealBo bo) throws IllegalAccessException {

        ContractSeal contractSeal = baseMapper.selectById(bo.getId());

        ContractDraft contract = contractDraftMapper.selectById(contractSeal.getContractDraftId());

        if (ContractSeal.APPLY_TYPE_CONTRACT.equals(contractSeal.getApplyType())) {
            if (!contract.getContractStatus().equals(ContractEnums.ContractStatusEnums.signing.getIndex())) {
                throw new ServiceException("当前合同不处于待签署的状态");
            }

            if (!contract.getContractStampedStatus().equals(ContractEnums.StampStatusEnums.signing.getIndex())) {
                throw new ServiceException("当前合同不处于盖章中的状态");
            }
        }

        List<String> sealStampedList = JsonUtils.parseArray(contractSeal.getSealStampedIds(), String.class);
        if (!sealStampedList.contains(LoginHelper.getUserId().toString())) {
            throw new ServiceException("不存在需要您签署的印章申请");
        }

        ContractSaelNotes contractSaelNotes = new ContractSaelNotes();
        contractSaelNotes.setSealSignStatus(ContractEnums.StampStatusEnums.pass.getIndex());
        contractSaelNotes.setSealUseTime(new Date());

        LambdaQueryWrapper<ContractSaelNotes> lqw = Wrappers.lambdaQuery();
        lqw.eq(ContractSaelNotes::getContractSealId, bo.getId());
        lqw.eq(ContractSaelNotes::getSealStampedId, LoginHelper.getUserId());

        // 将用印明细中盖章人为当前登录人、用印申请id为操作id的印章登记状态全部更改为“确认签署”
        contractSaelNotesMapper.update(contractSaelNotes, lqw);

        LambdaQueryWrapper<ContractSaelNotes> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(ContractSaelNotes::getContractSealId, bo.getId());

        List<ContractSaelNotesVo> list = contractSaelNotesMapper.selectVoList(wrapper);

        // 该用印申请中，所有用印记录都已“确认签署”
        Boolean allPass = true;
        for (ContractSaelNotesVo vo : list) {
            if (!ContractEnums.StampStatusEnums.pass.getIndex().equals(vo.getSealSignStatus())) {
                allPass = false;
                break;
            }
        }

        if (allPass) {
            ContractSeal update = new ContractSeal();
            update.setId(bo.getId());
            update.setSealSignStatus(ContractEnums.StampStatusEnums.pass.getIndex());
            update.setTakeEffectStatus(ContractSeal.TAKE_EFFECT_STATUS_N);
            // 将用印申请主记录状态变更为“签署完成”
            baseMapper.updateById(update);

            ContractEventEnum contractEventEnum = null;
            if (ContractSeal.APPLY_TYPE_CONTRACT.equals(contractSeal.getApplyType())) {
                contractEventEnum = ContractEventEnum.sealPass;
                // 将合同的印章状态更改为“签署完成”
                ContractDraft contractDraft = this.contractDraftMapper.selectById(contractSeal.getContractDraftId());
                contractDraft.setId(contractSeal.getContractDraftId());
                contractDraft.setContractStampedStatus(ContractEnums.StampStatusEnums.pass.getIndex());
                contractDraft.setContractStampedTime(new Date());
                contractDraftMapper.updateById(contractDraft);

                ContractAuditForm form = this.contractAuditFormMapper.selectById(contractDraft.getAuditId());
                form.setCurrentTask("上传双章合同");
                form.setCurrentAssignee("草拟人");
                this.contractAuditFormMapper.updateById(form);

                ContractEvent event = new ContractEvent(this, contract.getId(), ContractEventEnum.sealPass);
                applicationEventPublisher.publishEvent(event);
                
                if(contract.getBatch().equals("1")) {
                    this.contractDraftService.splitBatchContract(contract.getId());
                }                  
             } else if (ContractSeal.APPLY_TYPE_CHANGE.equals(contractSeal.getApplyType())) {
                contractEventEnum = ContractEventEnum.changeSealPass;
                if (StringUtils.isBlank(contractSeal.getAuditId())) {
                    throw new ServiceException("找不到对应的审批单");
                }
                ContractChangeForm contractChangeForm =
                    this.contractChangeFormMapper.selectById(contractSeal.getAuditId());
                contractChangeForm.setId(Long.valueOf(contractSeal.getAuditId()));
                contractChangeForm.setChangeStampStatus(ContractEnums.StampStatusEnums.pass.getIndex());
                contractChangeForm.setCurrentTask("上传双章合同");
                contractChangeForm.setCurrentAssignee("草拟人");
                contractChangeFormMapper.updateById(contractChangeForm);

                ChangeStatusChangeEvent event =
                    new ChangeStatusChangeEvent(this, contractChangeForm.getContractId().toString(),
                        contractChangeForm.getId().toString(), ChangeStatusChangeEvent.ACTION_STAMP_SCUCESS);
                applicationEventPublisher.publishEvent(event);
            }
            // 发送用印结束通知
            sendFinishNotify(contractSeal);

            ContractEvent logEvent = new ContractEvent(this, contract.getId(), contractEventEnum);
            applicationEventPublisher.publishEvent(logEvent);
        }

        return true;
    }

    private void sendFinishNotify(ContractSeal seal) {
        ContractDraft draft = contractDraftMapper.selectById(seal.getContractDraftId());
        if (seal.getApplyType().equals(AuditApplyTypeEnums.audit.getIndex())) {
            Map<String, String> messageMap = new HashMap<String, String>();
            messageMap.put("contractName", draft.getContractName());
            pushNotifyUtil.sendMessage("CONTRACT_USE_SEAL_FINISH", messageMap, seal.getSealApplicant());
            pushNotifyUtil.sendMessage("CONTRACT_USE_SEAL_FINISH_SMS", messageMap, seal.getSealApplicant());
        } else {
            Map<String, String> messageMap = new HashMap<String, String>();
            messageMap.put("contractName", draft.getContractName());
            messageMap.put("date", DateUtils.dateTimeNow("yyyy-MM-dd HH:mm"));
            pushNotifyUtil.sendMessage("CONTRACT_CHANGE_USE_SEAL_FINISH", messageMap, seal.getSealApplicant());
            pushNotifyUtil.sendMessage("CONTRACT_USE_SEAL_FINISH_SMS", messageMap, seal.getSealApplicant());
        }
    }

    /**
     * 用印登记-拒绝签署
     * 
     * @param bo
     * @return
     */
    @Override
    @Transactional
    public Boolean sealRegisterRefuse(ContractSealBo bo) {

        ContractSeal contractSeal = baseMapper.selectById(bo.getId());

        ContractDraft contract = contractDraftMapper.selectById(contractSeal.getContractDraftId());

        if (ContractSeal.APPLY_TYPE_CONTRACT.equals(contractSeal.getApplyType())) {
            if (!contract.getContractStatus().equals(ContractEnums.ContractStatusEnums.signing.getIndex())) {
                throw new ServiceException("当前合同不处于待签署的状态");
            }

            if (!contract.getContractStampedStatus().equals(ContractEnums.StampStatusEnums.signing.getIndex())) {
                throw new ServiceException("当前合同不处于盖章中的状态");
            }
        }

        List<String> sealStampedList = JsonUtils.parseArray(contractSeal.getSealStampedIds(), String.class);
        if (!sealStampedList.contains(LoginHelper.getUserId().toString())) {
            throw new ServiceException("不存在需要您签署的印章申请");
        }

        ContractSeal update = new ContractSeal();
        update.setId(bo.getId());
        update.setSealSignStatus(ContractEnums.StampStatusEnums.refuse.getIndex());
        update.setTakeEffectStatus(ContractSeal.TAKE_EFFECT_STATUS_N);

        ContractSaelNotes contractSaelNotes = new ContractSaelNotes();
        contractSaelNotes.setSealSignStatus(ContractEnums.StampStatusEnums.refuse.getIndex());
        contractSaelNotes.setSealUseTime(new Date());
        contractSaelNotes.setSealSignRefuseReason(bo.getSealSignRefuseReason());

        LambdaQueryWrapper<ContractSaelNotes> lqw = Wrappers.lambdaQuery();
        lqw.eq(ContractSaelNotes::getContractSealId, bo.getId());
        lqw.eq(ContractSaelNotes::getSealStampedId, LoginHelper.getUserId());

        // 将用印明细中盖章人为当前登录人、用印申请id为操作id的印章登记状态全部更改为“拒绝签署”
        contractSaelNotesMapper.update(contractSaelNotes, lqw);

        // 将用印明细中其他人盖章的数据都更改为他人拒绝签署
        contractSaelNotes = new ContractSaelNotes();
        contractSaelNotes.setSealSignStatus(ContractEnums.StampStatusEnums.otherRefuse.getIndex());
        contractSaelNotes.setSealUseTime(new Date());
        contractSaelNotes.setSealSignRefuseReason(bo.getSealSignRefuseReason());
        lqw = Wrappers.lambdaQuery();
        lqw.eq(ContractSaelNotes::getContractSealId, bo.getId());
        lqw.ne(ContractSaelNotes::getSealStampedId, LoginHelper.getUserId());
        contractSaelNotesMapper.update(contractSaelNotes, lqw);

        LambdaQueryWrapper<ContractSaelNotes> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(ContractSaelNotes::getContractSealId, bo.getId());

        // 将用印申请主记录状态变更为“拒绝签署”
        baseMapper.updateById(update);

        ContractEventEnum contractEventEnum = null;
        if (ContractSeal.APPLY_TYPE_CONTRACT.equals(contractSeal.getApplyType())) {
            contractEventEnum = ContractEventEnum.sealReject;
            // 将合同的印章状态更改为“拒绝签署”
            ContractDraft contractDraft = this.contractDraftMapper.selectById(contractSeal.getContractDraftId());
            contractDraft.setId(contractSeal.getContractDraftId());
            contractDraft.setContractStampedStatus(ContractEnums.StampStatusEnums.refuse.getIndex());
            contractDraftMapper.updateById(contractDraft);

            ContractAuditForm form = this.contractAuditFormMapper.selectById(contractDraft.getAuditId());
            form.setCurrentTask("");
            form.setCurrentAssignee("");
            this.contractAuditFormMapper.updateById(form);
        } else if (ContractSeal.APPLY_TYPE_CHANGE.equals(contractSeal.getApplyType())) {
            contractEventEnum = ContractEventEnum.changeSealReject;
            if (StringUtils.isBlank(contractSeal.getAuditId())) {
                throw new ServiceException("找不到对应的审批单");
            }
            ContractChangeForm contractChangeForm = new ContractChangeForm();
            contractChangeForm.setId(Long.valueOf(contractSeal.getAuditId()));
            contractChangeForm.setChangeStampStatus(ContractEnums.StampStatusEnums.refuse.getIndex());
            contractChangeForm.setCurrentTask("");
            contractChangeForm.setCurrentAssignee("");
            contractChangeFormMapper.updateById(contractChangeForm);
        }

        // 发送用印结束通知
        sendFinishNotify(contractSeal);

        ContractEvent logEvent = new ContractEvent(this, contract.getId(), contractEventEnum);
        applicationEventPublisher.publishEvent(logEvent);
        return true;
    }

    /**
     * 根据用印申请id查询用印详情
     * 
     * @param id
     * @return
     */
    @Override
    public Map<String, List<ContractUseSealNotesModel>> queryUseSeal(@NotNull(message = "主键不能为空") String id) {

        QueryWrapper<ContractSaelNotes> lqwMy = Wrappers.query();
        lqwMy.eq("a.seal_stamped_id", LoginHelper.getUserId().toString());
        lqwMy.eq("a.contract_seal_id", id);
        lqwMy.eq("a.del_flag", "0");

        List<ContractUseSealNotesModel> resultMy = contractSaelNotesMapper.getSealNotesListJoinContract(lqwMy);

        QueryWrapper<ContractSaelNotes> lqwOther = Wrappers.query();
        lqwOther.ne("a.seal_stamped_id", LoginHelper.getUserId().toString());
        lqwOther.eq("a.contract_seal_id", id);
        lqwOther.eq("a.del_flag", "0");

        List<ContractUseSealNotesModel> resultOther = contractSaelNotesMapper.getSealNotesListJoinContract(lqwOther);

        Map<String, List<ContractUseSealNotesModel>> map = new HashMap<String, List<ContractUseSealNotesModel>>();
        map.put("my", resultMy);
        map.put("other", resultOther);

        return map;
    }

    /**
     * 根据合同id查询用印记录
     */
    @Override
    public List<ContractDetailSealModel> queryUseSealByContractId(@NotNull(message = "主键不能为空") String id) {

        QueryWrapper<ContractSeal> lqw = Wrappers.query();
        lqw.eq("a.contract_draft_id", id);
        lqw.eq("a.apply_type", ContractSeal.APPLY_TYPE_CONTRACT);
        lqw.eq("a.del_flag", "0");
        lqw.orderByDesc("a.create_time");
        List<ContractSealVo> list = baseMapper.getListByContractId(lqw);
        List<ContractDetailSealModel> result = new ArrayList<ContractDetailSealModel>();

        for (ContractSealVo vo : list) {

            ContractDetailSealModel contractDetailSealModel = new ContractDetailSealModel();
            contractDetailSealModel.setSealSignStatus(vo.getSealSignStatus());// 总签署状态
            contractDetailSealModel.setCreateTime(vo.getCreateTime());

            List<ContractDetailSealNotesModel> sealList = new ArrayList<ContractDetailSealNotesModel>();

            QueryWrapper<ContractSaelNotes> lqwMy = Wrappers.query();
            lqwMy.eq("a.apply_type", ContractSeal.APPLY_TYPE_CONTRACT);
            lqwMy.eq("a.contract_seal_id", vo.getId());
            lqwMy.eq("a.del_flag", "0");

            List<ContractUseSealNotesModel> resultMy = contractSaelNotesMapper.getSealNotesListJoinContract(lqwMy);

            Map<String, List<ContractUseSealNotesModel>> map =
                resultMy.stream().collect(Collectors.groupingBy(ContractUseSealNotesModel::getSigningSubjectId));

            for (Map.Entry<String, List<ContractUseSealNotesModel>> m : map.entrySet()) {
                ContractDetailSealNotesModel model = new ContractDetailSealNotesModel();
                model.setSigningSubjectId(m.getKey());
                TSigningSubjectVo signingSubjectVo = iTSigningSubjectService.queryById(m.getKey());
                model.setSigningSubjectName(signingSubjectVo.getSigningSubjectName());
                sealList.add(model);
            }

            for (ContractDetailSealNotesModel model : sealList) {
                model.setSealList(map.get(model.getSigningSubjectId()));
            }
            contractDetailSealModel.setSealDetailList(sealList);
            result.add(contractDetailSealModel);
        }

        return result;
    }

    /**
     * 根据变更单id查询用印记录
     */
    @Override
    public List<ContractDetailSealModel> queryUseSealByChangeId(@NotNull(message = "主键不能为空") String id) {

        QueryWrapper<ContractSeal> lqw = Wrappers.query();
        lqw.eq("a.audit_id", id);
        lqw.eq("a.apply_type", ContractSeal.APPLY_TYPE_CHANGE);
        lqw.eq("a.del_flag", "0");

        List<ContractSealVo> list = baseMapper.getListByContractId(lqw);

        List<ContractDetailSealModel> result = new ArrayList<ContractDetailSealModel>();

        for (ContractSealVo vo : list) {

            ContractDetailSealModel contractDetailSealModel = new ContractDetailSealModel();

            contractDetailSealModel.setSealSignStatus(vo.getSealSignStatus());// 总签署状态
            contractDetailSealModel.setCreateTime(vo.getCreateTime());

            List<ContractDetailSealNotesModel> sealList = new ArrayList<ContractDetailSealNotesModel>();

            QueryWrapper<ContractSaelNotes> lqwMy = Wrappers.query();
            lqwMy.eq("a.apply_type", ContractSeal.APPLY_TYPE_CHANGE);
            lqwMy.eq("a.contract_seal_id", vo.getId());
            lqwMy.eq("a.del_flag", "0");

            List<ContractUseSealNotesModel> resultMy = contractSaelNotesMapper.getSealNotesListJoinContract(lqwMy);

            Map<String, List<ContractUseSealNotesModel>> map =
                resultMy.stream().collect(Collectors.groupingBy(ContractUseSealNotesModel::getSigningSubjectId));

            for (Map.Entry<String, List<ContractUseSealNotesModel>> m : map.entrySet()) {
                ContractDetailSealNotesModel model = new ContractDetailSealNotesModel();
                model.setSigningSubjectId(m.getKey());
                TSigningSubjectVo signingSubjectVo = iTSigningSubjectService.queryById(m.getKey());
                model.setSigningSubjectName(signingSubjectVo.getSigningSubjectName());
                sealList.add(model);
            }

            for (ContractDetailSealNotesModel model : sealList) {
                model.setSealList(map.get(model.getSigningSubjectId()));
            }
            contractDetailSealModel.setSealDetailList(sealList);
            result.add(contractDetailSealModel);
        }

        return result;
    }
}
