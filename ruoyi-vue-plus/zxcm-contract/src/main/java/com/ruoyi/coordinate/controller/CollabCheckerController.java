package com.ruoyi.coordinate.controller;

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
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.coordinate.domain.bo.CollabCheckerBo;
import com.ruoyi.coordinate.domain.vo.CollabCheckerVo;
import com.ruoyi.coordinate.service.ICollabCheckerService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

@Validated
@Api(value = "协同过程中审查人员更新", tags = {"协同过程中审查人员更新"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/collabChecker")
public class CollabCheckerController extends BaseController {

    @Autowired
    private ICollabCheckerService collabCheckerService;

    @ApiOperation("修改协同审查人员")
    @SaCheckPermission("collab:checker:edit")
    @Log(title = "修改协同审查人员", businessType = BusinessType.UPDATE)
    @PutMapping
    @RepeatSubmit()
    public R<Void> edit(@RequestBody CollabCheckerBo bo) {
        boolean flag = collabCheckerService.updateByBo(bo);
        return toAjax(flag ? 1 : 0);
    }

    @ApiOperation("获取审查信息")
    @SaCheckPermission("collab:checker:edit")
    @GetMapping("/get")
    public R<CollabCheckerVo> getById() {

        return R.ok(this.collabCheckerService.getOne());
    }
}
