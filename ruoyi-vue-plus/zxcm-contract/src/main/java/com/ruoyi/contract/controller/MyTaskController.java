package com.ruoyi.contract.controller;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.bo.ContractFulfilTaskBo;
import com.ruoyi.contract.domain.vo.ContractFulfilTaskVo;
import com.ruoyi.contract.service.IContractFulfilTaskService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

/**
 * 我的任务
 *
 * @author fanhuibin
 * @date 2022-08-09
 */
@Validated
@Api(value = "我的任务", tags = {"我的任务管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/myTask")
public class MyTaskController extends BaseController {

    private final IContractFulfilTaskService iContractFulfilTaskService;

    /**
     * 查询我的待办任务。
     */
    @ApiOperation("查询我的待办任务")
    @SaCheckPermission("contract:myTask:list")
    @GetMapping("/myContractInfo")
    public TableDataInfo<ContractFulfilTaskVo> todoList(ContractFulfilTaskBo bo, PageQuery pageQuery) {
        return iContractFulfilTaskService.queryMyTodoPageList(bo, pageQuery);
    }

    /**
     * 查询我的已办任务
     */
    @ApiOperation("查询我的已办任务")
    @SaCheckPermission("contract:myTask:list")
    @GetMapping("/myContractTask")
    public TableDataInfo<ContractFulfilTaskVo> doneList(ContractFulfilTaskBo bo, PageQuery pageQuery) {
        return iContractFulfilTaskService.queryMyDonePageList(bo, pageQuery);
    }
}
