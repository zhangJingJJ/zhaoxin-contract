package com.ruoyi.report.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletResponse;

import org.apache.poi.EncryptedDocumentException;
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
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.entity.SysDictData;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.service.DictService;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.BeanCopyUtils;
import com.ruoyi.common.utils.JsonUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.contract.domain.ContractChangeForm;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.ContractRemarks;
import com.ruoyi.contract.domain.bo.ContractBookBo;
import com.ruoyi.contract.domain.vo.ContractBookVo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.enums.ChangeEnums;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.enums.ContractEnums.FulfilStatusEnums;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.service.IContractDraftService;
import com.ruoyi.form.domain.FormField;
import com.ruoyi.form.domain.bo.FormBo;
import com.ruoyi.form.domain.vo.FormVo;
import com.ruoyi.form.service.IFormFieldService;
import com.ruoyi.form.service.IFormService;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.system.service.ISysDictTypeService;

import cn.afterturn.easypoi.excel.ExcelBuilder;
import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

/**
 * 合同台账
 */
@Validated
@Api(value = "合同台账", tags = {"合同台账"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/contractBook")
public class ContractBookController extends BaseController {

    private final IContractDraftService iContractDraftService;
    private final IFormFieldService formFieldServiceImpl;
    private final ContractDraftMapper contractDraftMapper;
    private final DictService dictService;
    private final IFormService formService;
    private final ISysConfigService sysConfigService;
    private final ISysDictTypeService sysDictTypeService;

    /**
     * 查询所有字段
     */
    @ApiOperation("所有可以显示的字段")
    @SaCheckPermission("contract:report:list")
    @GetMapping("/field")
    public void field() {
        // 封装扩展字段
        List<FormField> fields = formFieldServiceImpl.getAll();
        // 封装基础字段
    }

    /**
     * 查询合同台账
     */
    @ApiOperation("查询合同台账")
    @SaCheckPermission("contract:report:list")
    @GetMapping("/list")
    public TableDataInfo<ContractBookVo> list(ContractBookBo bo, PageQuery pageQuery) {
        QueryWrapper<ContractDraft> lqw = this.buildQuery(bo);
        if ("ascending".equals(bo.getCreateTimeOrder())) {
            lqw.orderByAsc("b.create_time");
        }
        if ("descending".equals(bo.getCreateTimeOrder())) {
            lqw.orderByDesc("b.create_time");
        }
        if ("ascending".equals(bo.getEffectiveTimeOrder())) {
            lqw.orderByAsc("b.EFFECTIVE_TIME");
        }
        if ("descending".equals(bo.getEffectiveTimeOrder())) {
            lqw.orderByDesc("b.EFFECTIVE_TIME");
        }
        if ("ascending".equals(bo.getContractApprovePassTimeOrder())) {
            lqw.orderByAsc("a.CONTRACT_APPROVE_PASS_TIME");
        }
        if ("descending".equals(bo.getContractApprovePassTimeOrder())) {
            lqw.orderByDesc("a.CONTRACT_APPROVE_PASS_TIME");
        }
        if ("ascending".equals(bo.getEndTimeOrder())) {
            lqw.orderByAsc("a.end_time");
        }
        if ("descending".equals(bo.getEndTimeOrder())) {
            lqw.orderByDesc("a.end_time");
        }
        lqw.orderByAsc("a.id");
        if (StringUtils.isNotEmpty(bo.getSearchKey())) {
            lqw.and(queryWrapper -> queryWrapper.like("a.contract_code", bo.getSearchKey()).or().like("a.contract_name",
                bo.getSearchKey()));
        }
        Page<ContractBookVo> result = contractDraftMapper.bookPage(pageQuery.build(), lqw);
        this.packageData(result.getRecords());
        return TableDataInfo.build(result);
    }

    private QueryWrapper<ContractDraft> buildQuery(ContractBookBo bo) {
        QueryWrapper<ContractDraft> lqw = Wrappers.query();
        List<String> status = new ArrayList<String>();
        status.add(ContractEnums.ContractStatusEnums.fulfil.getIndex());
        status.add(ContractEnums.ContractStatusEnums.suspend.getIndex());
        status.add(ContractEnums.ContractStatusEnums.done.getIndex());
        status.add(ContractEnums.ContractStatusEnums.signed.getIndex());
        status.add(ContractEnums.ContractStatusEnums.signing.getIndex());
        status.add(ContractEnums.ContractStatusEnums.audit.getIndex());
        status.add(ContractEnums.ContractStatusEnums.canceled.getIndex());

        lqw.in("a.contract_status", status);
        lqw.like(StringUtils.isNotBlank(bo.getContractName()), "a.contract_name", bo.getContractName());
        lqw.like(StringUtils.isNotBlank(bo.getContractCode()), "a.contract_code", bo.getContractCode());
        if (bo.getContractTypeArray() != null) {
            List<String> searchArray = new ArrayList<String>();
            for (String s : bo.getContractTypeArray()) {
                List<String> sList = JsonUtils.parseArray("[" + s + "]", String.class);
                searchArray.add(JsonUtils.toJsonString(sList));
            }
            lqw.in("a.contract_type", searchArray);
        }
        if (bo.getContractStatus() != null) {
            lqw.in("a.contract_status", bo.getContractStatus());
        }
        if (bo.getEffectiveTimeRange() != null && bo.getEffectiveTimeRange().size() == 2) {
            lqw.between("a.effective_time", new Date(bo.getEffectiveTimeRange().get(0)),
                new Date(bo.getEffectiveTimeRange().get(1)));
        }
        if (bo.getEndTimeRange() != null && bo.getEndTimeRange().size() == 2) {
            lqw.between("a.end_time", new Date(bo.getEndTimeRange().get(0)), new Date(bo.getEndTimeRange().get(1)));
        }
        lqw.eq(StringUtils.isNotBlank(bo.getInouttype()), "a.inouttype", bo.getInouttype());
        lqw.like(StringUtils.isNotBlank(bo.getSubject()), "a.subject_names", bo.getSubject());
        lqw.like(StringUtils.isNotBlank(bo.getPartner()), "a.partner_names", bo.getPartner());
        lqw.like(StringUtils.isNotEmpty(bo.getRemarks()), "a.remarks", bo.getRemarks());
        lqw.like(StringUtils.isNotEmpty(bo.getProjectName()), "a.project_name", bo.getProjectName());
        lqw.eq(StringUtils.isNotEmpty(bo.getArchiveId()), "a.contract_archives_id", bo.getArchiveId());
        lqw.eq(StringUtils.isNotEmpty(bo.getDrafterDepartId()), "a.drafter_depart_id", bo.getDrafterDepartId());
        lqw.eq("a.del_flag", "0");
        return lqw;
    }

    private List<ContractBookVo> packageData(List<ContractBookVo> vos) {
        List<FormVo> forms = formService.queryList(new FormBo());
        Map<Long, FormVo> typeMap = forms.stream().collect(Collectors.toMap(FormVo::getId, FormVo -> FormVo));

        List<SysDictData> inoutData = sysDictTypeService.selectDictDataByType("CONTRACT_IN_OUT_CASH");
        List<SysDictData> currencyData = sysDictTypeService.selectDictDataByType("CONTRACT_CURRENCY");
        List<SysDictData> statusData = sysDictTypeService.selectDictDataByType("CONTRACT_STATUS");
        List<SysDictData> disputeStatusData = sysDictTypeService.selectDictDataByType("DISPUTE_STATUS");
        List<SysDictData> invoiceData = sysDictTypeService.selectDictDataByType("INVOICE_TYPE");
        for (ContractBookVo vo : vos) {

            // 封装收支类型
            String inoutTypeName = "";
            for (SysDictData dict : inoutData) {
                if (vo.getInouttype().equals(dict.getDictValue())) {
                    inoutTypeName = dict.getDictLabel();
                }
            }
            vo.setInouttype(inoutTypeName);

            // 封装币种信息
            String currencyName = "";
            for (SysDictData dict : currencyData) {
                if (vo.getCurrency().equals(dict.getDictValue())) {
                    currencyName = dict.getDictLabel();
                }
            }
            vo.setCurrency(currencyName);

            // 封装合同类型
            List<String> types = JsonUtils.parseArray(vo.getContractType(), String.class);
            vo.setContractTypeName(typeMap.get(Long.valueOf(types.get(types.size() - 1))).getName());
            // 封装合同状态
            String status = "";
            for (SysDictData dict : statusData) {
                if (vo.getContractStatus().equals(dict.getDictValue())) {
                    status = dict.getDictLabel();
                }
            }
            vo.setContractStatusName(status);

            // 纠纷状态
            if (StringUtils.isNotEmpty(vo.getContractDisputeStatus())) {
                for (SysDictData dict : disputeStatusData) {
                    if (vo.getContractDisputeStatus().equals(dict.getDictValue())) {
                        vo.setContractDisputeStatus(dict.getDictLabel());
                    }
                }
            }

            if (StringUtils.isNotEmpty(vo.getInvoiceType())) {
                for (SysDictData dict : invoiceData) {
                    if (vo.getInvoiceType().equals(dict.getDictValue())) {
                        vo.setInvoiceType(dict.getDictLabel());
                    }
                }
            }
        }
        return vos;
    }

    /**
     * 导出合同台账
     * 
     * @throws IOException
     * @throws EncryptedDocumentException
     */
    @ApiOperation("导出台账")
    @SaCheckPermission("contract:report:list")
    @Log(title = "导出台账", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ContractBookBo bo, HttpServletResponse response) throws EncryptedDocumentException, IOException {
        // if(bo.getEffectiveTimeRange() == null) {
        // throw new ServiceException("台账导出必须选择合同的生效时间范围");
        // }
        QueryWrapper<ContractDraft> lqw = this.buildQuery(bo);
        List<ContractBookVo> list = contractDraftMapper.bookList(lqw);
        List<ContractRemarks> remarks = contractDraftMapper.contractRemarkList(lqw);
        Map<Long, List<ContractRemarks>> remarksMap =
            remarks.stream().collect(Collectors.groupingBy(ContractRemarks::getContractId));

        for (ContractBookVo vo : list) {
            if (remarksMap.containsKey(Long.valueOf(vo.getId()))) {
                vo.setContractRemarks(remarksMap.get(Long.valueOf(vo.getId())));
            } else {
                vo.setContractRemarks(new ArrayList<ContractRemarks>());
            }
        }

        // 搜索变更记录
        List<String> changeStatus = new ArrayList<String>();
        changeStatus.add(ChangeEnums.ChangeStatusEnums.audit.getIndex());
        changeStatus.add(ChangeEnums.ChangeStatusEnums.signed.getIndex());
        changeStatus.add(ChangeEnums.ChangeStatusEnums.signing.getIndex());
        changeStatus.add(ChangeEnums.ChangeStatusEnums.done.getIndex());

        lqw.in("c.change_status", changeStatus);

        List<ContractChangeForm> changes = contractDraftMapper.bookChangeList(lqw);
        Map<Long, List<ContractChangeForm>> changeMaps =
            changes.stream().collect(Collectors.groupingBy(ContractChangeForm::getContractId));

        this.packageData(list);
        for (ContractBookVo vo : list) {
            if (changeMaps.containsKey(Long.valueOf(vo.getId()))) {
                vo.setChangeForm(changeMaps.get(Long.valueOf(vo.getId())));
            }
        }
        long end = System.currentTimeMillis();
        // 1.获取excel模板
        Workbook workbook = this.createExcel(list).getWorkbook();

        // 2.下载文件
        try {
            workbook.write(response.getOutputStream());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public ExcelBuilder createExcel(List<ContractBookVo> vos) {
        int maxPartner = 0;
        int maxSubject = 0;
        int maxChange = 0;

        // 遍历所有数据，获取最大得partner、subject、chang数量
        for (ContractBookVo vo : vos) {
            String[] partners = vo.getPartners().split(",");
            String[] subjects = vo.getPartners().split(",");
            if (partners.length > maxPartner) {
                maxPartner = partners.length;
            }
            if (subjects.length > maxSubject) {
                maxSubject = subjects.length;
            }
            if (vo.getChangeForm() != null && vo.getChangeForm().size() > maxChange) {
                maxChange = vo.getChangeForm().size();
            }
        }

        ExcelBuilder eb = ExcelBuilder.create().setRowHeight(20);

        //
        String[] header1 =
            {"序号", "合同编号", "合同递交日期", "合同申请人", "申请人部门", "合同类型", "合同名称", "是否为公司模板", "合同账期", "项目名称", "项目编号", "项目经理"};
        String[] header2 =
            {"合同摘要", "合同状态", "合同生效日期", "合同终止日期", "合同期限", "有无自动续签", "续签条款", "合同金额", "合同税率", "发票类型", "合同履行状态", "作废原因"};
        // 屏蔽掉备注字段
        // String[] header2 = {"合同摘要", "合同状态", "合同生效日期", "合同终止日期", "合同期限", "有无自动续签",
        // "合同金额","合同税率","发票类型","合同履行状态","备注","作废原因"};
        String extHeaderString = sysConfigService.selectConfigByKey("book.export.extHeader");
        String extKeyString = sysConfigService.selectConfigByKey("book.export.extKey");
        String[] extHeader = JSONUtil.parseArray(extHeaderString).toArray(new String[0]);
        String[] extKey = JSONUtil.parseArray(extKeyString).toArray(new String[0]);
        String[] archiveKey = {"归档档案库"};
        if (extHeader.length != extKey.length) {
            throw new ServiceException("台账导出设置异常，请检查系统配置项");
        }

        String[] disputeHeader = {"纠纷状态", "纠纷说明", "纠纷登记时间"};

        List<String> partner = new ArrayList<String>();
        List<String> subject = new ArrayList<String>();
        List<String> change = new ArrayList<String>();
        for (int i = 0; i < maxPartner; i++) {
            partner.add("合作方" + (i + 1));
        }
        for (int i = 0; i < maxSubject; i++) {
            subject.add("签约主体" + (i + 1));
        }

        for (int i = 0; i < maxChange; i++) {
            change.add("变更单编号" + (i + 1));
            change.add("变更类型" + (i + 1));
            change.add("变更事由" + (i + 1));
            change.add("变更状态" + (i + 1));
        }

        // 生成表头
        int totalRow = header1.length + subject.size() + partner.size() + header2.length + extHeader.length
            + disputeHeader.length + archiveKey.length + change.size();
        eb.addOneRow("合同台账报表", totalRow, 50, getHeaderStyle(eb.getWorkbook()));
        eb.addNoneRow();

        eb.addCells(header1, 1, 0);
        eb.addCells(subject, 1, header1.length);
        eb.addCells(partner, 1, header1.length + subject.size());
        eb.addCells(header2, 1, header1.length + subject.size() + partner.size());
        eb.addCells(extHeader, 1, header1.length + subject.size() + partner.size() + header2.length);
        eb.addCells(disputeHeader, 1,
            header1.length + subject.size() + partner.size() + extHeader.length + header2.length);
        eb.addCells(change, 1, header1.length + subject.size() + partner.size() + header2.length + extHeader.length
            + disputeHeader.length);
        eb.addCells(archiveKey, 1, header1.length + subject.size() + partner.size() + header2.length + extHeader.length
            + disputeHeader.length + change.size());

        // 添加导出的数据
        int row = 2;
        int index = 1;
        for (ContractBookVo vo : vos) {
            eb.addNoneRow();
            // 添加header1字段
            eb.addOneCell("" + index, row, 0);
            eb.addOneCell(vo.getContractCode(), row, 1);
            if (vo.getAuditForm() != null) {
                eb.addOneCell(DateUtils.format(vo.getAuditForm().getCreateTime(), "yyyy-MM-dd"), row, 2);
                eb.addOneCell(vo.getAuditForm().getApplyUserName(), row, 3);
                eb.addOneCell(vo.getAuditForm().getApplyDeptName(), row, 4);
            }
            eb.addOneCell(vo.getContractTypeName(), row, 5);
            eb.addOneCell(vo.getContractName(), row, 6);
            eb.addOneCell(vo.getIsTemplate(), row, 7);
            eb.addOneCell(vo.getMoneyPeriod(), row, 8);
            eb.addOneCell(vo.getProjectName(), row, 9);
            eb.addOneCell(vo.getProjectCode(), row, 10);
            eb.addOneCell(vo.getProjectManager(), row, 11);

            // 添加subject字段
            String[] subjects = vo.getSubjectNames().split(",");
            eb.addCells(subjects, row, header1.length);

            // 添加partner字段
            String[] partners = vo.getPartnerNames().split(",");
            eb.addCells(partners, row, header1.length + subject.size());

            // 添加header2字段
            // {"合同摘要", "合同状态", "合同生效日期", "合同终止日期", "合同期限", "有无自动续签","续签条款",
            // "合同金额","合同税率","发票类型","合同履行状态","备注"};
            int currentIndex = header1.length + subject.size() + partner.size();
            eb.addOneCell(vo.getRemarks(), row, currentIndex);
            eb.addOneCell(vo.getContractStatusName(), row, currentIndex + 1);
            eb.addOneCell(DateUtils.format(vo.getEffectiveTime(), "yyyy-MM-dd"), row, currentIndex + 2);
            eb.addOneCell(DateUtils.format(vo.getEndTime(), "yyyy-MM-dd"), row, currentIndex + 3);
            if (vo.getEndTime() != null) {
                eb.addOneCell(DateUtil.between(vo.getEffectiveTime(), vo.getEndTime(), DateUnit.DAY) + "", row,
                    currentIndex + 4);
            }
            eb.addOneCell("Y".equals(vo.getRenewal()) ? "是" : "否", row, currentIndex + 5);
            eb.addOneCell(vo.getRenewalText(), row, currentIndex + 6);
            eb.addOneCell(vo.getAmount(), row, currentIndex + 7);
            eb.addOneCell(vo.getTax() + "%", row, currentIndex + 8);
            eb.addOneCell(vo.getInvoiceType(), row, currentIndex + 9);
            ContractDraftVo draftVo = BeanCopyUtils.copy(vo, ContractDraftVo.class);
            if (vo.getContractStatus().equals(ContractEnums.ContractStatusEnums.fulfil.getIndex())) {

                eb.addOneCell(FulfilStatusEnums.findEnumByindex(draftVo.getFulfilStatus()).getName(), row,
                    currentIndex + 10);
            }

            StringBuilder remarkText = new StringBuilder();
            for (int i = 0; i < vo.getContractRemarks().size(); i++) {
                String date = DateUtils.format(vo.getContractRemarks().get(i).getCreateTime());
                remarkText.append(date + ":");
                remarkText.append("\r\n");
                remarkText.append(vo.getContractRemarks().get(i).getRemarks());
                if (i != (vo.getContractRemarks().size() - 1)) {
                    remarkText.append("\r\n");
                }
            }
            eb.addOneCell(vo.getContractCancelRemark(), row, currentIndex + 11);
            // 屏蔽掉备注字段
            // eb.addOneCell(remarkText.toString(), row, currentIndex+11);

            // 添加extData字段
            currentIndex = currentIndex + header2.length;
            JSONObject extData = JSONUtil.parseObj(vo.getExtData());
            for (int i = 0; i < extKey.length; i++) {
                if (extData.containsKey(extKey[i])) {
                    eb.addOneCell(extData.getStr(extKey[i]), row, currentIndex + i);
                } else {
                    eb.addOneCell("", row, currentIndex + i);
                }
            }

            // 添加dispute字段
            currentIndex = currentIndex + extKey.length;
            eb.addOneCell(vo.getContractDisputeStatus(), row, currentIndex);
            eb.addOneCell(vo.getContractDisputesReason(), row, currentIndex + 1);
            eb.addOneCell(DateUtils.format(vo.getDisputesRegisterTime(), "yyyy-MM-dd"), row, currentIndex + 2);

            // 添加change字段
            currentIndex = currentIndex + disputeHeader.length;
            int offset = 0;
            if (vo.getChangeForm() != null) {
                for (ContractChangeForm form : vo.getChangeForm()) {
                    eb.addOneCell(form.getChangeCode(), row, currentIndex + offset);
                    eb.addOneCell(ChangeEnums.ChangeTypeEnums.findEnumByindex(form.getChangeType()).getName(), row,
                        currentIndex + offset + 1);
                    eb.addOneCell(form.getChangeReason(), row, currentIndex + offset + 2);
                    eb.addOneCell(ChangeEnums.ChangeStatusEnums.findEnumByindex(form.getChangeStatus()).getName(), row,
                        currentIndex + offset + 3);
                    offset += 4;
                }
            }

            // 添加归属档案
            currentIndex = currentIndex + change.size();
            eb.addOneCell(vo.getArchivesName(), row, currentIndex);

            row = row + 1;
            index = index + 1;
        }
        return eb;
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
