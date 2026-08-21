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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.excel.util.DateUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.entity.SysDictData;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.BeanCopyUtils;
import com.ruoyi.common.utils.JsonUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.contract.domain.ContractAuditForm;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.bo.ContractBookBo;
import com.ruoyi.contract.domain.vo.ContractBookVo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.enums.ContractEnums.FulfilStatusEnums;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.form.domain.bo.FormBo;
import com.ruoyi.form.domain.vo.FormVo;
import com.ruoyi.form.service.IFormService;
import com.ruoyi.system.service.ISysDictTypeService;

import cn.afterturn.easypoi.excel.ExcelBuilder;
import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 合同台账Controller
 *
 * @author zhaoxinms
 */
@Slf4j
@Validated
@Api(value = "合同台账", tags = {"合同台账"})
@RequiredArgsConstructor
@RestController
@RequestMapping({"/contract/book", "/contract/contractBook"})
public class ContractBookController extends BaseController {

    private final ContractDraftMapper contractDraftMapper;
    private final IFormService formService;
    private final ISysDictTypeService sysDictTypeService;

    /**
     * 查询合同台账列表
     */
    @ApiOperation("查询合同台账列表")
    @SaCheckPermission("contract:report:list")
    @GetMapping("/list")
    public TableDataInfo<ContractBookVo> list(ContractBookBo bo, PageQuery pageQuery) {
        Page<ContractBookVo> result = contractDraftMapper.bookPage(pageQuery.build(), buildQueryWrapper(bo));
        return TableDataInfo.build(result);
    }

    /**
     * 导出合同台账列表
     */
    @ApiOperation("导出合同台账列表")
    @SaCheckPermission("contract:report:list")
    @Log(title = "合同台账", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ContractBookBo bo, HttpServletResponse response) {
        List<ContractBookVo> list = contractDraftMapper.bookList(buildQueryWrapper(bo));
        packageData(list);

        Workbook workbook = createExcel(list).getWorkbook();
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        try {
            workbook.write(response.getOutputStream());
        } catch (IOException e) {
            log.error("导出合同台账失败", e);
        } finally {
            try {
                workbook.close();
            } catch (IOException e) {
                log.warn("关闭合同台账导出工作簿失败", e);
            }
        }
    }

