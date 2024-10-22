package com.ruoyi.conf.service.impl;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.domain.WorkHandover;
import com.ruoyi.conf.domain.bo.WorkContractBo;
import com.ruoyi.conf.domain.bo.WorkHandoverBo;
import com.ruoyi.conf.domain.vo.WorkHandoverVo;
import com.ruoyi.conf.mapper.WorkHandoverMapper;
import com.ruoyi.conf.service.IWorkHandoverService;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.ContractFulfilTask;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.domain.vo.ContractFulfilTaskVo;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.mapper.ContractFulfilTaskMapper;
import com.ruoyi.system.domain.vo.SysUserDeptVo;
import com.ruoyi.system.domain.vo.SysUserRoleVo;
import com.ruoyi.system.domain.vo.SysUserWithDeprtAndPost;
import com.ruoyi.system.mapper.SysDeptMapper;
import com.ruoyi.system.mapper.SysRoleMapper;
import com.ruoyi.system.mapper.SysUserDeptMapper;
import com.ruoyi.system.mapper.SysUserMapper;

import lombok.RequiredArgsConstructor;

/**
 * 工作交接Service业务层处理
 *
 * @author xiaolei
 * @date 2022-09-14
 */
@RequiredArgsConstructor
@Service
public class WorkHandoverServiceImpl implements IWorkHandoverService {

    private final WorkHandoverMapper baseMapper;

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private SysDeptMapper sysDeptMapper;

    @Autowired
    private SysRoleMapper sysRoleMapper;

    @Autowired
    private ContractDraftMapper contractDraftMapper;

    @Autowired
    private ContractFulfilTaskMapper contractFulfilTaskMapper;
    @Autowired
    private SysUserDeptMapper sysUserDeptMapper;

    /**
     * 查询工作交接列表
     */
    @Override
    public TableDataInfo<WorkHandoverVo> queryPage(PageQuery pageQuery, WorkHandoverBo bo) {
        QueryWrapper<WorkHandover> lqw = buildQueryWrapper(bo);
        Page<WorkHandoverVo> page = baseMapper.pageWorkHandover(pageQuery.build(), lqw);
        return TableDataInfo.build(page);
    }

    private QueryWrapper<WorkHandover> buildQueryWrapper(WorkHandoverBo bo) {
        QueryWrapper<WorkHandover> wrapper = Wrappers.query();
        wrapper.like(StringUtils.isNotBlank(bo.getFromUserName()), "w.FROM_USER_NAME", bo.getFromUserName());
        wrapper.like(StringUtils.isNotBlank(bo.getToUserName()), "w.TO_USER_NAME", bo.getToUserName());
        wrapper.eq(StringUtils.isNotBlank(bo.getContractId()), "w.CONTRACT_ID", bo.getContractId());

        if (bo.getCreateTimeRange() != null) {
            try {
                String startTime = bo.getCreateTimeRange()[0];
                String endTime = bo.getCreateTimeRange()[1];
                Timestamp s =
                    new Timestamp(DateUtils.parseDate(startTime + " 00:00:00", "yyyy-MM-dd HH:mm:ss").getTime());
                Timestamp e =
                    new Timestamp(DateUtils.parseDate(endTime + " 00:00:00", "yyyy-MM-dd HH:mm:ss").getTime());
                wrapper.ge("w.CREATE_TIME", s);
                wrapper.le("w.CREATE_TIME", e);
            } catch (Exception e) {
                throw new RuntimeException("格式化时间奥错", e);
            }
        }
        wrapper.orderByDesc("w.CREATE_TIME");
        return wrapper;
    }

    /**
     * 新增工作交接
     */
    @Override
    @Transactional
    public Boolean insertByBo(WorkHandoverBo bo, List<ContractDraft> contractDrafts, List<ContractFulfilTask> tasks,
        List<WorkHandover> inserts) {
        //
        contractDraftMapper.updateBatchById(contractDrafts);
        contractFulfilTaskMapper.updateBatchById(tasks);
        return baseMapper.insertBatch(inserts, inserts.size());
    }

