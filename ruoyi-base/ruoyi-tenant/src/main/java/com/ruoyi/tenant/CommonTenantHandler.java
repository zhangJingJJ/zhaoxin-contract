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

import org.apache.commons.lang3.StringUtils;

import com.baomidou.mybatisplus.extension.plugins.handler.TenantLineHandler;
import com.ruoyi.common.helper.LoginHelper;
import lombok.AllArgsConstructor;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.StringValue;


@AllArgsConstructor
public class CommonTenantHandler implements TenantLineHandler {

    /**
     * 获取租户ID
     *
     * @return 租户ID
     */
    @Override
    public Expression getTenantId() {
        try {
        	if (new Boolean(true).equals(LoginHelper.noLogin.get())) {
        		String tenantId = LoginHelper.currentTenantId.get();
        		if(StringUtils.isEmpty(tenantId)) {
        			return new StringValue(TenantProperties.getInstance().getDefaultTenantId());
        		} else {
        			return new StringValue(tenantId);
        		}
        	} else { 
        		return new StringValue(LoginHelper.getTenantId());
        	}
        } catch (Exception e) {
            return new StringValue(TenantProperties.getInstance().getDefaultTenantId());
        }
    }

    /**
     * 获取租户字段名称
     *
     * @return 租户字段名称
     */
    @Override
    public String getTenantIdColumn() {
        return TenantProperties.getInstance().getColumn();
    }

    /**
     * 过滤租户表
     *
     * @param tableName 表名
     * @return 是否进行过滤 返回true 表示不进行多租户处理
     */
    @Override
    public boolean ignoreTable(String tableName) {
        if (!TenantProperties.getInstance().getEnable()) {
            return true;
        }
        return TenantProperties.getInstance().getIgnoreTables().contains(tableName);
    }
}
