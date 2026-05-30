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

package com.ruoyi.system.event;

import org.springframework.context.ApplicationEvent;

import com.ruoyi.common.core.domain.entity.SysUser;

/**
 * 注册成功事件
 */
public class RegistrySuccessEvent extends ApplicationEvent {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	/**
     * 用户信息
     */
    private SysUser userInfo;
    private String password;
 
    public RegistrySuccessEvent(Object source) {
        super(source);
    }
 
    public RegistrySuccessEvent(Object source, SysUser userInfo) {
        super(source);
        this.userInfo = userInfo;
    }
    
    public RegistrySuccessEvent(Object source, SysUser userInfo, String password) {
        super(source);
        this.userInfo = userInfo;
        this.password = password;
    }

	public SysUser getUserInfo() {
		return userInfo;
	}

	public void setUserInfo(SysUser userInfo) {
		this.userInfo = userInfo;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}
