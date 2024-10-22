package com.ruoyi.contract.domain.bo;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.alibaba.fastjson.JSONObject;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合同审批单业务对象 contract_change_form
 *
 * @author xiaolei
 * @date 2022-09-16
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("合同审批单业务对象")
public class ContractChangeFormBo extends BaseEntity {

    /**
     * id
     */
    @ApiModelProperty(value = "id", required = true)
    @NotNull(message = "id不能为空", groups = {EditGroup.class})
    private Long id;

    /**
     * 合同历史id
     */
    @ApiModelProperty(value = "合同历史id", required = true)
    private Long hisId;

    /**
     * 合同id
     */
    @ApiModelProperty(value = "合同id", required = true)
    @NotNull(message = "合同id不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long contractId;

    /**
     * 变更单编号
     */
    @ApiModelProperty(value = "变更单编号", required = true)
    @NotNull(message = "变更单编号", groups = {AddGroup.class, EditGroup.class})
    private String changeCode;

    /**
     * 签约主体
     */
    @ApiModelProperty(value = "签约主体", required = true)
    @NotBlank(message = "签约主体不能为空", groups = {EditGroup.class})
    private String subjects;

    /**
     * 合同相对方
     */
    @ApiModelProperty(value = "合同相对方", required = true)
    @NotBlank(message = "合同相对方不能为空", groups = {EditGroup.class})
    private String partners;

    /**
     * 币种
     */
    @ApiModelProperty(value = "币种", required = true)
    @NotBlank(message = "币种不能为空", groups = {AddGroup.class, EditGroup.class})
    private String currency;

    /**
     * 合同金额
     */
    @ApiModelProperty(value = "合同金额", required = true)
    @NotNull(message = "合同金额不能为空", groups = {AddGroup.class, EditGroup.class})
    private String amount;

    /**
     * 收支类型
     */
    @ApiModelProperty(value = "收支类型", required = true)
    @NotBlank(message = "收支类型不能为空", groups = {EditGroup.class})
    private String inouttype;

    /**
     * 所属项目
     */
    @ApiModelProperty(value = "所属项目", required = true)
    @NotNull(message = "所属项目不能为空", groups = {EditGroup.class})
    private Long projectId;

    /**
     * 生效时间
     */
    @ApiModelProperty(value = "生效时间", required = true)
    @NotNull(message = "生效时间不能为空", groups = {EditGroup.class})
    private Date effectiveTime;

    /**
     * 截止时间
     */
    @ApiModelProperty(value = "截止时间", required = true)
    private Date endTime;

    /**
     * 盖章顺序
     */
    @ApiModelProperty(value = "盖章顺序", required = true)
    @NotBlank(message = "盖章顺序不能为空", groups = {EditGroup.class})
    private String stampOrder;

    /**
     * 印章类型
     */
    @ApiModelProperty(value = "印章类型", required = true)
    @NotBlank(message = "印章类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String stampType;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", required = true)
    @NotBlank(message = "备注不能为空", groups = {EditGroup.class})
    private String remarks;

    /**
     * 扩展表单字段
     */
    @ApiModelProperty(value = "扩展表单字段", required = true)
    @NotBlank(message = "扩展表单字段不能为空", groups = {AddGroup.class, EditGroup.class})
    private String extData;

    /**
     * 申请人
     */
    @ApiModelProperty(value = "申请人", required = true)
    @NotBlank(message = "申请人不能为空", groups = {AddGroup.class, EditGroup.class})
    private String applyUserId;

    /**
     * 申请部门
     */
    @ApiModelProperty(value = "申请部门", required = true)
    @NotBlank(message = "申请部门不能为空", groups = {AddGroup.class, EditGroup.class})
    private String applyDept;

    /**
     * 申请人姓名
     */
    @ApiModelProperty(value = "申请人姓名", required = true)
    @NotBlank(message = "申请人姓名不能为空", groups = {AddGroup.class, EditGroup.class})
    private String applyUserName;

    /**
     * 申请部门名
     */
    @ApiModelProperty(value = "申请部门名", required = true)
    @NotBlank(message = "申请部门名不能为空", groups = {AddGroup.class, EditGroup.class})
    private String applyDeptName;

    /**
     * 扩展字段
     */
    @ApiModelProperty(value = "扩展字段", required = true)
    @NotBlank(message = "扩展字段不能为空", groups = {AddGroup.class, EditGroup.class})
    private String extForm;

    /**
     * 文件上传
     */
    @ApiModelProperty(value = "文件上传", required = true)
    @NotBlank(message = "文件上传不能为空", groups = {AddGroup.class, EditGroup.class})
    private String uploadFile;

    /**
     * 签约主体
     */
    @ApiModelProperty(value = "签约主体", required = true)
    @NotBlank(message = "签约主体不能为空", groups = {EditGroup.class})
    private String subjectNames;

    /**
     * 相对方
     */
    @ApiModelProperty(value = "相对方", required = true)
    @NotBlank(message = "相对方不能为空", groups = {EditGroup.class})
    private String partnerNames;

    /**
     * 合同名
     */
    @ApiModelProperty(value = "合同名", required = true)
    @NotBlank(message = "合同名不能为空", groups = {EditGroup.class})
    private String contractName;

    /**
     * 变更原因
     */
    @ApiModelProperty(value = "变更原因", required = true)
    @NotBlank(message = "变更原因不能为空", groups = {AddGroup.class, EditGroup.class})
    private String changeReason;

    /**
     * 是否中止原合同任务
     */
    @ApiModelProperty(value = "是否中止原合同任务", required = true)
    @NotBlank(message = "是否中止原合同任务不能为空", groups = {AddGroup.class, EditGroup.class})
    private String stopTaskFlag;

    /**
     * 要中止的任务
     */
    @ApiModelProperty(value = "要中止的任务", required = true)
    @NotBlank(message = "要中止的任务不能为空", groups = {EditGroup.class})
    private List<JSONObject> selectedTask;

    /**
     * 是否需要盖章
     */
    @ApiModelProperty(value = "是否需要盖章", required = true)
    @NotBlank(message = "是否需要盖章不能为空", groups = {AddGroup.class, EditGroup.class})
    private String stampFlag;

    /**
     * 变更类型
     */
    @ApiModelProperty(value = "变更类型", required = true)
    @NotBlank(message = "变更类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String changeType;

    /**
     * 变更类型
     */
    @ApiModelProperty(value = "合同编号", required = true)
    private String contractCode;

    /**
     * 用印状态
     */
    @ApiModelProperty(value = "用印状态", required = true)
    private String changeStampStatus;

    /**
     * 复核状态
     */
    @ApiModelProperty(value = "复核状态", required = true)
    private String changeReviewStatus;
    /**
     * 变更状态
     */
    @ApiModelProperty(value = "变更状态", required = true)
    private String changeStatus;

    /**
     * 流程id
     */
    @ApiModelProperty(value = "合同编号", required = true)
    private String instanceId; // 流程id
    /**
     * 流程定义key
     */
    @ApiModelProperty(value = "流程定义key", required = true)
    private String instanceDefKey; // 流程定义
    /**
     * 开票类型
     */
    @ApiModelProperty(value = "开票类型", required = true)
    private String invoiceType; // 开票类型
    /**
     * 金额（不含税）
     */
    @ApiModelProperty(value = "金额（不含税）")
    private BigDecimal excludeTaxAmount; // 金额（不含税）
    /**
     * 税率
     */
    @ApiModelProperty(value = "税率")
    private String tax; // 税率
    /**
     * 增值税额
     */
    @ApiModelProperty(value = "增值税税额")
    private BigDecimal taxAmount; // 增值税税额
    /**
     * 合同负责人姓名
     */
    @ApiModelProperty(value = "合同负责人姓名")
    private String contractChargeName;
}
