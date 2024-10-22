package com.ruoyi.contract.controller;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.bo.ContractReviewBo;
import com.ruoyi.contract.domain.bo.ContractSaelNotesBo;
import com.ruoyi.contract.domain.vo.ContractReviewVo;
import com.ruoyi.contract.domain.vo.ContractSaelNotesVo;
import com.ruoyi.contract.service.IContractIParticipateInService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

/**
 * 我参与的合同Controller
 *
 * @author 风轻云淡
 * @date 2022-10-11
 */
@Validated
@Api(value = "我参与的合同", tags = {"我参与的合同"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/participate")
public class ContractIParticipateInController extends BaseController {

    private final IContractIParticipateInService iContractIParticipateInService;

    /**
     * 查询我用印的列表
     */
    @ApiOperation("查询我用印的列表")
    @GetMapping("/sealList")
    public TableDataInfo<ContractSaelNotesVo> sealList(ContractSaelNotesBo bo, PageQuery pageQuery) {
        return iContractIParticipateInService.queryPageSealList(bo, pageQuery);
    }

    /**
     * 查询我复核的列表
     */
    @ApiOperation("查询我复核的列表")
    @GetMapping("/reviewList")
    public TableDataInfo<ContractReviewVo> reviewList(ContractReviewBo bo, PageQuery pageQuery) {
        return iContractIParticipateInService.queryPageReviewList(bo, pageQuery);
    }

}
