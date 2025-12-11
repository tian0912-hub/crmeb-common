package com.zbkj.common.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * AI视频任务 DTO.
 */
@Data
public class AIVideoTaskDto implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 任务ID.
     */
    @JsonProperty("task_id")
    private String taskId;

    /**
     * 任务状态.
     */
    private String status;

    /**
     * 任务结果.
     * <p>description</p>
     * <p>first_frame_image</p>
     */
    private String result;

}
