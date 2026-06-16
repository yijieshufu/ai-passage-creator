package com.aicreator.workshop.controller;

import com.aicreator.workshop.common.BaseResponse;
import com.aicreator.workshop.common.ResultUtils;
import com.aicreator.workshop.exception.ErrorCode;
import com.aicreator.workshop.exception.ThrowUtils;
import com.aicreator.workshop.model.entity.User;
import com.aicreator.workshop.service.ApiConfigService;
import com.aicreator.workshop.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * API 密钥配置接口
 */
@RestController
@RequestMapping("/config")
@Slf4j
public class ApiConfigController {

    @Resource
    private ApiConfigService apiConfigService;

    @Resource
    private UserService userService;

    /**
     * 保存用户的 API Key 配置
     */
    @PostMapping("/save")
    @Operation(summary = "保存 API Key 配置")
    public BaseResponse<Boolean> saveConfig(@RequestBody Map<String, String> configs,
                                            HttpServletRequest httpServletRequest) {
        ThrowUtils.throwIf(configs == null || configs.isEmpty(),
                ErrorCode.PARAMS_ERROR, "配置不能为空");

        User loginUser = userService.getLoginUser(httpServletRequest);

        // 校验 Key 值不为空
        for (Map.Entry<String, String> entry : configs.entrySet()) {
            ThrowUtils.throwIf(entry.getValue() == null || entry.getValue().trim().isEmpty(),
                    ErrorCode.PARAMS_ERROR, entry.getKey() + " 不能为空");
        }

        apiConfigService.saveConfigs(loginUser.getId(), configs);
        return ResultUtils.success(true);
    }

    /**
     * 获取用户的所有 API 配置
     */
    @GetMapping("/list")
    @Operation(summary = "获取 API Key 配置列表")
    public BaseResponse<Map<String, String>> listConfigs(HttpServletRequest httpServletRequest) {
        User loginUser = userService.getLoginUser(httpServletRequest);
        Map<String, String> configs = apiConfigService.getAllConfigs(loginUser.getId());
        return ResultUtils.success(configs);
    }
}
