package com.ruoyi.sync.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.dingtalk.api.response.OapiV2DepartmentGetResponse;
import com.dingtalk.api.response.OapiV2DepartmentGetResponse.DeptGetResponse;
import com.dingtalk.api.response.OapiV2DepartmentListsubResponse;
import com.dingtalk.api.response.OapiV2UserListResponse;
import com.dingtalk.api.response.OapiV2UserListResponse.ListUserResponse;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.sync.domain.DingInfo;
import com.ruoyi.sync.domain.DingTalkDeptModel;
import com.ruoyi.sync.domain.SyncUser;
import com.ruoyi.sync.domain.bo.SyncAccountBo;
import com.ruoyi.sync.service.ISyncAccountService;
import com.ruoyi.sync.service.ISyncUserService;
import com.ruoyi.sync.service.SynThirdDingTalkService;
import com.ruoyi.sync.util.JsonUtil;
import com.ruoyi.sync.util.SynDingTalkUtil;
import com.ruoyi.sync.util.SynThirdConsts;
import com.ruoyi.system.domain.SysUserRole;
import com.ruoyi.system.domain.vo.SysUserDeptVo;
import com.ruoyi.system.mapper.SysUserDeptMapper;
import com.ruoyi.system.mapper.SysUserRoleMapper;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.ISysUserService;

import cn.dev33.satoken.secure.BCrypt;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Component
public class SynThirdDingTalkServiceImpl implements SynThirdDingTalkService {
    private final ISyncUserService iSyncUserService;
    private final ISysDeptService sysDeptService;
    private final ISysUserService sysUserService;
    private final SysUserDeptMapper sysUserDeptMapper;
    private final ISyncAccountService syncAccountService;
    @Value("${justauth.type.DINGTALK.client-id:}")
    private String clientId;
    @Value("${justauth.type.DINGTALK.client-secret:}")
    private String clientSecret;
    private final SysUserRoleMapper userRoleMapper;

    @Override
    public DingInfo getDingTalkConfig() {
        // 文档地址
        // https://open.dingtalk.com/document/orgapp/synchronization-between-enterprise-oa-system-and-dingtalk-address-book
        if (StringUtils.isBlank(clientId) || StringUtils.isBlank(clientSecret)) {
            throw new ServiceException("钉钉同步未配置 AppKey/AppSecret，请配置 DINGTALK_CLIENT_ID 和 DINGTALK_CLIENT_SECRET");
        }
        DingInfo info = new DingInfo();
        info.setDingSynAppKey(clientId);
        info.setDingSynAppSecret(clientSecret);
        return info;
    }

    @Override
    public void updateRootDept(DingTalkDeptModel ding) {
        // 更新根节点
        SyncUser user = iSyncUserService.getInfoByThirdObjId(SynThirdConsts.THIRD_TYPE_DING,
            SynThirdConsts.DATA_TYPE_ORG, ding.getDeptId().toString());
        if (user == null || user.getId() == null) {
            iSyncUserService.saveSynThirdInfoEntity(Integer.valueOf(SynThirdConsts.THIRD_TYPE_DING),
                Integer.parseInt(SynThirdConsts.DATA_TYPE_ORG), SynThirdConsts.LOCAL_ROOT_DEPT_ID.toString(),
                ding.getDeptId().toString(), SynThirdConsts.SYN_STATE_OK, "同步成功");
        }
    }

    @Override
    public void createDept(DingTalkDeptModel model) {

        // 查询父节点数据
        SyncUser parentDept = iSyncUserService.getInfoByThirdObjId(SynThirdConsts.THIRD_TYPE_DING,
            SynThirdConsts.DATA_TYPE_ORG, model.getParentId().toString());
        if (parentDept == null || StringUtils.isBlank(parentDept.getSysObjId())) {
            throw new ServiceException("钉钉部门同步失败，未找到父部门映射：" + model.getParentId());
        }

        // 新建本地部门
        SysDept dept = new SysDept();
        dept.setParentId(Long.valueOf(parentDept.getSysObjId()));
        dept.setDeptName(model.getName());
        dept.setDeptCode(model.getName());
        dept.setDeptType("dept");
        dept.setOrderNum(model.getOrder() == null ? 0L : model.getOrder());
        dept.setStatus("0");
        this.sysDeptService.insertDept(dept);

        // 更新同步表
        iSyncUserService.saveSynThirdInfoEntity(Integer.valueOf(SynThirdConsts.THIRD_TYPE_DING),
            Integer.parseInt(SynThirdConsts.DATA_TYPE_ORG), dept.getId().toString(), model.getDeptId().toString(),
            SynThirdConsts.SYN_STATE_OK, "同步成功");
    }

