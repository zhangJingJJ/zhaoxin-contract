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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.redis.RedisUtils;
import com.ruoyi.system.domain.SysPosition;
import com.ruoyi.system.domain.SysUserPost;
import com.ruoyi.system.domain.bo.SysPositionBo;
import com.ruoyi.system.domain.vo.SysPositionVo;
import com.ruoyi.system.domain.vo.SysUserPostVo;
import com.ruoyi.system.mapper.SysDeptMapper;
import com.ruoyi.system.mapper.SysPositionMapper;
import com.ruoyi.system.mapper.SysUserPostMapper;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.ISysPositionService;

@Service
public class SysPositionServiceImpl extends ServiceImpl<SysPositionMapper, SysPosition> implements ISysPositionService {

    @Autowired
    private SysUserPostMapper sysUserPostMapper;
    @Autowired
    private SysDeptMapper sysDeptMapper;
    @Autowired
    private ISysDeptService sysDeptService;
    public static String POSITIONLIST = "positionlist_";

    @Override
    public List<SysPosition> getList() {
        QueryWrapper<SysPosition> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().orderByAsc(SysPosition::getSortCode);
        return this.list(queryWrapper);
    }

    @Override
    public List<SysPosition> getPosRedisList() {
        if (RedisUtils.hasKey(POSITIONLIST)) {
            return RedisUtils.getCacheList(POSITIONLIST);
        }
        QueryWrapper<SysPosition> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysPosition::getEnabledMark, 1);

