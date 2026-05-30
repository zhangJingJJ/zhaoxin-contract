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

package com.ruoyi.notify.controller;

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
import com.ruoyi.notify.domain.vo.NotifyLogVo;
import com.ruoyi.notify.domain.bo.NotifyLogBo;
import com.ruoyi.notify.service.INotifyLogService;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiOperation;

/**
 * 消息通知记录Controller
 *
 * @author zhaoxinms
 * @date 2022-07-22
 */
@Validated
@Api(value = "消息通知记录控制器", tags = {"消息通知记录管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/notify/log")
public class NotifyLogController extends BaseController {

    private final INotifyLogService iNotifyLogService;

    /**
     * 查询消息通知记录列表
     */
    @ApiOperation("查询消息通知记录列表")
    @SaCheckPermission("notify:log:list")
    @GetMapping("/list")
    public TableDataInfo<NotifyLogVo> list(NotifyLogBo bo, PageQuery pageQuery) {
        return iNotifyLogService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出消息通知记录列表
     */
    @ApiOperation("导出消息通知记录列表")
    @SaCheckPermission("notify:log:export")
    @Log(title = "消息通知记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(NotifyLogBo bo, HttpServletResponse response) {
        List<NotifyLogVo> list = iNotifyLogService.queryList(bo);
        ExcelUtil.exportExcel(list, "消息通知记录", NotifyLogVo.class, response);
    }

    /**
     * 获取消息通知记录详细信息
     */
    @ApiOperation("获取消息通知记录详细信息")
    @SaCheckPermission("notify:log:query")
    @GetMapping("/{id}")
    public R<NotifyLogVo> getInfo(@ApiParam("主键")
                                     @NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(iNotifyLogService.queryById(id));
    }

    /**
     * 新增消息通知记录
     */
    @ApiOperation("新增消息通知记录")
    @SaCheckPermission("notify:log:add")
    @Log(title = "消息通知记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody NotifyLogBo bo) {
        return toAjax(iNotifyLogService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改消息通知记录
     */
    @ApiOperation("修改消息通知记录")
    @SaCheckPermission("notify:log:edit")
    @Log(title = "消息通知记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody NotifyLogBo bo) {
        return toAjax(iNotifyLogService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除消息通知记录
     */
    @ApiOperation("删除消息通知记录")
    @SaCheckPermission("notify:log:remove")
    @Log(title = "消息通知记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串")
                                       @NotEmpty(message = "主键不能为空")
                                       @PathVariable Long[] ids) {
        return toAjax(iNotifyLogService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
}
