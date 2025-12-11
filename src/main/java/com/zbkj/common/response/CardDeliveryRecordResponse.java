package com.zbkj.common.response;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

/**
 * 商户端订单分页列表响应对象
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
@ApiModel(value = "CardDeliveryRecordResponse对象", description = "配送记录响应对象")
public class CardDeliveryRecordResponse implements Serializable {
    private static final long serialVersionUID=1L;

    @ApiModelProperty(value = "订单ID")
    private Integer orderId;

    @ApiModelProperty(value = "鲜花卡ID")
    private Long flowerCardId;

    @ApiModelProperty(value = "用户ID")
    private Long userId;

    @ApiModelProperty(value = "配送次数(1-48)")
    private Integer deliveryTimes;

    @ApiModelProperty(value = "总配送次数")
    private Integer totalTimes;

    @ApiModelProperty(value = "配送状态: 0-待配送, 1-配送中, 2-已配送, 3-配送失败, 4-已取消")
    private Integer deliveryStatus;

    @ApiModelProperty(value = "计划配送日期")
    private LocalDate scheduledDeliveryDate;

    @ApiModelProperty(value = "实际配送日期")
    private LocalDate actualDeliveryDate;

    @ApiModelProperty(value = "配送地址")
    private String deliveryAddress;

    @ApiModelProperty(value = "收货人姓名")
    private String receiverName;

    @ApiModelProperty(value = "收货人手机号")
    private String receiverPhone;

    @ApiModelProperty(value = "物流公司")
    private String logisticsCompany;

    @ApiModelProperty(value = "物流单号")
    private String trackingNumber;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "配送失败原因")
    private String failureReason;

    @ApiModelProperty(value = "删除标识: 0-未删除, 1-已删除")
    private Integer isDeleted;

    @ApiModelProperty(value = "卡数量")
    private Integer goodsNums;

    @ApiModelProperty(value = "用户期望发货日期")
    private Date requestedShipDate;

    @ApiModelProperty(value = "用户期望发货日期-周几")
    private Integer requestedShipWeek;

    @ApiModelProperty(value = "用户期望发货次数")
    private Integer requestedDeliveryTimes;

    @ApiModelProperty(value = "当次总发货数量")
    private Integer deliveryTotal;
}
