package com.ruoyi.contract.domain.vo;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.util.JsonUtil;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 纠纷节点登记视图对象 contract_dispute_node
 *
 * @author xiaolei
 * @date 2022-08-19
 */
@Data
@ApiModel("纠纷节点登记视图对象")
@ExcelIgnoreUnannotated
public class ContractDisputeNodeVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private Long id;

    /**
     * 节点名称
     */
    @ExcelProperty(value = "节点名称")
    @ApiModelProperty("节点名称")
    private String name;

    /**
     * 节点时间
     */
    @ExcelProperty(value = "节点时间")
    @ApiModelProperty("节点时间")
    private Date nodeTime;

    /**
     * 情况说明
     */
    @ExcelProperty(value = "情况说明")
    @ApiModelProperty("情况说明")
    private String remark;

    /**
     * 文件ID
     */
    @ExcelProperty(value = "文件ID")
    @ApiModelProperty("文件ID")
    private String fileInfos;

    @ApiModelProperty("下载文件名")
    private String fileName;
    @ApiModelProperty("下载文件链接")
    private String fileUrl;

    public String getFileName() {
        if (StringUtils.isNotBlank(fileInfos)) {
            List<Map<String, Object>> list = JsonUtil.getJsonToListMap(fileInfos);
            if (list != null && list.size() > 0) {
                Map<String, Object> map = list.get(0);
                if (map.get("uid") != null) {
                    return map.get("name").toString();
                }
            }
        }
        return "";
    }

    public String getFileUrl() {
        if (StringUtils.isNotBlank(fileInfos)) {
            List<Map<String, Object>> list = JsonUtil.getJsonToListMap(fileInfos);
            if (list != null && list.size() > 0) {
                Map<String, Object> map = list.get(0);
                if (map.get("uid") != null) {
                    return "conf/file/download/" + map.get("uid").toString();
                }
            }
        }
        return "";
    }
}
