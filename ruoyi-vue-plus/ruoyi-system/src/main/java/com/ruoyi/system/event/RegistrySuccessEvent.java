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
