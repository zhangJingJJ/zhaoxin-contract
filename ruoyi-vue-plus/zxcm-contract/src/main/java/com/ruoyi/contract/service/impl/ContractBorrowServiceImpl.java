/*
 * Copyright (c) 2021-2026 山西肇新科技有限公司 (Shanxi Zhaoxin Technology Co., Ltd.)
 * 合同管理系统 / Contract Management System
 * 官网 / Website: http://zhaoxinms.com
 *
 * 我们立志打造国内最好的合同系统。
 * We are committed to building the best contract management system in China.
 *
 * 本项目基于 RuoYi-Vue-Plus (MIT License) 二次开发。
 * Built upon RuoYi-Vue-Plus. Licensed under the MIT License.
 * See the LICENSE file in the project root for full license text.
 */

package com.ruoyi.contract.service.impl;

import java.beans.Transient;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.JsonUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.domain.bo.TSigningSubjectBo;
import com.ruoyi.conf.domain.vo.ConfArchivesVo;
import com.ruoyi.conf.domain.vo.TSigningSubjectVo;
import com.ruoyi.conf.mapper.ConfArchivesMapper;
import com.ruoyi.conf.service.ITSigningSubjectService;
import com.ruoyi.contract.domain.ContractBorrow;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.bo.ContractBorrowBo;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.vo.ContractBorrowVo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.enums.BorrowEnum;
import com.ruoyi.contract.mapper.ContractBorrowMapper;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.service.IContractBorrowService;
import com.ruoyi.contract.service.IContractDraftService;
import com.ruoyi.event.ContractEvent;
import com.ruoyi.event.ContractEventEnum;
import com.ruoyi.notify.util.PushNotifyUtil;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.system.service.ISysUserService;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

/**
 * 合同借阅记录Service业务层处理
 *
 * @author zhaoxinms
 * @date 2022-08-21
 */
@RequiredArgsConstructor
@Service
public class ContractBorrowServiceImpl implements IContractBorrowService {

    private final ContractBorrowMapper baseMapper;
    @Autowired
    private ConfArchivesMapper confArchivesMapper;
    @Autowired
    private ContractDraftMapper contractDraftMapper;
    @Autowired
    private PushNotifyUtil pushNotifyUtil;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    @Autowired
    private ISysConfigService sysConfigService;
    @Autowired
    private ISysUserService sysUserService;
    @Autowired
    private IContractDraftService contractDraftService;
    @Autowired
    private ITSigningSubjectService signingSubjectService;