    @Override
    public void updateDept(DingTalkDeptModel model) {
        // 查询父节点数据
        SyncUser parentDept = iSyncUserService.getInfoByThirdObjId(SynThirdConsts.THIRD_TYPE_DING,
            SynThirdConsts.DATA_TYPE_ORG, model.getParentId().toString());
        if (parentDept == null || StringUtils.isBlank(parentDept.getSysObjId())) {
            throw new ServiceException("钉钉部门同步失败，未找到父部门映射：" + model.getParentId());
        }

        // 查询当前部门数据
        SyncUser dept = iSyncUserService.getInfoByThirdObjId(SynThirdConsts.THIRD_TYPE_DING,
            SynThirdConsts.DATA_TYPE_ORG, model.getDeptId().toString());
        if (dept == null || StringUtils.isBlank(dept.getSysObjId())) {
            createDept(model);
            return;
        }

        SysDept sysDept = this.sysDeptService.selectDeptById(Long.valueOf(dept.getSysObjId()));
        if (sysDept == null) {
            sysDept = new SysDept();
            sysDept.setParentId(Long.valueOf(parentDept.getSysObjId()));
            sysDept.setDeptName(model.getName());
            sysDept.setDeptCode(model.getName());
            sysDept.setDeptType("dept");
            sysDept.setOrderNum(model.getOrder() == null ? 0L : model.getOrder());
            sysDept.setStatus("0");
            this.sysDeptService.insertDept(sysDept);
            iSyncUserService.updateSynThirdInfoEntity(dept.getId().toString(),
                Integer.valueOf(SynThirdConsts.THIRD_TYPE_DING), Integer.parseInt(SynThirdConsts.DATA_TYPE_ORG),
                sysDept.getId().toString(), model.getDeptId().toString(), SynThirdConsts.SYN_STATE_OK, "同步成功");
            return;
        }
        sysDept.setDeptName(model.getName());
        sysDept.setDeptCode(model.getName());
        sysDept.setParentId(Long.valueOf(parentDept.getSysObjId()));
        sysDept.setDeptId(Long.valueOf(dept.getSysObjId()));
        sysDept.setOrderNum(model.getOrder() == null ? 0L : model.getOrder());
        this.sysDeptService.updateDept(sysDept);

        // 更新同步表
        iSyncUserService.updateSynThirdInfoEntity(dept.getId().toString(),
            Integer.valueOf(SynThirdConsts.THIRD_TYPE_DING), Integer.parseInt(SynThirdConsts.DATA_TYPE_ORG),
            dept.getSysObjId().toString(), model.getDeptId().toString(), SynThirdConsts.SYN_STATE_OK, "同步成功");

    }

    @Override
    public void deleteDept(String thirdObjId) {
        // 查询当前部门数据
        SyncUser dept = iSyncUserService.getInfoByThirdObjId(SynThirdConsts.THIRD_TYPE_DING,
            SynThirdConsts.DATA_TYPE_ORG, thirdObjId);
        if (dept == null) {
            return;
        }
        if (StringUtils.isNotBlank(dept.getSysObjId())) {
            SysDept sysDept = this.sysDeptService.selectDeptById(Long.valueOf(dept.getSysObjId()));
            if (sysDept != null) {
                sysDept.setStatus("1");
                this.sysDeptService.updateDept(sysDept);
            }
        }

        List<Long> deleteIds = new ArrayList<Long>();
        deleteIds.add(Long.valueOf(dept.getId()));
        this.iSyncUserService.deleteWithValidByIds(deleteIds, true);
    }

