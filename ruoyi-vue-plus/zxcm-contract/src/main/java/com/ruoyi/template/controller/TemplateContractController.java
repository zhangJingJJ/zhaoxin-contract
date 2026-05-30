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

package com.ruoyi.template.controller;

import java.util.Arrays;
import java.util.List;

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
import com.ruoyi.template.domain.bo.TemplateContractBo;
import com.ruoyi.template.domain.bo.TemplateJsonBo;
import com.ruoyi.template.domain.vo.TemplateContractVo;
import com.ruoyi.template.enums.TemplateEnums;
import com.ruoyi.template.service.ITemplateContractService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 合同模板Controller
 *
 * @author zhaoxinms
 * @date 2022-08-14
 */
@Validated
@Api(value = "合同模板控制器", tags = {"合同模板管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/template/templateDrafts")
public class TemplateContractController extends BaseController {

    private final ITemplateContractService iTemplateContractService;

    /**
     * 查询合同模板列表
     */
    @ApiOperation("查询合同模板列表")
    @SaCheckPermission("template:templateDrafts:list")
    @GetMapping("/list")
    public TableDataInfo<TemplateContractVo> list(TemplateContractBo bo, PageQuery pageQuery) {
        bo.setStatus(TemplateEnums.TemplateContractStatusEnums.none.getIndex());
        return iTemplateContractService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询所有模板
     */
    @ApiOperation("查询所有模板")
    @GetMapping("/queryList")
    public R<List<TemplateContractVo>> queryList(TemplateContractBo bo) {
        bo.setLinkTemplateType(TemplateEnums.LinkTemplateTypeEnums.yes.getIndex());
        bo.setStatus(TemplateEnums.TemplateContractStatusEnums.publish.getIndex());
        return R.ok(iTemplateContractService.queryList(bo));

    }

    /**
     * 查询当前登录人可使用的模板
     */
    @ApiOperation("查询当前登录人可使用的模板")
    @GetMapping("/getLoginerCanUseTemplate")
    public R<List<TemplateContractVo>> getLoginerCanUseTemplate(TemplateContractBo bo) {
        return R.ok(iTemplateContractService.getLoginerCanUseTemplate(bo));
    }

    /**
     * 获取模板下的文件
     */
    @ApiOperation("获取合同模板详细信息")
    @SaCheckPermission("template:templateDrafts:query")
    @GetMapping("/details/{id}")
    public R<TemplateContractVo> getFiles(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") String id) {
        return R.ok(iTemplateContractService.queryFilesById(id));
    }

    /**
     * 获取合同模板详细信息
     */
    @ApiOperation("获取合同模板详细信息")
    @SaCheckPermission("template:templateDrafts:query")
    @GetMapping("/{id}")
    public R<TemplateContractVo> getInfo(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") String id) {
        return R.ok(iTemplateContractService.queryById(id));
    }

    /**
     * 发布模板
     */
    @ApiOperation("发布模板")
    @RepeatSubmit()
    @SaCheckPermission("template:templateDrafts:publish")
    @GetMapping("/publish/{id}")
    public R<Void> publish(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") String id) {
        // 2.一个模板引用的关联模板有“停用”或者“未发布”的模板是不允许发布的
        return toAjax(iTemplateContractService.publish(id) ? 1 : 0);
    }

    /**
     * 新增合同模板
     */
    @ApiOperation("新增合同模板")
    @SaCheckPermission("template:templateDrafts:add")
    @Log(title = "合同模板", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TemplateContractBo bo) {
        return toAjax(iTemplateContractService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改合同模板
     */
    @ApiOperation("修改合同模板")
    @SaCheckPermission("template:templateDrafts:edit")
    @Log(title = "合同模板", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TemplateContractBo bo) {
        return toAjax(iTemplateContractService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除合同模板
     */
    @ApiOperation("删除合同模板")
    @SaCheckPermission("template:templateDrafts:remove")
    @Log(title = "合同模板", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串") @NotEmpty(message = "主键不能为空") @PathVariable String[] ids) {
        return toAjax(iTemplateContractService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    /**
     * 修改自定义表单
     */
    @ApiOperation("修改自定义表单")
    @SaCheckPermission("template:templateDrafts:editjson")
    @Log(title = "合同模板", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/editjson")
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TemplateJsonBo bo) {
        return toAjax(iTemplateContractService.updateTemplateJson(bo) ? 1 : 0);
    }
}
