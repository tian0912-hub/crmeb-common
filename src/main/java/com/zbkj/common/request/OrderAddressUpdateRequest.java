package com.zbkj.common.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 订单配送地址修改请求对象
 *
 * @author Han
 * @version 1.0.0
 * @Date 2024/7/4
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "OrderAddressUpdateRequest", description = "订单配送地址修改请求对象")
public class OrderAddressUpdateRequest implements Serializable {

    private static final long serialVersionUID = -6729052082342498690L;

    @ApiModelProperty(value = "订单ID")
    @NotNull(message = "请输入订单")
    private Integer orderId;

    @ApiModelProperty(value = "收货人姓名")
    @NotNull(message = "请输入收货人姓名")
    private String consigneeName;

    @ApiModelProperty(value = "收货人手机号码")
    @NotNull(message = "请输入收货人手机号码")
    private String consigneePhone;

    @ApiModelProperty(value = "省编码")
    @NotNull(message = "请选择省编码")
    private String provinceCode;

    @ApiModelProperty(value = "省名称")
    @NotNull(message = "请选择省名称")
    private String provinceName;

    @ApiModelProperty(value = "市编码")
    @NotNull(message = "请选择市编码")
    private String cityCode;

    @ApiModelProperty(value = "市名称")
    @NotNull(message = "请选择市名称")
    private String cityName;

    @ApiModelProperty(value = "区编码")
    @NotNull(message = "请选择区编码")
    private String districtCode;

    @ApiModelProperty(value = "区名称")
    @NotNull(message = "请选择区名称")
    private String districtName;

    @ApiModelProperty(value = "街道编码")
    private String streetCode;

    @ApiModelProperty(value = "街道名称")
    private String streetName;

    @ApiModelProperty(value = "详细地址")
    @NotNull(message = "请选择详细地址")
    private String address;
}
