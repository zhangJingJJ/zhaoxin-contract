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
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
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
import com.ruoyi.conf.util.JsonUtil;
import com.ruoyi.contract.domain.bo.ContractDraftFilesBo;
import com.ruoyi.contract.domain.vo.ContractDraftFilesVo;
import com.ruoyi.contract.domain.vo.ContractFileVersionDataVo;
import com.ruoyi.contract.domain.vo.ContractFileVersionVo;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.model.ContractDraftFilesModel;
import com.ruoyi.contract.service.IContractDraftFilesService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 合同文件Controller
 *
 * @author zhaoxinms
 * @date 2022-08-17
 */
@Validated
@Api(value = "合同文件控制器", tags = {"合同文件管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/contractDraftFiles")
public class ContractDraftFilesController extends BaseController {

    private final IContractDraftFilesService iContractDraftFilesService;

    /**
     * 查询合同文件列表
     */
    @ApiOperation("查询合同文件列表")
    @SaCheckPermission("contract:contractDraftFiles:list")
    @GetMapping("/list")
    public TableDataInfo<ContractDraftFilesVo> list(ContractDraftFilesBo bo, PageQuery pageQuery) {
        return iContractDraftFilesService.queryPageList(bo, pageQuery);
    }

    /**
     * 获取合同文件详细信息
     */
    @ApiOperation("获取合同文件详细信息")
    @SaCheckPermission("contract:contractDraftFiles:query")
    @GetMapping("/{id}")
    public R<ContractDraftFilesVo> getInfo(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") String id) {
        return R.ok(iContractDraftFilesService.queryById(id));
    }

    /**
     * 新增合同文件
     */
    @ApiOperation("新增合同文件")
    @SaCheckPermission("contract:contractDraftFiles:add")
    @Log(title = "合同文件", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ContractDraftFilesBo bo) {
        return toAjax(iContractDraftFilesService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改合同文件
     */
    @ApiOperation("修改合同文件")
    @SaCheckPermission("contract:contractDraftFiles:edit")
    @Log(title = "合同文件", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ContractDraftFilesBo bo) {
        return toAjax(iContractDraftFilesService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除合同文件
     */
    @ApiOperation("删除合同文件")
    @SaCheckPermission("contract:contractDraftFiles:remove")
    @Log(title = "合同文件", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串") @NotEmpty(message = "主键不能为空") @PathVariable String[] ids) {
        return toAjax(iContractDraftFilesService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    @ApiOperation("获取合同所有的版本信息")
    @GetMapping("/fileVersions/{contractId}")
    public R<List<ContractFileVersionVo>>
        getFileVersions(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("contractId") String contractId) {

        List<ContractFileVersionVo> vos = new ArrayList<>();
        ContractDraftFilesBo bo = new ContractDraftFilesBo();
        bo.setContractDraftId(contractId);
        List<ContractDraftFilesVo> list = iContractDraftFilesService.queryList(bo);
        List<String> result = new ArrayList<>();
        for (ContractDraftFilesVo vo : list) {
            if (!result.contains(vo.getFileGroupsVersion())) {
                result.add(vo.getFileGroupsVersion());
                ContractFileVersionVo vo1 = new ContractFileVersionVo();
                vo1.setFileGroupsVersion(vo.getFileGroupsVersion());
                vo1.setFileGroupsVersionName(vo.getFileGroupsVersionName());
                vo1.setFileId(vo.getMainFileId());
                vo1.setFileName(vo.getMainFileName());

                vos.add(vo1);
            }
        }
        Collections.sort(vos, Comparator.comparingInt(o -> Integer.parseInt(o.getFileGroupsVersion())));
        Collections.reverse(vos);
        return R.ok(vos);
    }

    @ApiOperation("获取所有历史版本的主合同下载")
    @GetMapping("/history/{contractId}")
    public R<List<ContractFileVersionDataVo>>
        history(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("contractId") String contractId) {
        ContractDraftFilesBo bo = new ContractDraftFilesBo();
        bo.setContractDraftId(contractId);
        bo.setFileType(ContractDraftFilesBo.FILE_TYPE_CONTRACT);
        List<ContractDraftFilesVo> list = iContractDraftFilesService.queryList(bo);

        List<ContractFileVersionDataVo> result = new ArrayList<>();
        for (ContractDraftFilesVo vo : list) {
            List<ContractDraftFilesModel> uploadFiles =
                JsonUtil.getJsonToList(vo.getFileGroupsJson(), ContractDraftFilesModel.class);
            ContractFileVersionDataVo dataVo = new ContractFileVersionDataVo();
            dataVo.setFileGroupsVersion(vo.getFileGroupsVersion());
            dataVo.setFileGroupsVersionName(vo.getFileGroupsVersionName());
            dataVo.setCreateTime(new Date());
            dataVo.setFileType(vo.getFileType());

            uploadFiles.stream().forEach(fileDetailed -> {
                if (ContractEnums.FileTypeEnums.mainFile.getIndex().equals(fileDetailed.getType())) {
                    dataVo.setFileId(fileDetailed.getUid());
                    dataVo.setFileName(fileDetailed.getName());
                }
            });
            result.add(dataVo);
        }
        Collections.sort(result,
            (o1, o2) -> Integer.parseInt(o1.getFileGroupsVersion()) - Integer.valueOf(o1.getFileGroupsVersion()));
        return R.ok(result);
    }
}
