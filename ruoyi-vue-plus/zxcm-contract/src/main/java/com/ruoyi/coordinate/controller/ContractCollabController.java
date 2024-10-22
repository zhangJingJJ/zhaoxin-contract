package com.ruoyi.coordinate.controller;

import java.util.HashMap;

import java.util.List;
import java.util.Map;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.contract.model.ContractCollaborators;
import com.ruoyi.coordinate.domain.bo.CollabNotifyBo;
import com.ruoyi.coordinate.domain.bo.ContractCollabBo;
import com.ruoyi.coordinate.domain.bo.ContractCollabSearchBo;
import com.ruoyi.coordinate.domain.vo.ContractCollabUsersVo;
import com.ruoyi.coordinate.service.IContractCollabService;
import com.ruoyi.coordinate.service.IContractCollabUsersService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
@Validated
@Api(value = "合同协同控制器", tags = {"合同协同"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/collab")
public class ContractCollabController extends BaseController {

    private final IContractCollabUsersService iContractCollabUsersService;
    private final IContractCollabService iContractCollabService;

    @ApiOperation("查询协同审理列表")
    @SaCheckPermission("contract:draftCoordination:list")
    @GetMapping
    public TableDataInfo<ContractCollabUsersVo> page(PageQuery pageQuery, ContractCollabSearchBo bo) {
        TableDataInfo<ContractCollabUsersVo> page = iContractCollabUsersService.pageContractCollabUsers(pageQuery, bo);
        return page;
    }

    @ApiOperation("发起协同")
    @Log(title = "发起协同", businessType = BusinessType.INSERT)
    @PostMapping
    @RepeatSubmit()
    public R<Void> add(@RequestBody ContractCollabBo bo) {
        boolean flag = iContractCollabService.insertByBo(bo);
        return toAjax(flag ? 1 : 0);
    }

    @ApiOperation("修改协同人员")
    @Log(title = "修改协同人员", businessType = BusinessType.UPDATE)
    @PutMapping
    @RepeatSubmit()
    public R<String> edit(@RequestBody ContractCollabBo bo) {
        String con = iContractCollabService.updateUserByBo(bo);
        return R.ok("更新成功", con);
    }

    @ApiOperation("结束协同")
    @Log(title = "结束协同", businessType = BusinessType.DELETE)
    @PutMapping("/quit")
    @RepeatSubmit()
    public R<Void> quit(@RequestBody ContractCollabBo bo) {
        boolean flag = iContractCollabService.quitByBo(bo);
        return toAjax(flag ? 1 : 0);
    }

    @ApiOperation("获取所有的协同人")
    @GetMapping("/collaborators")
    public TableDataInfo<ContractCollaborators> collaborators(String contractId) {

        List<ContractCollaborators> list = iContractCollabService.getUsers(contractId);
        return TableDataInfo.build(list);
    }

    @ApiOperation("退出协同")
    @PostMapping("/exit")
    public R<Void> exit(@RequestBody ContractCollabBo bo) {
        iContractCollabService.exitByBo(bo);
        return toAjax(1);
    }

    @ApiOperation("审核通过")
    @PostMapping("/pass")
    public R<Void> pass(@RequestBody ContractCollabBo bo) {
        iContractCollabService.pass(bo);
        return toAjax(1);
    }

    @ApiOperation("催办")
    @PostMapping("/notify")
    public R<Void> notify(@RequestBody CollabNotifyBo bo) {
        iContractCollabService.notifyCbMessage(bo.getContractId(), bo.getUserId());
        return toAjax(1);
    }

    @ApiOperation("登陆人状态")
    @GetMapping("/getCheckStatus")
    public R<Map<String, Object>> getCheckStatus(String contractId) {
        boolean flag = iContractCollabService.getCheckStatus(contractId);
        ContractCollabUsersVo vo = iContractCollabUsersService.selectByLoginUser(contractId);
        Map<String, Object> map = new HashMap<>();
        map.put("show", flag);
        map.put("vo", vo); //
        return R.ok(map);
    }
}
