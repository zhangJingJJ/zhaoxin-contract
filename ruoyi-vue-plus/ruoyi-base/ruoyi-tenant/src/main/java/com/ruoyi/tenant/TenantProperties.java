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

package com.ruoyi.tenant;

import lombok.Data;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


@Data
public class TenantProperties {

    private static TenantProperties instance;

    private Boolean enable = true;

    private String defaultTenantId = "00000000";

    /**
     * 多租户字段名称
     */
    private String column = "tenant_id";

    /**
     * 多租户系统数据表
     */
    private List<String> ignoreTables = new ArrayList<>();


    private TenantProperties() {
    }

    public static TenantProperties getInstance() {
        if (instance == null) {
            instance = new TenantProperties();
            List list = new ArrayList();
            list.add("sys_menu");
            list.add("sys_config");
            list.add("sys_dict_data");
            list.add("sys_dict_type");
            list.add("gen_table");
            list.add("gen_table_column");
            list.add("sys_business_module");
            list.add("sys_business_module_menu");
            list.add("sys_tenant_module");
            list.add("sys_oss_config");
            list.add("notify_template");
            
            //
            list.add("ACT_GE_BYTEARRAY");
            list.add("ACT_GE_PROPERTY");
            list.add("ACT_HI_ACTINST");
            list.add("ACT_HI_ATTACHMENT");
            list.add("ACT_HI_COMMENT");
            list.add("ACT_HI_DETAIL");
            list.add("ACT_HI_IDENTITYLINK");
            list.add("ACT_HI_PROCINST");
            list.add("ACT_HI_TASKINST");
            list.add("ACT_HI_VARINST");
            list.add("ACT_ID_GROUP");
            list.add("ACT_ID_MEMBERSHIP");
            list.add("ACT_ID_USER");
            list.add("ACT_RE_DEPLOYMENT");
            list.add("ACT_RE_MODEL");
            list.add("ACT_RE_PROCDEF");
            list.add("ACT_RU_EVENT_SUBSCR");
            list.add("ACT_RU_EXECUTION");
            list.add("ACT_RU_IDENTITYLINK");
            list.add("ACT_RU_JOB");
            list.add("ACT_RU_TASK");
            list.add("ACT_RU_VARIABLE");
            instance.getIgnoreTables().addAll(list);
        }
        return instance;
    }
}