    @Override
    public void deleteUser(String thirdObjId) {
        // 将用户移除部门
        SyncUser syncUser = iSyncUserService.getInfoByThirdObjId(SynThirdConsts.THIRD_TYPE_DING,
            SynThirdConsts.DATA_TYPE_USER, thirdObjId);
        if (syncUser == null) {
            return;
        }

        // 禁用用户
        if (StringUtils.isNotBlank(syncUser.getSysObjId())) {
            SysUser user = sysUserService.selectUserById(Long.valueOf(syncUser.getSysObjId()));
            if (user != null) {
                user.setUserId(Long.valueOf(syncUser.getSysObjId()));
                QueryWrapper<SysUserDeptVo> search2 = new QueryWrapper<>();
                search2.eq("u.user_id", user.getUserId());
                List<SysUserDeptVo> depts = sysUserDeptMapper.getListJoinUser(search2);
                Long[] deptIds = depts.stream()
                    .map(SysUserDeptVo::getDeptId)
                    .filter(Objects::nonNull)
                    .distinct()
                    .toArray(Long[]::new);
                if (deptIds.length == 0) {
                    deptIds = new Long[] {SynThirdConsts.LOCAL_ROOT_DEPT_ID};
                }
                user.setDeptIds(deptIds);
                user.setRoleIds(currentRoleIds(user));
                user.setStatus("1");
                this.sysUserService.updateUser(user);
            }
        }

        List<Long> deleteIds = new ArrayList<Long>();
        deleteIds.add(Long.valueOf(syncUser.getId()));
        this.iSyncUserService.deleteWithValidByIds(deleteIds, true);
    }

    @Override
    public void createOrUpdateUser(ListUserResponse dingUserModel, List<SyncUser> allDept) {
        if (dingUserModel == null || StringUtils.isBlank(dingUserModel.getUserid())) {
            throw new ServiceException("钉钉用户同步失败，钉钉用户缺少 userid");
        }

        String thirdUserId = dingUserModel.getUserid();
        String loginName = resolveLoginName(dingUserModel);
        Long[] localDeptIds = resolveLocalDeptIds(dingUserModel.getDeptIdList(), allDept);

        // 查询当前用户数据
        SyncUser syncUser = iSyncUserService.getInfoByThirdObjId(SynThirdConsts.THIRD_TYPE_DING,
            SynThirdConsts.DATA_TYPE_USER, thirdUserId);

        if (syncUser == null) {
            // 判断当前userid下是否已经有用户，如果有则启用
            SysUser user = sysUserService.selectUserByUserName(loginName);
            if (user == null) {
                user = new SysUser();
                user.setRoleIds(new Long[] {SynThirdConsts.ROLE_DEFAULT_ID});
                applyDingUser(user, dingUserModel, loginName, localDeptIds);
                user.setPassword(initPasswordHash());
                user.setPasswordChange("1");
                user.setResetPasswordTime(new Date());
                this.sysUserService.insertUser(user);
            } else {
                user.setRoleIds(roleIdsOrDefault(user));
                applyDingUser(user, dingUserModel, loginName, localDeptIds);
                this.sysUserService.updateUser(user);
            }
            updateDingAccount(dingUserModel, user);

            // 更新同步表
            iSyncUserService.saveSynThirdInfoEntity(Integer.valueOf(SynThirdConsts.THIRD_TYPE_DING),
                Integer.parseInt(SynThirdConsts.DATA_TYPE_USER), user.getUserId().toString(), thirdUserId,
                SynThirdConsts.SYN_STATE_OK, "同步成功");
        } else {
            SysUser user = StringUtils.isBlank(syncUser.getSysObjId())
                ? null : sysUserService.selectUserById(Long.valueOf(syncUser.getSysObjId()));
            if (user == null) {
                user = sysUserService.selectUserByUserName(loginName);
            }
            if (user != null) {
                user.setRoleIds(roleIdsOrDefault(user));
                applyDingUser(user, dingUserModel, loginName, localDeptIds);
                this.sysUserService.updateUser(user);
            } else {
                user = new SysUser();
                user.setRoleIds(new Long[] {SynThirdConsts.ROLE_DEFAULT_ID});
                applyDingUser(user, dingUserModel, loginName, localDeptIds);
                user.setPassword(initPasswordHash());
                user.setPasswordChange("1");
                user.setResetPasswordTime(new Date());
                this.sysUserService.insertUser(user);
            }

            // 更新第三方账号
            updateDingAccount(dingUserModel, user);

            // 更新同步表
            iSyncUserService.updateSynThirdInfoEntity(syncUser.getId().toString(),
                Integer.valueOf(SynThirdConsts.THIRD_TYPE_DING), Integer.parseInt(SynThirdConsts.DATA_TYPE_USER),
                user.getUserId().toString(), thirdUserId, SynThirdConsts.SYN_STATE_OK, "同步成功");
        }
    }