    private QueryWrapper<ContractDraft> buildQueryWrapper(ContractBookBo bo) {
        QueryWrapper<ContractDraft> lqw = new QueryWrapper<>();
        lqw.in("a.contract_status", defaultLedgerStatus());
        lqw.like(StringUtils.isNotBlank(bo.getContractName()), "a.contract_name", bo.getContractName());
        lqw.like(StringUtils.isNotBlank(bo.getContractCode()), "a.contract_code", bo.getContractCode());
        applyContractTypeFilter(lqw, bo);
        lqw.like(StringUtils.isNotBlank(bo.getContractTypeName()), "a.contract_type_name", bo.getContractTypeName());
        lqw.like(StringUtils.isNotBlank(bo.getSubject()), "a.subject_names", bo.getSubject());
        lqw.like(StringUtils.isNotBlank(bo.getPartner()), "a.partner_names", bo.getPartner());
        lqw.like(StringUtils.isNotBlank(bo.getDrafterName()), "a.drafter_name", bo.getDrafterName());
        lqw.eq(StringUtils.isNotBlank(bo.getDrafterId()), "a.drafter_id", bo.getDrafterId());
        lqw.eq(StringUtils.isNotBlank(bo.getDrafterDepartId()), "a.drafter_depart_id", bo.getDrafterDepartId());
        lqw.like(StringUtils.isNotBlank(bo.getProjectName()), "COALESCE(a.project_name, b.project_name)",
            bo.getProjectName());
        lqw.like(StringUtils.isNotBlank(bo.getProjectCode()), "a.project_code", bo.getProjectCode());
        lqw.like(StringUtils.isNotBlank(bo.getArchivesName()), "ar.archives_name", bo.getArchivesName());
        lqw.eq(StringUtils.isNotBlank(bo.getArchivesId()), "a.contract_archives_id", bo.getArchivesId());
        lqw.eq(StringUtils.isNotBlank(bo.getArchiveId()), "a.contract_archives_id", bo.getArchiveId());
        lqw.eq(StringUtils.isNotBlank(bo.getRelatedType()), "a.related_type", bo.getRelatedType());
        lqw.like(StringUtils.isNotBlank(bo.getRelatedContractName()), "a.related_contract_name",
            bo.getRelatedContractName());
        lqw.like(StringUtils.isNotBlank(bo.getRelatedContractCode()), "a.related_contract_code",
            bo.getRelatedContractCode());
        lqw.eq(StringUtils.isNotBlank(bo.getInouttype()), "a.inouttype", bo.getInouttype());
        lqw.like(StringUtils.isNotBlank(bo.getRemarks()), "a.remarks", bo.getRemarks());
        lqw.in(bo.getContractStatus() != null && !bo.getContractStatus().isEmpty(), "a.contract_status",
            bo.getContractStatus());
        if (StringUtils.isNotBlank(bo.getSearchKey())) {
            lqw.and(wrapper -> wrapper.like("a.contract_name", bo.getSearchKey()).or().like("a.contract_code",
                bo.getSearchKey()));
        }
        between(lqw, "a.create_time", bo.getCreateTimeRange());
        between(lqw, "a.effective_time", bo.getEffectiveTimeRange());
        between(lqw, "a.end_time", bo.getEndTimeRange());
        lqw.eq("a.del_flag", "0");

        boolean ordered = false;
        ordered = applyOrder(lqw, bo.getCreateTimeOrder(), "b.create_time") || ordered;
        ordered = applyOrder(lqw, bo.getEffectiveTimeOrder(), "a.effective_time") || ordered;
        ordered = applyOrder(lqw, bo.getContractApprovePassTimeOrder(), "a.contract_approve_pass_time") || ordered;
        ordered = applyOrder(lqw, bo.getEndTimeOrder(), "a.end_time") || ordered;
        if (!ordered) {
            lqw.orderByDesc("a.contract_approve_pass_time");
            lqw.orderByDesc("a.create_time");
        }
        lqw.orderByAsc("a.id");
        return lqw;
    }

    private List<String> defaultLedgerStatus() {
        return Arrays.asList(ContractEnums.ContractStatusEnums.fulfil.getIndex(),
            ContractEnums.ContractStatusEnums.suspend.getIndex(), ContractEnums.ContractStatusEnums.done.getIndex(),
            ContractEnums.ContractStatusEnums.signed.getIndex(), ContractEnums.ContractStatusEnums.signing.getIndex(),
            ContractEnums.ContractStatusEnums.audit.getIndex(), ContractEnums.ContractStatusEnums.canceled.getIndex());
    }

    private void applyContractTypeFilter(QueryWrapper<ContractDraft> lqw, ContractBookBo bo) {
        if (StringUtils.isNotBlank(bo.getContractType())) {
            lqw.eq("a.contract_type", bo.getContractType());
            return;
        }
        if (bo.getContractTypeArray() == null || bo.getContractTypeArray().isEmpty()) {
            return;
        }
        List<String> searchArray = new ArrayList<>();
        for (String typeValue : bo.getContractTypeArray()) {
            if (StringUtils.isBlank(typeValue)) {
                continue;
            }
            String json = typeValue.trim().startsWith("[") ? typeValue : "[" + typeValue + "]";
            List<String> typePath = JsonUtils.parseArray(json, String.class);
            if (typePath != null && !typePath.isEmpty()) {
                searchArray.add(JsonUtils.toJsonString(typePath));
            }
        }
        lqw.in(!searchArray.isEmpty(), "a.contract_type", searchArray);
    }

