package com.ruoyi.workflow.engine.service.impl;

import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.activiti.engine.ActivitiException;
import org.activiti.engine.HistoryService;
import org.activiti.engine.IdentityService;
import org.activiti.engine.ProcessEngine;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.TaskService;
import org.activiti.engine.history.HistoricActivityInstance;
import org.activiti.engine.history.HistoricActivityInstanceQuery;
import org.activiti.engine.history.HistoricProcessInstance;
import org.activiti.engine.history.HistoricProcessInstanceQuery;
import org.activiti.engine.history.HistoricTaskInstance;
import org.activiti.engine.history.HistoricVariableInstance;
import org.activiti.engine.impl.identity.Authentication;
import org.activiti.engine.impl.persistence.entity.TaskEntityImpl;
import org.activiti.engine.runtime.ProcessInstance;
import org.activiti.engine.runtime.ProcessInstanceQuery;
import org.activiti.engine.task.Comment;
import org.activiti.engine.task.DelegationState;
import org.activiti.engine.task.Task;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import com.alibaba.fastjson.JSON;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.workflow.business.service.AsyncUpdateService;
import com.ruoyi.workflow.business.service.FlowAuditService;
import com.ruoyi.workflow.engine.cmd.JumpAnyWhereCmd;
import com.ruoyi.workflow.engine.entity.HistoricActivity;
import com.ruoyi.workflow.engine.entity.MyApplyVo;
import com.ruoyi.workflow.engine.entity.TaskComment;
import com.ruoyi.workflow.engine.entity.TaskQuery;
import com.ruoyi.workflow.engine.entity.TaskVo;
import com.ruoyi.workflow.engine.event.WorkflowEvent;
import com.ruoyi.workflow.engine.mapper.TaskMapper;
import com.ruoyi.workflow.engine.service.IProcessService;
import com.ruoyi.workflow.engine.util.FlowUtil;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.json.JSONObject;
import lombok.AllArgsConstructor;

@Service
@Transactional
@AllArgsConstructor
public class ProcessServiceImpl implements IProcessService {

	protected final Logger logger = LoggerFactory.getLogger(ProcessServiceImpl.class);

	private IdentityService identityService;
	private TaskService taskService;
	private HistoryService historyService;
	private RuntimeService runtimeService;
	private SysUserMapper userMapper;
	private TaskMapper taskMapper;
	private ISysUserService sysUserService;
	private ContractDraftMapper contractDraftMapper;
	private ISysConfigService sysConfigService;
	private FlowUtil flowUtil;
	private AsyncUpdateService asyncUpdateService;
	private ProcessEngine processEngine;

	@Autowired
	private ApplicationEventPublisher applicationEventPublisher;

	public static final String INSTANCE_TITLE = "INSTANCE_TITLE";
	public static final String BUSINESS_NO = "BUSINESS_NO";
	public static final String FLOW_TYPE = "FLOW_TYPE";
	public static final String CONTRACT_NAME = "CONTRACT_NAME";
	public static final String CONTRACT_CODE = "CONTRACT_CODE";
	public static final String NEXT_TASK_ID = "NEXT_TASK_ID";
	public static final String CONTRACT_ID = "CONTRACT_ID";

	/**
	 * 提交申请
	 */
	@Override
	public ProcessInstance submitApply(Long businessId, String key, String title, String contractCode, String businessNo, String flowType)
			throws Exception {
		Map<String, Object> variables = new HashMap<String, Object>();
		variables.put(INSTANCE_TITLE, title);
		variables.put(BUSINESS_NO, businessNo);
		variables.put(FLOW_TYPE, flowType);
		variables.put(CONTRACT_NAME, title);
		variables.put(CONTRACT_CODE, contractCode);
		return this.submitApply(businessId, title, key, variables);
	}

	@Override
	public ProcessInstance submitApply(Long businessId, String key, String title, String contractCode, String businessNo, String flowType,
			Map<String, Object> variables) throws Exception {
		variables.put(INSTANCE_TITLE, title);
		variables.put(BUSINESS_NO, businessNo);
		variables.put(FLOW_TYPE, flowType);
		variables.put(CONTRACT_NAME, title);
		variables.put(CONTRACT_CODE, contractCode);
		return this.submitApply(businessId, title, key, variables);
	}

