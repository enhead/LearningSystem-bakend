package com.ruanxie.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@Data
@ApiModel(description = "查询相关参数")
public class QueryModel implements Serializable {
    @ApiModelProperty(value = "第几页",required = true)
    private Integer pageNum;
    @ApiModelProperty(value = "每页的展示个数",required = true)
    private Integer pageSize;
    @ApiModelProperty(value = "排序方式",required = false)
    private String sortOrder;
}
