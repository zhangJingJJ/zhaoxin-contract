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

import java.sql.Timestamp;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.conf.domain.vo.ConfArchivesVo;
import com.ruoyi.conf.service.IConfArchivesService;
import com.ruoyi.contract.domain.bo.ContractBorrowBo;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.vo.ContractAuditFormVo;
import com.ruoyi.contract.domain.vo.ContractBorrowDetail;
import com.ruoyi.contract.domain.vo.ContractBorrowExportVo;
import com.ruoyi.contract.domain.vo.ContractBorrowVo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.service.IContractAuditFormService;
import com.ruoyi.contract.service.IContractBorrowService;
import com.ruoyi.contract.service.IContractDraftService;
import com.ruoyi.event.ContractEvent;
import com.ruoyi.event.ContractEventEnum;
import com.ruoyi.system.domain.vo.SysUserDeptVo;
import com.ruoyi.system.mapper.SysUserDeptMapper;
import com.ruoyi.system.service.ISysDictDataService;
import com.ruoyi.system.service.ISysUserService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.bean.BeanUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 合同借阅记录Controller
 *
 * @author zhaoxinms
 * @date 2022-08-21
 */
@Validated
@Api(value = "合同借阅记录控制器", tags = {"合同借阅记录管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/borrow")
public class ContractBorrowController extends BaseController {

    private final IContractBorrowService iContractBorrowService;

    private final IContractDraftService iContractDraftService;
    @Autowired
    private ISysUserService iSysUserService;
    @Autowired
    private ISysDictDataService iSysDictDataService;
    @Autowired
    private IConfArchivesService iConfArchivesService;
    @Autowired
    private IContractAuditFormService iContractAuditFormService;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    @Autowired
    private SysUserDeptMapper sysUserDeptMapper;

    /**
     * 查询合同借阅记录列表
     */
    @ApiOperation("查询合同借阅记录列表")
    @SaCheckPermission("system:borrow:list")
    @GetMapping("/list")
    public TableDataInfo<ContractBorrowVo> list(ContractBorrowBo bo, PageQuery pageQuery) {
        return iContractBorrowService.queryPageList(bo, pageQuery);
    }

    /**
     * 获取合同借阅记录详细信息
     */
    @ApiOperation("获取合同借阅记录详细信息")
    @SaCheckPermission("contract:borrow:get")
    @GetMapping("/{id}")
    public R<ContractBorrowVo> getInfo(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") Long id) {
        ContractBorrowVo vo = iContractBorrowService.queryById(id);
        ContractDraftVo draftVo = iContractDraftService.queryById(vo.getContractDraftId());

        vo.setContractName(draftVo.getContractName());
        vo.setContractCode(draftVo.getContractCode());
        vo.setProjectName(draftVo.getProjectName());

        ContractBorrowDetail detail = BeanUtil.toBean(vo, ContractBorrowDetail.class);
        SysUser sysUser = iSysUserService.selectUserById(vo.getBorrowUserId());
        // 查询用户的部门信息
        QueryWrapper search2 = new QueryWrapper<>();
        search2.eq("u.user_id", sysUser.getUserId());
        List<SysUserDeptVo> depts = sysUserDeptMapper.getListJoinUser(search2);

        String deptNames = depts.stream().map(SysUserDeptVo::getDeptName).collect(Collectors.joining(","));
        detail.setBorrowerDepartName(deptNames);
        detail.setBorrowerPhone(sysUser.getPhonenumber());
        String secretLabel = iSysDictDataService.selectDictLabel("SECRET_LEVEL", sysUser.getSecretLevel());
        detail.setBorrowerSecretLevel(secretLabel);

        if (StringUtils.isNotBlank(draftVo.getContractArchivesId())) {
            ConfArchivesVo confArchives = iConfArchivesService.queryById(draftVo.getContractArchivesId());
            detail.setContractArchivesName(confArchives.getArchivesName());
            detail.setContractCode(draftVo.getContractCode());
            String secretLabel1 =
                iSysDictDataService.selectDictLabel("SECRET_LEVEL", confArchives.getArchivesClassified());
            detail.setArchivesSecretLevel(secretLabel1);
            detail.setArchivesTime(new Timestamp(draftVo.getContractArchivesTime().getTime()));
        }

        if (StringUtils.isEmpty(vo.getContractDraftId())) {
            throw new ServiceException("当前合同数据不完整，请求失败");
        }
        ContractDraftVo draft = iContractDraftService.queryById(vo.getContractDraftId());
        ContractAuditFormVo form = iContractAuditFormService.queryById(draft.getAuditId());
        if (form != null) {
            detail.setPartnersNames(form.getPartnerNames());
            detail.setSubjectNames(form.getSubjectNames());
        }
        return R.ok(detail);
    }

    /**
     * 新增合同借阅记录
     */
    @ApiOperation("新增合同借阅记录")
    @SaCheckPermission("contract:borrow:add")
    @Log(title = "合同借阅记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ContractBorrowBo bo) {

        // 发起借阅
        ContractEvent event1 = new ContractEvent(this, bo.getContractDraftId().toString(), ContractEventEnum.borrow);
        applicationEventPublisher.publishEvent(event1);

        return toAjax(iContractBorrowService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改合同借阅记录
     */
    @ApiOperation("修改合同借阅记录")
    @SaCheckPermission("contract:borrow:edit")
    @Log(title = "合同借阅记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ContractBorrowBo bo) {
        return toAjax(iContractBorrowService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除合同借阅记录
     */
    @ApiOperation("删除合同借阅记录")
    @SaCheckPermission("contract:borrow:remove")
    @Log(title = "合同借阅记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串") @NotEmpty(message = "主键不能为空") @PathVariable Long[] ids) {
        return toAjax(iContractBorrowService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    @ApiOperation("可借阅合同列表")
    @SaCheckPermission("contract:borrow:contractList")
    @GetMapping("/contractList")
    public TableDataInfo<ContractDraftVo> contractList(ContractDraftBo bo, PageQuery pageQuery) {
        TableDataInfo<ContractDraftVo> info = iContractBorrowService.pageContractWidthArchives(bo, pageQuery);
        iContractBorrowService.handleBorrowed(info);
        return info;
    }

    @ApiOperation("我的借阅列表-在借")
    @SaCheckPermission("contract:borrow:myBorrowList")
    @GetMapping("/myBorrowList")
    public TableDataInfo<ContractBorrowVo> myBorrowList(ContractBorrowBo bo, PageQuery pageQuery) {
        // 个人借阅列表- 正在借阅
        bo.setBorrowUserId(LoginHelper.getUserId());
        bo.setStatus("1");
        return iContractBorrowService.pageBorrow(bo, pageQuery);
    }

    @ApiOperation("我的借阅记录-历史")
    @SaCheckPermission("contract:borrow:myHisBorrowList")
    @GetMapping("/myHisBorrowList")
    public TableDataInfo<ContractBorrowVo> myHisBorrowList(ContractBorrowBo bo, PageQuery pageQuery) {
        // 个人借阅列表- 记录
        bo.setBorrowUserId(LoginHelper.getUserId());
        return iContractBorrowService.pageBorrow(bo, pageQuery);
    }

    @ApiOperation("归还")
    @SaCheckPermission("contract:borrow:preBack")
    @Log(title = "归还合同", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @GetMapping("/preBack/{id}")
    public R<Void> preBack(@ApiParam("主键串") @NotEmpty(message = "主键不能为空") @PathVariable String id) {
        return toAjax(iContractBorrowService.preBack(Long.valueOf(id)) ? 1 : 0);
    }

    
    @ApiOperation("批量收回合同")
    @SaCheckPermission("contract:borrow:preBack")
    @Log(title = "批量收回合同", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @GetMapping("/batchBack/{ids}")
    public R<Void> batchBack(@ApiParam("主键串") @NotEmpty(message = "主键不能为空") @PathVariable Long[] ids) {
        return toAjax(iContractBorrowService.batchBack(ids) ? 1 : 0);
    }
    
    @ApiOperation("所有借阅记录-历史")
    @SaCheckPermission("contract:borrow:allHisBorrowList")
    @GetMapping("/allHisBorrowList")
    public TableDataInfo<ContractBorrowVo> allHisBorrowList(ContractBorrowBo bo, PageQuery pageQuery) {
        return iContractBorrowService.pageBorrow(bo, pageQuery);
    }
    
    @ApiOperation("导出借阅记录")
    @SaCheckPermission("contract:borrow:export")
    @Log(title = "导出借阅记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ContractBorrowBo bo, HttpServletResponse response) {
        List<ContractBorrowVo> list = iContractBorrowService.queryExportList(bo);
        List<ContractBorrowExportVo> listVo = BeanUtil.copyToList(list, ContractBorrowExportVo.class);
        ExcelUtil.exportExcel(listVo, "借阅记录", ContractBorrowExportVo.class, response);
    }

    @ApiOperation("所有借阅列表-在借")
    @SaCheckPermission("contract:borrow:allBorrowList")
    @GetMapping("/allBorrowList")
    public TableDataInfo<ContractBorrowVo> allBorrowList(ContractBorrowBo bo, PageQuery pageQuery) {
        bo.setStatus("1");
        return iContractBorrowService.pageBorrow(bo, pageQuery);
    }

    @ApiOperation("所有申请列表-申请中")
    @SaCheckPermission("contract:borrow:allApplyList")
    @GetMapping("/allApplyList")
    public TableDataInfo<ContractBorrowVo> allApplyList(ContractBorrowBo bo, PageQuery pageQuery) {
        bo.setStatus("0");
        return iContractBorrowService.pageBorrow(bo, pageQuery);
    }

    @ApiOperation("审批申请")
    @SaCheckPermission("contract:borrow:check")
    @Log(title = "审批申请", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/check")
    public R<Void> check(@RequestBody ContractBorrowBo bo) {
        return toAjax(iContractBorrowService.check(bo) ? 1 : 0);
    }
}
