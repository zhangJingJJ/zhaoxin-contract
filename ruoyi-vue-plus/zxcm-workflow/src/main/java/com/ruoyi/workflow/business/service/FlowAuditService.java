package com.ruoyi.workflow.business.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.activiti.engine.ActivitiException;
import org.activiti.engine.TaskService;
import org.activiti.engine.runtime.ProcessInstance;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.contract.domain.ContractAuditForm;
import com.ruoyi.contract.domain.ContractChangeForm;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.bo.ContractDraftFilesBo;
import com.ruoyi.contract.mapper.ContractAuditFormMapper;
import com.ruoyi.contract.mapper.ContractChangeFormMapper;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.service.IContractAuditService;
import com.ruoyi.contract.service.IContractChangeFormService;
import com.ruoyi.contract.service.impl.ContractDraftServiceImpl;
import com.ruoyi.event.AuditFlowEvent;
import com.ruoyi.event.ChangeFlowEvent;
import com.ruoyi.system.domain.SysPosition;
import com.ruoyi.system.domain.SysUserPost;
import com.ruoyi.system.domain.vo.SysUserPostVo;
import com.ruoyi.system.mapper.SysDeptMapper;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.ISysPositionService;
import com.ruoyi.workflow.engine.entity.TaskVo;
import com.ruoyi.workflow.engine.service.IProcessService;
import com.ruoyi.workflow.engine.service.impl.ProcessServiceImpl;
import com.ruoyi.workflow.engine.util.FlowUtil;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import jodd.util.StringUtil;

@Service
public class FlowAuditService {
    @Autowired
    private IProcessService processService;
    @Autowired
    private ContractAuditFormMapper contractAuditFormMapper;
    @Autowired
    private IContractAuditService contractAuditService;
    @Autowired
    private ContractChangeFormMapper contractChangeFormMapper;
    @Autowired
    private IContractChangeFormService contractChangeFormService;
    @Autowired
    private SysDeptMapper sysDeptMapper;
    @Autowired
    private SysUserMapper sysUserMapper;
    @Autowired
    private AsyncUpdateService asyncUpdateService;
    @Autowired
    private ISysDeptService sysDeptService;
    @Autowired
    private ContractDraftMapper contractDraftMapper;
    @Autowired
    private ContractDraftServiceImpl contractDraftService;
    @Autowired
    private ISysPositionService sysPositionService;
    @Autowired
    private TaskService taskService;
    @Autowired
    private FlowUtil flowUtil;

