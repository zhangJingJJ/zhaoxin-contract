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

package com.ruoyi.common.helper;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.context.expression.BeanFactoryResolver;
import org.springframework.expression.BeanResolver;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.ParserContext;
import org.springframework.expression.common.TemplateParserContext;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;

import com.ruoyi.common.core.domain.dto.RoleDTO;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.enums.permissionType.ContractPermission;
import com.ruoyi.common.enums.permissionType.DataPermissionResource;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.ServletUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.spring.SpringUtils;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.ReflectUtil;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * 数据权限助手
 *
 * @author Lion Li
 * @version 3.5.0
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("unchecked cast")
public class DataPermissionHelper {

	private static final String DATA_PERMISSION_KEY = "data:permission";
	/**
	 * spel 解析器
	 */
	private final static ExpressionParser parser = new SpelExpressionParser();
	private final static ParserContext parserContext = new TemplateParserContext();
	/**
	 * bean解析器 用于处理 spel 表达式中对 bean 的调用
	 */
	private final static BeanResolver beanResolver = new BeanFactoryResolver(SpringUtils.getBeanFactory());

	public static <T> T getVariable(String key) {
		Map<String, Object> context = getContext();
		return (T) context.get(key);
	}

	public static void setVariable(String key, Object value) {
		Map<String, Object> context = getContext();
		context.put(key, value);
	}

	public static Map<String, Object> getContext() {
		HttpServletRequest request = ServletUtils.getRequest();
		Object attribute = request.getAttribute(DATA_PERMISSION_KEY);
		if (ObjectUtil.isNull(attribute)) {
			request.setAttribute(DATA_PERMISSION_KEY, new HashMap<>());
			attribute = request.getAttribute(DATA_PERMISSION_KEY);
		}
		if (attribute instanceof Map) {
			return (Map<String, Object>) attribute;
		}
		throw new NullPointerException("data permission context type exception");
	}

	/**
	 * 
	 * 合同的数据sql查询
	 * 
	 * @param user     登录的用户
	 * @param dbField  数据库field
	 * @param resource 对应的资源
	 * @return
	 */
	public static String getContractDataPermissionSql(LoginUser user, String dbField, DataPermissionResource resource) {
		StringBuilder sqlString = new StringBuilder();
		String joinStr = " OR ";
		StandardEvaluationContext context = new StandardEvaluationContext();
		context.setBeanResolver(beanResolver);
		DataPermissionHelper.getContext().forEach(context::setVariable);
		context.setVariable("userId", dbField);
		context.setVariable("user", user);

		for (RoleDTO role : user.getRoles()) {
			user.setRoleId(role.getRoleId());
			String resourceP = (String) ReflectUtil.getFieldValue(role, resource.getIndex());
			if (StringUtils.isEmpty(resourceP)) {
				return "";
			} else {
				ContractPermission type = ContractPermission.findCode(resourceP);
				if (ObjectUtil.isNull(type)) {
					throw new ServiceException("角色数据范围异常 => " + resourceP);
				}
				// 全部数据权限直接返回
				if (type == ContractPermission.ALL) {
					return "";
				}
				boolean isSuccess = false;

				// 解析sql模板并填充
				String sql = parser.parseExpression(type.getSqlTemplate(), parserContext).getValue(context,
						String.class);
				sqlString.append(joinStr).append(sql);
				isSuccess = true;

				// 未处理成功则填充兜底方案
				if (!isSuccess) {
					sqlString.append(joinStr).append(type.getElseSql());
				}
			}
		}

		if (StringUtils.isNotBlank(sqlString.toString())) {
			return "(" + sqlString.substring(joinStr.length()) + ")";
		}
		return sqlString.toString();
	}
}