    private List<ContractBookVo> packageData(List<ContractBookVo> vos) {
        List<FormVo> forms = formService.queryList(new FormBo());
        if (forms == null) {
            forms = Collections.emptyList();
        }
        Map<Long, FormVo> typeMap =
            forms.stream().collect(Collectors.toMap(FormVo::getId, form -> form, (first, second) -> first));

        Map<String, String> inoutData = dictMap("CONTRACT_IN_OUT_CASH");
        Map<String, String> currencyData = dictMap("CONTRACT_CURRENCY");
        Map<String, String> statusData = dictMap("CONTRACT_STATUS");
        Map<String, String> disputeStatusData = dictMap("DISPUTE_STATUS");
        Map<String, String> invoiceData = dictMap("INVOICE_TYPE");
        for (ContractBookVo vo : vos) {
            fillFromAuditForm(vo);
            vo.setInouttype(dictLabel(inoutData, vo.getInouttype()));
            vo.setCurrency(dictLabel(currencyData, vo.getCurrency()));
            fillContractTypeName(vo, typeMap);
            vo.setContractStatusName(dictLabel(statusData, vo.getContractStatus()));
            if (StringUtils.isNotBlank(vo.getContractDisputeStatus())) {
                vo.setContractDisputeStatus(dictLabel(disputeStatusData, vo.getContractDisputeStatus()));
            }
            if (StringUtils.isNotBlank(vo.getInvoiceType())) {
                vo.setInvoiceType(dictLabel(invoiceData, vo.getInvoiceType()));
            }
        }
        return vos;
    }

    private Map<String, String> dictMap(String dictType) {
        List<SysDictData> dictData = sysDictTypeService.selectDictDataByType(dictType);
        if (dictData == null) {
            return Collections.emptyMap();
        }
        return dictData.stream().collect(Collectors.toMap(SysDictData::getDictValue, SysDictData::getDictLabel,
            (first, second) -> first));
    }

    private String dictLabel(Map<String, String> dictData, String value) {
        if (StringUtils.isBlank(value)) {
            return "";
        }
        return dictData.getOrDefault(value, value);
    }

    private void fillFromAuditForm(ContractBookVo vo) {
        ContractAuditForm auditForm = vo.getAuditForm();
        if (auditForm == null) {
            return;
        }
        if (StringUtils.isBlank(vo.getSubjectNames())) {
            vo.setSubjectNames(auditForm.getSubjectNames());
        }
        if (StringUtils.isBlank(vo.getPartnerNames())) {
            vo.setPartnerNames(auditForm.getPartnerNames());
        }
        if (StringUtils.isBlank(vo.getCurrency())) {
            vo.setCurrency(auditForm.getCurrency());
        }
        if (StringUtils.isBlank(vo.getInouttype())) {
            vo.setInouttype(auditForm.getInouttype());
        }
        if (StringUtils.isBlank(vo.getAmount())) {
            vo.setAmount(auditForm.getAmount());
        }
        if (vo.getEffectiveTime() == null) {
            vo.setEffectiveTime(auditForm.getEffectiveTime());
        }
        if (vo.getEndTime() == null) {
            vo.setEndTime(auditForm.getEndTime());
        }
    }

    private void fillContractTypeName(ContractBookVo vo, Map<Long, FormVo> typeMap) {
        if (StringUtils.isBlank(vo.getContractType())) {
            return;
        }
        List<String> types = JsonUtils.parseArray(vo.getContractType(), String.class);
        if (types == null || types.isEmpty()) {
            return;
        }
        try {
            FormVo form = typeMap.get(Long.valueOf(types.get(types.size() - 1)));
            if (form != null) {
                vo.setContractTypeName(form.getName());
            }
        } catch (NumberFormatException e) {
            log.warn("合同类型解析失败，contractType={}", vo.getContractType());
        }
    }

