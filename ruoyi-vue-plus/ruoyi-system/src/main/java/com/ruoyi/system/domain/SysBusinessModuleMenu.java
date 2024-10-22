package com.ruoyi.system.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;

/**
 * @Description: TODO
 * @author: gfchen
 * @date: 2022年03月22日 18:43
 */
@Data
@TableName("sys_business_module_menu")
public class SysBusinessModuleMenu extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 模块ID
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 模块id
     */
    private Long moduleId;
    /**
     * 菜单id
     */
    private Long menuId;
    /**
     * 删除标识（2:删除 0：正常）
     */
    @TableLogic
    private String delFlag;

}
