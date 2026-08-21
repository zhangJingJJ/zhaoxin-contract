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

package com.ruoyi.system.service.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.ArrayUtils;
import org.springframework.stereotype.Service;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.TreeBuildUtils;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.common.utils.treeutil.ListToTreeUtil;
import com.ruoyi.system.domain.SysUserDept;
import com.ruoyi.system.mapper.SysDeptMapper;
import com.ruoyi.system.mapper.SysRoleMapper;
import com.ruoyi.system.mapper.SysUserDeptMapper;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.util.JsonUtil;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.lang.tree.Tree;
import cn.hutool.core.util.ObjectUtil;
import lombok.RequiredArgsConstructor;

/**
 * 部门管理 服务实现
 *
 * @author Lion Li
 */
@RequiredArgsConstructor
@Service
public class SysDeptServiceImpl implements ISysDeptService {

    private final SysDeptMapper baseMapper;
    private final SysRoleMapper roleMapper;
    private final SysUserMapper userMapper;
    private final SysUserDeptMapper sysUserDeptMapper;
    private static final String DEPT_MAINTENANCE_GUIDE = "请联系管理员在【人员组织管理 > 部门管理】中检查部门类型、层级和负责人。";

    private String getDeptTypeName(String type) {
        if ("company".equals(type)) {
            return "公司";
        }
        if ("dept".equals(type)) {
            return "部门";
        }
        if ("childDept".equals(type)) {
            return "子部门";
        }
        return "指定类型的部门";
    }

    private ServiceException missingParentDeptException(SysDept dept, String type) {
        String deptName = dept == null || StringUtils.isEmpty(dept.getDeptName()) ? "当前组织" : "“" + dept.getDeptName() + "”";
        return new ServiceException("未找到" + deptName + "对应的" + getDeptTypeName(type) + "，审批暂时无法提交。" + DEPT_MAINTENANCE_GUIDE);
    }

    private SysUser getAvailableLeader(SysDept dept, String orgTypeName) {
        if (dept == null) {
            throw new ServiceException("未找到发起人所属组织，审批暂时无法提交。" + DEPT_MAINTENANCE_GUIDE);
        }
        String deptName = StringUtils.isEmpty(dept.getDeptName()) ? orgTypeName : "“" + dept.getDeptName() + "”";
        if (StringUtils.isEmpty(dept.getLeader())) {
            throw new ServiceException(deptName + "还没有设置负责人，审批暂时无法提交。" + DEPT_MAINTENANCE_GUIDE);
        }
        SysUser user = this.userMapper.selectById(dept.getLeader());
        if (user == null) {
            throw new ServiceException(deptName + "设置的负责人账号不存在，审批暂时无法提交。请联系管理员重新选择负责人。");
        }
        if ("1".equals(user.getStatus())) {
            throw new ServiceException(deptName + "的负责人账号已停用，审批暂时无法提交。请联系管理员更换为有效负责人。");
        }
        return user;
    }

    /**
     * 查询部门管理数据
     *
     * @param dept 部门信息
     * @return 部门信息集合
     */
    @Override
    public List<SysDept> selectDeptList(SysDept dept) {
        return baseMapper.selectDeptList(dept);
    }

    /**
     * 构建前端所需要下拉树结构
     *
     * @param depts 部门列表
     * @return 下拉树结构列表
     */
    @Override
    public List<Tree<Long>> buildDeptTreeSelect(List<SysDept> depts) {
        if (CollUtil.isEmpty(depts)) {
            return CollUtil.newArrayList();
        }
        return TreeBuildUtils.build(depts, (dept, tree) ->
            tree.setId(dept.getDeptId())
                .setParentId(dept.getParentId())
                .setName(dept.getDeptName())
                .setWeight(dept.getOrderNum()));
    }

    /**
     * 根据角色ID查询部门树信息
     *
     * @param roleId 角色ID
     * @return 选中部门列表
     */
    @Override
    public List<Long> selectDeptListByRoleId(Long roleId) {
        SysRole role = roleMapper.selectById(roleId);
        return baseMapper.selectDeptListByRoleId(roleId, role.isDeptCheckStrictly());
    }

