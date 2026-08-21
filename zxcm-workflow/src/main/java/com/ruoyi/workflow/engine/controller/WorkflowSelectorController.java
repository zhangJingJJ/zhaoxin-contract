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

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.system.domain.vo.SysUserDeptVo;
import com.ruoyi.system.mapper.SysUserDeptMapper;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.ISysRoleService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.workflow.engine.model.TreeSelectModel;

@RestController
@RequestMapping("/workflow/treeSelect")
public class WorkflowSelectorController {

    @Autowired
    private ISysDeptService deptService;
    @Autowired
    private ISysUserService userService;
    @Autowired
    private ISysRoleService roleService;
    @Autowired
    private SysUserDeptMapper sysUserDeptMapper;
    @Autowired
    public static final String DEPT_PREFIX = "dept";

    @RequestMapping("/userSelect")
    public AjaxResult userSelect() {
        List<TreeSelectModel> resultList = new ArrayList<TreeSelectModel>();

        SysDept sysDept = new SysDept();
        sysDept.setStatus("0");
        List<SysDept> depts = deptService.selectDeptList(sysDept);
        for (SysDept dept : depts) {
            TreeSelectModel model = new TreeSelectModel();
            model.setId(WorkflowSelectorController.DEPT_PREFIX + dept.getDeptId());
            model.setName(dept.getDeptName());
            if (dept.getParentId() == 0) {
                model.setParentId("-1");
            } else {
                model.setParentId(WorkflowSelectorController.DEPT_PREFIX + dept.getParentId());
            }
            model.setType("dept");
            model.setIcon("icon-ym icon-ym-tree-organization3");
            resultList.add(model);
        }

        // 查询用户
        QueryWrapper wrapper = new QueryWrapper();
        wrapper.eq("u.status", "0");
        List<SysUserDeptVo> vos = sysUserDeptMapper.getListJoinUser(wrapper);
        for (SysUserDeptVo user : vos) {
            TreeSelectModel tree = new TreeSelectModel();
            tree.setType("user");
            tree.setParentId(WorkflowSelectorController.DEPT_PREFIX + user.getDeptId());
            tree.setIcon("icon-ym icon-ym-tree-user2");
            tree.setId("" + user.getUsername());
            tree.setName(user.getNickName());
            resultList.add(tree);
        }

        // list转tree
        Map<String, List<TreeSelectModel>> ParentIdMap = resultList.stream().collect(Collectors.groupingBy(TreeSelectModel::getParentId));
        resultList.forEach(tree -> tree.setChildren(ParentIdMap.get(tree.getId())));
        List<TreeSelectModel> result = resultList.stream().filter(v -> v.getParentId().equals("-1")).collect(Collectors.toList());

        return AjaxResult.success(result);
    }

    @RequestMapping("/roleSelect")
    public AjaxResult roleSelect() {
        List<TreeSelectModel> result = new ArrayList<TreeSelectModel>();

        List<SysRole> roles = roleService.selectRoleAll();
        for (SysRole role : roles) {
            TreeSelectModel tree = new TreeSelectModel();
            tree.setType("role");
            tree.setParentId("-1");
            tree.setIcon("icon-ym icon-ym-tree-user2");
            tree.setId("" + role.getRoleKey());
            tree.setName(role.getRoleName());
            result.add(tree);
        }

        return AjaxResult.success(result);
    }
}
