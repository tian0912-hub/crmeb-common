package com.zbkj.common.response.ai;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson2.JSONArray;
import com.zbkj.common.model.ai.Task;
import com.zbkj.common.model.ai.Template;
import com.zbkj.common.model.user.User;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "TaskResponse对象", description = "AI视频任务PC端响应对象")
public class TaskResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "主键")
    private Integer id;

    @ApiModelProperty(value = "模板ID")
    private Integer templateId;

    @ApiModelProperty(value = "任务ID")
    private String taskId;

    @ApiModelProperty(value = "任务名称")
    private String taskName;

    @ApiModelProperty(value = "任务状态")
    private String taskStatus;

    @ApiModelProperty(value = "任务封面图片")
    private String taskCover;

    @ApiModelProperty(value = "任务参数")
    private JSONArray taskParams;

    @ApiModelProperty(value = "视频播放地址")
    private String taskPlayUrl;

    @ApiModelProperty(value = "任务日志")
    private String taskLog;

    @ApiModelProperty(value = "订单编号")
    private String orderNo;

    @ApiModelProperty(value = "创建人")
    private Integer createBy;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "最后一次操作人")
    private Integer lastUpdateBy;

    @ApiModelProperty(value = "最后一次操作时间")
    private Date lastUpdateTime;

    @ApiModelProperty(value = "是否删除")
    private Boolean isDel;

    @ApiModelProperty(value = "模板信息")
    private Template template;

    @ApiModelProperty(value = "用户信息")
    private User user;

    @ApiModelProperty(value = "任务成功时-耗时时间")
    private String timeConsuming;

    /**
     * 对象转换.
     *
     * @param task Task
     * @return TaskResponse
     */
    public static TaskResponse convert(Task task) {
        TaskResponse taskResponse = new TaskResponse();
        BeanUtils.copyProperties(task, taskResponse, "taskParams");
        taskResponse.setTaskParams(JSONArray.parseArray(task.getTaskParams()));
        return taskResponse;
    }

    /**
     * 对象转换.
     *
     * @param tasks Task
     * @return TaskResponse
     */
    public static List<TaskResponse> convert(List<Task> tasks) {
        List<TaskResponse> taskResponseList = new ArrayList<>();
        if (CollUtil.isEmpty(tasks)) {
            return taskResponseList;
        }

        tasks.forEach(task -> {
            taskResponseList.add(convert(task));
        });
        return taskResponseList;
    }

}
