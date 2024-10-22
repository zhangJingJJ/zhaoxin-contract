package com.ruoyi.notify.handle.enums;

import com.ruoyi.common.utils.StringUtils;

/**
 * 发送消息类型枚举
 * @author: jeecg-boot
 */
public enum SendMsgTypeEnum {

    /**
     * 短信
     */
	SMS("1", "com.ruoyi.notify.handle.impl.SmsSendMsgHandle"),
    /**
     * 邮件
     */
	EMAIL("2", "com.ruoyi.notify.handle.impl.EmailSendMsgHandle"),
    /**
     * 微信
     */
	WX("3","com.ruoyi.notify.handle.impl.WxSendMsgHandle"),
    /**
     * 系统消息
     */
	SYSTEM_MESSAGE("4","com.ruoyi.notify.handle.impl.SystemSendMsgHandle");

	private String type;

	private String implClass;

	private SendMsgTypeEnum(String type, String implClass) {
		this.type = type;
		this.implClass = implClass;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getImplClass() {
		return implClass;
	}

	public void setImplClass(String implClass) {
		this.implClass = implClass;
	}

	public static SendMsgTypeEnum getByType(String type) {
		if (StringUtils.isEmpty(type)) {
			return null;
		}
		for (SendMsgTypeEnum val : values()) {
			if (val.getType().equals(type)) {
				return val;
			}
		}
		return null;
	}
}
