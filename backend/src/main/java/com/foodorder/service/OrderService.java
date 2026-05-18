package com.foodorder.service;

import com.foodorder.entity.Order;
import com.foodorder.entity.OrderItem;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface OrderService {
    Order create(Long userId, Long merchantId, Long addressId, List<OrderItem> items, BigDecimal totalAmount, BigDecimal deliveryFee);
    Order findById(Long id);
    Order findByOrderNo(String orderNo);
    List<Order> findByUserId(Long userId);
    List<Order> findByMerchantId(Long merchantId);
    Order updateStatus(Long id, String status);
    Order acceptOrder(Long id);
    Order rejectOrder(Long id);
    Order cancelOrder(Long id);
    Order applyRefund(Long id, String reason);
    Order payOrder(Long id, String payType);
    void updateStock(List<OrderItem> items);
    void cancelUnpaidOrders();
    Map<String, Object> getOrderDetail(Long id);
}