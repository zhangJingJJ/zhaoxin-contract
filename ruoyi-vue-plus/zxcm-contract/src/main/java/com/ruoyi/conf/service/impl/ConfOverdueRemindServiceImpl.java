package com.ruoyi.conf.service.impl;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.conf.domain.ConfOverdueRemind;
import com.ruoyi.conf.domain.CurrentOverdueRemind;
import com.ruoyi.conf.domain.bo.ConfOverdueRemindBo;
import com.ruoyi.conf.domain.vo.ConfOverdueRemindVo;
import com.ruoyi.conf.enums.ConfEnums;
import com.ruoyi.conf.mapper.ConfOverdueRemindMapper;
import com.ruoyi.conf.service.IConfOverdueRemindService;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ReUtil;
import cn.hutool.core.util.StrUtil;
import lombok.RequiredArgsConstructor;

/**
 * 超期提醒Service业务层处理
 *
 * @author xiaolei
 * @date 2022-07-24
 */
@RequiredArgsConstructor
@Service
public class ConfOverdueRemindServiceImpl implements IConfOverdueRemindService {

    private final ConfOverdueRemindMapper baseMapper;

    /**
     * 查询超期提醒
     */
    @Override
    public ConfOverdueRemindVo queryByTaskType(Long taskType) {
        ConfOverdueRemindBo bo = new ConfOverdueRemindBo();
        bo.setTaskType(taskType);
        LambdaQueryWrapper<ConfOverdueRemind> lqw = buildQueryWrapper(bo);
        ConfOverdueRemindVo vo = baseMapper.selectVoOne(lqw);
        if (BeanUtil.isEmpty(vo)) {
            vo = new ConfOverdueRemindVo();
            vo.setTaskType(taskType);
        }
        return vo;
    }

