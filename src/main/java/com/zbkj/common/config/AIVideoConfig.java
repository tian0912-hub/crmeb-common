package com.zbkj.common.config;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * AI视频 配置信息.
 */
@Configuration
@Data
public class AIVideoConfig {
    /**
     * 服务器地址.
     */
    @Value("${ai-video.host}")
    private String host;

    /**
     * 密钥.
     */
    @Value("${ai-video.key}")
    private String key;

    /**
     * 获取模板地址.
     */
    @Value("${ai-video.template-list-url}")
    private String templateListUrl;

    /**
     * 执行模板地址.
     */
    @Value("${ai-video.template-execute-url}")
    private String templateExecuteUrl;

    /**
     * 查看任务状态地址.
     */
    @Value("${ai-video.template-task-url}")
    private String templateTaskUrl;

    /**
     * 对外-回调地址.
     */
    @Value("${ai-video.callback-url}")
    private String callbackUrl;
}
