package com.ruoyi.sync.controller;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSONObject;
import com.dingtalk.api.response.OapiUserGetuserinfoResponse;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.sync.domain.DingInfo;
import com.ruoyi.sync.domain.bo.SyncAccountBo;
import com.ruoyi.sync.domain.bo.SyncUserBo;
import com.ruoyi.sync.domain.vo.SyncAccountVo;
import com.ruoyi.sync.domain.vo.SyncUserVo;
import com.ruoyi.sync.service.ISyncAccountService;
import com.ruoyi.sync.service.ISyncUserService;
import com.ruoyi.sync.service.SynThirdDingTalkService;
import com.ruoyi.sync.service.impl.SyncAccountServiceImpl;
import com.ruoyi.sync.util.SymmetricEncryption;
import com.ruoyi.sync.util.SynDingTalkUtil;
import com.ruoyi.sync.util.SynThirdConsts;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.system.service.SysLoginService;
import com.ruoyi.tenant.TenantProperties;
import com.xkcoding.justauth.AuthRequestFactory;

import cn.hutool.core.lang.Console;
import cn.hutool.json.JSONUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.zhyd.oauth.model.AuthCallback;
import me.zhyd.oauth.model.AuthResponse;
import me.zhyd.oauth.model.AuthUser;
import me.zhyd.oauth.request.AuthDingTalkRequest;
import me.zhyd.oauth.request.AuthRequest;
import me.zhyd.oauth.utils.AuthStateUtils;

@Slf4j
@RestController
@RequestMapping("/syncData/oauth")
@ConditionalOnProperty(prefix = "justauth", name = "enabled", havingValue = "true")
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class ThirdAuthController {
    private final AuthRequestFactory factory;
    private final SysLoginService sysLoginService;
    private final ISyncAccountService syncAccountService;
    private final ISyncUserService syncUserService;
    private final ISysUserService sysUserService;
    private final SynThirdDingTalkService synThirdDingTalkService;
    @Value("${justauth.pcSSOUrl:http://localhost/sso}")
    private String pcSSOUrl;
    @Value("${justauth.pcErrorUrl:http://localhost}")
    private String pcErrorUrl;

    @GetMapping
    public List<String> list() {
        return factory.oauthList();
    }
    
    /**
     * 该方法用于推送的钉钉消息，点击跳转到浏览器后的登录。
     * @param request
     * @param response
     * @throws Exception
     */
    @GetMapping("/dingUrlLogin")
    public void login(HttpServletRequest request, HttpServletResponse response) throws Exception {
       String username = request.getParameter("username");
       String openPage = request.getParameter("openPage");
       String busId = request.getParameter("busId");
       
       SymmetricEncryption encryption = new SymmetricEncryption();

       // 解密
       try {
           String result = encryption.decrypt(username);
           SyncUserBo bo = new SyncUserBo();
           bo.setThirdObjId(result);
           bo.setThirdType(SynThirdConsts.THIRD_TYPE_DING);
           bo.setDataType(Long.valueOf(SynThirdConsts.DATA_TYPE_USER));
           List<SyncUserVo> account = syncUserService.queryList(bo);
           if (account.size() == 0) {
               //throw new ServiceException("查询用户信息失败");
               //返回系统首页
               response.sendRedirect(pcErrorUrl);
               return;
           }
           SysUser user = sysUserService.selectUserById(Long.valueOf(account.get(0).getSysObjId()));
           if(user == null) {
               response.sendRedirect(pcErrorUrl);
               //返回首页
               return;
           }
           String loginToken =
               sysLoginService.loginByThird(user.getUserName(), TenantProperties.getInstance().getDefaultTenantId());
           
           if(StringUtils.isNotEmpty(openPage)) {
               if(StringUtils.isEmpty(busId)) {
                   busId = "";
               }
               response.sendRedirect(pcSSOUrl + "?token=" + loginToken+"&openPage="+openPage+"&busId="+busId);
           } else {
               response.sendRedirect(pcSSOUrl + "?token=" + loginToken);
           }
       }catch(Exception e) {
           //解密出错返回错误页面
           response.sendRedirect(pcErrorUrl);
       }
    }

    @GetMapping("/login/{type}")
    public void login(@PathVariable String type, HttpServletResponse response) throws IOException {
        AuthDingTalkRequest authRequest = (AuthDingTalkRequest)factory.get(type);
        response.sendRedirect(authRequest.authorize(AuthStateUtils.createState()));
    }

    @RequestMapping("/{type}/callback")
    public R<Object> login(@PathVariable String type, AuthCallback callback, HttpServletResponse response)
        throws IOException {
        AuthRequest authRequest = factory.get(type);
        AuthResponse result = authRequest.login(callback);
        Console.log(result);
        // 判断用户，实现登录操作
        if (type.equals("dingtalk")) {
            AuthUser authUser = (AuthUser)result.getData();
            SyncAccountBo bo = new SyncAccountBo();
            bo.setThirdId(authUser.getUuid());
            bo.setThirdType(SyncAccountServiceImpl.THIRD_DINGTALK);
            List<SyncAccountVo> account = syncAccountService.queryList(bo);
            if (account.size() == 0) {
                throw new ServiceException("查询用户信息失败");
            }
            SysUser user = sysUserService.selectUserById(Long.valueOf(account.get(0).getUserId()));
            if(user == null) {
                throw new ServiceException("查询用户信息失败");
            }
            String loginToken =
                sysLoginService.loginByThird(user.getUserName(), TenantProperties.getInstance().getDefaultTenantId());
            response.sendRedirect(pcSSOUrl + "?token=" + loginToken);
            return R.ok(loginToken);
        }

        log.info("【response】= {}", JSONUtil.toJsonStr(response));
        return R.ok("");
    }

    @RequestMapping("/dingtalk/mobileLogin")
    public R<Object> mobileLogin(AuthCallback callback, HttpServletResponse response) throws IOException {

        AuthRequest authRequest = factory.get("dingtalk");

        AuthResponse result = authRequest.login(callback);
        DingInfo info = synThirdDingTalkService.getDingTalkConfig();
        JSONObject tokenResult = SynDingTalkUtil.getAccessToken(info.getDingSynAppKey(), info.getDingSynAppSecret());
        String accessToken = tokenResult.getString("access_token");

        OapiUserGetuserinfoResponse userRes = SynDingTalkUtil.getH5LoginUser(callback.getCode(), accessToken);

        // 查询得到当前用户的userId
        // 获得到userId之后应用应该处理应用自身的登录会话管理（session）,避免后续的业务交互（前端到应用服务端）每次都要重新获取用户身份，提升用户体验
        JSONObject object = JSONObject.parseObject(userRes.getBody());

        if(!object.containsKey("result") || !object.getJSONObject("result").containsKey("unionid")) {
            throw new ServiceException("查询用户信息失败");
        }
        
        // 判断用户，实现登录操作
        SyncAccountBo bo = new SyncAccountBo();
        bo.setThirdId(object.getJSONObject("result").getString("unionid"));
        bo.setThirdType(SyncAccountServiceImpl.THIRD_DINGTALK);
        List<SyncAccountVo> account = syncAccountService.queryList(bo);
        if (account.size() == 0) {
            throw new ServiceException("查询用户信息失败");
        }
        SysUser user = sysUserService.selectUserById(Long.valueOf(account.get(0).getUserId()));
        if(user == null) {
            throw new ServiceException("查询用户信息失败");
        }
        String loginToken =
            sysLoginService.loginByThird(user.getUserName(), TenantProperties.getInstance().getDefaultTenantId());
        return R.ok("登录成功", loginToken);
    }
}