    // 发起审批流程
    @EventListener
    public void start(AuditFlowEvent event) {
        if (event.getType().equals(AuditFlowEvent.TYPE_START)) {
            // 发起流程
            Map<String, Object> variables = new HashMap<>();
            // 封装合同基本信息，以实现排他网关的条件判断
            variables.put("CONTRACT_ID", ""+event.getContractDraft().getId());
            variables.put("签约主体", event.getForm().getSubjectNames()); // 签约主体
            variables.put("合作方", event.getForm().getPartnerNames()); // 相对方
            variables.put("合同名", event.getForm().getContractName()); // 合同名
            variables.put("收支类型", event.getForm().getInouttype()); // 收支类型
            variables.put("合同金额", event.getForm().getAmount()); // 合同金额
            variables.put("币种", event.getForm().getCurrency()); // 币种
            // variables.put("所属项目", event.getForm().getProjectId()); //所属项目
            variables.put("生效时间", event.getForm().getEffectiveTime()); // 生效时间
            variables.put("截止时间", event.getForm().getEndTime()); // 截止时间
            variables.put("印章类型", event.getForm().getStampType()); // 印章类型
            variables.put("盖章顺序", event.getForm().getStampOrder()); // 盖章顺序
            variables.put("合同类型", event.getContractDraft().getContractTypeName());
            variables.put("apply", LoginHelper.getLoginUser().getUsername());
            variables.put("applyName", LoginHelper.getLoginUser().getNickName());
            variables.put("remarks", event.getForm().getRemarks());
            variables.put("applyTime", DateUtils.getTime());
            variables.put("applyDeptName", event.getForm().getApplyDeptName());
            variables.put("applyDept", event.getForm().getApplyDept());
            variables.put("isTemplate", event.getForm().getIsTemplate());

            // 注入deptLeader
            SysUser deptUser = sysDeptService.getDeptLeader(event.getForm().getApplyDept().toString());
            variables.put("deptLeader", deptUser.getUserName());// 部门负责人

            try {
                // 注入公司负责人
                SysUser companyUser = sysDeptService.getCompanyLeader(event.getForm().getApplyDept().toString());
                variables.put("companyLeader", companyUser.getUserName());// 公司负责人
            } catch (Exception e) {
                // 为了兼容旧系统，如果没有公司也允许通过
            }

            // 注入岗位信息
            List<SysPosition> positions =
                sysPositionService.getAllPositionByDept(event.getForm().getApplyDept().toString());
            if(positions.size()>0) {
                List<SysUserPostVo> users = sysPositionService
                    .getPositionUser(positions.stream().map(SysPosition::getId).collect(Collectors.toList()));
                Map<String, List<SysUserPostVo>> groupedUser =
                    users.stream().collect(Collectors.groupingBy(SysUserPostVo::getPostId));
                for (SysPosition p : positions) {
                    List<SysUserPostVo> user = groupedUser.get(p.getId());
                    if (user == null || user.size() == 0) {
                        continue;
                    }
                    List<String> usernames = user.stream().map(SysUserPostVo::getUsername).collect(Collectors.toList());
    
                    variables.put("P_" + p.getFlowCode(), StringUtil.join(usernames, ",")); // 用于或签
                    variables.put("P_" + p.getFlowCode() + "_LIST", usernames); // 用于会签
                }
            }

            // 注入扩展字段
            String extData = event.getForm().getExtData();
            if (StringUtils.isNotEmpty(extData)) {
                JSONObject object = JSONUtil.parseObj(extData);
                for (String s : object.keySet()) {
                    variables.put(s, object.getStr(s));
                }
            }
            // flowUtil.validateFlow(event.getForm().getInstanceDefKey(), variables);
            try {
                ProcessInstance instance = processService.submitApply(event.getForm().getId(),
                    event.getForm().getInstanceDefKey(), event.getForm().getContractName(),
                    event.getContractDraft().getContractCode(), event.getForm().getAuditCode(), "audit", variables);
                ContractAuditForm form = event.getForm();
                form.setInstanceId(instance.getId());
                // 业务表更新流程id
                contractAuditFormMapper.updateById(form);
                // 更新当前任务
                List<org.activiti.engine.task.Task> tasks =
                    taskService.createTaskQuery().processInstanceId(instance.getProcessInstanceId()).list();
                asyncUpdateService.updateAuditTaskInfo(tasks);;
            } catch (ActivitiException ae) {
                if (StringUtils.isNotEmpty(ae.getMessage()) && ae.getMessage().contains("Unknown property")) {
                    throw new ServiceException("获取下一个审批人数据出错，请检查流程或者用户岗位配置信息");
                }
                throw new ServiceException("流程处理失败");
            } catch (ServiceException e) {
                throw new ServiceException(e.getMessage());
            } catch (Exception e) {
                e.printStackTrace();
                throw new ServiceException("发起流程失败");
            }
        }
    }

