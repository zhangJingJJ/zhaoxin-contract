package com.ruoyi.coordinate.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.util.JsonUtil;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.model.ContractCollaborators;
import com.ruoyi.contract.service.IContractDraftService;
import com.ruoyi.coordinate.domain.bo.ContractCollabInfoBo;
import com.ruoyi.coordinate.domain.bo.ContractCollabInfoSearchBo;
import com.ruoyi.coordinate.domain.bo.ContractCollabNotifyBo;
import com.ruoyi.coordinate.domain.vo.ContractCollabInfoVo;
import com.ruoyi.coordinate.service.IContractCollabInfoService;
import com.ruoyi.notify.util.PushNotifyUtil;
import com.ruoyi.system.service.ISysUserService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.date.DateUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

@Validated
@Api(value = "合同协同消息控制器", tags = {"合同协同消息管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/collabInfo")
public class ContractCollabInfoController extends BaseController {

    private final IContractCollabInfoService iContractCollabInfoService;

    private final PushNotifyUtil pushNotifyUtil;

    private final IContractDraftService contractDraftService;

    private final ISysUserService sysUserService;

    @ApiOperation("合同消息保存")
    @SaCheckPermission("contract:collabInfo:add")
    @Log(title = "合同消息保存", businessType = BusinessType.INSERT)
    @PostMapping
    @RepeatSubmit()
    public R<Void> add(@RequestBody ContractCollabInfoBo bo) {
        boolean flag = iContractCollabInfoService.insertByBo(bo);
        return toAjax(flag ? 1 : 0);
    }

    @ApiOperation("合同消息列表")
    @SaCheckPermission("contract:collabInfo:list")
    @GetMapping
    public TableDataInfo<ContractCollabInfoVo> list(ContractCollabInfoSearchBo bo) {
        List<ContractCollabInfoVo> list = iContractCollabInfoService.listByBo(bo);
        return TableDataInfo.build(list);
    }

    @ApiOperation("完成审查")
    @SaCheckPermission("contract:collabInfo:complete")
    @PostMapping("/complete")
    @RepeatSubmit()
    public R<Void> complete(@RequestBody ContractCollabInfoBo bo) {
        iContractCollabInfoService.completeByBo(bo);
        return toAjax(1);
    }

    @ApiOperation("重新审查")
    @SaCheckPermission("contract:collabInfo:reset")
    @PostMapping("/reset")
    @RepeatSubmit()
    public R<Void> reset(@RequestBody ContractCollabInfoBo bo) {
        iContractCollabInfoService.resetByBo(bo);
        return toAjax(1);
    }

    @ApiOperation("催办")
    @SaCheckPermission("contract:collabInfo:notify")
    @PostMapping("/notify")
    @RepeatSubmit()
    public R<Void> notify(@RequestBody ContractCollabNotifyBo bo) {
        ContractCollabInfoVo vo = iContractCollabInfoService.get(Long.valueOf(bo.getId()));
        ContractDraftVo contractDraftVo = contractDraftService.queryById(vo.getContractId());
        String userName = sysUserService.getNameByLoginName(vo.getCreateBy());

        List<ContractCollaborators> list = JsonUtil.getJsonToList(vo.getCheckers(), ContractCollaborators.class);

        List<String> contractCollaboratorsIds = new ArrayList<>();
        Stream.iterate(0, i -> i + 1).limit(list.size()).forEach(index -> {
            contractCollaboratorsIds.add(list.get(index).getId());
        });
        Map<String, String> map = new HashMap<>();
        map.put("user", userName);
        map.put("date", DateUtil.format(vo.getCreateTime(), "yyyy-MM-dd"));
        map.put("contractName", contractDraftVo.getContractName());
        map.put("infoType", (vo.getType() == null || vo.getType() == 1) ? "提醒" : "求助");
        String ids = StringUtils.join(contractCollaboratorsIds, ",");
        pushNotifyUtil.sendMessage("CONTRACT_COLLAB_INFO", map, ids);

        return toAjax(1);
    }

}
