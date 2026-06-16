package com.aicreator.workshop.config;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

/**
 * 多模型配置
 *
 * 定义多个具名的 ChatModel Bean，为后续接入多模型做准备。
 * 当前实现使用 DashScope 通义千问作为所有模型，架构上已预留扩展点：
 * - primaryModel   : 正文生成等深度任务
 * - economyModel   : 标题/大纲/配图等轻量任务
 * - localModel     : 本地开发/离线测试
 *
 * 如需接入 OpenAI/Ollama，只需：
 * 1. 在 pom.xml 添加对应 starter 依赖
 * 2. 在 application-prod.yml 添加 API Key 配置
 * 3. 修改本类的 Bean 方法，注入对应模型实现
 */
@Configuration
public class ModelConfig {

    @Bean("primaryModel")
    @Primary
    public ChatModel primaryModel(ChatModel dashScopeChatModel) {
        // TODO: 替换为 OpenAI GPT-4o（添加 spring-ai-openai-spring-boot-starter 依赖后）
        return dashScopeChatModel;
    }

    @Bean("economyModel")
    public ChatModel economyModel(ChatModel dashScopeChatModel) {
        return dashScopeChatModel;
    }

    @Bean("localModel")
    public ChatModel localModel(ChatModel dashScopeChatModel) {
        // TODO: 替换为 Ollama Llama 3（添加 spring-ai-ollama-spring-boot-starter 依赖后）
        return dashScopeChatModel;
    }
}
