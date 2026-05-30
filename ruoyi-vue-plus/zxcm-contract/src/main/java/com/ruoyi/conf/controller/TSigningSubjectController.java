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

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.alibaba.excel.util.StringUtils;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.excel.ExcelResult;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.conf.domain.bo.TSigningSubjectBo;
import com.ruoyi.conf.domain.vo.TContractCounterpartImportVo;
import com.ruoyi.conf.domain.vo.TSigningSubjectImportVo;
import com.ruoyi.conf.domain.vo.TSigningSubjectVo;
import com.ruoyi.conf.service.ITSigningSubjectService;
import com.ruoyi.contract.listener.CounterPartImportListener;
import com.ruoyi.contract.listener.SigningSubjectImportListener;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.stp.StpUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 签约主体Controller
 *
 * @author zhaoxinms
 * @date 2022-07-12
 */
@Validated
@Api(value = "签约主体控制器", tags = {"签约主体管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/conf/signingSubject")
public class TSigningSubjectController extends BaseController {

    private final ITSigningSubjectService iTSigningSubjectService;

    /**
     * 查询签约主体列表
     */
    @ApiOperation("查询签约主体列表")
    @GetMapping("/list")
    public TableDataInfo<TSigningSubjectVo> list(TSigningSubjectBo bo, PageQuery pageQuery) {
        return iTSigningSubjectService.queryPageList(bo, pageQuery);
    }
    
    /**
     * 签约主体检索接口，只检索我相关的主体
     * 这个是公开接口，所以有一些数据安全的考虑
     */
    @ApiOperation("签约主体检索接口，只检索我相关的主体")
    @GetMapping("/searchSubject")
    public TableDataInfo<TSigningSubjectVo> searchSubject(TSigningSubjectBo bo, PageQuery pageQuery) {
        
        TableDataInfo<TSigningSubjectVo> result = iTSigningSubjectService.queryPageList(bo, pageQuery);
        //判断权限，有
        if(StpUtil.hasPermission("contract:subjectAll:search")) {
            return result;
        } else {
            if(StringUtils.isEmpty(bo.getSigningSubjectName()) 
                || bo.getSigningSubjectName().length()<4) {
                throw new ServiceException("请最少输入4个字进行搜索");
            }
            if(result.getRows().size() > 1) {
                throw new ServiceException("请输入完整的公司名称进行检索");
            } else
            if(result.getRows().size() == 0) {
                throw new ServiceException("未查询到匹配的公司信息");
            } else {
                return result;
            }
        }
    }

    /**
     * 导出签约主体列表
     */
    // @ApiOperation("导出签约主体列表")
    // @SaCheckPermission("conf:signingSubject:export")
    // @Log(title = "签约主体", businessType = BusinessType.EXPORT)
    // @PostMapping("/export")
    // public void export(TSigningSubjectBo bo, HttpServletResponse response) {
    // List<TSigningSubjectVo> list = iTSigningSubjectService.queryList(bo);
    // ExcelUtil.exportExcel(list, "签约主体", TSigningSubjectVo.class, response);
    // }

    /**
     * 获取签约主体详细信息
     */
    @ApiOperation("获取签约主体详细信息")
    @SaCheckPermission("conf:signingSubject:query")
    @GetMapping("/{id}")
    public R<TSigningSubjectVo> getInfo(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") String id) {
        return R.ok(iTSigningSubjectService.queryById(id));
    }

    /**
     * 新增签约主体
     */
    @ApiOperation("新增签约主体")
    @SaCheckPermission("conf:signingSubject:add")
    @Log(title = "签约主体", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TSigningSubjectBo bo) {
        return toAjax(iTSigningSubjectService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改签约主体
     */
    @ApiOperation("修改签约主体")
    @SaCheckPermission("conf:signingSubject:edit")
    @Log(title = "签约主体", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TSigningSubjectBo bo) {
        return toAjax(iTSigningSubjectService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除签约主体
     */
    @ApiOperation("删除签约主体")
    @SaCheckPermission("conf:signingSubject:remove")
    @Log(title = "签约主体", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串") @NotEmpty(message = "主键不能为空") @PathVariable String[] ids) {
        return toAjax(iTSigningSubjectService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    /**
     * 状态修改
     */
    @ApiOperation("状态修改")
    @SaCheckPermission("conf:signingSubject:edit")
    @Log(title = "签约主体", businessType = BusinessType.UPDATE)
    @PutMapping("/changeStatus")
    public R<Void> changeStatus(@RequestBody TSigningSubjectBo bo) {
        return toAjax(iTSigningSubjectService.updateStatus(bo));
    }

    /**
     * 查询签约主体列表（用于查询签约主体的下拉控件）
     */
    @ApiOperation("查询签约主体列表")
    @GetMapping("/showList/select")
    public R<List<TSigningSubjectVo>> showList(TSigningSubjectBo bo) {
        return R.ok(iTSigningSubjectService.queryList(bo));
    }
    
    @ApiOperation("导入主体信息")
    @ApiImplicitParams({@ApiImplicitParam(name = "file", value = "导入文件", dataType = "java.io.File", required = true),})
    @Log(title = "导入主体信息", businessType = BusinessType.IMPORT)
    @SaCheckPermission("conf:signingSubject:edit")
    @PostMapping("/importData")
    public R<Void> importData(@RequestPart("file") MultipartFile file, boolean updateSupport) throws Exception {
        ExcelResult<TSigningSubjectImportVo> result = ExcelUtil.importExcel(file.getInputStream(),
            TSigningSubjectImportVo.class, new SigningSubjectImportListener(updateSupport));
        return R.ok(result.getAnalysis());
    }

    @ApiOperation("下载导入模板")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "签约主体数据", TSigningSubjectImportVo.class, response);
    }
}
