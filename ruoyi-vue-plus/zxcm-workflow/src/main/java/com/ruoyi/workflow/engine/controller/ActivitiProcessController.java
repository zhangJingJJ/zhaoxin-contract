package com.ruoyi.workflow.engine.controller;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletResponse;

import org.activiti.bpmn.constants.BpmnXMLConstants;
import org.activiti.bpmn.converter.BpmnXMLConverter;
import org.activiti.bpmn.model.BpmnModel;
import org.activiti.bpmn.model.FlowNode;
import org.activiti.engine.HistoryService;
import org.activiti.engine.ProcessEngine;
import org.activiti.engine.RepositoryService;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.TaskService;
import org.activiti.engine.history.HistoricActivityInstance;
import org.activiti.engine.history.HistoricProcessInstance;
import org.activiti.engine.history.HistoricTaskInstance;
import org.activiti.engine.impl.identity.Authentication;
import org.activiti.engine.impl.util.ExecutionGraphUtil;
import org.activiti.engine.repository.ProcessDefinition;
import org.activiti.engine.runtime.ProcessInstance;
import org.activiti.engine.task.Comment;
import org.activiti.engine.task.Task;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.base.ActionResult;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.WorkflowBaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.service.DictService;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.JsonUtil;
import com.ruoyi.common.utils.JsonUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.domain.vo.ConfProjectVo;
import com.ruoyi.conf.service.IConfProjectService;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.vo.ContractAuditFormVo;
import com.ruoyi.contract.domain.vo.ContractChangeFormVo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.service.IContractAuditFormService;
import com.ruoyi.contract.service.IContractChangeFormService;
import com.ruoyi.form.service.IFormService;
import com.ruoyi.system.mapper.SysDeptMapper;
import com.ruoyi.system.mapper.SysUserMapper;

import com.ruoyi.workflow.business.service.AsyncUpdateService;
import com.ruoyi.workflow.business.service.FlowAuditService;
import com.ruoyi.workflow.engine.cmd.JumpAnyWhereCmd;
import com.ruoyi.workflow.engine.designer.DesignerAdapterUtil;
import com.ruoyi.workflow.engine.designer.entity.ChildNode;
import com.ruoyi.workflow.engine.designer.entity.ChildProperties;
import com.ruoyi.workflow.engine.designer.entity.FlowDesignerModel;
import com.ruoyi.workflow.engine.designer.entity.FormOperate;
import com.ruoyi.workflow.engine.entity.FlowDesignerEntity;
import com.ruoyi.workflow.engine.entity.HistoricActivity;
import com.ruoyi.workflow.engine.entity.MyApplyVo;
import com.ruoyi.workflow.engine.entity.TaskComment;
import com.ruoyi.workflow.engine.entity.TaskVo;
import com.ruoyi.workflow.engine.event.WorkflowEvent;
import com.ruoyi.workflow.engine.listener.UserTaskListener;
import com.ruoyi.workflow.engine.mapper.MyAuditContractMapper;
import com.ruoyi.workflow.engine.model.ApproveNode;
import com.ruoyi.workflow.engine.service.FlowDesignerService;
import com.ruoyi.workflow.engine.service.IProcessService;
import com.ruoyi.workflow.engine.service.PreviewProcessService;
import com.ruoyi.workflow.engine.service.impl.ProcessServiceImpl;
import com.ruoyi.workflow.engine.util.FlowUtil;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.stp.StpUtil;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/activiti/process")
@AllArgsConstructor
public class ActivitiProcessController extends WorkflowBaseController {

	private RepositoryService repositoryService;
	private HistoryService historyService;
	private ProcessEngine processEngine;
	private IProcessService processService;
	private RuntimeService runtimeService;
	private TaskService taskService;
	private FlowDesignerService flowDesignerService;
	private SysUserMapper userMapper;
	private SysDeptMapper deptMapper;
	private FlowAuditService flowAuditService;
	private UserTaskListener userTaskListener;
	private ContractDraftMapper contractDraftMapper;
	private IContractAuditFormService iContractAuditFormService;
	private IContractChangeFormService iContractChangeFormService;
	private final IConfProjectService iConfProjectService;
	private final IFormService formService;
	private final AsyncUpdateService asyncUpdateService;
	private final DictService dictService;
	private final PreviewProcessService previewProcessService;
	private final FlowUtil flowUtil;
	private final MyAuditContractMapper myAuditContractMapper;