        List<SysPosition> list = this.list(queryWrapper);
        if (list.size() > 0) {
            RedisUtils.setCacheList(POSITIONLIST, list);
        }
        return list;
    }

    @Override
    public TableDataInfo<SysPositionVo> getList(SysPositionBo sysPosition, PageQuery pageQuery) {
        QueryWrapper<SysPosition> queryWrapper = new QueryWrapper<>();
        // 组织机构
        if (!StringUtils.isEmpty(sysPosition.getOrganizeId())) {
            String[] organizeIds = sysPosition.getOrganizeId().split(",");
            if (organizeIds.length > 0) {
                queryWrapper.lambda().in(SysPosition::getOrganizeId, organizeIds);
            }
        }
        // 关键字（名称、编码）
        if (!StringUtils.isEmpty(sysPosition.getKeyword())) {
            queryWrapper.lambda().and(t -> t.like(SysPosition::getFullName, sysPosition.getKeyword()).or()
                .like(SysPosition::getEnCode, sysPosition.getKeyword()));
        }
        // 查询岗位类型
        if (!StringUtils.isEmpty(sysPosition.getFlowCode())) {
            queryWrapper.lambda().eq(SysPosition::getFlowCode, sysPosition.getFlowCode());
        }

        Page<SysPositionVo> result = baseMapper.selectVoPage(pageQuery.build(), queryWrapper);
        return TableDataInfo.build(result);

    }

    @Override
    public List<SysPositionVo> getListByUserId(String userId) {
        return this.baseMapper.getListByUserId(userId);
    }

    @Override
    public SysPosition getInfo(String id) {
        QueryWrapper<SysPosition> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysPosition::getId, id);
        return this.getOne(queryWrapper);
    }

    @Override
    public boolean isExistByFullName(String fullName, String id) {
        QueryWrapper<SysPosition> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysPosition::getFullName, fullName);
        if (!StringUtils.isEmpty(id)) {
            queryWrapper.lambda().ne(SysPosition::getId, id);
        }
        return this.count(queryWrapper) > 0 ? true : false;
    }

    @Override
    public boolean isExistByEnCode(String enCode, String id) {
        QueryWrapper<SysPosition> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysPosition::getEnCode, enCode);
        if (!StringUtils.isEmpty(id)) {
            queryWrapper.lambda().ne(SysPosition::getId, id);
        }
        return this.count(queryWrapper) > 0 ? true : false;
    }

    @Override
    @Transactional
    public void create(SysPosition entity) {
        // 验证岗位的上级下级不能有重复岗位
        checkPosition(entity);
        this.save(entity);
    }

    private void checkPosition(SysPosition entity) {

        List<String> deptIds = this.sysDeptService.getParentAndChildrenDept(entity.getOrganizeId().toString());

        // 查询该部门所有上下级部门的
        QueryWrapper<SysPosition> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(SysPosition::getOrganizeId, deptIds);
        List<SysPosition> allPositions = this.baseMapper.selectList(queryWrapper);

        // 判断是不是allPosition 有重复的岗位，如果有提示错误信息，哪个部门已经绑定了该岗位
        for (SysPosition position : allPositions) {
            if (position.getFlowCode().equals(entity.getFlowCode())) {
                String deptName = "";
                for (String deptId : deptIds) {
                    if (deptId.toString().equals(position.getOrganizeId())) {
                        SysDept dept = this.sysDeptMapper.selectById(deptId);
                        deptName = dept.getDeptName();
                    }
                }
                throw new ServiceException("同一岗位不能同时绑定在父部门和子部门。部门'" + deptName + "'已经绑定了该岗位");
            }
        }
    }

    @Override
    @Transactional
    public boolean update(String id, SysPosition entity) {
        entity.setId(id);
        // 验证岗位的上下级岗位中不能有重复岗位
        checkPosition(entity);
        return this.updateById(entity);
    }

    @Override
    @Transactional
    public void delete(SysPosition entity) {
        this.removeById(entity.getId());
        QueryWrapper<SysUserPost> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysUserPost::getPostId, entity.getId());
        sysUserPostMapper.delete(queryWrapper);
    }

    @Override
    @Transactional
    public boolean first(String id) {
        boolean isOk = false;
        // 获取要上移的那条数据的信息
        SysPosition upEntity = this.getById(id);
        Long upSortCode = upEntity.getSortCode() == null ? 0 : upEntity.getSortCode();
        // 查询上几条记录
        QueryWrapper<SysPosition> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().lt(SysPosition::getSortCode, upSortCode)
            .eq(SysPosition::getOrganizeId, upEntity.getOrganizeId()).orderByDesc(SysPosition::getSortCode);
        List<SysPosition> downEntity = this.list(queryWrapper);
        if (downEntity.size() > 0) {
            // 交换两条记录的sort值
            Long temp = upEntity.getSortCode();
            upEntity.setSortCode(downEntity.get(0).getSortCode());
            downEntity.get(0).setSortCode(temp);
            this.updateById(downEntity.get(0));
            this.updateById(upEntity);
            isOk = true;
        }
        return isOk;
    }

    @Override
    @Transactional
    public boolean next(String id) {
        boolean isOk = false;
        // 获取要下移的那条数据的信息
        SysPosition downEntity = this.getById(id);
        Long upSortCode = downEntity.getSortCode() == null ? 0 : downEntity.getSortCode();
        // 查询下几条记录
        QueryWrapper<SysPosition> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().gt(SysPosition::getSortCode, upSortCode)
            .eq(SysPosition::getOrganizeId, downEntity.getOrganizeId()).orderByAsc(SysPosition::getSortCode);
        List<SysPosition> upEntity = this.list(queryWrapper);
        if (upEntity.size() > 0) {
            // 交换两条记录的sort值
            Long temp = downEntity.getSortCode();
            downEntity.setSortCode(upEntity.get(0).getSortCode());
            upEntity.get(0).setSortCode(temp);
            this.updateById(upEntity.get(0));
            this.updateById(downEntity);
            isOk = true;
        }
        return isOk;
    }

    @Override
    public List<SysPosition> getPositionName(List<String> id) {
        List<SysPosition> roleList = new ArrayList<>();
        if (id.size() > 0) {
            QueryWrapper<SysPosition> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().in(SysPosition::getId, id);
            roleList = this.list(queryWrapper);
        }

        return roleList;
    }

    @Override
    public List<SysPosition> getDeptPositionByDept(String userDeptId) {
        // 查找我的上级，类型是
        String deptId = "";
        SysDept dept = this.sysDeptMapper.selectById(userDeptId);
        if (dept.getDeptType().equals("dept")) {
            deptId = dept.getDeptId().toString();
        } else {
            SysDept searchDept = new SysDept();
            searchDept.setStatus("0");
            searchDept.setDeptType("dept");
            List<SysDept> deptTypeDept = sysDeptService.selectDeptList(searchDept);
            Map<Long, SysDept> deptTypeMap =
                deptTypeDept.stream().collect(Collectors.toMap(SysDept::getDeptId, SysDept -> SysDept));

            String[] parents = dept.getAncestors().split(",");
            // 逆序查找第一个部门
            SysDept myDept = null;
            for (int i = (parents.length - 1); i > 0; i--) {
                if (deptTypeMap.containsKey(Long.valueOf(parents[i]))) {
                    myDept = deptTypeMap.get(Long.valueOf(parents[i]));
                    break;
                }
            }

            if (myDept == null) {
                throw new ServiceException("该用户不归属于任何部门，无法发起审批");
            } else {
                deptId = myDept.getDeptId().toString();
            }
        }

        LambdaQueryWrapper<SysPosition> query = new LambdaQueryWrapper<>();
        query.eq(SysPosition::getOrganizeId, deptId);
        return this.baseMapper.selectList(query);
    }

    @Override
    public List<SysPosition> getCompanyPositionByDept(String userDeptId) {
        // 查找我的上级，类型是company
        String deptId = "";
        SysDept dept = this.sysDeptMapper.selectById(userDeptId);
        if (dept.getDeptType().equals("company")) {
            deptId = dept.getDeptId().toString();
        } else {
            SysDept searchDept = new SysDept();
            searchDept.setStatus("0");
            searchDept.setDeptType("company");
            List<SysDept> deptTypeDept = sysDeptService.selectDeptList(searchDept);
            Map<Long, SysDept> deptTypeMap =
                deptTypeDept.stream().collect(Collectors.toMap(SysDept::getDeptId, SysDept -> SysDept));

            String[] parents = dept.getAncestors().split(",");
            // 逆序查找第一个公司
            SysDept myDept = null;
            for (int i = (parents.length - 1); i > 0; i--) {
                if (deptTypeMap.containsKey(Long.valueOf(parents[i]))) {
                    myDept = deptTypeMap.get(Long.valueOf(parents[i]));
                    break;
                }
            }

            if (myDept == null) {
                throw new ServiceException("该用户不归属于任何公司，无法发起审批");
            } else {
                deptId = myDept.getDeptId().toString();
            }
        }

        LambdaQueryWrapper<SysPosition> query = new LambdaQueryWrapper<>();
        query.eq(SysPosition::getOrganizeId, deptId);
        return this.baseMapper.selectList(query);
    }

    @Override
    public List<SysPosition> getAllPositionByDept(String userDeptId) {
        // 查找我的上级，类型是
        SysDept dept = this.sysDeptMapper.selectById(userDeptId);
        String ancestors = dept.getAncestors();

        LambdaQueryWrapper<SysPosition> query = new LambdaQueryWrapper<>();
        if (ancestors.contains(",")) {
            String[] deptIds = ancestors.split(",");
            List<String> deptIdArray = new ArrayList<String>(Arrays.asList(deptIds));
            deptIdArray.add(userDeptId);
            query.in(SysPosition::getOrganizeId, deptIdArray);
        } else {
            query.eq(SysPosition::getOrganizeId, userDeptId);
        }
        List<SysPosition> sysPositions = baseMapper.selectList(query);
        return sysPositions;
    }

    @Override
    public List<SysUserPostVo> getPositionUser(String postId) {
        LambdaQueryWrapper<SysUserPost> query = new LambdaQueryWrapper<>();
        query.eq(SysUserPost::getPostId, postId);
        List<SysUserPostVo> data = this.sysUserPostMapper.getListJoinUser(query);
        return data;
    }

    @Override
    public List<SysUserPostVo> getPositionUser(List<String> postIds) {
        LambdaQueryWrapper<SysUserPost> query = new LambdaQueryWrapper<>();
        query.in(SysUserPost::getPostId, postIds);
        List<SysUserPostVo> data = this.sysUserPostMapper.getListJoinUser(query);
        return data;
    }
}
