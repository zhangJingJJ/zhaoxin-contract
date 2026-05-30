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

import java.util.List;

import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSONObject;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.conf.util.JsonUtil;
import com.ruoyi.template.domain.TemplateContract;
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
 * 已发布列表Controller
 *
 * @author zhaoxinms
 * @date 2022-08-14
 */
@Validated
@Api(value = "已发布列表控制器", tags = {"已发布列表管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/template/templatePublish")
public class TemplatePublishController extends BaseController {

    private final ITemplateContractService iTemplateContractService;

    /**
     * 查询已发布列表列表
     */
    @ApiOperation("查询已发布列表列表")
    @SaCheckPermission("template:templatePublish:list")
    @GetMapping("/list")
    public String list(TemplateContractBo bo, PageQuery pageQuery) {
        bo.setStatus(TemplateEnums.TemplateContractStatusEnums.publish.getIndex());
        bo.setVersionShow(TemplateEnums.TemplateVersionShowEnums.yes.getIndex());
        TableDataInfo<TemplateContractVo> tableDataInfo = iTemplateContractService.queryPageList(bo, pageQuery);
        return JsonUtil.toStringTableInfoExclude(tableDataInfo, TemplateContractVo.class, "json");
    }

    /**
     * 获取已经停用的详细信息
     */
    @ApiOperation("已发布列表停用")
    @SaCheckPermission("template:templatePublish:stop")
    @GetMapping("/stop/{id}")
    public R<Void> stop(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") String id) {
        // 1.关联模板停用， 使用该模板的非关联模板需要一起停用。关联模板重新发布之后，引用他的非关联模板不会发布，需要单独执行发布。
        return toAjax(iTemplateContractService.stop(id) ? 1 : 0);
    }

    /**
     * 发布新版本
     */
    @ApiOperation("发布新版本")
    @SaCheckPermission("template:templatePublish:newVersion")
    @PostMapping("/newVersion")
    public R<Void> newVersion(@RequestBody JSONObject object) {
        this.iTemplateContractService.addNewVersion(object.getString("templateId"), object.getString("newVersion"));
        return R.ok();
    }

    /**
     * 版本列表
     */
    @ApiOperation("查询所有版本记录")
    @SaCheckPermission("template:templatePublish:versionList")
    @GetMapping("/versionList")
    public R<List<TemplateContract>> versionList(String templateCode) {
        List<TemplateContract> templates = this.iTemplateContractService.getPublishedByCode(templateCode);
        return R.ok(templates);
    }

    /**
     * 切换版本
     */
    @ApiOperation("查询所有版本记录")
    @SaCheckPermission("template:templatePublish:versionList")
    @GetMapping("/changeVersion")
    public R<Void> changeVersion(String templateId) {
        this.iTemplateContractService.changeVersion(templateId);
        return R.ok();
    }
}
