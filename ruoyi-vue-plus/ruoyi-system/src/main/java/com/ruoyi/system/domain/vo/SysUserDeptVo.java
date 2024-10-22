package com.ruoyi.system.domain.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 用户和岗位关联 sys_user_post
 *
 */

@Data
public class SysUserDeptVo {

    private Long userId;

    private Long deptId; 
    
    private String deptName;

    private String tenantId;

    private String username;
    
    private String nickName;
}
