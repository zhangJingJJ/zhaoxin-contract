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

package com.ruoyi.conf.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.alibaba.druid.util.StringUtils;
import com.alibaba.excel.util.DateUtils;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.service.DictService;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.excel.ExcelResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.conf.domain.bo.TContractCounterpartBo;
import com.ruoyi.conf.domain.vo.ContractCounterpartContactsVo;
import com.ruoyi.conf.domain.vo.ContractCounterpartFinanceVo;
import com.ruoyi.conf.domain.vo.ContractCounterpartQualificationsVo;
import com.ruoyi.conf.domain.vo.TContractCounterpartImportVo;
import com.ruoyi.conf.domain.vo.TContractCounterpartVo;
import com.ruoyi.conf.service.ITContractCounterpartService;
import com.ruoyi.conf.util.JsonUtil;
import com.ruoyi.contract.listener.CounterPartImportListener;

import cn.afterturn.easypoi.excel.ExcelBuilder;
import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONObject;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 相对方Controller
 *
 * @author zhaoxinms
 * @date 2022-07-18
 */
@Slf4j
@Validated
@Api(value = "相对方控制器", tags = {"相对方管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/conf/contractCounterpart")
public class TContractCounterpartController extends BaseController {

    private final ITContractCounterpartService iTContractCounterpartService;
    private final DictService dictService;

    /**
     * 查询相对方列表
     */
    @ApiOperation("查询相对方列表")
    @SaCheckPermission("conf:contractCounterpart:list")
    @GetMapping("/list")
    public TableDataInfo<TContractCounterpartVo> list(TContractCounterpartBo bo, PageQuery pageQuery) {
        return iTContractCounterpartService.queryPermissionPageList(bo, pageQuery);
    }

    /**
     * 导出相对方列表
     */
    @ApiOperation("导出相对方列表")
    @SaCheckPermission("conf:contractCounterpart:export")
    @Log(title = "相对方", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TContractCounterpartBo bo, HttpServletResponse response) {

        List<TContractCounterpartVo> list = iTContractCounterpartService.queryListWithPermission(bo);

        ExcelBuilder eb = ExcelBuilder.create().setRowHeight(20);
        String[] basic = new String[] {"相对方名称", "统一社会信用代码", "经营状态", "法人姓名", "法人身份证", "相对方类型", "负责人"};
        String[] detail = new String[] {"注册开始时间", "注册结束时间", "营业范围", "长期"};
        String[] finance = new String[] {"开户行", "银行账号"};
        String[] contacts = new String[] {"姓名", "手机号", "联系人备注"};
        String[] qualifications = new String[] {"资质文件", "证照编号", "资质开始时间", "资质结束时间", "长期", "资质备注"};
        int begin = 1;
        // 生成表头
        eb.addOneRow("相对方信息", 24, 50, getHeaderStyle(eb.getWorkbook())).addOneRow("", 24)
            // 生成3行空数据，避免下面创建行
            .addNoneRow().addNoneRow().addNoneRow().addOneCell("序号", 4, 0, 4, 0)
            .addOneCell("基本信息", 3, begin, 3, begin + basic.length - 1)
            .addOneCell("详细信息", 3, begin + basic.length, 3, begin + basic.length + detail.length - 1)
            .addOneCell("财务信息", 3, begin + basic.length + detail.length, 3,
                begin + basic.length + detail.length + finance.length - 1)
            .addOneCell("相对方联系人", 3, begin + basic.length + detail.length + finance.length, 3,
                begin + basic.length + detail.length + finance.length + contacts.length - 1)
            .addOneCell("资质信息", 3, begin + basic.length + detail.length + finance.length + contacts.length, 3,
                begin + basic.length + detail.length + finance.length + contacts.length + qualifications.length - 1);

        // 这里可以动态生成几个
        eb.addCells(basic, 4, 1).addCells(detail, 4, 8).addCells(finance, 4, 12).addCells(contacts, 4, 14)
            .addCells(qualifications, 4, 17);

        // basicData.put("contractCounterpartName", "相对方名称");
        // basicData.put("contractCounterpartCode", "编号");
        // basicData.put("uscc", "统一社会编号");
        // basicData.put("businessStatus", "企业经营状态");
        // basicData.put("legalPersonName", "法人姓名");
        // basicData.put("legalPersonIdCard", "身份证号");
        // basicData.put("companyType", "企业类型");
        // basicData.put("contractCounterpartHead", "负责人");
        //
        // detailData.put("businessStartDate", "营业开始时间");
        // detailData.put("businessEndDate", "结束时间");
        // detailData.put("businessScope", "经营范围");
        // detailData.put("forever", "长期");
        //
        // financeData.put("bankName", "开户行");
        // financeData.put("cardNo", "银行卡号");
        //
        // contactsData.put("name", "姓名");
        // contactsData.put("tel", "电话");
        // contactsData.put("remarks", "备注");
        //
        // qualificationsData.put("name", "姓名");
        // qualificationsData.put("licenseNumber", "证照编号");
        // qualificationsData.put("startDate", "开始时间");
        // qualificationsData.put("endDate", "结束时间");
        // qualificationsData.put("forever", "长期");
        // qualificationsData.put("remarks", "备注");

        // String[] basicCellNames = new String[]{"contractCounterpartName", "contractCounterpartCode", "uscc",
        // "businessStatus", "legalPersonName", "legalPersonIdCard", "companyType","contractCounterpartHead"};
        String[] detailCellNames = new String[] {"businessStartDate", "businessEndDate", "businessScope", "forever"};
        String[] financeCellNames = new String[] {"bankName", "cardNo"};
        String[] contactsCellNames = new String[] {"name", "tel", "remarks"};
        String[] qualificationsCellNames =
            new String[] {"name", "licenseNumber", "startDate", "endDate", "forever", "remarks"};
        Integer rowIndex = 5;
        Integer index = 1;
        for (TContractCounterpartVo vo : list) {

            // 先生成主要的数据，再生成条件N，避免没空row的问题
            Map<String, String> basicData = new HashMap<>();
            Map<String, String> detailData = new HashMap<>();

            List<Map<String, String>> basicDataList = new ArrayList<>();
            List<Map<String, String>> detailDataList = new ArrayList<>();
            List<Map<String, String>> financeDataList = new ArrayList<>();
            List<Map<String, String>> contactsDataList = new ArrayList<>();
            List<Map<String, String>> qualificationsDataList = new ArrayList<>();
            basicData.put("contractCounterpartName", vo.getContractCounterpartName());
            basicData.put("contractCounterpartCode", vo.getContractCounterpartCode());
            basicData.put("uscc", vo.getUscc());
            basicData.put("businessStatus", StringUtils.isEmpty(vo.getBusinessStatus()) ? ""
                : dictService.getDictLabel("BUSINESS_STATUS", vo.getBusinessStatus()));
            basicData.put("legalPersonName", vo.getLegalPersonName());
            basicData.put("legalPersonIdCard", vo.getLegalPersonIdCard());
            basicData.put("companyType", StringUtils.isEmpty(vo.getCompanyType()) ? ""
                : dictService.getDictLabel("PARTNER_TYPE", vo.getCompanyType()));
            basicData.put("contractCounterpartHead", vo.getHeadName());
            basicDataList.add(basicData);
            detailData.put("businessStartDate", DateUtils.format(vo.getBusinessStartDate(), "yyyy-MM-dd"));
            detailData.put("businessEndDate", DateUtils.format(vo.getBusinessEndDate(), "yyyy-MM-dd"));
            detailData.put("businessScope", vo.getBusinessScope());
            if (vo.getForever() == null) {
                vo.setForever(0);
            }
            detailData.put("forever", 1 == vo.getForever() ? "是" : "否");
            detailDataList.add(detailData);

            // 银行信息
            List<ContractCounterpartFinanceVo> bankList =
                JsonUtil.getJsonToList(vo.getBankJson(), ContractCounterpartFinanceVo.class);
            if (bankList != null) {
                for (ContractCounterpartFinanceVo contractCounterpartFinanceVo : bankList) {
                    Map<String, String> financeData = new HashMap<>();
                    financeData.put("bankName", contractCounterpartFinanceVo.getBankName());
                    financeData.put("cardNo", contractCounterpartFinanceVo.getCardNo());
                    financeDataList.add(financeData);
                }
            }
            // 资质信息
            List<ContractCounterpartQualificationsVo> qualificationsList =
                JsonUtil.getJsonToList(vo.getAttachments(), ContractCounterpartQualificationsVo.class);
            if (qualificationsList != null) {
                for (ContractCounterpartQualificationsVo contractCounterpartQualificationsVo : qualificationsList) {
                    Map<String, String> qualificationsData = new HashMap<>();
                    qualificationsData.put("name", contractCounterpartQualificationsVo.getName());
                    qualificationsData.put("licenseNumber", contractCounterpartQualificationsVo.getLicenseNumber());
                    qualificationsData.put("startDate",
                        DateUtils.format(contractCounterpartQualificationsVo.getStartDate(), "yyyy-MM-dd"));
                    qualificationsData.put("endDate",
                        DateUtils.format(contractCounterpartQualificationsVo.getEndDate(), "yyyy-MM-dd"));
                    qualificationsData.put("forever",
                        "1".equals(contractCounterpartQualificationsVo.getForever()) ? "是" : "否");
                    qualificationsData.put("remarks", contractCounterpartQualificationsVo.getRemarks());
                    qualificationsDataList.add(qualificationsData);
                }
            }

            // 联系人信息
            List<ContractCounterpartContactsVo> contactsList =
                JsonUtil.getJsonToList(vo.getContacts(), ContractCounterpartContactsVo.class);
            if (contactsList != null) {
                for (ContractCounterpartContactsVo contractCounterpartContactsVo : contactsList) {
                    Map<String, String> contactsData = new HashMap<>();
                    contactsData.put("name", contractCounterpartContactsVo.getName());
                    contactsData.put("tel", contractCounterpartContactsVo.getTel());
                    contactsData.put("remarks", contractCounterpartContactsVo.getRemarks());
                    contactsDataList.add(contactsData);
                }
            }

            Integer maxSize = 1;
            if (qualificationsDataList.size() > maxSize) {
                maxSize = qualificationsDataList.size();
            }
            if (financeDataList.size() > maxSize) {
                maxSize = financeDataList.size();
            }
            if (contactsDataList.size() > maxSize) {
                maxSize = contactsDataList.size();
            }
            eb.addNoneRow().addOneCell(String.valueOf(index), rowIndex, 0, rowIndex + maxSize - 1, 0)
                .addOneCell(basicDataList.get(0).get("contractCounterpartName"), rowIndex, 1, rowIndex + maxSize - 1, 1)
                // .addOneCell(basicDataList.get(0).get("contractCounterpartCode"), rowIndex, 2,
                // rowIndex + maxSize - 1, 2)
                .addOneCell(basicDataList.get(0).get("uscc"), rowIndex, 2, rowIndex + maxSize - 1, 2)
                .addOneCell(basicDataList.get(0).get("businessStatus"), rowIndex, 3, rowIndex + maxSize - 1, 3)
                .addOneCell(basicDataList.get(0).get("legalPersonName"), rowIndex, 4, rowIndex + maxSize - 1, 4)
                .addOneCell(basicDataList.get(0).get("legalPersonIdCard"), rowIndex, 5, rowIndex + maxSize - 1, 5)
                .addOneCell(basicDataList.get(0).get("companyType"), rowIndex, 6, rowIndex + maxSize - 1, 6)
                .addOneCell(basicDataList.get(0).get("contractCounterpartHead"), rowIndex, 7, rowIndex + maxSize - 1, 7)
                .addOneCell(detailDataList.get(0).get("businessStartDate"), rowIndex, 8, rowIndex + maxSize - 1, 8)
                .addOneCell(detailDataList.get(0).get("businessEndDate"), rowIndex, 9, rowIndex + maxSize - 1, 9)
                .addOneCell(detailDataList.get(0).get("businessScope"), rowIndex, 10, rowIndex + maxSize - 1, 10)
                .addOneCell(detailDataList.get(0).get("forever"), rowIndex, 11, rowIndex + maxSize - 1, 11);
            detailDataList.remove(0);
            eb.addRows(financeDataList, financeCellNames, rowIndex, 12);
            if (financeDataList.size() > 0) {
                financeDataList.remove(0);
            }
            eb.addRows(contactsDataList, contactsCellNames, rowIndex, 14);
            if (contactsDataList.size() > 0) {
                contactsDataList.remove(0);
            }
            eb.addRows(qualificationsDataList, qualificationsCellNames, rowIndex, 17);
            rowIndex = rowIndex + maxSize;
            index = index + 1;

        }

        try {
            eb.getWorkbook().write(response.getOutputStream());
        } catch (IOException e) {
            log.error("导出相对方信息失败", e);
        }
    }

    @ApiOperation("导入相对方信息")
    @ApiImplicitParams({@ApiImplicitParam(name = "file", value = "导入文件", dataType = "java.io.File", required = true),})
    @Log(title = "导入相对方", businessType = BusinessType.IMPORT)
    @SaCheckPermission("conf:contractCounterpart:import")
    @PostMapping("/importData")
    public R<Void> importData(@RequestPart("file") MultipartFile file, boolean updateSupport) throws Exception {
        ExcelResult<TContractCounterpartImportVo> result = ExcelUtil.importExcel(file.getInputStream(),
            TContractCounterpartImportVo.class, new CounterPartImportListener(updateSupport));
        return R.ok(result.getAnalysis());
    }

    @ApiOperation("下载导入模板")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "相对方数据", TContractCounterpartImportVo.class, response);
    }

    @ApiOperation("拉黑相对方")
    @SaCheckPermission("conf:contractCounterpart:ban")
    @PostMapping("/ban")
    public void ban(@RequestBody JSONObject object) {
        String banReason = object.getStr("banReason");
        String id = object.getStr("id");
        this.iTContractCounterpartService.ban(id, banReason);

    }

    @ApiOperation("拉白相对方")
    @SaCheckPermission("conf:contractCounterpart:ban")
    @PostMapping("/unBan")
    public void unBan(@RequestBody JSONObject object) {
        String id = object.getStr("id");
        this.iTContractCounterpartService.unBan(id);
    }

    /**
     * 获取相对方详细信息
     */
    @ApiOperation("获取相对方详细信息")
    @SaCheckPermission("conf:contractCounterpart:query")
    @GetMapping("/{id}")
    public R<TContractCounterpartVo>
        getInfo(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") String id) {
        return R.ok(iTContractCounterpartService.queryById(id));
    }

    /**
     * 新增相对方
     */
    @ApiOperation("新增相对方")
    @SaCheckPermission("conf:contractCounterpart:add")
    @Log(title = "相对方", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated @RequestBody TContractCounterpartBo bo) {
        return toAjax(iTContractCounterpartService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改相对方
     */
    @ApiOperation("修改相对方")
    @SaCheckPermission("conf:contractCounterpart:edit")
    @Log(title = "相对方", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated @RequestBody TContractCounterpartBo bo) {
        return toAjax(iTContractCounterpartService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 状态修改
     */
    @ApiOperation("状态修改")
    @SaCheckPermission("conf:contractCounterpart:edit")
    @Log(title = "相对方", businessType = BusinessType.UPDATE)
    @PutMapping("/changeStatus")
    public R<Void> changeStatus(@RequestBody TContractCounterpartBo bo) {
        return toAjax(iTContractCounterpartService.updateStauts(bo));
    }

    /**
     * 删除相对方
     */
    @ApiOperation("删除相对方")
    @SaCheckPermission("conf:contractCounterpart:remove")
    @Log(title = "相对方", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串") @NotEmpty(message = "主键不能为空") @PathVariable String[] ids) {
        return toAjax(iTContractCounterpartService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    @ApiOperation("隐藏相对方")
    @GetMapping("/hide")
    public R<Void> hide() {
        this.iTContractCounterpartService.hide();
        return R.ok();
    }

    @ApiOperation("显示相对方")
    @GetMapping("/show")
    public R<Void> show() {
        this.iTContractCounterpartService.show();
        return R.ok();
    }

    public static CellStyle getHeaderStyle(Workbook workbook) {
        CellStyle titleStyle = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setFontHeightInPoints((short)30);
        titleStyle.setFont(font);
        titleStyle.setAlignment(HorizontalAlignment.CENTER);
        titleStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        return titleStyle;
    }
}
