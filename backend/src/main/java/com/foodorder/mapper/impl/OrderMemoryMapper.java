package com.foodorder.mapper.impl;

import com.foodorder.entity.Order;
import com.foodorder.utils.MemoryStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class OrderMemoryMapper {

    @Autowired
    private MemoryStorage storage;

    public Order selectById(Long id) {
        return storage.getOrderMap().get(id);
    }

    public void insert(Order order) {
        if (order == null) {
            return;
        }
        if (order.getId() == null) {
            order.setId(storage.generateOrderId());
        }
        storage.getOrderMap().put(order.getId(), order);
    }

    public void updateById(Order order) {
        if (order == null || order.getId() == null) {
            return;
        }
        storage.getOrderMap().put(order.getId(), order);
    }

    public void deleteById(Long id) {
        storage.getOrderMap().remove(id);
    }

    public List<Order> selectList() {
        return new ArrayList<>(storage.getOrderMap().values());
    }

    public List<Order> selectByUserId(Long userId) {
        return storage.getOrderMap().values().stream()
                .filter(o -> userId.equals(o.getUserId()))
                .toList();
    }

    public List<Order> selectByMerchantId(Long merchantId) {
        return storage.getOrderMap().values().stream()
                .filter(o -> merchantId.equals(o.getMerchantId()))
                .toList();
    }

    public List<Order> selectByStatus(String status) {
        return storage.getOrderMap().values().stream()
                .filter(o -> status.equals(o.getStatus()))
                .toList();
    }

    public Order selectByOrderNo(String orderNo) {
        return storage.getOrderMap().values().stream()
                .filter(o -> orderNo.equals(o.getOrderNo()))
                .findFirst()
                .orElse(null);
    }
}