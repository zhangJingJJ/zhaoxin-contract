package com.ruoyi.coordinate.controller;

import java.util.List;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.coordinate.domain.vo.ContractCollabRecordVo;
import com.ruoyi.coordinate.service.IContractCollabRecordService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

@Validated
@Api(value = "合同协同日志控制器", tags = {"合同协同日志管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/collabReord")
public class ContractCollabRecordController extends BaseController {

    private final IContractCollabRecordService iContractCollabRecordService;

    @ApiOperation("合同消息列表")
    @GetMapping
    public TableDataInfo<ContractCollabRecordVo> list(String contractId) {
        List<ContractCollabRecordVo> list = iContractCollabRecordService.listByBo(contractId);
        return TableDataInfo.build(list);
    }
}
