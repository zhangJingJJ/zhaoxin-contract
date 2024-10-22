package com.ruoyi.qywx.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.github.shuaidd.response.addressbook.ExportResultResponse;
import com.github.shuaidd.resquest.addressbook.AddressBookExportRequest;
import com.github.shuaidd.support.WeChatManager;

public class UserAndDeptService {

	@Autowired
	WeChatManager weChatManager;
	/* 通讯录应用 */
	public static final String addressBook = "address-book";

	 /**
   * 部门列表
   */
  public void departmentList() {
     List<?> list = weChatManager.addressBookService().departmentList(null, addressBook);
    // logger.info("{}",list);
  }
/**
* 获取企业微信部门用户信息详情
*/
public void getDepartmentUserDetail(String deptId) {
   weChatManager.addressBookService().getDepartmentUserDetail(108673, true, addressBook);
}

}
