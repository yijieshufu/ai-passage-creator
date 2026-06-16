package com.aicreator.workshop.config;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

/**
 * 模型路由
 * 根据任务类型自动选择最优模型。
 *
 * 路由策略：
 * - content_generation   → primaryModel  （正文生成等深度任务）
 * - outline_generation   → economyModel  （大纲生成等轻量任务）
 * - title_generation     → economyModel  （标题生成）
 * - image_analysis       → economyModel  （配图分析）
 * - svg_generation       → economyModel  （SVG 生成）
 * - local_dev            → localModel    （本地开发）
 */
@Component
public class ModelRouter {

    private final ChatModel primaryModel;
    private final ChatModel economyModel;
    private final ChatModel localModel;

    public ModelRouter(
            @Qualifier("primaryModel") ChatModel primaryModel,
            @Qualifier("economyModel") ChatModel economyModel,
            @Qualifier("localModel") ChatModel localModel) {
        this.primaryModel = primaryModel;
        this.economyModel = economyModel;
        this.localModel = localModel;
    }

    /**
     * 根据任务类型获取对应的 ChatModel（使用系统默认配置）
     */
    public ChatModel route(String taskType) {
        return switch (taskType) {
            case "content_generation" -> primaryModel;
            case "outline_generation" -> economyModel;
            case "title_generation"   -> economyModel;
            case "image_analysis"     -> economyModel;
            case "svg_generation"     -> economyModel;
            case "local_dev"          -> localModel;
            default -> economyModel;
        };
    }
}
