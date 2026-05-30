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

package com.ruoyi.web.controller.system;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

import javax.validation.Valid;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.base.ActionResult;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.treeutil.ListToTreeUtil;
import com.ruoyi.common.utils.treeutil.SumTree;
import com.ruoyi.common.utils.treeutil.TreeDotUtils;
import com.ruoyi.conf.util.JsonUtil;
import com.ruoyi.conf.util.TreeSelectModel;
import com.ruoyi.system.domain.SysPosition;
import com.ruoyi.system.domain.SysUserPost;
import com.ruoyi.system.domain.bo.SysPositionBo;
import com.ruoyi.system.domain.vo.PosOrgModel;
import com.ruoyi.system.domain.vo.PositionSelectorVO;
import com.ruoyi.system.domain.vo.SysPositionVo;
import com.ruoyi.system.domain.vo.SysUserPostVo;
import com.ruoyi.system.mapper.SysUserPostMapper;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.ISysPositionService;
import com.ruoyi.system.service.ISysUserService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 岗位信息
 *
 */
@Api(tags = "岗位管理", value = "Position")
@RestController
@RequestMapping("/sys/position")
public class SysPositionController {
    @Autowired
    private SysUserPostMapper sysUserPostMapper;
    @Autowired
    private ISysUserService userService;
    @Autowired
    private ISysPositionService positionService;
    @Autowired
    private ISysDeptService organizeService;

    /**
     * 获取岗位管理信息列表
     *
     * @param paginationPosition
     * @return
     */
    @ApiOperation("获取岗位列表（分页）")
    @GetMapping
    public TableDataInfo<SysPositionVo> list(SysPositionBo sysPosition, PageQuery pageQuery) {
    	SysDept dept = new SysDept();
    	dept.setStatus("0");
    	List<SysDept> deptList = organizeService.selectDeptList(dept);
        List<SysDept> dataAll = JsonUtil.getJsonToList(ListToTreeUtil.treeWhere(sysPosition.getOrganizeId(), deptList), SysDept.class);
        List<String> organizeIds = dataAll.stream().map(t -> ""+t.getDeptId()).collect(Collectors.toList());
        if(StringUtils.isNotEmpty(sysPosition.getOrganizeId())) {
        	organizeIds.add(sysPosition.getOrganizeId());
        }
        sysPosition.setOrganizeId(String.join(",", organizeIds));
        TableDataInfo<SysPositionVo> data = positionService.getList(sysPosition, pageQuery);
        //添加部门信息，部门映射到organizeId
        //添加部门信息
        for (SysPositionVo entity1 : data.getRows()) {
            SysDept entity = deptList.stream().filter(t -> t.getId().equals(entity1.getOrganizeId())).findFirst().orElse(null);
            if(entity != null) {
                if (entity.getId().equals(entity1.getOrganizeId())) {
                    entity1.setOrganizeName(entity.getDeptName());
                }
            }
        }
        return data;
    }

    /**
     * 列表
     *
     * @return
     */
    @ApiOperation("列表")
    @GetMapping("/All")
    public R<List<SysPositionVo>> listAll() {
        List<SysPosition> list = positionService.getList().stream().filter(
                t -> "1".equals(String.valueOf(t.getEnabledMark()))
        ).collect(Collectors.toList());
        List<SysPositionVo> allVOS = JsonUtil.getJsonToList(list, SysPositionVo.class);
        return R.ok(allVOS);
    }

    /**
     * 列表
     *
     * @return
     */
    @ApiOperation("列表")
    @GetMapping("/getListAll")
    public ActionResult getListAll() {
        List<SysPosition> list = positionService.getList();
        return ActionResult.success(list);
    }

    /**
     * 树形（机构+岗位）
     * @return 
     *
     * @return
     */
    @ApiOperation("获取岗位下拉列表（公司+部门+岗位）")
    @GetMapping("/Selector")
    public R<List<PositionSelectorVO>> selector() {
        List<SysPosition> positionData = positionService.getList().stream().filter(
                t -> "1".equals(String.valueOf(t.getEnabledMark()))
        ).collect(Collectors.toList());
        SysDept dept = new SysDept();
    	dept.setStatus("0");
    	List<SysDept> deptList = organizeService.selectDeptList(dept);
        List<PosOrgModel> posOrgModels = new ArrayList<PosOrgModel>();
        for(SysDept sysd:deptList) {
        	PosOrgModel m = new PosOrgModel();
        	m.setFullName(sysd.getDeptName());
        	m.setIcon("icon-ym icon-ym-tree-department1");
        	m.setId(sysd.getId());
        	m.setParentId(""+sysd.getParentId());
        	m.setType("dept");
        	posOrgModels.add(m);
        }
        
        for (SysPosition entity : positionData) {
            PosOrgModel posOrgModel = JsonUtil.getJsonToBean(entity, PosOrgModel.class);
            posOrgModel.setParentId(entity.getOrganizeId());
            posOrgModel.setType("position");
            posOrgModel.setIcon("icon-ym icon-ym-tree-position1");
            posOrgModels.add(posOrgModel);
        }
        List<SumTree<PosOrgModel>> trees = TreeDotUtils.convertListToTreeDot(posOrgModels);
        List<PositionSelectorVO> listVO = JsonUtil.getJsonToList(trees, PositionSelectorVO.class);
        Iterator<PositionSelectorVO> iterator = listVO.iterator();
        
//        while (iterator.hasNext()) {
//            PositionSelectorVO positionSelectorVO = iterator.next();
//            for (SysDept entity : deptList) {
//                if (entity.getId().equals(positionSelectorVO.getParentId())) {
//                    //使用迭代器的删除方法删除
//                    iterator.remove();
//                }
//            }
//        }
        return R.ok(listVO);
    }