	/**
	 * 审批历史列表
	 */
	@PostMapping("/listHistory")
	@ResponseBody
	public com.ruoyi.common.core.page.TableDataInfo listHistory(@RequestBody HistoricActivity historicActivity) {
		List<TaskComment> list = processService.selectHistoryByInstanceId(historicActivity.getProcessInstanceId());
		return getDataTable(list);
	}

	/**
	 * 获取流程发起表单的查看和修改的权限
	 */
	@GetMapping("/designer/startFormOperates/{processDefKey}")
	public ActionResult getStartFlowFormOperate(@PathVariable(name = "processDefKey") String processDefKey) {
		FlowDesignerEntity designer = flowDesignerService.getInfoByEnCode(processDefKey);
		FlowDesignerModel model = JsonUtil.getJsonToBean(designer.getJson(), FlowDesignerModel.class);
		List<FormOperate> formOperates = model.getProcessData().getProperties().getFormOperates();
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("formOperates", formOperates);
		return ActionResult.success(result);
	}

	/**
	 * 合同发起审批
	 */
	@GetMapping("/designer/flowShow/{processDefKey}")
	public ActionResult flowPreview(@PathVariable(name = "processDefKey") String processDefKey) {
		// 通过processDefKey获取当前运行中的流程
		ProcessDefinition pd = repositoryService.createProcessDefinitionQuery().processDefinitionKey(processDefKey)
				.active().latestVersion().singleResult();
		BpmnModel bpmn = repositoryService.getBpmnModel(pd.getId());

		String json = bpmn.getMainProcess().getAttributeValue("http://activiti.org/bpmn", "designerJSON");
		// System.out.println(json);
		FlowDesignerModel model = JsonUtil.getJsonToBean(json, FlowDesignerModel.class);

		Map<String, Object> result = new HashMap<String, Object>();
		result.put("model", model);
		return ActionResult.success(result);
	}

	/**
	 * 获取表单的字段查看和修改的权限
	 */
	@GetMapping("/designer/formOperates/{processInstanceId}/{taskId}")
	public ActionResult getFormOperate(@PathVariable(name = "processInstanceId") String processInstanceId,
			@PathVariable(name = "taskId") String taskId) {
		ProcessInstance processInstance = runtimeService.createProcessInstanceQuery()
				.processInstanceId(processInstanceId).singleResult();
		String processDefinitionId = "";
		if (processInstance == null) {
			HistoricProcessInstance historicProcessInstance = historyService.createHistoricProcessInstanceQuery()
					.processInstanceId(processInstanceId).singleResult();
			processDefinitionId = historicProcessInstance.getProcessDefinitionId();
		} else {
			processDefinitionId = processInstance.getProcessDefinitionId();
		}
		BpmnModel bpmn = repositoryService.getBpmnModel(processDefinitionId);
		String json = bpmn.getMainProcess().getAttributeValue("http://activiti.org/bpmn", "designerJSON");
		FlowDesignerModel model = JsonUtil.getJsonToBean(json, FlowDesignerModel.class);

		String taskDefKey = "";
		// 查询taskDefKey
		org.activiti.engine.task.Task task = taskService.createTaskQuery().taskId(taskId).singleResult();

		if (task == null) {
			HistoricTaskInstance oldTask = historyService.createHistoricTaskInstanceQuery().taskId(taskId)
					.singleResult();
			taskDefKey = oldTask.getTaskDefinitionKey();
		} else {
			taskDefKey = task.getTaskDefinitionKey();
		}

		// 查询当前流程的字段权限
		ChildNode node = DesignerAdapterUtil.getChildNode(json, taskDefKey);
		List<FormOperate> formOperates = node.getProperties().getFormOperates();
		Map<String, Object> result = new HashMap<String, Object>();
		// result.put("task", task);
		result.put("formOperates", formOperates);
		return ActionResult.success(result);
	}

