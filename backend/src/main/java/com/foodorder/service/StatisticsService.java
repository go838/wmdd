package com.foodorder.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface StatisticsService {
    Map<String, Object> getMerchantStatistics(Long merchantId, String period);
    Map<String, Object> getPlatformStatistics(String period);
    List<Map<String, Object>> getMerchantRanking(String period);
    List<Map<String, Object>> getDishRanking(Long merchantId, String period);
    Map<String, Object> getUserActivity(String period);
}