package com.zbkj.common.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 订单配送信息修改请求对象
 *
 * @author Han
 * @version 1.0.0
 * @Date 2024/7/4
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "OrderDeliveryUpdateRequest", description = "订单配送信息修改请求对象")
public class OrderDeliveryUpdateRequest implements Serializable {

    private static final long serialVersionUID = -6729052082342498690L;

    @ApiModelProperty(value = "订单ID")
    @NotNull(message = "请输入订单")
    private Integer orderId;

    @ApiModelProperty(value = "配送次数")
    private Integer requestedDeliveryTimes;

    @ApiModelProperty(value = "期望配送时间")
    private Integer requestedShipWeek;

    @ApiModelProperty(value = "预约日期")
    private String reservationDate;

    @ApiModelProperty(value = "预约时间段")
    private String reservationTimeSlot;
}
