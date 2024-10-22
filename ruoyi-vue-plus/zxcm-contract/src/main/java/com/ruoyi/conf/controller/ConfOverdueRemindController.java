package com.ruoyi.conf.controller;

import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;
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
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.conf.domain.bo.ConfOverdueRemindBo;
import com.ruoyi.conf.domain.vo.ConfOverdueRemindVo;
import com.ruoyi.conf.service.IConfOverdueRemindService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 超期提醒Controller
 *
 * @author xiaolei
 * @date 2022-07-24
 */
@Validated
@Api(value = "超期提醒控制器", tags = {"超期提醒管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/conf/overdueRemind")
public class ConfOverdueRemindController extends BaseController {

    private final IConfOverdueRemindService iConfOverdueRemindService;

    /**
     * 获取超期提醒详细信息
     */
    @ApiOperation("获取超期提醒详细信息")
    @GetMapping("/{taskType}")
    public R<ConfOverdueRemindVo>
        getInfo(@ApiParam("任务类型") @NotNull(message = "任务类型不能为空") @PathVariable("taskType") Long taskType) {
        return R.ok(iConfOverdueRemindService.queryByTaskType(taskType));
    }

    /**
     * 新增超期提醒
     */
    @ApiOperation("新增超期提醒")
    @SaCheckPermission("conf:overdueRemind:add")
    @Log(title = "超期提醒", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ConfOverdueRemindBo bo) {
        return toAjax(iConfOverdueRemindService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改超期提醒
     */
    @ApiOperation("修改超期提醒")
    @SaCheckPermission("conf:overdueRemind:edit")
    @Log(title = "超期提醒", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ConfOverdueRemindBo bo) {
        return toAjax(iConfOverdueRemindService.updateByBo(bo) ? 1 : 0);
    }

}