    public ExcelBuilder createExcel(List<ContractBookVo> vos) {
        int maxPartner = 0;
        int maxSubject = 0;
        int maxChange = 0;

        for (ContractBookVo vo : vos) {
            maxPartner = Math.max(maxPartner, splitCsv(vo.getPartnerNames()).length);
            maxSubject = Math.max(maxSubject, splitCsv(vo.getSubjectNames()).length);
        }

        ExcelBuilder eb = ExcelBuilder.create().setRowHeight(20);
        String[] header1 =
            {"序号", "合同编号", "合同递交日期", "合同申请人", "申请人部门", "合同类型", "合同名称", "是否为公司模板", "合同账期", "项目名称", "项目编号", "项目经理"};
        String[] header2 =
            {"合同摘要", "合同状态", "合同生效日期", "合同终止日期", "合同期限", "有无自动续签", "续签条款", "合同金额", "合同税率", "发票类型", "合同履行状态", "作废原因"};
        String[] archiveKey = {"归档档案库"};

        String[] disputeHeader = {"纠纷状态", "纠纷说明", "纠纷登记时间"};
        List<String> partner = numberedHeaders("合作方", maxPartner);
        List<String> subject = numberedHeaders("签约主体", maxSubject);
        List<String> change = new ArrayList<>();
        for (int i = 0; i < maxChange; i++) {
            change.add("变更单编号" + (i + 1));
            change.add("变更类型" + (i + 1));
            change.add("变更事由" + (i + 1));
            change.add("变更状态" + (i + 1));
        }

        int totalRow = header1.length + subject.size() + partner.size() + header2.length + disputeHeader.length
            + archiveKey.length + change.size();
        eb.addOneRow("合同台账报表", totalRow, 50, getHeaderStyle(eb.getWorkbook()));
        eb.addNoneRow();
        eb.addCells(header1, 1, 0);
        eb.addCells(subject, 1, header1.length);
        eb.addCells(partner, 1, header1.length + subject.size());
        eb.addCells(header2, 1, header1.length + subject.size() + partner.size());
        eb.addCells(disputeHeader, 1, header1.length + subject.size() + partner.size() + header2.length);
        eb.addCells(change, 1,
            header1.length + subject.size() + partner.size() + header2.length + disputeHeader.length);
        eb.addCells(archiveKey, 1,
            header1.length + subject.size() + partner.size() + header2.length + disputeHeader.length + change.size());

        int row = 2;
        int index = 1;
        for (ContractBookVo vo : vos) {
            eb.addNoneRow();
            addBaseColumns(eb, vo, row, index);
            eb.addCells(splitCsv(vo.getSubjectNames()), row, header1.length);
            eb.addCells(splitCsv(vo.getPartnerNames()), row, header1.length + subject.size());

            int currentIndex = header1.length + subject.size() + partner.size();
            addBusinessColumns(eb, vo, row, currentIndex);
            currentIndex += header2.length;
            addDisputeColumns(eb, vo, row, currentIndex);
            currentIndex += disputeHeader.length + change.size();
            eb.addOneCell(value(vo.getArchivesName()), row, currentIndex);

            row++;
            index++;
        }
        return eb;
    }

    private void addBaseColumns(ExcelBuilder eb, ContractBookVo vo, int row, int index) {
        eb.addOneCell(String.valueOf(index), row, 0);
        eb.addOneCell(value(vo.getContractCode()), row, 1);
        ContractAuditForm auditForm = vo.getAuditForm();
        if (auditForm != null) {
            eb.addOneCell(formatDate(auditForm.getCreateTime()), row, 2);
            eb.addOneCell(value(auditForm.getApplyUserName()), row, 3);
            eb.addOneCell(value(auditForm.getApplyDeptName()), row, 4);
        }
        eb.addOneCell(value(vo.getContractTypeName()), row, 5);
        eb.addOneCell(value(vo.getContractName()), row, 6);
        eb.addOneCell(value(vo.getIsTemplate()), row, 7);
        eb.addOneCell(value(vo.getMoneyPeriod()), row, 8);
        eb.addOneCell(value(vo.getProjectName()), row, 9);
        eb.addOneCell(value(vo.getProjectCode()), row, 10);
        eb.addOneCell(value(vo.getProjectManager()), row, 11);
    }