    private Long[] resolveLocalDeptIds(List<Long> dingDeptIds, List<SyncUser> allDept) {
        List<Long> localDeptIds = new ArrayList<>();
        if (dingDeptIds != null && allDept != null) {
            for (Long thirdDeptId : dingDeptIds) {
                if (thirdDeptId == null) {
                    continue;
                }
                for (SyncUser dept : allDept) {
                    if (dept != null && thirdDeptId.toString().equals(dept.getThirdObjId())
                        && StringUtils.isNotBlank(dept.getSysObjId())) {
                        localDeptIds.add(Long.valueOf(dept.getSysObjId()));
                        break;
                    }
                }
            }
        }
        localDeptIds = localDeptIds.stream().filter(Objects::nonNull).distinct().collect(Collectors.toList());
        if (localDeptIds.isEmpty()) {
            localDeptIds.add(SynThirdConsts.LOCAL_ROOT_DEPT_ID);
        }
        return localDeptIds.toArray(new Long[0]);
    }

    private String resolveLoginName(ListUserResponse dingUserModel) {
        if (StringUtils.isNotBlank(dingUserModel.getMobile())) {
            return dingUserModel.getMobile().trim();
        }
        if (StringUtils.isNotBlank(dingUserModel.getUserid())) {
            return dingUserModel.getUserid().trim();
        }
        throw new ServiceException("钉钉用户同步失败，钉钉用户缺少手机号和 userid");
    }

    private void applyDingUser(SysUser user, ListUserResponse dingUserModel, String loginName, Long[] localDeptIds) {
        user.setNickName(StringUtils.isBlank(dingUserModel.getName()) ? loginName : dingUserModel.getName());
        user.setUserName(loginName);
        user.setEmail(dingUserModel.getEmail());
        user.setPhonenumber(dingUserModel.getMobile());
        user.setDeptIds(localDeptIds);
        user.setJobNo(dingUserModel.getJobNumber());
        user.setStatus("0");
    }

    private Long[] currentRoleIds(SysUser user) {
        if (user == null || user.getRoles() == null || user.getRoles().isEmpty()) {
            return new Long[0];
        }
        return user.getRoles().stream()
            .filter(Objects::nonNull)
            .map(SysRole::getRoleId)
            .filter(Objects::nonNull)
            .distinct()
            .toArray(Long[]::new);
    }

    private Long[] roleIdsOrDefault(SysUser user) {
        Long[] roleIds = currentRoleIds(user);
        if (roleIds.length == 0) {
            return new Long[] {SynThirdConsts.ROLE_DEFAULT_ID};
        }
        return roleIds;
    }

    private String initPasswordHash() {
        String initPassword = SpringUtils.getBean(ISysConfigService.class).selectConfigByKey("sys.user.initPassword");
        if (StringUtils.isBlank(initPassword)) {
            initPassword = "123456";
        }
        return BCrypt.hashpw(initPassword);
    }

    private void updateDingAccount(ListUserResponse dingUserModel, SysUser user) {
        if (user == null || StringUtils.isBlank(dingUserModel.getUnionid())) {
            return;
        }
        SyncAccountBo account = new SyncAccountBo();
        account.setThirdId(dingUserModel.getUnionid());
        account.setThirdType(SyncAccountServiceImpl.THIRD_DINGTALK);
        account.setThirdName(StringUtils.isBlank(dingUserModel.getName()) ? user.getNickName() : dingUserModel.getName());
        account.setUserId(user.getUserId().toString());
        syncAccountService.updateThirdAccount(account);
    }

