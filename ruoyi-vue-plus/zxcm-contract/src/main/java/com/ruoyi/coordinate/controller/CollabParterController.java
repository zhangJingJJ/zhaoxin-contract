package com.ruoyi.coordinate.controller;

import java.util.Arrays;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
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
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.coordinate.domain.bo.CollabParterBo;
import com.ruoyi.coordinate.domain.vo.CollabParterVo;
import com.ruoyi.coordinate.service.ICollabParterService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

@Validated
@Api(value = "协同过程中参与人员更新", tags = {"协同过程中参与人员更新"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/collabParter")
public class CollabParterController extends BaseController {

    @Autowired
    private ICollabParterService collabParterService;

    @ApiOperation("列表")
    @SaCheckPermission("collab:parter:list")
    @GetMapping("/list")
    public TableDataInfo<CollabParterVo> list(CollabParterBo bo, PageQuery pageQuery) {
        return collabParterService.queryPageList(bo, pageQuery);
    }

    @ApiOperation("获取协同参与人详细信息")
    @SaCheckPermission("collab:parter:get")
    @GetMapping("/get/{id}")
    public R<CollabParterVo> getInfo(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") String id) {
        return R.ok(collabParterService.getById(id));
    }

    @ApiOperation("新增协同参与人")
    @SaCheckPermission("collab:parter:add")
    @Log(title = "协同参与人", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CollabParterBo bo) {
        return toAjax(collabParterService.inertByBo(bo) ? 1 : 0);
    }

    @ApiOperation("修改协同参与人")
    @SaCheckPermission("collab:parter:edit")
    @Log(title = "协同参与人", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CollabParterBo bo) {
        return toAjax(collabParterService.updateByBo(bo) ? 1 : 0);
    }

    @ApiOperation("删除协同参与人")
    @SaCheckPermission("collab:parter:remove")
    @Log(title = "删除协同参与人", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串") @NotEmpty(message = "主键不能为空") @PathVariable String[] ids) {
        return toAjax(collabParterService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
}
