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

package com.ruoyi.workflow.engine.controller;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.base.ActionResult;
import com.ruoyi.base.vo.ListVO;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.JsonUtil;
import com.ruoyi.workflow.engine.designer.DesignerAdapterUtil;
import com.ruoyi.workflow.engine.designer.entity.FlowDesignerModel;
import com.ruoyi.workflow.engine.entity.FlowDesignerEntity;
import com.ruoyi.workflow.engine.model.flowDesigner.PaginationFlowDesigner;
import com.ruoyi.workflow.engine.service.FlowDesignerService;
import com.ruoyi.workflow.engine.service.IProcessDefinitionService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

@RestController
@RequestMapping("/workflow/designer")
@Api
public class WorkflowDesignerController {

    @Autowired
    private IProcessDefinitionService processDefinitionService;
    @Autowired
    private FlowDesignerService flowDesignerService;

    // 部署流程
    @GetMapping("/deploy/{id}")
    public AjaxResult add(@PathVariable(name = "id") String id) {
        FlowDesignerEntity flowDesignerEntity = flowDesignerService.getById(id);
        String xml = DesignerAdapterUtil.JSONToBPMN(flowDesignerEntity.getJson());
        FlowDesignerModel model = JsonUtil.getJsonToBean(flowDesignerEntity.getJson(), FlowDesignerModel.class);
        processDefinitionService.deployXMLProcessDefinition(LoginHelper.getTenantId(), model.getBasicSetting().getFlowName(), xml);
        return AjaxResult.success("流程部署成功");
    }

    /**
     * 获取流程设计列表
     *
     * @return
     */
    @ApiOperation("获取流程设计列表")
    @GetMapping
    public ActionResult list(PaginationFlowDesigner pagination) {
        List<FlowDesignerEntity> list = flowDesignerService.getList(pagination);
        ListVO vo = new ListVO();
        vo.setList(list);
        return ActionResult.success(vo);
    }

    /**
     * 获取流程设计信息
     *
     * @param id
     *            主键值
     * @return
     */
    @ApiOperation("获取流程设计信息")
    @GetMapping("/{id}")
    public ActionResult info(@PathVariable("id") String id) throws ServiceException {
        FlowDesignerEntity flowDesignerEntity = flowDesignerService.getInfo(id);
        FlowDesignerModel model = JsonUtil.getJsonToBean(flowDesignerEntity.getJson(), FlowDesignerModel.class);
        model.getBasicSetting().setId(flowDesignerEntity.getId());
        flowDesignerEntity.setJson(JsonUtil.getObjectToString(model));
        return ActionResult.success(flowDesignerEntity);
    }

    /**
     * 新建流程设计
     *
     * @return
     */
    @ApiOperation("新建流程设计")
    @PostMapping
    @Transactional
    public ActionResult create(@RequestBody String json) {

        FlowDesignerModel model = JsonUtil.getJsonToBean(json, FlowDesignerModel.class);
        String flowCode = model.getBasicSetting().getFlowCode();
        if (flowDesignerService.isExistByEnCode(flowCode, null)) {
            throw new ServiceException("流程编码已经存在，创建失败");
        }
        FlowDesignerEntity designer = new FlowDesignerEntity();
        designer.setJson(json);
        designer.setFullName(model.getBasicSetting().getFlowName());
        designer.setEnCode(model.getBasicSetting().getFlowCode());
        designer.setSortCode(model.getBasicSetting().getSortCode());
        designer.setCategory(model.getBasicSetting().getFlowGroup());
        designer.setEnabledMark(model.getBasicSetting().getFlowEnabledMark());
        //designer.setType(model.getBasicSetting().getFlowGroup());
        designer.setIcon(model.getBasicSetting().getFlowIcon());
        designer.setIconBackground(model.getBasicSetting().getFlowIconBackground());
        designer.setCreatorTime(new Date());
        designer.setCreatorUserId(""+LoginHelper.getUserId());
        
        flowDesignerService.create(designer);
        
        //新建流程默认会执行部署操作
        String xml = DesignerAdapterUtil.JSONToBPMN(designer.getJson());
        processDefinitionService.deployXMLProcessDefinition(LoginHelper.getTenantId(), model.getBasicSetting().getFlowName(), xml);
        
        return ActionResult.success("新建成功");
    }

    /**
     * 更新流程设计
     *
     * @param id
     *            主键值
     * @return
     */
    @ApiOperation("更新流程设计")
    @PutMapping("/{id}")
    @Transactional
    public ActionResult update(@PathVariable("id") String id, @RequestBody String json) {
        FlowDesignerModel model = JsonUtil.getJsonToBean(json, FlowDesignerModel.class);
        FlowDesignerEntity flowDesignerEntity = flowDesignerService.getById(id);
        if (flowDesignerEntity == null) {
            return ActionResult.success("更新失败，数据不存在");
        }
        model.getBasicSetting().setId(id);
        String designerJson = JsonUtil.getObjectToString(model);
        flowDesignerEntity.setJson(designerJson);
        flowDesignerEntity.setIcon(model.getBasicSetting().getFlowIcon());
        flowDesignerEntity.setIconBackground(model.getBasicSetting().getFlowIconBackground());
        flowDesignerEntity.setFullName(model.getBasicSetting().getFlowName());
        flowDesignerEntity.setSortCode(model.getBasicSetting().getSortCode());
        flowDesignerEntity.setEnabledMark(model.getBasicSetting().getFlowEnabledMark());
        //flowDesignerEntity.setCategory(model.getBasicSetting().getFlowGroup()); 分类不允许修改
        boolean flag = flowDesignerService.update(id, flowDesignerEntity);
        if (flag == false) {
            return ActionResult.success("更新失败，数据不存在");
        }

        String xml = DesignerAdapterUtil.JSONToBPMN(flowDesignerEntity.getJson());
        processDefinitionService.deployXMLProcessDefinition(LoginHelper.getTenantId(), model.getBasicSetting().getFlowName(), xml);

        return ActionResult.success("更新并部署成功");
    }
    
    @ApiOperation("根据code获取流程设计信息")
    @GetMapping("/getWorkflowName/{code}")
    public ActionResult getWorkflowName(@PathVariable("code") String code) throws ServiceException {
        FlowDesignerEntity flowDesignerEntity = flowDesignerService.getInfoByEnCode(code);
        FlowDesignerModel model = JsonUtil.getJsonToBean(flowDesignerEntity.getJson(), FlowDesignerModel.class);
        model.getBasicSetting().setId(flowDesignerEntity.getId());
        flowDesignerEntity.setJson(JsonUtil.getObjectToString(model));
        return ActionResult.success(flowDesignerEntity);
    }
}