    // 发起变更审批流程
    @EventListener
    public void startChange(ChangeFlowEvent event) {
        if (event.getType().equals(ChangeFlowEvent.TYPE_START)) {
            // 发起流程
            Map<String, Object> variables = new HashMap<>();

            // 封装合同基本信息，以实现排他网关的条件判断
            variables.put("CONTRACT_ID", ""+event.getForm().getContractId());
            variables.put("签约主体", event.getForm().getSubjectNames()); // 签约主体
            variables.put("合作方", event.getForm().getPartnerNames()); // 相对方
            variables.put("合同名", event.getForm().getContractName()); // 合同名
            variables.put("收支类型", event.getForm().getInouttype()); // 收支类型
            variables.put("合同金额", event.getForm().getAmount()); // 合同金额
            variables.put("合同类型", event.getDraft().getContractTypeName());
            variables.put("币种", event.getForm().getCurrency()); // 币种
            variables.put("所属项目", event.getForm()); // 所属项目
            variables.put("生效时间", event.getForm().getEffectiveTime()); // 生效时间
            variables.put("截止时间", event.getForm().getEndTime()); // 截止时间
            variables.put("印章类型", event.getForm().getStampType()); // 印章类型
            variables.put("盖章顺序", event.getForm().getStampOrder()); // 盖章顺序
            variables.put("apply", LoginHelper.getLoginUser().getUsername());
            variables.put("applyName", LoginHelper.getLoginUser().getNickName());
            variables.put("remarks", event.getForm().getChangeReason());
            variables.put("applyTime", DateUtils.getTime());
            variables.put("applyDeptName", event.getForm().getApplyDeptName());
            variables.put("applyDept", event.getForm().getApplyDept());

            // 注入deptLeader
            SysUser deptUser = sysDeptService.getDeptLeader(event.getForm().getApplyDept().toString());
            variables.put("deptLeader", deptUser.getUserName());// 部门负责人

            try {
                // 注入公司负责人
                SysUser companyUser = sysDeptService.getCompanyLeader(event.getForm().getApplyDept().toString());
                variables.put("companyLeader", companyUser.getUserName());// 公司负责人
            } catch (Exception e) {
                // 为了兼容旧系统，如果没有公司也允许通过
            }

            // 注入岗位信息
            List<SysPosition> positions =
                sysPositionService.getAllPositionByDept(event.getForm().getApplyDept().toString());
            if(positions.size()>0) {
                List<SysUserPostVo> users = sysPositionService
                    .getPositionUser(positions.stream().map(SysPosition::getId).collect(Collectors.toList()));
                Map<String, List<SysUserPostVo>> groupedUser =
                    users.stream().collect(Collectors.groupingBy(SysUserPostVo::getPostId));
                for (SysPosition p : positions) {
                    List<SysUserPostVo> user = groupedUser.get(p.getId());
                    if (user == null || user.size() == 0) {
                        continue;
                    }
                    List<String> usernames = user.stream().map(SysUserPostVo::getUsername).collect(Collectors.toList());
    
                    variables.put("P_" + p.getFlowCode(), StringUtil.join(usernames, ",")); // 用于或签
                    variables.put("P_" + p.getFlowCode() + "_LIST", usernames); // 用于会签
                }
            }

            // 注入扩展字段
            String extData = event.getForm().getExtData();
            if (StringUtils.isNotEmpty(extData)) {
                JSONObject object = JSONUtil.parseObj(extData);
                for (String s : object.keySet()) {
                    variables.put(s, object.getStr(s));
                }
            }
            // flowUtil.validateFlow(event.getForm().getInstanceDefKey(), variables);
            try {
                ProcessInstance instance = processService.submitApply(event.getForm().getId(),
                    event.getForm().getInstanceDefKey(), event.getForm().getContractName(),
                    event.getForm().getContractCode(), event.getForm().getChangeCode(), "change", variables);
                ContractChangeForm form = event.getForm();
                form.setInstanceId(instance.getId());
                // 业务表更新流程id
                contractChangeFormMapper.updateById(form);
                // 更新当前任务
                List<org.activiti.engine.task.Task> tasks =
                    taskService.createTaskQuery().processInstanceId(instance.getProcessInstanceId()).list();
                asyncUpdateService.updateChangeTaskInfo(tasks);
            } catch (ActivitiException ae) {
                if (StringUtils.isNotEmpty(ae.getMessage()) && ae.getMessage().contains("Unknown property")) {
                    throw new ServiceException("获取下一个审批人数据出错，请检查流程或者用户岗位配置信息");
                }
                throw new ServiceException("流程处理失败");
            } catch (ServiceException e) {
                throw new ServiceException(e.getMessage());
            } catch (Exception e) {
                e.printStackTrace();
                throw new ServiceException("发起流程失败");
            }
        }
    }

