package com.ruoyi.contract.service.impl;

import java.beans.Transient;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.domain.vo.ConfQualificationVo;
import com.ruoyi.conf.service.impl.ConfQualificationServiceImpl;
import com.ruoyi.conf.util.JsonUtil;
import com.ruoyi.contract.domain.ContractQualificationApply;
import com.ruoyi.contract.domain.ContractQualificationApplyNotes;
import com.ruoyi.contract.domain.bo.ContractQualificationApplyBo;
import com.ruoyi.contract.domain.bo.ContractQualificationApplyNotesBo;
import com.ruoyi.contract.domain.vo.ContractQualificationApplyNotesVo;
import com.ruoyi.contract.domain.vo.ContractQualificationApplyVo;
import com.ruoyi.contract.domain.vo.ContractQualificationAttachmentVo;
import com.ruoyi.contract.mapper.ContractQualificationApplyMapper;
import com.ruoyi.contract.mapper.ContractQualificationApplyNotesMapper;
import com.ruoyi.contract.service.IContractQualificationApplyService;
import com.ruoyi.notify.util.PushNotifyUtil;
import com.ruoyi.system.domain.vo.SysUserDeptVo;
import com.ruoyi.system.mapper.SysUserDeptMapper;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.system.service.ISysUserService;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import lombok.RequiredArgsConstructor;

/**
 * 资质申请Service业务层处理
 *
 * @author ruoyi
 * @date 2024-06-16
 */
@RequiredArgsConstructor
@Service
public class ContractQualificationApplyServiceImpl implements IContractQualificationApplyService {

    private final ContractQualificationApplyMapper baseMapper;

    @Autowired
    private ContractQualificationApplyNotesServiceImpl contractQualificationApplyNotesService;
    @Autowired
    private ConfQualificationServiceImpl confQualificationService;
    @Autowired
    private ISysUserService sysUserService;
    @Autowired
    private ContractQualificationApplyNotesMapper contractQualificationApplyNotesMapper;
    @Autowired
    private ISysConfigService sysConfigService;
    @Autowired
    private PushNotifyUtil pushNotifyUtil;
    @Autowired
    private SysUserDeptMapper sysUserDeptMapper;

    /**
     * 合同资质申请
     */
    public static final String IS_CONTRACT = "0";
    /**
     * 非合同资质申请
     */
    public static final String NO_CONTRACT = "1";
    /**
     * 申请中
     */
    public static final String STATUS_APPLY = "1";
    /**
     * 审核通过
     */
    public static final String STATUS_PASS = "2";
    /**
     * 审核拒绝
     */
    public static final String STATUS_REFUSE = "3";
    /**
     * 已归还
     */
    public static final String STATUS_PRE_BACK = "4";

    /**
     * 查询资质申请
     */
    @Override
    public ContractQualificationApplyVo queryById(String id) {

        ContractQualificationApplyVo vo = baseMapper.selectVoById(id);

        List<ContractQualificationApplyNotesVo> notesList =
            contractQualificationApplyNotesService.selectListByApplyId(vo.getId());

        vo.setQualificationsArray(notesList);
        
        //添加申请人的部门
        QueryWrapper search2 = new QueryWrapper<>();
        search2.eq("u.user_id", vo.getQualificationApplyUser());
        List<SysUserDeptVo> depts = sysUserDeptMapper.getListJoinUser(search2);
        String deptNames = depts.stream().map(SysUserDeptVo::getDeptName).collect(Collectors.joining(","));
        vo.setApplyUserDepts(deptNames);        
        return vo;
    }

