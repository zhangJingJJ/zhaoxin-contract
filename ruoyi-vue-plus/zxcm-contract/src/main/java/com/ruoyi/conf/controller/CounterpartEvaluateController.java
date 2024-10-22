package com.ruoyi.conf.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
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
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.conf.domain.bo.CounterpartEvaluateBo;
import com.ruoyi.conf.domain.vo.CounterpartEvaluateVo;
import com.ruoyi.conf.service.ICounterpartEvaluateService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

@Validated
@Api(value = "相对方供应商评估", tags = {"相对方供应商评估"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/counterpart/evaluate")
public class CounterpartEvaluateController extends BaseController {

    @Autowired
    private ICounterpartEvaluateService counterpartEvaluateService;

    @ApiOperation("查询相对方供应商评估")
    @SaCheckPermission("counterpart:evaluate:list")
    @GetMapping
    public TableDataInfo<CounterpartEvaluateVo> list(CounterpartEvaluateBo bo, PageQuery pageQuery) {
        return counterpartEvaluateService.queryPageList(bo, pageQuery);
    }

    @ApiOperation("录入相对方供应商评估")
    @SaCheckPermission("counterpart:evaluate:edit")
    @Log(title = "供应商评估", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CounterpartEvaluateBo bo) {
        return toAjax(counterpartEvaluateService.updateByBo(bo) ? 1 : 0);
    }
}
