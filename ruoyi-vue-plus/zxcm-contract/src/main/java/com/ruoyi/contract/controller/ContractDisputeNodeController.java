package com.ruoyi.contract.controller;

import java.util.Arrays;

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
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.contract.domain.bo.ContractDisputeNodeBo;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.vo.ContractDisputeNodeVo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.service.IContractDisputeNodeService;
import com.ruoyi.contract.service.IContractDraftService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 纠纷节点登记Controller
 *
 * @author xiaolei
 * @date 2022-08-19
 */
@Validated
@Api(value = "纠纷节点登记控制器", tags = {"纠纷节点登记管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/disputeNode")
public class ContractDisputeNodeController extends BaseController {

    private final IContractDisputeNodeService iContractDisputeNodeService;

    private final IContractDraftService iContractDraftService;

    /**
     * 查询纠纷节点登记列表
     */
    @ApiOperation("查询纠纷节点登记列表")
    @SaCheckPermission("contract:disputeNode:list")
    @GetMapping("/list")
    public TableDataInfo<ContractDisputeNodeVo> list(ContractDisputeNodeBo bo, PageQuery pageQuery) {
        return iContractDisputeNodeService.queryPageList(bo, pageQuery);
    }

    /**
     * 获取纠纷节点登记详细信息
     */
    @ApiOperation("获取纠纷节点登记详细信息")
    @SaCheckPermission("contract:disputeNode:get")
    @GetMapping("/{id}")
    public R<ContractDisputeNodeVo> getInfo(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") Long id) {
        return R.ok(iContractDisputeNodeService.queryById(id));
    }

    /**
     * 新增纠纷节点登记
     */
    @ApiOperation("新增纠纷节点登记")
    @SaCheckPermission("contract:disputeNode:add")
    @Log(title = "纠纷节点新增", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ContractDisputeNodeBo bo) {
        return toAjax(iContractDisputeNodeService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改纠纷节点登记
     */
    @ApiOperation("修改纠纷节点登记")
    @SaCheckPermission("contract:disputeNode:edit")
    @Log(title = "纠纷节点修改", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(AddGroup.class) @RequestBody ContractDisputeNodeBo bo) {
        return toAjax(iContractDisputeNodeService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除纠纷节点登记
     */
    @ApiOperation("删除纠纷节点登记")
    @SaCheckPermission("contract:disputeNode:remove")
    @Log(title = "纠纷节点登记", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串") @NotEmpty(message = "主键不能为空") @PathVariable Long[] ids) {
        return toAjax(iContractDisputeNodeService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    /**
     * 登记纠纷
     */
    @ApiOperation("登记纠纷")
    @SaCheckPermission("contract:disputeNode:addContractDispute")
    @Log(title = "纠纷登记", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/addContractDispute")
    public R<Void> addContractDispute(@RequestBody ContractDraftBo bo) {
        return toAjax(iContractDisputeNodeService.updateContractDispute(bo) ? 1 : 0);
    }

    /**
     * 撤销登记
     */
    @ApiOperation("撤销登记")
    @SaCheckPermission("contract:disputeNode:deleteContractDispute")
    @Log(title = "撤销登记", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @DeleteMapping("/deleteContractDispute/{id}")
    public R<Void> deleteContractDispute(@ApiParam("合同主键") @NotEmpty(message = "主键不能为空") @PathVariable String id) {
        return toAjax(iContractDisputeNodeService.deleteContractDispute(id) ? 1 : 0);
    }

    /**
     * 查询纠纷合同列表
     */
    @ApiOperation("查询纠纷合同列表")
    @SaCheckPermission("contract:disputeNode:contractList")
    @GetMapping("/contractList")
    public TableDataInfo<ContractDraftVo> contractList(ContractDraftBo bo, PageQuery pageQuery) {
        return iContractDisputeNodeService.queryForDisputeList(bo, pageQuery);
    }

    /**
     * 获取合同的详情，包括相对方
     */
    @ApiOperation("获取合同的详情，包括相对方")
    @SaCheckPermission("contract:disputeNode:viewContract")
    @GetMapping("/getContract/{id}")
    public R<ContractDraftVo> getContract(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") String id) {
        return R.ok(iContractDisputeNodeService.getContractDraft(id));
    }

}
