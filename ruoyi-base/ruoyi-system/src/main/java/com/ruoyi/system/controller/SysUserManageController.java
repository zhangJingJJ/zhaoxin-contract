/*
 * Copyright (c) 2021-2026 山西肇新科技有限公司 (Shanxi Zhaoxin Technology Co., Ltd.)
 * 合同管理系统 / Contract Management System
 * 官网 / Website: http://zhaoxinms.com
 *
 * 我们立志打造国内最好的合同系统。
 * We are committed to building the best contract management system in China.
 *
 * 本项目基于 RuoYi-Vue-Plus (MIT License) 二次开发。
 * Built upon RuoYi-Vue-Plus. Licensed under the MIT License.
 * See the LICENSE file in the project root for full license text.
 */

package com.ruoyi.system.controller;

import java.util.List;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

import lombok.RequiredArgsConstructor;
import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.common.core.validate.QueryGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.vo.SysUserManageVo;
import com.ruoyi.system.domain.bo.SysUserManageBo;
import com.ruoyi.system.service.ISysUserManageService;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiOperation;

/**
 * 用户数据管辖功能Controller
 *
 * @author zhaoxinms
 * @date 2024-06-22
 */
@Validated
@Api(value = "用户数据管辖功能控制器", tags = {"用户数据管辖功能管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/userManage")
public class SysUserManageController extends BaseController {

    private final ISysUserManageService iSysUserManageService;

    /**
     * 查询用户数据管辖功能列表
     */
    @ApiOperation("查询用户数据管辖功能列表")
    @SaCheckPermission("system:role:list")
    @GetMapping("/list")
    public TableDataInfo<SysUserManageVo> list(SysUserManageBo bo, PageQuery pageQuery) {
        return iSysUserManageService.queryPageList(bo, pageQuery);
    }

    /**
     * 获取用户数据管辖功能详细信息
     */
    @ApiOperation("获取用户数据管辖功能详细信息")
    @SaCheckPermission("system:role:query")
    @GetMapping("/{id}")
    public R<SysUserManageVo> getInfo(@ApiParam("主键")
                                     @NotNull(message = "主键不能为空")
                                     @PathVariable("id") String id) {
        return R.ok(iSysUserManageService.queryById(id));
    }

    /**
     * 新增用户数据管辖功能
     */
    @ApiOperation("新增用户数据管辖功能")
    @SaCheckPermission("system:role:add")
    @Log(title = "用户数据管辖功能", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SysUserManageBo bo) {
        return toAjax(iSysUserManageService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改用户数据管辖功能
     */
    @ApiOperation("修改用户数据管辖功能")
    @SaCheckPermission("system:role:edit")
    @Log(title = "用户数据管辖功能", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SysUserManageBo bo) {
        return toAjax(iSysUserManageService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除用户数据管辖功能
     */
    @ApiOperation("删除用户数据管辖功能")
    @SaCheckPermission("system:role:remove")
    @Log(title = "用户数据管辖功能", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串")
                                       @NotEmpty(message = "主键不能为空")
                                       @PathVariable String[] ids) {
        return toAjax(iSysUserManageService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
}
