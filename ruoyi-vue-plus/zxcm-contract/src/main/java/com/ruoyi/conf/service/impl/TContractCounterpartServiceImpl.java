package com.ruoyi.conf.service.impl;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.conf.domain.TContractCounterpart;
import com.ruoyi.conf.domain.bo.TContractCounterpartBo;
import com.ruoyi.conf.domain.vo.TContractCounterpartVo;
import com.ruoyi.conf.mapper.ConfArchivesMapper;
import com.ruoyi.conf.mapper.TContractCounterpartMapper;
import com.ruoyi.conf.service.ITContractCounterpartService;
import com.ruoyi.framework.event.DataDeleteEvent;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.util.compare.CompareUtils;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import lombok.RequiredArgsConstructor;

/**
 * 相对方Service业务层处理
 *
 * @author xiaolei
 * @date 2022-07-18
 */
@RequiredArgsConstructor
@Service
public class TContractCounterpartServiceImpl implements ITContractCounterpartService {

    private final TContractCounterpartMapper baseMapper;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    @Autowired
    private ConfArchivesMapper confArchivesMapper;
    @Value("${tianyancha.url}")
    private String tianyanchaUrl;
    private String tianyanchaToken;

    /**
     * 查询相对方
     */
    @Override
    public TContractCounterpartVo queryById(String id) {
        TContractCounterpartVo vo = baseMapper.selectVoById(id);
        return vo;
    }

    /**
     * 查询相对方列表
     */
    @Override
    public TableDataInfo<TContractCounterpartVo> queryPageList(TContractCounterpartBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TContractCounterpart> lqw = buildQueryWrapper(bo);
        Page<TContractCounterpartVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询相对方列表
     */
    @Override
    public TableDataInfo<TContractCounterpartVo> queryPermissionPageList(TContractCounterpartBo bo,
        PageQuery pageQuery) {
        LambdaQueryWrapper<TContractCounterpart> lqw = buildQueryWrapper(bo);
        Page<TContractCounterpartVo> result = baseMapper.selectPagePartnerByPermission(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询相对方列表
     */
    @Override
    public List<TContractCounterpartVo> queryListWithPermission(TContractCounterpartBo bo) {
        QueryWrapper<TContractCounterpart> qw = Wrappers.query();
        qw.like(StringUtils.isNotEmpty(bo.getContractCounterpartName()), "a.CONTRACT_COUNTERPART_NAME",
            bo.getContractCounterpartName());
        // qw.like(StringUtils.isNotEmpty(bo.getContractCounterpartCode()),
        // "a.CONTRACT_COUNTERPART_NAME",bo.getContractCounterpartCode());
        qw.like(StringUtils.isNotEmpty(bo.getUscc()), "a.USCC", bo.getUscc());
        qw.eq(StringUtils.isNotEmpty(bo.getBusinessStatus()), "a.BUSINESS_STATUS", bo.getBusinessStatus());
        qw.eq(StringUtils.isNotEmpty(bo.getCompanyType()), "a.COMPANY_TYPE", bo.getCompanyType());
        qw.eq("a.DEL_FLAG", "0");

        return baseMapper.getListJoinSysUserWithPermission(qw);
    }

    /**
     * 查询相对方列表
     */
    @Override
    public List<TContractCounterpartVo> queryList(TContractCounterpartBo bo) {
        QueryWrapper<TContractCounterpart> qw = Wrappers.query();
        qw.like(StringUtils.isNotEmpty(bo.getContractCounterpartName()), "a.CONTRACT_COUNTERPART_NAME",
            bo.getContractCounterpartName());
        // qw.like(StringUtils.isNotEmpty(bo.getContractCounterpartCode()),
        // "a.CONTRACT_COUNTERPART_NAME",bo.getContractCounterpartCode());
        qw.like(StringUtils.isNotEmpty(bo.getUscc()), "a.USCC", bo.getUscc());
        qw.eq(StringUtils.isNotEmpty(bo.getBusinessStatus()), "a.BUSINESS_STATUS", bo.getBusinessStatus());
        qw.eq(StringUtils.isNotEmpty(bo.getCompanyType()), "a.COMPANY_TYPE", bo.getCompanyType());
        qw.eq("a.DEL_FLAG", "0");

        return baseMapper.getListJoinSysUser(qw);
    }

    private LambdaQueryWrapper<TContractCounterpart> buildQueryWrapper(TContractCounterpartBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TContractCounterpart> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getContractCounterpartName()),
            TContractCounterpart::getContractCounterpartName, bo.getContractCounterpartName());
        lqw.eq(StringUtils.isNotBlank(bo.getUscc()), TContractCounterpart::getUscc, bo.getUscc());
        // lqw.like(StringUtils.isNotBlank(bo.getContractCounterpartCode()),
        // TContractCounterpart::getContractCounterpartCode,
        // bo.getContractCounterpartCode());
        lqw.eq(StringUtils.isNotBlank(bo.getBusinessStatus()), TContractCounterpart::getBusinessStatus,
            bo.getBusinessStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getCompanyType()), TContractCounterpart::getCompanyType, bo.getCompanyType());
        lqw.eq(TContractCounterpart::getDelFlag, '0');
        lqw.eq(StringUtils.isNotEmpty(bo.getBan()), TContractCounterpart::getBan, bo.getBan());
        lqw.eq(StringUtils.isNotEmpty(bo.getStatus()), TContractCounterpart::getStatus, bo.getStatus());
        lqw.orderByDesc(TContractCounterpart::getCreateTime);
        return lqw;
    }