    /**
     * 根据部门ID查询信息
     *
     * @param deptId 部门ID
     * @return 部门信息
     */
    @Override
    public SysDept selectDeptById(Long deptId) {
        return baseMapper.selectById(deptId);
    }
    
    /**
     * 查询我的直属类型是dept的部门
     * @return
     */
    @Override
    public SysDept selectParentDeptByType(Long deptId, String type) {
        SysDept dept = this.baseMapper.selectById(deptId);
        if (dept == null) {
            throw missingParentDeptException(null, type);
        }
        if(type != null && type.equals(dept.getDeptType())) {
            return dept;
        } else {
            SysDept searchDept = new SysDept();
            searchDept.setStatus("0");
            searchDept.setDeptType(type);
            List<SysDept> deptTypeDept = this.selectDeptList(searchDept);
            Map<Long, SysDept> deptTypeMap = deptTypeDept.stream().collect(Collectors.toMap(SysDept::getDeptId, SysDept -> SysDept));
            
            String[] parents = dept.getAncestors().split(",");
            //逆序查找第一个部门
            SysDept myDept = null;
            for (int i=(parents.length-1);i>0;i--) {
                if(deptTypeMap.containsKey(Long.valueOf(parents[i]))) {
                    myDept = deptTypeMap.get(Long.valueOf(parents[i]));
                    break;
                }
            }
            
            if(myDept == null) {
                throw missingParentDeptException(dept, type);
            } else {
                return myDept;
            }
        }
    }

    /**
     * 根据ID查询所有子部门数（正常状态）
     *
     * @param deptId 部门ID
     * @return 子部门数
     */
    @Override
    public long selectNormalChildrenDeptById(Long deptId) {
        return baseMapper.selectCount(new LambdaQueryWrapper<SysDept>()
            .eq(SysDept::getStatus, UserConstants.DEPT_NORMAL)
            .apply("find_in_set({0}, ancestors)", deptId));
    }

    /**
     * 是否存在子节点
     *
     * @param deptId 部门ID
     * @return 结果
     */
    @Override
    public boolean hasChildByDeptId(Long deptId) {
        return baseMapper.exists(new LambdaQueryWrapper<SysDept>()
            .eq(SysDept::getParentId, deptId));
    }

    /**
     * 查询部门是否存在用户
     *
     * @param deptId 部门ID
     * @return 结果 true 存在 false 不存在
     */
    @Override
    public boolean checkDeptExistUser(Long deptId) {
    	
        return sysUserDeptMapper.exists(new LambdaQueryWrapper<SysUserDept>()
            .eq(SysUserDept::getDeptId, deptId));
    }

