package com.ruoyi.contract.controller;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.service.IContractICreatedService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

/**
 * 我创建的合同Controller
 *
 * @author 风轻云淡
 * @date 2022-10-11
 */
@Validated
@Api(value = "我创建的合同", tags = {"我创建的合同"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/iCreated")
public class ContractICreatedController extends BaseController {

    private final IContractICreatedService iIContractICreatedService;

    /**
     * 查询我创建的合同列表
     */
    @ApiOperation("查询我创建的合同列表")
    @GetMapping("/list")
    public TableDataInfo<ContractDraftVo> list(ContractDraftBo bo, PageQuery pageQuery) {
        return iIContractICreatedService.queryPageList(bo, pageQuery);
    }

}
