package com.zbkj.common.response.ai;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson2.JSONArray;
import com.zbkj.common.model.ai.Task;
import com.zbkj.common.model.ai.Template;
import com.zbkj.common.model.order.Order;
import com.zbkj.common.model.order.RefundOrder;
import com.zbkj.common.model.order.RefundOrderInfo;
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
@ApiModel(value = "TaskFrontResponse对象", description = "AI视频任务C端响应对象")
public class TaskFrontResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "主键")
    private Integer id;

    @ApiModelProperty(value = "模板ID")
    private String templateId;

    @ApiModelProperty(value = "模板名称")
    private String templateName;

    @ApiModelProperty(value = "模板图片")
    private String templateImage;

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

    @ApiModelProperty(value = "是否可以退款")
    private Boolean isRefund = false;

    @ApiModelProperty(value = "退款订单")
    private RefundOrder refundOrder;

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

    @ApiModelProperty(value = "订单信息")
    private Order order;

    @ApiModelProperty(value = "订单详情")
    private OrderDetailFrontResponse orderDetail;

    @ApiModelProperty(value = "退款单详情")
    private RefundOrderInfo refundOrderInfo;

    /**
     * 对象转换.
     *
     * @param task Task
     * @return TaskResponse
     */
    public static TaskFrontResponse convert(Task task) {
        TaskFrontResponse taskResponse = new TaskFrontResponse();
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
    public static List<TaskFrontResponse> convert(List<Task> tasks) {
        List<TaskFrontResponse> taskResponseList = new ArrayList<>();
        if (CollUtil.isEmpty(tasks)) {
            return taskResponseList;
        }

        tasks.forEach(task -> {
            taskResponseList.add(convert(task));
        });
        return taskResponseList;
    }
}
