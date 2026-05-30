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

package com.ruoyi.conf.controller;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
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
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.conf.domain.bo.ConfBillRuleBo;
import com.ruoyi.conf.domain.vo.ConfBillRuleVo;
import com.ruoyi.conf.service.IConfBillRuleService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 编号规则Controller
 *
 * @author zhaoxinms
 * @date 2022-07-19
 */
@Validated
@Api(value = "编号规则控制器", tags = {"编号规则管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/conf/billRule")
public class ConfBillRuleController extends BaseController {

    private final IConfBillRuleService iConfBillRuleService;

    /**
     * 查询编号规则列表
     */
    @ApiOperation("查询编号规则列表")
    @SaCheckPermission("conf:billRule:list")
    @GetMapping("/list")
    public TableDataInfo<ConfBillRuleVo> list(ConfBillRuleBo bo, PageQuery pageQuery) {
        return iConfBillRuleService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出编号规则列表
     */
    @ApiOperation("导出编号规则列表")
    @SaCheckPermission("conf:billRule:export")
    @Log(title = "编号规则", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ConfBillRuleBo bo, HttpServletResponse response) {
        List<ConfBillRuleVo> list = iConfBillRuleService.queryList(bo);
        ExcelUtil.exportExcel(list, "编号规则", ConfBillRuleVo.class, response);
    }

    /**
     * 获取编号规则详细信息
     */
    @ApiOperation("获取编号规则详细信息")
    @SaCheckPermission("conf:billRule:query")
    @GetMapping("/{id}")
    public R<ConfBillRuleVo> getInfo(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") Long id) {
        return R.ok(iConfBillRuleService.queryById(id));
    }

    /**
     * 新增编号规则
     */
    @ApiOperation("新增编号规则")
    @SaCheckPermission("conf:billRule:add")
    @Log(title = "编号规则", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ConfBillRuleBo bo) {
        return toAjax(iConfBillRuleService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改编号规则
     */
    @ApiOperation("修改编号规则")
    @SaCheckPermission("conf:billRule:edit")
    @Log(title = "编号规则", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ConfBillRuleBo bo) {
        return toAjax(iConfBillRuleService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除编号规则
     */
    @ApiOperation("删除编号规则")
    @SaCheckPermission("conf:billRule:remove")
    @Log(title = "编号规则", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串") @NotEmpty(message = "主键不能为空") @PathVariable Long[] ids) {
        return toAjax(iConfBillRuleService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    @ApiOperation("清除缓存")
    @GetMapping("/useBillNumber/{enCode}")
    public R<Object> useBillNumber(@PathVariable("enCode") String enCode) {
        iConfBillRuleService.useBillNumber(enCode);
        return R.ok();
    }

    @ApiOperation("获取流水号")
    @GetMapping("/getBillNumber/{enCode}")
    public R<Object> getBillNumber(@PathVariable("enCode") String enCode, @RequestParam("flowCode") String flowCode,
        @RequestParam("contractTypeCode") String contractTypeCode) {
        Map<String, String> map = new HashMap<String, String>();
        map.put("flowCode", flowCode);
        map.put("contractTypeCode", contractTypeCode);
        Object data = iConfBillRuleService.getBillNumber(enCode, map, true);
        return R.ok(data);
    }

}
