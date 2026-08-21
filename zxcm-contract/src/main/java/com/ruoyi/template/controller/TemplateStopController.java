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

import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.template.domain.bo.TemplateContractBo;
import com.ruoyi.template.domain.vo.TemplateContractVo;
import com.ruoyi.template.enums.TemplateEnums;
import com.ruoyi.template.service.ITemplateContractService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 已停用列表Controller
 *
 * @author zhaoxinms
 * @date 2022-08-14
 */
@Validated
@Api(value = "已停用列表控制器", tags = {"已停用列表管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/template/templateStop")
public class TemplateStopController extends BaseController {

    private final ITemplateContractService iTemplateContractService;

    /**
     * 查询已停用列表列表
     */
    @ApiOperation("查询已停用列表列表")
    @SaCheckPermission("template:templateStop:list")
    @GetMapping("/list")
    public TableDataInfo<TemplateContractVo> list(TemplateContractBo bo, PageQuery pageQuery) {
        bo.setStatus(TemplateEnums.TemplateContractStatusEnums.stop.getIndex());
        bo.setVersionShow(TemplateEnums.TemplateVersionShowEnums.yes.getIndex());
        return iTemplateContractService.queryPageList(bo, pageQuery);
    }

    @ApiOperation("重新发布模板")
    @SaCheckPermission("template:templateStop:rePublish")
    @GetMapping("/rePublish/{id}")
    public R<Void> rePublish(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") String id) {
        return toAjax(iTemplateContractService.rePublish(id) ? 1 : 0);
    }
}
