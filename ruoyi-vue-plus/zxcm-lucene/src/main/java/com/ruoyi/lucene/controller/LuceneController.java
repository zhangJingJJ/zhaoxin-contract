package com.ruoyi.lucene.controller;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.apache.lucene.queryparser.classic.ParseException;
import org.apache.lucene.search.highlight.InvalidTokenOffsetsException;
import org.apache.tika.Tika;
import org.apache.tika.exception.TikaException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.lucene.TikaUtils;
import com.ruoyi.lucene.model.DocumentModel;
import com.ruoyi.lucene.model.SearchResult;
import com.ruoyi.lucene.service.LuceneService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

/**
 * 我的任务
 *
 * @author fanhuibin
 * @date 2023-08-21
 */
@Validated
@Api(value = "lucene全文索引模块", tags = {"lucene"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/lucene")
public class LuceneController extends BaseController {

	@Autowired
	private LuceneService luceneService;

    @ApiOperation("查询文档")
    @SaCheckPermission("contract:lucene:search")
    @GetMapping("/search")
    public R<SearchResult> search(String content) throws IOException, ParseException, InvalidTokenOffsetsException {
    	SearchResult result = luceneService.searchDocument(content);
    	return R.ok(result);
    }
    
    @ApiOperation("重建索引")
    @SaCheckPermission("contract:lucene:reCreate")
    @GetMapping("/reCreate")
    public void reCreate() throws IOException {
    	luceneService.createAllIndex();
    	R.ok();
    }
    

    @GetMapping("/test")
    public void test() throws IOException, TikaException {
    	Tika tika = TikaUtils.getTika(); //创建一个Tika类    
    	String content = tika.parseToString(new File("C:\\Users\\huibi\\Desktop\\合同管理系统报价方案.xlsx"));
    	System.out.println(content);
    }
}
