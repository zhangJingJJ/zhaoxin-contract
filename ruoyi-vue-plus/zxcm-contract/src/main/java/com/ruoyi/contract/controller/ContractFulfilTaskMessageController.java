package com.ruoyi.contract.controller;

import java.util.Arrays;
import java.util.List;

import javax.validation.constraints.NotEmpty;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.contract.domain.bo.ContractFulfilTaskMessageBo;
import com.ruoyi.contract.domain.vo.ContractFulfilTaskMessageVo;
import com.ruoyi.contract.service.IContractFulfilTaskMessageService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 履约任务消息Controller
 *
 * @author fanhuibin
 * @date 2022-08-18
 */
@Validated
@Api(value = "履约任务消息控制器", tags = {"履约任务消息管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/fulfilTaskMessage")
public class ContractFulfilTaskMessageController extends BaseController {

    private final IContractFulfilTaskMessageService iContractFulfilTaskMessageService;

    /**
     * 查询履约任务消息列表
     */
    @ApiOperation("查询履约任务消息列表")
    @SaCheckPermission("contract:fulfilTask:list")
    @GetMapping("/list")
    public R<List<ContractFulfilTaskMessageVo>> list(ContractFulfilTaskMessageBo bo) {
        return R.ok(iContractFulfilTaskMessageService.queryList(bo));
    }

    /**
     * 新增履约任务消息
     */
    @ApiOperation("新增履约任务消息")
    @SaCheckPermission("contract:fulfilTask:add")
    @Log(title = "履约任务消息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ContractFulfilTaskMessageBo bo) {
        return toAjax(iContractFulfilTaskMessageService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改履约任务消息
     */
    @ApiOperation("修改履约任务消息")
    @SaCheckPermission("contract:fulfilTask:edit")
    @Log(title = "履约任务消息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ContractFulfilTaskMessageBo bo) {
        return toAjax(iContractFulfilTaskMessageService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除履约任务消息
     */
    @ApiOperation("删除履约任务消息")
    @SaCheckPermission("contract:fulfilTask:remove")
    @Log(title = "履约任务消息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串") @NotEmpty(message = "主键不能为空") @PathVariable Long[] ids) {
        return toAjax(iContractFulfilTaskMessageService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
}
