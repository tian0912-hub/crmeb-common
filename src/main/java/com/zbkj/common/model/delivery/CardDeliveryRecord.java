package com.zbkj.common.model.delivery;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;

import java.time.LocalDate;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 卡配送记录表
 * </p>
 *
 * @author shumei
 * @since 2025-11-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("shum_card_delivery_record")
@ApiModel(value="CardDeliveryRecord对象", description="卡配送记录表")
public class CardDeliveryRecord implements Serializable {

    private static final long serialVersionUID=1L;

    @ApiModelProperty(value = "主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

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

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    private String createBy;

    @ApiModelProperty(value = "更新人")
    private String updateBy;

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
    @TableField(exist = false)
    private Integer deliveryTotal;


}
