package com.aicreator.workshop.model.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 用户 API 密钥配置
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "user_api_config", camelToUnderline = false)
public class UserApiConfig implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id(keyType = KeyType.Auto)
    private Long id;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 配置键：DASHSCOPE_API_KEY / PEXELS_API_KEY / OPENAI_API_KEY
     */
    private String configKey;

    /**
     * 配置值（API Key）
     */
    private String configValue;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
