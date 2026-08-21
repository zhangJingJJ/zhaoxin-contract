package com.ruoyi.sync.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.ruoyi.sync.domain.bo.SyncUserBo;
import com.ruoyi.sync.domain.vo.SyncUserVo;
import com.ruoyi.sync.domain.SyncUser;
import com.ruoyi.sync.mapper.SyncAccountMapper;
import com.ruoyi.sync.mapper.SyncUserMapper;
import com.ruoyi.sync.service.ISyncUserService;
import com.ruoyi.sync.util.JsonUtil;
import com.ruoyi.sync.util.SynThirdConsts;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/**
 * 微信、钉钉用户同步Service业务层处理
 *
 * @author fanhuibin
 * @date 2024-04-17
 */
@RequiredArgsConstructor
@Service
public class SyncUserServiceImpl implements ISyncUserService {

    private final SyncUserMapper baseMapper;

    /**
     * 查询微信、钉钉用户同步
     */
    @Override
    public SyncUserVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询微信、钉钉用户同步列表
     */
    @Override
    public TableDataInfo<SyncUserVo> queryPageList(SyncUserBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SyncUser> lqw = buildQueryWrapper(bo);
        Page<SyncUserVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询微信、钉钉用户同步列表
     */
    @Override
    public List<SyncUserVo> queryList(SyncUserBo bo) {
        LambdaQueryWrapper<SyncUser> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SyncUser> buildQueryWrapper(SyncUserBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SyncUser> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getThirdType() != null, SyncUser::getThirdType, bo.getThirdType());
        lqw.eq(bo.getDataType() != null, SyncUser::getDataType, bo.getDataType());
        lqw.eq(StringUtils.isNotBlank(bo.getSysObjId()), SyncUser::getSysObjId, bo.getSysObjId());
        lqw.eq(StringUtils.isNotBlank(bo.getThirdObjId()), SyncUser::getThirdObjId, bo.getThirdObjId());
        lqw.eq(StringUtils.isNotBlank(bo.getDescription()), SyncUser::getDescription, bo.getDescription());
        lqw.eq(bo.getEnabledMark() != null, SyncUser::getEnabledMark, bo.getEnabledMark());
        lqw.eq(bo.getSortCode() != null, SyncUser::getSortCode, bo.getSortCode());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), SyncUser::getTenantId, bo.getTenantId());
        lqw.orderByDesc(SyncUser::getUpdateTime);
        return lqw;
    }

    /**
     * 新增微信、钉钉用户同步
     */
    @Override
    public Boolean insertByBo(SyncUserBo bo) {
        SyncUser add = BeanUtil.toBean(bo, SyncUser.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改微信、钉钉用户同步
     */
    @Override
    public Boolean updateByBo(SyncUserBo bo) {
        SyncUser update = BeanUtil.toBean(bo, SyncUser.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SyncUser entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除微信、钉钉用户同步
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
    
    @Override
    public List<SyncUser> getList(String thirdType, String dataType) {
        QueryWrapper<SyncUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().and(t->t.eq(SyncUser::getThirdType, Integer.valueOf(thirdType)));
        queryWrapper.lambda().and(t->t.eq(SyncUser::getDataType, Integer.valueOf(dataType)));
        queryWrapper.lambda().orderByAsc(SyncUser::getCreateTime);
        return this.baseMapper.selectList(queryWrapper);
    }
    
    //获取同步表的数据
    @Override
    public List<SyncUser> syncThirdInfoByType(String thirdType, String dataTypeOrg) {
        return this.getList(SynThirdConsts.THIRD_TYPE_DING, dataTypeOrg);
    }
    
    @Override
    public SyncUser getInfoByThirdObjId(String thirdType,String dataType,String thirdObjId) {
        QueryWrapper<SyncUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().and(t->t.eq(SyncUser::getThirdType,thirdType));
        queryWrapper.lambda().and(t->t.eq(SyncUser::getDataType,dataType));
        queryWrapper.lambda().and(t->t.eq(SyncUser::getThirdObjId,thirdObjId));
        return this.baseMapper.selectOne(queryWrapper);
    }
    
    /**
     * 将组织、用户的信息写入同步表
     * @param thirdType             第三方类型
     * @param dataType              数据类型
     * @param sysObjId              本地对象ID
     * @param thirdObjId            第三方对象ID
     * @param synState              同步状态(0:未同步;1:同步成功;2:同步失败)
     * @param description
     */
    @Override
    public void saveSynThirdInfoEntity(Integer thirdType,
                                       Integer dataType, String sysObjId, String thirdObjId, Integer synState,
                                       String description) {
        SyncUser entity = new SyncUser();
        entity.setThirdType(thirdType);
        entity.setDataType(dataType);
        entity.setSysObjId(sysObjId);
        entity.setThirdObjId(thirdObjId);
        entity.setEnabledMark(synState);
        // 备注当作同步失败信息来用
        entity.setDescription(description);
        this.baseMapper.insert(entity);
    }
    
    /**
     * 将组织、用户的信息写入同步表
     * @param thirdType             第三方类型
     * @param dataType              数据类型
     * @param sysObjId              本地对象ID
     * @param thirdObjId            第三方对象ID
     * @param synState              同步状态(0:未同步;1:同步成功;2:同步失败)
     * @param description
     */
    @Override
    public void updateSynThirdInfoEntity(String id, Integer thirdType,
                                       Integer dataType, String sysObjId, String thirdObjId, Integer synState,
                                       String description) {
        SyncUser entity = new SyncUser();
        entity.setThirdType(thirdType);
        entity.setDataType(dataType);
        entity.setSysObjId(sysObjId);
        entity.setThirdObjId(thirdObjId);
        entity.setEnabledMark(synState);
        // 备注当作同步失败信息来用
        entity.setDescription(description);
        entity.setId(Long.valueOf(id));
        this.baseMapper.updateById(entity);
    }
    
    @Override
    public String getSysByThird(String thirdId) {
        QueryWrapper<SyncUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().isNotNull(SyncUser::getSysObjId);
        queryWrapper.lambda().eq(SyncUser::getThirdObjId, thirdId);
        List<SyncUser> list = this.baseMapper.selectList(queryWrapper);
        if(list!=null && !list.isEmpty()){
            return list.get(0).getSysObjId();
        }
        return null;
    }

    @Override
    public String getSysByLocal(String ObjectId) {
        QueryWrapper<SyncUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().isNotNull(SyncUser::getThirdObjId);
        queryWrapper.lambda().eq(SyncUser::getSysObjId, ObjectId);
        List<SyncUser> list = this.baseMapper.selectList(queryWrapper);
        if(list!=null && !list.isEmpty()){
            return list.get(0).getThirdObjId();
        }
        return null;
    }
}
