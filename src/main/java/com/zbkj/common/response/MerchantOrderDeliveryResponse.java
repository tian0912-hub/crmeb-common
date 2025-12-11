package com.zbkj.common.response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 商户订单配送响应对象
 * +----------------------------------------------------------------------
 * | CRMEB [ CRMEB赋能开发者，助力企业发展 ]
 * +----------------------------------------------------------------------
 * | Copyright (c) 2016~2025 https://www.crmeb.com All rights reserved.
 * +----------------------------------------------------------------------
 * | Licensed CRMEB并不是自由软件，未经许可不能去掉CRMEB相关版权
 * +----------------------------------------------------------------------
 * | Author: CRMEB Team <admin@crmeb.com>
 * +----------------------------------------------------------------------
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="MerchantOrderDeliveryResponse对象", description="商户订单配送响应对象")
public class MerchantOrderDeliveryResponse implements Serializable {

    private static final long serialVersionUID = 9215241889318610262L;

    @ApiModelProperty(value = "订单号")
    private String orderNo;

    @ApiModelProperty(value = "商品名称")
    private String productName;

    @ApiModelProperty(value = "SKU名称")
    private String skuName;

    @ApiModelProperty(value = "收货人姓名")
    private String realName;

    @ApiModelProperty(value = "收货人电话")
    private String userPhone;

    @ApiModelProperty(value = "收货地址")
    private String userAddress;

    @ApiModelProperty(value = "用户备注")
    private String userRemark;

    @ApiModelProperty(value = "商家备注")
    private String merchantRemark;

    @ApiModelProperty(value = "是否已配送")
    private String delivered;

    @ApiModelProperty(value = "商品数量")
    private Integer totalNum;

    @ApiModelProperty(value = "期望发货时间")
    private String requestedShipWeek;

    @ApiModelProperty(value = "期望发货时间翻译字符串")
    private String requestedShipWeekStr;

    @ApiModelProperty(value = "期望发货次数")
    private Integer requestedDeliveryTimes;

    @ApiModelProperty(value = "实际配送数量")
    private Integer actualDeliveryNums;

    @ApiModelProperty(value = "实际配送次数")
    private Integer actualDeliveryTimes;

    @ApiModelProperty(value = "推荐人")
    private String recommenderName;

    @ApiModelProperty(value = "配送日期")
    private String shipDate;

    @ApiModelProperty(value = "下单日期")
    private String payTime;

}
