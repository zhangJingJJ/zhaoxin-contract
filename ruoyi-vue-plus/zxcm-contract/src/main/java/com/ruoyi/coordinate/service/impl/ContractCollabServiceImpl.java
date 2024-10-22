package com.ruoyi.coordinate.service.impl;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.conf.util.JsonUtil;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.model.ContractCollaborators;
import com.ruoyi.coordinate.domain.ContractCollab;
import com.ruoyi.coordinate.domain.ContractCollabRecord;
import com.ruoyi.coordinate.domain.ContractCollabUsers;
import com.ruoyi.coordinate.domain.bo.ContractCollabBo;
import com.ruoyi.coordinate.domain.vo.CollabCheckPerson;
import com.ruoyi.coordinate.domain.vo.CollabCheckerVo;
import com.ruoyi.coordinate.domain.vo.ContractCollabUsersVo;
import com.ruoyi.coordinate.domain.vo.ContractCollabVo;
import com.ruoyi.coordinate.enums.CoordinateEnums;
import com.ruoyi.coordinate.mapper.ContractCollabMapper;
import com.ruoyi.coordinate.mapper.ContractCollabRecordMapper;
import com.ruoyi.coordinate.mapper.ContractCollabUsersMapper;
import com.ruoyi.coordinate.service.ICollabCheckerService;
import com.ruoyi.coordinate.service.IContractCollabService;
import com.ruoyi.coordinate.service.IContractCollabUsersService;
import com.ruoyi.notify.util.PushNotifyUtil;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.system.service.ISysUserService;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ContractCollabServiceImpl implements IContractCollabService {

    private final ContractCollabMapper contractCollabMapper;

    private final ContractDraftMapper contractDraftMapper;

    private final ContractCollabRecordMapper contractCollabRecordMapper;

    private final ContractCollabUsersMapper contractCollabUsersMapper;

    private final SysUserMapper sysUserMapper;

    @Autowired
    private final PushNotifyUtil pushNotifyUtil;

    private final ICollabCheckerService collabCheckerService;

    private final IContractCollabUsersService contractCollabUsersService;

    private final ISysUserService sysUserService;

    @Transactional
    public boolean insertByBo(ContractCollabBo bo) {
        // 没有科长和科员的审批了
        // CollabParter parter = collabParterService.selectCollabParter(LoginHelper.getLoginUser().getUserId() + "");
        // if(parter == null) {
        // throw new RuntimeException("当前登录用户" + LoginHelper.getLoginUser().getNickName() + "没有配置协同流程");
        // }
        CollabCheckerVo checkerVo = collabCheckerService.getDefualt();
        if (checkerVo == null) {
            throw new RuntimeException("没有配置通用协同权限");
        }

        ContractCollab contractCollab = BeanUtil.toBean(bo, ContractCollab.class);
        int rows = contractCollabMapper.insert(contractCollab);
        ContractDraft draft = contractDraftMapper.selectById(bo.getContractId());

        List<ContractCollabUsers> users = new ArrayList<>();
        List<CollabCheckPerson> personList = getInitCollabCheck();
        List<String> userIds = new ArrayList<>();
        List<ContractCollaborators> collaborators = new ArrayList<>();
        for (CollabCheckPerson person : personList) {
            ContractCollabUsers user = new ContractCollabUsers();
            user.setContractId(bo.getContractId());
            user.setUserId(person.getId());
            user.setUserName(person.getName());
            user.setByUserId(LoginHelper.getLoginUser().getUserId().toString());
            user.setByUserName(LoginHelper.getLoginUser().getNickName());
            user.setCreateUserId(LoginHelper.getLoginUser().getUserId().toString());
            user.setCreateUserName(LoginHelper.getLoginUser().getNickName());
            user.setDelFlag("0");
            user.setCoorRole(person.getRole());
            user.setMustRole(1);
            user.setChecked(0);
            userIds.add(person.getId());
            users.add(user);

            ContractCollaborators cs = new ContractCollaborators();
            cs.setId(person.getId());
            cs.setName(person.getName());
            // String departId =
            // sysUserService.selectUserById(Long.valueOf(person.getId())).getDeptId().toString();
            cs.setParentId("");
            cs.setType("0");
            collaborators.add(cs);
        }
        contractCollabUsersMapper.insertBatch(users, 20);
        bo.setContractCollaborators(JsonUtil.getObjectToString(collaborators));

        ContractDraft update = getCollaboratorsNames(bo.getContractId(), bo.getContractCollaborators());
        update.setCoordinationStatus("1");//
        contractDraftMapper.updateById(update);
        // 更新日志
        ContractCollabRecord record = new ContractCollabRecord();
        record.setContractId(bo.getContractId());
        record.setUserId(LoginHelper.getLoginUser().getUserId().toString());
        record.setUserName(LoginHelper.getLoginUser().getNickName());
        record.setType(1);
        String name = getCollaborUserNamess(bo.getContractCollaborators());
        record.setRemark("协同人：" + name);
        contractCollabRecordMapper.insert(record);

        // 发送站内消息
        for (String s : userIds) {
            Map<String, String> map = new HashMap<>();
            map.put("user", LoginHelper.getLoginUser().getNickName());
            map.put("date", DateUtil.format(new Date(), "yyyy-MM-dd HH:mm:ss"));
            map.put("contractName", update.getContractName());
            pushNotifyUtil.sendMessage("CONTRACT_ADD_REVIEWER", map, s);
            pushNotifyUtil.sendMessage("CONTRACT_ADD_REVIEWER_SMS", map, s);
        }

        return rows > 0;
    }

    @Transactional
    public String updateUserByBo(ContractCollabBo bo) {
        // 更新合同
        ContractDraft update = getCollaboratorsNames(bo.getContractId(), bo.getContractCollaborators());

        // 验证合同状态，如果不是协同中提示不能修改
        if (!update.getCoordinationStatus().equals(ContractEnums.CoordinationStatusEnums.progess.getIndex())) {
            throw new ServiceException("该合同已结束协同，不能修改协同人");
        }

        contractDraftMapper.updateById(update);
        // 更新人员
        List<ContractCollaborators> list =
            JsonUtil.getJsonToList(bo.getContractCollaborators(), ContractCollaborators.class);
        // 计算需要添加的人员 计算需要删除的人员
        QueryWrapper<ContractCollabUsers> wrapper = Wrappers.query();
        wrapper.eq("contract_id", bo.getContractId());
        List<ContractCollabUsersVo> vos = contractCollabUsersMapper.selectVoList(wrapper, ContractCollabUsersVo.class);
        List<String> existUserIds = vos.stream().map(ContractCollabUsersVo::getUserId).collect(Collectors.toList());// 现在已经存在的用户ID
        List<String> lastUserIds = list.stream().map(ContractCollaborators::getId).collect(Collectors.toList());// 更新的
        //
        List<String> newUserIds = new ArrayList<>();
        newUserIds.addAll(lastUserIds);
        newUserIds.removeAll(existUserIds);// 新增的ID
        //
        List<String> delUserIds = new ArrayList<>();
        delUserIds.addAll(existUserIds);
        delUserIds.removeAll(lastUserIds);// 需要删除的

        // 新增用户
        QueryWrapper<ContractCollab> queryWrapper = Wrappers.query();
        queryWrapper.eq("contract_id", bo.getContractId());
        ContractCollabVo contractCollabVo = contractCollabMapper.selectVoOne(queryWrapper);

        List<ContractCollabUsers> users = new ArrayList<>();
        for (ContractCollaborators s : list) {

            if (newUserIds.contains(s.getId())) {
                ContractCollabUsers user = new ContractCollabUsers();
                // 获取发起人
                SysUser sysUser = sysUserMapper.selectUserByUserName(contractCollabVo.getCreateBy());
                user.setCreateUserId(sysUser.getUserId().toString());
                user.setCreateUserName(sysUser.getNickName());
                user.setContractId(bo.getContractId());
                user.setUserId(s.getId());
                user.setUserName(s.getName());
                user.setByUserId(LoginHelper.getLoginUser().getUserId().toString());
                user.setByUserName(LoginHelper.getLoginUser().getNickName());
                user.setDelFlag("0");
                user.setMustRole(1);
                user.setChecked(0);
                user.setCoorRole(CoordinateEnums.CoorRoleEnums.other.getIndex());
                users.add(user);

                // 发送新增协同人信息
                Map<String, String> map = new HashMap<>();
                map.put("user", LoginHelper.getLoginUser().getNickName());
                map.put("date", DateUtil.format(new Date(), "yyyy-MM-dd HH:mm:ss"));
                map.put("contractName", update.getContractName());
                pushNotifyUtil.sendMessage("CONTRACT_ADD_REVIEWER", map, s.getId());
                pushNotifyUtil.sendMessage("CONTRACT_ADD_REVIEWER_SMS", map, s.getId());
            }
        }
        if (users.size() > 0) {
            contractCollabUsersMapper.insertBatch(users);
        }
        // 删除用户
        for (ContractCollabUsersVo vo : vos) {
            if (delUserIds.contains(vo.getUserId())) {
                contractCollabUsersMapper.deleteById(vo.getId());

                // 发送删除协同人信息
                Map<String, String> map = new HashMap<>();
                map.put("user", LoginHelper.getLoginUser().getNickName());
                map.put("date", DateUtil.format(new Date(), "yyyy-MM-dd HH:mm:ss"));
                map.put("contractName", update.getContractName());
                pushNotifyUtil.sendMessage("CONTRACT_DELETE_REVIEWER", map, vo.getUserId());
                pushNotifyUtil.sendMessage("CONTRACT_DELETE_REVIEWER_SMS", map, vo.getUserId());
            }
        }
        // 更新日志
        ContractCollabRecord record = new ContractCollabRecord();
        record.setContractId(bo.getContractId());
        record.setUserId(LoginHelper.getLoginUser().getUserId().toString());
        record.setUserName(LoginHelper.getLoginUser().getNickName());
        record.setType(8);
        record.setRemark("协同人：" + update.getContractCollaboratorsName());
        contractCollabRecordMapper.insert(record);

        return update.getContractCollaboratorsName();
    }

    private ContractDraft getCollaboratorsNames(String contractId, String contractCollaborators) {
        String name = getCollaborUserNamess(contractCollaborators);
        ContractDraft update = this.contractDraftMapper.selectById(contractId);
        update.setId(contractId);
        update.setContractCollaboratorsName(name);
        update.setContractCollaborators(contractCollaborators);
        return update;
    }

    private String getCollaborUserNamess(String contractCollaborators) {
        List<String> contractCollaboratorsNames = new ArrayList<>();
        List<ContractCollaborators> list = JsonUtil.getJsonToList(contractCollaborators, ContractCollaborators.class);
        Stream.iterate(0, i -> i + 1).limit(list.size()).forEach(index -> {
            contractCollaboratorsNames.add(list.get(index).getName());
        });
        return StringUtils.join(contractCollaboratorsNames, ",");
    }

    private String getCollaborUserIds(String contractCollaborators) {
        List<String> contractCollaboratorsNames = new ArrayList<>();
        List<ContractCollaborators> list = JsonUtil.getJsonToList(contractCollaborators, ContractCollaborators.class);
        Stream.iterate(0, i -> i + 1).limit(list.size()).forEach(index -> {
            contractCollaboratorsNames.add(list.get(index).getId());
        });
        return StringUtils.join(contractCollaboratorsNames, ",");
    }

    @Transactional
    public boolean quitByBo(ContractCollabBo bo) {
        // 退出协同描述
        QueryWrapper<ContractCollab> queryWrapper = Wrappers.query();
        queryWrapper.eq("contract_id", bo.getContractId());
        ContractCollabVo contractCollabVo = contractCollabMapper.selectVoOne(queryWrapper);
        ContractDraft update = this.contractDraftMapper.selectById(bo.getContractId());
        if (!StringUtils.equals(update.getDrafterId().toString(), LoginHelper.getLoginUser().getUserId().toString())) {
            throw new ServiceException("只能发起人结束协同");
        }

        // 验证合同状态，如果合同不处于协同中，提示已结束
        if (!update.getCoordinationStatus().equals(ContractEnums.CoordinationStatusEnums.progess.getIndex())) {
            throw new ServiceException("该合同已结束协同");
        }

        update.setId(bo.getContractId());
        update.setCoordinationStatus("2");
        contractDraftMapper.updateById(update);

        ContractCollab cc = new ContractCollab();
        cc.setId(contractCollabVo.getId());
        cc.setQuitTime(new Timestamp(System.currentTimeMillis()));
        cc.setQuitRemark(bo.getQuitRemark());
        contractCollabMapper.updateById(cc);

        ContractCollabRecord record = new ContractCollabRecord();
        record.setContractId(bo.getContractId());
        record.setUserId(LoginHelper.getLoginUser().getUserId().toString());
        record.setUserName(LoginHelper.getLoginUser().getNickName());
        record.setType(9);
        record.setRemark("");
        return contractCollabRecordMapper.insert(record) > 0;
    }

    public List<ContractCollaborators> getUsers(String contractId) {

        QueryWrapper<ContractCollabUsers> wrapper = Wrappers.query();
        wrapper.eq("contract_id", contractId);
        wrapper.orderByDesc("create_time");
        List<ContractCollabUsersVo> vos = contractCollabUsersMapper.selectVoList(wrapper, ContractCollabUsersVo.class);

        List<ContractCollaborators> list = new ArrayList<>();
        for (ContractCollabUsersVo vo : vos) {
            ContractCollaborators collaborators = new ContractCollaborators();
            collaborators.setName(vo.getUserName());
            collaborators.setId(vo.getUserId());
            collaborators.setCreateTime(vo.getCreateTime());
            if (vo.getChecked() == 1) {
                collaborators.setType("1");
            } else {
                if (vo.getMustRole() == 1) {
                    collaborators.setType("0");
                } else {
                    collaborators.setType("2");
                }
            }
            list.add(collaborators);
        }

        QueryWrapper<ContractCollab> queryWrapper = Wrappers.query();
        queryWrapper.eq("contract_id", contractId);
        ContractCollabVo contractCollabVo = contractCollabMapper.selectVoOne(queryWrapper);
        SysUser sysUser = sysUserMapper.selectUserByUserName(contractCollabVo.getCreateBy());
        if (!StringUtils.equals(sysUser.getUserId().toString(), LoginHelper.getLoginUser().getUserId().toString())) {
            ContractCollaborators cs = new ContractCollaborators();
            cs.setId(sysUser.getUserId().toString());
            cs.setName(sysUser.getNickName() + "(发起人)");
            cs.setParentId("");
            cs.setType("2");
            cs.setCreateTime(contractCollabVo.getCreateTime());
            list.add(cs);
        }
        return list;
    }

    @Transactional
    public void exitByBo(ContractCollabBo bo) {
        ContractDraftVo vo = contractDraftMapper.selectVoById(bo.getContractId());
        String loginUserId = LoginHelper.getLoginUser().getUserId().toString();
        List<ContractCollaborators> list =
            JsonUtil.getJsonToList(vo.getContractCollaborators(), ContractCollaborators.class);
        List<ContractCollaborators> removes = new ArrayList<>();
        for (ContractCollaborators cs : list) {
            if (StringUtils.equals(cs.getId(), loginUserId)) {
                removes.add(cs);
            }
        }
        list.removeAll(removes);
        List<String> contractCollaboratorsNames = new ArrayList<>();
        Stream.iterate(0, i -> i + 1).limit(list.size()).forEach(index -> {
            contractCollaboratorsNames.add(list.get(index).getName());
        });
        ContractDraft update = this.contractDraftMapper.selectById(bo.getContractId());
        update.setId(bo.getContractId());
        update.setContractCollaborators(JsonUtil.getObjectToString(list));
        update.setContractCollaboratorsName(StringUtils.join(contractCollaboratorsNames, ","));
        contractDraftMapper.updateById(update);

        QueryWrapper<ContractCollabUsers> wrapper = Wrappers.query();
        wrapper.eq("contract_id", bo.getContractId());
        List<ContractCollabUsersVo> vos = contractCollabUsersMapper.selectVoList(wrapper, ContractCollabUsersVo.class);
        for (ContractCollabUsersVo usersVo : vos) {
            if (StringUtils.equals(usersVo.getUserId(), loginUserId)) {
                ContractCollabUsers cu = new ContractCollabUsers();
                cu.setId(usersVo.getId());
                cu.setDelFlag("2");
                cu.setExitRemark(bo.getExitRemark());
                cu.setExitTime(new Timestamp(System.currentTimeMillis()));

                contractCollabUsersMapper.updateById(cu);
                contractCollabUsersMapper.deleteById(cu);
            }
        }
        //
        ContractCollabRecord record = new ContractCollabRecord();
        record.setContractId(bo.getContractId());
        record.setUserId(LoginHelper.getLoginUser().getUserId().toString());
        record.setUserName(LoginHelper.getLoginUser().getNickName());
        record.setType(3);
        record.setRemark("退出理由：" + bo.getExitRemark());
        contractCollabRecordMapper.insert(record);

        Map<String, String> map = new HashMap<>();
        map.put("user", LoginHelper.getLoginUser().getNickName());
        map.put("date", DateUtil.format(new Date(), "yyyy-MM-dd HH:mm:ss"));
        map.put("contractName", update.getContractName());
        pushNotifyUtil.sendMessage("CONTRACT_REVIEWER_QUIT", map, vo.getDrafterId());
        pushNotifyUtil.sendMessage("CONTRACT_REVIEWER_QUIT_SMS", map, vo.getDrafterId());
    }

    /**
     * 查询我参与协同的合同，协同中列表
     */
    @Override
    public TableDataInfo<ContractDraftVo> queryCollabingList(ContractDraftBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ContractDraft> lqw = Wrappers.lambdaQuery();
        lqw.eq(ContractDraft::getCoordinationStatus, ContractEnums.CoordinationStatusEnums.progess.getIndex());
        String key = "\"" + LoginHelper.getUserId() + "\"";
        lqw.like(ContractDraft::getContractCollaborators, key);
        if (StringUtils.isNotBlank(bo.getKeyword())) {
            lqw.and(wrapper -> {
                wrapper.like(ContractDraft::getContractName, bo.getKeyword()).or().like(ContractDraft::getContractCode,
                    bo.getKeyword());
            });
        }
        lqw.in(ContractDraft::getContractStatus, ContractEnums.ContractStatusEnums.draft.getIndex(),
            ContractEnums.ContractStatusEnums.audit.getIndex(), ContractEnums.ContractStatusEnums.signing.getIndex(),
            ContractEnums.ContractStatusEnums.signed, ContractEnums.ContractStatusEnums.fulfil);
        Page<ContractDraftVo> result = contractDraftMapper.selectVoPage(pageQuery.build(), lqw);

        List<ContractDraftVo> list = new ArrayList<>();
        if (result.getRecords() != null) {
            for (ContractDraftVo vo : result.getRecords()) {
                vo.setExtForm(null);
                vo.setClauses(null);
                vo.setSubjects(null);

                List<ContractCollaborators> csList =
                    JsonUtil.getJsonToList(vo.getContractCollaborators(), ContractCollaborators.class);
                boolean flag = true;
                for (ContractCollaborators cs : csList) {
                    if (cs.getId().equals(LoginHelper.getUserId())) {
                        if ("0".equals(cs.getType())) {
                            flag = true;
                            break;
                        }
                    }
                }
                if (flag) {
                    list.add(vo);
                }
            }
        }
        result.setRecords(list);
        result.setTotal(list.size());
        return TableDataInfo.build(result);
    }

    public List<CollabCheckPerson> getInitCollabCheck() {
        CollabCheckerVo checkerVo = collabCheckerService.getDefualt();
        List<CollabCheckPerson> list1 =
            parsePerson(CoordinateEnums.CoorRoleEnums.fwclerk, checkerVo.getFwClerkIds(), checkerVo.getFwClerkNames());
        List<CollabCheckPerson> list2 =
            parsePerson(CoordinateEnums.CoorRoleEnums.cwclerk, checkerVo.getCwClerkIds(), checkerVo.getCwClerkNames());
        list1.addAll(list2);
        if (list1.size() == 0) {
            list1 = parsePerson(CoordinateEnums.CoorRoleEnums.fwsector, checkerVo.getFwSectorIds(),
                checkerVo.getFwSectorNames());
        }
        return list1;
    }

    private List<CollabCheckPerson> parsePerson(CoordinateEnums.CoorRoleEnums cre, String ids, String names) {
        String[] idArray = StringUtils.split(ids);
        String[] nameArray = StringUtils.split(names);
        List<CollabCheckPerson> personList = new ArrayList<>();
        for (int i = 0; i < idArray.length; i++) {
            String id = idArray[i];
            String name = nameArray[i];
            CollabCheckPerson person = new CollabCheckPerson(cre.getIndex(), id, name);

            personList.add(person);
        }
        return personList;
    }

    @Override
    @Transactional
    public boolean pass(ContractCollabBo bo) {

        ContractCollabUsersVo vo = contractCollabUsersService.selectByLoginUser(bo.getContractId());
        if (vo == null) {
            throw new RuntimeException("登陆人" + LoginHelper.getLoginUser().getNickName() + "不在协同人列表，无法审批");
        }
        ContractDraft update = this.contractDraftMapper.selectById(bo.getContractId());
        // 更新 审批状态
        ContractCollabUsers uu = contractCollabUsersMapper.selectById(vo.getId());
        uu.setChecked(1);
        uu.setCheckTime(new Timestamp(System.currentTimeMillis()));
        contractCollabUsersMapper.updateById(uu);

        // 推送消息，当前用户完成协同
        Map<String, String> notifymap = new HashMap<>();
        notifymap.put("user", LoginHelper.getLoginUser().getNickName());
        notifymap.put("date", DateUtil.format(new Date(), "yyyy-MM-dd HH:mm:ss"));
        notifymap.put("contractName", update.getContractName());
        pushNotifyUtil.sendMessage("CONTRACT_REVIEWER_SUCCESS", notifymap, update.getDrafterId());
        pushNotifyUtil.sendMessage("CONTRACT_REVIEWER_SUCCESS_SMS", notifymap, update.getDrafterId());

        ContractCollabRecord record = new ContractCollabRecord();
        record.setContractId(bo.getContractId());
        record.setUserId(LoginHelper.getLoginUser().getUserId().toString());
        record.setUserName(LoginHelper.getLoginUser().getNickName());
        record.setType(4);
        record.setRemark(LoginHelper.getLoginUser().getNickName() + "完成审批");
        contractCollabRecordMapper.insert(record);

        QueryWrapper<ContractCollabUsers> wrapper = Wrappers.query();
        wrapper.eq("contract_id", bo.getContractId());
        List<ContractCollabUsersVo> vos = contractCollabUsersMapper.selectVoList(wrapper, ContractCollabUsersVo.class);

        QueryWrapper<ContractCollab> queryWrapper = Wrappers.query();
        queryWrapper.eq("contract_id", bo.getContractId());
        ContractCollabVo contractCollabVo = contractCollabMapper.selectVoOne(queryWrapper);

        // 是否审批完成(本级是否审批完成)
        boolean hasNoPass = false;
        for (ContractCollabUsersVo usersVo : vos) {
            if (usersVo.getChecked() == 0 && usersVo.getMustRole() == 1) {
                hasNoPass = true;
                break;
            }
        }
        if (!hasNoPass) {// 全部审批完毕，获取下个审批
            List<CollabCheckPerson> list = getNextChecker(contractCollabVo.getCreateBy(), vo.getCoorRole());
            if (list.size() == 0) {// 全部审批完成
                ContractCollab cc = new ContractCollab();
                cc.setId(contractCollabVo.getId());
                cc.setQuitTime(new Timestamp(System.currentTimeMillis()));
                cc.setQuitRemark("完成审批");
                contractCollabMapper.updateById(cc);

                ContractCollabRecord record1 = new ContractCollabRecord();
                record1.setContractId(bo.getContractId());
                record1.setUserId(LoginHelper.getLoginUser().getUserId().toString());
                record1.setUserName(LoginHelper.getLoginUser().getNickName());
                record1.setType(9);
                record1.setRemark("完成审批");
                contractCollabRecordMapper.insert(record1);

                update.setCoordinationStatus("2");// 协同关闭
                contractDraftMapper.updateById(update);
            } else {
                // 拉人进群
                List<String> userIds = new ArrayList<>();
                List<ContractCollabUsers> users = new ArrayList<>();
                List<ContractCollaborators> collaborators = new ArrayList<>();
                for (CollabCheckPerson person : list) {
                    ContractCollabUsers user = new ContractCollabUsers();
                    user.setContractId(bo.getContractId());
                    user.setUserId(person.getId());
                    user.setUserName(person.getName());
                    user.setByUserId(LoginHelper.getLoginUser().getUserId().toString());
                    user.setByUserName(LoginHelper.getLoginUser().getNickName());
                    user.setCreateUserId(LoginHelper.getLoginUser().getUserId().toString());
                    user.setCreateUserName(LoginHelper.getLoginUser().getNickName());
                    user.setDelFlag("0");
                    user.setCoorRole(person.getRole());
                    user.setMustRole(1);
                    user.setChecked(0);
                    userIds.add(person.getId());
                    users.add(user);

                    ContractCollaborators cs = new ContractCollaborators();
                    cs.setId(person.getId());
                    cs.setName(person.getName());
                    // String departId = sysUserService.selectUserById(Long.valueOf(person.getId())).getDeptId()
                    // .toString();
                    cs.setParentId("");
                    cs.setType("0");
                    collaborators.add(cs);
                }
                contractCollabUsersMapper.insertBatch(users, 20);

                List<ContractCollaborators> cses =
                    JsonUtil.getJsonToList(update.getContractCollaborators(), ContractCollaborators.class);
                cses.addAll(collaborators);
                update.setContractCollaborators(JsonUtil.getObjectToString(cses));
                update.setContractCollaboratorsName(this.getCollaborUserNamess(update.getContractCollaborators()));
                contractDraftMapper.updateById(update);

                // 发送站内消息
                for (String s : userIds) {
                    Map<String, String> map = new HashMap<>();
                    map.put("user", LoginHelper.getLoginUser().getNickName());
                    map.put("date", DateUtil.format(new Date(), "yyyy-MM-dd HH:mm:ss"));
                    map.put("contractName", update.getContractName());
                    pushNotifyUtil.sendMessage("CONTRACT_ADD_REVIEWER", map, s);
                    pushNotifyUtil.sendMessage("CONTRACT_ADD_REVIEWER_SMS", map, s);
                }
            }
        }

        return false;
    }

    private List<CollabCheckPerson> getNextChecker(String userName, String role) {
        List<CollabCheckPerson> personList = new ArrayList<>();

        CollabCheckerVo checkerVo = collabCheckerService.getDefualt();
        if (StringUtils.equals(role, CoordinateEnums.CoorRoleEnums.fwsector.getIndex())) {// 本级别是法务科长
            return personList;// 全部审批完了
        }

        List<CollabCheckPerson> fwSectorList = new ArrayList<>();
        if (StringUtils.isNotBlank(checkerVo.getFwSectorIds())) {
            List<CollabCheckPerson> list = parsePerson(CoordinateEnums.CoorRoleEnums.fwsector,
                checkerVo.getFwSectorIds(), checkerVo.getFwSectorNames());
            fwSectorList.addAll(list);
        }
        if (StringUtils.equals(role, CoordinateEnums.CoorRoleEnums.fwclerk.getIndex())
            || StringUtils.equals(role, CoordinateEnums.CoorRoleEnums.cwclerk.getIndex())) {// 本级别是专员
            personList.addAll(fwSectorList);
            return personList;// 法务科长
        }
        return personList;
    }

    public void notifyCbMessage(String contractId, String userId) {

        ContractDraftVo contractDraftVo = contractDraftMapper.selectVoById(contractId);

        // 验证合同状态，如果不是协同中提示不能修改
        if (!contractDraftVo.getCoordinationStatus().equals(ContractEnums.CoordinationStatusEnums.progess.getIndex())) {
            throw new ServiceException("该合同已结束协同，无法发起催办");
        }

        Map<String, String> map = new HashMap<>();
        map.put("user", LoginHelper.getLoginUser().getNickName());
        map.put("date", DateUtil.format(new Date(), "yyyy-MM-dd HH:mm:ss"));
        map.put("contractName", contractDraftVo.getContractName());
        map.put("infoType", "审批");
        pushNotifyUtil.sendMessage("CONTRACT_COLLAB_INFO", map, userId);
        pushNotifyUtil.sendMessage("CONTRACT_COLLAB_INFO_SMS", map, userId);
    }

    public boolean getCheckStatus(String contractId) {
        ContractCollabUsersVo vo = contractCollabUsersService.selectByLoginUser(contractId);
        if (vo == null || vo.getMustRole() == 0 || vo.getChecked() == 1) {
            return false;
        }
        return true;
    }
}