	private ProcessInstance submitApply(Long businessId, String name, String key, Map<String, Object> variables)
			throws Exception {

		String username = LoginHelper.getLoginUser().getUsername();

		// 用来设置启动流程的人员ID，引擎会自动把用户ID保存到activiti:initiator中
		identityService.setAuthenticatedUserId(username);
		// 启动流程时设置业务 key
		ProcessInstance instance = runtimeService.startProcessInstanceByKeyAndTenantId(key, businessId + "", variables,
				LoginHelper.getTenantId());
		// 设置流程实例的name
		runtimeService.setProcessInstanceName(instance.getId(), name);

		// 添加发起记录
		Authentication.setAuthenticatedUserId(LoginHelper.getLoginUser().getUsername());
		taskService.addComment(null, instance.getId(), "发起审批");
		
		List<org.activiti.engine.task.Task> tasks = taskService.createTaskQuery()
				.processInstanceId(instance.getProcessInstanceId()).list();

		if(tasks.size() == 1) {
			//配置了自动审核则跳过。
			if(flowUtil.skipSameAuditUser(instance.getProcessInstanceId(), tasks.get(0))) {
				Map<String,String> map = new HashMap<String,String>();
				map.put("comment", "自动同意");
				map.put("pass", "true");
				map.put("completeUser", LoginHelper.getLoginUser().getUsername());
				this.complete(tasks.get(0).getId(), instance.getProcessInstanceId(), JSON.toJSONString(map));
			} 
		} 
		return instance;
	}

	/** 驼峰转下划线 */
	private String humpToLine(String str) {
		Pattern humpPattern = Pattern.compile("[A-Z]");
		Matcher matcher = humpPattern.matcher(str);
		StringBuffer sb = new StringBuffer();
		while (matcher.find()) {
			matcher.appendReplacement(sb, "_" + matcher.group(0).toLowerCase());
		}
		matcher.appendTail(sb);
		return sb.toString();
	}

	/** 下划线转驼峰 */
	public static String lineToHump(String str) {
		str = str.toLowerCase();
		Pattern linePattern = Pattern.compile("_(\\w)");
		Matcher matcher = linePattern.matcher(str);
		StringBuffer sb = new StringBuffer();
		while (matcher.find()) {
			matcher.appendReplacement(sb, matcher.group(1).toUpperCase());
		}
		matcher.appendTail(sb);
		return sb.toString();
	}

	/**
	 * 填充流程相关字段
	 */
	@Override
	public <T> Map<String,String> richProcessField(T entity) throws Exception {
		Class clazz = entity.getClass();
		Method getInstanceId = clazz.getDeclaredMethod("getInstanceId");
		String instanceId = (String) getInstanceId.invoke(entity);

		String taskId = "";
		String taskName = "";
		String taskDefKey = "";
		String suspendState = "";
		String suspendStateName = "";

		// 当前环节
		if (StringUtils.isNotBlank(instanceId)) {
			List<Task> taskList = taskService.createTaskQuery().processInstanceId(instanceId).list(); // 例如请假会签，会同时拥有多个任务
			if (!CollectionUtils.isEmpty(taskList)) {
				TaskEntityImpl task = (TaskEntityImpl) taskList.get(0);

				taskId = task.getId();
				taskDefKey = task.getTaskDefinitionKey();
				if (task.getSuspensionState() == 2) {
					taskName = "已挂起";
					suspendState = "2";
					suspendStateName = "已挂起";
				} else {
					taskName = task.getName();
					suspendState = "1";
					suspendStateName = "已激活";
				}
			} else {
				// 已办结或者已撤销
				List<HistoricTaskInstance> list = historyService.createHistoricTaskInstanceQuery()
						.processInstanceId(instanceId).orderByTaskCreateTime().desc().list();
				if (!CollectionUtils.isEmpty(list)) {
					HistoricTaskInstance lastTask = list.get(0); // 该流程实例最后一个任务
					if (StringUtils.isNotBlank(lastTask.getDeleteReason())) {
						taskName = "已撤销";
					} else {
						taskName = "已结束";
					}
					taskId = "-1"; // 已撤销或已结束，任务id不妨设置成-1
				} else {
					// 这种情况是流程表被删除，业务表的instanceId找不到对应记录
					taskName = "流程已删除";
					taskId = "-2"; // 流程已删除，前端不能查看审批历史和进度
				}
			}
		} else {
			taskName = "未启动";
		}
		
		Map<String,String> result = new HashMap<String,String>();
		result.put("taskId", taskId);
		result.put("taskName", taskName);
		result.put("taskDefKey", taskDefKey);
		result.put("suspendState", suspendState);
		result.put("suspendStateName", suspendStateName);
		return result;
	}

