package com.ruoyi.coordinate.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.ruoyi.coordinate.domain.CollabChecker;
import com.ruoyi.coordinate.domain.bo.CollabCheckerBo;
import com.ruoyi.coordinate.domain.vo.CollabCheckerVo;
import com.ruoyi.coordinate.mapper.CollabCheckerMapper;
import com.ruoyi.coordinate.service.ICollabCheckerService;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class CollabCheckerServiceImpl implements ICollabCheckerService {

    @Autowired
    private CollabCheckerMapper collabCheckerMapper;

    @Override
    public Boolean updateByBo(CollabCheckerBo bo) {
        CollabChecker checker = BeanUtil.toBean(bo, CollabChecker.class);
        Boolean flag = collabCheckerMapper.updateById(checker) > 0;
        return flag;
    }

    @Override
    public CollabCheckerVo getOne() {
        QueryWrapper<CollabChecker> wrapper = new QueryWrapper<CollabChecker>();
        List<CollabCheckerVo> vos = collabCheckerMapper.selectVoList(wrapper);
        if (vos.size() > 0) {
            return vos.get(0);
        }
        return new CollabCheckerVo();
    }

    public CollabCheckerVo getDefualt() {
        QueryWrapper<CollabChecker> wrapper = new QueryWrapper<CollabChecker>();
        List<CollabCheckerVo> vos = collabCheckerMapper.selectVoList(wrapper);
        if (vos.size() > 0) {
            return vos.get(0);
        } else {
            return null;
        }
    }
}
