package com.foodorder.service.impl;

import com.foodorder.entity.Address;
import com.foodorder.entity.Dish;
import com.foodorder.entity.Order;
import com.foodorder.entity.OrderItem;
import com.foodorder.mapper.impl.AddressMemoryMapper;
import com.foodorder.mapper.impl.DishMemoryMapper;
import com.foodorder.mapper.impl.OrderItemMemoryMapper;
import com.foodorder.mapper.impl.OrderMemoryMapper;
import com.foodorder.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMemoryMapper orderMapper;

    @Autowired
    private OrderItemMemoryMapper orderItemMapper;

    @Autowired
    private DishMemoryMapper dishMapper;

    @Autowired
    private AddressMemoryMapper addressMapper;

    @Override
    public Order create(Long userId, Long merchantId, Long addressId, List<OrderItem> items, BigDecimal totalAmount, BigDecimal deliveryFee) {
        String orderNo = generateOrderNo();
        
        Order order = new Order();
        order.setOrderNo(orderNo);
        order.setUserId(userId);
        order.setMerchantId(merchantId);
        order.setAddressId(addressId);
        order.setTotalAmount(totalAmount);
        order.setDeliveryFee(deliveryFee);
        order.setStatus("PENDING_PAY");
        order.setCreatedAt(LocalDateTime.now());
        order.setUpdatedAt(LocalDateTime.now());
        orderMapper.insert(order);

        for (OrderItem item : items) {
            item.setOrderId(order.getId());
            item.setCreatedAt(LocalDateTime.now());
            orderItemMapper.insert(item);
        }

        return order;
    }

    private String generateOrderNo() {
        return "FO" + System.currentTimeMillis() + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
    }

    @Override
    public Order findById(Long id) {
        return orderMapper.selectById(id);
    }

    @Override
    public Order findByOrderNo(String orderNo) {
        return orderMapper.selectByOrderNo(orderNo);
    }

    @Override
    public List<Order> findByUserId(Long userId) {
        return orderMapper.selectByUserId(userId);
    }

    @Override
    public List<Order> findByMerchantId(Long merchantId) {
        return orderMapper.selectByMerchantId(merchantId);
    }

    @Override
    public Order updateStatus(Long id, String status) {
        Order order = orderMapper.selectById(id);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        order.setStatus(status);
        order.setUpdatedAt(LocalDateTime.now());
        orderMapper.updateById(order);
        return order;
    }

    @Override
    public Order acceptOrder(Long id) {
        Order order = orderMapper.selectById(id);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        if (!"PENDING_ACCEPT".equals(order.getStatus())) {
            throw new RuntimeException("订单状态不允许接单");
        }
        
        List<OrderItem> items = orderItemMapper.selectByOrderId(id);
        updateStock(items);
        
        order.setStatus("PREPARING");
        order.setUpdatedAt(LocalDateTime.now());
        orderMapper.updateById(order);
        return order;
    }

    @Override
    public Order rejectOrder(Long id) {
        Order order = orderMapper.selectById(id);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        if (!"PENDING_ACCEPT".equals(order.getStatus())) {
            throw new RuntimeException("订单状态不允许拒单");
        }
        order.setStatus("REJECTED");
        order.setUpdatedAt(LocalDateTime.now());
        orderMapper.updateById(order);
        return order;
    }

    @Override
    public Order cancelOrder(Long id) {
        Order order = orderMapper.selectById(id);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        if (!"PENDING_PAY".equals(order.getStatus())) {
            throw new RuntimeException("订单状态不允许取消");
        }
        order.setStatus("CANCELLED");
        order.setUpdatedAt(LocalDateTime.now());
        orderMapper.updateById(order);
        return order;
    }

    @Override
    public Order applyRefund(Long id, String reason) {
        Order order = orderMapper.selectById(id);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        if (!"PENDING_ACCEPT".equals(order.getStatus())) {
            throw new RuntimeException("仅待接单状态可申请退款");
        }
        order.setStatus("REFUNDING");
        order.setRefundReason(reason);
        order.setRefundTime(LocalDateTime.now());
        order.setUpdatedAt(LocalDateTime.now());
        orderMapper.updateById(order);
        return order;
    }

    @Override
    public Order payOrder(Long id, String payType) {
        Order order = orderMapper.selectById(id);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        if (!"PENDING_PAY".equals(order.getStatus())) {
            throw new RuntimeException("订单状态不允许支付");
        }
        
        order.setStatus("PENDING_ACCEPT");
        order.setPayType(payType);
        order.setPayTime(LocalDateTime.now());
        order.setUpdatedAt(LocalDateTime.now());
        orderMapper.updateById(order);
        return order;
    }

    @Override
    public void updateStock(List<OrderItem> items) {
        for (OrderItem item : items) {
            Dish dish = dishMapper.selectById(item.getDishId());
            if (dish != null) {
                dish.setStock(dish.getStock() - item.getQuantity());
                dish.setMonthlySales(dish.getMonthlySales() + item.getQuantity());
                dishMapper.updateById(dish);
            }
        }
    }

    @Override
    @Scheduled(cron = "0 * * * * ?")
    public void cancelUnpaidOrders() {
        LocalDateTime timeLimit = LocalDateTime.now().minusMinutes(15);
        List<Order> orders = orderMapper.selectList().stream()
                .filter(o -> "PENDING_PAY".equals(o.getStatus()) && o.getCreatedAt().isBefore(timeLimit))
                .toList();
        
        for (Order order : orders) {
            order.setStatus("CANCELLED");
            order.setUpdatedAt(LocalDateTime.now());
            orderMapper.updateById(order);
        }
    }

    @Override
    public Map<String, Object> getOrderDetail(Long id) {
        Order order = orderMapper.selectById(id);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        
        List<OrderItem> orderItems = orderItemMapper.selectByOrderId(id);
        Address address = order.getAddressId() != null ? addressMapper.selectById(order.getAddressId()) : null;
        
        Map<String, Object> result = new HashMap<>();
        result.put("order", order);
        result.put("orderItems", orderItems);
        result.put("address", address);
        
        return result;
    }
}