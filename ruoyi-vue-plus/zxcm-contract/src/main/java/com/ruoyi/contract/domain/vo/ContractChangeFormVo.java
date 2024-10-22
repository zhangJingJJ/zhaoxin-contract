package com.ruoyi.contract.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.contract.model.ContractDetailSealModel;
import com.ruoyi.form.domain.vo.FormVo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 合同审批单视图对象 contract_change_form
 *
 * @author xiaolei
 * @date 2022-09-16
 */
@Data
@ApiModel("合同审批单视图对象")
@ExcelIgnoreUnannotated
public class ContractChangeFormVo {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    @ApiModelProperty("id")
    private Long id;

    /**
     * 合同历史id
     */
    @ExcelProperty(value = "合同历史id")
    @ApiModelProperty("合同历史id")
    private Long hisId;

    /**
     * 合同id
     */
    @ExcelProperty(value = "合同id")
    @ApiModelProperty("合同id")
    private Long contractId;

    /**
     * 合同id
     */
    @ExcelProperty(value = "变更单号")
    @ApiModelProperty("变更单号")
    private String changeCode;

    /**
     * 签约主体
     */
    @ExcelProperty(value = "签约主体")
    @ApiModelProperty("签约主体")
    private String subjects;

    /**
     * 合同相对方
     */
    @ExcelProperty(value = "合同相对方")
    @ApiModelProperty("合同相对方")
    private String partners;

    /**
     * 币种
     */
    @ExcelProperty(value = "币种")
    @ApiModelProperty("币种")
    private String currency;

    /**
     * 合同金额
     */
    @ExcelProperty(value = "合同金额")
    @ApiModelProperty("合同金额")
    private String amount;

    /**
     * 收支类型
     */
    @ExcelProperty(value = "收支类型")
    @ApiModelProperty("收支类型")
    private String inouttype;

    /**
     * 所属项目
     */
    @ExcelProperty(value = "所属项目")
    @ApiModelProperty("所属项目")
    private Long projectId;

    /**
     * 生效时间
     */
    @ExcelProperty(value = "生效时间")
    @ApiModelProperty("生效时间")
    private Date effectiveTime;

    /**
     * 截止时间
     */
    @ExcelProperty(value = "截止时间")
    @ApiModelProperty("截止时间")
    private Date endTime;

    /**
     * 盖章顺序
     */
    @ExcelProperty(value = "盖章顺序")
    @ApiModelProperty("盖章顺序")
    private String stampOrder;

    /**
     * 印章类型
     */
    @ExcelProperty(value = "印章类型")
    @ApiModelProperty("印章类型")
    private String stampType;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @ApiModelProperty("备注")
    private String remarks;

    /**
     * 扩展表单字段
     */
    @ExcelProperty(value = "扩展表单字段")
    @ApiModelProperty("扩展表单字段")
    private String extData;

    /**
     * 申请人
     */
    @ExcelProperty(value = "申请人")
    @ApiModelProperty("申请人")
    private String applyUserId;

    /**
     * 申请部门
     */
    @ExcelProperty(value = "申请部门")
    @ApiModelProperty("申请部门")
    private String applyDept;

    /**
     * 租户id
     */
    @ExcelProperty(value = "租户id")
    @ApiModelProperty("租户id")
    private String tenantId;

    /**
     * 申请人姓名
     */
    @ExcelProperty(value = "申请人姓名")
    @ApiModelProperty("申请人姓名")
    private String applyUserName;

    /**
     * 申请部门名
     */
    @ExcelProperty(value = "申请部门名")
    @ApiModelProperty("申请部门名")
    private String applyDeptName;

    /**
     * 扩展字段
     */
    @ExcelProperty(value = "扩展字段")
    @ApiModelProperty("扩展字段")
    private String extForm;

    /**
     * 文件上传
     */
    @ExcelProperty(value = "文件上传")
    @ApiModelProperty("文件上传")
    private String uploadFile;

    /**
     * 签约主体
     */
    @ExcelProperty(value = "签约主体")
    @ApiModelProperty("签约主体")
    private String subjectNames;

    /**
     * 相对方
     */
    @ExcelProperty(value = "相对方")
    @ApiModelProperty("相对方")
    private String partnerNames;

    /**
     * 合同名
     */
    @ExcelProperty(value = "合同名")
    @ApiModelProperty("合同名")
    private String contractName;

    /**
     * 变更原因
     */
    @ExcelProperty(value = "变更原因")
    @ApiModelProperty("变更原因")
    private String changeReason;

    /**
     * 是否中止原合同任务
     */
    @ExcelProperty(value = "是否中止原合同任务")
    @ApiModelProperty("是否中止原合同任务")
    private String stopTaskFlag;

    /**
     * 要中止的任务
     */
    @ExcelProperty(value = "要中止的任务")
    @ApiModelProperty("要中止的任务")
    private String stopTaskIds;

    /**
     * 是否需要盖章
     */
    @ExcelProperty(value = "是否需要盖章")
    @ApiModelProperty("是否需要盖章")
    private String stampFlag;

    /**
     * 变更类型
     */
    @ExcelProperty(value = "变更类型")
    @ApiModelProperty("变更类型")
    private String changeType;

    /**
     * 合同类型
     */
    @ApiModelProperty("合同类型")
    private FormVo form;

    /**
     * 变更状态
     */
    @ApiModelProperty("变更状态")
    private String changeStatus;

    /**
     * 变更用印状态
     */
    @ApiModelProperty("变更用印状态")
    private String changeStampStatus;

    /**
     * 变更复核状态
     */
    @ApiModelProperty("变更复核状态")
    private String changeReviewStatus;

    /**
     * 变更审核状态
     */
    @ApiModelProperty("变更审核状态")
    private String changeAuditStatus;

    /**
     * 合同编号
     */
    @ApiModelProperty("合同编号")
    private String contractCode;

    /**
     * 合同负责人名
     */
    @ApiModelProperty("合同负责人名")
    private String contractChargeName;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    private Date createTime;

    /**
     * 用印明细
     */
    @ApiModelProperty("用印明细")
    private List<ContractDetailSealModel> sealDetail;

    /**
     * 流程id
     */
    @ApiModelProperty("流程id")
    private String instanceId; // 流程id
    /**
     * 流程定义key
     */
    @ApiModelProperty("流程定义")
    private String instanceDefKey; // 流程定义
    /**
     * 开票类型
     */
    @ApiModelProperty("开票类型")
    private String invoiceType; // 开票类型
    /**
     * 金额（不含税）
     */
    @ApiModelProperty("金额（不含税）")
    private BigDecimal excludeTaxAmount; // 金额（不含税）
    /**
     * 税率
     */
    @ApiModelProperty("税率")
    private String tax; // 税率
    /**
     * 增值税额
     */
    @ApiModelProperty("增值税税额")
    private BigDecimal taxAmount; // 增值税税额
    /**
     * 当前任务
     */
    @ApiModelProperty("当前任务")
    private String currentTask;
    
    /**
     * 当前负责人
     */
    @ApiModelProperty("当前负责人")
    private String currentAssignee;
}