    /**
     * 校验部门名称是否唯一
     *
     * @param dept 部门信息
     * @return 结果
     */
    @Override
    public String checkDeptNameUnique(SysDept dept) {
        boolean exist = baseMapper.exists(new LambdaQueryWrapper<SysDept>()
            .eq(SysDept::getDeptName, dept.getDeptName())
            .eq(SysDept::getParentId, dept.getParentId())
            .eq(SysDept::getStatus, '0')
            .ne(ObjectUtil.isNotNull(dept.getDeptId()), SysDept::getDeptId, dept.getDeptId()));
        if (exist) {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }
    
    /**
     * 校验部门code是否唯一
     *
     * @param dept 部门信息
     * @return 结果
     */
    @Override
    public String checkDeptCodeUnique(SysDept dept) {
        boolean exist = baseMapper.exists(new LambdaQueryWrapper<SysDept>()
            .eq(SysDept::getDeptCode, dept.getDeptCode())
            .eq(SysDept::getStatus, '0')
            .ne(ObjectUtil.isNotNull(dept.getDeptId()), SysDept::getDeptId, dept.getDeptId()));
        if (exist) {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    /**
     * 校验部门是否有数据权限
     *
     * @param deptId 部门id
     */
    @Override
    public void checkDeptDataScope(Long deptId) {
//        if (!LoginHelper.isTenantAdmin()) {
//            SysDept dept = new SysDept();
//            dept.setDeptId(deptId);
//            List<SysDept> depts = SpringUtils.getAopProxy(this).selectDeptList(dept);
//            if (CollUtil.isEmpty(depts)) {
//                throw new ServiceException("没有权限访问部门数据！");
//            }
//        }
    }

    /**
     * 新增保存部门信息
     *
     * @param dept 部门信息
     * @return 结果
     */
    @Override
    public int insertDept(SysDept dept) {
        SysDept info = baseMapper.selectById(dept.getParentId());
        
        // 如果父节点不为正常状态,则不允许新增子节点
        if (!UserConstants.DEPT_NORMAL.equals(info.getStatus())) {
            throw new ServiceException("部门停用，不允许新增");
        }
        dept.setAncestors(info.getAncestors() + "," + dept.getParentId());
        return baseMapper.insert(dept);
    }

    /**
     * 修改保存部门信息
     *
     * @param dept 部门信息
     * @return 结果
     */
    @Override
    public int updateDept(SysDept dept) {
        SysDept newParentDept = baseMapper.selectById(dept.getParentId());
        SysDept oldDept = baseMapper.selectById(dept.getDeptId());
        if (ObjectUtil.isNotNull(newParentDept) && ObjectUtil.isNotNull(oldDept)) {
            String newAncestors = newParentDept.getAncestors() + "," + newParentDept.getDeptId();
            String oldAncestors = oldDept.getAncestors();
            dept.setAncestors(newAncestors);
            updateDeptChildren(dept.getDeptId(), newAncestors, oldAncestors);
        }
        if(StringUtils.isEmpty(dept.getLeader())) {
        	dept.setLeader("");
        	dept.setLeaderName("");
        }
        
        int result = baseMapper.updateById(dept);
        if (UserConstants.DEPT_NORMAL.equals(dept.getStatus()) && StringUtils.isNotEmpty(dept.getAncestors())
            && !StringUtils.equals(UserConstants.DEPT_NORMAL, dept.getAncestors())) {
            // 如果该部门是启用状态，则启用该部门的所有上级部门
            updateParentDeptStatusNormal(dept);
        }
        return result;
    }

    /**
     * 修改该部门的父级部门状态
     *
     * @param dept 当前部门
     */
    private void updateParentDeptStatusNormal(SysDept dept) {
        String ancestors = dept.getAncestors();
        Long[] deptIds = Convert.toLongArray(ancestors);
        baseMapper.update(null, new LambdaUpdateWrapper<SysDept>()
            .set(SysDept::getStatus, UserConstants.DEPT_NORMAL)
            .in(SysDept::getDeptId, Arrays.asList(deptIds)));
    }

    /**
     * 修改子元素关系
     *
     * @param deptId       被修改的部门ID
     * @param newAncestors 新的父ID集合
     * @param oldAncestors 旧的父ID集合
     */
    public void updateDeptChildren(Long deptId, String newAncestors, String oldAncestors) {
        List<SysDept> children = baseMapper.selectList(new LambdaQueryWrapper<SysDept>()
            .apply("find_in_set({0},ancestors)", deptId));
        for (SysDept child : children) {
            child.setAncestors(child.getAncestors().replaceFirst(oldAncestors, newAncestors));
        }
        if (children.size() > 0) {
            baseMapper.updateDeptChildren(children);
        }
    }
    
    /**
     * 获取我的部门领导（部门类型是部门，并且有领导）
     */
    @Override
    public SysUser getDeptLeader(String deptId) {
        SysDept dept = this.baseMapper.selectById(deptId);
        if (dept == null) {
            throw new ServiceException("未找到发起人所属部门，审批暂时无法提交。" + DEPT_MAINTENANCE_GUIDE);
        }
        if("dept".equals(dept.getDeptType())) {
            return getAvailableLeader(dept, "部门");
        } else {
            SysDept searchDept = new SysDept();
            searchDept.setStatus("0");
            searchDept.setDeptType("dept");
            List<SysDept> deptTypeDept = this.selectDeptList(searchDept);
            Map<Long, SysDept> deptTypeMap = deptTypeDept.stream().collect(Collectors.toMap(SysDept::getDeptId, SysDept -> SysDept));

            String[] parents = dept.getAncestors().split(",");
            //逆序查找第一个部门
            SysDept myDept = null;
            for (int i=(parents.length-1);i>0;i--) {
                if(deptTypeMap.containsKey(Long.valueOf(parents[i]))) {
                    myDept = deptTypeMap.get(Long.valueOf(parents[i]));
                    break;
                }
            }

            if(myDept == null) {
                throw missingParentDeptException(dept, "dept");
            } else {
                return getAvailableLeader(myDept, "部门");
            }
        }
    }
    
    /**
     * 获取我的公司负责人（部门类型是公司，并且有领导）
     */
    @Override
    public SysUser getCompanyLeader(String deptId) {
        SysDept dept = this.baseMapper.selectById(deptId);
        if (dept == null) {
            throw new ServiceException("未找到发起人所属公司，审批暂时无法提交。" + DEPT_MAINTENANCE_GUIDE);
        }
        if("company".equals(dept.getDeptType())) {
            return getAvailableLeader(dept, "公司");
        } else {
            SysDept searchDept = new SysDept();
            searchDept.setStatus("0");
            searchDept.setDeptType("company");
            List<SysDept> deptTypeDept = this.selectDeptList(searchDept);
            Map<Long, SysDept> deptTypeMap = deptTypeDept.stream().collect(Collectors.toMap(SysDept::getDeptId, SysDept -> SysDept));
            
            String[] parents = dept.getAncestors().split(",");
            //逆序查找第一个公司
            SysDept myDept = null;
            for (int i=(parents.length-1);i>0;i--) {
                if(deptTypeMap.containsKey(Long.valueOf(parents[i]))) {
                    myDept = deptTypeMap.get(Long.valueOf(parents[i]));
                    break;
                }
            }
            
            if(myDept == null) {
                throw missingParentDeptException(dept, "company");
            } else {
                return getAvailableLeader(myDept, "公司");
            }
        }
    }

    /**
     * 删除部门管理信息
     *
     * @param deptId 部门ID
     * @return 结果
     */
    @Override
    public int deleteDeptById(Long deptId) {
        return baseMapper.deleteById(deptId);
    }
    
    /**
     * 查询我负责的部门
     * @return 
     */
    @Override
    public List<SysDept> getMyDept(SysUser user) {
    	LambdaQueryWrapper<SysDept> wrapper = new LambdaQueryWrapper<SysDept>();
    	wrapper.eq(SysDept::getStatus, "0");
    	wrapper.eq(SysDept::getLeader, user.getUserId());
    	wrapper.or().eq(SysDept::getAssistant, user.getUserId());
		List<SysDept> list = this.baseMapper.selectList(wrapper);
		return list;
    }

    /**
     * 查询我负责的部门和下面的子部门
     */
    @Override
    public List<SysDept> getMyDeptAndChildDept(SysUser user){
    	//查询全部部门
    	LambdaQueryWrapper<SysDept> wrapper = new LambdaQueryWrapper<SysDept>();
    	wrapper.eq(SysDept::getStatus, "0");
		List<SysDept> list = this.baseMapper.selectList(wrapper);
		
		List<SysDept> myDept = this.getMyDept(user);
		List<SysDept> result = new ArrayList<SysDept>();
		for(SysDept dept:list) {
			for(SysDept md:myDept) {
				if(dept.getDeptId().equals(md.getDeptId())) {
					//我管理的部门
					result.add(dept);
					break;
				} else {
					String[] ids = dept.getAncestors().split(",");
					if(ArrayUtils.contains(ids, md.getDeptId().toString())) {
						//是子部门
						result.add(dept);
						break;
					}
				}
			}
		}
		return result;
    }
    
    /**
     * 获取一个部门的所有上级和下级部门
     */
    @Override
    public List<String> getParentAndChildrenDept(String deptId){
        //查询全部部门
        LambdaQueryWrapper<SysDept> wrapper = new LambdaQueryWrapper<SysDept>();
        wrapper.eq(SysDept::getStatus, "0");
        List<SysDept> list = this.baseMapper.selectList(wrapper);
        List<SysDept> dataAll = JsonUtil.getJsonToList(ListToTreeUtil.treeWhere(deptId, list), SysDept.class);
        List<String> organizeIds = dataAll.stream().map(t -> ""+t.getDeptId()).collect(Collectors.toList());
        organizeIds.add(deptId);
        return organizeIds;
    }
}
