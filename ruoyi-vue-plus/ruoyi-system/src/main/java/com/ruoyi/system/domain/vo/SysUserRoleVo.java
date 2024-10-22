package com.ruoyi.system.domain.vo;

import com.ruoyi.system.domain.SysUserRole;
import lombok.Data;

@Data
public class SysUserRoleVo extends SysUserRole {

    private String roleName;

    public String getRoleName() {
        if(roleName == null) {
            return "";
        }
        return roleName;
    }
}
