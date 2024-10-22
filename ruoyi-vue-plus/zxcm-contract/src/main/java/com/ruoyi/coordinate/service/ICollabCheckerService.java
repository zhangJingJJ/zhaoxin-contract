package com.ruoyi.coordinate.service;

import com.ruoyi.coordinate.domain.bo.CollabCheckerBo;
import com.ruoyi.coordinate.domain.vo.CollabCheckerVo;

public interface ICollabCheckerService {

    /**
     * 更新
     * @param bo
     * @return
     */
    Boolean updateByBo(CollabCheckerBo bo);

    /**
     * 获取默认配置
     * @param bo
     * @return
     */
    CollabCheckerVo getDefualt();

    /**
     * 获取第一条配置数据
     * @param bo
     * @return
     */
    CollabCheckerVo getOne();
}