	@Override
	public TableDataInfo findTodoTasks(TaskVo taskVo) {
		TaskQuery query = new TaskQuery();
		BeanUtils.copyProperties(taskVo, query);
		query.setTenantId(LoginHelper.getTenantId());
		query.setFlowCategory(taskVo.getSearchFlow());
		query.setUserId(LoginHelper.getLoginUser().getUsername());
		query.setOffset((query.getPageNum() - 1) * query.getPageSize());
		
		String drafterTaskName = sysConfigService.selectConfigByKey("sys.workflow.drafterTask");
		if (taskVo.isApplyUserTask()) {
			query.setTaskNameLike(drafterTaskName);
			query.setTaskNameNotLike(null);	
		} else {
			query.setTaskNameNotLike(drafterTaskName);
			query.setTaskNameLike(null);
		}

		if (StringUtils.isNotEmpty(query.getSearchKey())) {
			List<Map> instances = taskMapper.findInstanceByContractCodeOrName(query.getSearchKey(), 100, 0);
			List<String> ids = new ArrayList<String>();
			for(Map map:instances) {
				ids.add((String) map.get("processInstanceId"));
			}
			if(ids.size() == 0) {
				ids.add("unFound");
			}
			query.setContractCodeInstanceId(ids);
		}
		
		String customSql = getInnerJoinSql(taskVo);
		query.setCustomSql(customSql);

        if (StringUtils.isEmpty(query.getCategory())){
            query.setCategory(null);
        }

		//查询所有已经删除的合同，已经删除的合同不显示待办已办任务
		List<String> instanceIds1 = contractDraftMapper.selectDeleteAuditInstanceIds();
		List<String> instanceIds2 = contractDraftMapper.selectDeleteChangeInstanceIds();
		instanceIds1.addAll(instanceIds2);
		query.setExcludeInstanceId(instanceIds1);

		PageHelper.startPage(query.getPageNum(), query.getPageSize());
		List<Map> tasks = taskMapper.findTodoList(query);
		PageInfo<Map> pageInfo = new PageInfo<>(tasks);

		List<TaskVo> taskVos = new ArrayList<>();

		if (!CollectionUtils.isEmpty(tasks)) {
			tasks.forEach(task -> {
				TaskVo newTaskVo = new TaskVo();
				newTaskVo.setType("todo");
				newTaskVo.setUserId(LoginHelper.getLoginUser().getUsername());
				newTaskVo.setTaskId(task.get("ID_").toString());
				newTaskVo.setTaskName(task.get("NAME_").toString());
				newTaskVo.setInstanceId(task.get("PROC_INST_ID_").toString());
				newTaskVo.setSuspendState(task.get("SUSPENSION_STATE_").toString());
				newTaskVo.setCreateTime(DateUtils.activitiDateToDate(task.get("CREATE_TIME_"), "yyyy-MM-dd HH:mm:ss"));
				newTaskVo.setTaskDefKey(task.get("TASK_DEF_KEY_").toString());
				if ("2".equals(newTaskVo.getSuspendState())) {
					newTaskVo.setSuspendStateName("已挂起");
				} else {
					newTaskVo.setSuspendStateName("已激活");
				}
				newTaskVo.setAssigneeName(userMapper.selectUserByUserName(newTaskVo.getUserId()).getNickName());

				// 添加流程title
				Map<String,Object> variables = taskService.getVariables(newTaskVo.getTaskId());
				String title = (String) variables.get(INSTANCE_TITLE);
				newTaskVo.setInstanceTitle(title);
				// 添加流程编号
				String no = (String) variables.get(BUSINESS_NO);
				newTaskVo.setBusinessNo(no);

				// 添加流程类型
				String flowType = (String) variables.get(FLOW_TYPE);
				newTaskVo.setFlowType(flowType);

				// 添加合同编号
				String contractCode = (String) variables.get(CONTRACT_CODE);
				newTaskVo.setContractCode(contractCode);
				
				// 添加合同id
                String contractId = (String) variables.get(CONTRACT_ID);
                newTaskVo.setContractId(contractId);

				// 添加审批时间
				if(variables.containsKey("applyTime")) {
					newTaskVo.setApplyTime((String)variables.get("applyTime"));
				}

				// 添加合同摘要
				if(variables.containsKey("remarks")) {
					newTaskVo.setRemarks((String)variables.get("remarks"));
				}

				// 添加申请人
				if(variables.containsKey("applyName")) {
					newTaskVo.setApplyName((String)variables.get("applyName"));
				}

				// 添加部门申请人
				if(variables.containsKey("applyDeptName")) {
					newTaskVo.setApplyDeptName((String)variables.get("applyDeptName"));
				}

				// 添加流程key
				ProcessInstance processInstance = runtimeService.createProcessInstanceQuery()
						.processInstanceId(newTaskVo.getInstanceId()).singleResult();
				String key = processInstance.getProcessDefinitionKey();
				newTaskVo.setProcessDefinitionKey(key);

				taskVos.add(newTaskVo);
			});
		}

		TableDataInfo rspData = new TableDataInfo();
		rspData.setCode(R.SUCCESS);
		rspData.setMsg("查询成功");
		rspData.setRows(taskVos);
		rspData.setTotal(pageInfo.getTotal());

		return rspData;
	}

