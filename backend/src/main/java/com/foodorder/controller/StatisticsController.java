package com.foodorder.controller;

import com.foodorder.common.Result;
import com.foodorder.service.StatisticsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Tag(name = "统计模块")
@RestController
@RequestMapping("/api/statistics")
public class StatisticsController {

    @Autowired
    private StatisticsService statisticsService;

    @Operation(summary = "商户统计")
    @GetMapping("/merchant/{merchantId}")
    public Result<?> getMerchantStatistics(@PathVariable Long merchantId, @RequestParam(defaultValue = "month") String period) {
        Map<String, Object> statistics = statisticsService.getMerchantStatistics(merchantId, period);
        return Result.success(statistics);
    }

    @Operation(summary = "平台统计")
    @GetMapping("/platform")
    public Result<?> getPlatformStatistics(@RequestParam(defaultValue = "month") String period) {
        Map<String, Object> statistics = statisticsService.getPlatformStatistics(period);
        return Result.success(statistics);
    }

    @Operation(summary = "商户销量排行")
    @GetMapping("/merchant/ranking")
    public Result<?> getMerchantRanking(@RequestParam(defaultValue = "month") String period) {
        List<Map<String, Object>> ranking = statisticsService.getMerchantRanking(period);
        return Result.success(ranking);
    }

    @Operation(summary = "菜品销量排行")
    @GetMapping("/dish/ranking/{merchantId}")
    public Result<?> getDishRanking(@PathVariable Long merchantId, @RequestParam(defaultValue = "month") String period) {
        List<Map<String, Object>> ranking = statisticsService.getDishRanking(merchantId, period);
        return Result.success(ranking);
    }

    @Operation(summary = "用户活跃度")
    @GetMapping("/user/activity")
    public Result<?> getUserActivity(@RequestParam(defaultValue = "month") String period) {
        Map<String, Object> activity = statisticsService.getUserActivity(period);
        return Result.success(activity);
    }
}