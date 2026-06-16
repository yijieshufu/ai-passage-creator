package com.aicreator.workshop.service;

import com.aicreator.workshop.mapper.UserApiConfigMapper;
import com.aicreator.workshop.model.entity.UserApiConfig;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * 用户 API 密钥配置服务
 * 管理每个用户的自定义 API Key
 */
@Service
@Slf4j
public class ApiConfigService {

    @Resource
    private UserApiConfigMapper userApiConfigMapper;

    /**
     * 本地缓存：userId -> (configKey -> configValue)
     */
    private final Map<Long, Map<String, String>> cache = new ConcurrentHashMap<>();

    /**
     * 保存用户的 API Key
     */
    public void saveConfig(Long userId, String configKey, String configValue) {
        // 先删除旧记录
        userApiConfigMapper.deleteByQuery(
                new com.mybatisflex.core.query.QueryWrapper()
                        .eq("userId", userId)
                        .eq("configKey", configKey)
        );

        // 插入新记录
        UserApiConfig config = UserApiConfig.builder()
                .userId(userId)
                .configKey(configKey)
                .configValue(configValue)
                .build();
        userApiConfigMapper.insert(config);

        // 更新缓存
        cache.computeIfAbsent(userId, k -> new ConcurrentHashMap<>())
                .put(configKey, configValue);

        log.info("用户 {} 的 {} 已更新", userId, configKey);
    }

    /**
     * 批量保存用户的 API Key
     */
    public void saveConfigs(Long userId, Map<String, String> configs) {
        configs.forEach((key, value) -> saveConfig(userId, key, value));
    }

    /**
     * 获取用户的某个 API Key
     * 优先返回用户自定义的 Key，不存在则返回系统默认值
     */
    public String getConfig(Long userId, String configKey) {
        // 先从缓存读
        Map<String, String> userConfigs = cache.get(userId);
        if (userConfigs != null && userConfigs.containsKey(configKey)) {
            return userConfigs.get(configKey);
        }

        // 从数据库读
        UserApiConfig config = userApiConfigMapper.selectOneByQuery(
                new com.mybatisflex.core.query.QueryWrapper()
                        .eq("userId", userId)
                        .eq("configKey", configKey)
        );

        if (config != null) {
            cache.computeIfAbsent(userId, k -> new ConcurrentHashMap<>())
                    .put(configKey, config.getConfigValue());
            return config.getConfigValue();
        }

        return null;
    }

    /**
     * 获取用户的所有 API 配置
     */
    public Map<String, String> getAllConfigs(Long userId) {
        List<UserApiConfig> configs = userApiConfigMapper.selectListByQuery(
                new com.mybatisflex.core.query.QueryWrapper()
                        .eq("userId", userId)
        );

        Map<String, String> result = configs.stream()
                .collect(Collectors.toMap(
                        UserApiConfig::getConfigKey,
                        UserApiConfig::getConfigValue
                ));

        // 更新缓存
        cache.put(userId, new ConcurrentHashMap<>(result));
        return result;
    }
}