	private Map<String, Object> getLine2HumpMap(Map<String, Object> map) {
		Map<String, Object> newMap = new HashMap<>();
		for (Map.Entry<String, Object> entry : map.entrySet()) {
			String key = entry.getKey();
			Object value = entry.getValue();
			// key 格式转换，如 apply_user_id 转换成 applyUserId
			key = lineToHump(key).substring(0, 1).toLowerCase() + lineToHump(key).substring(1);
			newMap.put(key, value);
		}
		return newMap;
	}

	@Override
	public TableDataInfo findDoneTasks(TaskVo taskVo) {
		TaskQuery query = new TaskQuery();
		BeanUtils.copyProperties(taskVo, query);
		query.setTenantId(LoginHelper.getTenantId());
		query.setFlowCategory(taskVo.getSearchFlow());
		query.setUserId(LoginHelper.getLoginUser().getUsername());
		query.setOffset((query.getPageNum() - 1) * query.getPageSize());
		
		String drafterTaskName = sysConfigService.selectConfigByKey("sys.workflow.drafterTask");
		if (taskVo.isApplyUserTask()) {
			query.setTaskNameLike(drafterTaskName);
			query.setTaskNameNotLike(null);	
		} else {
			query.setTaskNameNotLike(drafterTaskName);
			query.setTaskNameLike(null);
		}

		if (StringUtils.isNotEmpty(query.getSearchKey())) {
			List<Map> instances = taskMapper.findHisInstanceByContractCodeOrName(query.getSearchKey(), 100, 0);
			List<String> ids = new ArrayList<String>();
			for(Map map:instances) {
				ids.add((String) map.get("processInstanceId"));
			}
			if(ids.size() == 0) {
				ids.add("unFound");
			}
			query.setContractCodeInstanceId(ids);
		}

        if (StringUtils.isEmpty(query.getCategory())){
            query.setCategory(null);
        }
        
        String customSql = getInnerJoinSql(taskVo);
		query.setCustomSql(customSql);
       
		//查询所有已经删除的合同，已经删除的合同不显示待办已办任务
		List<String> instanceIds1 = contractDraftMapper.selectDeleteAuditInstanceIds();
		List<String> instanceIds2 = contractDraftMapper.selectDeleteChangeInstanceIds();
		instanceIds1.addAll(instanceIds2);
		query.setExcludeInstanceId(instanceIds1);

		PageHelper.startPage(query.getPageNum(), query.getPageSize());
		List<Map> tasks = taskMapper.findDoneList(query);
		PageInfo<Map> pageInfo = new PageInfo<>(tasks);

		List<TaskVo> taskVos = new ArrayList<>();

		if (!CollectionUtils.isEmpty(tasks)) {
			tasks.forEach(task -> {
				TaskVo newTaskVo = new TaskVo();
				newTaskVo.setType("done");
				newTaskVo.setUserId(LoginHelper.getUsername());
				newTaskVo.setTaskId(task.get("ID_").toString());
				newTaskVo.setTaskName(task.get("NAME_").toString());
				newTaskVo.setInstanceId(task.get("PROC_INST_ID_").toString());
				newTaskVo.setAssignee(task.get("ASSIGNEE_").toString());
				newTaskVo.setStartTime(DateUtils.activitiDateToDate(task.get("START_TIME_"), "yyyy-MM-dd HH:mm:ss"));
				newTaskVo.setEndTime(DateUtils.activitiDateToDate(task.get("END_TIME_"), "yyyy-MM-dd HH:mm:ss"));
				newTaskVo.setAssigneeName(userMapper.selectUserByUserName(newTaskVo.getAssignee()).getNickName());
				// 添加流程title
				List<HistoricVariableInstance> vars = historyService.createHistoricVariableInstanceQuery()
						.processInstanceId(newTaskVo.getInstanceId())
						.list();

				for (HistoricVariableInstance var : vars) {
					if(var.getVariableName().equals(INSTANCE_TITLE)) {
						newTaskVo.setInstanceTitle((String) var.getValue());
					}
					if(var.getVariableName().equals(BUSINESS_NO)) {
						newTaskVo.setBusinessNo((String) var.getValue());
					}
					if(var.getVariableName().equals(FLOW_TYPE)) {
						newTaskVo.setFlowType((String) var.getValue());
					}
					if(var.getVariableName().equals(CONTRACT_CODE)) {
						newTaskVo.setContractCode((String) var.getValue());
					}
					if(var.getVariableName().equals(CONTRACT_ID)) {
                        newTaskVo.setContractId((String) var.getValue());
                    }
					// 添加审批时间
					if(var.getVariableName().equals("applyTime")) {
						newTaskVo.setApplyTime((String) var.getValue());
					}

					// 添加合同摘要
					if(var.getVariableName().equals("remarks")) {
						newTaskVo.setRemarks((String) var.getValue());
					}

					// 申请人
					if(var.getVariableName().equals("applyName")) {
						newTaskVo.setApplyName((String) var.getValue());
					}

					// 添加部门申请人
					if(var.getVariableName().equals("applyDeptName")) {
						newTaskVo.setApplyDeptName((String) var.getValue());
					}
				}

				// 添加流程key
				ProcessInstance processInstance = runtimeService.createProcessInstanceQuery()
						.processInstanceId(newTaskVo.getInstanceId()).singleResult();
				String key = "";
				if (processInstance == null) {
					HistoricProcessInstance historicProcessInstance = historyService
							.createHistoricProcessInstanceQuery().processInstanceId(newTaskVo.getInstanceId())
							.singleResult();
					key = historicProcessInstance.getProcessDefinitionKey();
				} else {
					key = processInstance.getProcessDefinitionKey();
				}
				newTaskVo.setProcessDefinitionKey(key);
				taskVos.add(newTaskVo);
			});
		}

		TableDataInfo rspData = new TableDataInfo();
		rspData.setCode(R.SUCCESS);
		rspData.setMsg("查询成功");
		rspData.setRows(taskVos);
		rspData.setTotal(pageInfo.getTotal());

		return rspData;
	}
	