    /**
     * 查询资质申请列表
     */
    @Override
    public TableDataInfo<ContractQualificationApplyVo> queryPageList(ContractQualificationApplyBo bo,
        PageQuery pageQuery) {
        LambdaQueryWrapper<ContractQualificationApply> lqw = buildQueryWrapper(bo);

        if (ContractQualificationApplyBo.BORROW_LIST.equals(bo.getTabFlag())) {
            lqw.and(wp -> wp.eq(ContractQualificationApply::getQualificationApplyStatus, STATUS_APPLY).or()
                .eq(ContractQualificationApply::getQualificationApplyStatus, STATUS_PASS));
        }
        Page<ContractQualificationApplyVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询资质申请列表
     */
    @Override
    public List<ContractQualificationApplyVo> queryList(ContractQualificationApplyBo bo) {
        LambdaQueryWrapper<ContractQualificationApply> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ContractQualificationApply> buildQueryWrapper(ContractQualificationApplyBo bo) {

        LambdaQueryWrapper<ContractQualificationApply> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getContractId()), ContractQualificationApply::getContractId,
            bo.getContractId());
        lqw.eq(StringUtils.isNotBlank(bo.getQualificationId()), ContractQualificationApply::getQualificationId,
            bo.getQualificationId());
        lqw.like(StringUtils.isNotBlank(bo.getQualificationName()), ContractQualificationApply::getQualificationName,
            bo.getQualificationName());
        lqw.eq(StringUtils.isNotBlank(bo.getQualificationApplyStatus()),
            ContractQualificationApply::getQualificationApplyStatus, bo.getQualificationApplyStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getQualificationApplyType()),
            ContractQualificationApply::getQualificationApplyType, bo.getQualificationApplyType());
        lqw.eq(StringUtils.isNotBlank(bo.getQualificationApplyUser()),
            ContractQualificationApply::getQualificationApplyUser, bo.getQualificationApplyUser());
        lqw.like(StringUtils.isNotBlank(bo.getApplyUserName()), ContractQualificationApply::getApplyUserName,
            bo.getApplyUserName());
        lqw.eq(StringUtils.isNotBlank(bo.getQualificationRefuseReason()),
            ContractQualificationApply::getQualificationRefuseReason, bo.getQualificationRefuseReason());
        lqw.eq(StringUtils.isNotBlank(bo.getRemarks()), ContractQualificationApply::getRemarks, bo.getRemarks());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ContractQualificationApply::getTenantId, bo.getTenantId());
        lqw.orderByDesc(ContractQualificationApply::getUpdateTime);
        return lqw;
    }

    /**
     * 新增资质申请
     */
    @Transient
    @Override
    public Boolean insertByBo(ContractQualificationApplyBo bo, String addFlag) {
    	
    	Date date = bo.getBackPreTime();
    	date = DateUtils.setHours(date, 23);
    	date = DateUtils.setMinutes(date, 59);
    	date = DateUtils.setSeconds(date, 59);
    	bo.setBackPreTime(date);
//    	try {
//        	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
//            SimpleDateFormat newSdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//            String oldTime = sdf.format(bo.getBackPreTime());
//            String newTime = oldTime + " 23:59:59";
//			bo.setBackPreTime(newSdf.parse(newTime));
//		} catch (ParseException e) {
//			e.printStackTrace();
//		}
    	
    	ContractQualificationApply add = BeanUtil.toBean(bo, ContractQualificationApply.class);

        String isContract = NO_CONTRACT;
        if (addFlag.equals("contract")) {
            isContract = IS_CONTRACT;
        }
        add.setQualificationApplyType(isContract);
        SysUser sysUser = new SysUser();
        if (StringUtils.isNotEmpty(bo.getQualificationApplyUser())) {
            sysUser = sysUserService.selectUserById(Long.valueOf(bo.getQualificationApplyUser()));
        }
        if (addFlag.equals("proxyAdd")) {
            add.setQualificationApplyStatus(STATUS_APPLY);
            add.setQualificationApplyUser(bo.getQualificationApplyUser());
            add.setApplyUserName(sysUser.getNickName());
            add.setApprovePassTime(new Date());
        } else if (addFlag.equals("contract")) {
            add.setQualificationApplyStatus(STATUS_APPLY);
            add.setQualificationApplyUser(bo.getQualificationApplyUser());
            add.setApplyUserName(sysUser.getNickName());
            add.setContractId(bo.getContractId());
        } else {
            add.setQualificationApplyStatus(STATUS_APPLY);
            add.setQualificationApplyUser(LoginHelper.getUserId().toString());
            add.setApplyUserName(LoginHelper.getLoginUser().getNickName());
        }
        add.setQualificationApplyDays(add.getQualificationApplyDays());
        add.setRemarks(add.getRemarks());

        validEntityBeforeSave(add);

        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        if (CollectionUtil.isNotEmpty(bo.getQualificationsArray())) {
            for (ContractQualificationApplyNotesBo item : bo.getQualificationsArray()) {

                ContractQualificationApplyNotesBo contractQualificationApplyNotesBo =
                    new ContractQualificationApplyNotesBo();

                contractQualificationApplyNotesBo.setQualificationApplyId(add.getId());
                contractQualificationApplyNotesBo.setQualificationId(item.getId());
                contractQualificationApplyNotesBo.setQualificationName(item.getJointName());
                contractQualificationApplyNotesBo.setQualificationApplyType(isContract);
                contractQualificationApplyNotesBo.setBackPreTime(bo.getBackPreTime());
                if (addFlag.equals("proxyAdd")) {
                    contractQualificationApplyNotesBo.setQualificationApplyStatus(STATUS_APPLY);
                    contractQualificationApplyNotesBo.setQualificationApplyUser(bo.getQualificationApplyUser());
                    contractQualificationApplyNotesBo.setApplyUserName(sysUser.getNickName());
                    contractQualificationApplyNotesBo.setApprovePassTime(new Date());
                } else if (addFlag.equals("contract")) {
                    contractQualificationApplyNotesBo.setQualificationApplyStatus(STATUS_APPLY);
                    contractQualificationApplyNotesBo.setQualificationApplyUser(bo.getQualificationApplyUser());
                    contractQualificationApplyNotesBo.setApplyUserName(sysUser.getNickName());
                    contractQualificationApplyNotesBo.setContractId(bo.getContractId());
                } else {
                    contractQualificationApplyNotesBo.setQualificationApplyStatus(STATUS_APPLY);
                    contractQualificationApplyNotesBo.setQualificationApplyUser(LoginHelper.getUserId().toString());
                    contractQualificationApplyNotesBo.setApplyUserName(LoginHelper.getLoginUser().getNickName());
                }

                contractQualificationApplyNotesBo.setQualificationApplyDays(add.getQualificationApplyDays());
                contractQualificationApplyNotesBo.setRemarks(add.getRemarks());

                contractQualificationApplyNotesService.insertByBo(contractQualificationApplyNotesBo);
            }
        }

        // 推送资质借阅的消息
        // 拟稿人发起审批后，协同人收到通知
        Map<String, String> messageMap = new HashMap<String, String>();
        messageMap.put("userName", add.getApplyUserName());
        messageMap.put("objId", bo.getId().toString());
        // 查询系统资质管理员
        // proxyAdd是代理发起，不需要推送消息
        String certManager = sysConfigService.selectConfigByKey("sys.certManager");
        if (StringUtils.isNotEmpty(certManager) && !addFlag.equals("proxyAdd")) {
            SysUser user = sysUserService.selectUserByUserName(certManager);
            if (user != null && StringUtils.isNotEmpty(user.getUserName())) {
                pushNotifyUtil.sendMessage("CERT_BORROW_APPLY", messageMap, user.getUserId().toString());
            }
        }

        return flag;
    }

    /**
     * 修改资质申请
     */
    @Override
    public Boolean updateByBo(ContractQualificationApplyBo bo) {
        ContractQualificationApply update = BeanUtil.toBean(bo, ContractQualificationApply.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ContractQualificationApply entity) {
        // TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除资质申请
     */
    @Override
    @Transient
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {

        ContractQualificationApplyVo vo = baseMapper.selectVoById(ids.iterator().next());

        if (!STATUS_APPLY.equals(vo.getQualificationApplyStatus())) {
            throw new ServiceException("只有申请中的状态才可以删除");
        }
        ContractQualificationApplyNotesBo bo = new ContractQualificationApplyNotesBo();
        bo.setQualificationApplyId(ids.iterator().next());
        List<ContractQualificationApplyNotesVo> vos = contractQualificationApplyNotesService.queryList(bo);
        Collection<String> notesIds = new ArrayList<String>();
        for (ContractQualificationApplyNotesVo notesVo : vos) {
            notesIds.add(notesVo.getId());
        }
        contractQualificationApplyNotesService.deleteWithValidByIds(notesIds, false);

        return baseMapper.deleteBatchIds(ids) > 0;
    }

    /**
     * 资质申请-申请通过
     */
    @Override
    @Transient
    public Boolean applyPass(ContractQualificationApplyBo bo) {

        ContractQualificationApplyVo vo = baseMapper.selectVoById(bo.getId());

        if (!STATUS_APPLY.equals(vo.getQualificationApplyStatus())) {
            throw new ServiceException("当前申请不处于申请中的状态");
        }

        ContractQualificationApplyBo updateBo = new ContractQualificationApplyBo();
        updateBo.setId(bo.getId());
        updateBo.setQualificationApplyStatus(STATUS_PASS);
        ContractQualificationApply update = BeanUtil.toBean(updateBo, ContractQualificationApply.class);
        update.setApprovePassTime(new Date());
        List<ContractQualificationApplyNotesVo> notesList =
            contractQualificationApplyNotesService.selectListByApplyId(vo.getId());
        for (ContractQualificationApplyNotesVo notesVo : notesList) {
            ContractQualificationApplyNotesBo notesBo = new ContractQualificationApplyNotesBo();
            notesBo.setId(notesVo.getId());
            notesBo.setQualificationApplyStatus(STATUS_PASS);
            notesBo.setApprovePassTime(new Date());
            contractQualificationApplyNotesService.updateByBo(notesBo);
        }

        // 推送消息，提醒审核发起人
        Map<String, String> map = new HashMap<String, String>();
        map.put("date", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", new Date()));
        pushNotifyUtil.sendMessage("CERT_BORROW_PASS", map, "" + bo.getQualificationApplyUser());

        return baseMapper.updateById(update) > 0;
    }

    /**
     * 资质申请-拒绝申请
     */
    @Override
    @Transient
    public Boolean applyRefuse(ContractQualificationApplyBo bo) {

        ContractQualificationApplyVo vo = baseMapper.selectVoById(bo.getId());

        if (!STATUS_APPLY.equals(vo.getQualificationApplyStatus())) {
            throw new ServiceException("当前申请不处于申请中的状态");
        }
        if (StringUtils.isEmpty(bo.getQualificationRefuseReason())) {
            throw new ServiceException("拒绝原因不能为空");
        }

        ContractQualificationApplyBo updateBo = new ContractQualificationApplyBo();
        updateBo.setId(bo.getId());
        updateBo.setQualificationApplyStatus(STATUS_REFUSE);
        updateBo.setQualificationRefuseReason(bo.getQualificationRefuseReason());
        ContractQualificationApply update = BeanUtil.toBean(updateBo, ContractQualificationApply.class);

        List<ContractQualificationApplyNotesVo> notesList =
            contractQualificationApplyNotesService.selectListByApplyId(vo.getId());
        for (ContractQualificationApplyNotesVo notesVo : notesList) {
            ContractQualificationApplyNotesBo notesBo = new ContractQualificationApplyNotesBo();
            notesBo.setId(notesVo.getId());
            notesBo.setQualificationApplyStatus(STATUS_REFUSE);
            notesBo.setQualificationRefuseReason(bo.getQualificationRefuseReason());
            contractQualificationApplyNotesService.updateByBo(notesBo);
        }
        
        // 推送消息，提醒审核发起人
        Map<String, String> map = new HashMap<String, String>();
        map.put("date", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", new Date()));
        pushNotifyUtil.sendMessage("CERT_BORROW_NO_PASS", map, "" + bo.getQualificationApplyUser());
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 获取资质文件
     */
    @Override
    public ContractQualificationApplyVo queryFilesById(@NotNull(message = "主键不能为空") String id) {
        ContractQualificationApplyVo vo = baseMapper.selectVoById(id);
        List<ContractQualificationAttachmentVo> newList = new ArrayList<ContractQualificationAttachmentVo>();
        vo.setQualificationFilesArray(newList);
        List<ContractQualificationApplyNotesVo> notesList =
            contractQualificationApplyNotesService.selectListByApplyId(vo.getId());
        for (ContractQualificationApplyNotesVo contractQualificationApplyNotesVo : notesList) {
            ConfQualificationVo confQualificationVo =
                confQualificationService.queryById(contractQualificationApplyNotesVo.getQualificationId());
            List<ContractQualificationAttachmentVo> linkVos = JsonUtil
                .getJsonToList(confQualificationVo.getQualificationFiles(), ContractQualificationAttachmentVo.class);
            if (StringUtils.isNotEmpty(vo.getQualificationFilesArray())) {
                vo.getQualificationFilesArray().addAll(linkVos);
            } else {
                vo.setQualificationFilesArray(linkVos);
            }
        }
        return vo;
    }

    /**
     * 归还资质借阅
     */
    @Override
    @Transient
    public Boolean preBack(String id) {
        if (StringUtils.isEmpty(id)) {
            throw new ServiceException("id不能为空");
        }
        ContractQualificationApplyVo vo = baseMapper.selectVoById(id);
        // 只有审批通过的数据才可归还
        if (!STATUS_PASS.equals(vo.getQualificationApplyStatus())) {
            throw new ServiceException("只有审批通过后的资质借阅才可归还");
        }
        Date date = new Date();
        ContractQualificationApply contractQualificationApply = new ContractQualificationApply();
        contractQualificationApply.setId(id);
        contractQualificationApply.setQualificationApplyStatus(STATUS_PRE_BACK);
        contractQualificationApply.setBackTime(date);

        List<ContractQualificationApplyNotesVo> notesList =
            contractQualificationApplyNotesService.selectListByApplyId(id);
        for (ContractQualificationApplyNotesVo contractQualificationApplyNotesVo : notesList) {
            ContractQualificationApplyNotesBo notesBo = new ContractQualificationApplyNotesBo();
            notesBo.setId(contractQualificationApplyNotesVo.getId());
            notesBo.setQualificationApplyStatus(STATUS_PRE_BACK);
            notesBo.setBackTime(date);
            contractQualificationApplyNotesService.updateByBo(notesBo);
        }
        return baseMapper.updateById(contractQualificationApply) > 0;
    }
    
	@Override
	@Transient
	public void qualificationsReturn() {
    	UpdateWrapper<ContractQualificationApply> updateWrapper = new UpdateWrapper<>();
        updateWrapper.le("back_pre_time", new Timestamp(System.currentTimeMillis()));
        updateWrapper.eq("qualification_apply_status", STATUS_PASS);//申请成功
        updateWrapper.set("qualification_apply_status", STATUS_PRE_BACK);//已归还
        updateWrapper.set("back_time", new Timestamp(System.currentTimeMillis()));//实际归还时间
        baseMapper.update(null, updateWrapper);
        
        UpdateWrapper<ContractQualificationApplyNotes> notesUpdateWrapper = new UpdateWrapper<>();
        notesUpdateWrapper.le("back_pre_time", new Timestamp(System.currentTimeMillis()));
        notesUpdateWrapper.eq("qualification_apply_status", STATUS_PASS);//申请成功
        notesUpdateWrapper.set("qualification_apply_status", STATUS_PRE_BACK);//已归还
        notesUpdateWrapper.set("back_time", new Timestamp(System.currentTimeMillis()));//实际归还时间
        contractQualificationApplyNotesMapper.update(null, notesUpdateWrapper);
	}
}
