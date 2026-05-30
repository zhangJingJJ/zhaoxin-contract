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

package com.ruoyi.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.system.domain.SysPosition;
import com.ruoyi.system.domain.SysUserPost;
import com.ruoyi.system.domain.bo.SysPositionBo;
import com.ruoyi.system.domain.vo.SysPositionVo;
import com.ruoyi.system.domain.vo.SysUserPostVo;

import java.util.List;

/**
 * 岗位信息
 *
 */
public interface ISysPositionService extends IService<SysPosition> {

    /**
     * 列表
     *
     * @return
     */
    List<SysPosition> getList();

    /**
     * 获取redis存储的岗位信息
     *
     * @return
     */
    List<SysPosition> getPosRedisList();

    /**
     * 列表
     *
     * @param  paginationPosition 条件
     * @return
     */
    TableDataInfo<SysPositionVo> getList(SysPositionBo sysPosition, PageQuery pageQuery);

    /**
     * 列表
     * @param userId 用户主键
     * @return
     */
    List<SysPositionVo> getListByUserId(String userId);

    /**
     * 信息
     *
     * @param id 主键值
     * @return
     */
    SysPosition getInfo(String id);

    /**
     * 验证名称
     *
     * @param fullName 名称
     * @param id       主键值
     * @return
     */
    boolean isExistByFullName(String fullName, String id);

    /**
     * 验证编码
     *
     * @param enCode 编码
     * @param id     主键值
     * @return
     */
    boolean isExistByEnCode(String enCode, String id);

    /**
     * 创建
     *
     * @param entity 实体对象
     */
    void create(SysPosition entity);

    /**
     * 更新
     *
     * @param id     主键值
     * @param entity 实体对象
     */
    boolean update(String id, SysPosition entity);

    /**
     * 删除
     *
     * @param entity 实体对象
     */
    void delete(SysPosition entity);

    /**
     * 上移
     *
     * @param id 主键值
     */
    boolean first(String id);

    /**
     * 下移
     *
     * @param id 主键值
     */
    boolean next(String id);

    /**
     * 获取名称
     * @param id
     * @return
     */
    List<SysPosition> getPositionName(List<String> id);

    /**
     * 获取我的直属部门下的岗位
     * @param deptId
     * @return
     */
	List<SysPosition> getDeptPositionByDept(String deptId);

	/**
	 * 获取岗位下的用户
	 * @param postId
	 * @return
	 */
	List<SysUserPostVo> getPositionUser(String postId);
	
	/**
     * 获取岗位下的用户
     * @param postId
     * @return
     */
    List<SysUserPostVo> getPositionUser(List<String> postIds);
	
	/**
	 * 获取我的直属公司下的岗位
	 * @param userDeptId
	 * @return
	 */
    List<SysPosition> getCompanyPositionByDept(String userDeptId);
    
    /**
     * 通过部门id查询我的部门树下的所有岗位。
     * 比如用户甲在  A公司->B公司->C部门->D子部门 则同时获取A、B、C、D下的岗位
     * @return
     */
    List<SysPosition> getAllPositionByDept(String deptId);
}