    /**
     * 新增相对方
     */
    @Override
    public Boolean insertByBo(TContractCounterpartBo bo) {
        TContractCounterpart add = BeanUtil.toBean(bo, TContractCounterpart.class);
        if (add.getForever() == null) {
            add.setForever(0);
        }
        if (add.getForever() == 1) {
            add.setBusinessEndDate(null);
        }
        add.setStatus(0);
        validEntityBeforeSave(add);
        
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }
    
    protected JSONObject executeGet(String url) {
        String u = tianyanchaUrl;
        u = u + url;
        HttpRequest httpRequest = HttpUtil.createGet(u);
        httpRequest.auth(tianyanchaToken);
        try {
            HttpResponse response = httpRequest.execute();
            if (response.getStatus() != 200) {
                throw new ServiceException("读取报错" + response.getStatus() + ", " + response.body());
            }
            JSONObject jo = JSONUtil.parseObj(response.body());
            return jo;
        } catch(Exception e) {
            throw new ServiceException("请求天眼查失败，请联系管理员");
        }
    }

    /**
     * 修改相对方
     */
    @Override
    public Boolean updateByBo(TContractCounterpartBo bo) {
        TContractCounterpart update = BeanUtil.toBean(bo, TContractCounterpart.class);

        TContractCounterpart contractCounterpart = baseMapper.selectById(bo.getId());
         
        // 查询判断是否有权限修改
        LambdaQueryWrapper<TContractCounterpart> wrapper = new LambdaQueryWrapper<TContractCounterpart>();
        wrapper.eq(TContractCounterpart::getId, bo.getId());
        List<TContractCounterpart> pData = this.baseMapper.selectPartnerByPermission(wrapper);
        if (pData.size() == 0) {
            throw new ServiceException("您没有权限操作该数据");
        }

        if (update.getForever() == 1) {
            LambdaUpdateWrapper<TContractCounterpart> lambdaUpdateWrapper =
                new LambdaUpdateWrapper<TContractCounterpart>();
            lambdaUpdateWrapper.eq(TContractCounterpart::getId, bo.getId())
                .set(TContractCounterpart::getBusinessEndDate, null);
            baseMapper.update(null, lambdaUpdateWrapper);
        }

        validEntityBeforeSave(update);
        String result = new CompareUtils<TContractCounterpart>().compare(contractCounterpart, update);
        JSONObject object = new JSONObject();
        object.put("date", DateUtils.getDate());
        object.put("userId", LoginHelper.getLoginUser().getUserId());
        object.put("username", LoginHelper.getLoginUser().getNickName());
        object.put("result", result);
        if (StringUtils.isNotEmpty(result)) {
            if (StringUtils.isNotEmpty(update.getRemarks())) {
                JSONArray array = JSONUtil.parseArray(update.getRemarks());
                array.add(object);
                update.setRemarks(array.toString());
            } else {
                JSONArray array = new JSONArray();
                array.add(object);
                update.setRemarks(array.toString());
            }
        }

        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean updateStauts(TContractCounterpartBo bo) {
        TContractCounterpart update = new TContractCounterpart();
        update.setId(bo.getId());
        update.setStatus(Integer.parseInt(bo.getStatus()));
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TContractCounterpart entity) {
        boolean nameExist = false;
        boolean codeExist = false;
        if (StringUtils.isBlank(entity.getId())) {
            nameExist = baseMapper.exists(new LambdaQueryWrapper<TContractCounterpart>()
                .eq(TContractCounterpart::getContractCounterpartName, entity.getContractCounterpartName())
                .eq(TContractCounterpart::getDelFlag, "0"));
            // codeExist = baseMapper.exists(new LambdaQueryWrapper<TContractCounterpart>().
            // eq(TContractCounterpart::getContractCounterpartCode, entity.getContractCounterpartCode()).
            // eq(TContractCounterpart::getDelFlag, "0"));
        } else {
            nameExist = baseMapper.exists(new LambdaQueryWrapper<TContractCounterpart>()
                .eq(TContractCounterpart::getContractCounterpartName, entity.getContractCounterpartName())
                .eq(TContractCounterpart::getDelFlag, "0").ne(TContractCounterpart::getId, entity.getId()));
            // codeExist = baseMapper.exists(new LambdaQueryWrapper<TContractCounterpart>().
            // eq(TContractCounterpart::getContractCounterpartCode, entity.getContractCounterpartCode()).
            // eq(TContractCounterpart::getDelFlag, "0").
            // ne(TContractCounterpart::getId, entity.getId()));

        }
        if (nameExist) {
            throw new ServiceException("当前合作方名称已存在");
        } else if (codeExist) {
            throw new ServiceException("当前合作方编号已存在");
        }
    }

    /**
     * 批量删除相对方
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (ids.size() > 1) {
            throw new ServiceException("对不起，该模块不支持批量删除");
        } else {
            DataDeleteEvent event =
                new DataDeleteEvent(this, DataDeleteEvent.TABLE_PARTNER, "" + ids.iterator().next());
            applicationEventPublisher.publishEvent(event);
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    // 隐藏个人相对方
    @Override
    public void hide() {
        String sql1 = "update conf_contract_counterpart set del_flag='2',hide='2' where company_type='1'";
        this.confArchivesMapper.runSql(sql1);
    }

    // 显示个人相对方
    @Override
    public void show() {
        String sql1 =
            "update conf_contract_counterpart set del_flag='0',hide='0' where company_type='1' AND del_flag='2' AND hide='2'";
        this.confArchivesMapper.runSql(sql1);
    }

    @Override
    public void ban(String id, String banReason) {
        TContractCounterpart partner = this.baseMapper.selectById(id);
        partner.setBan("1");
        partner.setBanReason(banReason);
        // partner.setStatus(1);
        partner.setBanTime(new Date());
        this.baseMapper.updateById(partner);
    }

    @Override
    public void unBan(String id) {
        TContractCounterpart partner = this.baseMapper.selectById(id);
        partner.setBan("0");
        partner.setBanReason("");
        // partner.setStatus(0);
        this.baseMapper.updateById(partner);
    }
}
