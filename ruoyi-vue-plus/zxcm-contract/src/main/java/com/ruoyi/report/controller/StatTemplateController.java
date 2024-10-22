package com.ruoyi.report.controller;

import java.text.ParseException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.report.service.ITemplateSortService;
import com.ruoyi.template.domain.vo.TemplateStatSortVo;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

@Validated
@Api(value = "模版相关报表", tags = {"模版相关报表"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/stat/template")
public class StatTemplateController extends BaseController {

    @Autowired
    private ITemplateSortService templateSortService;

    /**
     * 模版使用统计
     *
     * @return
     * @throws ParseException
     */
    @ApiOperation("模版使用统计情况")
    @SaCheckPermission("stat:template:list")
    @GetMapping("/list")
    public TableDataInfo<TemplateStatSortVo> list(String contractType) {
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(1);
        pageQuery.setPageSize(50);
        Page<TemplateStatSortVo> page = templateSortService.pageTemplateSort(pageQuery, contractType);

        return TableDataInfo.build(page);
    }

}