	/**
	 * 获取流程图（自定义流程图）
	 */
	@GetMapping("/designer/{instanceId}")
	public ActionResult getDesignerImg(@PathVariable(name = "instanceId") String pProcessInstanceId,
			HttpServletResponse response) {
		ProcessInstance processInstance = runtimeService.createProcessInstanceQuery()
				.processInstanceId(pProcessInstanceId).singleResult();
		String processDefinitionId = "";
		if (processInstance == null) {
			HistoricProcessInstance historicProcessInstance = historyService.createHistoricProcessInstanceQuery()
					.processInstanceId(pProcessInstanceId).singleResult();
			processDefinitionId = historicProcessInstance.getProcessDefinitionId();
		} else {
			processDefinitionId = processInstance.getProcessDefinitionId();
		}
		BpmnModel bpmn = repositoryService.getBpmnModel(processDefinitionId);
		// 输出xml调试
		// if (bpmn.getProcesses() != null) {
		// BpmnXMLConverter xmlConverter = new BpmnXMLConverter();
		// byte[] bpmnBytes = xmlConverter.convertToXML(bpmn);
		//
		// ByteArrayInputStream in = new ByteArrayInputStream(bpmnBytes);
		// InputStreamReader input = new InputStreamReader(in);
		// BufferedReader bf = new BufferedReader(input);
		// String line = null;
		// StringBuilder sb = new StringBuilder();
		// try {
		// while ((line = bf.readLine()) != null) {
		// System.out.println(line);
		// }
		// } catch (IOException e) {
		// // TODO Auto-generated catch block
		// e.printStackTrace();
		// }
		// }

		String json = bpmn.getMainProcess().getAttributeValue("http://activiti.org/bpmn", "designerJSON");
		// System.out.println(json);
		FlowDesignerModel model = JsonUtil.getJsonToBean(json, FlowDesignerModel.class);

		// 查询已办理的流程
		List<HistoricTaskInstance> historicTasks = historyService.createHistoricTaskInstanceQuery()
				.processInstanceId(pProcessInstanceId).list();
		List<String> completeTasks = historicTasks.stream().map(HistoricTaskInstance::getTaskDefinitionKey)
				.collect(Collectors.toList());

		// 查询待办流程
		List<org.activiti.engine.task.Task> tasks = taskService.createTaskQuery().processInstanceId(pProcessInstanceId)
				.list();
		List<String> currentTasks = tasks.stream().map(Task::getTaskDefinitionKey).collect(Collectors.toList());

		Map<String, Object> result = new HashMap<String, Object>();
		result.put("model", model);
		result.put("completeTasks", completeTasks);
		result.put("tasks", currentTasks);// 未来可能扩展并行流程，所以这里是多个task
		return ActionResult.success(result);
	}

	// 查询简易流程图
	@GetMapping("/simpleWorkflow")
	@ResponseBody
	public R<List<ApproveNode>> getSimpleWorkflow(String processInstanceId) {
		List<ApproveNode> nodes = previewProcessService.getPreviewNodes(processInstanceId);
		return R.ok(nodes);
	}