    private void addBusinessColumns(ExcelBuilder eb, ContractBookVo vo, int row, int currentIndex) {
        eb.addOneCell(value(vo.getRemarks()), row, currentIndex);
        eb.addOneCell(value(vo.getContractStatusName()), row, currentIndex + 1);
        eb.addOneCell(formatDate(vo.getEffectiveTime()), row, currentIndex + 2);
        eb.addOneCell(formatDate(vo.getEndTime()), row, currentIndex + 3);
        if (vo.getEffectiveTime() != null && vo.getEndTime() != null) {
            eb.addOneCell(String.valueOf(DateUtil.between(vo.getEffectiveTime(), vo.getEndTime(), DateUnit.DAY)), row,
                currentIndex + 4);
        }
        eb.addOneCell(StringUtils.isBlank(vo.getRenewal()) ? "" : ("Y".equals(vo.getRenewal()) ? "是" : "否"), row,
            currentIndex + 5);
        eb.addOneCell(value(vo.getRenewalText()), row, currentIndex + 6);
        eb.addOneCell(value(vo.getAmount()), row, currentIndex + 7);
        eb.addOneCell(StringUtils.isBlank(vo.getTax()) ? "" : vo.getTax() + "%", row, currentIndex + 8);
        eb.addOneCell(value(vo.getInvoiceType()), row, currentIndex + 9);
        eb.addOneCell(fulfilStatusName(vo), row, currentIndex + 10);
        eb.addOneCell(value(vo.getContractCancelRemark()), row, currentIndex + 11);
    }

    private String fulfilStatusName(ContractBookVo vo) {
        if (!ContractEnums.ContractStatusEnums.fulfil.getIndex().equals(vo.getContractStatus())) {
            return "";
        }
        ContractDraftVo draftVo = BeanCopyUtils.copy(vo, ContractDraftVo.class);
        if (draftVo == null || StringUtils.isBlank(draftVo.getFulfilStatus())) {
            return "";
        }
        try {
            return FulfilStatusEnums.findEnumByindex(draftVo.getFulfilStatus()).getName();
        } catch (IllegalArgumentException e) {
            return "";
        }
    }

    private void addDisputeColumns(ExcelBuilder eb, ContractBookVo vo, int row, int currentIndex) {
        eb.addOneCell(value(vo.getContractDisputeStatus()), row, currentIndex);
        eb.addOneCell(value(vo.getContractDisputesReason()), row, currentIndex + 1);
        eb.addOneCell(formatDate(vo.getDisputesRegisterTime()), row, currentIndex + 2);
    }

    private List<String> numberedHeaders(String prefix, int count) {
        List<String> headers = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            headers.add(prefix + (i + 1));
        }
        return headers;
    }

    private String[] splitCsv(String value) {
        if (StringUtils.isBlank(value)) {
            return new String[0];
        }
        return Arrays.stream(value.split(",")).map(String::trim).filter(StringUtils::isNotBlank).toArray(String[]::new);
    }

    private String formatDate(Date date) {
        return date == null ? "" : DateUtils.format(date, "yyyy-MM-dd");
    }

    private String value(String value) {
        return value == null ? "" : value;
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

    private void between(QueryWrapper<ContractDraft> lqw, String column, List<Long> range) {
        if (range != null && range.size() == 2 && range.get(0) != null && range.get(1) != null) {
            lqw.between(column, new Date(range.get(0)), new Date(range.get(1)));
        }
    }

    private boolean applyOrder(QueryWrapper<ContractDraft> lqw, String order, String column) {
        if ("ascending".equals(order) || "asc".equalsIgnoreCase(order)) {
            lqw.orderByAsc(column);
            return true;
        }
        if ("descending".equals(order) || "desc".equalsIgnoreCase(order)) {
            lqw.orderByDesc(column);
            return true;
        }
        return false;
    }
}
