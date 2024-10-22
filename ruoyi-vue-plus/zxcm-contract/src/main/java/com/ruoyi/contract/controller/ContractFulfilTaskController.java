package com.ruoyi.contract.controller;

import java.util.Arrays;
import java.util.List;

import javax.validation.constraints.NotEmpty;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.contract.domain.bo.ContractFulfilTaskBo;
import com.ruoyi.contract.domain.vo.ContractFulfilTaskVo;
import com.ruoyi.contract.model.Node;
import com.ruoyi.contract.model.Task;
import com.ruoyi.contract.service.IContractFulfilTaskService;
import com.ruoyi.verify.annotion.VLicense;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONObject;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 履约任务Controller
 *
 * @author fanhuibin
 * @date 2022-08-09
 */
@Validated
@Api(value = "履约任务控制器", tags = {"履约任务管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/fulfilTask")
public class ContractFulfilTaskController extends BaseController {

    private final IContractFulfilTaskService iContractFulfilTaskService;
    
    /**
     * 查询下属办理的任务
     */
    @ApiOperation("查询下属管理的任务")
    @SaCheckPermission("contract:fulfilTask:deptTask")
    @GetMapping("/deptTaskList")
    public TableDataInfo<ContractFulfilTaskVo> deptTaskList(ContractFulfilTaskBo bo, PageQuery pageQuery) {
        return iContractFulfilTaskService.queryMyDeptTaskList(bo, pageQuery);
    }
    
    /**
     * 查询我管理的任务
     */
    @ApiOperation("查询我管理的任务")
    @SaCheckPermission("contract:fulfilTask:myPlan")
    @GetMapping("/myPlanList")
    public TableDataInfo<ContractFulfilTaskVo> myPlanList(ContractFulfilTaskBo bo, PageQuery pageQuery) {
        return iContractFulfilTaskService.queryMyContractPlanList(bo, pageQuery);
    }
    
    /**
     * 查询下属管理的任务
     */
    @ApiOperation("查询下属管理的任务")
    @SaCheckPermission("contract:fulfilTask:deptPlan")
    @GetMapping("/deptPlanList")
    public TableDataInfo<ContractFulfilTaskVo> deptPlanList(ContractFulfilTaskBo bo, PageQuery pageQuery) {
        return iContractFulfilTaskService.queryMyDeptContractPlanList(bo, pageQuery);
    }
    
    /**
     * 查询我的待办计划
     */
    @ApiOperation("查询履约计划列表")
    @SaCheckPermission("contract:fulfilTask:list")
    @GetMapping("/todoPlanList")
    public TableDataInfo<ContractFulfilTaskVo> todoPlanList(ContractFulfilTaskBo bo, PageQuery pageQuery) {
        return iContractFulfilTaskService.queryMyContractToDoPlanList(bo, pageQuery);
    }

    /**
     * 查询我的已办计划
     */
    @ApiOperation("查询履约计划列表")
    @SaCheckPermission("contract:fulfilTask:list")
    @GetMapping("/donePlanList")
    public TableDataInfo<ContractFulfilTaskVo> donePlanList(ContractFulfilTaskBo bo, PageQuery pageQuery) {
        return iContractFulfilTaskService.queryMyContractDonePlanList(bo, pageQuery);
    }

    /**
     * 查询我的待办任务
     */
    @ApiOperation("查询履约任务列表")
    @SaCheckPermission("contract:fulfilTask:list")
    @GetMapping("/todoList")
    @VLicense
    public TableDataInfo<ContractFulfilTaskVo> todoList(ContractFulfilTaskBo bo, PageQuery pageQuery) {
        return iContractFulfilTaskService.queryMyTodoPageList(bo, pageQuery);
    }

    /**
     * 查询我的已办任务
     */
    @ApiOperation("查询履约任务列表")
    @SaCheckPermission("contract:fulfilTask:list")
    @GetMapping("/doneList")
    @VLicense
    public TableDataInfo<ContractFulfilTaskVo> doneList(ContractFulfilTaskBo bo, PageQuery pageQuery) {
        return iContractFulfilTaskService.queryMyDonePageList(bo, pageQuery);
    }

    /**
     * 选择履约模板
     */
    @ApiOperation("选择履约模板")
    @SaCheckPermission("contract:fulfilTask:add")
    @Log(title = "选择履约模板", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @GetMapping("/selectTemplate")
    @VLicense
    public R<List<Node>> selectTemplate(@RequestParam Long contractId, @RequestParam Long templateId) {
        List<Node> nodes = iContractFulfilTaskService.selectTemplate(contractId, templateId);
        return R.ok(nodes);
    }

    /**
     * 更新node
     * 
     * @return
     */
    @ApiOperation("更新node")
    @SaCheckPermission("contract:fulfilTask:add")
    @Log(title = "更新node", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/updateNode")
    @VLicense
    public R<Node> updateNode(@RequestParam Long contractId, @RequestBody Node node) {
        Node result = this.iContractFulfilTaskService.updateNode(contractId, node);
        return R.ok(result);
    }

    /**
     * 更新task
     * 
     * @return
     */
    @ApiOperation("更新node")
    @SaCheckPermission("contract:fulfilTask:add")
    @Log(title = "更新task", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/updateTask")
    @VLicense
    public R<Task> updateTask(@RequestParam Long contractId, @RequestBody Task task) {
        Task result = this.iContractFulfilTaskService.updateTask(contractId, task);
        return R.ok(result);
    }

    /**
     * 查询某个合同下的所有json
     */
    @ApiOperation("查询履约任务树形结构")
    @SaCheckPermission("contract:fulfilTask:list")
    @GetMapping("/taskJson")
    @VLicense
    public R<List<Node>> taskJson(@RequestParam Long contractId) {
        List<Node> result = this.iContractFulfilTaskService.getJsonNodeByContractId(contractId);
        return R.ok(result);
    }

    /**
     * completeNode
     * 
     * @return
     */
    @ApiOperation("更新node")
    @SaCheckPermission("contract:fulfilTask:add")
    @Log(title = "更新node", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/completeNode")
    @VLicense
    public R<Node> completeNode(@RequestParam Long nodeId) {
        Node result = this.iContractFulfilTaskService.completeNode(nodeId);
        return R.ok(result);
    }

    /**
     * changeAssigne
     * 
     * @return
     * @return
     */
    @ApiOperation("变更任务执行人")
    @SaCheckPermission("contract:fulfilTask:add")
    @Log(title = "变更任务执行人", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/changeAssignee")
    @VLicense
    public R<Object> changeAssignee(@RequestBody JSONObject object) {
        Long taskId = object.getLong("taskId");
        List<String> taskExecuter = object.getJSONArray("taskExecuter").toList(String.class);
        this.iContractFulfilTaskService.changeAssignee(taskId, taskExecuter);
        return R.ok();
    }

    /**
     * changeAssigne
     * 
     * @return
     * @return
     */
    @ApiOperation("完成任务")
    //@SaCheckPermission("contract:fulfilTask:add")
    @Log(title = "完成任务", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/completeTask")
    @VLicense
    public R<Object> completeTask(@RequestBody JSONObject object) {
        Long taskId = object.getLong("taskId");
        this.iContractFulfilTaskService.completeTask(taskId);
        return R.ok();
    }

    /**
     * 删除履约任务
     */
    @ApiOperation("删除履约任务")
    @SaCheckPermission("contract:fulfilTask:remove")
    @Log(title = "履约任务", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    @VLicense
    public R<Void> remove(@ApiParam("主键串") @NotEmpty(message = "主键不能为空") @PathVariable Long[] ids) {
        return toAjax(iContractFulfilTaskService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
}