    // 审批成功
    public void auditSuccess(String type, String instanceId) {

        if (type.equals("audit")) {
            // 设置合同为审批成功
            LambdaQueryWrapper<ContractAuditForm> lqw = Wrappers.lambdaQuery();
            lqw.eq(ContractAuditForm::getInstanceId, instanceId);
            ContractAuditForm form = contractAuditFormMapper.selectOne(lqw);
            contractAuditService.complete(form.getContractId());
        }

        if (type.equals("change")) {
            // 设置合同变更单为审批成功
            LambdaQueryWrapper<ContractChangeForm> lqw = Wrappers.lambdaQuery();
            lqw.eq(ContractChangeForm::getInstanceId, instanceId);
            ContractChangeForm form = contractChangeFormMapper.selectOne(lqw);
            contractChangeFormService.auditSuccess(form.getId());
        }
    }

    // 审批失败
    public void auditFail(String type, String instanceId) {
        if (type.equals("audit")) {
            // 设置合同为审批失败
            LambdaQueryWrapper<ContractAuditForm> lqw = Wrappers.lambdaQuery();
            lqw.eq(ContractAuditForm::getInstanceId, instanceId);
            ContractAuditForm form = contractAuditFormMapper.selectOne(lqw);
            contractAuditService.reject(form.getContractId());
        }

        if (type.equals("change")) {
            // 设置合同变更单为审批失败
            LambdaQueryWrapper<ContractChangeForm> lqw = Wrappers.lambdaQuery();
            lqw.eq(ContractChangeForm::getInstanceId, instanceId);
            ContractChangeForm form = contractChangeFormMapper.selectOne(lqw);
            contractChangeFormService.auditFail(form.getId());
        }
    }

    // 审批撤销
    public void auditCancel(String type, String instanceId) {
        if (type.equals("audit")) {
            // 设置合同为审批失败
            LambdaQueryWrapper<ContractAuditForm> lqw = Wrappers.lambdaQuery();
            lqw.eq(ContractAuditForm::getInstanceId, instanceId);
            ContractAuditForm form = contractAuditFormMapper.selectOne(lqw);
            contractAuditService.cancel(form.getContractId());
        }

        if (type.equals("change")) {
            // 设置合同变更单为审批失败
            LambdaQueryWrapper<ContractChangeForm> lqw = Wrappers.lambdaQuery();
            lqw.eq(ContractChangeForm::getInstanceId, instanceId);
            ContractChangeForm form = contractChangeFormMapper.selectOne(lqw);
            contractChangeFormService.cancel(form.getId());
        }
    }

