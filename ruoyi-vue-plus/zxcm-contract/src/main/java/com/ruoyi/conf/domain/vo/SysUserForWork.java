package com.ruoyi.conf.domain.vo;

import com.ruoyi.common.core.domain.entity.SysUser;

import lombok.Data;

@Data
public class SysUserForWork extends SysUser {
    /**
     * 部门名
     */
    private String departName;

    /**
     * 岗位名
     */
    private String postName;

}