	private String getInnerJoinSql(TaskVo vo) {
		if(StringUtils.isNotEmpty(vo.getApplyDeptName())
				||StringUtils.isNotEmpty(vo.getApplyName())
				||StringUtils.isNotEmpty(vo.getContractCode())
				||StringUtils.isNotEmpty(vo.getContractName())) {
			
			String audit_form_sql = "select instance_id from contract_audit_form where instance_id is not null ";
			String change_form_sql = "select instance_id from contract_change_form where instance_id is not null ";
			
			if(StringUtils.isNotEmpty(vo.getApplyDeptName())) {
				audit_form_sql += "and apply_dept_name = '"+vo.getApplyDeptName()+"' ";
				change_form_sql += "and apply_dept_name = '"+vo.getApplyDeptName()+"' ";
			}
			
			if(StringUtils.isNotEmpty(vo.getApplyName())) {
				audit_form_sql += "and apply_user_name = '"+vo.getApplyName()+"' ";
				change_form_sql += "and apply_user_name = '"+vo.getApplyName()+"' ";
			}
			
			if(StringUtils.isNotEmpty(vo.getContractCode())) {
				audit_form_sql += "and contract_code = '"+vo.getContractCode()+"' ";
				change_form_sql += "and contract_code = '"+vo.getContractCode()+"' ";
			}
			
			if(StringUtils.isNotEmpty(vo.getContractName())) {
				audit_form_sql += "and contract_name like '%"+vo.getContractName()+"%' ";
				change_form_sql += "and contract_name like '%"+vo.getContractName()+"%' ";
			}
			return audit_form_sql + " union " + change_form_sql;
		}
			
		return null;
	}

	@Override
	@Transactional
	public void auditFail(String taskId, String instanceId, String variablesStr) {
		
		JSONObject object = new JSONObject(variablesStr);
		String comment = object.getStr("comment");
		Authentication.setAuthenticatedUserId(LoginHelper.getUsername());
		taskService.addComment(taskId, instanceId,
				""+comment);// comment为批注内容
		taskService.setAssignee(taskId, LoginHelper.getUsername());
		
		//如果流程结束了什么都不干， 如果没结束调用delete方法结束流程
		ProcessInstance processInstance = runtimeService.createProcessInstanceQuery().processInstanceId(instanceId)
				.singleResult();
		if(processInstance != null ) {
			// 执行此方法后未审批的任务 act_ru_task 会被删除，流程历史 act_hi_taskinst 不会被删除，并且流程历史的状态为finished完成
			runtimeService.deleteProcessInstance(instanceId, "审批不通过，流程结束");
		}
	}

