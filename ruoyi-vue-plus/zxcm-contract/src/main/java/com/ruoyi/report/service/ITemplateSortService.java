package com.ruoyi.report.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.template.domain.vo.TemplateStatSortVo;

public interface ITemplateSortService {
    
    /**
     * 查询模板
     * @param pageQuery 分页参数
     * @param contractType 合同类型
     * @return
     */
    Page<TemplateStatSortVo> pageTemplateSort(PageQuery pageQuery, String contractType);
}
