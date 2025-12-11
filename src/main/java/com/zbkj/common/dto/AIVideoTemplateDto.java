package com.zbkj.common.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.zbkj.common.model.ai.Template;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * AI视频模板 DTO.
 */
@Data
public class AIVideoTemplateDto implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 模板ID.
     */
    @JsonProperty("template_id")
    private String templateId;

    /**
     * 模板名称.
     */
    @JsonProperty("template_name")
    private String templateName;

    /**
     * 模板类型.
     */
    @JsonProperty("template_type")
    private String templateType;

    /**
     * 缩略图.
     */
    private String thumbnail;

    /**
     * 执行时间.
     */
    @JsonProperty("execution_time")
    private String executionTime;

    /**
     * 执行时间.
     */
    @JsonProperty("example_video")
    private String exampleVideo;

    /**
     * 支持批处理参数.
     */
    @JsonProperty("supports_batch_parameters")
    private Boolean supportsBatchParameters;

    /**
     * 保存路径.
     */
    @JsonProperty("savepath")
    private String savePath;

    /**
     * 版本号.
     */
    @JsonProperty("version'")
    private String version;

    /**
     * 消耗积分.
     */
    @JsonProperty("cost_credits")
    private Integer costCredits;

    /**
     * 类别.
     */
    private String category;

    /**
     * 场景.
     */
    private String scenarios;

    /**
     * 是否公开.
     */
    @JsonProperty("is_public")
    private Boolean isPublic;

    /**
     * 创建时间.
     */
    @JsonProperty("created_at")
    private Date createdAt;

    /**
     * 更新时间.
     */
    @JsonProperty("updated_at")
    private Date updatedAt;

    /**
     * 描述.
     */
    private String description;

    /**
     * 预计持续时间.
     */
    @JsonProperty("estimated_duration")
    private Integer estimatedDuration;

    /**
     * 该模板创建视频任务的时候所需入参.
     */
    private String parameters;

    /**
     * 标签.
     */
    private String tags;

    /**
     * 数据转换.
     *
     * @param templateDto AIVideoTemplateDto
     * @return Template
     */
    public static Template convert(AIVideoTemplateDto templateDto) {
        Template template = new Template();
        BeanUtils.copyProperties(templateDto, template);
        return template;
    }

    /**
     * 数据转换.
     *
     * @param templateDtoList AIVideoTemplateDto
     * @return Template
     */
    public static List<Template> convert(List<AIVideoTemplateDto> templateDtoList) {
        List<Template> templates = new ArrayList<>();
        templateDtoList.forEach(templateDto -> {
            templates.add(convert(templateDto));
        });
        return templates;
    }
}
