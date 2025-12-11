package com.zbkj.common.model.order;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * 收货地址
 * </p>
 *
 * @author shumei
 * @since 2025-11-22
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("eb_shipping_address_order")
@ApiModel(value="ShippingAddressOrder对象", description="订单收货地址")
public class ShippingAddressOrder implements Serializable {

    private static final long serialVersionUID=1L;

    @ApiModelProperty(value = "主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "用户ID（假设引用 users.id）")
    private Integer userId;

    @ApiModelProperty(value = "收货人姓名")
    private String consigneeName;

    @ApiModelProperty(value = "收货人手机号")
    private String consigneePhone;

    @ApiModelProperty(value = "省/直辖市 名称")
    private String provinceName;

    @ApiModelProperty(value = "市 名称")
    private String cityName;

    @ApiModelProperty(value = "区/县 名称")
    private String districtName;

    @ApiModelProperty(value = "街道/乡镇")
    private String streetName;

    @ApiModelProperty(value = "详细地址（门牌、楼栋、单元等）")
    private String addressLine;

    @ApiModelProperty(value = "邮编")
    private String postalCode;

    @ApiModelProperty(value = "省级行政区划代码")
    private String provinceCode;

    @ApiModelProperty(value = "地市行政区划代码")
    private String cityCode;

    @ApiModelProperty(value = "区县行政区划代码")
    private String districtCode;

    @ApiModelProperty(value = "街道/乡镇行政区划代码")
    private String streetCode;

    @ApiModelProperty(value = "纬度 WGS84")
    private BigDecimal latitude;

    @ApiModelProperty(value = "经度 WGS84")
    private BigDecimal longitude;

    @ApiModelProperty(value = "坐标来源，如 amap, tencent, google")
    private String locationSource;

    @ApiModelProperty(value = "标签：家/公司/学校等")
    private String tag;

    @ApiModelProperty(value = "是否默认地址（每用户仅一条=1）")
    private Boolean isDefault;

    @ApiModelProperty(value = "软删除标记")
    private Boolean isDeleted;

    @ApiModelProperty(value = "创建时间")
    private Date createdAt;

    @ApiModelProperty(value = "更新时间")
    private Date updatedAt;

    @ApiModelProperty(value = "订单流水号")
    private String outTradeNo;
}
