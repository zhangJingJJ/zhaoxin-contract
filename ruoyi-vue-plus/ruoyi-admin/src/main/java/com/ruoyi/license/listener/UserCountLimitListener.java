package com.ruoyi.license.listener;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.core.ex.CommonException;
import com.ruoyi.core.model.LicenseExtraParam;
import com.ruoyi.core.model.LicenseResult;
import com.ruoyi.core.model.LicenseVerifyManager;
import com.ruoyi.core.result.ResultCode;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.verify.config.LicenseVerifyProperties;
import com.ruoyi.verify.listener.ACustomVerifyListener;

@Component
public class UserCountLimitListener extends ACustomVerifyListener {

    /**单例Bean,这个静态变量会缓存证书中最大用户注册数的*/
    public static Long registerAmount = 0L;
    @Autowired
    private SysUserMapper sysUserMapper;
    @Autowired
    private LicenseVerifyProperties properties;
    

    @Override
    public boolean verify(LicenseExtraParam licenseExtra) throws CommonException {
        registerAmount = licenseExtra.getRegisterAmount();
        LambdaQueryWrapper<SysUser> user = new LambdaQueryWrapper<SysUser>();
        user.eq(SysUser::getDelFlag, "0");
        long count = sysUserMapper.countUserInALlTenant(user);
        if(count>registerAmount){
            throw new CommonException(ResultCode.FAIL,"系统当前用户数超过最大用户注册限制数【"+registerAmount+"】");
        }
        return true;
    }
    
    public boolean addUserCheck() throws CommonException {
      	 LambdaQueryWrapper<SysUser> queryUser = new LambdaQueryWrapper<SysUser>();
    	 queryUser.eq(SysUser::getDelFlag, "0");
    	 queryUser.eq(SysUser::getStatus, "0");
         long count = sysUserMapper.countUserInALlTenant(queryUser);
         LicenseVerifyManager licenseVerifyManager = new LicenseVerifyManager();
         /** 1、校验证书是否有效 */
         LicenseResult verifyResult = licenseVerifyManager.verify(properties.getVerifyParam());
         if(!verifyResult.getResult()){
             throw  new CommonException(verifyResult.getMessage());
         }
         LicenseExtraParam licenseCheck = (LicenseExtraParam) verifyResult.getContent().getExtra();
         if(count>licenseCheck.getRegisterAmount()){
             throw new CommonException(ResultCode.FAIL,"系统当前用户数超过最大用户注册限制数【"+licenseCheck.getRegisterAmount()+"】");
         }
         return true;
    }
}
