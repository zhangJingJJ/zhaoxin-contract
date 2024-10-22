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
public class SysUserPostVo {

    private String userId;

    private String postId;

    private String tenantId;

    private String username;
    
    private String flowCode;
}