    @Override
    @Transactional
    public void syncDingDeptAndUser(JSONObject tokenObject) {
        List<OapiV2DepartmentListsubResponse.DeptBaseResponse> DingDeptList = new ArrayList<>();

        List<DingTalkDeptModel> DingDeptAllList = new ArrayList<>();
        String access_token = tokenObject.getString("access_token");
        if (StringUtils.isBlank(access_token)) {
            throw new ServiceException("获取钉钉的access_token失败");
        }

        // 获取同步表的信息
        List<SyncUser> synThirdInfoList =
            iSyncUserService.syncThirdInfoByType(SynThirdConsts.THIRD_TYPE_DING, SynThirdConsts.DATA_TYPE_ORG);

        // 获取钉钉上的根目录部门(本系统的组织)
        long departId = SynThirdConsts.DING_ROOT_DEPT_ID;
        JSONObject retMsg = SynDingTalkUtil.getDepartmentInfo(SynThirdConsts.DING_ROOT_DEPT_ID, access_token);
        OapiV2DepartmentGetResponse.DeptGetResponse departmentInfo =
            (OapiV2DepartmentGetResponse.DeptGetResponse)retMsg.get("departmentInfo");
        if (departmentInfo == null) {
            throw new ServiceException("获取钉钉根部门信息失败");
        }
        DingTalkDeptModel model = JsonUtil.getJsonToBean(departmentInfo, DingTalkDeptModel.class);

        // 将根目录同步到表
        this.updateRootDept(model);

        // 获取钉钉上的部门列表
        retMsg = SynDingTalkUtil.getDepartmentList(departId, access_token);
        DingDeptList = (List<OapiV2DepartmentListsubResponse.DeptBaseResponse>)retMsg.get("department");
        if (DingDeptList == null) {
            DingDeptList = new ArrayList<>();
        }
        List<DingTalkDeptModel> dingDeptListVo = JsonUtil.getJsonToList(DingDeptList, DingTalkDeptModel.class);
        if (dingDeptListVo != null) {
            DingDeptAllList.addAll(dingDeptListVo);
        }

        // 根据公司表、同步表进行比较，决定执行创建、还是更新
        // 1.如果同步表中已有id则更新
        // 2.如果同步表中没有id则新建
        for (DingTalkDeptModel dingDeptEntity : DingDeptAllList) {
            if (synThirdInfoList.stream()
                .filter(t -> t.getThirdObjId().equals(String.valueOf(dingDeptEntity.getDeptId()))).count() > 0) {
                // 执行本地更新功能
                this.updateDept(dingDeptEntity);
            } else {
                // 执行本的创建功能
                this.createDept(dingDeptEntity);
            }
        }
        // 添加根节点
        DingDeptAllList.add(model);
        // 从拉取的数据和本地数据对比，不存在的数据删除
        for (SyncUser synThirdInfoEntity : synThirdInfoList) {
            if (synThirdInfoEntity == null || StringUtils.isBlank(synThirdInfoEntity.getThirdObjId())) {
                continue;
            }
            if (DingDeptAllList.stream()
                .filter(t -> String.valueOf(t.getDeptId()).equals(synThirdInfoEntity.getThirdObjId())).count() == 0) {
                // // 执行删除操作
                this.deleteDept(synThirdInfoEntity.getThirdObjId());
            }
        }
        
        /**
         * 上面是同步部门，下面是同步用户
         */
        List<OapiV2UserListResponse.ListUserResponse> dingUserList = new ArrayList<>();
        List<Long> deptIds =
            DingDeptAllList.stream().map(DingTalkDeptModel::getDeptId).distinct().collect(Collectors.toList());

        // 获取钉钉的用户列表
        retMsg = SynDingTalkUtil.getUserDingList(deptIds, access_token);
        dingUserList = (List<OapiV2UserListResponse.ListUserResponse>)retMsg.get("userlist");
        if (dingUserList == null) {
            dingUserList = new ArrayList<>();
        }
        dingUserList = new ArrayList<>(dingUserList.stream()
            .filter(Objects::nonNull)
            .filter(t -> StringUtils.isNotBlank(t.getUserid()))
            .collect(Collectors.toMap(ListUserResponse::getUserid, t -> t, (first, second) -> first, LinkedHashMap::new))
            .values());

        // 获取同步表用户信息
        synThirdInfoList =
            iSyncUserService.syncThirdInfoByType(SynThirdConsts.THIRD_TYPE_DING, SynThirdConsts.DATA_TYPE_USER);

        // 根据同步表、钉钉数据进行比较，判断不存的执行删除
        for (SyncUser synThirdInfoEntity : synThirdInfoList) {
            if (synThirdInfoEntity == null || StringUtils.isBlank(synThirdInfoEntity.getThirdObjId())) {
                continue;
            }
            // 线上不包含中间表的这条记录
            if (dingUserList.stream().filter(t -> t.getUserid().equals(synThirdInfoEntity.getThirdObjId()))
                .count() == 0) {
                // 执行删除此条中间表记录
                this.deleteUser(synThirdInfoEntity.getThirdObjId());
            }
        }

        // 根据同步表、进行比较，决定执行创建、还是更新
        List<SyncUser> allDeptList =
            iSyncUserService.syncThirdInfoByType(SynThirdConsts.THIRD_TYPE_DING, SynThirdConsts.DATA_TYPE_ORG);
        for (OapiV2UserListResponse.ListUserResponse dingUserModel : dingUserList) {
            // 执行创建或者更新用户
            this.createOrUpdateUser(dingUserModel, allDeptList);
        }

        // 根据部门设置的部门负责人，设置系统中的部门负责人
        synThirdInfoList =
            iSyncUserService.syncThirdInfoByType(SynThirdConsts.THIRD_TYPE_DING, SynThirdConsts.DATA_TYPE_USER);
        for (DingTalkDeptModel dingDeptEntity : DingDeptAllList) {
            JSONObject deptObj = SynDingTalkUtil.getDepartmentInfo(dingDeptEntity.getDeptId(), access_token);
            DeptGetResponse deptRes = (DeptGetResponse)deptObj.get("departmentInfo");
            if (deptRes != null) {
                setDeptManager(deptRes, synThirdInfoList, allDeptList);
            }
        }
    }