	// 查询可驳回的节点
	@GetMapping("/backTasks")
	@ResponseBody
	public ActionResult searchBackTasks(String processInstanceId, String taskId) {

		// 初始化返回结果列表
		List<FlowNode> result = new ArrayList<>(16);
		Task task = taskService.createTaskQuery().taskId(taskId).singleResult();
		// 任务定义key 等于 当前任务节点id
		String taskDefinitionKey = task.getTaskDefinitionKey();
		BpmnModel bpmnModel = repositoryService.getBpmnModel(task.getProcessDefinitionId());
		org.activiti.bpmn.model.Process mainProcess = bpmnModel.getMainProcess();
		// 当前节点
		FlowNode currentFlowElement = (FlowNode) mainProcess.getFlowElement(taskDefinitionKey, true);
		// 查询历史节点实例
		List<HistoricActivityInstance> activityInstanceList = historyService.createHistoricActivityInstanceQuery()
				.processInstanceId(task.getProcessInstanceId()).finished().orderByHistoricActivityInstanceEndTime()
				.asc().list();
		List<String> activityIdList = activityInstanceList.stream()
				.filter(activityInstance -> BpmnXMLConstants.ELEMENT_TASK_USER
						.equals(activityInstance.getActivityType()))
				.map(HistoricActivityInstance::getActivityId)
				.filter(activityId -> !taskDefinitionKey.equals(activityId)).distinct().collect(Collectors.toList());
		for (String activityId : activityIdList) {
			// 回退到主流程的节点
			FlowNode toBackFlowElement = (FlowNode) mainProcess.getFlowElement(activityId, true);
			// 判断 【工具类判断是否可以从源节点 到 目标节点】
			Set<String> set = new HashSet<>();
			if (toBackFlowElement != null
					&& ExecutionGraphUtil.isReachable(mainProcess, toBackFlowElement, currentFlowElement, set)) {
				result.add(toBackFlowElement);
			}
		}
		
		Map<String, Set<String>> taskDoneUserMap = getTaskAndDoneUser(processInstanceId, taskDefinitionKey);
		
		Map returnResult = new HashMap<>();
		returnResult.put("flowNode", result);
		returnResult.put("taskDone", taskDoneUserMap);
		return ActionResult.success(returnResult);
	}

	/**
	 * 获取已经完成的任务和任务完成人
	 * @param processInstanceId
	 * @param taskDefinitionKey
	 * @return
	 */
	private Map<String, Set<String>> getTaskAndDoneUser(String processInstanceId, String taskDefinitionKey) {
		Map<String, Set<String>> taskDoneUserMap = new HashMap<String, Set<String>>();
		//通过taskId批量查询历史任务的办理人信息
		List<HistoricTaskInstance> tasks = historyService.createHistoricTaskInstanceQuery().processInstanceId(processInstanceId).list();
		//查询全部用户，做匹配
		List<SysUser> users = this.userMapper.selectList();
		Map<String, String> userMap = users.stream()
			    .collect(Collectors.toMap(SysUser::getUserName, SysUser::getNickName));
		
		for (HistoricTaskInstance t:tasks) {
			String assignee = t.getAssignee();
			if(StringUtils.isNotEmpty(assignee)){
				if(userMap.containsKey(assignee)) {
					String userName = userMap.get(assignee);
					if(taskDoneUserMap.containsKey(t.getTaskDefinitionKey())) {
						taskDoneUserMap.get(t.getTaskDefinitionKey()).add(userName);
					} else {
						Set<String> userList = new HashSet<String>();
						userList.add(userName);
						taskDoneUserMap.put(t.getTaskDefinitionKey(), userList);
					}
				}		
			}		
		}
		return taskDoneUserMap;
	}

