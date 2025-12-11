package com.zbkj.common.enums;

import cn.hutool.core.util.ObjectUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.apache.commons.lang3.StringUtils;

import java.util.HashMap;
import java.util.Map;

/**
 * AI相关枚举.
 */
public class AIVideoEnum {
    /**
     * 第三方接口响应状态码.
     */
    @Getter
    @AllArgsConstructor
    public enum HttpStatus {
        V200(200, "响应成功"),
        V400(400, "Bad Request"),
        V401(401, "认证失败 "),
        V403(403, "权限不足/配额不足"),
        V500(500, "Internal Server Error"),
        V503(503, "Service Unavailable");

        private final int value;
        private final String label;
    }

    /**
     * 任务状态.
     * <p>包括 pending（待处理）、running（执行中）、success（成功完成）、failed（失败）
     */
    @Getter
    @AllArgsConstructor
    public enum TaskStatus {
        PENDING("pending", "待处理"),
        RUNNING("running", "执行中"),
        SUCCESS("success", "执行成功"),
        FAILED("failed", "执行失败"),
        QUEUED("queued", "正在排队");

        private static final Map<String, TaskStatus> map = new HashMap<>();

        static {
            map.put("pending", PENDING);
            map.put("running", RUNNING);
            map.put("success", SUCCESS);
            map.put("failed", FAILED);
            map.put("queued", QUEUED);
        }

        private final String value;
        private final String label;

        public static String getLabel(String value) {
            TaskStatus status = map.get(value);
            if (ObjectUtil.isNotNull(status)) {
                return status.getLabel();
            }
            return StringUtils.EMPTY;
        }
    }

    /**
     * 支付状态.
     */
    @Getter
    @AllArgsConstructor
    public enum PayStatus {
        WAIT_PAY("WAIT_PAY", "待支付"),
        PAY_SUCCESS("PAY_SUCCESS", "支付成功"),
        PAY_FAIL("PAY_FAIL", "支付失败"),
        WAIT_REFUND("WAIT_REFUND", "待退款"),
        REFUND_SUCCESS("REFUND_SUCCESS", "退款成功"),
        REFUND_FAIL("REFUND_FAIL", "退款失败");

        private final String value;
        private final String label;
    }

}
