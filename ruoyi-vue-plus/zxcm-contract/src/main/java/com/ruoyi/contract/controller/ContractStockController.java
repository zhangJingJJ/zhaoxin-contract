/*
 * Copyright (c) 2021-2026 山西肇新科技有限公司 (Shanxi Zhaoxin Technology Co., Ltd.)
 * 合同管理系统 / Contract Management System
 * 官网 / Website: http://zhaoxinms.com
 *
 * 我们立志打造国内最好的合同系统。
 * We are committed to building the best contract management system in China.
 *
 * 本项目基于 RuoYi-Vue-Plus (MIT License) 二次开发。
 * Built upon RuoYi-Vue-Plus. Licensed under the MIT License.
 * See the LICENSE file in the project root for full license text.
 */

package com.ruoyi.contract.controller;

import java.io.IOException;
import java.net.URLEncoder;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.excel.ExcelResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.domain.vo.ContractStockImportVo;
import com.ruoyi.contract.listener.ContractStockImportListener;
import com.ruoyi.contract.service.IContractAuditService;
import com.ruoyi.contract.service.IContractStockService;
import com.ruoyi.template.service.ITemplateContractService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Validated
@Api(value = "存量合同控制器", tags = {"存量合同管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/contractStock")
public class ContractStockController extends BaseController {

    private final ITemplateContractService iTemplateContractService;
    private final IContractStockService contractStockService;
    private final IContractAuditService iContractAuditService;

    /**
     * 查询存量合同列表
     */
    @ApiOperation("查询存量合同列表")
    @SaCheckPermission("contract:contractDraft:list")
    @GetMapping("/list")
    public TableDataInfo<ContractDraftVo> list(ContractDraftBo bo, PageQuery pageQuery) {
        bo.setContractStock("1");
        return contractStockService.queryPageList(bo, pageQuery);
    }

    /**
     * 存量合同导入
     * 
     * @param file
     * @param updateSupport
     * @return
     * @throws Exception
     */
    @ApiOperation("存量合同导入")
    @ApiImplicitParams({@ApiImplicitParam(name = "file", value = "导入文件", dataType = "java.io.File", required = true),})
    @Log(title = "存量合同", businessType = BusinessType.IMPORT)
    @SaCheckPermission("contract:contractStock:import")
    @PostMapping("/importData")
    @Transactional
    public R<Void> importData(@RequestPart("file") MultipartFile file, boolean updateSupport) throws Exception {
        ExcelResult<ContractStockImportVo> result = ExcelUtil.importExcel(file.getInputStream(),
            ContractStockImportVo.class, new ContractStockImportListener(updateSupport));
        result.getList();
        return R.ok(result.getAnalysis());
    }

    /**
     * 下载存量合同导入模板
     * 
     * @param response
     * @return
     * @throws IOException
     */
    @ApiOperation("下载导入模板")
    @PostMapping("/importTemplate")
    public ResponseEntity<Resource> importTemplate() {
        ClassPathResource classPathResource = new ClassPathResource("template/contract_import.xlsx");

        String fileName = "contractImport.xlsx";
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_ENCODING, "UTF-8");
            headers.add("content-Type", "application/vnd.ms-excel");
            headers.add("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName, "UTF-8"));
            headers.add("download-filename", URLEncoder.encode(fileName, "UTF-8"));

            // 创建ResponseEntity对象
            ResponseEntity<Resource> response = ResponseEntity.ok().headers(headers).body(classPathResource);

            return response;
        } catch (IOException e) {
            log.error("下载存量合同导入模板失败", e);
            return ResponseEntity.notFound().build();
        }
    }

    @ApiOperation("下载导入说明")
    @PostMapping("/importTemplateTips")
    public ResponseEntity<Resource> importTemplateTips() {
        ClassPathResource classPathResource = new ClassPathResource("template/importTips.docx");

        String fileName = "存量合同导入说明.docx";
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_ENCODING, "UTF-8");
            headers.add("content-Type", "application/vnd.ms-excel");
            headers.add("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName, "UTF-8"));
            headers.add("download-filename", URLEncoder.encode(fileName, "UTF-8"));

            // 创建ResponseEntity对象
            ResponseEntity<Resource> response = ResponseEntity.ok().headers(headers).body(classPathResource);

            return response;
        } catch (IOException e) {
            log.error("下载存量合同导入说明失败", e);
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * 合同作废
     */
    @ApiOperation("合同作废")
    @SaCheckPermission("contract:contractStock:cancel")
    @Log(title = "合同作废", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/cancelContract")
    public R<Void> cancelContract(@RequestBody ContractDraftBo draft) {
        iContractAuditService.cancelStockContract(draft);
        return R.ok();
    }

}