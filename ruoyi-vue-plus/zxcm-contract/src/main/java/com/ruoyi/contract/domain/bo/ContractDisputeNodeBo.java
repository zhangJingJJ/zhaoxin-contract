package com.ruoyi.contract.domain.bo;

import java.util.Date;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 纠纷节点登记业务对象 contract_dispute_node
 *
 * @author xiaolei
 * @date 2022-08-19
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("纠纷节点登记业务对象")
public class ContractDisputeNodeBo extends BaseEntity {

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    @NotNull(message = "主键不能为空", groups = {EditGroup.class})
    private Long id;

    /**
     * 节点名称
     */
    @ApiModelProperty(value = "节点名称", required = true)
    @NotBlank(message = "节点名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String name;

    /**
     * 节点时间
     */
    @ApiModelProperty(value = "节点时间", required = true)
    @NotNull(message = "节点时间不能为空", groups = {AddGroup.class, EditGroup.class})
    private Date nodeTime;

    /**
     * 情况说明
     */
    @ApiModelProperty(value = "情况说明", required = true)
    @NotBlank(message = "情况说明不能为空", groups = {AddGroup.class, EditGroup.class})
    private String remark;

    /**
     * 文件ID
     */
    @ApiModelProperty(value = "文件ID", required = true)
    private String fileInfos;

    /**
     * 合同ID
     */
    @ApiModelProperty(value = "合同ID", required = true)
    @NotNull(message = "合同ID不能为空", groups = {AddGroup.class, EditGroup.class})
    private String contractDraftId;

}
