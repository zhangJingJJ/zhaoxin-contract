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

package com.ruoyi.workflow.business.service;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.contract.domain.bo.ContractArchivesFileBo;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.vo.ContractArchivesFileVo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.service.IContractArchivesFileService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotEmpty;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Validated
@Api(value = "业务ID获取流程信息控制器", tags = {"业务ID获取流程信息"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/workflow/businessIdToWorkflow")
public class BusinessIdToWorkflowController extends BaseController {
	@Autowired
	private FlowAuditService flowAuditService;

    @ApiOperation("auditId查询流程信息")
    @GetMapping("/auditId")
    public Map<String, String> auditId(String auditId) {
        return flowAuditService.getAuditWorkFlowInfo(auditId);
    }
    
    @ApiOperation("changeId查询流程信息")
    @GetMapping("/changeId")
    public Map<String, String> changeId(String changeId) {
        return flowAuditService.getAuditWorkFlowInfo(changeId);
    }
    
}
