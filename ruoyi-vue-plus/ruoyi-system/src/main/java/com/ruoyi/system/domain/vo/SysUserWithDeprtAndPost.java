package com.ruoyi.system.domain.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class SysUserWithDeprtAndPost {

    private Long userId;

    @ApiModelProperty(value = "部门ID")
    private Long deptId;

    /**
     * 用户账号
     */
    @ApiModelProperty(value = "用户账号")
    private String userName;

    @ApiModelProperty(value = "用户昵称")
    private String nickName;

    @ApiModelProperty(value = "部门ID列表")
    private String ancestors;

    @ApiModelProperty(value = "部门名称列表")
    private String departName;

    @ApiModelProperty(value = "角色名")
    private String roleName;

}
