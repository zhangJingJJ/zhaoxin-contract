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

package com.ruoyi.contract.domain.bo;

import java.util.Date;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 上传双章合同业务对象。
 *
 * <p>开源版精简了用印（盖章登记）+ 复核环节：审批通过后由合同负责人/经办人上传带双章的正式
 * 合同文件，合同即直接进入“履行中”状态，完成“起草 → 审批 → 用印 → 履行”全生命周期闭环。</p>
 *
 * @author zhaoxinms
 */
@Data
@ApiModel("上传双章合同业务对象")
public class ContractSealUploadBo {

    /**
     * 合同id
     */
    @ApiModelProperty(value = "合同id", required = true)
    @NotBlank(message = "合同id不能为空")
    private String contractDraftId;

    /**
     * 合同负责人id
     */
    @ApiModelProperty(value = "合同负责人id", required = true)
    @NotBlank(message = "合同负责人不能为空")
    private String contractChargeId;

    /**
     * 合同生效时间
     */
    @ApiModelProperty(value = "合同生效时间", required = true)
    @NotNull(message = "合同生效时间不能为空")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date contractEffectiveTime;

    /**
     * 合同截止时间（无固定期限时可为空）
     */
    @ApiModelProperty(value = "合同截止时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date contractEndTime;

    /**
     * 截止时间类型：fixed 固定期限 / open 无固定期限
     */
    @ApiModelProperty(value = "截止时间类型")
    private String endTimeType;

    /**
     * 双章合同文件组（JSON 数组，元素含 uid/name/type）
     */
    @ApiModelProperty(value = "双章合同文件组", required = true)
    @NotBlank(message = "双章合同文件不能为空")
    private String fileGroupsId;
}
