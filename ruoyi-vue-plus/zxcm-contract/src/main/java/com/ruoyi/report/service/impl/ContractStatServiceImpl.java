package com.ruoyi.report.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.dto.RoleDTO;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.conf.domain.vo.ContactInfo;
import com.ruoyi.conf.util.JsonUtil;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.ContractFulfilTask;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.mapper.ContractDraftStatMapper;
import com.ruoyi.contract.mapper.ContractFulfilTaskMapper;
import com.ruoyi.contract.service.impl.ContractFulfilTaskServiceImpl;
import com.ruoyi.form.domain.vo.FormVo;
import com.ruoyi.report.domain.bo.ContractDraftDetailSign;
import com.ruoyi.report.domain.bo.StatContractParnerBo;
import com.ruoyi.report.domain.bo.TContractCounterpartExBo;
import com.ruoyi.report.domain.vo.ContractBotStatVo;
import com.ruoyi.report.domain.vo.ContractInoutMonthAmountVo;
import com.ruoyi.report.domain.vo.ContractInoutMonthVo;
import com.ruoyi.report.domain.vo.ContractInoutTypeCashVo;
import com.ruoyi.report.domain.vo.ContractInoutTypeVo;
import com.ruoyi.report.domain.vo.ContractMidStatVo;
import com.ruoyi.report.domain.vo.ContractParnterStatVo;
import com.ruoyi.report.domain.vo.ContractTopStatVo;
import com.ruoyi.report.domain.vo.ContractYsAmoutTypeVo;
import com.ruoyi.report.domain.vo.NameAmountInfo;
import com.ruoyi.report.domain.vo.NameAndTypeCountInfo;
import com.ruoyi.report.domain.vo.NameCountInfo;
import com.ruoyi.report.domain.vo.NameMonthInfo;
import com.ruoyi.report.domain.vo.NameMonthVInfo;
import com.ruoyi.report.domain.vo.NameMonthtInfo;
import com.ruoyi.report.domain.vo.NameTotalInfo;
import com.ruoyi.report.domain.vo.StatContractDraftVo;
import com.ruoyi.report.domain.vo.StatContractPartnerVo;
import com.ruoyi.report.service.IContractStatService;
import com.ruoyi.system.mapper.SysUserRoleMapper;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ContractStatServiceImpl implements IContractStatService {

    @Autowired
    private ContractDraftMapper contractDraftMapper;
    @Autowired
    private ContractDraftStatMapper contractDraftStatMapper;

    @Autowired
    private ContractFulfilTaskMapper contractFulfilTaskMapper;

    public void getContractInoutStat(ContractTopStatVo vo, List<Long> dates, boolean isLx) {
        QueryWrapper<ContractDraft> queryWrapper = Wrappers.query();
        queryWrapper.eq("DEL_FLAG", "0");
        queryWrapper.isNotNull("INOUTTYPE");
        if (!isLx) {
            queryWrapper.ne("CONTRACT_STATUS", "0");
        } else {
            queryWrapper.eq("CONTRACT_STATUS", ContractEnums.ContractStatusEnums.fulfil.getIndex());
        }
        if (dates != null && dates.size() == 2) {
            queryWrapper.between("CREATE_TIME", new Date(dates.get(0)), new Date(dates.get(1)));
        }
        List<ContractInoutTypeVo> list = contractDraftStatMapper.statConCountByInouttype(queryWrapper);
        for (ContractInoutTypeVo typeVo : list) {
            if (StringUtils.equals("1", typeVo.getInouttype()) || StringUtils.equals("3", typeVo.getInouttype())) {
                if (isLx) {
                    vo.setTaskInCount(vo.getTaskInCount() + typeVo.getTotal());
                } else {
                    vo.setInCount(vo.getInCount() + typeVo.getTotal());
                }
            }
            if (StringUtils.equals("2", typeVo.getInouttype()) || StringUtils.equals("3", typeVo.getInouttype())) {
                if (isLx) {
                    vo.setTaskOutCount(vo.getTaskOutCount() + typeVo.getTotal());
                } else {
                    vo.setOutCount(vo.getOutCount() + typeVo.getTotal());
                }
            }
        }
    }

    /**
     * 应收或者应付金额，在一段时间内的统计
     * 
     * @param dates
     * @return
     */
    public void getPreContractInoutCash(ContractTopStatVo vo, List<Long> dates) {
        QueryWrapper<ContractFulfilTask> queryWrapper = Wrappers.query();
        queryWrapper.eq("TYPE", "node");
        if (dates != null && dates.size() == 2) {
            queryWrapper.between("DEADLINE", new Date(dates.get(0)), new Date(dates.get(1)));
        }

        // List<ContractInoutcashVo> list = contractFulfilTaskMapper.listContractInoutcash(queryWrapper);
        // for(ContractInoutcashVo typeVo : list) {
        // if(StringUtils.equals("1", typeVo.getInOutCash())) {
        // vo.setPreInAmount(vo.getPreInAmount().add(typeVo.getTotal()));
        // }
        // if(StringUtils.equals("2", typeVo.getInOutCash())) {
        // vo.setPreOutAmount(vo.getPreOutAmount().add(typeVo.getTotal()));
        // }
        // }
    }

    /**
     * 已收或者已付金额，在一段时间内统计
     * 
     * @param vo
     * @param dates
     */
    public void getRealContractInoutCash(ContractTopStatVo vo, List<Long> dates) {
        QueryWrapper<ContractFulfilTask> queryWrapper = Wrappers.query();
        queryWrapper.eq("TYPE", "task");
        if (dates != null && dates.size() == 2) {
            queryWrapper.and(wq -> {
                wq.between("INCOME_TIME", new Date(dates.get(0)), new Date(dates.get(1))).or().between("PAYMENT_TIME",
                    new Date(dates.get(0)), new Date(dates.get(1)));
            });
        }
        // List<ContractRealInoutVo> list = contractFulfilTaskMapper.listRealContractInoutcash(queryWrapper);
        // for(ContractRealInoutVo typeVo : list) {
        // if(StringUtils.equals("1", typeVo.getInOutCash())) {
        // vo.setRealInAmount(vo.getRealInAmount().add(typeVo.getIncomeMoneyTotal()));
        // }
        // if(StringUtils.equals("2", typeVo.getInOutCash())) {
        // vo.setRealOutAmount(vo.getRealOutAmount().add(typeVo.getPaymentMoneyTotal()));
        // }
        // }
    }
    /**
     * 分类型查询合同数量
     */
    public void getContractCountByType(ContractMidStatVo midStatVo, List<FormVo> forms, List<Long> dates,
        ContractDraftBo bo) {
        this.getContractCountByType(midStatVo, forms, dates, bo, null);
    }

    /**
     * 合同数量统计，按照分类统计，在一段时间内
     * 
     * @param midStatVo
     * @param forms
     * @param dates
     * @param bo
     */
    public void getContractCountByType(ContractMidStatVo midStatVo, List<FormVo> forms, List<Long> dates,
        ContractDraftBo bo, Integer dataRoleType) {
        QueryWrapper<ContractDraft> queryWrapper = Wrappers.query();
        queryWrapper.eq("DEL_FLAG", "0");
        // 合同状态是审核成功之后的合同
        List<String> status = new ArrayList<String>();
        status.add(ContractEnums.ContractStatusEnums.fulfil.getIndex());
        status.add(ContractEnums.ContractStatusEnums.suspend.getIndex());
        status.add(ContractEnums.ContractStatusEnums.done.getIndex());
        queryWrapper.in("contract_status", status);

        if (bo != null) {
            queryWrapper.like(StringUtils.isNotBlank(bo.getContractType()), "CONTRACT_TYPE", bo.getContractType());
            queryWrapper.eq(StringUtils.isNotBlank(bo.getDrafterDepartId()), "DRAFTER_DEPART_ID",
                bo.getDrafterDepartId());
        }
        if (dates != null && dates.size() == 2) {
            queryWrapper.between("EFFECTIVE_TIME", new Date(dates.get(0)), new Date(dates.get(1)));
        }
        // List<RoleDTO>roleDTOS=LoginHelper.getLoginUser().getRoles();
        // //找到负责人的id
        // List<Long>mainRoleIds=new ArrayList<>();
        // for(RoleDTO roleDTO:roleDTOS){
        // for(Long roleId:rolesUtil.getMainIds()){
        // if(roleDTO.getRoleId().compareTo(roleId)==0){
        // mainRoleIds.add(roleId);
        // }
        // }
        // }
        // if(mainRoleIds.size()==0){
        // //不是负责人
        // queryWrapper.eq("DRAFTER_ID", LoginHelper.getLoginUser().getUserId());
        // }else{
        // //是负责人，获得负责人下的所有人的id
        // List<String>userIds=userRoleMapper.selectUserIdsByRoleIds(mainRoleIds);
        // queryWrapper.in("DRAFTER_ID", userIds);
        // }
        List<NameAndTypeCountInfo> list = contractDraftStatMapper.statConCountByType(queryWrapper);
        Map<String, Integer> inMap = new HashMap<>();
        Map<String, Integer> outMap = new HashMap<>();
        for (NameAndTypeCountInfo countInfo : list) {
            inMap.putIfAbsent(countInfo.getName(), 0);
            outMap.putIfAbsent(countInfo.getName(), 0);
            if (StringUtils.equals(countInfo.getInouttype(), "1")
                || StringUtils.equals(countInfo.getInouttype(), "3")) {
                inMap.put(countInfo.getName(), inMap.get(countInfo.getName()) + countInfo.getValue());
            } else if (StringUtils.equals(countInfo.getInouttype(), "2")
                || StringUtils.equals(countInfo.getInouttype(), "3")) {
                outMap.put(countInfo.getName(), outMap.get(countInfo.getName()) + countInfo.getValue());
            }
        }
        for (FormVo vo : forms) {
            NameCountInfo info = new NameCountInfo();
            info.setName(vo.getName());
            info.setValue(0);

            NameCountInfo info1 = new NameCountInfo();
            info1.setName(vo.getName());
            info1.setValue(0);

            Iterator<Map.Entry<String, Integer>> it = inMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, Integer> entry = it.next();
                if (entry.getKey().contains(vo.getId().toString())) {
                    info.setValue(info.getValue() + entry.getValue());
                }
            }
            midStatVo.getInCountList().add(info);
            it = outMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, Integer> entry = it.next();
                if (entry.getKey().contains(vo.getId().toString())) {
                    info1.setValue(info1.getValue() + entry.getValue());
                }
            }
            midStatVo.getOutCountList().add(info1);
        }
    }

    @Override
    public void getContractCountByTypeForFw(ContractMidStatVo midStatVo, List<FormVo> forms, List<Long> dates,
        ContractDraftBo bo, Integer dateRoleType) {
        QueryWrapper<ContractDraft> queryWrapper = Wrappers.query();
        queryWrapper.eq("DEL_FLAG", "0");
        if (bo != null) {
            queryWrapper.like(StringUtils.isNotBlank(bo.getContractType()), "CONTRACT_TYPE", bo.getContractType());
            queryWrapper.eq(StringUtils.isNotBlank(bo.getDrafterDepartId()), "DRAFTER_DEPART_ID",
                bo.getDrafterDepartId());
        }
        if (dates != null && dates.size() == 2) {
            queryWrapper.between("CREATE_TIME", new Date(dates.get(0)), new Date(dates.get(1)));
        }

        List<NameAndTypeCountInfo> list = contractDraftStatMapper.statConCountByTypeFw(queryWrapper);
        for (NameAndTypeCountInfo info : list) {
            NameCountInfo nameCountInfo = new NameCountInfo();
            nameCountInfo.setName(info.getName());
            nameCountInfo.setValue(info.getValue());
            midStatVo.getInCountList().add(nameCountInfo);
        }
    }

    /**
     * 分类型查询合同金额
     */
    public void getContractAmountByType(ContractMidStatVo midStatVo, List<FormVo> forms, List<Long> dates,
        ContractDraftBo bo) {
        this.getContractAmountByType(midStatVo, forms, dates, bo, null);
    }

    /**
     * 合同金额统计 应入和应支出金额，按照分类统计，在一段时间内
     * 
     * @param midStatVo
     * @param forms
     * @param dates
     * @param bo
     */
    public void getContractAmountByType(ContractMidStatVo midStatVo, List<FormVo> forms, List<Long> dates,
        ContractDraftBo bo, Integer dataRoleType) {
        QueryWrapper<ContractDraft> queryWrapper = Wrappers.query();
        queryWrapper.eq("DEL_FLAG", "0");
        List<String> status = new ArrayList<String>();
        status.add(ContractEnums.ContractStatusEnums.fulfil.getIndex());
        status.add(ContractEnums.ContractStatusEnums.suspend.getIndex());
        status.add(ContractEnums.ContractStatusEnums.done.getIndex());
        queryWrapper.in("contract_status", status);
        if (bo != null) {
            queryWrapper.like(StringUtils.isNotBlank(bo.getContractType()), "CONTRACT_TYPE", bo.getContractType());
            queryWrapper.eq(StringUtils.isNotBlank(bo.getDrafterDepartId()), "DRAFTER_DEPART_ID",
                bo.getDrafterDepartId());
        }
        if (dates != null && dates.size() == 2) {
            queryWrapper.between("EFFECTIVE_TIME", new Date(dates.get(0)), new Date(dates.get(1)));
        }

        List<ContractInoutTypeCashVo> list = contractDraftStatMapper.listContractInoutcashType(queryWrapper);

        Map<String, BigDecimal> inMap = new HashMap<>();
        Map<String, BigDecimal> outMap = new HashMap<>();
        for (ContractInoutTypeCashVo vo : list) {
            inMap.putIfAbsent(vo.getContractType(), BigDecimal.ZERO);
            outMap.putIfAbsent(vo.getContractType(), BigDecimal.ZERO);
            if (StringUtils.equals(vo.getInOutCash(), "1")) {
                inMap.put(vo.getContractType(), inMap.get(vo.getContractType()).add(vo.getTotal()));
            }
            if (StringUtils.equals(vo.getInOutCash(), "2")) {
                outMap.put(vo.getContractType(), outMap.get(vo.getContractType()).add(vo.getTotal()));
            }
        }
        for (FormVo vo : forms) {
            NameAmountInfo info = new NameAmountInfo();
            info.setName(vo.getName());
            info.setValue(BigDecimal.ZERO);

            NameAmountInfo info1 = new NameAmountInfo();
            info1.setName(vo.getName());
            info1.setValue(BigDecimal.ZERO);

            Iterator<Map.Entry<String, BigDecimal>> it = inMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, BigDecimal> entry = it.next();
                if (entry.getKey().contains(vo.getId().toString())) {
                    info.setValue(info.getValue().add(entry.getValue()));
                }
            }
            midStatVo.getInAmountList().add(info);

            it = outMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, BigDecimal> entry = it.next();
                if (entry.getKey().contains(vo.getId().toString())) {
                    info1.setValue(info1.getValue().add(entry.getValue()));
                }
            }
            midStatVo.getOutAmountList().add(info1);
        }
    }

    @Override
    public void getContractAmountByTypeV2(ContractMidStatVo midStatVo, List<FormVo> forms, List<Long> dates,
        ContractDraftBo bo, Integer dateRoleType) {
        QueryWrapper<ContractDraft> queryWrapper = Wrappers.query();
        queryWrapper.eq("d.DEL_FLAG", "0");
        queryWrapper.eq("t.TYPE", "node");
        if (dates != null && dates.size() == 2) {
            queryWrapper.between("t.DEADLINE", new Date(dates.get(0)), new Date(dates.get(1)));
        }

        List<RoleDTO> roleDTOS = LoginHelper.getLoginUser().getRoles();
        // //找到负责人的id
        // List<Long>mainRoleIds=new ArrayList<>();
        // for(RoleDTO roleDTO:roleDTOS){
        // for(Long roleId:rolesUtil.getMainIds()){
        // if(roleDTO.getRoleId().compareTo(roleId)==0){
        // mainRoleIds.add(roleId);
        // }
        // }
        // }
        // if(mainRoleIds.size()==0){
        // //不是负责人
        // queryWrapper.eq("d.drafterId", LoginHelper.getLoginUser().getUserId());
        // }else{
        // //是负责人，获得负责人下的所有人的id
        // List<String>userIds=userRoleMapper.selectUserIdsByRoleIds(mainRoleIds);
        // queryWrapper.in("d.drafterId", userIds);
        // }
        // List<ContractInoutTypeCashVo> list = contractFulfilTaskMapper.listContractInoutcashTypeV2(queryWrapper);
        //
        // Map<String, BigDecimal> inMap = new HashMap<>();
        // Map<String, BigDecimal> realMap = new HashMap<>();
        // for(ContractInoutTypeCashVo vo : list) {
        // if(vo.getTypeName().equals("node")){
        // if(inMap.get(vo.getContractType())==null){
        // inMap.put(vo.getContractType(), BigDecimal.ZERO);
        // }
        // inMap.put(vo.getContractType(), inMap.get(vo.getContractType()).add(vo.getTotal()));
        // }else{
        // if(realMap.get(vo.getContractType())==null){
        // realMap.put(vo.getContractType(), BigDecimal.ZERO);
        // }
        // realMap.put(vo.getContractType(), realMap.get(vo.getContractType()).add(vo.getTotal()));
        // }
        //
        // }
        // for(String key:inMap.keySet()){
        // NameAmountInfo info=new NameAmountInfo();
        // info.setName(key);
        // info.setValue(inMap.get(key));
        // midStatVo.getInAmountList().add(info);
        //
        // NameAmountInfo infov=new NameAmountInfo();
        // infov.setName(key);
        // infov.setValue(new BigDecimal(0));
        // midStatVo.getInRealAmountList().add(infov);
        // }
        //
        // for(String key:realMap.keySet()){
        // for(NameAmountInfo info:midStatVo.getInRealAmountList()){
        // if(info.getName().equals(key)){
        // info.setValue(realMap.get(key));
        // }
        // }
        // }

    }

    @Override
    public void getContractAmountByTypeV2ForFW(ContractMidStatVo midStatVo, List<FormVo> forms, List<Long> dates,
        ContractDraftBo bo, Integer dateRoleType) {
        QueryWrapper<ContractDraft> queryWrapper = Wrappers.query();
        queryWrapper.eq("d.DEL_FLAG", "0");
        queryWrapper.eq("t.TYPE", "node");
        if (dates != null && dates.size() == 2) {
            queryWrapper.between("t.DEADLINE", new Date(dates.get(0)), new Date(dates.get(1)));
        }
        // List<ContractInoutTypeCashVo> list = contractFulfilTaskMapper.listContractInoutcashTypeV2(queryWrapper);
        //
        // Map<String, BigDecimal> inMap = new HashMap<>();
        // Map<String, BigDecimal> realMap = new HashMap<>();
        // for(ContractInoutTypeCashVo vo : list) {
        // if(vo.getTypeName().equals("node")){
        // if(inMap.get(vo.getContractType())==null){
        // inMap.put(vo.getContractType(), BigDecimal.ZERO);
        // }
        // inMap.put(vo.getContractType(), inMap.get(vo.getContractType()).add(vo.getTotal()));
        // }else{
        // if(realMap.get(vo.getContractType())==null){
        // realMap.put(vo.getContractType(), BigDecimal.ZERO);
        // }
        // realMap.put(vo.getContractType(), realMap.get(vo.getContractType()).add(vo.getTotal()));
        // }
        //
        // }
        // for(String key:inMap.keySet()){
        // NameAmountInfo info=new NameAmountInfo();
        // info.setName(key);
        // info.setValue(inMap.get(key));
        // midStatVo.getInAmountList().add(info);
        //
        // NameAmountInfo infov=new NameAmountInfo();
        // infov.setName(key);
        // infov.setValue(new BigDecimal(0));
        // midStatVo.getInRealAmountList().add(infov);
        // }
        //
        // for(String key:realMap.keySet()){
        // for(NameAmountInfo info:midStatVo.getInRealAmountList()){
        // if(info.getName().equals(key)){
        // info.setValue(realMap.get(key));
        // }
        // }
        // }

    }

    @Autowired
    private SysUserRoleMapper userRoleMapper;

    @Override
    public void getContractAmountByTypeForOutV2(ContractMidStatVo midStatVo, List<FormVo> forms, List<Long> dates,
        ContractDraftBo bo, Integer dateRoleType) {
        QueryWrapper<ContractDraft> queryWrapper = Wrappers.query();
        queryWrapper.eq("d.DEL_FLAG", "0");
        queryWrapper.eq("t.TYPE", "node");
        if (dates != null && dates.size() == 2) {
            queryWrapper.between("t.DEADLINE", new Date(dates.get(0)), new Date(dates.get(1)));
        }

        List<RoleDTO> roleDTOS = LoginHelper.getLoginUser().getRoles();
        // //找到负责人的id
        // List<Long>mainRoleIds=new ArrayList<>();
        // for(RoleDTO roleDTO:roleDTOS){
        // for(Long roleId:rolesUtil.getMainIds()){
        // if(roleDTO.getRoleId().compareTo(roleId)==0){
        // mainRoleIds.add(roleId);
        // }
        // }
        // }
        // if(mainRoleIds.size()==0){
        // //不是负责人
        // queryWrapper.eq("d.drafterId", LoginHelper.getLoginUser().getUserId());
        // }else{
        // //是负责人，获得负责人下的所有人的id
        // List<String>userIds=userRoleMapper.selectUserIdsByRoleIds(mainRoleIds);
        // queryWrapper.in("d.drafterId", userIds);
        // }

        // List<ContractInoutTypeCashVo> list = contractFulfilTaskMapper.listContractoutcashTypeV2(queryWrapper);
        //
        // Map<String, BigDecimal> inMap = new HashMap<>();
        // Map<String, BigDecimal> realMap = new HashMap<>();
        // for(ContractInoutTypeCashVo vo : list) {
        // if(vo.getTypeName().equals("node")){
        // if(inMap.get(vo.getContractType())==null){
        // inMap.put(vo.getContractType(), BigDecimal.ZERO);
        // }
        // inMap.put(vo.getContractType(), inMap.get(vo.getContractType()).add(vo.getTotal()));
        // }else{
        // if(realMap.get(vo.getContractType())==null){
        // realMap.put(vo.getContractType(), BigDecimal.ZERO);
        // }
        // realMap.put(vo.getContractType(), realMap.get(vo.getContractType()).add(vo.getTotal()));
        // }
        //
        // }
        // for(String key:inMap.keySet()){
        // NameAmountInfo info=new NameAmountInfo();
        // info.setName(key);
        // info.setValue(inMap.get(key));
        // midStatVo.getOutAmountList().add(info);
        // NameAmountInfo infov=new NameAmountInfo();
        // infov.setName(key);
        // infov.setValue(new BigDecimal(0));
        // midStatVo.getOutRealAmountList().add(infov);
        // }
        //
        // for(String key:realMap.keySet()){
        // for(NameAmountInfo info:midStatVo.getOutRealAmountList()){
        // if(info.getName().equals(key)){
        // info.setValue(realMap.get(key));
        // }
        // }
        // }
    }

    @Override
    public void getContractAmountByTypeForOutV2ForFw(ContractMidStatVo midStatVo, List<FormVo> forms, List<Long> dates,
        ContractDraftBo bo, Integer dateRoleType) {
        QueryWrapper<ContractDraft> queryWrapper = Wrappers.query();
        queryWrapper.eq("d.DEL_FLAG", "0");
        queryWrapper.eq("t.TYPE", "node");
        if (dates != null && dates.size() == 2) {
            queryWrapper.between("t.DEADLINE", new Date(dates.get(0)), new Date(dates.get(1)));
        }
    }

    /**
     * 按月统计合同数量
     */
    public void getContractCountByMonth(ContractBotStatVo botStatVo, List<String> months, List<Long> dates) {
        QueryWrapper<ContractDraft> queryWrapper = Wrappers.query();
        queryWrapper.eq("DEL_FLAG", "0");
        if (dates != null && dates.size() == 2) {
            queryWrapper.between("CREATE_TIME", new Date(dates.get(0)), new Date(dates.get(1)));
        }
        List<ContractInoutMonthVo> list = contractDraftStatMapper.statConCountByMonth(queryWrapper);
        Map<String, Integer> inMap = new HashMap<>();
        Map<String, Integer> outMap = new HashMap<>();
        for (ContractInoutMonthVo vo : list) {
            inMap.putIfAbsent(vo.getMon(), 0);
            outMap.putIfAbsent(vo.getMon(), 0);
            if (StringUtils.equals(vo.getInouttype(), "1") || StringUtils.equals(vo.getInouttype(), "3")) {
                inMap.put(vo.getMon(), inMap.get(vo.getMon()) + vo.getTotal());
            }
            if (StringUtils.equals(vo.getInouttype(), "2") || StringUtils.equals(vo.getInouttype(), "3")) {
                outMap.put(vo.getMon(), outMap.get(vo.getMon()) + vo.getTotal());
            }
        }
        for (String month : months) {
            NameCountInfo nameCountInfo = new NameCountInfo();
            nameCountInfo.setName(month);
            nameCountInfo.setValue(0);
            if (inMap.get(month) != null) {
                nameCountInfo.setValue(inMap.get(month));
            }
            botStatVo.getInMonthCountList().add(nameCountInfo);

            NameCountInfo nameCountInfo1 = new NameCountInfo();
            nameCountInfo1.setName(month);
            nameCountInfo1.setValue(0);
            if (outMap.get(month) != null) {
                nameCountInfo1.setValue(outMap.get(month));
            }
            botStatVo.getOutMonthCountList().add(nameCountInfo1);
        }
    }
    
    /**
     * 分月统计合同金额
     */
    public void getContractAmountByMonth(ContractBotStatVo botStatVo, List<String> months, List<Long> dates) {
        QueryWrapper<ContractDraft> queryWrapper = Wrappers.query();
        queryWrapper.eq("DEL_FLAG", "0");
        List<String> status = new ArrayList<String>();
        status.add(ContractEnums.ContractStatusEnums.fulfil.getIndex());
        status.add(ContractEnums.ContractStatusEnums.suspend.getIndex());
        status.add(ContractEnums.ContractStatusEnums.done.getIndex());
        queryWrapper.in("CONTRACT_STATUS", status);
        if (dates != null && dates.size() == 2) {
            queryWrapper.between("EFFECTIVE_TIME", new Date(dates.get(0)), new Date(dates.get(1)));
        }
        List<ContractInoutMonthVo> list = contractDraftStatMapper.statConCountByMonth(queryWrapper);
        Map<String, BigDecimal> inMap = new HashMap<>();
        Map<String, BigDecimal> outMap = new HashMap<>();
        for (ContractInoutMonthVo vo : list) {
            inMap.putIfAbsent(vo.getMon(), BigDecimal.ZERO);
            outMap.putIfAbsent(vo.getMon(), BigDecimal.ZERO);
            if (StringUtils.equals(vo.getInouttype(), "1") || StringUtils.equals(vo.getInouttype(), "3")) {
                inMap.put(vo.getMon(), inMap.get(vo.getMon()).add(vo.getAmount()));
            }
            if (StringUtils.equals(vo.getInouttype(), "2") || StringUtils.equals(vo.getInouttype(), "3")) {
                outMap.put(vo.getMon(), outMap.get(vo.getMon()).add(vo.getAmount()));
            }
        }
        for (String month : months) {
            NameAmountInfo nameCountInfo = new NameAmountInfo();
            nameCountInfo.setName(month);
            nameCountInfo.setValue(BigDecimal.ZERO);
            if (inMap.get(month) != null) {
                nameCountInfo.setValue(inMap.get(month));
            }
            botStatVo.getInMonthAmountList().add(nameCountInfo);

            NameAmountInfo nameCountInfo1 = new NameAmountInfo();
            nameCountInfo1.setName(month);
            nameCountInfo1.setValue(BigDecimal.ZERO);
            if (outMap.get(month) != null) {
                nameCountInfo1.setValue(outMap.get(month));
            }
            botStatVo.getOutMonthAmountList().add(nameCountInfo1);
        }
    }
    
    /**
     * 按月统计合同应收金额
     */
    public void getContractYsAmountByMonth(ContractBotStatVo botStatVo, List<String> months, List<Long> dates) {
        QueryWrapper<ContractFulfilTask> queryWrapper = Wrappers.query();
        queryWrapper.eq("d.DEL_FLAG", "0");
        queryWrapper.eq("t.TYPE", "task");
        // queryWrapper.isNotNull("t.INCOME_TIME");
        if (dates != null && dates.size() == 2) {
            queryWrapper.between("t.DEADLINE", new Date(dates.get(0)), new Date(dates.get(1)));
        }
        List<ContractInoutMonthAmountVo> list = contractDraftStatMapper.listContractInoutYsMonth(queryWrapper);
        Map<String, BigDecimal> inMap = new HashMap<>();
        Map<String, BigDecimal> outMap = new HashMap<>();
        for (ContractInoutMonthAmountVo vo : list) {
            inMap.putIfAbsent(vo.getMon(), BigDecimal.ZERO);
            outMap.putIfAbsent(vo.getMon(), BigDecimal.ZERO);
            if (StringUtils.equals(vo.getInouttype(), "1") || StringUtils.equals(vo.getInouttype(), "3")) {
                inMap.put(vo.getMon(), inMap.get(vo.getMon()).add(vo.getTotal()));
            }
            if (StringUtils.equals(vo.getInouttype(), "2") || StringUtils.equals(vo.getInouttype(), "3")) {
                outMap.put(vo.getMon(), outMap.get(vo.getMon()).add(vo.getTotal()));
            }
        }
        for (String month : months) {
            NameAmountInfo nameCountInfo = new NameAmountInfo();
            nameCountInfo.setName(month);
            nameCountInfo.setValue(BigDecimal.ZERO);
            if (inMap.get(month) != null) {
                nameCountInfo.setValue(inMap.get(month));
            }
            botStatVo.getInPreMonthAmountList().add(nameCountInfo);

            NameAmountInfo nameCountInfo1 = new NameAmountInfo();
            nameCountInfo1.setName(month);
            nameCountInfo1.setValue(BigDecimal.ZERO);
            if (outMap.get(month) != null) {
                nameCountInfo1.setValue(outMap.get(month));
            }
            botStatVo.getOutPreMonthAmountList().add(nameCountInfo1);
        }
    }

    /**
     * 按月统计实收金额
     */
    public void getContractRealInAmountByMonth(ContractBotStatVo botStatVo, List<String> months, List<Long> dates) {
        QueryWrapper<ContractFulfilTask> queryWrapper = Wrappers.query();
        queryWrapper.eq("d.DEL_FLAG", "0");
        queryWrapper.eq("t.TYPE", "task");
        queryWrapper.eq("t.IN_OUT_CASH", "1");
        queryWrapper.isNotNull("t.DONE_TIME");
        if (dates != null && dates.size() == 2) {
            queryWrapper.between("t.DONE_TIME", new Date(dates.get(0)), new Date(dates.get(1)));
        }
        List<ContractInoutMonthAmountVo> list = contractDraftStatMapper.listContractOutRealMonth(queryWrapper);
        Map<String, BigDecimal> map = list.stream()
            .collect(Collectors.toMap(ContractInoutMonthAmountVo::getMon, ContractInoutMonthAmountVo::getTotal));

        for (String month : months) {
            NameAmountInfo nameCountInfo = new NameAmountInfo();
            nameCountInfo.setName(month);
            nameCountInfo.setValue(BigDecimal.ZERO);
            if (map.get(month) != null) {
                nameCountInfo.setValue(map.get(month));
            }
            botStatVo.getInRealMonthAmountList().add(nameCountInfo);
        }
    }

    public void getContractRealOutAmountByMonth(ContractBotStatVo botStatVo, List<String> months, List<Long> dates) {
        QueryWrapper<ContractFulfilTask> queryWrapper = Wrappers.query();
        queryWrapper.eq("d.DEL_FLAG", "0");
        queryWrapper.eq("t.TYPE", "task");
        queryWrapper.eq("t.IN_OUT_CASH", "2");
        queryWrapper.isNotNull("t.DONE_TIME");
        if (dates != null && dates.size() == 2) {
            queryWrapper.between("t.DONE_TIME", new Date(dates.get(0)), new Date(dates.get(1)));
        }
        List<ContractInoutMonthAmountVo> list = contractDraftStatMapper.listContractOutRealMonth(queryWrapper);
        Map<String, BigDecimal> map = list.stream()
            .collect(Collectors.toMap(ContractInoutMonthAmountVo::getMon, ContractInoutMonthAmountVo::getTotal));

        for (String month : months) {
            NameAmountInfo nameCountInfo = new NameAmountInfo();
            nameCountInfo.setName(month);
            nameCountInfo.setValue(BigDecimal.ZERO);
            if (map.get(month) != null) {
                nameCountInfo.setValue(map.get(month));
            }
            botStatVo.getOutRealMonthAmountList().add(nameCountInfo);
        }
    }

    /**
     * 合同应收金额和应付金额，按照分类统计，时间段，增加个人权限
     * 
     * @param midStatVo
     * @param forms
     * @param dates
     * @param bo
     * @param dataRoleType null不考虑权限； 1只考虑自己数据
     */
    public void getRealContractAmountByType(ContractMidStatVo midStatVo, List<FormVo> forms, List<Long> dates,
        ContractDraftBo bo, Integer dataRoleType) {
        QueryWrapper<ContractFulfilTask> queryWrapper = Wrappers.query();
        queryWrapper.eq("d.DEL_FLAG", "0");
        queryWrapper.eq("t.TYPE", "task");
        if (bo != null) {
            queryWrapper.like(StringUtils.isNotBlank(bo.getContractType()), "d.CONTRACT_TYPE", bo.getContractType());
            queryWrapper.eq(StringUtils.isNotBlank(bo.getDrafterDepartId()), "d.DRAFTER_DEPART_ID",
                bo.getDrafterDepartId());
        }
        if (dates != null && dates.size() == 2) {
            queryWrapper.and(wrapper -> {
                wrapper.between("t.DONE_TIME", new Date(dates.get(0)), new Date(dates.get(1)));
            });
        }
        // if(dataRoleType != null && dataRoleType == 1) {
        // LoginUser loginUser = LoginHelper.getLoginUser();
        // String key = "\"" + loginUser.getUserId() + "\"";
        // queryWrapper.and(wrapper -> {
        // wrapper.eq("d.CREATE_BY", loginUser.getUsername())
        // .or()
        // .eq("d.DRAFTER_ID", loginUser.getUserId().toString())
        // .or()
        // .like("d.CONTRACT_COLLABORATORS", key);
        // });
        // }
        List<ContractYsAmoutTypeVo> list = contractDraftStatMapper.listContractOutRealType(queryWrapper);
        Map<String, BigDecimal> inMap = new HashMap<>();
        Map<String, BigDecimal> outMap = new HashMap<>();
        for (ContractYsAmoutTypeVo vo : list) {
            inMap.putIfAbsent(vo.getContractType(), BigDecimal.ZERO);
            outMap.putIfAbsent(vo.getContractType(), BigDecimal.ZERO);
            if (StringUtils.equals(vo.getInOutCash(), "1")) {
                inMap.put(vo.getContractType(), inMap.get(vo.getContractType()).add(vo.getIncomeTotal()));
            }
            if (StringUtils.equals(vo.getInOutCash(), "2")) {
                outMap.put(vo.getContractType(), outMap.get(vo.getContractType()).add(vo.getPaymentTotal()));
            }
        }
        for (FormVo vo : forms) {

            NameAmountInfo incomeInfo = new NameAmountInfo();
            incomeInfo.setName(vo.getName());
            incomeInfo.setValue(BigDecimal.ZERO);

            NameAmountInfo paymentInfo = new NameAmountInfo();
            paymentInfo.setName(vo.getName());
            paymentInfo.setValue(BigDecimal.ZERO);

            Iterator<Map.Entry<String, BigDecimal>> iterator = inMap.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry<String, BigDecimal> entry = iterator.next();
                if (entry.getKey().contains(vo.getId().toString())) {
                    incomeInfo.setValue(incomeInfo.getValue().add(entry.getValue()));
                }
            }
            iterator = outMap.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry<String, BigDecimal> entry = iterator.next();
                if (entry.getKey().contains(vo.getId().toString())) {
                    paymentInfo.setValue(paymentInfo.getValue().add(entry.getValue()));
                }
            }
            midStatVo.getInRealAmountList().add(incomeInfo);
            midStatVo.getOutRealAmountList().add(paymentInfo);
        }
    }

    /**
     * 合同应收金额和应付金额，按照分类统计，时间段，增加个人权限
     * 
     * @param midStatVo
     * @param forms
     * @param dates
     * @param bo
     */
    public void getRealContractAmountByType(ContractMidStatVo midStatVo, List<FormVo> forms, List<Long> dates,
        ContractDraftBo bo) {
        this.getRealContractAmountByType(midStatVo, forms, dates, bo, null);
    }

    /**
     * 分状态统计合同数量
     */
    public void getContractCountByStatus(ContractMidStatVo botStatVo, List<Long> dates) {
        List<String> statusList = Arrays.asList(ContractEnums.ContractStatusEnums.fulfil.getIndex(),
            ContractEnums.ContractStatusEnums.suspend.getIndex(), ContractEnums.ContractStatusEnums.done.getIndex());
        List<String> statusNameList = Arrays.asList(ContractEnums.ContractStatusEnums.fulfil.getName(),
            ContractEnums.ContractStatusEnums.suspend.getName(), ContractEnums.ContractStatusEnums.done.getName());
        this.getContractCountByStatus(botStatVo, dates, statusList, statusNameList, null);
    }

    /**
     * 分状态统计合同数量
     */
    public void getContractCountByAllStatus(ContractMidStatVo botStatVo, List<Long> dates, Integer dataRoleType) {
        List<String> statusList = Arrays.asList(ContractEnums.ContractStatusEnums.draft.getIndex(),
            ContractEnums.ContractStatusEnums.canceled.getIndex(), ContractEnums.ContractStatusEnums.audit.getIndex(),
            ContractEnums.ContractStatusEnums.signing.getIndex(), ContractEnums.ContractStatusEnums.signed.getIndex(),
            ContractEnums.ContractStatusEnums.fulfil.getIndex(), ContractEnums.ContractStatusEnums.suspend.getIndex(),
            ContractEnums.ContractStatusEnums.done.getIndex());

        List<String> statusNameList = Arrays.asList(ContractEnums.ContractStatusEnums.draft.getName(),
            ContractEnums.ContractStatusEnums.canceled.getName(), ContractEnums.ContractStatusEnums.audit.getName(),
            ContractEnums.ContractStatusEnums.signing.getName(), ContractEnums.ContractStatusEnums.signed.getName(),
            ContractEnums.ContractStatusEnums.fulfil.getName(), ContractEnums.ContractStatusEnums.suspend.getName(),
            ContractEnums.ContractStatusEnums.done.getName());

        QueryWrapper<ContractDraft> queryWrapper = Wrappers.query();
        queryWrapper.eq("DEL_FLAG", "0");
        queryWrapper.in("CONTRACT_STATUS", statusList);
        if (dates != null && dates.size() == 2) {
            queryWrapper.between("CREATE_TIME", new Date(dates.get(0)), DateUtils.addDays(new Date(dates.get(1)), 1));
        }

        List<RoleDTO> roleDTOS = LoginHelper.getLoginUser().getRoles();
        // //找到负责人的id
        // List<Long>mainRoleIds=new ArrayList<>();
        // for(RoleDTO roleDTO:roleDTOS){
        // for(Long roleId:rolesUtil.getMainIds()){
        // if(roleDTO.getRoleId().compareTo(roleId)==0){
        // mainRoleIds.add(roleId);
        // }
        // }
        // }
        // if(mainRoleIds.size()==0){
        // //不是负责人
        // queryWrapper.eq("DRAFTER_ID", LoginHelper.getLoginUser().getUserId());
        // }else{
        // //是负责人，获得负责人下的所有人的id
        // List<String>userIds=userRoleMapper.selectUserIdsByRoleIds(mainRoleIds);
        // queryWrapper.in("DRAFTER_ID", userIds);
        // }

        List<NameCountInfo> list = contractDraftStatMapper.statContractCountByAllStatusForCaiWu(queryWrapper);
        for (int i = 0; i < statusList.size(); i++) {
            String statusName = statusNameList.get(i);
            String status = statusList.get(i);

            NameCountInfo inInfo = new NameCountInfo();
            inInfo.setName(statusName);
            inInfo.setValue(0);

            for (NameCountInfo info : list) {
                if (StringUtils.equals(info.getName(), status)) {
                    inInfo.setValue(inInfo.getValue() + info.getValue());
                }
            }
            botStatVo.getInCountList().add(inInfo);
        }
        Integer waiteValue = 0;
        for (NameCountInfo info : botStatVo.getInCountList()) {
            if (info.getName().equals("待签署")) {
                waiteValue = info.getValue();
            }
        }
        for (NameCountInfo info : botStatVo.getInCountList()) {
            if (info.getName().equals("审核中")) {
                info.setValue(info.getValue() + waiteValue);
            }
        }
    }

    @Override
    public void getContractCountByAllStatusForFw(ContractMidStatVo botStatVo, List<Long> dates, Integer dataRoleType) {
        List<String> statusList = Arrays.asList(ContractEnums.ContractStatusEnums.draft.getIndex(),
            ContractEnums.ContractStatusEnums.canceled.getIndex(), ContractEnums.ContractStatusEnums.audit.getIndex(),
            ContractEnums.ContractStatusEnums.signing.getIndex(), ContractEnums.ContractStatusEnums.signed.getIndex(),
            ContractEnums.ContractStatusEnums.fulfil.getIndex(), ContractEnums.ContractStatusEnums.suspend.getIndex(),
            ContractEnums.ContractStatusEnums.done.getIndex());

        List<String> statusNameList = Arrays.asList(ContractEnums.ContractStatusEnums.draft.getName(),
            ContractEnums.ContractStatusEnums.canceled.getName(), ContractEnums.ContractStatusEnums.audit.getName(),
            ContractEnums.ContractStatusEnums.signing.getName(), ContractEnums.ContractStatusEnums.signed.getName(),
            ContractEnums.ContractStatusEnums.fulfil.getName(), ContractEnums.ContractStatusEnums.suspend.getName(),
            ContractEnums.ContractStatusEnums.done.getName());
        Map<String, String> nameMap = new HashMap<>();
        nameMap.put(ContractEnums.ContractStatusEnums.draft.getIndex(),
            ContractEnums.ContractStatusEnums.draft.getName());
        nameMap.put(ContractEnums.ContractStatusEnums.canceled.getIndex(),
            ContractEnums.ContractStatusEnums.canceled.getName());
        nameMap.put(ContractEnums.ContractStatusEnums.audit.getIndex(),
            ContractEnums.ContractStatusEnums.audit.getName());
        nameMap.put(ContractEnums.ContractStatusEnums.signing.getIndex(),
            ContractEnums.ContractStatusEnums.signing.getName());
        nameMap.put(ContractEnums.ContractStatusEnums.signed.getIndex(),
            ContractEnums.ContractStatusEnums.signed.getName());
        nameMap.put(ContractEnums.ContractStatusEnums.fulfil.getIndex(),
            ContractEnums.ContractStatusEnums.fulfil.getName());
        nameMap.put(ContractEnums.ContractStatusEnums.suspend.getIndex(),
            ContractEnums.ContractStatusEnums.suspend.getName());
        nameMap.put(ContractEnums.ContractStatusEnums.done.getIndex(),
            ContractEnums.ContractStatusEnums.done.getName());

        QueryWrapper<ContractDraft> queryWrapper = Wrappers.query();
        queryWrapper.eq("DEL_FLAG", "0");
        // queryWrapper.in("CONTRACT_STATUS", statusList);
        if (dates != null && dates.size() == 2) {
            queryWrapper.between("CREATE_TIME", new Date(dates.get(0)), DateUtils.addDays(new Date(dates.get(1)), 1));
        }

        List<NameCountInfo> list = contractDraftStatMapper.statContractCountByAllStatusForCaiWu(queryWrapper);

        for (NameCountInfo countInfo : list) {
            countInfo.setName(nameMap.get(countInfo.getName()));
            botStatVo.getInCountList().add(countInfo);
        }
    }

    /**
     * 分状态统计合同数量
     */
    public void getContractCountByStatus(ContractMidStatVo botStatVo, List<Long> dates, List<String> statusList,
        List<String> statusNameList, Integer dataRoleType) {
        QueryWrapper<ContractDraft> queryWrapper = Wrappers.query();
        queryWrapper.eq("DEL_FLAG", "0");
        queryWrapper.in("CONTRACT_STATUS", statusList);
        if (dates != null && dates.size() == 2) {
            queryWrapper.between("CREATE_TIME", new Date(dates.get(0)), new Date(dates.get(1)));
        }
        if (dataRoleType != null && dataRoleType == 1) {
            LoginUser loginUser = LoginHelper.getLoginUser();
            String key = "\"" + loginUser.getUserId() + "\"";
            queryWrapper.and(wrapper -> {
                wrapper.eq("CREATE_BY", loginUser.getUsername()).or().eq("DRAFTER_ID", loginUser.getUserId().toString())
                    .or().like("CONTRACT_COLLABORATORS", key);
            });
        }
        List<NameAndTypeCountInfo> list = contractDraftStatMapper.statContractCountByStatus(queryWrapper);
        for (int i = 0; i < statusList.size(); i++) {
            String statusName = statusNameList.get(i);
            String status = statusList.get(i);

            NameCountInfo inInfo = new NameCountInfo();
            inInfo.setName(statusName);
            inInfo.setValue(0);

            NameCountInfo outInfo = new NameCountInfo();
            outInfo.setName(statusName);
            outInfo.setValue(0);
            for (NameAndTypeCountInfo info : list) {
                if (StringUtils.equals(info.getName(), status)
                    && (StringUtils.equals(info.getInouttype(), "1") || StringUtils.equals(info.getInouttype(), "3"))) {
                    inInfo.setValue(inInfo.getValue() + info.getValue());
                }
                if (StringUtils.equals(info.getName(), status)
                    && (StringUtils.equals(info.getInouttype(), "2") || StringUtils.equals(info.getInouttype(), "3"))) {
                    outInfo.setValue(outInfo.getValue() + info.getValue());
                }
            }
            botStatVo.getInCountList().add(inInfo);
            botStatVo.getOutCountList().add(outInfo);
        }
    }

    public TableDataInfo<StatContractDraftVo> pageContractDraft(ContractDraftBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ContractDraft> lqw = Wrappers.lambdaQuery();
        lqw.like(com.ruoyi.common.utils.StringUtils.isNotBlank(bo.getContractType()), ContractDraft::getContractType,
            bo.getContractType());
        lqw.eq(com.ruoyi.common.utils.StringUtils.isNotBlank(bo.getDrafterDepartId()),
            ContractDraft::getDrafterDepartId, bo.getDrafterDepartId());
        lqw.like(com.ruoyi.common.utils.StringUtils.isNotBlank(bo.getPartnerNames()), ContractDraft::getPartnerNames,
            bo.getPartnerNames());
        lqw.eq(com.ruoyi.common.utils.StringUtils.isNotBlank(bo.getProjectName()), ContractDraft::getProjectName,
            bo.getProjectName());
        if (StringUtils.equals(bo.getInouttype(), "1")) {
            lqw.eq(ContractDraft::getInouttype, "1");
        } else if (StringUtils.equals(bo.getInouttype(), "2")) {
            lqw.in(ContractDraft::getInouttype, "2");
        }
        lqw.eq(ContractDraft::getDelFlag, "0");
        lqw.ne(ContractDraft::getContractStatus, ContractEnums.ContractStatusEnums.draft.getIndex());
        lqw.orderByDesc(ContractDraft::getUpdateTime);
        Page<ContractDraftVo> result = contractDraftStatMapper.selectVoPage(pageQuery.build(), lqw);

        TableDataInfo<StatContractDraftVo> tableDataInfo = TableDataInfo.build();
        if (result.getRecords().size() > 0) {
            List<String> ids = result.getRecords().stream().map(ContractDraftVo::getId).collect(Collectors.toList());
            LambdaQueryWrapper<ContractFulfilTask> taskQuery = new LambdaQueryWrapper<ContractFulfilTask>();
            taskQuery.in(ContractFulfilTask::getContractId, ids);
            List<ContractFulfilTask> tasks = contractFulfilTaskMapper.selectList(taskQuery);
            tableDataInfo.setTotal(result.getTotal());
            //
            List<StatContractDraftVo> rows = new ArrayList<>();
            for (ContractDraftVo vo : result.getRecords()) {
                StatContractDraftVo statContractDraftVo = BeanUtil.toBean(vo, StatContractDraftVo.class);

                if (StringUtils.isNotBlank(vo.getMerchant())) {
                    ContractDraftDetailSign sign =
                        JsonUtil.getJsonToBean(vo.getMerchant(), ContractDraftDetailSign.class);
                    TContractCounterpartExBo part = sign.getCfs().get(0);
                    List<ContactInfo> contactInfos = JsonUtil.getJsonToList(part.getContacts(), ContactInfo.class);
                    if (contactInfos != null && contactInfos.size() > 0) {
                        statContractDraftVo.setPartnerLinkName(contactInfos.get(0).getName());
                    }
                }

                BigDecimal amount = BigDecimal.ZERO;
                BigDecimal amountReal = BigDecimal.ZERO;
                for (ContractFulfilTask task : tasks) {
                    if (StringUtils.equals(task.getContractId().toString(), vo.getId())
                        && StringUtils.equals(task.getType(), "node")) {
                        if(task.getAmount() != null) {
                            amount = amount.add(new BigDecimal(task.getAmount()));
                        }
                    }
                    if (StringUtils.equals(bo.getInouttype(), "1")) {
                        if (StringUtils.equals(task.getContractId().toString(), vo.getId())
                            && StringUtils.equals(task.getType(), "task")
                            && task.getTaskType().toString().equals(bo.getInouttype())) {
                            // 如果任务已经完成
                            if (task.getTaskStatus().equals(ContractFulfilTaskServiceImpl.STATUS_DONE)) {
                                amountReal = amountReal.add(new BigDecimal(task.getAmount()));
                            }
                        }
                    } else if (StringUtils.equals(bo.getInouttype(), "2")) {
                        if (StringUtils.equals(task.getContractId().toString(), vo.getId())
                            && StringUtils.equals(task.getType(), "task")
                            && task.getTaskType().toString().equals(bo.getInouttype())) {
                            if (task.getTaskStatus().equals(ContractFulfilTaskServiceImpl.STATUS_DONE)) {
                                amountReal = amountReal.add(new BigDecimal(task.getAmount()));
                            }
                        }
                    }
                }
                statContractDraftVo.setPreAmount(amount.toString());
                statContractDraftVo.setRealAmount(amountReal.toString());
                rows.add(statContractDraftVo);
            }
            tableDataInfo.setRows(rows);
        } else {
            tableDataInfo.setTotal(0);
            tableDataInfo.setRows(new ArrayList<>());
        }
        return tableDataInfo;
    }

    /**
     * 通过相对方查询合同信息
     */
    public void listContractByParnter(StatContractPartnerVo svo, StatContractParnerBo bo) {
        QueryWrapper<ContractDraft> queryWrapper = Wrappers.query();
        queryWrapper.eq("d.DEL_FLAG", "0");
        queryWrapper.like(StringUtils.isNotBlank(bo.getContractType()), "d.CONTRACT_TYPE", bo.getContractType());
        queryWrapper.eq(StringUtils.isNotBlank(bo.getCurrency()), "d.CURRENCY", bo.getCurrency());
        queryWrapper.eq(StringUtils.isNotBlank(bo.getDrafterDepartId()), "d.DRAFTER_DEPART_ID",
            bo.getDrafterDepartId());
        queryWrapper.like(StringUtils.isNotBlank(bo.getPartnerNames()), "d.PARTNER_NAMES", bo.getPartnerNames());
        queryWrapper.isNotNull("d.PARTNER_NAMES");
        List<Long> dates = bo.getDates();
        if (dates != null && dates.size() == 2) {
            Date beginDate = new Date(dates.get(0));
            Calendar c = Calendar.getInstance();
            c.setTime(beginDate);
            c.set(Calendar.HOUR_OF_DAY, 0);
            c.set(Calendar.MINUTE, 0);
            c.set(Calendar.SECOND, 0);
            c.set(Calendar.MILLISECOND, 0);

            Date endDate = new Date(dates.get(1));
            Calendar c2 = Calendar.getInstance();
            c2.setTime(endDate);
            c2.set(Calendar.HOUR_OF_DAY, 0);
            c2.set(Calendar.MINUTE, 0);
            c2.set(Calendar.SECOND, 0);
            c2.set(Calendar.MILLISECOND, 0);
            c2.add(Calendar.DAY_OF_YEAR, 1);

            queryWrapper.between("d.CREATE_TIME", c.getTime(), c2.getTime());
        }
        // queryWrapper.eq("t.TYPE", "node");//
        queryWrapper.eq("t.IN_OUT_CASH", "2");// 付款
        List<ContractParnterStatVo> list = contractDraftStatMapper.listContractByParnter(queryWrapper);

        queryWrapper.eq("t.task_status", ContractFulfilTaskServiceImpl.STATUS_DONE);
        List<ContractParnterStatVo> doneList = contractDraftStatMapper.listContractByParnter(queryWrapper);
        HashSet<String> set = new HashSet<>();
        for (ContractParnterStatVo vo : list) {
            set.add(vo.getPartnerNames());
        }
        for (String partner : set) {

            NameAmountInfo info = new NameAmountInfo();
            info.setName(partner);
            info.setValue(BigDecimal.ZERO);

            for (ContractParnterStatVo vo : list) {
                if (StringUtils.equals(vo.getType(), "task")
                    && StringUtils.equals(info.getName(), vo.getPartnerNames())) {
                    if (vo.getTotal() != null) {
                        info.setValue(info.getValue().add(vo.getTotal()));
                    }
                }
            }

            NameAmountInfo info1 = new NameAmountInfo();
            info1.setName(partner);
            info1.setValue(BigDecimal.ZERO);

            for (ContractParnterStatVo vo : doneList) {
                if (StringUtils.equals(vo.getType(), "task")
                    && StringUtils.equals(info.getName(), vo.getPartnerNames())) {
                    info1.setValue(info1.getValue().add(vo.getTotal()));
                }
            }
            svo.getOutRealAmountList().add(info1);
            svo.getOutAmountList().add(info);

            NameAmountInfo info2 = new NameAmountInfo();
            info2.setName(partner);
            info2.setValue(info.getValue().subtract(info1.getValue()));
            svo.getOutRetainAmountList().add(info2);
        }
    }

    /**
     * 分部门统计合同数量
     */
    public void getContractCountByDepart(ContractMidStatVo botStatVo, List<Long> dates, Integer dateRoleType) {
        QueryWrapper<ContractDraft> queryWrapper = Wrappers.query();
        queryWrapper.eq("DEL_FLAG", "0");
        if (dates != null && dates.size() == 2) {
            queryWrapper.between("CREATE_TIME", new Date(dates.get(0)), new Date(dates.get(1)));
        }
        List<RoleDTO> roleDTOS = LoginHelper.getLoginUser().getRoles();
        // 找到负责人的id
        List<Long> mainRoleIds = new ArrayList<>();
        // for(RoleDTO roleDTO:roleDTOS){
        // for(Long roleId:rolesUtil.getMainIds()){
        // if(roleDTO.getRoleId().compareTo(roleId)==0){
        // mainRoleIds.add(roleId);
        // }
        // }
        // }
        // if(mainRoleIds.size()==0){
        // //不是负责人
        // queryWrapper.eq("DRAFTER_ID", LoginHelper.getLoginUser().getUserId());
        // }else{
        // //是负责人，获得负责人下的所有人的id
        // List<String>userIds=userRoleMapper.selectUserIdsByRoleIds(mainRoleIds);
        // queryWrapper.in("DRAFTER_ID", userIds);
        // }
        List<NameCountInfo> list = contractDraftStatMapper.statContractCountByDepart(queryWrapper);
        botStatVo.setInCountList(list);
    }

    @Override
    public void getContractCountByDepartForFw(ContractMidStatVo botStatVo, List<Long> dates, Integer dateRoleType) {
        QueryWrapper<ContractDraft> queryWrapper = Wrappers.query();
        queryWrapper.eq("DEL_FLAG", "0");
        if (dates != null && dates.size() == 2) {
            queryWrapper.between("CREATE_TIME", new Date(dates.get(0)), DateUtils.addDays(new Date(dates.get(1)), 1));
        }

        List<NameCountInfo> list = contractDraftStatMapper.statContractCountByDepart(queryWrapper);
        botStatVo.setInCountList(list);
    }

    @Override
    public JSONObject getStat1() {
        List<Long> dates = new ArrayList<>();
        QueryWrapper<ContractDraft> queryWrapper = Wrappers.query();
        queryWrapper.eq("d.DEL_FLAG", "0");
        if (dates != null && dates.size() == 2) {
            queryWrapper.between("d.CREATE_TIME", new Date(dates.get(0)), DateUtils.addDays(new Date(dates.get(1)), 1));
        }
        queryWrapper.eq("t.IN_OUT_CASH", "1");
        queryWrapper.eq("t.type", "node");
        List<NameCountInfo> item1 = contractDraftStatMapper.statContractParamV11(queryWrapper);

        // where t.IN_OUT_CASH=1 and t.type='node'

        QueryWrapper<ContractDraft> queryWrapper2 = Wrappers.query();
        queryWrapper2.eq("d.DEL_FLAG", "0");
        if (dates != null && dates.size() == 2) {
            queryWrapper2.between("d.CREATE_TIME", new Date(dates.get(0)),
                DateUtils.addDays(new Date(dates.get(1)), 1));
        }
        queryWrapper2.eq("t.IN_OUT_CASH", "1");
        queryWrapper2.eq("t.type", "node");
        List<NameTotalInfo> item2 = contractDraftStatMapper.statContractParamV12(queryWrapper2);

        QueryWrapper<ContractDraft> queryWrapper3 = Wrappers.query();
        queryWrapper3.eq("d.DEL_FLAG", "0");
        if (dates != null && dates.size() == 2) {
            queryWrapper3.between("d.CREATE_TIME", new Date(dates.get(0)),
                DateUtils.addDays(new Date(dates.get(1)), 1));
        }
        queryWrapper3.eq("t.IN_OUT_CASH", "2");
        queryWrapper3.eq("t.type", "node");
        List<NameCountInfo> item3 = contractDraftStatMapper.statContractParamV13(queryWrapper3);

        QueryWrapper<ContractDraft> queryWrapper4 = Wrappers.query();
        queryWrapper4.eq("d.DEL_FLAG", "0");
        if (dates != null && dates.size() == 2) {
            queryWrapper4.between("d.CREATE_TIME", new Date(dates.get(0)),
                DateUtils.addDays(new Date(dates.get(1)), 1));
        }
        queryWrapper4.eq("t.IN_OUT_CASH", "2");
        queryWrapper4.eq("t.type", "node");
        List<NameTotalInfo> item4 = contractDraftStatMapper.statContractParamV14(queryWrapper4);

        QueryWrapper<ContractDraft> queryWrapper5 = Wrappers.query();
        queryWrapper5.eq("d.DEL_FLAG", "0");
        if (dates != null && dates.size() == 2) {
            queryWrapper5.between("d.CREATE_TIME", new Date(dates.get(0)),
                DateUtils.addDays(new Date(dates.get(1)), 1));
        }
        queryWrapper5.eq("t.IN_OUT_CASH", "1");
        queryWrapper5.eq("t.type", "node");
        List<NameMonthVInfo> item5 = contractDraftStatMapper.statContractParamV15(queryWrapper5);

        QueryWrapper<ContractDraft> queryWrapper6 = Wrappers.query();
        queryWrapper6.eq("d.DEL_FLAG", "0");
        if (dates != null && dates.size() == 2) {
            queryWrapper6.between("d.CREATE_TIME", new Date(dates.get(0)),
                DateUtils.addDays(new Date(dates.get(1)), 1));
        }
        queryWrapper6.eq("t.IN_OUT_CASH", "2");
        queryWrapper6.eq("t.type", "node");
        List<NameMonthVInfo> item6 = contractDraftStatMapper.statContractParamV16(queryWrapper6);

        QueryWrapper<ContractDraft> queryWrapper7 = Wrappers.query();
        queryWrapper7.eq("d.DEL_FLAG", "0");
        if (dates != null && dates.size() == 2) {
            queryWrapper7.between("d.CREATE_TIME", new Date(dates.get(0)),
                DateUtils.addDays(new Date(dates.get(1)), 1));
        }
        queryWrapper7.eq("t.IN_OUT_CASH", "1");
        queryWrapper7.eq("t.type", "node");
        List<NameMonthInfo> item7 = contractDraftStatMapper.statContractParamV17(queryWrapper7);

        QueryWrapper<ContractDraft> queryWrapper8 = Wrappers.query();
        queryWrapper8.eq("d.DEL_FLAG", "0");
        if (dates != null && dates.size() == 2) {
            queryWrapper8.between("d.CREATE_TIME", new Date(dates.get(0)),
                DateUtils.addDays(new Date(dates.get(1)), 1));
        }
        queryWrapper8.eq("t.IN_OUT_CASH", "2");
        queryWrapper8.eq("t.type", "node");

        List<NameMonthInfo> item8 = contractDraftStatMapper.statContractParamV18(queryWrapper8);
        JSONObject object = new JSONObject();
        object.put("item1", item1);
        object.put("item2", item2);
        object.put("item3", item3);
        object.put("item4", item4);
        object.put("item5", item5);
        object.put("item6", item6);
        object.put("item7", item7);
        object.put("item8", item8);
        return object;
    }

    @Override
    public JSONObject getStat2(Integer type, List<Long> dates) {
        QueryWrapper<ContractDraft> queryWrapper = Wrappers.query();
        queryWrapper.eq("d.DEL_FLAG", "0");
        if (dates != null && dates.size() == 2) {
            queryWrapper.between("d.CREATE_TIME", new Date(dates.get(0)), DateUtils.addDays(new Date(dates.get(1)), 1));
        }
        JSONObject object = new JSONObject();
        switch (type) {
            case 1:
                List<NameCountInfo> item1 = contractDraftStatMapper.statContractParamV21(queryWrapper);
                object.put("item", item1);
                return object;
            case 2:
                List<NameTotalInfo> item2 = contractDraftStatMapper.statContractParamV22(queryWrapper);
                object.put("item", item2);
                return object;
            case 3:
                List<NameTotalInfo> item3 = contractDraftStatMapper.statContractParamV23(queryWrapper);
                object.put("item", item3);
                return object;
            case 4:
                List<NameMonthtInfo> item4 = contractDraftStatMapper.statContractParamV24(queryWrapper);
                object.put("item", item4);
                return object;
            case 5:
                List<NameCountInfo> item5 = contractDraftStatMapper.statContractParamV25(queryWrapper);
                for (NameCountInfo info : item5) {
                    if (info.getName().equals("0")) {
                        info.setName("拟定中");
                    } else if (info.getName().equals("2")) {
                        info.setName("已作废");
                    } else if (info.getName().equals("3")) {
                        info.setName("审核中");
                    } else if (info.getName().equals("4")) {
                        info.setName("待签署");
                    } else if (info.getName().equals("5")) {
                        info.setName("已签署");
                    } else if (info.getName().equals("6")) {
                        info.setName("履约中");
                    } else if (info.getName().equals("7")) {
                        info.setName("中止");
                    } else if (info.getName().equals("8")) {
                        info.setName("已结束");
                    }
                }
                object.put("item", item5);
                return object;
        }
        return object;
    }

    @Override
    public JSONObject getStat3(Integer type, List<Long> dates) {
        QueryWrapper<ContractDraft> queryWrapper = Wrappers.query();
        queryWrapper.eq("d.DEL_FLAG", "0");
        if (dates != null && dates.size() == 2) {
            queryWrapper.between("d.CREATE_TIME", new Date(dates.get(0)), DateUtils.addDays(new Date(dates.get(1)), 1));
        }
        JSONObject object = new JSONObject();
        switch (type) {
            case 1:
                List<NameCountInfo> item1 = contractDraftStatMapper.statContractParamV31(queryWrapper);
                object.put("item", item1);
                return object;
            case 2:
                List<NameTotalInfo> item2 = contractDraftStatMapper.statContractParamV32(queryWrapper);
                object.put("item", item2);
                return object;
            case 3:
                List<NameTotalInfo> item3 = contractDraftStatMapper.statContractParamV33(queryWrapper);
                object.put("item", item3);
                return object;

            case 4:
                List<NameMonthtInfo> item4 = contractDraftStatMapper.statContractParamV34(queryWrapper);
                object.put("item", item4);
                return object;
            case 5:
                List<NameCountInfo> item5 = contractDraftStatMapper.statContractParamV35(queryWrapper);
                for (NameCountInfo info : item5) {
                    if (info.getName().equals("0")) {
                        info.setName("拟定中");
                    } else if (info.getName().equals("2")) {
                        info.setName("已作废");
                    } else if (info.getName().equals("3")) {
                        info.setName("审核中");
                    } else if (info.getName().equals("4")) {
                        info.setName("待签署");
                    } else if (info.getName().equals("5")) {
                        info.setName("已签署");
                    } else if (info.getName().equals("6")) {
                        info.setName("履约中");
                    } else if (info.getName().equals("7")) {
                        info.setName("中止");
                    } else if (info.getName().equals("8")) {
                        info.setName("已结束");
                    }
                }
                object.put("item", item5);
                return object;
        }
        return object;

    }

}
