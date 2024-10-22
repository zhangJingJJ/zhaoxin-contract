package com.ruoyi.coordinate.controller;

import java.util.List;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.coordinate.domain.bo.ContractCollabCheckInfoBo;
import com.ruoyi.coordinate.domain.vo.ContractCollabCheckInfoVo;
import com.ruoyi.coordinate.service.IContractCollabCheckInfoService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

@Validated
@Api(value = "合同协同消息审查控制器", tags = {"合同协同消息审查"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/collabCheckInfo")
public class ContractCollabCheckInfoController extends BaseController {

    private final IContractCollabCheckInfoService iContractCollabCheckInfoService;

    @ApiOperation("合同消息审查保存")
    @SaCheckPermission("contract:collabCheckInfo:add")
    @Log(title = "合同消息审查保存", businessType = BusinessType.INSERT)
    @PostMapping
    @RepeatSubmit()
    public R<Void> add(@RequestBody ContractCollabCheckInfoBo bo) {
        boolean flag = iContractCollabCheckInfoService.insertByBo(bo);
        return toAjax(flag ? 1 : 0);
    }

    @ApiOperation("合同消息列表")
    @SaCheckPermission("contract:collabCheckInfo:list")
    @GetMapping
    public TableDataInfo<ContractCollabCheckInfoVo> list(String infoId) {
        List<ContractCollabCheckInfoVo> list = iContractCollabCheckInfoService.listByBo(infoId);
        return TableDataInfo.build(list);
    }
}
