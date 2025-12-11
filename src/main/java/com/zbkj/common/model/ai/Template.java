package com.zbkj.common.model.ai;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("eb_av_template")
@ApiModel(value = "Template对象", description = "AI视频模板表")
public class Template implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "主键")
    @TableId(type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "模板ID")
    private String templateId;

    @ApiModelProperty(value = "模板名称")
    private String templateName;

    @ApiModelProperty(value = "模板类型")
    private String templateType;

    @ApiModelProperty(value = "模板价格")
    private BigDecimal templatePrice;

    @ApiModelProperty(value = "模板使用次数")
    private Integer templateCount;

    @ApiModelProperty(value = "模板图片")
    private String templateImage;

    @ApiModelProperty(value = "缩略图")
    private String thumbnail;

    @ApiModelProperty(value = "执行时间")
    private String executionTime;

    @ApiModelProperty(value = "示例视频")
    private String exampleVideo;

    @ApiModelProperty(value = "支持批处理参数")
    private Boolean supportsBatchParameters;

    @ApiModelProperty(value = "保存路径")
    private String savePath;

    @ApiModelProperty(value = "版本号")
    private String version;

    @ApiModelProperty(value = "消耗积分")
    private Integer costCredits;

    @ApiModelProperty(value = "类别")
    private String category;

    @ApiModelProperty(value = "场景")
    private String scenarios;

    @ApiModelProperty(value = "是否公开")
    private Boolean isPublic;

    @ApiModelProperty(value = "创建时间")
    private Date createdAt;

    @ApiModelProperty(value = "更新时间")
    private Date updatedAt;

    @ApiModelProperty(value = "描述")
    private String description;

    @ApiModelProperty(value = "预计持续时间")
    private Integer estimatedDuration;

    @ApiModelProperty(value = "该模板创建视频任务的时候所需入参")
    private String parameters;

    @ApiModelProperty(value = "标签")
    private String tags;

    @ApiModelProperty(value = "同步操作人")
    private Integer syncBy;

    @ApiModelProperty(value = "同步时间")
    private Date syncTime;

    @ApiModelProperty(value = "最后一次操作人")
    private Integer lastUpdateBy;

    @ApiModelProperty(value = "最后一次操作时间")
    private Date lastUpdateTime;

    @ApiModelProperty(value = "是否删除")
    @TableLogic
    private Boolean isDel;

}
