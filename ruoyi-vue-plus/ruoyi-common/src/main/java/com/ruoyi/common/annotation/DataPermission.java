package com.ruoyi.common.annotation;

import java.lang.annotation.*;

import com.ruoyi.common.enums.permissionType.DataPermissionResource;

/**
 * 数据权限组
 *
 * @author Lion Li
 * @version 3.5.0
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface DataPermission {

    DataColumn[] value();
    DataPermissionResource resource() default DataPermissionResource.base;
}