    /**
     * 查询合同借阅记录
     */
    @Override
    public ContractBorrowVo queryById(Long id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询合同借阅记录列表
     */
    @Override
    public TableDataInfo<ContractBorrowVo> queryPageList(ContractBorrowBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ContractBorrow> lqw = buildQueryWrapper(bo);
        Page<ContractBorrowVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询合同借阅记录列表
     */
    @Override
    public List<ContractBorrowVo> queryList(ContractBorrowBo bo) {
        LambdaQueryWrapper<ContractBorrow> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ContractBorrow> buildQueryWrapper(ContractBorrowBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ContractBorrow> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getContractDraftId() != null, ContractBorrow::getContractDraftId, bo.getContractDraftId());
        lqw.eq(bo.getBorrowUserId() != null, ContractBorrow::getBorrowUserId, bo.getBorrowUserId());
        lqw.eq(bo.getBorrowTime() != null, ContractBorrow::getBorrowTime, bo.getBorrowTime());
        lqw.eq(StringUtils.isNotEmpty(bo.getStatus()), ContractBorrow::getStatus, bo.getStatus());
        lqw.eq(StringUtils.isNotEmpty(bo.getBorrowType()), ContractBorrow::getBorrowType, bo.getBorrowType());
        // lqw.eq(bo.getCheckUserId() != null, ContractBorrow::getCheckUserId,
        // bo.getCheckUserId());
        // lqw.orderByDesc(ContractBorrow::getUpdateTime);
        return lqw;
    }

    /**
     * 新增合同借阅记录
     */
    @Override
    public Boolean insertByBo(ContractBorrowBo bo) {
        ContractBorrow add = BeanUtil.toBean(bo, ContractBorrow.class);

        add.setBorrowTime(new Timestamp(System.currentTimeMillis()));
        add.setBorrowUserId(LoginHelper.getUserId());
        add.setBorrowUserName(LoginHelper.getLoginUser().getNickName());

         Date date = bo.getBackPreTime();
         date = DateUtils.setHours(date, 23);
         date = DateUtils.setMinutes(date, 59);
         date = DateUtils.setSeconds(date, 59);
         add.setBackPreTime(new Timestamp(date.getTime()));
        if (add.getBackPreTime() == null) {
            throw new ServiceException("预计归还时间不能为空");
        }

        if (StringUtils.isEmpty(add.getBorrowType())) {
            throw new ServiceException("借阅类型不能为空");
        }
        if (add.getBackPreTime() == null) {
            throw new ServiceException("预计归还时间不能为空");
        }

        // 验证借阅的合同是否存在正在借阅的情况 start
        if("2".equals(bo.getBorrowType())) { // 原件借阅
        	ContractBorrowBo queryBo = new ContractBorrowBo();
            queryBo.setContractDraftId(bo.getContractDraftId());
            queryBo.setBorrowType(bo.getBorrowType());
            queryBo.setStatus("1"); // 已通过
            LambdaQueryWrapper<ContractBorrow> lqw = buildQueryWrapper(queryBo);
            List<ContractBorrowVo> list = baseMapper.selectVoList(lqw);
            if(!list.isEmpty()){
            	throw new ServiceException("该合同正在借阅中，无法发起借阅申请！");
            }
        }
        // 验证借阅的合同是否存在正在借阅的情况 end
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        
        ContractDraftVo d = contractDraftService.queryById(bo.getContractDraftId().toString());
        // 拟稿人发起审批后，协同人收到通知
        Map<String, String> messageMap = new HashMap<String, String>();
        messageMap.put("contractName", d.getContractName());
        messageMap.put("objId", bo.getId().toString());

        //查询系统档案管理员
        String archiveManager = sysConfigService.selectConfigByKey("sys.archiveManager");
        if (StringUtils.isNotEmpty(archiveManager)) {
            SysUser user = sysUserService.selectUserByUserName(archiveManager);
            if(user != null && StringUtils.isNotEmpty(user.getUserName())) {
                pushNotifyUtil.sendMessage("BORROW_APPLY", messageMap, user.getUserId().toString());
            }        
        }
        return flag;
    }

    /**
     * 修改合同借阅记录
     */
    @Override
    public Boolean updateByBo(ContractBorrowBo bo) {
        ContractBorrow update = BeanUtil.toBean(bo, ContractBorrow.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ContractBorrow entity) {
        // TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除合同借阅记录
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    @Override
    public TableDataInfo<ContractBorrowVo> pageBorrow(ContractBorrowBo bo, PageQuery pageQuery) {
        QueryWrapper<ContractBorrow> lqw = Wrappers.query();
        lqw.like(StringUtils.isNotBlank(bo.getBorrowUserName()), "borrow.borrow_user_name", bo.getBorrowUserName());
        lqw.like(StringUtils.isNotBlank(bo.getContractCode()), "contract.contract_code", bo.getContractCode());
        lqw.like(StringUtils.isNotBlank(bo.getContractName()), "contract.contract_name", bo.getContractName());
        lqw.eq(bo.getBorrowUserId() != null, "borrow.borrow_user_id", bo.getBorrowUserId());
        lqw.like(StringUtils.isNotEmpty(bo.getPartnerNames()), "contract.partner_names", bo.getPartnerNames());
        lqw.like(StringUtils.isNotEmpty(bo.getSubjectNames()), "contract.subject_names", bo.getSubjectNames());
        if ("0".equals(bo.getStatus())) {
            lqw.eq(true, "borrow.status", "0");
        } else if ("1".equals(bo.getStatus())) {
            lqw.eq(true, "borrow.status", "1");
        }
        lqw.orderByDesc("borrow.borrow_time");

        Page<ContractBorrowVo> result = baseMapper.pageBorrow(pageQuery.build(), lqw);
        // 档案录入
        List<ContractBorrowVo> records = result.getRecords();
        List<String> archiveIds = null;
        List<ConfArchivesVo> archivesVos = null;
        if (records != null) {
            archiveIds = records.stream().filter(vo -> StringUtils.isNotBlank(vo.getContractArchivesId()))
                .map(ContractBorrowVo::getContractArchivesId).collect(Collectors.toList());
            if (archiveIds != null && archiveIds.size() > 0) {
                archivesVos = this.confArchivesMapper.selectVoById(archiveIds);
            }
        }
        if (archivesVos != null) {
            for (ContractBorrowVo vo : records) {
                for (ConfArchivesVo archivesVo : archivesVos) {
                    if (StringUtils.equals(archivesVo.getId(), vo.getContractArchivesId())) {

                        vo.setContractArchivesName(archivesVo.getArchivesName());
                        vo.setArchivesSecretLevel(archivesVo.getArchivesClassified());
                    }
                }
            }
        }
        return TableDataInfo.build(result);
    }
    
    @Override
    public List<ContractBorrowVo> queryExportList(ContractBorrowBo bo) {
        QueryWrapper<ContractBorrow> lqw = Wrappers.query();
        lqw.like(StringUtils.isNotBlank(bo.getBorrowUserName()), "borrow.borrow_user_name", bo.getBorrowUserName());
        lqw.like(StringUtils.isNotBlank(bo.getContractCode()), "contract.contract_code", bo.getContractCode());
        lqw.like(StringUtils.isNotBlank(bo.getContractName()), "contract.contract_name", bo.getContractName());
        lqw.eq(bo.getBorrowUserId() != null, "borrow.borrow_user_id", bo.getBorrowUserId());
        lqw.like(StringUtils.isNotEmpty(bo.getPartnerNames()), "contract.partner_names", bo.getPartnerNames());
        if ("0".equals(bo.getStatus())) {
            lqw.eq(true, "borrow.status", "0");
        } else if ("1".equals(bo.getStatus())) {
            lqw.eq(true, "borrow.status", "1");
        }
        lqw.orderByDesc("borrow.borrow_time");

        List<ContractBorrowVo> result = baseMapper.queryExportList(lqw);
        // 档案录入
        List<String> archiveIds = null;
        List<ConfArchivesVo> archivesVos = null;
        if (result != null) {
            archiveIds = result.stream().filter(vo -> StringUtils.isNotBlank(vo.getContractArchivesId()))
                .map(ContractBorrowVo::getContractArchivesId).collect(Collectors.toList());
            if (archiveIds != null && archiveIds.size() > 0) {
                archivesVos = this.confArchivesMapper.selectVoById(archiveIds);
            }
        }
        if (archivesVos != null) {
            for (ContractBorrowVo vo : result) {
                for (ConfArchivesVo archivesVo : archivesVos) {
                    if (StringUtils.equals(archivesVo.getId(), vo.getContractArchivesId())) {

                        vo.setContractArchivesName(archivesVo.getArchivesName());
                        vo.setArchivesSecretLevel(archivesVo.getArchivesClassified());
                    }
                }
            }
        }
        return result;
    }

    @Override
    public Boolean preBack(Long id) {
        ContractBorrow borrow = new ContractBorrow();
        borrow.setId(id);
        borrow.setStatus(BorrowEnum.back.getIndex());
        borrow.setBackTime(new Timestamp(System.currentTimeMillis()));
        borrow.setBackUserId(LoginHelper.getUserId());
        return baseMapper.updateById(borrow) > 0;
    }
    
    @Override
    public Boolean batchBack(Long[] ids) {
    	if(ids.length == 0) {
    		throw new ServiceException("请先选择要收回的合同");
    	}
    	LambdaUpdateWrapper<ContractBorrow> lqw = new LambdaUpdateWrapper<ContractBorrow>();
    	lqw.in(ContractBorrow::getId, ids);
    	lqw.set(ContractBorrow::getStatus, BorrowEnum.back.getIndex());
    	lqw.set(ContractBorrow::getBackTime, new Timestamp(System.currentTimeMillis()));
    	lqw.set(ContractBorrow::getBackUserId, LoginHelper.getUserId());
        return baseMapper.update(null, lqw) > 0;
    }

    @Override
    public Boolean check(ContractBorrowBo bo) {
        // 验证数据
        if (StringUtils.isEmpty(bo.getStatus()) || bo.getStatus().equals(BorrowEnum.apply.getIndex())) {
            throw new ServiceException("审批单状态不能为空");
        }
        // 验证申请借阅的合同是否存在正在借阅的情况 start
        if("2".equals(bo.getBorrowType())&&bo.getStatus().equals(BorrowEnum.success.getIndex()) ) { // 原件借阅并且做审核通过操作
        	ContractBorrowBo queryBo = new ContractBorrowBo();
            queryBo.setContractDraftId(bo.getContractDraftId());
            queryBo.setBorrowType(bo.getBorrowType());
            queryBo.setStatus("1"); // 已通过
            LambdaQueryWrapper<ContractBorrow> lqw = buildQueryWrapper(queryBo);
            List<ContractBorrowVo> list = baseMapper.selectVoList(lqw);
            if(!list.isEmpty()){
            	throw new ServiceException("该合同正在借阅中");
            }
        }
        // 验证申请借阅的合同是否存在正在借阅的情况 end

        ContractBorrow update = new ContractBorrow();
        update.setId(bo.getId());
        update.setStatus(bo.getStatus());
        ContractEvent event = null;
        if (bo.getStatus().equals(BorrowEnum.fail.getIndex())) {
            update.setRefuseReason(bo.getRefuseReason());
            Map<String, String> map = new HashMap<String, String>();
            map.put("contractName", bo.getContractName());
            map.put("date", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", new Date()));
            map.put("contractCode", bo.getContractCode());
            pushNotifyUtil.sendMessage("BORROW_NO_PASS_EMAIL", map, "" + bo.getBorrowUserId());
            pushNotifyUtil.sendMessage("BORROW_NO_PASS_SMS", map, "" + bo.getBorrowUserId());
            pushNotifyUtil.sendMessage("BORROW_NO_PASS", map, "" + bo.getBorrowUserId());

            event = new ContractEvent(this, bo.getContractDraftId().toString(), ContractEventEnum.borrowReject);
        } else {
            Map<String, String> map = new HashMap<String, String>();
            map.put("contractName", bo.getContractName());
            map.put("date", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", new Date()));
            map.put("contractCode", bo.getContractCode());
            pushNotifyUtil.sendMessage("BORROW_PASS_EMAIL", map, "" + bo.getBorrowUserId());
            pushNotifyUtil.sendMessage("BORROW_PASS_SMS", map, "" + bo.getBorrowUserId());
            pushNotifyUtil.sendMessage("BORROW_PASS", map, "" + bo.getBorrowUserId());

            event = new ContractEvent(this, bo.getContractDraftId().toString(), ContractEventEnum.borrowPass);
        }
        
        update.setCheckTime(new Timestamp(System.currentTimeMillis()));
        update.setCheckUserId(LoginHelper.getUserId());
        validEntityBeforeSave(update);
        applicationEventPublisher.publishEvent(event);
        
        //无论审核通过还是拒绝，都需要更新消息阅读状态
        //pushNotifyUtil.readMessage(bo.getId().toString());
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public void handleBorrowed(TableDataInfo<ContractDraftVo> info) {
        List<ContractDraftVo> records = info.getRows();

        if (records != null && records.size() > 0) {
            List<String> draftIds = records.stream().map(ContractDraftVo::getId).collect(Collectors.toList());

            List<String> status = new ArrayList<String>();
            status.add(BorrowEnum.apply.getIndex());
            status.add(BorrowEnum.success.getIndex());
            status.add(BorrowEnum.borrowing.getIndex());

            LambdaQueryWrapper<ContractBorrow> lqw = Wrappers.lambdaQuery();
            lqw.in(ContractBorrow::getContractDraftId, draftIds);
            lqw.eq(ContractBorrow::getBorrowUserId, LoginHelper.getUserId());
            lqw.in(ContractBorrow::getStatus, status);

            List<String> borrowingIds = new ArrayList<>();
            List<ContractBorrowVo> borrowVos = baseMapper.selectVoList(lqw);
            if (borrowVos != null) {
                for (ContractBorrowVo vo : borrowVos) {
                    borrowingIds.add(vo.getContractDraftId());
                }
            }
            for (ContractDraftVo vo : records) {
                if (borrowingIds.contains(vo.getId())) {
                    vo.setHasBorrowP("2");
                }
            }
        }
    }

    @Transient
    public void returnContract() {
        UpdateWrapper<ContractBorrow> updateWrapper = new UpdateWrapper<>();
        updateWrapper.le("BACK_PRE_TIME", new Timestamp(System.currentTimeMillis()));
        updateWrapper.eq("STATUS", "1");// 借阅中
        updateWrapper.eq("BORROW_TYPE", "1");
        updateWrapper.set("status", BorrowEnum.back.getIndex());
        updateWrapper.set("BACK_TIME", new Timestamp(System.currentTimeMillis()));
        baseMapper.update(null, updateWrapper);
    }

    @Override
    public TableDataInfo<ContractDraftVo> pageContractWidthArchives(ContractDraftBo bo, PageQuery pageQuery) {
        if (StringUtils.isEmpty(bo.getContractName()) && StringUtils.isEmpty(bo.getContractCode())
            && StringUtils.isEmpty(bo.getSubjectNames()) && StringUtils.isEmpty(bo.getPartnerNames())
            && (bo.getContractTypeArray() == null || bo.getContractTypeArray().size() == 0)){
            throw new ServiceException("搜索条件不能为空，请最少输入一个检索条件");
        }

        QueryWrapper<ContractDraft> lqw = Wrappers.query();
        lqw.like(StringUtils.isNotBlank(bo.getContractName()), "a.contract_name", bo.getContractName());
        lqw.like(StringUtils.isNotBlank(bo.getContractCode()), "a.contract_code", bo.getContractCode());
        lqw.like(StringUtils.isNotEmpty(bo.getRemarks()), "a.remarks", bo.getRemarks());
        lqw.like(StringUtils.isNotEmpty(bo.getPartnerNames()), "a.partner_names", bo.getPartnerNames());
        if (bo.getContractTypeArray() != null) {
            List<String> searchArray = new ArrayList<String>();
            for (String s : bo.getContractTypeArray()) {
                List<String> sList = JsonUtils.parseArray("[" + s + "]", String.class);
                searchArray.add(JsonUtils.toJsonString(sList));
            }
            lqw.in("a.contract_type", searchArray);
        }
        //判断权限，如果能获取全部企业信息，则模糊检索；如果没有权限精确检索
        if(StpUtil.hasPermission("contract:subjectAll:search")) {
            lqw.like(StringUtils.isNotBlank(bo.getSubjectNames()), "a.subject_names", bo.getSubjectNames());
        } else {
            if (StringUtils.isNotEmpty(bo.getSubjectNames())) {
                TSigningSubjectBo ssb = new TSigningSubjectBo();
                ssb.setSigningSubjectName(bo.getSubjectNames());
                List<TSigningSubjectVo> ssl = signingSubjectService.queryList(ssb);
                if(ssl.size()==1) {
                    lqw.like(StringUtils.isNotBlank(bo.getSubjectNames()), "a.subject_names", bo.getSubjectNames());
                } else {
                    throw new ServiceException("请输入准确的我方主体名称");
                }
            }
        }
        
        
        lqw.eq("a.del_flag", "0");
        Page<ContractDraftVo> result = contractDraftMapper.pageContractWidthArchives(pageQuery.build(), lqw);
        // 借阅权限
        for (ContractDraftVo vo : result.getRecords()) {
            if (LoginHelper.getLoginUser().getSecretLevel() == null) {
                vo.setHasBorrowP("0");
                continue;
            }
            Integer secretLevel = Integer.parseInt(LoginHelper.getLoginUser().getSecretLevel());
            if (secretLevel <= Integer.parseInt(vo.getArchivesClassified())) {
                vo.setHasBorrowP("1");
            } else {
                vo.setHasBorrowP("0");
            }
        }
        return TableDataInfo.build(result);
    }
}
