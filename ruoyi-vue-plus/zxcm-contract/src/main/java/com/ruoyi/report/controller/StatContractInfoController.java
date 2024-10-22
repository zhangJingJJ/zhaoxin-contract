package com.ruoyi.report.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.form.domain.bo.FormBo;
import com.ruoyi.form.domain.vo.FormVo;
import com.ruoyi.form.service.IFormService;
import com.ruoyi.report.domain.vo.ContractMidStatVo;
import com.ruoyi.report.domain.vo.StatContractCompareVo;
import com.ruoyi.report.service.IContractStatService;
import com.ruoyi.util.StatDateUtil;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

@Validated
@Api(value = "合同情况报表", tags = {"合同情况报表"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/stat/contractInfo")
public class StatContractInfoController extends BaseController {

    @Autowired
    private IContractStatService contractStatService;

    @Autowired
    private IFormService formService;

    @ApiOperation("收款类")
    @SaCheckPermission("stat:contractInfo:info")
    @GetMapping("/income")
    public R<List<StatContractCompareVo>> income(ContractDraftBo bo) {

        List<StatContractCompareVo> list = new ArrayList<>();
        FormBo formBo = new FormBo();
        formBo.setParentId(0L);
        List<FormVo> forms = formService.queryList(formBo);

        List<Long> dates = StatDateUtil.getNowYear();
        ContractMidStatVo vo = new ContractMidStatVo();
        contractStatService.getContractCountByType(vo, forms, dates, bo);
        contractStatService.getContractAmountByType(vo, forms, dates, bo);
        contractStatService.getRealContractAmountByType(vo, forms, dates, bo);

        List<Long> dates1 = StatDateUtil.getLastYear();
        ContractMidStatVo vo1 = new ContractMidStatVo();
        contractStatService.getContractCountByType(vo1, forms, dates1, bo);
        contractStatService.getContractAmountByType(vo1, forms, dates1, bo);
        contractStatService.getRealContractAmountByType(vo1, forms, dates1, bo);

        int k = 0;
        for (FormVo formVo : forms) {
            int v1 = vo.getInCountList().get(k).getValue();
            int v2 = vo1.getInCountList().get(k).getValue();
            StatContractCompareVo compareVo = new StatContractCompareVo();
            compareVo.setContractTypeName(formVo.getName());
            compareVo.setTotal(v1);
            compareVo.setAmount(vo.getInAmountList().get(k).getValue());
            compareVo.setRealAmount(vo.getInRealAmountList().get(k).getValue());
            compareVo.setOldTotal(v2);
            compareVo.setOldAmount(vo1.getInAmountList().get(k).getValue());
            compareVo.setOldRealAmount(vo1.getInRealAmountList().get(k).getValue());
            list.add(compareVo);
            k++;
        }
        return R.ok(list);
    }

    @ApiOperation("付款类")
    @SaCheckPermission("stat:contractInfo:info")
    @GetMapping("/payment")
    public R<List<StatContractCompareVo>> payment(ContractDraftBo bo) {

        List<StatContractCompareVo> list = new ArrayList<>();
        FormBo formBo = new FormBo();
        formBo.setParentId(0L);
        List<FormVo> forms = formService.queryList(formBo);

        List<Long> dates = StatDateUtil.getNowYear();
        ContractMidStatVo vo = new ContractMidStatVo();
        contractStatService.getContractCountByType(vo, forms, dates, bo);
        contractStatService.getContractAmountByType(vo, forms, dates, bo);
        contractStatService.getRealContractAmountByType(vo, forms, dates, bo);

        List<Long> dates1 = StatDateUtil.getLastYear();
        ContractMidStatVo vo1 = new ContractMidStatVo();
        contractStatService.getContractCountByType(vo1, forms, dates1, bo);
        contractStatService.getContractAmountByType(vo1, forms, dates1, bo);
        contractStatService.getRealContractAmountByType(vo1, forms, dates1, bo);

        int k = 0;
        for (FormVo formVo : forms) {
            int v1 = vo.getOutCountList().get(k).getValue();
            int v2 = vo1.getOutCountList().get(k).getValue();
            // if(v1 > 0 || v2 > 0) {
            StatContractCompareVo compareVo = new StatContractCompareVo();
            compareVo.setContractTypeName(formVo.getName());
            compareVo.setTotal(v1);
            compareVo.setAmount(vo.getOutAmountList().get(k).getValue());
            compareVo.setRealAmount(vo.getOutRealAmountList().get(k).getValue());
            compareVo.setOldTotal(v2);
            compareVo.setOldAmount(vo1.getOutAmountList().get(k).getValue());
            compareVo.setOldRealAmount(vo1.getOutRealAmountList().get(k).getValue());
            list.add(compareVo);
            // }
            k++;
        }
        return R.ok(list);
    }

}
