package com.zbkj.common.request.ai;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "TemplateEditRequest对象", description = "AI视频模板修改请求对象")
public class TemplateEditRequest implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "模板ID")
    @NotNull
    private Integer id;

    @ApiModelProperty(value = "模板价格")
    private BigDecimal price;

    @ApiModelProperty(value = "模板图片")
    private String templateImage;
}
