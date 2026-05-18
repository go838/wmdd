package com.foodorder.service.impl;

import com.foodorder.entity.Dish;
import com.foodorder.entity.Merchant;
import com.foodorder.entity.Order;
import com.foodorder.entity.User;
import com.foodorder.mapper.impl.DishMemoryMapper;
import com.foodorder.mapper.impl.MerchantMemoryMapper;
import com.foodorder.mapper.impl.OrderMemoryMapper;
import com.foodorder.mapper.impl.UserMemoryMapper;
import com.foodorder.service.StatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class StatisticsServiceImpl implements StatisticsService {

    @Autowired
    private OrderMemoryMapper orderMapper;

    @Autowired
    private MerchantMemoryMapper merchantMapper;

    @Autowired
    private DishMemoryMapper dishMapper;

    @Autowired
    private UserMemoryMapper userMapper;

    @Override
    public Map<String, Object> getMerchantStatistics(Long merchantId, String period) {
        Map<String, Object> result = new HashMap<>();
        
        LocalDateTime startTime = getStartTime(period);
        LocalDateTime endTime = LocalDateTime.now();
        
        List<Order> orders = orderMapper.selectList().stream()
                .filter(o -> merchantId.equals(o.getMerchantId()) 
                        && !o.getCreatedAt().isBefore(startTime) 
                        && !o.getCreatedAt().isAfter(endTime))
                .toList();
        
        BigDecimal totalAmount = orders.stream()
                .map(Order::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        long completedCount = orders.stream()
                .filter(o -> "COMPLETED".equals(o.getStatus()))
                .count();
        
        long orderCount = orders.size();
        
        result.put("totalAmount", totalAmount);
        result.put("orderCount", orderCount);
        result.put("completedCount", completedCount);
        result.put("period", period);
        
        return result;
    }

    @Override
    public Map<String, Object> getPlatformStatistics(String period) {
        Map<String, Object> result = new HashMap<>();
        
        LocalDateTime startTime = getStartTime(period);
        LocalDateTime endTime = LocalDateTime.now();
        
        List<Order> orders = orderMapper.selectList().stream()
                .filter(o -> !o.getCreatedAt().isBefore(startTime) 
                        && !o.getCreatedAt().isAfter(endTime))
                .toList();
        
        BigDecimal totalAmount = orders.stream()
                .map(Order::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        long orderCount = orders.size();
        
        long merchantCount = merchantMapper.selectList().stream()
                .filter(m -> m.getStatus() == 1)
                .count();
        
        long userCount = userMapper.selectList().stream()
                .filter(u -> "USER".equals(u.getRole()))
                .count();
        
        result.put("totalAmount", totalAmount);
        result.put("orderCount", orderCount);
        result.put("merchantCount", merchantCount);
        result.put("userCount", userCount);
        result.put("period", period);
        
        return result;
    }

    @Override
    public List<Map<String, Object>> getMerchantRanking(String period) {
        LocalDateTime startTime = getStartTime(period);
        LocalDateTime endTime = LocalDateTime.now();
        
        List<Order> orders = orderMapper.selectList().stream()
                .filter(o -> "COMPLETED".equals(o.getStatus()) 
                        && !o.getCreatedAt().isBefore(startTime) 
                        && !o.getCreatedAt().isAfter(endTime))
                .toList();
        
        Map<Long, BigDecimal> merchantSales = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getMerchantId,
                        Collectors.mapping(Order::getTotalAmount, 
                                Collectors.reducing(BigDecimal.ZERO, BigDecimal::add))));
        
        return merchantSales.entrySet().stream()
                .map(entry -> {
                    Map<String, Object> map = new HashMap<>();
                    Merchant merchant = merchantMapper.selectById(entry.getKey());
                    map.put("merchantId", entry.getKey());
                    map.put("merchantName", merchant != null ? merchant.getName() : "未知");
                    map.put("totalAmount", entry.getValue());
                    return map;
                })
                .sorted((a, b) -> ((BigDecimal) b.get("totalAmount")).compareTo((BigDecimal) a.get("totalAmount")))
                .collect(Collectors.toList());
    }

    @Override
    public List<Map<String, Object>> getDishRanking(Long merchantId, String period) {
        List<Dish> dishes = dishMapper.selectByMerchantId(merchantId);
        
        return dishes.stream()
                .map(dish -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("dishId", dish.getId());
                    map.put("dishName", dish.getName());
                    map.put("monthlySales", dish.getMonthlySales());
                    return map;
                })
                .sorted((a, b) -> Integer.compare((Integer) b.get("monthlySales"), (Integer) a.get("monthlySales")))
                .limit(10)
                .collect(Collectors.toList());
    }

    @Override
    public Map<String, Object> getUserActivity(String period) {
        Map<String, Object> result = new HashMap<>();
        
        LocalDateTime startTime = getStartTime(period);
        LocalDateTime endTime = LocalDateTime.now();
        
        long newUserCount = userMapper.selectList().stream()
                .filter(u -> "USER".equals(u.getRole()) 
                        && !u.getCreatedAt().isBefore(startTime) 
                        && !u.getCreatedAt().isAfter(endTime))
                .count();
        
        List<Order> orders = orderMapper.selectList().stream()
                .filter(o -> !o.getCreatedAt().isBefore(startTime) 
                        && !o.getCreatedAt().isAfter(endTime))
                .toList();
        
        long activeUserCount = orders.stream()
                .map(Order::getUserId)
                .distinct()
                .count();
        
        result.put("newUserCount", newUserCount);
        result.put("activeUserCount", activeUserCount);
        result.put("period", period);
        
        return result;
    }

    private LocalDateTime getStartTime(String period) {
        LocalDate today = LocalDate.now();
        switch (period) {
            case "day":
                return today.atStartOfDay();
            case "week":
                return today.minusWeeks(1).atStartOfDay();
            case "month":
                return today.minusMonths(1).atStartOfDay();
            default:
                return today.atStartOfDay();
        }
    }
}