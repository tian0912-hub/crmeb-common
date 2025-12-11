package com.zbkj.common.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 订单配送地址查询请求对象
 *
 * @author Han
 * @version 1.0.0
 * @Date 2024/7/4
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "ShippingAddressOrderSearchRequest", description = "订单配送地址查询请求对象")
public class ShippingAddressOrderSearchRequest implements Serializable {

    private static final long serialVersionUID = -6729052082342498690L;

    @ApiModelProperty(value = "订单号")
    @NotNull(message = "请输入订单号")
    private String orderNo;
}
