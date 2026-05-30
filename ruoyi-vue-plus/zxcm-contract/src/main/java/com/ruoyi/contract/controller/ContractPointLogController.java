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

package com.ruoyi.contract.controller;

import java.util.ArrayList;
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
import com.ruoyi.contract.domain.bo.ContractPointLogBo;
import com.ruoyi.contract.domain.vo.ContractPointLogVo;
import com.ruoyi.contract.service.IContractPointLogService;
import com.ruoyi.event.ContractEventEnum;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 合同节点日志Controller
 *
 * @author zhaoxinms
 * @date 2023-10-10
 */
@Validated
@Api(value = "合同节点日志控制器", tags = {"合同节点日志管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/pointLog")
public class ContractPointLogController extends BaseController {

    private final IContractPointLogService iContractPointLogService;

    /**
     * 查询节点类型
     */
    @ApiOperation("查询合同节点类型")
    @GetMapping("/eventList")
    public R<List> eventList() {
        List list = new ArrayList();
        for (ContractEventEnum statusEnum : ContractEventEnum.values()) {
            Map keyValue = new HashMap();
            keyValue.put("label", statusEnum.getName());
            keyValue.put("value", statusEnum.getIndex());
            list.add(keyValue);
        }

        return R.ok(list);
    }

    /**
     * 查询合同节点日志列表
     */
    @ApiOperation("查询合同节点日志列表")
    @SaCheckPermission("contract:pointLog:list")
    @GetMapping("/list")
    public TableDataInfo<ContractPointLogVo> list(ContractPointLogBo bo, PageQuery pageQuery) {
        return iContractPointLogService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出合同节点日志列表
     */
    @ApiOperation("导出合同节点日志列表")
    @SaCheckPermission("contract:pointLog:export")
    @Log(title = "合同节点日志", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ContractPointLogBo bo, HttpServletResponse response) {
        List<ContractPointLogVo> list = iContractPointLogService.queryList(bo);
        ExcelUtil.exportExcel(list, "合同节点日志", ContractPointLogVo.class, response);
    }

    /**
     * 获取合同节点日志详细信息
     */
    @ApiOperation("获取合同节点日志详细信息")
    @SaCheckPermission("contract:pointLog:query")
    @GetMapping("/{id}")
    public R<ContractPointLogVo> getInfo(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") Long id) {
        return R.ok(iContractPointLogService.queryById(id));
    }

    /**
     * 新增合同节点日志
     */
    @ApiOperation("新增合同节点日志")
    @SaCheckPermission("contract:pointLog:add")
    @Log(title = "合同节点日志", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ContractPointLogBo bo) {
        return toAjax(iContractPointLogService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改合同节点日志
     */
    @ApiOperation("修改合同节点日志")
    @SaCheckPermission("contract:pointLog:edit")
    @Log(title = "合同节点日志", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ContractPointLogBo bo) {
        return toAjax(iContractPointLogService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除合同节点日志
     */
    @ApiOperation("删除合同节点日志")
    @SaCheckPermission("contract:pointLog:remove")
    @Log(title = "合同节点日志", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串") @NotEmpty(message = "主键不能为空") @PathVariable Long[] ids) {
        return toAjax(iContractPointLogService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
}