	/**
	 * 任务跳转任意节点
	 * 
	 * @return
	 */
	@PostMapping("/jumpTo")
	@ResponseBody
	@Transactional
	public AjaxResult jumpAnyWhere(@RequestBody JSONObject requestJson) {
		String processInstanceId = requestJson.getString("processInstanceId");
		String taskId = requestJson.getString("taskId");
		String comment = requestJson.getString("comment");
		String toTaskId = requestJson.getString("toTaskId");
		String toTaskName = requestJson.getString("toTaskName");
		String rejectConfig = requestJson.getString("rejectConfig");
		taskService.setAssignee(taskId, LoginHelper.getLoginUser().getUsername());

		if (StringUtils.isEmpty(toTaskId)) {
			// 出现有驳回节点名，没有驳回id一般是
			// 如果没有驳回节点信息可以试用默认的流程图的驳回设置
			ProcessInstance processInstance = runtimeService.createProcessInstanceQuery()
					.processInstanceId(processInstanceId).singleResult();
			String processDefinitionId = "";
			if (processInstance == null) {
				HistoricProcessInstance historicProcessInstance = historyService.createHistoricProcessInstanceQuery()
						.processInstanceId(processInstanceId).singleResult();
				processDefinitionId = historicProcessInstance.getProcessDefinitionId();
			} else {
				processDefinitionId = processInstance.getProcessDefinitionId();
			}
			// 查询流程图
			BpmnModel bpmn = repositoryService.getBpmnModel(processDefinitionId);
			String json = bpmn.getMainProcess().getAttributeValue("http://activiti.org/bpmn", "designerJSON");

			// 查询当前节点的信息
			// 查询taskDefKey
			org.activiti.engine.task.Task task = taskService.createTaskQuery().taskId(taskId).singleResult();

			ChildNode currentNode = DesignerAdapterUtil.getChildNode(json, task.getTaskDefinitionKey());

			// 查询要跳转的流程信息
			ChildNode node = DesignerAdapterUtil.getNodeByName(json, currentNode.getProperties().getRejectNodeName());
			if (node == null) {
				throw new ServiceException("当前任务的驳回设置不正确");
			}
			toTaskId = node.getNodeId();
			toTaskName = node.getContent();
		}

		// 记录comment
		Authentication.setAuthenticatedUserId(LoginHelper.getUsername());
		taskService.addComment(taskId, processInstanceId, "【驳回到" + toTaskName + "环节】" + comment);// comment为批注内容

		// 清空上次的回跳任务
		taskService.removeVariable(taskId, ProcessServiceImpl.NEXT_TASK_ID);

		// 判断驳回逻辑，
		if (StringUtils.isNotEmpty(rejectConfig)) {
			if (rejectConfig.equals(ChildProperties.REJECT_CONFIG_back)) {
				// 审核之后需要回到当前节点
				taskService.setVariable(taskId, ProcessServiceImpl.NEXT_TASK_ID,
						taskService.createTaskQuery().taskId(taskId).singleResult().getTaskDefinitionKey());
			}
		}

		processEngine.getManagementService().executeCommand(new JumpAnyWhereCmd(taskId, toTaskId, comment));

		flowAuditService.publishAuditFileToContract(processInstanceId, taskId);
		// 更新待办信息
		List<org.activiti.engine.task.Task> tasks = taskService.createTaskQuery().processInstanceId(processInstanceId)
				.list();
		processService.changeFormInfo(tasks);
		// flowAuditService.cleanAuditFile(processInstanceId, taskId);
		return success();
	}

	// 查询流程任务的配置
	@GetMapping("/taskConfig")
	@ResponseBody
	public ActionResult taskConfig(String processInstanceId, String taskId) {
		// 如果没有驳回节点信息可以试用默认的流程图的驳回设置
		ProcessInstance processInstance = runtimeService.createProcessInstanceQuery()
				.processInstanceId(processInstanceId).singleResult();
		String processDefinitionId = "";
		if (processInstance == null) {
			HistoricProcessInstance historicProcessInstance = historyService.createHistoricProcessInstanceQuery()
					.processInstanceId(processInstanceId).singleResult();
			processDefinitionId = historicProcessInstance.getProcessDefinitionId();
		} else {
			processDefinitionId = processInstance.getProcessDefinitionId();
		}
		// 查询流程图
		BpmnModel bpmn = repositoryService.getBpmnModel(processDefinitionId);
		String json = bpmn.getMainProcess().getAttributeValue("http://activiti.org/bpmn", "designerJSON");
		FlowDesignerModel model = JsonUtil.getJsonToBean(json, FlowDesignerModel.class);

		// 查询当前节点的信息
		// 查询taskDefKey
		org.activiti.engine.task.Task task = taskService.createTaskQuery().taskId(taskId).singleResult();

		ChildNode currentNode = DesignerAdapterUtil.getChildNode(json, task.getTaskDefinitionKey());

		return ActionResult.success(currentNode);
	}

