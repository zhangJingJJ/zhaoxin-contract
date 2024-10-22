package com.ruoyi.wps.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.wps.exception.NotImplementException;
import com.ruoyi.wps.model.ProviderResponseEntity;
import com.ruoyi.wps.model.UserInfo;
import com.ruoyi.wps.service.UserService;

import java.util.List;
import java.util.Objects;

import javax.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("wps-v3")
public class UserController extends ProviderBaseController {

    @Autowired(required = false)
    private UserService userService;

    private UserService getUserServiceOrThrow() {
        if (Objects.isNull(this.userService)) {
            throw new NotImplementException(String.format("request path %s not implement", getRequestPath()));
        }
        return this.userService;
    }

    @RequestMapping(value = "/v3/3rd/users", method = {RequestMethod.GET})
    @ProviderJsonApi
    public ProviderResponseEntity<List<UserInfo>> fetchUsers(@RequestParam("user_ids") List<String> userIds, HttpServletRequest request) {
    	 String token = request.getHeader("X-Weboffice-Token");
 		LoginUser user = LoginHelper.getLoginUserByToken(token);
 		LoginHelper.login(user);
        return ProviderResponseEntity.ok(this.getUserServiceOrThrow().fetchUsers(userIds));
    }
}
