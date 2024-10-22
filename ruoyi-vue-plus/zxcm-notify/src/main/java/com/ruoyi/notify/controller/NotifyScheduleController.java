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
import com.ruoyi.notify.domain.vo.NotifyScheduleVo;
import com.ruoyi.notify.domain.bo.NotifyScheduleBo;
import com.ruoyi.notify.service.INotifyScheduleService;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiOperation;

/**
 * 消息提醒计划任务Controller
 *
 * @author ruoyi
 * @date 2023-07-31
 */
@Validated
@Api(value = "消息提醒计划任务控制器", tags = {"消息提醒计划任务管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/notify/schedule")
public class NotifyScheduleController extends BaseController {

    private final INotifyScheduleService iNotifyScheduleService;

    /**
     * 查询消息提醒计划任务列表
     */
    @ApiOperation("查询消息提醒计划任务列表")
    @SaCheckPermission("notify:schedule:list")
    @GetMapping("/list")
    public TableDataInfo<NotifyScheduleVo> list(NotifyScheduleBo bo, PageQuery pageQuery) {
        return iNotifyScheduleService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出消息提醒计划任务列表
     */
    @ApiOperation("导出消息提醒计划任务列表")
    @SaCheckPermission("notify:schedule:export")
    @Log(title = "消息提醒计划任务", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(NotifyScheduleBo bo, HttpServletResponse response) {
        List<NotifyScheduleVo> list = iNotifyScheduleService.queryList(bo);
        ExcelUtil.exportExcel(list, "消息提醒计划任务", NotifyScheduleVo.class, response);
    }

    /**
     * 获取消息提醒计划任务详细信息
     */
    @ApiOperation("获取消息提醒计划任务详细信息")
    @SaCheckPermission("notify:schedule:query")
    @GetMapping("/{ID}")
    public R<NotifyScheduleVo> getInfo(@ApiParam("主键")
                                     @NotNull(message = "主键不能为空")
                                     @PathVariable("ID") String ID) {
        return R.ok(iNotifyScheduleService.queryById(ID));
    }

    /**
     * 新增消息提醒计划任务
     */
    @ApiOperation("新增消息提醒计划任务")
    @SaCheckPermission("notify:schedule:add")
    @Log(title = "消息提醒计划任务", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody NotifyScheduleBo bo) {
        return toAjax(iNotifyScheduleService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改消息提醒计划任务
     */
    @ApiOperation("修改消息提醒计划任务")
    @SaCheckPermission("notify:schedule:edit")
    @Log(title = "消息提醒计划任务", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody NotifyScheduleBo bo) {
        return toAjax(iNotifyScheduleService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除消息提醒计划任务
     */
    @ApiOperation("删除消息提醒计划任务")
    @SaCheckPermission("notify:schedule:remove")
    @Log(title = "消息提醒计划任务", businessType = BusinessType.DELETE)
    @DeleteMapping("/{IDs}")
    public R<Void> remove(@ApiParam("主键串")
                                       @NotEmpty(message = "主键不能为空")
                                       @PathVariable String[] IDs) {
        return toAjax(iNotifyScheduleService.deleteWithValidByIds(Arrays.asList(IDs), true) ? 1 : 0);
    }
}
