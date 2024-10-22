package com.ruoyi.sync.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.ruoyi.sync.domain.bo.SyncAccountBo;
import com.ruoyi.sync.domain.vo.SyncAccountVo;
import com.ruoyi.sync.domain.SyncAccount;
import com.ruoyi.sync.mapper.SyncAccountMapper;
import com.ruoyi.sync.service.ISyncAccountService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 第三方账号Service业务层处理
 *
 * @author xiaolei
 * @date 2024-06-11
 */
@RequiredArgsConstructor
@Service
public class SyncAccountServiceImpl implements ISyncAccountService {

    private final SyncAccountMapper baseMapper;
    public static final String THIRD_DINGTALK = "dingtalk";

    /**
     * 查询第三方账号
     */
    @Override
    public SyncAccountVo queryById(String id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询第三方账号列表
     */
    @Override
    public TableDataInfo<SyncAccountVo> queryPageList(SyncAccountBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SyncAccount> lqw = buildQueryWrapper(bo);
        Page<SyncAccountVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询第三方账号列表
     */
    @Override
    public List<SyncAccountVo> queryList(SyncAccountBo bo) {
        LambdaQueryWrapper<SyncAccount> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SyncAccount> buildQueryWrapper(SyncAccountBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SyncAccount> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getUserId()), SyncAccount::getUserId, bo.getUserId());
        lqw.eq(StringUtils.isNotBlank(bo.getThirdType()), SyncAccount::getThirdType, bo.getThirdType());
        lqw.eq(StringUtils.isNotBlank(bo.getThirdId()), SyncAccount::getThirdId, bo.getThirdId());
        lqw.like(StringUtils.isNotBlank(bo.getThirdName()), SyncAccount::getThirdName, bo.getThirdName());
        lqw.eq(bo.getSortCode() != null, SyncAccount::getSortCode, bo.getSortCode());
        lqw.orderByDesc(SyncAccount::getUpdateTime);
        return lqw;
    }

    /**
     * 新增第三方账号
     */
    @Override
    public Boolean insertByBo(SyncAccountBo bo) {
        SyncAccount add = BeanUtil.toBean(bo, SyncAccount.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改第三方账号
     */
    @Override
    public Boolean updateByBo(SyncAccountBo bo) {
        SyncAccount update = BeanUtil.toBean(bo, SyncAccount.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SyncAccount entity){
    }

    /**
     * 批量删除第三方账号
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    @Override
    public void updateThirdAccount(SyncAccountBo bo) {
        //查询当前用户是否包含同类型账号，如果有更新，没有创建
        LambdaQueryWrapper<SyncAccount> query = new LambdaQueryWrapper<SyncAccount>();
        query.eq(SyncAccount::getThirdType, bo.getThirdType());
        query.eq(SyncAccount::getUserId, bo.getUserId());
        
        SyncAccount account = this.baseMapper.selectOne(query);
        if(account != null) {
            bo.setId(account.getId());
            this.updateByBo(bo);
        } else {
            this.insertByBo(bo);
        }
        
    }
}
