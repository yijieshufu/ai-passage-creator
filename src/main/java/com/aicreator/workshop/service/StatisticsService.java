package com.aicreator.workshop.service;

import com.aicreator.workshop.model.vo.StatisticsVO;

/**
 * 统计服务
 *
 * @author AI创写工坊
 */
public interface StatisticsService {

    /**
     * 获取系统统计数据
     *
     * @return 统计数据
     */
    StatisticsVO getStatistics();
}