    public TableDataInfo<SysUserWithDeprtAndPost> pageUser(SysUser user, PageQuery pageQuery) {
        Page<SysUserWithDeprtAndPost> page = sysUserMapper.pageUser(pageQuery.build(), buildUserQueryWrapper(user));

        List userIds = page.getRecords().stream().map(SysUserWithDeprtAndPost::getUserId).collect(Collectors.toList());
        if (userIds.size() > 0) {
            QueryWrapper<SysUserRoleVo> wrapper = Wrappers.query();
            wrapper.in("u.user_id", userIds);
            List<SysUserRoleVo> sysPostVos = sysRoleMapper.selectRolesByUserIds(wrapper);
            Map<Long, String> map = sysPostVos.stream().collect(Collectors.groupingBy(SysUserRoleVo::getUserId,
                Collectors.mapping(SysUserRoleVo::getRoleName, Collectors.joining(","))));
            for (SysUserWithDeprtAndPost uwdp : page.getRecords()) {
                uwdp.setRoleName(map.get(uwdp.getUserId()));
            }

            QueryWrapper<SysUserDeptVo> deptWrapper = Wrappers.query();
            deptWrapper.in("u.user_id", userIds); 
            List<SysUserDeptVo> sysDeptVos = sysUserDeptMapper.getListJoinUser(deptWrapper);
            Map<Long, String> deptMap = sysDeptVos.stream().collect(Collectors.groupingBy(SysUserDeptVo::getUserId,
                Collectors.mapping(SysUserDeptVo::getDeptName, Collectors.joining(","))));
            for (SysUserWithDeprtAndPost uwdp : page.getRecords()) {
                uwdp.setDepartName(deptMap.get(uwdp.getUserId())); 
            }

        }
        return TableDataInfo.build(page);
    }

    private Wrapper<SysUser> buildUserQueryWrapper(SysUser user) {
        QueryWrapper<SysUser> wrapper = Wrappers.query();
        wrapper.like(StringUtils.isNotBlank(user.getUserName()), "u.user_name", user.getUserName());
        wrapper.like(StringUtils.isNotBlank(user.getNickName()), "u.nick_name", user.getNickName());
        return wrapper;
    }

    public TableDataInfo<ContractDraftVo> listContracts(WorkContractBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ContractDraft> lqw = Wrappers.lambdaQuery();

        if (StringUtils.isNotBlank(bo.getContractName())) {
            lqw.and(queryWrapper -> queryWrapper.like(ContractDraft::getContractName, bo.getContractName()).or()
                .like(ContractDraft::getContractCode, bo.getContractName()));
        }
        lqw.and(queryWrapper -> queryWrapper.eq(ContractDraft::getDrafterId, bo.getUserId()).or()
            .eq(ContractDraft::getContractChargeId, bo.getUserId()));
        Page<ContractDraftVo> page = contractDraftMapper.selectVoPage(pageQuery.build(), lqw);
        for (ContractDraftVo vo : page.getRecords()) {
            if (bo.getUserId().toString().equals(vo.getContractChargeId())
                && bo.getUserId().toString().equals(vo.getDrafterId())) {
                vo.setContractRole("拟稿人、负责人 ");
            } else {
                if (bo.getUserId().toString().equals(vo.getContractChargeId())) {
                    vo.setContractRole("负责人");
                } else {
                    vo.setContractRole("拟稿人");
                }
            }
        }
        return TableDataInfo.build(page);
    }

    public List<ContractDraftVo> listContracts(Long userId, String[] contractIds) {
        if (contractIds == null || contractIds.length == 0) {
            return new ArrayList<ContractDraftVo>();
        }
        List<ContractDraftVo> list =
            contractDraftMapper.selectVoBatchIds(Arrays.asList(contractIds), ContractDraftVo.class);
        for (ContractDraftVo vo : list) {
            if (userId.toString().equals(vo.getContractChargeId()) && userId.toString().equals(vo.getDrafterId())) {
                vo.setContractRole("拟稿人、负责人");
            } else {
                if (userId.toString().equals(vo.getContractChargeId())) {
                    vo.setContractRole("负责人");
                } else {
                    vo.setContractRole("拟稿人");
                }
            }
        }
        return list;
    }

    public TableDataInfo<ContractFulfilTaskVo> listTasks(WorkContractBo bo, PageQuery pageQuery) {
        QueryWrapper<ContractFulfilTask> lqw = Wrappers.query();
        lqw.eq("TASK.ASSIGNEE_USER_ID", bo.getUserId());
        if (StringUtils.isNotBlank(bo.getContractName())) {
            lqw.and(queryWrapper -> queryWrapper.like("DRAFT.CONTRACT_NAME", bo.getContractName()).or()
                .like("DRAFT.CONTRACT_CODE", bo.getContractName()));
        }
        Page<ContractFulfilTaskVo> page = contractFulfilTaskMapper.getPageJoinContract(pageQuery.build(), lqw);
        return TableDataInfo.build(page);
    }

    public List<ContractFulfilTaskVo> listTasks(String[] taskIds) {
        if (taskIds == null || taskIds.length == 0) {
            return new ArrayList<ContractFulfilTaskVo>();
        }

        List<Long> ids =
            Arrays.asList(taskIds).stream().map(s -> Long.parseLong(s.trim())).collect(Collectors.toList());
        QueryWrapper<ContractFulfilTask> lqw = Wrappers.query();
        lqw.in("TASK.id", ids);
        PageQuery p2 = new PageQuery();
        p2.setPageNum(1);
        p2.setPageSize(10000);
        Page<ContractFulfilTaskVo> page = contractFulfilTaskMapper.getPageJoinContract(p2.build(), lqw);
        return page.getRecords();
    }

}
