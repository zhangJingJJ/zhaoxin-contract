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

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.validation.constraints.NotEmpty;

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
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.contract.domain.bo.ContractArchivesFileBo;
import com.ruoyi.contract.domain.bo.ContractBatchArchiveBo;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.vo.ContractArchivesFileVo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.service.IContractArchivesFileService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 合同归档文档Controller
 *
 * @author zhaoxinms
 * @date 2022-08-26
 */
@Validated
@Api(value = "合同归档文档控制器", tags = {"合同归档文档管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/archivesFile")
public class ContractArchivesFileController extends BaseController {

    private final IContractArchivesFileService iContractArchivesFileService;

    /**
     * 查询合同列表-带有档案信息及正文归档信息
     */
    @ApiOperation("查询合同列表-带有档案信息及正文归档信息")
    @SaCheckPermission("contract:archivesFile:pageContract")
    @GetMapping("/pageContract")
    public TableDataInfo<ContractDraftVo> page(ContractDraftBo bo, PageQuery pageQuery) {
        TableDataInfo<ContractDraftVo> dataInfo = iContractArchivesFileService.pageContractJoinArchives(bo, pageQuery);
        List<ContractDraftVo> records = dataInfo.getRows();
        List<String> draftIds = null;
        if (records != null) {
            draftIds = records.stream().map(ContractDraftVo::getId).collect(Collectors.toList());
            if (draftIds != null && draftIds.size() > 0) {
                Map<String, Integer> map = iContractArchivesFileService.getArchiveStatusByIds(draftIds);
                for (ContractDraftVo vo : records) {
                    vo.setMainFileToArchive(map.get(vo.getId() + "_main").toString());
                    vo.setNoArchive(map.get(vo.getId() + "_noArchive").toString());
                }
            }
        }
        return dataInfo;
    }

    @ApiOperation("查询合同文件或者履行凭据")
    @SaCheckPermission("contract:archivesFile:listArchiveInfos")
    @GetMapping("/listArchiveInfos")
    public TableDataInfo<ContractArchivesFileVo> listArchiveInfos(ContractArchivesFileBo bo) {
        return TableDataInfo
            .build(iContractArchivesFileService.listArchiveInfos(bo.getContractDraftId(), bo.getContractFileType()));
    }

    @ApiOperation("选择档案归档")
    @SaCheckPermission("contract:archivesFile:updateArchive")
    @Log(title = "合同归档文档", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/updateArchive")
    public R<Void> updateArchive(@RequestBody ContractDraftBo bo) {
        return toAjax(iContractArchivesFileService.updateArchive(bo) ? 1 : 0);
    }

    @ApiOperation("归档合同的文件或者履约文件")
    @SaCheckPermission("contract:archivesFile:updateArchiveFile")
    @Log(title = "归档合同的文件或者履约文件", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/updateArchiveFile")
    public R<Void> updateArchiveFile(@RequestBody ContractArchivesFileBo bo) {
        return toAjax(iContractArchivesFileService.updateArchiveFile(bo) ? 1 : 0);
    }
    
    @ApiOperation("查询复核归档条件的合同")
    @SaCheckPermission("contract:archivesFile:updateArchiveFile")
    @RepeatSubmit()
    @GetMapping("/batchArchiveStep1")
    public R<Object> batchArchiveStep1(ContractBatchArchiveBo bo) {
        return R.ok(iContractArchivesFileService.batchArchiveStep1(bo));
    }
    
    @ApiOperation("实现批量归档")
    @SaCheckPermission("contract:archivesFile:updateArchiveFile")
    @RepeatSubmit()
    @GetMapping("/batchArchiveStep2")
    public R<Object> batchArchiveStep2(ContractBatchArchiveBo bo) {
        return R.ok(iContractArchivesFileService.batchArchiveStep2(bo));
    }

    /**
     * 删除合同归档文档
     */
    @ApiOperation("删除合同归档文档")
    @SaCheckPermission("contract:archivesFile:remove")
    @Log(title = "合同归档文档", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串") @NotEmpty(message = "主键不能为空") @PathVariable Long[] ids) {
        return toAjax(iContractArchivesFileService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    /**
     * 新增合同归档文档
     */
    @ApiOperation("新增合同归档文档")
    @SaCheckPermission("contract:archivesFile:add")
    @Log(title = "合同归档文档", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ContractArchivesFileBo bo) {
        return toAjax(iContractArchivesFileService.insertByBo(bo) ? 1 : 0);
    }

    @ApiOperation("隐藏档案库")
    @GetMapping("/hide")
    public R<Void> hide() {
        this.iContractArchivesFileService.hideContract();
        return R.ok();
    }

    @ApiOperation("显示档案库")
    @GetMapping("/show")
    public R<Void> show() {
        this.iContractArchivesFileService.showContract();
        return R.ok();
    }
}