	/**
	 * 转办
	 */
	@PostMapping("/delegate")
	@ResponseBody
	@Transactional
	public AjaxResult delegate(String taskId, String instanceId, String delegateToUser) {
		Task task = taskService.createTaskQuery().taskId(taskId).singleResult();
		// 添加批注信息
		Authentication.setAuthenticatedUserId(LoginHelper.getUsername());
		SysUser sysUser = userMapper.selectUserByUserName(delegateToUser);
		taskService.addComment(taskId, instanceId,
				"【" + LoginHelper.getLoginUser().getNickName() + "】将当前任务转派给【" + sysUser.getNickName() + "】办理");// comment为批注内容
		processService.delegate(taskId, LoginHelper.getUsername(), delegateToUser);

		// 获取type和contractName
		String contractName = taskService.getVariable(taskId, ProcessServiceImpl.CONTRACT_NAME).toString();
		String contractId = taskService.getVariable(taskId, ProcessServiceImpl.CONTRACT_ID).toString();
		String type = taskService.getVariable(taskId, ProcessServiceImpl.FLOW_TYPE).toString();
		userTaskListener.sendNotify(task.getName(), delegateToUser, type, contractName, contractId);

		// 更新业务表
		List<org.activiti.engine.task.Task> tasks = taskService.createTaskQuery().processInstanceId(instanceId).list();
		processService.changeFormInfo(tasks);
		flowAuditService.cleanAuditFile(instanceId, taskId);
		return success();
	}

	/**
	 * 撤销流程实例
	 */
	@PostMapping("/cancelApply")
	@ResponseBody
	@Transactional
	public AjaxResult cancelApply(String instanceId, String comment) {
		// 通过instanceId查询
		ProcessInstance processInstance = runtimeService.createProcessInstanceQuery().processInstanceId(instanceId)
				.singleResult();

		// 查询日志，如果日志数量大于1，提示已经开始审批的无法撤销
		List<TaskComment> oldTask = processService.selectHistoryByInstanceId(instanceId);
		if (oldTask.size() > 1) {
			boolean hasOtherUser = false;
			for (TaskComment c : oldTask) {
				if (!c.getUserId().equals(LoginHelper.getLoginUser().getUsername())) {
					hasOtherUser = true;
				}
			}
			if (hasOtherUser) {
				throw new ServiceException("撤销失败！只有新发起且未被审批过的流程才能撤销");
			}
		}

		// 添加用户撤销的日志
		List<org.activiti.engine.task.Task> tasks = taskService.createTaskQuery().processInstanceId(instanceId).list();
		if (tasks.size() > 0) {
			Authentication.setAuthenticatedUserId(LoginHelper.getUsername());
			taskService.addComment(tasks.get(0).getId(), instanceId, "【撤销】" + comment);// comment为批注内容
			flowAuditService.cleanAuditFile(instanceId, tasks.get(0).getId());
		}

		FlowDesignerEntity entity = flowDesignerService.getInfoByEnCode(processInstance.getProcessDefinitionKey());
		processService.cancelApply(instanceId, "用户撤销");

		flowAuditService.auditCancel(entity.getCategory(), processInstance.getId());
		return success("撤销成功");
	}

	/**
	 * 激活/挂起流程实例
	 */
	@PostMapping("/suspendOrActiveApply")
	@ResponseBody
	public AjaxResult suspendOrActiveApply(String instanceId, String suspendState) {
		processService.suspendOrActiveApply(instanceId, suspendState);
		return success();
	}

	/**
	 * 我的待办列表
	 */
	@GetMapping("/taskList")
	@ResponseBody
	public TableDataInfo taskList(TaskVo taskVo) {
		return processService.findTodoTasks(taskVo);
	}

	/**
	 * 办理任务
	 */
	@PostMapping("/complete")
	@ResponseBody
	public AjaxResult complete(@RequestBody JSONObject json) {
		// 更新流程变量
		flowAuditService.updateInstanceProp(json.getString("taskId"), json.getString("instanceId"));
		// 完成流程
		processService.complete(json.getString("taskId"), json.getString("instanceId"), json.getString("variables"));
		flowAuditService.publishAuditFileToContract(json.getString("instanceId"), json.getString("taskId"));
		return success();
	}