    public Map<String, String> getAuditWorkFlowInfo(String contractAuditId) {
        ContractAuditForm form = contractAuditFormMapper.selectById(contractAuditId);
        try {
            return processService.richProcessField(form);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new HashMap<String, String>();
    }

    public Map<String, String> getChangeWorkFlowInfo(String changeId) {
        ContractChangeForm form = contractChangeFormMapper.selectById(changeId);
        try {
            return processService.richProcessField(form);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new HashMap<String, String>();
    }

    /**
     * 将审批过程中的文件转为合同文件
     */
    @Transactional
    public void publishAuditFileToContract(String instanceId, String taskId) {
        // 查询审批单和合同信息
        LambdaQueryWrapper<ContractAuditForm> lqw = Wrappers.lambdaQuery();
        lqw.eq(ContractAuditForm::getInstanceId, instanceId);
        ContractAuditForm form = contractAuditFormMapper.selectOne(lqw);

        if (form != null && StringUtils.isNotEmpty(form.getModifyFiles())) {

            JSONObject object = JSONUtil.parseObj(form.getModifyFiles());
            if (!object.containsKey(taskId)) {
                return;
            }
            JSONArray array = object.getJSONArray(taskId);
            String mainFileName = "";
            String mainFileId = "";
            for (int i = 0; i < array.size(); i++) {
                JSONObject o = array.getJSONObject(i);
                String uid = o.getStr("uid");
                String name = o.getStr("name");
                String type = o.getStr("type");

                if (type.equals("0")) {
                    mainFileName = name;
                    mainFileId = uid;
                }
            }

            ContractDraft draft = contractDraftMapper.selectById(form.getContractId());
            String oldVersionName = draft.getFileGroupsVersionName();
            String num = oldVersionName.split("\\.")[1];
            Integer newNum = Integer.valueOf(num) + 1;
            String newVersionName = oldVersionName.split("\\.")[0] + "." + newNum;

            ContractDraftFilesBo bo = new ContractDraftFilesBo();
            bo.setContractDraftId(form.getContractId().toString());
            bo.setFileType(ContractDraftFilesBo.FILE_TYPE_CONTRACT);
            bo.setMainFileId(mainFileId);
            bo.setMainFileName(mainFileName);
            bo.setFileGroupsJson(array.toString());
            bo.setFileGroupsVersionName(newVersionName);

            contractDraftService.addNewVersion(bo);

            // 清空修订版内容
            this.cleanAuditFile(instanceId, taskId);
        }
    }

    @Transactional
    public void cleanAuditFile(String instanceId, String taskId) {
        // 查询审批单和合同信息
        LambdaQueryWrapper<ContractAuditForm> lqw = Wrappers.lambdaQuery();
        lqw.eq(ContractAuditForm::getInstanceId, instanceId);
        ContractAuditForm form = contractAuditFormMapper.selectOne(lqw);

        if (form != null) {
            // 清空修订版内容
            if (StringUtils.isNotEmpty(form.getModifyFiles())) {
                JSONObject object = JSONUtil.parseObj(form.getModifyFiles());
                if (object.containsKey(taskId)) {
                    object.remove(taskId);
                }
                form.setModifyFiles(object.toString());
            }
            this.contractAuditFormMapper.updateById(form);
        }
    }

    /**
     * 更新流程中的变量信息
     */
    public void updateInstanceProp(String taskId, String instanceId) {
        Object type = taskService.getVariable(taskId, ProcessServiceImpl.FLOW_TYPE);
        if (type != null) {
            if (type.toString().equals("audit") || type.toString().equals("change")) {
                try {
                    String userName = taskService.getVariable(taskId, "apply").toString();
                    String deptId = taskService.getVariable(taskId, "applyDept").toString();
                    SysUser applyUser = sysUserMapper.selectUserByUserName(userName);
                    // 注入deptLeader
                    SysUser deptUser = sysDeptService.getDeptLeader(deptId);
                    taskService.setVariable(taskId, "deptLeader", deptUser.getUserName());
                    try {
                        // 注入公司负责人
                        SysUser companyUser = sysDeptService.getCompanyLeader(deptId);
                        taskService.setVariable(taskId, "companyLeader", companyUser.getUserName());
                    } catch (Exception e) {
                        // 为了兼容旧系统，如果没有公司也允许通过
                    }

                    // 注入岗位信息
                    List<SysPosition> positions = sysPositionService.getAllPositionByDept(deptId);
                    if(positions.size()>0) {
                        List<SysUserPostVo> users = sysPositionService
                            .getPositionUser(positions.stream().map(SysPosition::getId).collect(Collectors.toList()));
                        Map<String, List<SysUserPostVo>> groupedUser =
                            users.stream().collect(Collectors.groupingBy(SysUserPostVo::getPostId));
                        for (SysPosition p : positions) {
                            List<SysUserPostVo> user = groupedUser.get(p.getId());
                            if (user == null || user.size() == 0) {
                                taskService.removeVariable(taskId, "P_" + p.getFlowCode());
                                taskService.removeVariable(taskId, "P_" + p.getFlowCode() + "_LIST");
                            } else {
                                List<String> usernames =
                                    user.stream().map(SysUserPostVo::getUsername).collect(Collectors.toList());
                                taskService.setVariable(taskId, "P_" + p.getFlowCode(), StringUtil.join(usernames, ","));// 用于或签
                                taskService.setVariable(taskId, "P_" + p.getFlowCode() + "_LIST", usernames);// 用于会签
                            }
                        }
                    }
                } catch (Exception e) {
                    // 由于旧数据、部门配置问题或者其他问题可能会导致更新数据失败。 更新失败暂时就保留原数据继续审核。
                }
            }
        }
    }
}
