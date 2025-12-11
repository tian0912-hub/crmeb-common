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
@ApiModel(value="MerchantOrderDeliveryCountResponse对象", description="商户订单配送统计响应对象")
public class MerchantOrderDeliveryCountResponse implements Serializable {

    private static final long serialVersionUID = 9215241889318610262L;

    @ApiModelProperty(value = "地区编码")
    private String areaCode;

    @ApiModelProperty(value = "地区名称")
    private String areaName;

    @ApiModelProperty(value = "订单数量")
    private Integer total;

    @ApiModelProperty(value = "商品数量")
    private Integer totalNum;

    @ApiModelProperty(value = "期望发货次数")
    private Integer requestedDeliveryTimes;

    @ApiModelProperty(value = "期望配送数量")
    private Integer requestedDeliveryNums;

    @ApiModelProperty(value = "实际配送数量")
    private Integer actualDeliveryNums;

    @ApiModelProperty(value = "实际配送次数")
    private Integer actualDeliveryTimes;

}