	/**
	 * 批量办理任务
	 */
	@PostMapping("/batchComplete")
	@ResponseBody
	@RepeatSubmit
	@Transactional
	public AjaxResult batchComplete(@RequestBody JSONObject json) {
		String variables = json.getString("variables");
		JSONArray rows = json.getJSONArray("rows");
		try {
			for (int i = 0; i < rows.size(); i++) {
				String taskId = rows.getJSONObject(i).getString("taskId");
				String instanceId = rows.getJSONObject(i).getString("instanceId");

				flowAuditService.updateInstanceProp(taskId, instanceId);
				// 完成流程
				processService.complete(taskId, instanceId, variables);
				flowAuditService.publishAuditFileToContract(instanceId, taskId);
			}
		} catch (ServiceException e) {
			throw new ServiceException("部门合同数据有误，批量审批失败");
		}
		return success();
	}

	/**
	 * 办理任务
	 */
	@PostMapping("/reject")
	@ResponseBody
	@Transactional
	public AjaxResult reject(@RequestBody JSONObject json) {
		ProcessInstance processInstance = runtimeService.createProcessInstanceQuery()
				.processInstanceId(json.getString("instanceId")).singleResult();
		processService.auditFail(json.getString("taskId"), json.getString("instanceId"), json.getString("variables"));
		FlowDesignerEntity entity = flowDesignerService.getInfoByEnCode(processInstance.getProcessDefinitionKey());
		flowAuditService.publishAuditFileToContract(json.getString("instanceId"), json.getString("taskId"));
		flowAuditService.auditFail(entity.getCategory(), processInstance.getId());
		return success();
	}

	/**
	 * 我的已办列表
	 */
	@GetMapping("/taskDoneList")
	@ResponseBody
	public TableDataInfo taskDoneList(TaskVo taskVo) {
		return processService.findDoneTasks(taskVo);
	}

	/**
	 * 我发起的流程
	 */
	@GetMapping("/taskApplyList")
	@ResponseBody
	public TableDataInfo taskApplyList(MyApplyVo myApplyVo) {
		return processService.findTaskApplyedByMe(myApplyVo);
	}

	/**
	 * 打印审批数据
	 */
	@ApiOperation("打印审批数据")
	@SaCheckPermission("contract:contractDraft:add")
	@Log(title = "打印审批数据", businessType = BusinessType.INSERT)
	@GetMapping("/printAudit")

	public R<Map> printAudit(String id) {
		ContractAuditFormVo form = this.iContractAuditFormService.queryById(Long.valueOf(id));
		ContractDraft draft = this.contractDraftMapper.selectById(form.getContractId());
		List<TaskComment> list = processService.selectHistoryByInstanceId(form.getInstanceId());

		List<TaskComment> result = new ArrayList<TaskComment>();
		for (TaskComment comment : list) {
			if (StringUtils.isNotEmpty(comment.getTaskName())) {
				result.add(comment);
			}
		}

		result.sort(new Comparator<TaskComment>() {

			@Override
			public int compare(TaskComment o1, TaskComment o2) {
				long sub = o1.getTime().getTime() - o2.getTime().getTime();
				return (int) sub;
			}
		});
		SysUser user = userMapper.selectById(form.getApplyUserId());
		SysDept dept = deptMapper.selectById(form.getApplyDept());

		// 查询项目名称
		String projectName = "";
		if (form.getProjectId() != null) {
			ConfProjectVo project = iConfProjectService.queryById("" + form.getProjectId());
			projectName = project.getProjectName();
		}

		// 查询合同类型名
		List<Long> contractTypes = JsonUtils.parseArray(draft.getContractType(), Long.class);
		StringBuffer buffer1 = new StringBuffer();
		for (Long l : contractTypes) {
			buffer1.append(formService.queryById(l).getName());
			buffer1.append("/");
		}

		String currency = dictService.getDictLabel("CONTRACT_CURRENCY", form.getCurrency());

		Map map = new HashMap();
		map.put("auditForm", form);
		map.put("contract", draft);
		map.put("tasks", result);
		map.put("applyUser", user);
		map.put("applyDept", dept);
		map.put("projectName", projectName);
		map.put("contractTypes", buffer1.substring(0, buffer1.length() - 1));
		map.put("currency", currency);
		return R.ok(map);
	}