	@Override
	public void complete(String taskId, String instanceId, String variablesStr) {
		Map<String, Object> variables = (Map<String, Object>) JSON.parse(variablesStr);
		String comment = variables.get("comment").toString();
		String pass = variables.get("pass").toString();
		String completeUser = (String) variables.get("completeUser"); //用于指定完成任务的人
		if(StringUtils.isEmpty(completeUser)) {
			completeUser = LoginHelper.getLoginUser().getUsername();
		}
		variables.put("pass", "true".equals(pass));
		//判断流程中是否有指定下一个任务办理节点
		//如果有直接跳转到指定节点
		Object o = taskService.getVariable(taskId, NEXT_TASK_ID);
		if( o != null) {
			if (StringUtils.isNotEmpty(comment)) {
				identityService.setAuthenticatedUserId(completeUser);
				taskService.addComment(taskId, instanceId, comment);
			}
			taskService.removeVariable(taskId, NEXT_TASK_ID);
			processEngine.getManagementService().executeCommand(new JumpAnyWhereCmd(taskId, o.toString()));
			return;
		}
		
		try {
			variables.put("pass", "true".equals(pass));
			// 被委派人处理完成任务
			// p.s. 被委托的流程需要先 resolved 这个任务再提交。
			// 所以在 complete 之前需要先 resolved
			// 判断该任务是否是委托任务（转办）
			TaskEntityImpl task = (TaskEntityImpl) taskService.createTaskQuery().taskId(taskId).singleResult();
			
//			//任务不存在
			if(task == null) {
				return;
			}
			// DELEGATION_ 为 PENDING 表示该任务是转办任务
			if (task.getDelegationState() != null && task.getDelegationState().equals(DelegationState.PENDING)) {
				taskService.resolveTask(taskId, variables);
				// 批注说明是转办
				String delegateUserName = userMapper.selectUserByUserName(completeUser).getNickName();
				comment += "【由" + delegateUserName + "转办】";

				// 如果是 OWNER_ 为 null 的转办任务（候选组的待办），暂且用转办人来签收该任务
				if (StringUtils.isBlank(task.getOwner())) {
					taskService.claim(taskId, completeUser);
				}
			} else {
				// 只有签收任务，act_hi_taskinst 表的 assignee 字段才不为 null
				taskService.claim(taskId, completeUser);
			}

			if (StringUtils.isNotEmpty(comment)) {
				identityService.setAuthenticatedUserId(completeUser);
				taskService.addComment(taskId, instanceId, comment);
			}

			taskService.complete(taskId, variables);
		} catch (ActivitiException ae) {
		    if(StringUtils.isNotEmpty(ae.getMessage()) && ae.getMessage().contains("Unknown property")){
		        throw new ServiceException("获取下一个审批人数据出错，请检查流程或者用户岗位配置信息");
		    }
		    ae.printStackTrace();
		    throw new ServiceException("流程处理失败");
		} catch (ServiceException e) {
		     throw new ServiceException(e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("error on complete task {}, variables={}", new Object[] { taskId, variables, e });
			throw new ServiceException("流程处理失败");
		}
		
		//流程自动跳过判断
		List<org.activiti.engine.task.Task> tasks = taskService.createTaskQuery()
				.processInstanceId(instanceId).list();
		if(tasks.size() == 1) {
			//配置了自动审核则跳过。
			if(flowUtil.skipSameAuditUser(instanceId, tasks.get(0))) {
				
				Map<String,String> map = new HashMap<String,String>();
				map.put("comment", "自动同意");
				map.put("pass", "true");
				map.put("completeUser", LoginHelper.getLoginUser().getUsername());
				changeFormInfo(tasks);
				this.complete(tasks.get(0).getId(), instanceId , JSON.toJSONString(map));
				
			} else {
				changeFormInfo(tasks);
			}
		} else if(tasks.size() > 0) {
			changeFormInfo(tasks);
		}
		
	}

	@Override
	public void changeFormInfo(List<org.activiti.engine.task.Task> tasks) {
		//更新流程待办
		//更新业务表
		String type = taskService.getVariable(tasks.get(0).getId(), ProcessServiceImpl.FLOW_TYPE).toString();
		//更新流程待办
		//更新业务表
		if(type.equals("audit")) {
			asyncUpdateService.updateAuditTaskInfo(tasks);
		}else if(type.equals("change")) {
			asyncUpdateService.updateChangeTaskInfo(tasks);
		}
	}

	@Override
	public List<HistoricActivity> selectHistoryList(HistoricActivity historicActivity) {
		// 说明：以下实现方案是手动封装 开始节点 和 结束节点 的数据，因此不考虑分页功能
		// PageDomain pageDomain = TableSupport.buildPageRequest();
		// Integer pageNum = pageDomain.getPageNum();
		// Integer pageSize = pageDomain.getPageSize();
		List<HistoricActivity> activityList = new ArrayList<>();
		HistoricActivityInstanceQuery query = historyService.createHistoricActivityInstanceQuery();
		if (StringUtils.isNotBlank(historicActivity.getAssignee())) {
			query.taskAssignee(historicActivity.getAssignee());
		}
		if (StringUtils.isNotBlank(historicActivity.getActivityName())) {
			query.activityName(historicActivity.getActivityName());
		}
		List<HistoricActivityInstance> list = query.processInstanceId(historicActivity.getProcessInstanceId())
				.activityType("userTask").finished().orderByHistoricActivityInstanceStartTime().asc().list();
		// .listPage((pageNum - 1) * pageSize, pageNum * pageSize);
		list.forEach(instance -> {
			HistoricActivity activity = new HistoricActivity();
			BeanUtils.copyProperties(instance, activity);
			String taskId = instance.getTaskId();
			List<Comment> comment = taskService.getTaskComments(taskId, "comment");
			if (!CollectionUtils.isEmpty(comment)) {
				activity.setComment(comment.get(0).getFullMessage());
			}
			// 如果是撤销（deleteReason 不为 null），写入审批意见栏
			if (StringUtils.isNotBlank(activity.getDeleteReason())) {
				activity.setComment(activity.getDeleteReason());
			}
			SysUser sysUser = userMapper.selectUserByUserName(instance.getAssignee());
			if (sysUser != null) {
				activity.setAssigneeName(sysUser.getNickName());
			}
			activityList.add(activity);
		});

		// 封装当前节点的comment
		Task task = taskService.createTaskQuery().processInstanceId(historicActivity.getProcessInstanceId()).active()
				.singleResult();
		if (task != null) {
			HistoricActivity activity = new HistoricActivity();
			String taskId = task.getId();
			List<Comment> comment = taskService.getTaskComments(taskId, "comment");
			if (!CollectionUtils.isEmpty(comment)) {
				activity.setComment(comment.get(0).getFullMessage());
			}
			SysUser sysUser = userMapper.selectUserByUserName(task.getAssignee());
			if (sysUser != null) {
				activity.setAssigneeName(sysUser.getNickName());
			}
			activityList.add(activity);
		}

		// 以下手动封装发起人节点的数据
		HistoricActivity startActivity = new HistoricActivity();
		query = historyService.createHistoricActivityInstanceQuery();
		HistoricActivityInstance startActivityInstance = query
				.processInstanceId(historicActivity.getProcessInstanceId()).activityType("startEvent").singleResult();
		BeanUtils.copyProperties(startActivityInstance, startActivity);
		HistoricProcessInstance historicProcessInstance = historyService.createHistoricProcessInstanceQuery()
				.processInstanceId(historicActivity.getProcessInstanceId()).singleResult();
		startActivity.setAssignee(historicProcessInstance.getStartUserId());
		SysUser sysUser = userMapper.selectUserByUserName(historicProcessInstance.getStartUserId());
		if (sysUser != null) {
			startActivity.setAssigneeName(sysUser.getNickName());
		}
		startActivity.setComment("提交申请");

		// 手动过滤该条发起人数据
		boolean necessaryAdd = true;
		if ((StringUtils.isNotBlank(historicActivity.getActivityName())
				&& !startActivity.getActivityName().equals(historicActivity.getActivityName()))
				|| (StringUtils.isNotBlank(historicActivity.getAssignee())
						&& !startActivity.getAssignee().equals(historicActivity.getAssignee()))) {
			necessaryAdd = false;
		}
		if (necessaryAdd) {
			activityList.add(0, startActivity);
		}

		// 以下手动封装结束节点的数据
		HistoricActivity endActivity = new HistoricActivity();
		query = historyService.createHistoricActivityInstanceQuery();
		HistoricActivityInstance endActivityInstance = query.processInstanceId(historicActivity.getProcessInstanceId())
				.activityType("endEvent").singleResult();
		if (null != endActivityInstance) {
			BeanUtils.copyProperties(endActivityInstance, endActivity);
			endActivity.setAssignee("admin");
			sysUser = userMapper.selectUserByUserName("admin");
			if (sysUser != null) {
				endActivity.setAssigneeName(sysUser.getNickName());
			}
			endActivity.setComment("自动结束");

			// 手动过滤该条发起人数据
			necessaryAdd = true;
			if ((StringUtils.isNotBlank(historicActivity.getActivityName())
					&& !endActivity.getActivityName().equals(historicActivity.getActivityName()))
					|| (StringUtils.isNotBlank(historicActivity.getAssignee())
							&& !endActivity.getAssignee().equals(historicActivity.getAssignee()))) {
				necessaryAdd = false;
			}
			if (necessaryAdd) {
				activityList.add(endActivity);
			}
		}

		return activityList;
	}

	@Override
	public void delegate(String taskId, String fromUser, String delegateToUser) {
		taskService.delegateTask(taskId, delegateToUser);
	}

	@Override
	@Transactional
	public void cancelApply(String instanceId, String deleteReason) {
		ProcessInstance processInstance = runtimeService.createProcessInstanceQuery().processInstanceId(instanceId)
				.singleResult();
		// 执行此方法后未审批的任务 act_ru_task 会被删除，流程历史 act_hi_taskinst 不会被删除，并且流程历史的状态为finished完成
		runtimeService.deleteProcessInstance(instanceId, deleteReason);
	}

	@Override
	public void suspendOrActiveApply(String instanceId, String suspendState) {
		if ("1".equals(suspendState)) {
			// 当流程实例被挂起时，无法通过下一个节点对应的任务id来继续这个流程实例。
			// 通过挂起某一特定的流程实例，可以终止当前的流程实例，而不影响到该流程定义的其他流程实例。
			// 激活之后可以继续该流程实例，不会对后续任务造成影响。
			// 直观变化：act_ru_task 的 SUSPENSION_STATE_ 为 2
			runtimeService.suspendProcessInstanceById(instanceId);
		} else if ("2".equals(suspendState)) {
			runtimeService.activateProcessInstanceById(instanceId);
		}
	}

	@Override
	public TableDataInfo findTaskApplyedByMe(MyApplyVo myApplyVo) {
		String username = LoginHelper.getUsername();
		myApplyVo.setOffset((myApplyVo.getPageNum() - 1) * myApplyVo.getPageSize());
		HistoricProcessInstanceQuery query = historyService.createHistoricProcessInstanceQuery().startedBy(username);

		if (StringUtils.isNotEmpty(myApplyVo.getProcInstName())) {
			query.processInstanceNameLike("%" + myApplyVo.getProcInstName() + "%");
		}
		if (myApplyVo.getStartTimeBegin() != null && myApplyVo.getStartTimeEnd() != null) {
			query.startedBefore(myApplyVo.getStartTimeEnd());
			query.startedAfter(myApplyVo.getStartTimeBegin());
		}

		List<HistoricProcessInstance> process = query.listPage(myApplyVo.getOffset(), myApplyVo.getPageSize());
		Long count = query.count();

		TableDataInfo rspData = new TableDataInfo();
		rspData.setCode(R.SUCCESS);
		rspData.setMsg("查询成功");
		rspData.setRows(process);
		rspData.setTotal(count);

		return rspData;
	}

	@Override
	public List<TaskComment> selectHistoryByInstanceId(String instanceId) {
		if (StringUtils.isEmpty(instanceId)) {
			throw new ServiceException("流程实例id不能为空");
		}

		List<HistoricTaskInstance> htiList = historyService.createHistoricTaskInstanceQuery()// 历史任务表查询
				.processInstanceId(instanceId)// 使用流程实例ID查询
				.list();
		
		List<Comment> list = new ArrayList<Comment>();
//		// 遍历集合，获取每个任务ID
//		if (htiList != null && htiList.size() > 0) {
//			for (HistoricTaskInstance hti : htiList) {
//				// 任务ID
//				String htaskId = hti.getId();
//				// 获取批注信息
//				List<Comment> taskList = taskService.getTaskComments(htaskId);// 对用历史完成后的任务ID
//				list.addAll(taskList);
//			}
//		}
		list = taskService.getProcessInstanceComments(instanceId);

		List<TaskComment> result = new ArrayList<TaskComment>();
		for (Comment com : list) {
			
			TaskComment comment = new TaskComment();
			String name = "";
			if(StringUtils.isNotEmpty(com.getTaskId())) {
				for(HistoricTaskInstance task : htiList) {
					if(task.getId().equals(com.getTaskId())) {
						name = task.getName();
						Date beginDate = task.getStartTime();
						Date endDate = task.getEndTime();
					}
				}
			}
			comment.setTaskName(name);
			comment.setFullMsg(com.getFullMessage());
			comment.setTaskId(com.getId());
			comment.setTime(com.getTime());
			comment.setUserId(com.getUserId());
			if(StringUtils.isNotEmpty(com.getUserId())) {
				try {
				comment.setUserName(sysUserService.selectUserByUserName(com.getUserId()).getNickName());
				} catch(Exception e) {
					
				}
			}
			result.add(comment);
		}

		Collections.sort(result, new Comparator<TaskComment>() {

			@Override
			public int compare(TaskComment o1, TaskComment o2) {
				return (int) (o1.getTime().getTime() - o2.getTime().getTime());
			}
			
		});
		
		if(result.size() > 0) {
			//第一个节点设置为发起审批节点
			TaskComment first = result.get(0);
			if(StringUtils.isEmpty(first.getTaskName())) {
				first.setTaskName("发起审批");
			}
		}
		
		return result;
	}
}
