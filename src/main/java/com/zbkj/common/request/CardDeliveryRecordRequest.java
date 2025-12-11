package com.zbkj.common.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.models.auth.In;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "CardDeliveryRecordRequest对象", description = "订单配送记录添加修改请求对象")
public class CardDeliveryRecordRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "订单ID")
    private Integer orderId;

    @ApiModelProperty(value = "配送次数")
    private Integer deliveryTimes;

    @ApiModelProperty(value = "计划配送日期")
    private LocalDate scheduledDeliveryDate;

    @ApiModelProperty(value = "实际配送日期")
    private LocalDate actualDeliveryDate;

    @ApiModelProperty(value = "备注")
    private String remark;



}