	/**
	 * 打印审批数据
	 */
	@ApiOperation("打印变更审批数据")
	@Log(title = "打印变更审批数据", businessType = BusinessType.INSERT)
	@GetMapping("/printChange")

	public R<Map> printChange(String id) {
		ContractChangeFormVo form = this.iContractChangeFormService.queryById(Long.valueOf(id));
		ContractDraft draft = this.contractDraftMapper.selectById(form.getContractId());
		List<TaskComment> list = processService.selectHistoryByInstanceId(form.getInstanceId());

		List<TaskComment> result = new ArrayList<TaskComment>();
		for (TaskComment comment : list) {
			if (StringUtils.isNotEmpty(comment.getTaskName())) {
				result.add(comment);
			}
		}

		result.sort(new Comparator<TaskComment>() {

			@Override
			public int compare(TaskComment o1, TaskComment o2) {
				long sub = o1.getTime().getTime() - o2.getTime().getTime();
				return (int) sub;
			}
		});
		SysUser user = userMapper.selectById(form.getApplyUserId());
		SysDept dept = deptMapper.selectById(form.getApplyDept());

		// 查询项目名称
		String projectName = "";
		if (form.getProjectId() != null) {
			ConfProjectVo project = iConfProjectService.queryById("" + form.getProjectId());
			projectName = project.getProjectName();
		}

		// 查询合同类型名
		List<Long> contractTypes = JsonUtils.parseArray(draft.getContractType(), Long.class);
		StringBuffer buffer1 = new StringBuffer();
		for (Long l : contractTypes) {
			buffer1.append(formService.queryById(l).getName());
			buffer1.append("/");
		}
		String currency = dictService.getDictLabel("CONTRACT_CURRENCY", form.getCurrency());

		Map map = new HashMap();
		map.put("auditForm", form);
		map.put("contract", draft);
		map.put("tasks", result);
		map.put("applyUser", user);
		map.put("applyDept", dept);
		map.put("projectName", projectName);
		map.put("contractTypes", buffer1.substring(0, buffer1.length() - 1));
		map.put("currency", currency);
		return R.ok(map);
	}

	/**
	 * 打印审批数据
	 */
	@ApiOperation("查询我审核的合同")
	@GetMapping("/myAuditContract")
	public TableDataInfo myAuditContract(ContractDraftBo bo, PageQuery pageQuery) {
		QueryWrapper<ContractDraft> lqw = Wrappers.query();
		List<String> status = new ArrayList<String>();
		status.add(ContractEnums.ContractStatusEnums.audit.getIndex());
		status.add(ContractEnums.ContractStatusEnums.signing.getIndex());
		status.add(ContractEnums.ContractStatusEnums.signed.getIndex());
		status.add(ContractEnums.ContractStatusEnums.fulfil.getIndex());
		status.add(ContractEnums.ContractStatusEnums.suspend.getIndex());
		status.add(ContractEnums.ContractStatusEnums.done.getIndex());
		lqw.in("a.contract_status", status);
		lqw.like(StringUtils.isNotBlank(bo.getContractName()), "a.contract_name", bo.getContractName());
		lqw.eq(StringUtils.isNotBlank(bo.getContractCode()), "a.contract_code", bo.getContractCode());
		lqw.like(StringUtils.isNotBlank(bo.getPartnerNames()), "a.partner_names", bo.getPartnerNames());
		lqw.eq("a.del_flag", "0");
		lqw.eq(StringUtils.isNotBlank(bo.getContractType()), "a.contract_type", bo.getContractType());
		lqw.orderByDesc("a.create_time");
		Page<ContractDraftVo> result = myAuditContractMapper.pageMyAuditContract(pageQuery.build(), lqw,
				LoginHelper.getLoginUser().getUsername());
		TableDataInfo rspData = new TableDataInfo();
		rspData.setCode(R.SUCCESS);
		rspData.setMsg("查询成功");
		rspData.setRows(result.getRecords());
		rspData.setTotal(result.getTotal());
		return rspData;
	}
}