    public void setDeptManager(DeptGetResponse deptRes, List<SyncUser> syncUsers, List<SyncUser> allDeptList) {
        if (deptRes == null || syncUsers == null || allDeptList == null) {
            return;
        }
        if (deptRes.getDeptManagerUseridList() !=null && deptRes.getDeptManagerUseridList().size() > 0) {
            
            //设置第一个负责人为系统的负责人，
            String userId = deptRes.getDeptManagerUseridList().get(0);
            if (StringUtils.isBlank(userId)) {
                return;
            }
            Map<String, SyncUser> userMap = syncUsers.stream()
                .filter(item -> item != null && StringUtils.isNotBlank(item.getThirdObjId()))
                .collect(Collectors.toMap(item -> item.getThirdObjId(), item -> item, (first, second) -> first));
            Map<String, SyncUser> deptMap = allDeptList.stream()
                .filter(item -> item != null && StringUtils.isNotBlank(item.getThirdObjId()))
                .collect(Collectors.toMap(item -> item.getThirdObjId(), item -> item, (first, second) -> first));
            
            SyncUser syncUser = userMap.get(userId);
            SyncUser syncDept = deptMap.get(deptRes.getDeptId().toString());
            if (syncUser == null || syncDept == null || StringUtils.isBlank(syncUser.getSysObjId())
                || StringUtils.isBlank(syncDept.getSysObjId())) {
                return;
            }
            String systemUserId = syncUser.getSysObjId();
            String systemDeptId = syncDept.getSysObjId();
            SysDept dept = this.sysDeptService.selectDeptById(Long.valueOf(systemDeptId));
            SysUser user = this.sysUserService.selectUserById(Long.valueOf(systemUserId));
            if (dept == null || user == null) {
                return;
            }
            dept.setLeader(systemUserId);
            dept.setLeaderName(user.getNickName());
            this.sysDeptService.updateDept(dept);
            
            //查询用户表，判断当前用户是否有负责人角色，没有的话添加负责人角色。
            List<SysUserRole> roles =
                userRoleMapper.selectList(new LambdaQueryWrapper<SysUserRole>().eq(SysUserRole::getUserId, user.getUserId()));
            // 判断用户有没有部门管理员角色，没有则添加
            boolean hasManagerPer = false;
            for (SysUserRole role : roles) {
               if(role.getRoleId().toString().equals(SynThirdConsts.ROLE_DEPT_MANAGER.toString())){
                   hasManagerPer = true;
               }   
            }
            if(hasManagerPer == false) {
                SysUserRole ur = new SysUserRole();
                ur.setUserId(user.getUserId());
                ur.setRoleId(SynThirdConsts.ROLE_DEPT_MANAGER);
                userRoleMapper.insert(ur);
            }
        }
    }
}
