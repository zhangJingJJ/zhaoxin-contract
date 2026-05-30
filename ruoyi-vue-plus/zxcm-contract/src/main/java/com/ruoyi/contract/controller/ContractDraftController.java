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

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.bo.ContractDraftFilesBo;
import com.ruoyi.contract.domain.bo.ContractStatusBo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.service.IContractDraftService;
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
 * 合同草拟Controller
 *
 * @author zhaoxinms
 * @date 2022-08-17
 */
@Validated
@Api(value = "合同草拟控制器", tags = {"合同草拟管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/contractDraft")
public class ContractDraftController extends BaseController {

    private final IContractDraftService iContractDraftService;
    private final ITemplateContractService iTemplateContractService;
    private final ContractDraftMapper contractDraftMapper;

    @ApiOperation("查询我的合同列表")
    @GetMapping("/myContractList")
    public TableDataInfo<ContractDraftVo> myContractList(ContractDraftBo bo, PageQuery pageQuery) {
        QueryWrapper<ContractDraft> lqw = Wrappers.query();
        List<String> status = new ArrayList<String>();
        status.add(ContractEnums.ContractStatusEnums.fulfil.getIndex());
        status.add(ContractEnums.ContractStatusEnums.suspend.getIndex());
        status.add(ContractEnums.ContractStatusEnums.done.getIndex());
        lqw.in("a.contract_status", status);
        lqw.like(StringUtils.isNotBlank(bo.getContractName()), "a.contract_name", bo.getContractName());
        lqw.eq(StringUtils.isNotBlank(bo.getContractCode()), "a.contract_code", bo.getContractCode());
        lqw.like(StringUtils.isNotBlank(bo.getPartnerNames()), "a.partner_names", bo.getPartnerNames());

        lqw.eq("a.del_flag", "0");
        lqw.orderByDesc("a.create_time");
        lqw.orderByAsc("a.id");
        Page<ContractDraftVo> result = contractDraftMapper.pageContractWidthTask(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }
    
    
    /**
     * 我可以关联的合同列表
     */
    @ApiOperation("我可以关联的合同列表")
    @GetMapping("/relatedContractList")
    public TableDataInfo<ContractDraftVo> relatedContractList(ContractDraftBo bo, PageQuery pageQuery) {
        QueryWrapper<ContractDraft> lqw = Wrappers.query();
        List<String> status = new ArrayList<String>();
        status.add(ContractEnums.ContractStatusEnums.fulfil.getIndex());
        status.add(ContractEnums.ContractStatusEnums.suspend.getIndex());
        status.add(ContractEnums.ContractStatusEnums.done.getIndex());
        lqw.in("a.contract_status", status);
        lqw.like(StringUtils.isNotBlank(bo.getContractName()), "a.contract_name", bo.getContractName());
        lqw.eq(StringUtils.isNotBlank(bo.getContractCode()), "a.contract_code", bo.getContractCode());
        lqw.like(StringUtils.isNotBlank(bo.getPartnerNames()), "a.partner_names", bo.getPartnerNames());
        lqw.eq("a.del_flag", "0");
        lqw.orderByDesc("a.create_time");
        lqw.orderByAsc("a.id");
        
        
        Page<ContractDraftVo> result = contractDraftMapper.selectRelatedList(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }


    /**
     * 查询合同草稿列表
     */
    @ApiOperation("查询合同草稿列表")
    @SaCheckPermission("contract:contractDraft:list")
    @GetMapping("/templateList")
    public TableDataInfo<TemplateContractVo> templateList(TemplateContractBo bo, PageQuery pageQuery) {
        bo.setStatus(TemplateEnums.TemplateContractStatusEnums.publish.getIndex());
        return iTemplateContractService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询已草拟列表
     */
    @ApiOperation("查询草拟列表")
    @SaCheckPermission("contract:contractDraft:list")
    @GetMapping("/list")
    public TableDataInfo<ContractDraftVo> list(ContractDraftBo bo, PageQuery pageQuery) {
        return iContractDraftService.queryPageList(bo, pageQuery);
    }

    /**
     * 获取合同草拟详细信息
     */
    @ApiOperation("获取合同草拟详细信息")
    @SaCheckPermission("contract:contractDraft:query")
    @GetMapping("/getContractByCode")
    public R<ContractDraftVo> getInfoByCode(@RequestParam("contractCode") String contractCode) {
        return R.ok(iContractDraftService.queryByCode(contractCode));
    }

    /**
     * 获取合同草拟详细信息
     */
    @ApiOperation("获取合同草拟详细信息")
    @SaCheckPermission("contract:contractDraft:query")
    @GetMapping("/{id}")
    public R<ContractDraftVo> getInfo(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") String id) {
        return R.ok(iContractDraftService.queryById(id));
    }

    /**
     * 新增合同草拟
     * 
     * @throws IOException
     */
    @ApiOperation("新增合同草拟")
    @SaCheckPermission("contract:contractDraft:add")
    @Log(title = "合同草拟", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<ContractDraft> add(@Validated(AddGroup.class) @RequestBody ContractDraftBo bo) throws IOException {
        return R.ok(iContractDraftService.insertByBo(bo));
    }

    @ApiOperation("上传合同新版本")
    @SaCheckPermission("contract:contractDraft:add")
    @Log(title = "上传新版本", businessType = BusinessType.INSERT)
    @PostMapping("/newVersion")
    @RepeatSubmit()
    @Transactional
    public R<ContractDraftFilesBo> addNewVersion(@RequestBody ContractDraftFilesBo bo) {
        return R.ok(iContractDraftService.addNewVersion(bo));
    }

    /**
     * 修改合同草拟
     */
    @ApiOperation("修改合同草拟")
    @SaCheckPermission("contract:contractDraft:edit")
    @Log(title = "合同草拟", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ContractDraftBo bo) {
        return toAjax(iContractDraftService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除合同草拟
     */
    @ApiOperation("删除草拟的合同")
    @SaCheckPermission("contract:contractDraft:remove")
    @Log(title = "合同草拟", businessType = BusinessType.DELETE)
    @DeleteMapping("/{id}")
    public R<Void> remove(@ApiParam("主键串") @NotEmpty(message = "主键不能为空") @PathVariable String id) {
        iContractDraftService.deleteContract(id);
        return R.ok();
    }
}
