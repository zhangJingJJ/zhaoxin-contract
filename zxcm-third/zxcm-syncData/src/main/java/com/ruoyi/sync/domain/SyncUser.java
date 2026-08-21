package com.ruoyi.sync.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 微信、钉钉用户同步对象 sync_user
 *
 * @author fanhuibin
 * @date 2024-04-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sync_user")
public class SyncUser extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 第三方类型(1:企业微信，2:钉钉)
     */
    private Integer thirdType;
    /**
     * 数据类型(1:组织(公司与部门)，2:用户)
     */
    private Integer dataType;
    /**
     * 系统对象ID
     */
    private String sysObjId;
    /**
     * 第三对象ID
     */
    private String thirdObjId;
    /**
     * 描述或说明
     */
    private String description;
    /**
     * 有效标志(0:未同步，1:同步成功，2:同步失败)
     */
    private Integer enabledMark;
    /**
     * 排序
     */
    private Integer sortCode;
    /**
     * 租户id
     */
    private String tenantId;
    /**
     * 0 未删除 2 已删除
     */
    @TableLogic
    private String delFlag;

}
