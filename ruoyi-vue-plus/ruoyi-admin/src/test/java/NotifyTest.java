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

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.ruoyi.RuoYiApplication;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.notify.util.PushNotifyUtil;

@SpringBootTest(classes=RuoYiApplication.class)
@Tag("integration")
public class NotifyTest {

	@Autowired
	private PushNotifyUtil pushNotifyUtil;
//	//发送消息
	@Test
	public void sendMessage() {
		LoginHelper.setIsNoLogin();
		//【系统通知】相对方【${partnerName}】的资质文件【${certificate}】将在【${date}】到期，请及时更新资质文件。
		Map<String,String> map = new HashMap<String,String>();
		map.put("partnerName", "AA科技有限公司");
		map.put("date", "2022-08-01");
		map.put("certificate", "某某资质证书");
		pushNotifyUtil.sendMessage("CERTIFICATE_END_EMAIL", map, "1");
	}
	
//	//发送邮件消息
//	@Test
//	public void sendEmailMessage() {
//		LoginHelper.setIsNoLogin();
//		Map<String,String> map = new HashMap<String,String>();
//		map.put("user", "张老三");
//		map.put("date", "2022-01-01");
//		map.put("contractName", "电动车采购合同");
//		pushNotifyUtil.sendMessage("2", "CONTRACT_REVIEWER_OPEN_AUTH", map, "admin@zhaoxinms.com");
//	}
	
//	//发送企业微信消息
//	public void sendEmailMessage() {
//		LoginHelper.setIsNoLogin();
//		Map<String,String> map = new HashMap<String,String>();
//		map.put("user", "张老三");
//		map.put("date", "2022-01-01");
//		map.put("contractName", "电动车采购合同");
//		pushNotifyUtil.sendMessage("2", "CONTRACT_REVIEWER_OPEN_AUTH", map, "admin@zhaoxinms.com");
//	}
}
