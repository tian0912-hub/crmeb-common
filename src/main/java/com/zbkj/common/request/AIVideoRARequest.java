package com.zbkj.common.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "AIVideoRARequest", description = "AI视频申请退款请求对象")
public class AIVideoRARequest implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "任务ID", example = "taskId")
    @NotNull
    private Integer taskId;

    @ApiModelProperty(value = "退款用户说明", example = "refundReasonWapExplain")
    private String refundReasonWapExplain;
}