    private LambdaQueryWrapper<ConfOverdueRemind> buildQueryWrapper(ConfOverdueRemindBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ConfOverdueRemind> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getTaskType() != null, ConfOverdueRemind::getTaskType, bo.getTaskType());
        return lqw;
    }

    /**
     * 新增超期提醒
     */
    @Override
    public Boolean insertByBo(ConfOverdueRemindBo bo) {
        ConfOverdueRemind add = BeanUtil.toBean(bo, ConfOverdueRemind.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改超期提醒
     */
    @Override
    public Boolean updateByBo(ConfOverdueRemindBo bo) {
        ConfOverdueRemind update = BeanUtil.toBean(bo, ConfOverdueRemind.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public CurrentOverdueRemind getCurrentTimeWithLevel(Long taskType, Date taskDeadline) {
        if (taskType == null || taskDeadline == null) {
            return null;
        }
        Date currentTime = new Date();
        try {
            currentTime = DateUtils.parseDate(DateUtils.parseDateToStr("yyyyy-MM-dd", currentTime), "yyyy-MM-dd");
        } catch (ParseException e) {
            e.printStackTrace();
        }

        long day = (taskDeadline.getTime() - currentTime.getTime()) / (1000L * 24 * 60 * 60);
        ConfOverdueRemindVo confOverdueRemindVo = this.queryByTaskType(taskType);
        int highFirstDay =
            getRealDayWithType(confOverdueRemindVo.getHighFirstType(), confOverdueRemindVo.getHighFirstDay());
        int highSecondDay =
            getRealDayWithType(confOverdueRemindVo.getHighSecondType(), confOverdueRemindVo.getHighSecondDay());
        int middleFirstDay =
            getRealDayWithType(confOverdueRemindVo.getMiddleFirstType(), confOverdueRemindVo.getMiddleFirstDay());
        int middleSecondDay =
            getRealDayWithType(confOverdueRemindVo.getMiddleSecondType(), confOverdueRemindVo.getMiddleSecondDay());
        int lowFirstDay =
            getRealDayWithType(confOverdueRemindVo.getLowFirstType(), confOverdueRemindVo.getLowFirstDay());
        int lowSecondDay =
            getRealDayWithType(confOverdueRemindVo.getLowSecondType(), confOverdueRemindVo.getLowSecodeDay());
        if (BeanUtil.isNotEmpty(confOverdueRemindVo) && StrUtil.isNotEmpty(confOverdueRemindVo.getId())) {
            if (day >= highSecondDay && day <= highFirstDay) {
                return new CurrentOverdueRemind(ConfEnums.OverdueRemindLevel.high.getCode(),
                    ConfEnums.OverdueRemindLevel.high.getColor(), taskDeadline,
                    DateUtils.addDays(taskDeadline, highSecondDay), DateUtils.addDays(taskDeadline, highFirstDay));
            } else if (day >= middleSecondDay && day <= middleFirstDay) {
                return new CurrentOverdueRemind(ConfEnums.OverdueRemindLevel.middle.getCode(),
                    ConfEnums.OverdueRemindLevel.middle.getColor(), taskDeadline,
                    DateUtils.addDays(taskDeadline, middleSecondDay), DateUtils.addDays(taskDeadline, middleFirstDay));
            } else if (day >= lowSecondDay && day <= lowFirstDay) {
                return new CurrentOverdueRemind(ConfEnums.OverdueRemindLevel.low.getCode(),
                    ConfEnums.OverdueRemindLevel.low.getColor(), taskDeadline,
                    DateUtils.addDays(taskDeadline, lowSecondDay), DateUtils.addDays(taskDeadline, lowFirstDay));
            }
        }
        return null;
    }

    /**
     * 获取计算后的天 前 + 后 -
     */
    private int getRealDayWithType(String type, Integer day) {
        if (ConfEnums.OverdueRemindDayType.last.getCode().equals(type)) {
            return 0 - day.intValue();
        } else if (ConfEnums.OverdueRemindDayType.nolimit.getCode().equals(type)) {
            return 0 - 100 * 365; // 这里为了实现方便，用100年代替不限期。如果这个程序有幸运行100年，这是个大bug
        } else {
            return day.intValue();
        }
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ConfOverdueRemind entity) {
        if (entity.getHighFirstDay().intValue() < 0 || entity.getHighSecondDay().intValue() < 0
            || entity.getMiddleFirstDay().intValue() < 0 || entity.getMiddleSecondDay().intValue() < 0
            || entity.getLowFirstDay().intValue() < 0 || entity.getLowSecodeDay().intValue() < 0) {
            throw new ServiceException("天数不能小于0");
        }
        if (NumberUtil.compare(getRealDayWithType(entity.getHighFirstType(), entity.getHighFirstDay()),
            getRealDayWithType(entity.getHighSecondType(), entity.getHighSecondDay())) <= 0) {
            throw new ServiceException("超期等级为高的任务到期时间设置有误，开始天数不能小于结束天数");
        }
        if (NumberUtil.compare(getRealDayWithType(entity.getMiddleFirstType(), entity.getMiddleFirstDay()),
            getRealDayWithType(entity.getMiddleSecondType(), entity.getMiddleSecondDay())) <= 0) {
            throw new ServiceException("超期等级为中的任务到期时间设置有误，开始天数不能小于结束天数");
        }
        if (NumberUtil.compare(getRealDayWithType(entity.getLowFirstType(), entity.getLowFirstDay()),
            getRealDayWithType(entity.getLowSecondType(), entity.getLowSecodeDay())) <= 0) {
            throw new ServiceException("超期等级为低的任务到期时间设置有误，开始天数不能小于结束天数");
        }
        if (NumberUtil.compare(getRealDayWithType(entity.getMiddleSecondType(), entity.getMiddleSecondDay()),
            getRealDayWithType(entity.getHighFirstType(), entity.getHighFirstDay())) <= 0) {
            throw new ServiceException("超期等级为中的结束天数不能小于超期等级为高的开始天数");
        }
        if (NumberUtil.compare(getRealDayWithType(entity.getLowSecondType(), entity.getLowSecodeDay()),
            getRealDayWithType(entity.getMiddleFirstType(), entity.getMiddleFirstDay())) <= 0) {
            throw new ServiceException("超期等级为低的结束天数不能小于超期等级为中的开始天数");
        }

        // 任务到期提醒时间
        if (!ReUtil.isMatch("^[1-9]{1}[0-9;]+$", entity.getRemindRule())) {
            throw new ServiceException("任务到期提醒时间格式不正确");
        }
        String[] itemArr = entity.getRemindRule().split(";");
        List<Integer> realList = new ArrayList<Integer>();
        for (String item : itemArr) {
            int temp = Integer.parseInt(item);
            if (!NumberUtil.isInteger(item) || temp <= 0) {
                throw new ServiceException("任务到期提醒时间格式不正确");
            }
            realList.add(temp);
        }
        for (int i = 1; i < itemArr.length; i++) {
            if (Integer.parseInt(itemArr[i - 1]) >= Integer.parseInt(itemArr[i])) {
                throw new ServiceException("任务到期提醒时间不正确");
            }
        }
        entity.setRemindRule(StrUtil.join(";", realList));
    }

}
