package com.ruoyi.report.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.report.domain.bo.StatContractParnerBo;
import com.ruoyi.report.domain.vo.StatContractPartnerVo;
import com.ruoyi.report.service.IContractStatService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

@Validated
@Api(value = "合同付款统计", tags = {"合同付款统计"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/stat/contractPartner")
public class StatContractPartnerController extends BaseController {

    @Autowired
    private IContractStatService contractStatService;

    @ApiOperation("供应商列表")
    @SaCheckPermission("stat:contract:partner")
    @GetMapping("/partner")
    public R<StatContractPartnerVo> bot(StatContractParnerBo bo) {
        StatContractPartnerVo vo = new StatContractPartnerVo();
        contractStatService.listContractByParnter(vo, bo);
        return R.ok(vo);
    }
}
