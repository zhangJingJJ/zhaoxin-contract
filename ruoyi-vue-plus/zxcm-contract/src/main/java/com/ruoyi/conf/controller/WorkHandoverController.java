package com.ruoyi.conf.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.domain.WorkHandover;
import com.ruoyi.conf.domain.bo.WorkContractBo;
import com.ruoyi.conf.domain.bo.WorkHandoverBo;
import com.ruoyi.conf.domain.vo.WorkHandoverVo;
import com.ruoyi.conf.service.IWorkHandoverService;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.ContractFulfilTask;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.domain.vo.ContractFulfilTaskVo;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.notify.util.PushNotifyUtil;
import com.ruoyi.system.domain.vo.SysUserWithDeprtAndPost;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.ISysUserService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.bean.BeanUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

/**
 * 工作交接Controller
 *
 * @author xiaolei
 * @date 2022-09-14
 */
@Validated
@Api(value = "工作交接", tags = {"工作交接管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/conf/handover")
public class WorkHandoverController extends BaseController {

    @Autowired
    private IWorkHandoverService iWorkHandoverService;

    @Autowired
    private ISysUserService iSysUserService;

    @Autowired
    private ISysDeptService iSysDeptService;

    @Autowired
    private PushNotifyUtil pushNotifyUtil;

    @Autowired
    private ContractDraftMapper contractDraftMapper;

    /**
     * 查询人员列表-带部门和职位
     */
    @ApiOperation("查询人员列表-带部门和职位")
    @SaCheckPermission("conf:handover:query")
    @GetMapping("/userList")
    public TableDataInfo<SysUserWithDeprtAndPost> page(SysUser bo, PageQuery pageQuery) {
        TableDataInfo<SysUserWithDeprtAndPost> dataInfo = iWorkHandoverService.pageUser(bo, pageQuery);
        return dataInfo;
    }

    /**
     * 查询合同
     */
    @ApiOperation("查询待交接的合同")
    @SaCheckPermission("conf:handover:query")
    @GetMapping("/contractList")
    public TableDataInfo<ContractDraftVo> pageContract(WorkContractBo bo, PageQuery pageQuery) {
        TableDataInfo<ContractDraftVo> contracts = iWorkHandoverService.listContracts(bo, pageQuery);
        return contracts;
    }

    /**
     * 查询任务
     */
    @ApiOperation("查询合同任务")
    @SaCheckPermission("conf:handover:query")
    @GetMapping("/taskList")
    public TableDataInfo<ContractFulfilTaskVo> pageTask(WorkContractBo bo, PageQuery pageQuery) {
        TableDataInfo<ContractFulfilTaskVo> tasks = iWorkHandoverService.listTasks(bo, pageQuery);
        return tasks;
    }

    /**
     * 查询移交记录
     */
    @ApiOperation("查询移交记录")
    @SaCheckPermission("conf:handover:query")
    @GetMapping("/page")
    public TableDataInfo<WorkHandoverVo> page(WorkHandoverBo bo, PageQuery pageQuery) {
        TableDataInfo<WorkHandoverVo> tasks = iWorkHandoverService.queryPage(pageQuery, bo);
        return tasks;
    }

    /**
     * 移交开始
     */
    @ApiOperation("提交移交记录")
    @SaCheckPermission("conf:handover:save")
    @Log(title = "移交记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping
    @Transactional
    public R<Void> save(@Validated(AddGroup.class) @RequestBody WorkHandoverBo bo) {
        //
        SysUser sysUser = iSysUserService.selectUserById(bo.getToUserId());
        SysDept sysDept = iSysDeptService.selectDeptById(bo.getToUserDepartId());
        bo.setToUserDepart(sysDept.getDeptName());
        bo.setToUserName(sysUser.getNickName());

        List<ContractDraftVo> contractDraftVos =
            iWorkHandoverService.listContracts(bo.getFromUserId(), bo.getSelectContractIds());
        List<WorkHandover> inserts = new ArrayList<>();
        List<ContractDraft> contractDrafts = new ArrayList<>();
        for (ContractDraftVo vo : contractDraftVos) {
            //
            boolean isBoth = false;
            if (StringUtils.equals(vo.getContractChargeId(), bo.getFromUserId().toString())
                && StringUtils.equals(vo.getDrafterId(), bo.getFromUserId().toString())) {
                ContractDraft cd = this.contractDraftMapper.selectById(vo.getId());
                cd.setId(vo.getId());
                cd.setContractChargeId(bo.getToUserId().toString());
                cd.setContractChargeName(bo.getToUserName());
                cd.setDrafterId(bo.getToUserId().toString());
                cd.setDrafterName(bo.getToUserName());
                contractDrafts.add(cd);
                isBoth = true;
            }

            if (StringUtils.equals(vo.getContractChargeId(), bo.getFromUserId().toString())) {// 负责人
                WorkHandover w = BeanUtil.toBean(bo, WorkHandover.class);
                w.setContractId(vo.getId());
                w.setHandoverRole("合同负责人");
                inserts.add(w);
                if (!isBoth) {
                    ContractDraft cd = this.contractDraftMapper.selectById(vo.getId());
                    cd.setId(vo.getId());
                    cd.setContractChargeId(bo.getToUserId().toString());
                    cd.setContractChargeName(bo.getToUserName());
                    contractDrafts.add(cd);
                }
            }
            if (StringUtils.equals(vo.getDrafterId(), bo.getFromUserId().toString())) {// 草拟人
                WorkHandover w = BeanUtil.toBean(bo, WorkHandover.class);
                w.setContractId(vo.getId());
                w.setHandoverRole("合同草拟人");
                inserts.add(w);
                if (!isBoth) {
                    ContractDraft cd = this.contractDraftMapper.selectById(vo.getId());
                    cd.setId(vo.getId());
                    cd.setDrafterId(bo.getToUserId().toString());
                    cd.setDrafterName(bo.getToUserName());
                    contractDrafts.add(cd);
                }
            }
        }

        List<ContractFulfilTask> tasks = new ArrayList<>();
        List<ContractFulfilTaskVo> contractFulfilTaskVos = iWorkHandoverService.listTasks(bo.getSelectTaskIds());
        for (ContractFulfilTaskVo vo : contractFulfilTaskVos) {
            WorkHandover w = BeanUtil.toBean(bo, WorkHandover.class);
            w.setContractId(vo.getContractId() == null ? "" : vo.getContractId().toString());
            w.setHandoverRole("任务执行人");
            w.setTaskId(vo.getId());
            w.setTaskName(vo.getName());
            inserts.add(w);

            ContractFulfilTask task = new ContractFulfilTask();
            task.setId(vo.getId());
            task.setAssignee(bo.getToUserName());
            task.setAssigneeUserId(bo.getToUserId());
            tasks.add(task);
        }
        if (contractDrafts.size() + tasks.size() > 0) {
            R<Void> r = toAjax(iWorkHandoverService.insertByBo(bo, contractDrafts, tasks, inserts) ? 1 : 0);
            // 发送消息，在事务外
            Map<String, String> map = new HashMap<String, String>();
            map.put("num", contractDrafts.size() + "");
            map.put("user1", bo.getFromUserName());
            map.put("user2", bo.getToUserName());

            pushNotifyUtil.sendMessage("WORK_HANDOVER", map, bo.getToUserId() + "");
            pushNotifyUtil.sendMessage("WORK_HANDOVER", map, bo.getFromUserId() + "");
            return r;
        }
        return toAjax(0);
    }

}
