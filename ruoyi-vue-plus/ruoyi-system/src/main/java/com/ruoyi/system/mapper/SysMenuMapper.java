package com.ruoyi.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.ruoyi.common.core.domain.entity.SysMenu;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import org.apache.ibatis.annotations.Param;

import java.awt.*;
import java.util.List;

/**
 * 菜单表 数据层
 *
 * @author Lion Li
 */
public interface SysMenuMapper extends BaseMapperPlus<SysMenuMapper, SysMenu, SysMenu> {

    /**
     * 根据用户所有权限
     *
     * @return 权限列表
     */
    List<String> selectMenuPerms();

    /**
     * 根据用户查询系统菜单列表
     *
     * @param menu 菜单信息
     * @return 菜单列表
     */
    List<SysMenu> selectMenuListByUserId(SysMenu menu);

    /**
     * 根据用户ID查询权限
     *
     * @param userId 用户ID
     * @return 权限列表
     */
    @InterceptorIgnore(tenantLine = "1")
    List<String> selectMenuPermsByUserId(@Param("userId") Long userId, @Param("tenantId") String tenantId);

    /**
     * 查询管理员全部菜单
     *
     * @return 菜单列表
     */
    List<SysMenu> selectMenuTreeAll(@Param("sysMenu") SysMenu sysMenu, @Param("menuFlag") String menuFlag);

    /**
     * 查询租户全部菜单
     *
     * @return 菜单列表
     */
    List<SysMenu> selectTenantAllMenuTree(@Param("sysMenu") SysMenu sysMenu, @Param("menuFlag") String menuFlag);


    /**
     * 查询基础菜单菜单
     *
     * @return 菜单列表
     */
    List<SysMenu> selectTenantMenuBaseTree();

    /**
     * 根据用户ID查询菜单
     *
     * @param userId 用户ID
     * @return 菜单列表
     */
    List<SysMenu> selectMenuTreeByUserId(@Param("userId") Long userId, @Param("menuFlag") String menuFlag);

    /**
     * 根据角色ID查询菜单树信息
     *
     * @param roleId            角色ID
     * @param menuCheckStrictly 菜单树选择项是否关联显示
     * @return 选中菜单列表
     */
    List<Long> selectMenuListByRoleId(@Param("roleId") Long roleId, @Param("menuCheckStrictly") boolean menuCheckStrictly);

}
