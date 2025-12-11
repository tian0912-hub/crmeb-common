package com.zbkj.common.request.ai;

import com.zbkj.common.request.PageParamRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "TemplatePageSearchRequest对象", description = "AI视频模板分页列表查询请求对象")
public class TemplatePageSearchRequest extends PageParamRequest implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "模板名称")
    private String templateName;
}