    /**
     * 获取岗位管理信息
     *
     * @param id 主键值
     * @return
     */
    @ApiOperation("获取岗位管理信息")
    @GetMapping("/{id}")
    public ActionResult getInfo(@PathVariable("id") String id)  {
        SysPosition entity = positionService.getInfo(id);
        SysPositionVo vo = JsonUtil.getJsonToBeanEx(entity, SysPositionVo.class);
        return ActionResult.success(vo);
    }


    /**
     * 新建岗位管理
     *
     * @param positionCrForm 实体对象
     * @return
     */
    @ApiOperation("新建岗位管理")
    @PostMapping
    public ActionResult create(@RequestBody @Valid SysPositionBo positionCrForm) {
        SysPosition entity = JsonUtil.getJsonToBean(positionCrForm, SysPosition.class);
        if (positionService.isExistByFullName(positionCrForm.getFullName(), entity.getId())) {
            return ActionResult.fail("岗位名称不能重复");
        }
        if (positionService.isExistByEnCode(positionCrForm.getEnCode(), entity.getId())) {
            return ActionResult.fail("岗位编码不能重复");
        }
        positionService.create(entity);
        return ActionResult.success("新建成功");
    }

    /**
     * 更新岗位管理
     *
     * @param id             主键值
     * @param positionUpForm 实体对象
     * @return
     */
    @ApiOperation("更新岗位管理")
    @PutMapping("/{id}")
    public ActionResult update(@PathVariable("id") String id, @RequestBody @Valid SysPositionBo positionUpForm) {
        SysPosition entity = JsonUtil.getJsonToBean(positionUpForm, SysPosition.class);
        if (positionService.isExistByFullName(positionUpForm.getFullName(), id)) {
            return ActionResult.fail("岗位名称不能重复");
        }
        if (positionService.isExistByEnCode(positionUpForm.getEnCode(), id)) {
            return ActionResult.fail("岗位编码不能重复");
        }
        boolean flag = positionService.update(id, entity);
        if (flag == false) {
            return ActionResult.fail("更新失败，数据不存在");
        }
        return ActionResult.success("更新成功");
    }

    /**
     * 删除岗位管理
     *
     * @param id 主键值
     * @return
     */
    @ApiOperation("删除岗位管理")
    @DeleteMapping("/{id}")
    public ActionResult delete(@PathVariable("id") String id) {
        SysPosition entity = positionService.getInfo(id);
        if (entity != null) {
        	LambdaQueryWrapper<SysUserPost> wrapper = new LambdaQueryWrapper<>();
        	wrapper.eq(SysUserPost::getPostId, id);
//            List<SysUserPost> userRelList = sysUserPostMapper.selectList(wrapper);
//            for (SysUserPost entity1 : userRelList) {
//                SysUser entity2 = userService.selectUserById(entity1.getUserId());
////                if (entity2 != null) {
////                    String newPositionId = entity2.getPositionId().replace(id, "");
////                    if (entity2.getPositionId().contains(id)) {
////                        if (newPositionId.length() != 0 && newPositionId.substring(0, 1) == ",") {
////                            entity2.setPositionId(newPositionId.substring(1));
////                        } else if (newPositionId.length() != 0) {
////                            entity2.setPositionId(newPositionId.replace(",,", ","));
////                        }
////                    }
////                }
//            }
        	
            positionService.delete(entity);
            return ActionResult.success("删除成功");
        }
        return ActionResult.fail("删除失败，数据不存在");
    }

    /**
     * 更新菜单状态
     *
     * @param id 主键值
     * @return
     */
    @ApiOperation("更新菜单状态")
    @PutMapping("/{id}/Actions/State")
    public ActionResult upState(@PathVariable("id") String id) {
        SysPosition entity = positionService.getInfo(id);
        if (entity != null) {
            if (entity.getEnabledMark() == null || entity.getEnabledMark() == 1) {
                entity.setEnabledMark(0);
            } else {
                entity.setEnabledMark(1);
            }
            positionService.update(id, entity);
            return ActionResult.success("更新成功");
        }
        return ActionResult.fail("更新失败,数据不存在");
    }
    
    @ApiOperation("获取岗位/角色/门户成员列表ids")
    @GetMapping("/UserRelation/{objectId}")
    public ActionResult listTree(@PathVariable("objectId") String objectId) {
    	LambdaQueryWrapper<SysUserPost> query = new LambdaQueryWrapper<>();
    	query.eq(SysUserPost::getPostId, objectId);
    	List<SysUserPostVo> data = sysUserPostMapper.selectVoList(query);
        return ActionResult.success(data);
    }
    
    /**
     * 保存
     *
     * @param userRelationForm 对象主键
     * @return
     */
    @Transactional
    @ApiOperation("添加岗位成员")
    @PostMapping("/UserRelation/{objectId}")
    public ActionResult save(@PathVariable("objectId") String objectId, @RequestBody JSONObject userRelationForm) {
    	//清除原有成员数据
    	LambdaQueryWrapper<SysUserPost> query = new LambdaQueryWrapper<>();
    	query.eq(SysUserPost::getPostId, objectId);
    	sysUserPostMapper.delete(query);
    	//
    	if(userRelationForm.containsKey("userIds")) {
    		List<TreeSelectModel> userIds = userRelationForm.getJSONArray("userIds").toJavaList(TreeSelectModel.class);
    		List<SysUserPost> posts = new ArrayList<SysUserPost>();
    		for (TreeSelectModel s:userIds) {
    			SysUserPost post = new SysUserPost();
    			post.setPostId(objectId);
    			post.setUserId(s.getId());
    			posts.add(post);
    		}
    		sysUserPostMapper.insertBatch(posts);
    	}
        return ActionResult.success("保存成功" );
    }

}
