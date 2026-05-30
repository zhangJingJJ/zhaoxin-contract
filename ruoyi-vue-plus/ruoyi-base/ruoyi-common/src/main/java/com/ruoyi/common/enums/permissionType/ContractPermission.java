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

package com.ruoyi.common.enums.permissionType;

import com.ruoyi.common.utils.StringUtils;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 数据权限类型
 * <p>
 * 语法支持 spel 模板表达式
 * <p>
 * 内置数据 user 当前用户 内容参考 LoginUser
 * 内置服务 sdss 系统数据权限服务 内容参考 SysDataScopeService
 * 如需扩展更多自定义服务 可以参考 sdss 自行编写
 */
@Getter
@AllArgsConstructor
public enum ContractPermission {

	 /**
     * 全部数据权限
     */
    ALL("1", "", ""),

    /**
     * 自定数据权限
     */
    CUSTOM("2", " 1=0 ", ""),

    /**
     * 部门数据权限
     */
    DEPT("3", " #{#userId} IN #{@sdss.getDeptUser( #user )} ", ""),

    /**
     * 部门及以下数据权限
     */
    DEPT_AND_CHILD("4", " #{#userId} IN ( #{@sdss.getDeptAndChildUser( #user )} )", ""),

    /**
     * 仅本人数据权限
     */
    SELF("5", " #{#userId} = #{#user.userId} ", " 1 = 0 "),
    

    /**
     * 我管理的部门的数据
     */
    MYDEPT("6", " #{#userId} IN ( #{@sdss.getMyDeptUser( #user )} )", " 1 = 0 "),
    /**
     * 我管理的部门及以下的数据
     */
    MYDEPT_AND_CHILD("7", " #{#userId} IN ( #{@sdss.getMyDeptAndChildUser( #user )} )", " 1 = 0 ");

    private final String code;

    /**
     * 语法 采用 spel 模板表达式
     */
    private final String sqlTemplate;

    /**
     * 不满足 sqlTemplate 则填充
     */
    private final String elseSql;

    public static ContractPermission findCode(String code) {
        if (StringUtils.isBlank(code)) {
            return null;
        }
        for (ContractPermission type : values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }
}
